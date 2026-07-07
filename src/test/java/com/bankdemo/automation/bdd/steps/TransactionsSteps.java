package com.bankdemo.automation.bdd.steps;

import com.bankdemo.automation.bdd.context.ScenarioContext;
import com.bankdemo.automation.models.TransactionRequest;
import com.bankdemo.automation.pages.TransactionsPage;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class TransactionsSteps {

    @Autowired
    private TransactionsPage transactionsPage;

    @Autowired
    private ScenarioContext scenarioContext;

    /** Builds a transaction from the given table row and submits it. */
    @When("I create the following transaction")
    public void iCreateTheFollowingTransaction(DataTable table) {
        Map<String, String> row = table.asMaps().get(0);
        TransactionRequest request = TransactionRequest.builder()
                .type(row.get("type"))
                .fromAccount(row.get("from"))
                .toAccount(row.get("to"))
                .amount(row.get("amount"))
                .description(row.get("description"))
                .build();

        transactionsPage.createTransaction(request);
        scenarioContext.setLastCreatedTransactionDescription(request.description());
    }

    /** Checks that the transaction form is still open, meaning the submit was blocked. */
    @Then("the transaction form should remain open")
    public void theTransactionFormShouldRemainOpen() {
        Assert.assertTrue(transactionsPage.isFormStillOpen());
    }

    /** Checks that the transaction form closed, meaning the submit succeeded. */
    @Then("the transaction should be saved successfully")
    public void theTransactionShouldBeSavedSuccessfully() {
        Assert.assertTrue(transactionsPage.isFormClosed());
    }

    /** Filters the transaction list down to the given type. */
    @When("I filter transactions by type {string}")
    public void iFilterTransactionsByType(String type) {
        transactionsPage.filterByType(type);
    }

    /** Checks that the "new transaction" button is not showing. */
    @Then("the new transaction action should not be visible")
    public void theNewTransactionActionShouldNotBeVisible() {
        Assert.assertFalse(transactionsPage.isNewTransactionButtonVisible());
    }

    /** Checks that every transaction in the list matches the expected type. */
    @Then("every displayed transaction should have type {string}")
    public void everyDisplayedTransactionShouldHaveType(String expectedType) {
        List<String> mismatches = transactionsPage.getTransactionTypes().stream()
                .filter(type -> !type.equalsIgnoreCase(expectedType))
                .collect(Collectors.toList());

        Assert.assertTrue(mismatches.isEmpty(),
                "Expected only '" + expectedType + "' transactions, but also found: " + mismatches);
    }
}
