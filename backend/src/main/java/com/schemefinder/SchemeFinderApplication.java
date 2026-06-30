package com.schemefinder;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point of the application.
 * Running this class starts an embedded Tomcat server (default port 8080)
 * and boots up the whole Spring context (controllers, services, repositories).
 */
@SpringBootApplication
public class SchemeFinderApplication {
    public static void main(String[] args) {
        SpringApplication.run(SchemeFinderApplication.class, args);
    }
}
