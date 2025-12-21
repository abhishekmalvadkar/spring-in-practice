package com.amalvadkar.springwiringinpractice.ex7;

import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import static com.amalvadkar.springwiringinpractice.ex7.CommentProcessor.created;
import static org.assertj.core.api.Assertions.assertThat;

class Ex7ConfigTest {

    @Test
    void should_create_comment_processor_bean_lazily_when_requested_only_otherwise_not() {
        ApplicationContext context = new AnnotationConfigApplicationContext(Ex7Config.class);

        assertThat(created).isFalse();

        context.getBean(CommentProcessor.class); // first time request then only create CommentProcessor bean lazily

        assertThat(created).isTrue();

    }
}