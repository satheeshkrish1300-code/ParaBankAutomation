# ParaBank End-to-End Test Automation Framework

An end-to-end UI and REST API test automation framework built with **Java, Selenium WebDriver, TestNG, and Maven** following the **Page Object Model (POM)** design pattern. The suite automates 10 complete banking workflows on [ParaBank](https://parabank.parasoft.com/parabank/index.htm) with automated ExtentReports (with embedded Base64 failure/pass screenshots) and Log4j2 execution logging.

---

## Tech Stack
* **Language:** Java (JDK 21 / 25 compatible)
* **Automation Tool:** Selenium WebDriver (`4.35.0`)
* **Test Framework:** TestNG (`7.7.1`)
* **Build & Dependency Management:** Maven
* **Design Pattern:** Page Object Model (POM) with PageFactory
* **Driver Management:** WebDriverManager (`6.1.0`)
* **Reporting:** ExtentReports (`5.1.1`) with custom `ITestListener`
* **Logging:** Log4j2 (`2.20.0`)
* **API Validation:** Java `HttpClient` (`java.net.http`)

---

## Project Structure
```text
ParaBankAutomation/
├── src/
│   ├── main/java/com/
│   │   ├── config/
│   │   │   └── PropertyReader.java        # Reads config & test data properties
│   │   ├── pages/
│   │   │   ├── ParaBankHomePage.java      # Login, logout & navigation menu
│   │   │   ├── RegisterPage.java          # Customer registration
│   │   │   ├── OpenAccountPage.java       # Open new Savings/Checking account
│   │   │   ├── AccountsOverviewPage.java  # Account balances & transaction table
│   │   │   ├── TransferFundsPage.java     # Inter-account fund transfers
│   │   │   ├── BillPayPage.java           # External bill payments
│   │   │   ├── FindTransactionsPage.java  # Search ledger by amount/date
│   │   │   ├── RequestLoanPage.java       # Loan application (Approved/Denied)
│   │   │   └── UpdateProfilePage.java     # Contact info update & verification
│   │   └── utils/
│   │       ├── ExtentManager.java         # Thread-safe ExtentReports setup
│   │       ├── LoggerUtils.java           # Log4j2 wrapper utility
│   │       └── SeleniumUtils.java         # Explicit waits, dropdowns & screenshots
│   └── test/
│       ├── java/com/
│       │   ├── base/
│       │   │   ├── BaseTest.java          # Browser setup & teardown
│       │   │   └── ExtentListener.java    # TestNG listener for reports & screenshots
│       │   └── tests/
│       │       └── ParaBankE2ETest.java   # 10 End-to-End automated test cases
│       └── resources/
│           ├── TestData/
│           │   ├── config.properties
│           │   └── ParaBankTestData.properties
│           └── log4j2.xml
├── testng.xml                             # TestNG suite configuration
└── pom.xml                                # Maven dependencies & compiler plugins