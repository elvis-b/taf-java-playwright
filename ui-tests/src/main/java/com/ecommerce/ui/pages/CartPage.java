package com.ecommerce.ui.pages;

import com.microsoft.playwright.Page;

import java.util.List;

public class CartPage extends BasePage {

    public CartPage(Page page) {
        super(page);
    }

    public List<String> getItems() {
        return locator(".cart_item .inventory_item_name").allInnerTexts();
    }

    public void removeItem(String name) {
        locator(".cart_item").filter(new com.microsoft.playwright.Locator.FilterOptions().setHasText(name))
                .locator("button").click();
    }

    public void proceedToCheckout() {
        locator("[data-test=\"checkout\"]").click();
        waitForLoad();
    }

    public void openCart() {
        locator(".shopping_cart_link").click();
        waitForLoad();
    }
}
