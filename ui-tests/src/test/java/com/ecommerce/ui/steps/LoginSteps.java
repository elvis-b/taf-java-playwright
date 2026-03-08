package com.ecommerce.ui.steps;

import com.ecommerce.framework.config.UiProperties;
import com.ecommerce.ui.pages.InventoryPage;
import com.ecommerce.ui.pages.LoginPage;
import com.ecommerce.ui.hooks.CucumberHooks;
import com.microsoft.playwright.Page;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import static org.assertj.core.api.Assertions.assertThat;

public class LoginSteps {

    @Autowired
    private UiProperties uiProperties;

    @Autowired
    private CucumberHooks hooks;

    private InventoryPage inventoryPage;

    @When("I log in with valid credentials")
    public void iLogInWithValidCredentials() {
        Page page = hooks.getPage();
        LoginPage loginPage = new LoginPage(page);
        loginPage.login(uiProperties.getDefaultUser(), uiProperties.getDefaultPassword());
        inventoryPage = new InventoryPage(page);
    }

    @Then("I should see the inventory page")
    public void iShouldSeeTheInventoryPage() {
        assertThat(inventoryPage.getProducts()).isNotEmpty();
    }

}
