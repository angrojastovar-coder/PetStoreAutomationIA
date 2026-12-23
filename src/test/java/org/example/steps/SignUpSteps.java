package org.example.steps;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.example.data.ScenarioAccount;
import org.example.pages.BasePage;
import org.example.pages.SignInPage;
import org.example.pages.SignUpPage;

import java.util.Map;

/** Steps of the catalogue in section 4 of the approved test cases. */
public class SignUpSteps {

    private final BasePage page;
    private final SignUpPage signUpPage;
    private final SignInPage signInPage;
    private final ScenarioAccount account;

    public SignUpSteps(BasePage page, SignUpPage signUpPage, SignInPage signInPage,
                       ScenarioAccount account) {
        this.page = page;
        this.signUpPage = signUpPage;
        this.signInPage = signInPage;
        this.account = account;
    }

    @Given("ingresa en esta URL {string}")
    public void openUrl(String url) {
        page.open(url);
    }

    @When("da clic en {string}")
    public void click(String text) {
        page.click(text);
        if (text.equals("Save Account Information")) {
            account.registrationSubmitted();
        } else if (text.equals("Login")) {
            account.signInSubmitted();
        }
    }

    @Then("ingresa a la página de registro")
    public void seeRegistrationPage() {
        page.waitForText("User Information");
    }

    @When("completa el formulario de registro con los siguientes datos:")
    public void fillRegistrationForm(DataTable data) {
        for (Map<String, String> row : data.asMaps()) {
            String field = row.get("campo");
            signUpPage.fill(field, account.registrationValue(field, row.get("valor")));
        }
    }

    @When("completa el inicio de sesión con los siguientes datos:")
    public void fillSignInForm(DataTable data) {
        for (Map<String, String> row : data.asMaps()) {
            String field = row.get("campo");
            signInPage.fill(field, account.signInValue(field, row.get("valor")));
        }
    }

    @Then("ingresa a la página de inicio {string}")
    public void seeHomePage(String url) {
        page.waitForUrl(url);
    }

    @Then("se muestra el texto {string}")
    public void seeText(String text) {
        page.waitForText(text);
        if (text.equals("Sign Out")) {
            account.signedIn();
        }
    }
}
