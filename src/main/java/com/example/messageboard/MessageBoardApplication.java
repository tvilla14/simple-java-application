package com.example.messageboard;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point for the Message Board application.
 */
@SpringBootApplication
public class MessageBoardApplication {

    /**
     * Starts the Message Board application.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        SpringApplication.run(MessageBoardApplication.class, args);
    }
}
