package com.skill5.beans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

// Task 1: Certification class with fields id, name, dateOfCompletion
// Task 3: Annotated with @Component so Spring detects and manages it
@Component
public class Certification {

    @Value("1")
    private int id;

    @Value("AWS Certified Developer")
    private String name;

    @Value("15-Jan-2025")
    private String dateOfCompletion;

    // Default constructor
    public Certification() {
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDateOfCompletion() {
        return dateOfCompletion;
    }

    // Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDateOfCompletion(String dateOfCompletion) {
        this.dateOfCompletion = dateOfCompletion;
    }

    @Override
    public String toString() {
        return "Certification{id=" + id + ", name='" + name + "', dateOfCompletion='" + dateOfCompletion + "'}";
    }
}
