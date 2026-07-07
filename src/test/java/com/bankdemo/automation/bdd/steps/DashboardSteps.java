package com.bankdemo.automation.bdd.steps;

import com.bankdemo.automation.pages.AccountsPage;
import com.bankdemo.automation.pages.DashboardPage;
import com.bankdemo.automation.pages.TransactionsPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;

public class DashboardSteps {

    @Autowired
    private DashboardPage dashboardPage;

    private AccountsPage accountsPage;
    private TransactionsPage transactionsPage;

    /** Checks that the total balance card is showing. */
    @Then("the dashboard total balance card should be displayed")
    public void theDashboardTotalBalanceCardShouldBeDisplayed() {
        Assert.assertTrue(dashboardPage.isTotalBalanceDisplayed());
    }

    /** Checks that the recent transactions table is showing. */
    @Then("the dashboard recent transactions section should be displayed")
    public void theDashboardRecentTransactionsSectionShouldBeDisplayed() {
        Assert.assertTrue(dashboardPage.isRecentTransactionsSectionDisplayed());
    }

    /** Drags a pinned account card onto the drop zone. */
    @When("I drag a pinned account onto the drop zone")
    public void iDragAPinnedAccountOntoTheDropZone() {
        dashboardPage.dragFirstPinnedAccountToDropZone();
    }

    /** Goes to the accounts page using the nav bar. */
    @When("I navigate to accounts from the dashboard")
    public void iNavigateToAccountsFromTheDashboard() {
        accountsPage = dashboardPage.goToAccounts();
    }

    /** Goes to the transactions page using the nav bar. */
    @When("I navigate to transactions from the dashboard")
    public void iNavigateToTransactionsFromTheDashboard() {
        transactionsPage = dashboardPage.goToTransactions();
    }

    /** Opens the add-account form using the dashboard's quick action. */
    @When("I open the add account form from the dashboard")
    public void iOpenTheAddAccountFormFromTheDashboard() {
        accountsPage = dashboardPage.goToAddAccount();
    }

    /** Opens the new-transaction form using the dashboard's quick action. */
    @When("I open the new transaction form from the dashboard")
    public void iOpenTheNewTransactionFormFromTheDashboard() {
        transactionsPage = dashboardPage.goToNewTransaction();
    }

    /** Checks that we are on the accounts page. */
    @Then("I should be on the accounts page")
    public void iShouldBeOnTheAccountsPage() {
        Assert.assertTrue(accountsPage.isAccountsTableVisible());
    }

    /** Checks that we are on the transactions page. */
    @Then("I should be on the transactions page")
    public void iShouldBeOnTheTransactionsPage() {
        Assert.assertTrue(transactionsPage.isTransactionsTableVisible());
    }
}
