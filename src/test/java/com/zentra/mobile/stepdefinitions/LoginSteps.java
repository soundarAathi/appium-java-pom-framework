package com.zentra.mobile.stepdefinitions;

import com.zentra.mobile.pages.HomePage;
import com.zentra.mobile.pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.junit.jupiter.api.Assertions;

public class LoginSteps {
    private LoginPage loginPage;
    private HomePage homePage;

    @Given("the mobile application is launched")
    public void applicationIsLaunched() {
        loginPage = new LoginPage();
        homePage = new HomePage();
        Assertions.assertTrue(loginPage.isLoginScreenDisplayed(),
            "Login screen should be visible after app launch");
    }

    @When("the user enters username {string} and password {string}")
    public void userEntersCredentials(String username, String password) {
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
    }

    @When("the user taps the login button")
    public void userTapsLogin() {
        loginPage.submitLogin();
    }

    @When("the user logs in with username {string} and password {string}")
    public void userLogsIn(String username, String password) {
        loginPage.login(username, password);
    }

    @Then("the home screen should be displayed")
    public void homeScreenIsDisplayed() {
        Assertions.assertTrue(homePage.isHomeScreenDisplayed(),
            "Home screen should be displayed after successful login");
    }

    @Then("the login error should contain {string}")
    public void loginErrorShouldContain(String expected) {
        Assertions.assertTrue(loginPage.getErrorMessage().contains(expected),
            "Expected login error to contain: " + expected);
    }
}
