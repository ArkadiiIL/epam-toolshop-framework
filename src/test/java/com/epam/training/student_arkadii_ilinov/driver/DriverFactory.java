package com.epam.training.student_arkadii_ilinov.driver;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public final class DriverFactory {
    private static final int DEFAULT_WIDTH = 1920;
    private static final int DEFAULT_HEIGHT = 1080;

    private DriverFactory() {
    }

    public static WebDriver createDriver(BrowserType browserType) {
        return applyWindowSize(
                switch (browserType) {
                    case CHROME -> createChromeDriver();
                    case FIREFOX -> createFirefoxDriver();
                    case EDGE -> createEdgeDriver();
                }
        );
    }

    private static WebDriver createChromeDriver() {
        return new ChromeDriver();
    }

    private static WebDriver createFirefoxDriver() {
        return new FirefoxDriver();
    }

    private static WebDriver createEdgeDriver() {
        return new EdgeDriver();
    }

    private static WebDriver applyWindowSize(WebDriver driver) {
        driver.manage().window().setSize(new Dimension(DEFAULT_WIDTH, DEFAULT_HEIGHT));
        return driver;
    }
}
