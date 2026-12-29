package com.zentra.mobile.pages;

import org.openqa.selenium.By;

public class LoginPage extends BasePage {
    private final By usernameField = By.id(System.getProperty("login.usernameId", "com.example.app:id/username"));
    private final By passwordField = By.id(System.getProperty("login.passwordId", "com.example.app:id/password"));
    private final By loginButton = By.id(System.getProperty("login.buttonId", "com.example.app:id/login"));
    private final By errorMessage = By.id(System.getProperty("login.errorId", "com.example.app:id/error"));

    public boolean isLoginScreenDisplayed() {
        return isDisplayed(usernameField) && isDisplayed(passwordField);
    }

    public void enterUsername(String username) { type(usernameField, username); }
    public void enterPassword(String password) { type(passwordField, password); }
    public void submitLogin() { tap(loginButton); }

    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        submitLogin();
    }

    public String getErrorMessage() { return visible(errorMessage).getText(); }
}
