package com.amalvadkar.springwiringinpractice.ex4;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Ex4Config {

    @Bean
    public MyDataSource myDataSource(){
        return new MyDataSource("db_url", "db_pass");
    }

    @Bean
    public MyEntityManager myEntityManager(){
        return new MyEntityManager(myDataSource());
    }

}

record MyEntityManager(MyDataSource myDataSource) {
}


record MyDataSource(String dbUrl, String dbPassword) {
}
