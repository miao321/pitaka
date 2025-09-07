package com.example.pitaka_demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class PitakaDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(PitakaDemoApplication.class, args);
    }

}
