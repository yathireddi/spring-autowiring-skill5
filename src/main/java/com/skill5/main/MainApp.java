package com.skill5.main;

import com.skill5.beans.Student;
import com.skill5.config.AppConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

// Task 6: Load the Spring IoC container using ApplicationContext
public class MainApp {

    public static void main(String[] args) {

        System.out.println("=====================================================");
        System.out.println("   SPRING AUTOWIRING DEMO - @Autowired - SKILL 5   ");
        System.out.println("=====================================================");

        // Task 6: Load IoC container using Java-based config
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        // Task 7: Retrieve the Student bean and print all details
        System.out.println("\n--- Retrieving Student Bean from IoC Container ---");
        Student student = context.getBean(Student.class);

        System.out.println("\nStudent Details:");
        System.out.println("  Student ID       : " + student.getId());
        System.out.println("  Student Name     : " + student.getName());
        System.out.println("  Gender           : " + student.getGender());

        System.out.println("\nCertification Details (Injected via @Autowired):");
        System.out.println("  Certification ID   : " + student.getCertification().getId());
        System.out.println("  Certification Name : " + student.getCertification().getName());
        System.out.println("  Date of Completion : " + student.getCertification().getDateOfCompletion());

        System.out.println("\nFull toString() Output:");
        System.out.println(student);

        ((AnnotationConfigApplicationContext) context).close();
        System.out.println("\n IoC Container Closed. Application Finished.");
    }
}
