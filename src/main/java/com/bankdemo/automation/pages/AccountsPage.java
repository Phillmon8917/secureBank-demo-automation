package com.bankdemo.automation.pages;

import com.bankdemo.automation.models.AccountRequest;
import com.bankdemo.automation.pages.base.AppBasePage;
import io.github.phillmon.selenium.errors.SafeStep;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.List;
import java.util.stream.Collectors;

public class AccountsPage extends AppBasePage {

    private static final By ACCOUNT_NAME_INPUT = By.cssSelector("[data-testid='account-name-input']");
    private static final By ACCOUNT_TYPE_SELECT = By.cssSelector("[data-testid='account-type-select']");
    private static final By INITIAL_BALANCE_INPUT = By.cssSelector("[data-testid='initial-balance-input']");
    private static final By SAVE_ACCOUNT_BUTTON = By.cssSelector("[data-testid='save-account-button']");
    private static final By VALIDATION_ALERT = By.cssSelector("[role='alert']");
    private static final By ACCOUNT_NAME_CELL = By.cssSelector("[data-testid='account-name']");
    private static final By ACCOUNTS_TABLE = By.cssSelector("[data-testid='accounts-table']");
    private static final By EDIT_ACCOUNT_BUTTON = By.cssSelector("[data-testid^='edit-account-']");

    public AccountsPage(WebDriver driver) {
        super(driver);
    }

    /** Fills in the add-account form and saves it. Works for both valid and invalid data. */
    public void createAccount(AccountRequest request) {
        SafeStep.run(driver, "AccountsPage.createAccount", () -> {
            fillAccountName(request.name());
            selectAccountType(request.type());
            fillOpeningBalance(request.openingBalance());
            saveAccount();
        });
    }

    /** Returns true if a validation error message is showing. */
    public boolean isValidationErrorDisplayed() {
        return waitAndCheckDisplayed(VALIDATION_ALERT, "validation-alert", "isValidationErrorDisplayed");
    }

    /** Returns true if the accounts table is showing. */
    public boolean isAccountsTableVisible() {
        return waitAndCheckDisplayed(ACCOUNTS_TABLE, "accounts-table", "isAccountsTableVisible");
    }

    /** Returns true if at least one edit button is showing in the accounts table. */
    public boolean hasAnyEditActionsVisible() {
        return SafeStep.run(driver, "AccountsPage.hasAnyEditActionsVisible", () ->
                modulars.elementActions.isPresent(EDIT_ACCOUNT_BUTTON, "edit-account-button", "hasAnyEditActionsVisible"));
    }

    /** Returns the names of every account listed in the table. */
    public List<String> getAccountNames() {
        return SafeStep.run(driver, "AccountsPage.getAccountNames", () ->
                readAllText(ACCOUNT_NAME_CELL, "account-name", "getAccountNames")
                        .stream()
                        .map(String::trim)
                        .collect(Collectors.toList()));
    }

    /** Types the account name, unless it is blank (so a missing name naturally triggers a required-field error). */
    private void fillAccountName(String name) {
        if (name != null && !name.isBlank()) {
            modulars.elementActions.typeText(ACCOUNT_NAME_INPUT, name, "account-name-input", "fillAccountName");
        }
    }

    /** Picks the account type from the dropdown. */
    private void selectAccountType(String type) {
        selectRadixOption(ACCOUNT_TYPE_SELECT, "account-type-select", type, "selectAccountType");
    }

    /** Types the opening balance. */
    private void fillOpeningBalance(String openingBalance) {
        modulars.elementActions.typeText(INITIAL_BALANCE_INPUT, openingBalance, "initial-balance-input", "fillOpeningBalance");
    }

    /** Clicks the save button. */
    private void saveAccount() {
        modulars.elementActions.click(SAVE_ACCOUNT_BUTTON, "save-account-button", "saveAccount");
    }
}
