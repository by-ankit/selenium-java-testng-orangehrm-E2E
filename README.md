# Selenium Java TestNG OrangeHRM E2E Automation Framework

This project is an End-to-End Test Automation Framework for the OrangeHRM application developed using Java, Selenium WebDriver, TestNG, and Maven. The framework follows the Page Object Model (POM) design pattern and includes reporting, logging, data-driven testing, and retry mechanisms.

## Tech Stack

- Java
- Selenium WebDriver
- TestNG
- Maven
- Page Object Model (POM)
- Log4j2
- Extent Reports
- Apache POI (Excel Data Handling)
- Git & GitHub

## Framework Features

- Page Object Model Design Pattern
- Data-Driven Testing using Excel
- TestNG Test Execution
- Retry Failed Test Cases
- Custom Test Listeners
- Extent HTML Reports
- Log4j2 Logging
- Configurable Environment Properties
- Reusable Utility Classes
- API Utility Support

## Project Structure

```text
src
├── main
│   ├── java
│   │   ├── actiondriver
│   │   ├── base
│   │   ├── listeners
│   │   ├── pages
│   │   └── utilities
│   └── resources
│       ├── config.properties
│       └── log4j2.xml
│
└── test
    ├── java
    │   └── OrangeHRMTest
    └── resources
        ├── testdata
        └── testng.xml
```

## Test Scenarios Covered

- Login Functionality
- Home Page Validation
- API Testing
- End-to-End User Workflows

## Prerequisites

- Java 17 or above
- Maven
- IntelliJ IDEA / Eclipse
- Chrome Browser

## Installation

Clone the repository:

```bash
git clone https://github.com/by-ankit/selenium-java-testng-orangehrm-E2E.git
```

Navigate to the project:

```bash
cd selenium-java-testng-orangehrm-E2E
```

Install dependencies:

```bash
mvn clean install
```

## Execute Tests

Run all tests:

```bash
mvn test
```

Run using TestNG XML:

```bash
mvn test -DsuiteXmlFile=src/test/resources/testng.xml
```

## Reporting

After execution, Extent Reports are generated and can be viewed in the reports directory.
