package com.amalvadkar.springwiringinpractice.ex1;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
class AppConfig {

    @Bean
    public String name() {
        return "xyz";
    }

}
