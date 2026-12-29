# Appium Java BDD Cucumber Maven Framework

A sample Android UI automation framework using **Java 17, Appium Java Client, Cucumber BDD, Maven and Page Object Model**. The repository contains a configurable sample login flow.

## Technology stack

- Java 17
- Appium Java Client 9
- Android UiAutomator2
- Cucumber 7 / Gherkin
- Maven
- JUnit Platform Suite
- Allure Cucumber adapter
- GitHub Actions

## Project structure

```text
├── .github/workflows/appium-cucumber.yml
├── src
│   ├── main/java/com/zentra/mobile
│   │   ├── config/ConfigReader.java
│   │   ├── driver/DriverFactory.java
│   │   └── pages/
│   │       ├── BasePage.java
│   │       ├── LoginPage.java
│   │       └── HomePage.java
│   └── test
│       ├── java/com/zentra/mobile
│       │   ├── hooks/Hooks.java
│       │   ├── runner/RunCucumberTest.java
│       │   └── stepdefinitions/LoginSteps.java
│       └── resources/
│           ├── features/login.feature
│           └── cucumber.properties
├── .env.example
├── .gitignore
└── pom.xml
```

## Prerequisites

- JDK 17+
- Maven 3.8+
- Android Studio / Android SDK
- Android emulator or physical Android device
- Appium 2 server with UiAutomator2 driver

## Install Appium

```bash
npm install -g appium
appium driver install uiautomator2
appium --address 127.0.0.1 --port 4723
```

Check device connectivity in another terminal:

```bash
adb devices
```

## Configure the application

Copy `.env.example` to `.env` as a reference, then pass the configuration as Maven system properties or environment variables. Place your own authorized APK at `apps/sample-app.apk`; APKs are excluded from Git.

Example run with a local APK and Android emulator:

```bash
mvn clean test \
  -Dapp=apps/sample-app.apk \
  -DdeviceName="Android Emulator" \
  -Dudid=emulator-5554
```

You may instead target an already installed app by leaving `-Dapp` empty and supplying `-DappPackage` and `-DappActivity`. Ensure these values and the Appium server URL match your environment.

## Run tests

```bash
# Run all Cucumber scenarios
mvn clean test

# Run smoke scenarios
mvn clean test -Dcucumber.filter.tags="@smoke"

# Run negative scenarios
mvn clean test -Dcucumber.filter.tags="@negative"

# Override Appium server
mvn clean test -Dappium.url=http://127.0.0.1:4723
```

## Sample application contract

The sample uses Android resource IDs by default:
- Username: `com.example.app:id/username`
- Password: `com.example.app:id/password`
- Login button: `com.example.app:id/login`
- Error message: `com.example.app:id/error`
- Home title: `com.example.app:id/home_title`

These are placeholders. Replace them with the actual resource IDs from your AUT using Appium Inspector or the page source. The Gherkin sample credentials are also placeholders and must be changed to match your test app.

## Framework responsibilities

- **ConfigReader:** system property and environment-based configuration.
- **DriverFactory:** creates and manages an AndroidDriver session using ThreadLocal storage.
- **Page Object Model:** keeps locators and UI actions inside reusable page classes.
- **Feature files:** describe user journeys in Gherkin.
- **Step definitions:** connect business steps to page-object methods.
- **Hooks:** create the driver before each scenario, attach a screenshot on failure, and quit the session.
- **Runner:** discovers Cucumber features and configures HTML, JSON, JUnit and Allure reporting.

## Reports

Cucumber reports are generated under `target/`:
- `cucumber-report.html`
- `cucumber.json`
- `cucumber.xml`

Allure results are written to `allure-results/`. Generate an Allure report with the Allure CLI after installing it locally.

## CI

GitHub Actions performs Maven test-source compilation on pushes and pull requests. An Android device and a real AUT APK are not configured in the hosted runner, so this workflow does not claim to execute the mobile scenarios.

## Security

Do not commit production credentials, private APKs, access tokens, device-specific secrets or customer data. Use environment variables or CI secrets for sensitive values.

This is a starter sample and requires a compatible Android app exposing the configured resource IDs before functional scenarios can pass.
