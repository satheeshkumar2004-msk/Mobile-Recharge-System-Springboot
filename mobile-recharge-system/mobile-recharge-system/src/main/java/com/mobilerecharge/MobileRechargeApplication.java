package com.mobilerecharge;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * MobileRechargeApplication — Spring Boot entry point.
 * Replaces the original Main.java console-based application.
 *
 * Run: mvn spring-boot:run
 * App URL: http://localhost:8080
 * H2 Console: http://localhost:8080/h2-console
 */
@SpringBootApplication
public class MobileRechargeApplication {

    public static void main(String[] args) {
        SpringApplication.run(MobileRechargeApplication.class, args);
    }
}
