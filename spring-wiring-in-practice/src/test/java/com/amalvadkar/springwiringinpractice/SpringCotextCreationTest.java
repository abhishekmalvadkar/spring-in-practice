package com.amalvadkar.springwiringinpractice;

import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import static org.assertj.core.api.Assertions.assertThat;

class SpringCotextCreationTest {

    @Test
    void should_create_context() {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        String name = (String) context.getBean("name");

        assertThat(name).isEqualTo("xyz");
    }

}

@Configuration
class AppConfig {

    @Bean
    public String name(){
        return "xyz";
    }

}
