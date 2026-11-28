# SeleniumJenkinsDemo: Automated Login Test with Selenium WebDriver, Java, Git & Jenkins

## 1. Project Overview & Objective
This project is an automated testing assignment built to fulfill the college practical:
**"Automate a Login Page Using Selenium WebDriver, Java, Git and Jenkins" (4 Marks)**.

The objective of this assignment is to:
1. Build a Java automation project using **Maven** and **IntelliJ IDEA**.
2. Automate the end-to-end login flow of the demo web application [SauceDemo](https://www.saucedemo.com/) using **Selenium WebDriver (4.27.0)** and **JUnit 5 (5.11.4)** in headless mode.
3. Track and manage the source code with **Git** and publish it to **GitHub**.
4. Set up and run a CI/CD pipeline on **Jenkins LTS** on macOS that automatically checks out the latest code from GitHub, executes the test suite, and publishes JUnit test reports.

---

## 2. Technology Stack
- **Operating System:** macOS (Apple Silicon arm64 / Intel)
- **Programming Language:** Java 21 (OpenJDK 21.0.13.1)
- **Automation Framework:** Selenium WebDriver 4.27.0
- **Testing Framework:** JUnit Jupiter 5.11.4
- **Build Tool:** Apache Maven 3.10.2
- **Test Runner Plugin:** Maven Surefire Plugin 3.5.2
- **Browser:** Google Chrome (Headless mode via Selenium Manager)
- **Version Control:** Git 2.54.0 & GitHub
- **CI/CD Platform:** Jenkins LTS 2.580.3

---

## 3. Project Directory Structure
```text
SeleniumJenkinsDemo/
├── .gitignore
├── Jenkinsfile
├── pom.xml
├── README.md
└── src/
    └── test/
        └── java/
            └── LoginTest.java
```

---

## 4. Test Credentials & Website
- **Target URL:** `https://www.saucedemo.com/`
- **Username:** `standard_user`
- **Password:** `secret_sauce`
- **Expected Verification:** Header title displays `"Products"` upon successful authentication.

---

## 5. Local Execution Guide

### Prerequisites
Ensure Java 21 and Maven are installed and available in your shell environment:
```bash
export JAVA_HOME="/opt/homebrew/opt/openjdk@21"
export PATH="$JAVA_HOME/bin:/opt/homebrew/bin:$PATH"
java -version
mvn -version
```

### Running the Tests via Maven
From the project root:
```bash
mvn clean test
```

### Expected Local Output
```text
[INFO] -------------------------------------------------------
[INFO]  T E S T S
[INFO] -------------------------------------------------------
[INFO] Running LoginTest
Login Test Passed!
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: ... s -- in LoginTest
[INFO] 
[INFO] Results:
[INFO] 
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0
[INFO] 
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
```
Surefire XML and text reports are generated at `target/surefire-reports/TEST-LoginTest.xml`.

---

## 6. Jenkins CI/CD Pipeline Explanation
The declarative `Jenkinsfile` orchestrates three stages and a post-build action:
1. **Stage: Checkout GitHub Code:** Fetches the latest repository commit from `https://github.com/Antrikshh-Coder/SeleniumJenkinsDemo.git` on branch `main`.
2. **Stage: Check Java and Maven:** Automatically detects macOS Homebrew location (`/opt/homebrew` for Apple Silicon or `/usr/local` for Intel), exports `JAVA_HOME` and `PATH`, and confirms Java 21 and Maven versions.
3. **Stage: Execute Selenium Tests:** Runs `mvn clean test` in headless Chrome.
4. **Post Build Actions:** Gathers and publishes the Surefire XML test report using `junit 'target/surefire-reports/*.xml'`.

---

## 7. GitHub Repository
- **URL:** [https://github.com/Antrikshh-Coder/SeleniumJenkinsDemo](https://github.com/Antrikshh-Coder/SeleniumJenkinsDemo)
