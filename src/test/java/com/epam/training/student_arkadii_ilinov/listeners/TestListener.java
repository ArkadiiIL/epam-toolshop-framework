package com.epam.training.student_arkadii_ilinov.listeners;

import com.epam.training.student_arkadii_ilinov.driver.DriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TestListener implements ITestListener {
    private static final Logger LOGGER = LogManager.getLogger(TestListener.class);

    @Override
    public void onTestStart(ITestResult result) {
        LOGGER.info("Starting test: {}", result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        LOGGER.info("Test passed: {}", result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        LOGGER.error("Test failed: {}", result.getName(), result.getThrowable());
        saveScreenshot(result.getName());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        LOGGER.warn("Test skipped: {}", result.getName());
    }

    private void saveScreenshot(String testName) {
        WebDriver driver = DriverManager.getDriver();
        if (driver == null) {
            LOGGER.warn("Screenshot not taken: no browser for test {}", testName);
            return;
        }
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));
        Path path = Path.of("target", "screenshots", "%s_%s.png".formatted(testName, timestamp));
        try {
            byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            Files.createDirectories(path.getParent());
            Files.write(path, screenshot);
            LOGGER.info("Screenshot saved: {}", path.toAbsolutePath());
        } catch (IOException | WebDriverException e) {
            LOGGER.error("Failed to save screenshot for test {}", testName, e);
        }
    }
}
