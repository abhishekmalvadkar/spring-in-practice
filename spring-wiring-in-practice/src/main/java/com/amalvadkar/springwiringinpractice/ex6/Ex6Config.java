package com.amalvadkar.springwiringinpractice.ex6;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

//@Configuration(proxyBeanMethods = false) -> it will give different object when call multiple times if this is uncommented and test will fail
@Configuration
public class Ex6Config {

    @Bean
    public List<String> defaultStatusList(){
        return List.of(
                "Todo",
                "In Progress",
                "Done"
        );
    }

}
