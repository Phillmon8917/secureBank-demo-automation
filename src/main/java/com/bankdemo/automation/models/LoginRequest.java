package com.bankdemo.automation.models;

public final class LoginRequest {

    private final String username;
    private final String password;

    private LoginRequest(Builder builder) {
        this.username = builder.username;
        this.password = builder.password;
    }

    /** Returns the username to log in with. */
    public String username() {
        return username;
    }

    /** Returns the password to log in with. */
    public String password() {
        return password;
    }

    /** Starts a new builder for a login request. */
    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private String username;
        private String password;

        /** Sets the username. */
        public Builder username(String username) {
            this.username = username;
            return this;
        }

        /** Sets the password. */
        public Builder password(String password) {
            this.password = password;
            return this;
        }

        /** Builds the login request. */
        public LoginRequest build() {
            return new LoginRequest(this);
        }
    }
}
