package com.example.bt3.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class StartupLogConfig {
    private static final Logger log = LoggerFactory.getLogger(StartupLogConfig.class);

    @Bean
    CommandLineRunner bt3Runner() {
        return args -> log.info("BT3 đã sẵn sàng: Entity User, UserRepository và UserPrincipal đã được cấu hình.");
    }
}
