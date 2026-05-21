package org.example.compare;

import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@EnableScheduling
@SpringBootApplication
public class CompareApplication {

    public static void main(String[] args) {
        SpringApplication.run(CompareApplication.class, args);
    }

}
