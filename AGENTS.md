# AskMyDocs – agent notes

The user is a beginner following a YouTube tutorial (the lecturer's project is "docmind-backend", on macOS). Their project uses different names and values, so do not copy the tutorial's values blindly.

## Database config: watch for duplicates

The database connection is defined in **more than one place**. Whenever the user adds, moves, or changes database or connection configuration, **remind them** of these points and **explain what effect the change has on the running app and the code**.

**Current setup (matches the tutorial):** `spring-boot-docker-compose` was **removed** from `pom.xml` (2026-12-13). The user starts the DB manually with `docker compose up -d`, and the app connects using **`spring.datasource.*` in `application.properties`** (now the active connection config).

**`compose.yaml`** (service `pgvector`, container `askmydocs-postgres`) creates the DB:
- Host port `5434` → container `5432`
- `POSTGRES_DB=askmydocsDB`, `POSTGRES_USER=root`, `POSTGRES_PASSWORD=root` (changed from myuser/secret on 2026-12-14; needs `docker compose down -v` to apply to an existing volume)
- Label `org.springframework.boot.service-connection=postgres` is **inert now** (only used by spring-boot-docker-compose). Harmless; can be removed.
- `init.sql` runs `CREATE EXTENSION IF NOT EXISTS vector;`, **only on first init** (when volume `ytpgdata` is empty).
- Tests use Testcontainers (`TestcontainersConfiguration`), which starts its own temporary pgvector container; it is unaffected by compose.yaml/properties.

**Rules to remind the user of:**
1. If `spring-boot-docker-compose` is ever **re-added**, the Docker Compose connection details **take priority** and `spring.datasource.*` is **silently ignored** during local dev (no error, edits have no effect). Currently it is removed, so `application.properties` is what the app uses. If the DB container isn't running, the app fails with a connection refused error.
2. Values must stay **in sync** across `compose.yaml` and any properties file:
   `jdbc:postgresql://localhost:5434/askmydocsDB`, `root`, `root`.
3. Changing `POSTGRES_DB/USER/PASSWORD` in `compose.yaml` **does nothing** to an existing database (the volume is already initialized). Applying it requires `docker compose down -v`, which **deletes all data**.
4. Removing `spring.datasource.url` from properties causes `Failed to configure a DataSource: 'url' attribute is not specified`.
6. AI key: `spring.ai.openai.api-key=${AI_API_KEY:dummy-key}` is a placeholder. App starts, but embedding/chat calls (upload + ask) fail with 401 until a real key/base-url/model is set. Never put the real key in the file.
5. Changing the embedding model later requires matching the pgvector dimensions and re-indexing documents.

## Environment
- Windows + PowerShell (tutorial uses macOS zsh): use `.\mvnw`, `$env:VAR="x"`, etc.
