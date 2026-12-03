# OrangeHRM Selenium Automation Framework

End-to-end UI and API test automation framework for OrangeHRM built with **Java 17**, **Selenium WebDriver 4**, **RestAssured**, **TestNG**, **Maven**, **ExtentReports**, **GitHub Actions**, and **Jenkins CI** on **AWS EC2**.

## Tech Stack
- **Language:** Java 17
- **UI Automation:** Selenium WebDriver 4.35.0
- **API Automation:** RestAssured 5.5.0
- **Test Runner:** TestNG 7.10.2 (parallel execution, `@DataProvider`, groups, `ITestListener`)
- **Build & Execution:** Maven (`maven-surefire-plugin`)
- **Reporting:** ExtentReports 5.1.2 (with base64 failure screenshots) + Surefire JUnit XML
- **CI/CD:** GitHub Actions (`.github/workflows/ci.yml`) & Jenkins on AWS EC2 (`Jenkinsfile`)

## Project Structure
```text
├── .github/workflows/ci.yml
├── Jenkinsfile
├── pom.xml
├── testng.xml
└── src
    ├── main
    │   ├── java/com/srinivas
    │   │   ├── base
    │   │   │   ├── DriverFactory.java      # Multi-browser factory (Edge / Chrome + headless)
    │   │   │   └── PageHelper.java         # ThreadLocal WebDriver, waits, SPA loader & retry handling
    │   │   ├── config
    │   │   │   └── ConfigReader.java       # Properties loader with -D and env var overrides
    │   │   └── pages
    │   │       ├── LoginPage.java
    │   │       ├── DashboardPage.java
    │   │       ├── AddEmployeePage.java
    │   │       ├── PimPage.java
    │   │       └── LeavePage.java
    │   └── resources
    │       └── config.properties
    └── test
        └── java/com/srinivas
            ├── api
            │   └── OrangeHrmApiClient.java # CSRF/session auth + RestAssured specs
            ├── listeners
            │   ├── Report.java
            │   └── ReportListener.java     # Thread-safe ExtentTest + base64 failure screenshots
            └── tests
                ├── TestSetup.java
                ├── LoginTest.java          # Valid login, data-driven invalid login, logout
                ├── EmployeeTest.java       # Add employee + PIM search (dependsOnMethods)
                ├── LeaveTest.java          # Self-contained leave entitlement + apply leave
                └── EmployeeApiTest.java    # RestAssured PIM API tests (401, GET, POST, DELETE, 422)
```

## Key Features
- **Thread-Safe Parallel Execution:** `ThreadLocal<WebDriver>`, `ThreadLocal<WebDriverWait>`, and `ThreadLocal<ExtentTest>` with proper cleanup (`remove()`), running `parallel="classes"` in `testng.xml`.
- **Externalized Configuration:** URL, browser, headless mode, timeouts, and credentials configured in `src/main/resources/config.properties`, overridable via `-D` flags or environment variables.
- **SPA Synchronization & Retries:** Waits for `.oxd-form-loader` invisibility and retries transient `StaleElementReferenceException` and `ElementClickInterceptedException`.
- **Data-Driven & Self-Contained Tests:** Uses TestNG `@DataProvider` for negative login scenarios and ensures leave balance preconditions automatically in `LeaveTest`.
- **RestAssured API Layer:** Tests OrangeHRM v2 REST endpoints (`401` unauthorized check, paginated `GET`, `POST` create + `DELETE` cleanup, and `422` validation errors) using CSRF/session authentication.
- **CI/CD Ready:** Runs automatically on push/PR via **GitHub Actions** and via **Jenkinsfile** on AWS EC2, publishing JUnit XML results and `reports/ExtentReport.html`.

## How to Run

Run the full suite (default Edge browser):
```bash
mvn clean test
```

Run headless or switch browser:
```bash
mvn clean test -Dbrowser=edge -Dheadless=true
mvn clean test -Dbrowser=chrome -Dheadless=true
```

Run specific TestNG groups:
```bash
mvn clean test -Dgroups=smoke
mvn clean test -Dgroups=regression
mvn clean test -Dgroups=api
```
