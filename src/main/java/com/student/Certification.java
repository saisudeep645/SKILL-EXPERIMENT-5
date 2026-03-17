package com.student;

import org.springframework.stereotype.Component;

@Component
public class Certification {

    private int id = 1;
    private String name = "Java Spring Certification";
    private String dateOfCompletion = "2026-03-17";

    public Certification() {}

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDateOfCompletion() {
        return dateOfCompletion;
    }

    @Override
    public String toString() {
        return "Certification [id=" + id + ", name=" + name +
                ", dateOfCompletion=" + dateOfCompletion + "]";
    }
}