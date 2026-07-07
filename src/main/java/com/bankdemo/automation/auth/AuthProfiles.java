package com.bankdemo.automation.auth;

import com.bankdemo.automation.config.TestConfig;
import com.bankdemo.automation.models.LoginRequest;

public final class AuthProfiles {

    public static final String ADMIN = "admin";
    public static final String VIEWER = "viewer";

    private AuthProfiles() {
    }

    /** Returns the page to land on after logging in. */
    public static String landingUrl() {
        return TestConfig.baseUrl() + "/dashboard";
    }

    /** Builds the login details for the given profile ("admin" or "viewer"). */
    public static LoginRequest requestFor(String profile) {
        return switch (profile) {
            case ADMIN -> LoginRequest.builder()
                    .username(TestConfig.adminUsername())
                    .password(TestConfig.adminPassword())
                    .build();
            case VIEWER -> LoginRequest.builder()
                    .username(TestConfig.viewerUsername())
                    .password(TestConfig.viewerPassword())
                    .build();
            default -> throw new IllegalArgumentException("Unknown auth profile: " + profile);
        };
    }
}
