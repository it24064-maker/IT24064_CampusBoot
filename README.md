# CampusBoot — Custom Annotation Framework

A lightweight Java project demonstrating custom annotations and Java Reflection. It implements a miniature dependency-injection container, field validation, and method routing without any external libraries.

---

## Student Information

| Field | Details |
| :--- | :--- |
| **Name** | *[Your Name]* |
| **Student ID** | *[Your Student ID]* |
| **University** | Mawlana Bhashani Science and Technology University (MBSTU) |
| **Department** | Information and Communication Technology (ICT) |
| **Course Title** | Software Engineering Project Management |
| **Course Code** | ICT 3107 |
| **Assignment** | Build "CampusBoot" with Custom Annotations |

---

## 1. Project Overview

The objective of this assignment is to build a miniature annotation-driven framework called **CampusBoot** using Java custom annotations and Reflection.

The project defines four custom annotations:

| Annotation | Target | Purpose |
| :--- | :--- | :--- |
| `@Component` | Class | Marks a class for registration in the container. |
| `@Value` | Field | Injects a value from a configuration map into a field. |
| `@Range` | Field | Defines the allowed minimum and maximum values for an integer field. |
| `@Route` | Method | Maps a URI path to a controller method. |

The project also includes three core framework classes:

* **`Container`**: Scans and registers annotated classes, instantiates beans, and injects configuration values.
* **`Validator`**: Validates object fields annotated with `@Range`.
* **`Router`**: Dispatches incoming paths to methods annotated with `@Route`.

---

## 2. Learning Outcomes

This project demonstrates how to:

* Create custom Java annotations with appropriate `@Target` and `@Retention` policies.
* Inspect class, field, and method annotations at runtime using Java Reflection.
* Instantiate objects dynamically via reflection and inject configuration properties.
* Enforce field-level constraints using annotation metadata.
* Route and invoke methods dynamically based on annotation-defined paths.

---

## 3. Technologies Used

* **Programming Language:** Java
* **Java Version:** JDK 11 or newer
* **IDE:** IntelliJ IDEA
* **Libraries:** Java Standard Library (`java.lang.annotation`, `java.lang.reflect`, `java.util`)
* **External Dependencies:** None

---

## 4. Project Structure

All Java source files are located in the root source directory:

```text
CampusBoot/
├── Component.java
├── Value.java
├── Range.java
├── Route.java
├── Container.java
├── GradeController.java
├── ReportPrinter.java
├── Student.java
├── Validator.java
├── Router.java
├── Main.java
└── answers.txt
