package com.bookmanager;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main entry point for the Book Manager application.
 * 
 * @SpringBootApplication combines three annotations:
 *   - @Configuration    : Marks this class as a source of bean definitions
 *   - @EnableAutoConfiguration : Tells Spring Boot to auto-configure beans
 *   - @ComponentScan    : Tells Spring to scan for components in this package
 */
@SpringBootApplication
public class BookManagerApplication {

    public static void main(String[] args) {
        SpringApplication.run(BookManagerApplication.class, args);
    }
}
