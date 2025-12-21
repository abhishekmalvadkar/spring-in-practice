package com.amalvadkar.springwiringinpractice.ex2;

import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.aop.support.AopUtils.isAopProxy;

class AppConfigTest {

    @Test
    void should_not_create_proxy_for_config_class() {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        AppConfig appConfig = context.getBean(AppConfig.class);

        assertThat(isAopProxy(appConfig)).isFalse();
    }
}