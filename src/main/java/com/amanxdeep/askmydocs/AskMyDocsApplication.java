package com.amanxdeep.askmydocs;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.TimeZone;

@SpringBootApplication
public class AskMyDocsApplication {

    static {
        // Windows Java reports legacy "Asia/Calcutta", which newer Postgres Docker images reject
        if ("Asia/Calcutta".equals(TimeZone.getDefault().getID())) {
            TimeZone.setDefault(TimeZone.getTimeZone("Asia/Kolkata"));
        }
    }

    public static void main(String[] args) {
        SpringApplication.run(AskMyDocsApplication.class, args);
    }

}
