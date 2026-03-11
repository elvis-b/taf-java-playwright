package com.ecommerce.ui.pages;

import com.microsoft.playwright.Page;

public class CheckoutPage extends BasePage {

    // Selectors
    private static final String FIRST_NAME_INPUT = "[data-test=\"firstName\"]";
    private static final String LAST_NAME_INPUT = "[data-test=\"lastName\"]";
    private static final String POSTAL_CODE_INPUT = "[data-test=\"postalCode\"]";
    private static final String CONTINUE_BUTTON = "[data-test=\"continue\"]";
    private static final String FINISH_BUTTON = "[data-test=\"finish\"]";
    private static final String CONFIRMATION_HEADER = ".complete-header";
    private static final String ERROR_MESSAGE = "[data-test=\"error\"]";

    public CheckoutPage(Page page) {
        super(page);
    }

    public void fillInfo(String first, String last, String zip) {
        locator(FIRST_NAME_INPUT).fill(first);
        locator(LAST_NAME_INPUT).fill(last);
        locator(POSTAL_CODE_INPUT).fill(zip);
        locator(CONTINUE_BUTTON).click();
        waitForLoad();
    }

    public void finish() {
        locator(FINISH_BUTTON).click();
        waitForLoad();
    }

    public String getConfirmation() {
        return locator(CONFIRMATION_HEADER).innerText();
    }

    public String getErrorMessage() {
        if (locator(ERROR_MESSAGE).isVisible()) {
            return locator(ERROR_MESSAGE).innerText();
        }
        return null;
    }

    public boolean verifyCheckoutError() {
        return locator(ERROR_MESSAGE).isVisible();
    }

}
