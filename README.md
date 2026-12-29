# Appium Java POM Framework

Maven-based Android mobile automation starter using Java 17, Appium, UiAutomator2, TestNG and Page Object Model.

## Stack
- Java 17 and Maven
- Appium Java Client
- Selenium WebDriver
- TestNG
- UiAutomator2

## Prerequisites
Install JDK 17+, Maven, Node.js and Appium 2. Install the driver with `appium driver install uiautomator2`, then start the server using `appium`.

## Run
Configure the Android device and Appium server in the project configuration, then run `mvn clean test`.

Keep device-specific settings and credentials out of source control.