package com.bankdemo.automation.bdd.context;

public class ScenarioContext {

    private String lastCreatedAccountName;
    private String lastCreatedTransactionDescription;

    /** Returns the name of the account created earlier in this scenario. */
    public String getLastCreatedAccountName() {
        return lastCreatedAccountName;
    }

    /** Remembers the name of the account just created. */
    public void setLastCreatedAccountName(String lastCreatedAccountName) {
        this.lastCreatedAccountName = lastCreatedAccountName;
    }

    /** Returns the description of the transaction created earlier in this scenario. */
    public String getLastCreatedTransactionDescription() {
        return lastCreatedTransactionDescription;
    }

    /** Remembers the description of the transaction just created. */
    public void setLastCreatedTransactionDescription(String lastCreatedTransactionDescription) {
        this.lastCreatedTransactionDescription = lastCreatedTransactionDescription;
    }
}
