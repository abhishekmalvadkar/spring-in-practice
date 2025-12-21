package com.amalvadkar.springwiringinpractice.ex3;

import com.amalvadkar.springwiringinpractice.ex3.components.SectionProcessor;
import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

class SectionProcessorTest {

    @Test
    void should_wire_bean_by_match_bean_name_with_property_name_if_2_bean_with_same_type_in_context() {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        SectionProcessor sectionProcessor = context.getBean(SectionProcessor.class);

        Map<String, String> sectionForWeb = sectionProcessor.process("web");
        assertThat(sectionForWeb.get("table")).isEqualTo("yes");

        Map<String, String> sectionForMobile = sectionProcessor.process("mobile");
        assertThat(sectionForMobile.get("card")).isEqualTo("yes");
    }
}