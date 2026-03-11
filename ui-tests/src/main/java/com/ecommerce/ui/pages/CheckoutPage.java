package com.ecommerce.ui.pages;

import com.microsoft.playwright.Page;

public class CheckoutPage extends BasePage {

    public CheckoutPage(Page page) {
        super(page);
    }

    public void fillInfo(String first, String last, String zip) {
        locator("[data-test=\"firstName\"]").fill(first);
        locator("[data-test=\"lastName\"]").fill(last);
        locator("[data-test=\"postalCode\"]").fill(zip);
        locator("[data-test=\"continue\"]").click();
        waitForLoad();
    }

    public void finish() {
        locator("[data-test=\"finish\"]").click();
        waitForLoad();
    }

    public String getConfirmation() {
        return locator(".complete-header").innerText();
    }

    public String getErrorMessage() {
        if (locator("[data-test=\"error\"]").isVisible()) {
            return locator("[data-test=\"error\"]").innerText();
        }
        return null;
    }

    public boolean verifyCheckoutError() {
        return locator("[data-test=\"error\"]").isVisible();
    }

}
