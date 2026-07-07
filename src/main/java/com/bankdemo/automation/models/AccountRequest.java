package com.bankdemo.automation.models;

public final class AccountRequest {

    private final String name;
    private final String type;
    private final String openingBalance;

    private AccountRequest(Builder builder) {
        this.name = builder.name;
        this.type = builder.type;
        this.openingBalance = builder.openingBalance;
    }

    /** Returns the account name. */
    public String name() {
        return name;
    }

    /** Returns the account type, such as Savings or Checking. */
    public String type() {
        return type;
    }

    /** Returns the opening balance for the account. */
    public String openingBalance() {
        return openingBalance;
    }

    /** Starts a new builder for an account request. */
    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private String name;
        private String type;
        private String openingBalance;

        /** Sets the account name. */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /** Sets the account type. */
        public Builder type(String type) {
            this.type = type;
            return this;
        }

        /** Sets the opening balance. */
        public Builder openingBalance(String openingBalance) {
            this.openingBalance = openingBalance;
            return this;
        }

        /** Builds the account request. */
        public AccountRequest build() {
            return new AccountRequest(this);
        }
    }
}
