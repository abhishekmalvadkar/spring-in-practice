package com.amalvadkar.springwiringinpractice.ex4;

import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import static org.assertj.core.api.Assertions.assertThat;

class Ex4ConfigTest {
    @Test
    void should_create_context_for_I_am_wiring_datasource_in_entity_manager_by_calling_method_directly_in_config_file_known_as_explicit_wiring() {
        ApplicationContext context = new AnnotationConfigApplicationContext(Ex4Config.class);

        MyEntityManager myEntityManager = context.getBean(MyEntityManager.class);
        MyDataSource myDataSource = myEntityManager.myDataSource();

        assertThat(myDataSource.dbUrl()).isEqualTo("db_url");
        assertThat(myDataSource.dbPassword()).isEqualTo("db_pass");

    }
}