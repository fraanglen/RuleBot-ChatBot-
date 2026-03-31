package com.chatbot.rulebot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.chatbot.rulebot")
public class RulebotApplication {

    public static void main(String[] args) {
        System.out.println("🚀 Starting Chatbot Rule Engine Application...");

        // Start Spring Boot
        SpringApplication.run(RulebotApplication.class, args);

        System.out.println("✅ Chatbot backend started successfully!");
        System.out.println("👉 Access it at: http://localhost:8080");
    }
}
