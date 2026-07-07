package com.bankdemo.automation.pages;

import com.bankdemo.automation.models.LoginRequest;
import com.bankdemo.automation.pages.base.AppBasePage;
import io.github.phillmon.selenium.errors.SafeStep;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends AppBasePage {

    private static final By USERNAME_INPUT = By.cssSelector("[data-testid='username-input']");
    private static final By PASSWORD_INPUT = By.cssSelector("[data-testid='password-input']");
    private static final By SUBMIT_BUTTON = By.cssSelector("[data-testid='login-button']");
    private static final By LOGIN_ERROR_MESSAGE = By.cssSelector(
            "[data-testid='login-alert'], [data-testid='username-error'], [data-testid='password-error']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    /** Opens the given URL and waits for the page to finish loading. */
    public void navigateTo(String url) {
        SafeStep.run(driver, "LoginPage.navigateTo", () -> {
            modulars.browserActions.navigateToUrl(url, "navigateTo");
            waitForAppLoaded();
        });
    }

    /** Fills in the username and password and submits the login form. Works for both valid and invalid logins. */
    public void login(LoginRequest request) {
        SafeStep.run(driver, "LoginPage.login", () -> {
            fillUsername(request.username());
            fillPassword(request.password());
            submit();
        });
    }

    /** Returns true if a login error message is showing. */
    public boolean isLoginErrorDisplayed() {
        return waitAndCheckDisplayed(LOGIN_ERROR_MESSAGE, "login-error", "isLoginErrorDisplayed");
    }

    /** Types the username into the username field. */
    private void fillUsername(String username) {
        modulars.elementActions.typeText(USERNAME_INPUT, username, "username-input", "fillUsername");
    }

    /** Types the password into the password field. */
    private void fillPassword(String password) {
        modulars.elementActions.typeText(PASSWORD_INPUT, password, true, "password-input", "fillPassword");
    }

    /** Clicks the login button. */
    private void submit() {
        modulars.elementActions.click(SUBMIT_BUTTON, "login-button", "submit");
    }
}
