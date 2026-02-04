# TestNGDemo - OrangeHRM Login Automation

This project contains a simple Selenium + TestNG automation that verifies login to the OrangeHRM demo site.

Requirements
- Java 21
- Maven 3.6+

Run tests
- Default (headless, Chrome):

  mvn test

- Choose browser and headless mode (example - Firefox, headless true):

  mvn -DBROWSER=firefox -DHEADLESS=true test

Files of interest
- `src/main/java/org/example/core/DriverFactory.java` - creates Chrome/Firefox/Edge drivers using WebDriverManager.
- `src/main/java/org/example/core/BaseTest.java` - test setup/teardown and ExtentReports integration.
- `src/main/java/org/example/pages/LoginPage.java` - Page Object for OrangeHRM login.
- `src/test/java/org/example/tests/LoginTest.java` - TestNG test for the login happy path.

Reporting
- ExtentReports HTML report will be written to `target/extent-report.html` after tests complete.

Notes
- Using WebDriverManager avoids manual driver binaries.
- Tests default to headless mode (suitable for CI). To run with a visible browser locally, set `-DHEADLESS=false`.
