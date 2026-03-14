package com.skill5.main;

import com.skill5.beans.Student;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

// Task 5a: Alternative main class using XML-based IoC container
public class MainAppXML {

    public static void main(String[] args) {

        System.out.println("=====================================================");
        System.out.println("  SPRING AUTOWIRING DEMO - XML CONFIG - SKILL 5    ");
        System.out.println("=====================================================");

        // Load IoC container using XML config
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");

        // Retrieve the Student bean and print all details
        System.out.println("\n--- Retrieving Student Bean from XML IoC Container ---");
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

        ((ClassPathXmlApplicationContext) context).close();
        System.out.println("\n IoC Container Closed. Application Finished.");
    }
}
