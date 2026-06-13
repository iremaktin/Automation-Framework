# Test Automation Framework

A structured, Data-Driven test automation framework built from scratch using Java and TestNG. This architecture focuses on robustness, automated reporting, and comprehensive logging to ensure reliable test execution.

---

### Core Architecture & Capabilities

*   **Test Management:** Structured with **TestNG**, utilizing custom **Listeners** (`TestNGListeners`, `ExtentReportsListener`) and custom annotations for test lifecycle management.
*   **Reporting & Logging:** Integrated **ExtentReports** for detailed HTML test execution reports, combined with **Log4j** for runtime console and file logging (`logs/logfile.log`).
*   **Resiliency (Flaky Test Management):** Implemented a custom **RetryAnalyzer** mechanism to automatically re-run failed test cases before finalizing test status.
*   **Data-Driven Testing:** Supported by **ExcelUtil** for handling external test data and **ConfigReader** for dynamic environment property management (`config.properties`).
*   **Design Pattern:** Built on the **Page Object Model (POM)** pattern to maintain a clear separation between test scripts and UI elements.

---

### Tech Stack

*   **Language:** Java
*   **Testing Framework:** TestNG
*   **Reporting:** ExtentReports
*   **Logging:** Log4j
*   **Build Tool:** Maven

---

### Project Structure Overview

*   `src/main/java/utilities`: Central core containing `Driver` initialization, configuration readers, logging configurations, and excel helpers.
*   `src/test/java/listeners`: Custom execution listeners and retry logic handling framework behavior.
*   `src/test/java/pages`: UI component locators and page-specific actions following POM.
*   `src/test/java/tests`: Test suites organized under a scalable `BaseTest` setup.
*   `src/test/resources`: Configuration properties and suite design files (`testng.xml`).
