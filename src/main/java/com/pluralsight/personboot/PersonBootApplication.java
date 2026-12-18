package com.pluralsight.personboot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class PersonBootApplication {

    public static void main(String[] args) {

        ApplicationContext beanBag = SpringApplication.run(PersonBootApplication.class, args);

        
    }

}