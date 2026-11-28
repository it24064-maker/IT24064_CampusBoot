# Demo - Spring Boot Project

A starter Spring Boot web/backend application built with Java and Maven. It provides a clean project structure ready for developing REST APIs, web services, or enterprise applications.

## Features

| Feature | Component / File | Description |
| :--- | :--- | :--- |
| **Application Entry Point** | `DemoApplication.java` | Bootstraps and launches the Spring Boot application |
| **Configuration Management** | `application.properties` | Centralizes environment and application settings |
| **Build & Dependency Automation** | `pom.xml` & Maven Wrapper | Manages dependencies and builds without requiring a global Maven install |
| **Testing Setup** | `DemoApplicationTests.java` | Pre-configured JUnit / Spring Boot test context |

## Project Structure

```text
demo/
├── .mvn/wrapper/                 # Maven Wrapper configuration files
├── src/
│   ├── main/
│   │   ├── java/com/example/demo/
│   │   │   └── DemoApplication.java       # Main Spring Boot entry point
│   │   └── resources/
│   │       ├── static/                    # Static web assets (CSS, JS, images)
│   │       ├── templates/                 # Server-side HTML templates
│   │       └── application.properties     # Application configuration properties
│   └── test/
│       └── java/com/example/demo/
│           └── DemoApplicationTests.java  # Application context unit tests
├── .gitattributes                # Git line-ending attributes
├── .gitignore                    # Files and directories ignored by Git
├── HELP.md                       # Spring Boot reference documentation links
├── mvnw                          # Maven Wrapper script (Linux/macOS)
├── mvnw.cmd                      # Maven Wrapper script (Windows)
└── pom.xml                       # Maven dependencies and build configuration
## Requirements

* JDK 11 or newer

## Build & Run

```bash
javac *.java
java Main
[Container] Registered: gradeController (GradeController)
[Container] Skipped: ReportPrinter (no @Component)
[Container] Injected: app.name -> GradeController.appName
[Container] Injected: app.passMark -> GradeController.passMark
--- Validation ---
VIOLATION: score - Score must be between 0 and 100 (actual: 120)
OK
VIOLATION: semester - Value out of range (actual: 15)
--- Routing ---
[Router] /hello -> Welcome to CampusBoot
[Router] /status -> Pass mark is 40
[Router] /unknown -> 404 Not Found: /unknown
fieldName - message (actual: value)
