package com.bankdemo.automation.bdd.steps;

import com.bankdemo.automation.bdd.context.ScenarioContext;
import com.bankdemo.automation.models.AccountRequest;
import com.bankdemo.automation.pages.AccountsPage;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;

import java.util.Map;

public class AccountsSteps {

    @Autowired
    private AccountsPage accountsPage;

    @Autowired
    private ScenarioContext scenarioContext;

    /** Builds an account from the given table row and creates it. */
    @When("I create the following account")
    public void iCreateTheFollowingAccount(DataTable table) {
        Map<String, String> row = table.asMaps().get(0);
        AccountRequest request = AccountRequest.builder()
                .name(row.get("name"))
                .type(row.get("type"))
                .openingBalance(row.get("balance"))
                .build();

        accountsPage.createAccount(request);
        scenarioContext.setLastCreatedAccountName(request.name());
    }

    /** Checks that the account we just created is listed. */
    @Then("the account should appear in the accounts list")
    public void theAccountShouldAppearInTheAccountsList() {
        Assert.assertTrue(accountsPage.getAccountNames().contains(scenarioContext.getLastCreatedAccountName()));
    }

    /** Checks that an account validation error message is showing. */
    @Then("I should see an account validation error")
    public void iShouldSeeAnAccountValidationError() {
        Assert.assertTrue(accountsPage.isValidationErrorDisplayed());
    }

    /** Checks that no edit buttons are showing in the accounts table. */
    @Then("no account edit actions should be visible")
    public void noAccountEditActionsShouldBeVisible() {
        Assert.assertFalse(accountsPage.hasAnyEditActionsVisible());
    }
}
