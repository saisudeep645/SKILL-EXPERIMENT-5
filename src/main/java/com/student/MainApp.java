package com.student;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApp {
    private static ApplicationContext context;

	public static void main(String[] args) {

        context = new AnnotationConfigApplicationContext(AppConfig.class);

        Student s1 = (Student) context.getBean("student1");
        Student s2 = (Student) context.getBean("student2");
        Student s3 = (Student) context.getBean("student3");

        s1.display();
        s2.display();
        s3.display();
    }
}