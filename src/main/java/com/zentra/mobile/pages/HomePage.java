package com.zentra.mobile.pages;

import org.openqa.selenium.By;

public class HomePage extends BasePage {
    private final By homeTitle = By.id(System.getProperty("home.titleId", "com.example.app:id/home_title"));

    public boolean isHomeScreenDisplayed() {
        return isDisplayed(homeTitle);
    }

    public String getHomeTitle() {
        return visible(homeTitle).getText();
    }
}
