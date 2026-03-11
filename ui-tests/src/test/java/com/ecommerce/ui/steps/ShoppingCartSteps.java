package com.ecommerce.ui.steps;

import com.ecommerce.framework.config.UiProperties;
import com.ecommerce.ui.hooks.CucumberHooks;
import com.ecommerce.ui.pages.CartPage;
import com.ecommerce.ui.pages.InventoryPage;
import com.ecommerce.ui.pages.LoginPage;
import com.microsoft.playwright.Page;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class ShoppingCartSteps {

    @Autowired
    private UiProperties uiProperties;

    @Autowired
    private CucumberHooks hooks;

    private InventoryPage inventoryPage;
    private CartPage cartPage;
    private String selectedItem;

    @Given("I am logged in")
    public void iAmLoggedIn() {
        Page page = hooks.getPage();
        LoginPage loginPage = new LoginPage(page);
        loginPage.login(uiProperties.getDefaultUser(), uiProperties.getDefaultPassword());
        inventoryPage = new InventoryPage(page);
    }

    @When("I add an item to the cart")
    public void iAddAnItemToTheCart() {
        List<String> products = inventoryPage.getProducts();
        assertThat(products).isNotEmpty();
        selectedItem = products.get(0);
        inventoryPage.addToCart(selectedItem);
        cartPage = new CartPage(hooks.getPage());
        cartPage.openCart();
    }

    @Then("the cart should contain the item")
    public void theCartShouldContainTheItem() {
        assertThat(cartPage.getItems()).contains(selectedItem);
    }

    @When("I remove the item from the cart")
    public void iRemoveTheItemFromTheCart() {
        cartPage.removeItem(selectedItem);
    }

    @Then("the cart should be empty")
    public void theCartShouldBeEmpty() {
        assertThat(cartPage.getItems()).isEmpty();
    }

}
