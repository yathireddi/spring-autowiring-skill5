package com.skill5.beans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

// Task 2: Student class with fields id, name, gender, and a Certification object
// Task 3: Annotated with @Component so Spring detects and manages it
@Component
public class Student {

    @Value("101")
    private int id;

    @Value("Rahul Kumar")
    private String name;

    @Value("Male")
    private String gender;

    // Task 4: @Autowired on field - Spring automatically injects Certification object
    // No need to use 'new' keyword - Spring IoC container provides it
    @Autowired
    private Certification certification;

    // Default constructor
    public Student() {
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getGender() {
        return gender;
    }

    public Certification getCertification() {
        return certification;
    }

    // Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    // Task 4: @Autowired on setter - alternative way to inject Certification
    @Autowired
    public void setCertification(Certification certification) {
        this.certification = certification;
    }

    @Override
    public String toString() {
        return "Student{"
                + "\n  id              = " + id
                + "\n  name            = '" + name + "'"
                + "\n  gender          = '" + gender + "'"
                + "\n  certification   = " + certification
                + "\n}";
    }
}
