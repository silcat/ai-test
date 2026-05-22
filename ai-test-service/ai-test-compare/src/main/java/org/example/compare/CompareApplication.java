package org.example.compare;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@EnableScheduling
@SpringBootApplication
@MapperScan("org.example.compare.mapper")
public class CompareApplication {

    public static void main(String[] args) {
        SpringApplication.run(CompareApplication.class, args);
    }

}
