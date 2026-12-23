package org.example.config;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.time.Duration;
import java.util.Properties;

/** Reads config.properties. A value given on the command line wins. */
public final class TestConfig {

    private static final Properties FILE = load();

    private TestConfig() {
    }

    public static String browser() {
        return get("browser");
    }

    public static boolean headless() {
        return Boolean.parseBoolean(get("headless"));
    }

    public static Duration timeout() {
        return Duration.ofSeconds(Long.parseLong(get("timeoutSeconds")));
    }

    private static String get(String name) {
        String value = System.getProperty(name, FILE.getProperty(name));
        if (value == null) {
            throw new IllegalStateException("Missing option in config.properties: " + name);
        }
        return value.trim();
    }

    private static Properties load() {
        Properties properties = new Properties();
        try (InputStream file = TestConfig.class.getResourceAsStream("/config.properties")) {
            properties.load(file);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
        return properties;
    }
}
