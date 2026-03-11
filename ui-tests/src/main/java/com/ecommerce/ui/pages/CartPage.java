package com.ecommerce.ui.pages;

import com.microsoft.playwright.Page;

import java.util.List;

public class CartPage extends BasePage {

    // Selectors
    private static final String CART_ITEM = ".cart_item";
    private static final String ITEM_NAME = ".inventory_item_name";
    private static final String REMOVE_BUTTON = "button";
    private static final String CHECKOUT_BUTTON = "[data-test=\"checkout\"]";
    private static final String CART_LINK = ".shopping_cart_link";

    public CartPage(Page page) {
        super(page);
    }

    public List<String> getItems() {
        return locator(CART_ITEM + " " + ITEM_NAME).allInnerTexts();
    }

    public void removeItem(String name) {
        locator(CART_ITEM).filter(new com.microsoft.playwright.Locator.FilterOptions().setHasText(name))
                .locator(REMOVE_BUTTON).click();
    }

    public void proceedToCheckout() {
        locator(CHECKOUT_BUTTON).click();
        waitForLoad();
    }

    public void openCart() {
        locator(CART_LINK).click();
        waitForLoad();
    }
}
