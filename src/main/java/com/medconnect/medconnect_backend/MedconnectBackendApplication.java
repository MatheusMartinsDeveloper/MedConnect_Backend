package com.medconnect.medconnect_backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class MedconnectBackendApplication {
    public static void main(String[] args) {
        SpringApplication.run(MedconnectBackendApplication.class, args);
    }
}