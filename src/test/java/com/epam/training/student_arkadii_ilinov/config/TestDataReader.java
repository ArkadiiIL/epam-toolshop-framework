package com.epam.training.student_arkadii_ilinov.config;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.util.Properties;

public final class TestDataReader {
    private static final Logger LOGGER = LogManager.getLogger(TestDataReader.class);
    private static final String PROPERTIES_FILE = ConfigReader.getEnvironment() + ".properties";
    private static final Properties PROPERTIES = loadProperties();

    private TestDataReader() {
    }

    public static String getBaseUrl() {
        return readProperty("base.url");
    }

    public static String readProperty(String key) {
        String property = PROPERTIES.getProperty(key);
        if (property == null) {
            throw new IllegalStateException(
                    "Property '%s' not found in '%s'".formatted(key, PROPERTIES_FILE)
            );
        }
        return property;
    }

    private static Properties loadProperties() {
        Properties properties = new Properties();
        try (InputStream fileStream = TestDataReader.class.getClassLoader().getResourceAsStream(PROPERTIES_FILE)) {
            if (fileStream == null) {
                throw new IllegalStateException(
                        "Properties file '%s' not found in classpath".formatted(PROPERTIES_FILE)
                );
            }
            properties.load(fileStream);
            LOGGER.info("Loaded test data from '{}'", PROPERTIES_FILE);
        } catch (IOException e) {
            throw new UncheckedIOException("Failed to load properties file '%s'".formatted(PROPERTIES_FILE), e);
        }
        return properties;
    }
}
