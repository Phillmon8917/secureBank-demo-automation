package com.bankdemo.automation.driver;

public enum BrowserType {
    CHROME,
    FIREFOX,
    EDGE;

    /** Turns a text value like "chrome" into a BrowserType. Falls back to Chrome if the value is missing or unknown. */
    public static BrowserType fromString(String value) {
        if (value == null || value.isBlank()) {
            return CHROME;
        }
        try {
            return BrowserType.valueOf(value.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            return CHROME;
        }
    }
}
