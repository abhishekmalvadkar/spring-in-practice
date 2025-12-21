package com.amalvadkar.springwiringinpractice.ex1;

import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import static org.assertj.core.api.Assertions.assertThat;

class SpringCotextCreationTest {

    @Test
    void should_create_context() {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        String name = (String) context.getBean("name");

        assertThat(name).isEqualTo("xyz");
    }

}

