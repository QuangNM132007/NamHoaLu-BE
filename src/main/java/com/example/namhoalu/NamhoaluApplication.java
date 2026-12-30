package com.example.namhoalu;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class NamhoaluApplication {

    static void main(String[] args) {
        SpringApplication.run(NamhoaluApplication.class, args);
    }

}
