package com.epam.training.student_arkadii_ilinov.driver;

import java.util.Arrays;
import java.util.Locale;

public enum BrowserType {
    CHROME,
    FIREFOX,
    EDGE;

    public static BrowserType fromString(String browser) {
        if (browser == null || browser.isBlank()) {
            throw new IllegalArgumentException(
                    "Browser is not set. Supported: %s".formatted(supportedBrowsers())
            );
        }
        try {
            return valueOf(browser.strip().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException e) {
            String message = "Unknown browser '%s'. Supported: %s".formatted(browser, supportedBrowsers());
            throw new IllegalArgumentException(message, e);
        }
    }

    private static String supportedBrowsers() {
        return Arrays.toString(values());
    }
}
