package com.amalvadkar.springwiringinpractice.ex3;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import java.util.Map;

@Configuration
@ComponentScan
//@ComponentScan(basePackages = {"com.amalvadkar.springwiringinpractice.ex3.components"}) -> this will also work
// @ComponentScan(basePackages = {"components"}) -> only like this will not work
public class AppConfig {

    @Bean
    public Map<String, String> sectionsForWeb(){
        return Map.of(
                "table" , "yes"
        );
    }

    @Bean
    public Map<String, String> sectionsForMobile(){
        return Map.of(
                "card" , "yes"
        );
    }

}
