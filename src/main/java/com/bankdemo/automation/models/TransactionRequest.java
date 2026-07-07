package com.bankdemo.automation.models;

public final class TransactionRequest {

    private final String type;
    private final String fromAccount;
    private final String toAccount;
    private final String amount;
    private final String description;

    private TransactionRequest(Builder builder) {
        this.type = builder.type;
        this.fromAccount = builder.fromAccount;
        this.toAccount = builder.toAccount;
        this.amount = builder.amount;
        this.description = builder.description;
    }

    /** Returns the transaction type, such as Deposit, Withdrawal, or Transfer. */
    public String type() {
        return type;
    }

    /** Returns the account the money comes from. */
    public String fromAccount() {
        return fromAccount;
    }

    /** Returns the account the money goes to. Only used for transfers. */
    public String toAccount() {
        return toAccount;
    }

    /** Returns the transaction amount. */
    public String amount() {
        return amount;
    }

    /** Returns the transaction description. */
    public String description() {
        return description;
    }

    /** Starts a new builder for a transaction request. */
    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private String type;
        private String fromAccount;
        private String toAccount;
        private String amount;
        private String description;

        /** Sets the transaction type. */
        public Builder type(String type) {
            this.type = type;
            return this;
        }

        /** Sets the account the money comes from. */
        public Builder fromAccount(String fromAccount) {
            this.fromAccount = fromAccount;
            return this;
        }

        /** Sets the account the money goes to. */
        public Builder toAccount(String toAccount) {
            this.toAccount = toAccount;
            return this;
        }

        /** Sets the transaction amount. */
        public Builder amount(String amount) {
            this.amount = amount;
            return this;
        }

        /** Sets the transaction description. */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /** Builds the transaction request. */
        public TransactionRequest build() {
            return new TransactionRequest(this);
        }
    }
}
