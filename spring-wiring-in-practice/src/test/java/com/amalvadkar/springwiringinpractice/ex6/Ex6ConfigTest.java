package com.amalvadkar.springwiringinpractice.ex6;

import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class Ex6ConfigTest {

    @Test
    void when_get_config_bean_and_call_bean_annotated_method_multiple_times_then_it_will_return_same_bean_from_context_if_proxy_bean_method_not_set_to_false_in_configuration_annotation() {
        ApplicationContext context = new AnnotationConfigApplicationContext(Ex6Config.class);

        Ex6Config ex6Config = context.getBean(Ex6Config.class);

        List<String> firstTimeCallForDeafultStatusList = ex6Config.defaultStatusList();
        List<String> secondTimeCallForDeafultStatusList = ex6Config.defaultStatusList();

        assertThat(firstTimeCallForDeafultStatusList == secondTimeCallForDeafultStatusList).isTrue();
    }
}