# Selenium Automation Framework

Java-based Selenium WebDriver test automation framework built with TestNG, Page Object Model, data-driven testing, AES-128 credential encryption, and auto-generated HTML test reports. Developed for INFO6255 (Software Quality Assurance) at Northeastern University.

## About The Project

This framework automates 5 end-to-end test scenarios against Northeastern University's live web portals — Student Hub, Canvas LMS, Snell Library, and the Digital Repository Service. It handles Microsoft Azure AD SSO, NEU native login, Duo 2FA, iframes, multi-tab navigation, and dynamic dropdowns.

## Test Scenarios

| # | Scenario | Portal | Type |
|---|----------|--------|------|
| 1 | Download latest unofficial transcript | Student Hub / Banner | Positive |
| 2 | Add two calendar events | Canvas LMS | Positive |
| 3 | Reserve a study spot at Snell Library | NEU Library / LibCal | Positive |
| 4 | Download dataset from Digital Repository | DRS / Scholar OneSearch | Negative (expected to fail) |
| 5 | Update Academic Calendar filters | Student Hub / Trumba | Positive |

## Tech Stack

- **Language:** Java 11
- **Test Framework:** TestNG 7.8
- **Browser Automation:** Selenium WebDriver 4.15
- **Driver Management:** WebDriverManager 5.6 (auto-downloads ChromeDriver)
- **Data-Driven:** Apache POI 5.2 (Excel-based test data)
- **Credential Security:** AES-128 CBC encryption/decryption
- **Build Tool:** Maven
- **Reports:** Custom HTML test report generator

## Framework Architecture

```
selenium-framework/
├── src/test/java/com/automation/
│   ├── base/
│   │   └── BaseTest.java           # WebDriver setup, reusable helpers
│   ├── pages/
│   │   ├── LoginPage.java          # Microsoft SSO + NEU native login + Duo 2FA
│   │   ├── StudentHubPage.java     # Scenario 1 (transcript) & Scenario 5 (calendar)
│   │   ├── CanvasPage.java         # Scenario 2 (calendar events)
│   │   ├── LibraryPage.java        # Scenario 3 (library reservation)
│   │   └── DRSPage.java            # Scenario 4 (negative test)
│   ├── tests/
│   │   └── MasterTest.java         # Test orchestrator - all 5 scenarios
│   └── utils/
│       ├── CryptoUtil.java         # AES-128 encryption/decryption
│       ├── ExcelUtil.java          # Excel test data reader with auto-decryption
│       ├── ReportUtil.java         # HTML test report generator
│       └── ScreenshotUtil.java     # Step-by-step screenshot capture
├── TestData.xlsx                    # Encrypted test data
├── testing.xml                      # TestNG suite configuration
└── pom.xml                          # Maven dependencies
```

## Key Features

### Page Object Model (POM)
Each web portal has its own page class encapsulating locators and actions, keeping tests clean and maintainable.

### Data-Driven Testing
Test data (credentials, event details, library filters) is externalized in `TestData.xlsx`. The `ExcelUtil` reads rows by sheet name and auto-decrypts credential columns at runtime.

### AES-128 Credential Encryption
Passwords are stored encrypted in the Excel file using AES/CBC/PKCS5Padding with a 128-bit key. No plaintext credentials in the repository. `CryptoUtil` handles encryption and decryption at runtime.

### Dual Authentication Support
`LoginPage` auto-detects whether the portal uses Microsoft Azure AD SSO or NEU native login, handles both flows including Duo 2FA with automatic wait.

### Screenshot Capture
Every test step captures a before/after screenshot saved to `Screenshots/{ScenarioName}/`, providing a full visual audit trail for debugging.

### HTML Test Reports
`ReportUtil` generates a styled HTML report with test scenario name, actual vs expected results, and pass/fail status with color-coded indicators.

### Robust Element Handling
`BaseTest` includes safe-click with JavaScript fallback, custom waits, scroll helpers, multi-tab management, and form utilities to handle flaky web elements.

## Getting Started

### Prerequisites
- Java 11+
- Maven 3.6+
- Chrome browser

### Setup

1. Clone the repository:
```bash
git clone https://github.com/K-sau07/selenium-automation-framework.git
cd selenium-automation-framework
```

2. Encrypt your credentials (run once):
```bash
# Edit CryptoUtil.java main() with your credentials, then run it.
# Paste the encrypted output into TestData.xlsx
```

3. Run all tests:
```bash
mvn clean test
```

4. View report at `reports/TestReport.html`

## Author

Saurabh Kashyap — [github.com/K-sau07](https://github.com/K-sau07)

## Course

- **Course:** INFO6255 — Software Quality Assurance
- **Institution:** Northeastern University
- **Semester:** Spring 2026

## License

This project is available for educational and portfolio purposes.
