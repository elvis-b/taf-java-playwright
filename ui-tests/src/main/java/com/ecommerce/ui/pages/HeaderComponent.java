package com.ecommerce.ui.pages;

import com.microsoft.playwright.Page;

public class HeaderComponent extends BasePage{

    public HeaderComponent(Page page) {
        super(page);
    }

    public String getCartCount() {
        if (locator(".shopping_cart_badge").isVisible()) {
            return locator(".shopping_cart_badge").innerText();
        }
        return "0";
    }

    public void openMenu() {
        locator("#react-burger-menu-btn").click();
    }

    public void logout() {
        openMenu();
        locator("#logout_sidebar_link").click();
        waitForLoad();
    }

}
