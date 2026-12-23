package org.example.pages;

import org.example.config.TestConfig;
import org.example.driver.Browser;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/** Actions and checks that work on any page of the store. */
public class BasePage {

    private final Browser browser;

    public BasePage(Browser browser) {
        this.browser = browser;
    }

    public void open(String url) {
        driver().get(url);
    }

    /** Clicks the link or button that shows exactly this text. */
    public void click(String text) {
        String quoted = "\"" + text + "\"";
        By linkOrButton = By.xpath("//a[normalize-space()=" + quoted + "]"
                + " | //button[normalize-space()=" + quoted + "]"
                + " | //input[(@type='submit' or @type='button') and @value=" + quoted + "]");
        waiting("No se puede dar clic en \"" + text + "\"")
                .until(ExpectedConditions.elementToBeClickable(linkOrButton)).click();
    }

    public void waitForText(String text) {
        waiting("La página no muestra el texto \"" + text + "\"")
                .until(ExpectedConditions.textToBePresentInElementLocated(By.tagName("body"), text));
    }

    public void waitForUrl(String url) {
        waiting("La dirección de la página no es \"" + url + "\"")
                .until(ExpectedConditions.urlToBe(url));
    }

    protected WebElement visible(By locator) {
        return waiting("No se ve el elemento " + locator)
                .until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected void type(By locator, String value) {
        WebElement field = visible(locator);
        field.clear();
        field.sendKeys(value);
    }

    protected WebDriver driver() {
        return browser.driver();
    }

    private WebDriverWait waiting(String errorMessage) {
        WebDriverWait wait = new WebDriverWait(driver(), TestConfig.timeout());
        wait.withMessage(() -> errorMessage + ". Dirección actual: " + driver().getCurrentUrl());
        return wait;
    }
}
