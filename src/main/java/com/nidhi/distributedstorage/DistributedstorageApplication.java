package com.nidhi.distributedstorage;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class DistributedstorageApplication {
    public static void main(String[] args) {
        SpringApplication.run(DistributedstorageApplication.class, args);
    }
}