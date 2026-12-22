# Selenium TestNG POM Framework (Automation Exercise Course Project)

A Selenium + Java + TestNG automation framework built with the Page Object Model (POM), Maven, JSON/Excel data providers, and Extent Reports. It was originally created as a course/practice project.

> **Note:** The tests in this repository run against [automationexercise.com](https://automationexercise.com/), the public e-commerce practice site used by the course. This project is not connected to MakeMyTrip or any live travel site.

## Tech Stack

- **Language:** Java 17
- **Automation:** Selenium WebDriver 4.55
- **Test Framework:** TestNG 7.8
- **Build Tool:** Maven (Maven Wrapper included)
- **Design Pattern:** Page Object Model (POM)
- **Reporting:** Extent Reports
- **Data-Driven Testing:** JSON (default) and Excel utilities

## Project Structure

```
src/main/java
├── pages/          Page objects (Login, Product Details, Cart, Contact Us, Invoice)
└── utils/          DriverFactory, ElementUtils, ConfigReader, ExtentManager,
                    ExcelUtil, JsonUtil, ScreenshotUtil

src/main/resources
└── config.properties   browser, baseUrl, headless settings

src/test/java
├── tests/              Test classes and BaseTest (LoginTest, ProductDetailsTest,
│                       ProductCartTest, ContactUsTest, DownloadInvoiceTest)
├── dataproviders/      JsonDataProvider and ExcelDataProvider
├── model/              LoginData model
└── listeners/          TestListener (Extent Reports + failure screenshots), RetryAnalyzer

src/test/resources
├── testng.xml          Default TestNG suite
├── loginData.json      Sample login data (placeholder credentials)
└── upload-sample.txt   File used by the Contact Us test
```

## Prerequisites

- JDK 17 or newer
- Google Chrome
- Internet access (tests run against the live practice site)
- Maven is **not** required globally — use `mvnw.cmd` (Windows) or `./mvnw` (macOS/Linux)

## Setup

### 1. Configure local test credentials

`src/test/resources/loginData.json` contains placeholder credentials that will not log in. Create a local, git-ignored file with your own free [automationexercise.com](https://automationexercise.com/) account:

```bash
cp src/test/resources/loginData.json src/test/resources/loginData.local.json
```

Edit `src/test/resources/loginData.local.json`:

```json
[
  {
    "email": "your-account@example.com",
    "password": "your-password"
  }
]
```

The JSON data provider automatically prefers `loginData.local.json` over the tracked sample file. You can also override credentials with the `TEST_EMAIL` and `TEST_PASSWORD` environment variables.

### 2. Run the test suite

```powershell
# Headless (no browser window)
.\mvnw.cmd test -Dheadless=true

# Visible Chrome window
.\mvnw.cmd test
```

On macOS/Linux:

```bash
./mvnw test -Dheadless=true
```

You can also set `headless=true` permanently in `src/main/resources/config.properties`.

### 3. Run from IntelliJ IDEA

Open the repository root as a Maven project, then run `src/test/resources/testng.xml` or run an individual test class.

## Test Suite

The default suite (`src/test/resources/testng.xml`) runs:

- `tests.LoginTest` — login with valid credentials
- `tests.ProductDetailsTest` — product details on the Blue Top product page
- `tests.ProductCartTest` — add product to cart and verify quantity/checkout button
- `tests.ContactUsTest` — submit the contact form with a file upload
- `tests.DownloadInvoiceTest` — place an order and download the invoice

The framework retries failed tests a small number of times to absorb transient issues on the public demo site (heavy-load pages, ads, etc.).

## Reports and Screenshots

- **Extent Report:** `test-output/ExtentReport.html`
- **Surefire reports:** `target/surefire-reports/`
- **Failure screenshots:** `screenshots/`

## Notes

- The local `loginData.local.json` file is git-ignored and should never be committed.
- The framework was originally uploaded from a Udemy/course project and has been cleaned up and fixed for local execution.
