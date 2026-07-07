package com.bankdemo.automation.pages;

import com.bankdemo.automation.pages.base.AppBasePage;
import io.github.phillmon.selenium.errors.SafeStep;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashboardPage extends AppBasePage {

    private static final By LOGOUT_BUTTON = By.cssSelector("[data-testid='logout-button']");
    private static final By TOTAL_BALANCE_CARD = By.cssSelector("[data-testid='total-balance-card']");
    private static final By ACCOUNTS_COUNT_CARD = By.cssSelector("[data-testid='accounts-count-card']");
    private static final By TRANSACTIONS_COUNT_CARD = By.cssSelector("[data-testid='transactions-count-card']");
    private static final By QUICK_ADD_ACCOUNT = By.cssSelector("[data-testid='quick-add-account']");
    private static final By QUICK_NEW_TRANSACTION = By.cssSelector("[data-testid='quick-new-transaction']");
    private static final By QUICK_VIEW_ACCOUNTS = By.cssSelector("[data-testid='quick-view-accounts']");
    private static final By RECENT_TRANSACTIONS_TABLE = By.cssSelector("[data-testid='recent-transactions-table']");
    private static final By DROP_ZONE = By.cssSelector("[data-testid='drop-zone']");
    private static final By FIRST_DRAGGABLE_ACCOUNT = By.cssSelector("[data-testid^='draggable-account-']");

    public DashboardPage(WebDriver driver) {
        super(driver);
    }

    /** Returns true if the dashboard shows we are logged in. */
    public boolean isLoggedIn() {
        return waitAndCheckDisplayed(LOGOUT_BUTTON, "logout-button", "isLoggedIn");
    }

    /** Returns true if the total balance card is showing. */
    public boolean isTotalBalanceDisplayed() {
        return waitAndCheckDisplayed(TOTAL_BALANCE_CARD, "total-balance-card", "isTotalBalanceDisplayed");
    }

    /** Returns true if the recent transactions table is showing. */
    public boolean isRecentTransactionsSectionDisplayed() {
        return waitAndCheckDisplayed(RECENT_TRANSACTIONS_TABLE, "recent-transactions-table", "isRecentTransactionsSectionDisplayed");
    }

    /** Clicks Accounts in the nav bar and returns the accounts page. */
    public AccountsPage goToAccounts() {
        SafeStep.run(driver, "DashboardPage.goToAccounts", () ->
                modulars.elementActions.click(navAccountsLocator(), "nav-accounts", "goToAccounts"));
        return new AccountsPage(driver);
    }

    /** Clicks Transactions in the nav bar and returns the transactions page. */
    public TransactionsPage goToTransactions() {
        SafeStep.run(driver, "DashboardPage.goToTransactions", () ->
                modulars.elementActions.click(navTransactionsLocator(), "nav-transactions", "goToTransactions"));
        return new TransactionsPage(driver);
    }

    /** Clicks the quick "add account" action and returns the accounts page with the form already open. */
    public AccountsPage goToAddAccount() {
        SafeStep.run(driver, "DashboardPage.goToAddAccount", () ->
                modulars.elementActions.click(QUICK_ADD_ACCOUNT, "quick-add-account", "goToAddAccount"));
        return new AccountsPage(driver);
    }

    /** Clicks the quick "new transaction" action and returns the transactions page with the form already open. */
    public TransactionsPage goToNewTransaction() {
        SafeStep.run(driver, "DashboardPage.goToNewTransaction", () ->
                modulars.elementActions.click(QUICK_NEW_TRANSACTION, "quick-new-transaction", "goToNewTransaction"));
        return new TransactionsPage(driver);
    }

    /** Drags one element onto another. */
    public void dragAndDropCard(By source, By target) {
        SafeStep.run(driver, "DashboardPage.dragAndDropCard", () ->
                modulars.mouseActions.dragAndDropSlowly(source, "dashboard-card-source", target, "dashboard-card-target", 10, "dragAndDropCard"));
    }

    /** Drags the first pinned account card onto the drop zone. */
    public void dragFirstPinnedAccountToDropZone() {
        dragAndDropCard(FIRST_DRAGGABLE_ACCOUNT, DROP_ZONE);
    }

    /** Clicks the logout button. */
    public void logout() {
        SafeStep.run(driver, "DashboardPage.logout", () ->
                modulars.elementActions.click(LOGOUT_BUTTON, "logout-button", "logout"));
    }
}
