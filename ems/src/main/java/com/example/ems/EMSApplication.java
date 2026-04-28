package com.example.ems;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@SpringBootApplication
@EnableJpaRepositories(basePackages = "com.example.ems.dao")
@EntityScan(basePackages = "com.example.ems.entity")
public class EMSApplication {
    public static void main(String[] args) {
        SpringApplication.run(EMSApplication.class, args);
    }
}