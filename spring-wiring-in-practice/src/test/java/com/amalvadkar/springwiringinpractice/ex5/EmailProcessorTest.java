package com.amalvadkar.springwiringinpractice.ex5;

import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import static org.assertj.core.api.Assertions.assertThat;

class EmailProcessorTest {

    @Test
    void should_wire_list_of_beans_there_in_cotext_of_same_type() {
        ApplicationContext context = new AnnotationConfigApplicationContext(Ex5Config.class);

        EmailProcessor emailProcessor = context.getBean(EmailProcessor.class);

        assertThat(emailProcessor.process("java")).isEqualTo("mail sent using JavaMailSender");
        assertThat(emailProcessor.process("sendgrid")).isEqualTo("mail sent using SendGridSender");
    }
}