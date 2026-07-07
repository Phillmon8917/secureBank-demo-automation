package com.bankdemo.automation.config;

import io.github.phillmon.selenium.utils.env.EnvLoader;

public final class TestConfig {

    private TestConfig() {
    }

    /** Returns the admin username from the environment. */
    public static String adminUsername() {
        return EnvLoader.getAdminUsername();
    }

    /** Returns the admin password from the environment. */
    public static String adminPassword() {
        return EnvLoader.getAdminPassword();
    }

    /** Returns the viewer username from the environment. */
    public static String viewerUsername() {
        return EnvLoader.get("VIEWER_USERNAME");
    }

    /** Returns the viewer password from the environment. */
    public static String viewerPassword() {
        return EnvLoader.get("VIEWER_PASSWORD");
    }

    /** Returns the base URL of the site under test. */
    public static String baseUrl() {
        return EnvLoader.getUrl();
    }

    /** Returns which browser to run tests in. */
    public static String browser() {
        return EnvLoader.get("BROWSER");
    }

    /** Returns whether the browser should run headless (no visible window). */
    public static boolean headless() {
        return Boolean.parseBoolean(EnvLoader.get("HEADLESS"));
    }
}
