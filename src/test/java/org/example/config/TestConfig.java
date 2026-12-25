package org.example.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class TestConfig {
    private static final Properties PROPERTIES = loadProperties();

    public static String baseUri() {
        String environment = System.getProperty("env", "hml");
        return PROPERTIES.getProperty(environment + ".base.uri");
    }

    private static Properties loadProperties() {
        Properties properties = new Properties();
        try (InputStream input = TestConfig.class.getClassLoader()
                .getResourceAsStream("config.properties")) {
            if (input == null) {
                throw new IllegalStateException("config.properties was not found");
            }
            properties.load(input);
        } catch (IOException exception) {
            throw new IllegalStateException("Could not load config.properties", exception);
        }

        return properties;
    }
}
