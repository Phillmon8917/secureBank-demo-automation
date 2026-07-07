package com.bankdemo.automation.pages;

import com.bankdemo.automation.models.TransactionRequest;
import com.bankdemo.automation.pages.base.AppBasePage;
import io.github.phillmon.selenium.errors.SafeStep;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.List;
import java.util.stream.Collectors;

public class TransactionsPage extends AppBasePage {

    private static final By NEW_TRANSACTION_BUTTON = By.cssSelector("[data-testid='new-transaction-button']");
    private static final By TRANSACTION_TYPE_SELECT = By.cssSelector("[data-testid='transaction-type-select']");
    private static final By FROM_ACCOUNT_SELECT = By.cssSelector("[data-testid='from-account-select']");
    private static final By TO_ACCOUNT_SELECT = By.cssSelector("[data-testid='to-account-select']");
    private static final By AMOUNT_INPUT = By.cssSelector("[data-testid='transaction-amount-input']");
    private static final By DESCRIPTION_INPUT = By.cssSelector("[data-testid='transaction-description-input']");
    private static final By SUBMIT_TRANSACTION_BUTTON = By.cssSelector("[data-testid='submit-transaction-button']");
    private static final By TRANSACTION_FORM = By.cssSelector("[data-testid='transaction-form']");
    private static final By TRANSACTION_ROW_TYPE = By.cssSelector("[data-testid='transaction-type']");
    private static final By TYPE_FILTER_SELECT = By.cssSelector("[data-testid='filter-transaction-type-select']");
    private static final By TRANSACTIONS_TABLE = By.cssSelector("[data-testid='transactions-table']");

    private static final String TRANSFER = "Transfer";

    public TransactionsPage(WebDriver driver) {
        super(driver);
    }

    /** Fills in the new-transaction form and submits it. Works for both valid and invalid data. */
    public void createTransaction(TransactionRequest request) {
        SafeStep.run(driver, "TransactionsPage.createTransaction", () -> {
            selectType(request.type());
            selectFromAccount(request.fromAccount());
            if (TRANSFER.equalsIgnoreCase(request.type())) {
                selectToAccount(request.toAccount());
            }
            fillAmount(request.amount());
            fillDescription(request.description());
            submit();
        });
    }

    /** Returns true if the transaction form has closed, meaning the submit succeeded. */
    public boolean isFormClosed() {
        return SafeStep.run(driver, "TransactionsPage.isFormClosed", () -> {
            try {
                modulars.elementActions.waitForInvisibility(TRANSACTION_FORM, "transaction-form", "isFormClosed");
                return true;
            } catch (io.github.phillmon.selenium.modulars.element.ElementActionException notClosed) {
                return false;
            }
        });
    }

    /** Returns true if the transaction form is still open, meaning the submit was blocked. */
    public boolean isFormStillOpen() {
        return waitAndCheckDisplayed(TRANSACTION_FORM, "transaction-form", "isFormStillOpen");
    }

    /** Returns true if the "new transaction" button is showing. */
    public boolean isNewTransactionButtonVisible() {
        return waitAndCheckDisplayed(NEW_TRANSACTION_BUTTON, "new-transaction-button", "isNewTransactionButtonVisible");
    }

    /** Returns true if the transactions table is showing. */
    public boolean isTransactionsTableVisible() {
        return waitAndCheckDisplayed(TRANSACTIONS_TABLE, "transactions-table", "isTransactionsTableVisible");
    }

    /** Filters the transaction list down to the given type. */
    public void filterByType(String type) {
        SafeStep.run(driver, "TransactionsPage.filterByType", () ->
                selectRadixOption(TYPE_FILTER_SELECT, "filter-transaction-type-select", type, "filterByType"));
    }

    /** Returns the type of every transaction listed in the table. */
    public List<String> getTransactionTypes() {
        return SafeStep.run(driver, "TransactionsPage.getTransactionTypes", () ->
                readAllText(TRANSACTION_ROW_TYPE, "transaction-type", "getTransactionTypes")
                        .stream()
                        .map(String::trim)
                        .collect(Collectors.toList()));
    }

    /** Picks the transaction type from the dropdown. */
    private void selectType(String type) {
        selectRadixOption(TRANSACTION_TYPE_SELECT, "transaction-type-select", type, "selectType");
    }

    /** Picks the source account from the dropdown. */
    private void selectFromAccount(String account) {
        selectRadixOption(FROM_ACCOUNT_SELECT, "from-account-select", account, "selectFromAccount");
    }

    /** Picks the destination account from the dropdown. */
    private void selectToAccount(String account) {
        selectRadixOption(TO_ACCOUNT_SELECT, "to-account-select", account, "selectToAccount");
    }

    /** Types the transaction amount. */
    private void fillAmount(String amount) {
        modulars.elementActions.typeText(AMOUNT_INPUT, amount, "transaction-amount-input", "fillAmount");
    }

    /** Types the transaction description. */
    private void fillDescription(String description) {
        modulars.elementActions.typeText(DESCRIPTION_INPUT, description, "transaction-description-input", "fillDescription");
    }

    /** Clicks the submit button. */
    private void submit() {
        modulars.elementActions.click(SUBMIT_TRANSACTION_BUTTON, "submit-transaction-button", "submit");
    }
}
