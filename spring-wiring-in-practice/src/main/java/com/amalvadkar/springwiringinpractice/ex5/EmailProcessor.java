package com.amalvadkar.springwiringinpractice.ex5;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class EmailProcessor {

    //    private final MailSender[] mailSenders; -> this will also work
    private final List<MailSender> mailSenders;

    public String process(String type){
        for (MailSender mailSender : mailSenders) {
            if ("java".equals(type)) {
                if (mailSender instanceof JavaMailSender javaMailSender) {
                    return javaMailSender.send();
                }
            }
            if ("sendgrid".equals(type)) {
                if (mailSender instanceof SendGridMailSender sendGridMailSender) {
                    return sendGridMailSender.send();
                }
            }
        }
        throw new RuntimeException("invalid type");
    }
}
