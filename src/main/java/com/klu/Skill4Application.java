package com.klu;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Skill4Application {

    public static void main(String[] args) {

        // Load Spring IoC Container
        ApplicationContext context =
                new ClassPathXmlApplicationContext("applicationContext.xml");

        // Get Student Bean
        Student s = (Student) context.getBean("student");

        // Print values
        s.display();
    }
}
