package org.example.compare.config;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@MapperScan("org.example.compare.mapper")
public class MyBatisConfig {
}
