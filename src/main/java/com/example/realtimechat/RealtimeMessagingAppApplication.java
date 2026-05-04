package com.example.realtimechat;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class RealtimeMessagingAppApplication {
    public static void main(String[] args) {
        SpringApplication.run(RealtimeMessagingAppApplication.class, args);
        System.out.println("Application Started");
    }
}
