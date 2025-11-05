# Java Applications Using Spring and Hibernate for Dependency Injection, CRUD Operations, and Transaction Management

## 🧩 Overview

This repository contains Java applications demonstrating the integration of **Spring Framework** and **Hibernate ORM** for building enterprise-level applications.  
The examples cover key concepts such as **Dependency Injection (DI)**, **CRUD operations**, and **Transaction Management**, highlighting how Spring and Hibernate work together for efficient and modular application development.

---

## 🚀 Features

### 🧠 Part A: Dependency Injection in Spring Using Java-Based Configuration (`SpringDIExample.java`)

- Demonstrates **Dependency Injection (DI)** using **Spring annotations** and **Java-based configuration** instead of XML.
- Implements a simple example where a `Student` class depends on a `Course` class.
- Uses:
  - `@Configuration` class to define beans.
  - `@Bean` annotation to instantiate and inject dependencies.
  - `AnnotationConfigApplicationContext` to initialize the Spring container.
- Shows how Spring manages object creation and wiring through DI.

#### 🏷️ Key Concepts
- Java-based Spring configuration  
- Annotation-driven Dependency Injection  
- Bean management using Spring container  

---

### 💾 Part B: Hibernate Application for Student CRUD Operations (`StudentHibernateCRUD.java`)

- Demonstrates **CRUD (Create, Read, Update, Delete)** operations using **Hibernate ORM** with a `Student` entity.
- Maps the `Student` class to a database table using:
  - `@Entity`, `@Id`, and `@Column` annotations.
- Configures Hibernate via `hibernate.cfg.xml` or Java-based configuration.
- Uses `SessionFactory` and `Session` to manage database interactions.

#### ⚙️ Operations Implemented
- **Create:** Add a new student record  
- **Read:** Retrieve student data from the database  
- **Update:** Modify existing student details  
- **Delete:** Remove a student by ID  

#### 🏷️ Key Concepts
- Object Relational Mapping (ORM)  
- Hibernate configuration and mappings  
- Session and Transaction management  

---

### 💳 Part C: Transaction Management Using Spring and Hibernate (`BankTransactionSystem.java`)

- Implements a **banking system** that transfers money between accounts with full **transaction consistency**.
- Integrates **Spring’s `@Transactional`** annotation with **Hibernate persistence**.
- Includes two entities:
  - `Account`
  - `Transaction`

#### 🔄 Workflow
1. Deduct money from one account  
2. Add money to another account  
3. If any step fails, the transaction is rolled back automatically  

#### 🏷️ Key Concepts
- Declarative transaction management with `@Transactional`  
- Integration of Spring service layer with Hibernate persistence  
- Ensuring **atomicity**, **consistency**, and **rollback** in real-world scenarios  


## 💡 Key Concepts Covered

- **Spring Dependency Injection (DI)** using Java configuration  
- **Hibernate ORM** for data persistence  
- **CRUD operations** with Hibernate  
- **Transaction Management** with Spring’s `@Transactional`  
- **Integration of Spring and Hibernate** for robust enterprise applications  

---

## 🛠️ Technologies Used

- **Java 17+**  
- **Spring Framework 6.x**  
- **Hibernate ORM 6.x**  
- **MySQL** (or any relational database)  
- **Maven / Gradle** for project build management  

---
