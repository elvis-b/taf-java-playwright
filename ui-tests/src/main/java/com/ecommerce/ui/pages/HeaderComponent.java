package com.ecommerce.ui.pages;

import com.microsoft.playwright.Page;

public class HeaderComponent extends BasePage {

    // Selectors
    private static final String CART_BADGE = ".shopping_cart_badge";
    private static final String MENU_BUTTON = "#react-burger-menu-btn";
    private static final String LOGOUT_LINK = "#logout_sidebar_link";

    public HeaderComponent(Page page) {
        super(page);
    }

    public String getCartCount() {
        if (locator(CART_BADGE).isVisible()) {
            return locator(CART_BADGE).innerText();
        }
        return "0";
    }

    public void openMenu() {
        locator(MENU_BUTTON).click();
    }

    public void logout() {
        openMenu();
        locator(LOGOUT_LINK).click();
        waitForLoad();
    }

}
