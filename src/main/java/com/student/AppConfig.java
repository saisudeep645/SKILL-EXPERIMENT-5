package com.student;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "com.student")
public class AppConfig {

    @Bean
    public Student student1() {
        Student s = new Student();
        s.setId(101);
        s.setName("Sai Sudeep");
        s.setGender("Male");
        return s;
    }

    @Bean
    public Student student2() {
        Student s = new Student();
        s.setId(102);
        s.setName("Alice");
        s.setGender("Female");
        return s;
    }

    @Bean
    public Student student3() {
        Student s = new Student();
        s.setId(103);
        s.setName("Bob");
        s.setGender("Male");
        return s;
    }
}