package org.example.driver;

import org.example.config.TestConfig;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.util.Map;

/** The browser of one scenario. Cucumber creates one per scenario. */
public class Browser {

    // The browser's own password pop-ups would cover the page
    private static final Map<String, Object> NO_PASSWORD_POPUPS = Map.of(
            "credentials_enable_service", false,
            "profile.password_manager_enabled", false,
            "profile.password_manager_leak_detection", false);

    private WebDriver driver;

    public void open() {
        boolean headless = TestConfig.headless();
        driver = switch (TestConfig.browser()) {
            case "chrome" -> {
                ChromeOptions options = new ChromeOptions();
                options.setExperimentalOption("prefs", NO_PASSWORD_POPUPS);
                options.addArguments("--window-size=1366,900");
                if (headless) {
                    options.addArguments("--headless=new");
                }
                yield new ChromeDriver(options);
            }
            case "edge" -> {
                EdgeOptions options = new EdgeOptions();
                options.setExperimentalOption("prefs", NO_PASSWORD_POPUPS);
                options.addArguments("--window-size=1366,900");
                if (headless) {
                    options.addArguments("--headless=new");
                }
                yield new EdgeDriver(options);
            }
            case "firefox" -> {
                FirefoxOptions options = new FirefoxOptions();
                if (headless) {
                    options.addArguments("-headless");
                }
                yield new FirefoxDriver(options);
            }
            default -> throw new IllegalArgumentException(
                    "browser must be chrome, edge or firefox, but it is: " + TestConfig.browser());
        };
        driver.manage().timeouts().pageLoadTimeout(TestConfig.timeout().multipliedBy(4));
    }

    public WebDriver driver() {
        return driver;
    }

    public void close() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
