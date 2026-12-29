package com.zentra.mobile.config;

public final class ConfigReader {
    private ConfigReader() {}

    public static String get(String key, String fallback) {
        String value = System.getProperty(key);
        if (value == null || value.isBlank()) value = System.getenv(key.replace('.', '_').toUpperCase());
        return value == null || value.isBlank() ? fallback : value;
    }

    public static String appiumServerUrl() {
        return get("appium.url", "http://127.0.0.1:4723");
    }

    public static String platformName() { return get("platformName", "Android"); }
    public static String automationName() { return get("automationName", "UiAutomator2"); }
    public static String deviceName() { return get("deviceName", "Android Emulator"); }
    public static String udid() { return get("udid", ""); }
    public static String appPath() { return get("app", "apps/sample-app.apk"); }
    public static String appPackage() { return get("appPackage", ""); }
    public static String appActivity() { return get("appActivity", ""); }
    public static boolean noReset() { return Boolean.parseBoolean(get("noReset", "false")); }
}
