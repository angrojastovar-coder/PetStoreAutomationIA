package org.example.pages;

import org.example.driver.Browser;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.Map;

/** Registration form, /account/new. Field names come from section 2.1 of the test cases. */
public class SignUpPage extends BasePage {

    private static final Map<String, String> TEXT_FIELDS = Map.ofEntries(
            Map.entry("User ID", "username"),
            Map.entry("New password", "password"),
            Map.entry("Repeat password", "repeatedPassword"),
            Map.entry("First name", "firstName"),
            Map.entry("Last name", "lastName"),
            Map.entry("Email", "email"),
            Map.entry("Phone", "phone"),
            Map.entry("Address 1", "address1"),
            Map.entry("Address 2", "address2"),
            Map.entry("City", "city"),
            Map.entry("State", "state"),
            Map.entry("Zip", "zip"),
            Map.entry("Country", "country"));

    private static final Map<String, String> LISTS = Map.of(
            "Language Preference", "languagePreference",
            "Favourite Category", "favouriteCategoryId");

    private static final Map<String, String> CHECKBOXES = Map.of(
            "Enable MyList", "listOption",
            "Enable MyBanner", "bannerOption");

    public SignUpPage(Browser browser) {
        super(browser);
    }

    public void fill(String label, String value) {
        if (TEXT_FIELDS.containsKey(label)) {
            type(By.name(TEXT_FIELDS.get(label)), value);
        } else if (LISTS.containsKey(label)) {
            new Select(visible(By.name(LISTS.get(label)))).selectByValue(value);
        } else if (CHECKBOXES.containsKey(label)) {
            setCheckbox(By.name(CHECKBOXES.get(label)), value);
        } else {
            throw new IllegalArgumentException("Campo desconocido en el formulario de registro: " + label);
        }
    }

    private void setCheckbox(By locator, String value) {
        boolean checked = switch (value) {
            case "marcado" -> true;
            case "desmarcado" -> false;
            default -> throw new IllegalArgumentException("Una casilla solo admite marcado o desmarcado: " + value);
        };
        WebElement checkbox = visible(locator);
        if (checkbox.isSelected() != checked) {
            checkbox.click();
        }
    }
}
