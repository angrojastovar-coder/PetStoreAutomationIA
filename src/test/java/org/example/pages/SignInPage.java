package org.example.pages;

import org.example.driver.Browser;
import org.openqa.selenium.By;

import java.util.Map;

/** Sign In form, /account. Field names come from section 2.2 of the test cases. */
public class SignInPage extends BasePage {

    private static final Map<String, String> FIELDS = Map.of(
            "Username", "username",
            "Password", "password");

    public SignInPage(Browser browser) {
        super(browser);
    }

    public void fill(String label, String value) {
        String name = FIELDS.get(label);
        if (name == null) {
            throw new IllegalArgumentException("Campo desconocido en el inicio de sesión: " + label);
        }
        type(By.name(name), value);
    }
}
