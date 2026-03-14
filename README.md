# Spring Skill 5 – Autowiring Demo using @Autowired

Demonstrates Spring Autowiring where the `Certification` object is automatically
injected into the `Student` object by the Spring IoC container using `@Autowired`.
No `new` keyword is used — Spring manages object creation and wiring.

---

## Project Structure

```
spring-skill5/
├── pom.xml
└── src/main/
    ├── java/com/skill5/
    │   ├── beans/
    │   │   ├── Certification.java      # Task 1,3 - @Component with @Value fields
    │   │   └── Student.java            # Task 2,3,4 - @Component with @Autowired
    │   ├── config/
    │   │   └── AppConfig.java          # Task 5b - @Configuration @ComponentScan
    │   └── main/
    │       ├── MainApp.java            # Task 6,7 - Runs using Java config
    │       └── MainAppXML.java         # Task 5a - Runs using XML config
    └── resources/
        └── applicationContext.xml      # Task 5a - XML config with component-scan
```

---

## How to Run (No Database Required)

Import in STS: File → Import → Maven → Existing Maven Projects → select folder → Finish

### Option 1 - Java Config (Recommended):
Right-click `MainApp.java` → Run As → Java Application

### Option 2 - XML Config:
Right-click `MainAppXML.java` → Run As → Java Application

---

## Expected Console Output

```
=====================================================
   SPRING AUTOWIRING DEMO - @Autowired - SKILL 5
=====================================================

--- Retrieving Student Bean from IoC Container ---

Student Details:
  Student ID       : 101
  Student Name     : Rahul Kumar
  Gender           : Male

Certification Details (Injected via @Autowired):
  Certification ID   : 1
  Certification Name : AWS Certified Developer
  Date of Completion : 15-Jan-2025

Full toString() Output:
Student{
  id              = 101
  name            = 'Rahul Kumar'
  gender          = 'Male'
  certification   = Certification{id=1, name='AWS Certified Developer', dateOfCompletion='15-Jan-2025'}
}

IoC Container Closed. Application Finished.
```

---

## Key Concepts Covered

| Task | Concept |
|------|---------|
| `@Component` on Certification | Spring detects and creates Certification bean |
| `@Component` on Student | Spring detects and creates Student bean |
| `@Autowired` on field | Spring injects Certification into Student automatically |
| `@Autowired` on setter | Alternative injection via setter method |
| `@Value` | Injects primitive values into fields |
| `@Configuration` + `@ComponentScan` | Java-based Spring config |
| `applicationContext.xml` | XML-based Spring config with component-scan |
| `ApplicationContext` | Spring IoC container that manages all beans |
