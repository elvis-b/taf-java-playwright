package com.ecommerce.ui.steps;

import com.ecommerce.framework.config.UiProperties;
import com.ecommerce.ui.pages.InventoryPage;
import com.ecommerce.ui.pages.LoginPage;
import com.ecommerce.ui.hooks.CucumberHooks;
import com.microsoft.playwright.Page;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.springframework.beans.factory.annotation.Autowired;

import static org.assertj.core.api.Assertions.assertThat;

public class LoginSteps {

    @Autowired
    private UiProperties uiProperties;

    @Autowired
    private CucumberHooks hooks;

    private InventoryPage inventoryPage;
    private LoginPage loginPage;

    @When("I log in with valid credentials")
    public void iLogInWithValidCredentials() {
        Page page = hooks.getPage();
        loginPage = new LoginPage(page);
        loginPage.login(uiProperties.getDefaultUser(), uiProperties.getDefaultPassword());
        inventoryPage = new InventoryPage(page);
    }

    @When("I log in with username {string} and password {string}")
    public void iLogInWithUsernameAndPassword(String username, String password) {
        loginPage = new LoginPage(hooks.getPage());
        loginPage.login(username, password);
    }

    @Then("I should see the inventory page")
    public void iShouldSeeTheInventoryPage() {
        assertThat(inventoryPage.getProducts()).isNotEmpty();
    }

    @Then("I should see a login error message")
    public void iShouldSeeALoginErrorMessage() {
        assertThat(loginPage.verifyLoginError())
                .as("Expected a login error to be visible")
                .isTrue();
        assertThat(loginPage.getErrorMessage()).isNotBlank();
    }
}
