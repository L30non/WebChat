package com.leon.webchatbackend.Config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@Configuration
@EnableJpaRepositories(basePackages = "com.leon.webchatbackend.Repository")
public class DatabaseConfig {
    
}