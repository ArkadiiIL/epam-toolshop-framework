package com.epam.training.student_arkadii_ilinov.driver;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;


public final class DriverManager {
    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();
    private static final Logger LOGGER = LogManager.getLogger(DriverManager.class);

    private DriverManager() {
    }

    public static void setDriver(WebDriver webDriver) {
        LOGGER.info("Browser started: {}", webDriver);
        driver.set(webDriver);
    }

    public static WebDriver getDriver() {
        return driver.get();
    }

    public static void quitDriver() {
        WebDriver webDriver = driver.get();
        try {
            if (webDriver != null) {
                LOGGER.info("Closing browser: {}", webDriver);
                webDriver.quit();
            }
        } finally {
            driver.remove();
        }
    }
}
