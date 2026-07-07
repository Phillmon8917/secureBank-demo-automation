package com.bankdemo.automation.bdd.steps;

import com.bankdemo.automation.config.TestConfig;
import com.bankdemo.automation.models.LoginRequest;
import com.bankdemo.automation.pages.DashboardPage;
import com.bankdemo.automation.pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;

public class LoginSteps {

    @Autowired
    private LoginPage loginPage;

    @Autowired
    private DashboardPage dashboardPage;

    /** Opens the login page. */
    @Given("I am on the bank login page")
    public void iAmOnTheBankLoginPage() {
        loginPage.navigateTo(TestConfig.baseUrl());
    }

    /** Logs in with the given username and password. */
    @When("I log in with username {string} and password {string}")
    public void iLogInWithUsernameAndPassword(String username, String password) {
        loginPage.login(LoginRequest.builder()
                .username(username)
                .password(password)
                .build());
    }

    /** Checks that we landed on the dashboard, logged in. */
    @Then("I should be logged in successfully")
    public void iShouldBeLoggedInSuccessfully() {
        Assert.assertTrue(dashboardPage.isLoggedIn(), "Expected to land on the dashboard, logged in");
    }

    /** Checks that a login error message is showing. */
    @Then("I should see a login error")
    public void iShouldSeeALoginError() {
        Assert.assertTrue(loginPage.isLoginErrorDisplayed(), "Expected a login error message to be displayed");
    }
}
