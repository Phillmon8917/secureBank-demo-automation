package com.bankdemo.automation.pages.base;

import io.github.phillmon.selenium.base.BasePage;
import io.github.phillmon.selenium.base.PageModularOptions;
import io.github.phillmon.selenium.modulars.element.ElementActionException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.List;

public abstract class AppBasePage extends BasePage {

    private static final By NAV_DASHBOARD = By.cssSelector("[data-testid='nav-dashboard']");
    private static final By NAV_ACCOUNTS = By.cssSelector("[data-testid='nav-accounts']");
    private static final By NAV_TRANSACTIONS = By.cssSelector("[data-testid='nav-transactions']");
    private static final By SKELETON_CARD = By.cssSelector("[data-testid='skeleton-card']");

    protected AppBasePage(WebDriver driver) {
        super(driver);
    }

    protected AppBasePage(WebDriver driver, PageModularOptions options) {
        super(driver, options);
    }

    /** Waits for the page's loading skeleton to disappear and for the page to finish loading. */
    protected void waitForAppLoaded() {
        if (modulars.elementActions.isPresent(SKELETON_CARD, "skeleton-card", "waitForAppLoaded")) {
            modulars.loadingIndicatorActions.waitForToDisappear(SKELETON_CARD, "skeleton-card", "waitForAppLoaded");
        }
        modulars.browserActions.waitForDocumentReady(java.time.Duration.ofSeconds(30));
    }

    /** Clicks a link in the top navigation bar. */
    protected void clickNav(By navLocator, String elementName, String methodName) {
        modulars.elementActions.click(navLocator, elementName, methodName);
    }

    /** Opens a dropdown and picks the option that matches the given text. */
    protected void selectRadixOption(By triggerLocator, String triggerName, String optionText, String methodName) {
        modulars.elementActions.click(triggerLocator, triggerName, methodName);
        By optionLocator = By.xpath("//*[@role='option'][contains(normalize-space(), '" + optionText + "')]");
        modulars.elementActions.click(optionLocator, "option:" + optionText, methodName);
    }

    /** Returns the locator for the Dashboard nav link. */
    protected By navDashboardLocator() {
        return NAV_DASHBOARD;
    }

    /** Returns the locator for the Accounts nav link. */
    protected By navAccountsLocator() {
        return NAV_ACCOUNTS;
    }

    /** Returns the locator for the Transactions nav link. */
    protected By navTransactionsLocator() {
        return NAV_TRANSACTIONS;
    }

    /** Reads the text of every element matching the given locator. */
    protected List<String> readAllText(By locator, String elementName, String methodName) {
        return modulars.elementActions.getAllText(locator, elementName, methodName);
    }

    /** Waits for an element to show up, returning true if it does and false if it never appears. */
    protected boolean waitAndCheckDisplayed(By locator, String elementName, String methodName) {
        try {
            modulars.elementActions.getText(locator, elementName, methodName);
            return true;
        } catch (ElementActionException notDisplayed) {
            return false;
        }
    }
}
