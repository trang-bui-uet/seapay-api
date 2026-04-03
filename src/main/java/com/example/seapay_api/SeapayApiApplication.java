package com.example.seapay_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class SeapayApiApplication {

    public static void main(final String[] args) {
        SpringApplication.run(SeapayApiApplication.class, args);
    }
}
