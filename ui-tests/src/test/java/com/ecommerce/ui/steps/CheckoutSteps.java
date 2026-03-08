package com.ecommerce.ui.steps;

import com.ecommerce.framework.config.UiProperties;
import com.ecommerce.ui.hooks.CucumberHooks;
import com.ecommerce.ui.pages.CartPage;
import com.ecommerce.ui.pages.CheckoutPage;
import com.ecommerce.ui.pages.InventoryPage;
import com.ecommerce.ui.pages.LoginPage;
import com.microsoft.playwright.Page;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Step definitions for checkout scenarios.
 */

public class CheckoutSteps {

    @Autowired
    private UiProperties uiProperties;

    @Autowired
    private CucumberHooks hooks;

    private CartPage cartPage;
    private CheckoutPage checkoutPage;

    @Given("I have an item in the cart")
    public void iHaveAnItemInTheCart() {
        Page page = hooks.getPage();
        LoginPage loginPage = new LoginPage(page);
        loginPage.login(uiProperties.getDefaultUser(), uiProperties.getDefaultPassword());
        InventoryPage inventoryPage = new InventoryPage(page);
        inventoryPage.addToCart(inventoryPage.getProducts().get(0));
        cartPage = new CartPage(page);
        cartPage.openCart();
    }

    @When("I complete the checkout")
    public void iCompleteTheCheckout() {
        cartPage.proceedToCheckout();
        checkoutPage = new CheckoutPage(hooks.getPage());
        checkoutPage.fillInfo("John", "Doe", "12345");
        checkoutPage.finish();
    }

    @Then("I should see a confirmation message")
    public void iShouldSeeAConfirmationMessage() {
        String confirmation = checkoutPage.getConfirmation();
        assertThat(confirmation).isNotBlank();
    }
}

