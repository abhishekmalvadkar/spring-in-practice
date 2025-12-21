package com.amalvadkar.springwiringinpractice.ex5;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan
public class Ex5Config {

    @Bean
    public MailSender javaMailSender(){
        return new JavaMailSender();
    }

    @Bean
    public MailSender sendGridMailSender(){
        return new SendGridMailSender();
    }
}

interface MailSender {
    String send();
}

class JavaMailSender implements MailSender {

    @Override
    public String send() {
        return "mail sent using JavaMailSender";
    }
}

class SendGridMailSender implements MailSender{
    @Override
    public String send() {
        return "mail sent using SendGridSender";
    }
}
