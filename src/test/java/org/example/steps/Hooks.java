package org.example.steps;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.example.data.AccountLog;
import org.example.data.ScenarioAccount;
import org.example.driver.Browser;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

/** Opens a clean browser before each scenario; afterwards saves the account used and closes it. */
public class Hooks {

    private final Browser browser;
    private final AccountLog accountLog;
    private final ScenarioAccount account;

    public Hooks(Browser browser, AccountLog accountLog, ScenarioAccount account) {
        this.browser = browser;
        this.accountLog = accountLog;
        this.account = account;
    }

    @Before
    public void prepare() {
        accountLog.prepare();
        browser.open();
    }

    @After
    public void finish(Scenario scenario) {
        try {
            account.save(testCase(scenario), !scenario.isFailed());
            if (scenario.isFailed() && browser.driver() != null) {
                byte[] picture = ((TakesScreenshot) browser.driver()).getScreenshotAs(OutputType.BYTES);
                scenario.attach(picture, "image/png", "Página al momento del fallo");
            }
        } finally {
            browser.close();
        }
    }

    private static String testCase(Scenario scenario) {
        return scenario.getSourceTagNames().stream()
                .filter(tag -> tag.startsWith("@TC-"))
                .map(tag -> tag.substring(1))
                .findFirst()
                .orElse(scenario.getName());
    }
}
