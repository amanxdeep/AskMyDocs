-- Runs once, the first time the database is created (when the ytpgdata volume is empty).
CREATE EXTENSION IF NOT EXISTS vector;
CREATE EXTENSION IF NOT EXISTS "uuid-ossp";
