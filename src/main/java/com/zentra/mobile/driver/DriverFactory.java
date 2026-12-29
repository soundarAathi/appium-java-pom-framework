package com.zentra.mobile.driver;

import com.zentra.mobile.config.ConfigReader;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.net.URI;
import java.time.Duration;

public final class DriverFactory {
    private static final ThreadLocal<AppiumDriver> DRIVER = new ThreadLocal<>();
    private DriverFactory() {}

    public static void initializeDriver() {
        if (DRIVER.get() != null) return;
        if (!"Android".equalsIgnoreCase(ConfigReader.platformName())) {
            throw new IllegalArgumentException("This sample DriverFactory currently configures Android only.");
        }

        UiAutomator2Options options = new UiAutomator2Options()
            .setDeviceName(ConfigReader.deviceName())
            .setAutomationName(ConfigReader.automationName())
            .setNoReset(ConfigReader.noReset())
            .setNewCommandTimeout(Duration.ofSeconds(120));

        if (!ConfigReader.udid().isBlank()) options.setUdid(ConfigReader.udid());

        if (!ConfigReader.appPath().isBlank()) {
            options.setApp(ConfigReader.appPath());
        } else {
            if (!ConfigReader.appPackage().isBlank()) options.setAppPackage(ConfigReader.appPackage());
            if (!ConfigReader.appActivity().isBlank()) options.setAppActivity(ConfigReader.appActivity());
        }

        try {
            DRIVER.set(new AndroidDriver(URI.create(ConfigReader.appiumServerUrl()).toURL(), options));
        } catch (Exception e) {
            throw new IllegalStateException("Unable to create Appium Android session. Check Appium server, device and app config.", e);
        }
    }

    public static AppiumDriver getDriver() {
        AppiumDriver driver = DRIVER.get();
        if (driver == null) throw new IllegalStateException("Appium session is not initialized. Check Cucumber hooks.");
        return driver;
    }

    public static void quitDriver() {
        AppiumDriver driver = DRIVER.get();
        try {
            if (driver != null) driver.quit();
        } finally {
            DRIVER.remove();
        }
    }
}
