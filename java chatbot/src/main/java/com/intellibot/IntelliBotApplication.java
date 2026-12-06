package com.intellibot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main Entry Point for IntelliBot Application.
 *
 * Final-Year BCA Internship Project:
 * Title: IntelliBot – AI-Powered Chatbot Using Java and NLP
 */
@SpringBootApplication
public class IntelliBotApplication {

    public static void main(String[] args) {
        System.out.println("=================================================");
        System.out.println("🤖 Starting IntelliBot AI-Powered Chatbot...");
        System.out.println("=================================================");
        SpringApplication.run(IntelliBotApplication.class, args);
        System.out.println("=================================================");
        System.out.println("🚀 IntelliBot is running live on: http://localhost:8080");
        System.out.println("=================================================");
    }
}
