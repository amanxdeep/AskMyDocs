package com.amanxdeep.askmydocs;

import org.springframework.boot.SpringApplication;

public class TestAskMyDocsApplication {

    public static void main(String[] args) {
        SpringApplication.from(AskMyDocsApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
