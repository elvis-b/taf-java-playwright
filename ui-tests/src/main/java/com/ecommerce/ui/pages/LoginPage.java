package com.ecommerce.ui.pages;

import com.microsoft.playwright.Page;

public class LoginPage extends BasePage {

    // Selectors
    private static final String USERNAME_INPUT = "#user-name";
    private static final String PASSWORD_INPUT = "#password";
    private static final String LOGIN_BUTTON = "#login-button";
    private static final String ERROR_MESSAGE = "[data-test=\"error\"]";

    public LoginPage(Page page) {
        super(page);
    }

    public void login(String username, String password) {
        locator(USERNAME_INPUT).fill(username);
        locator(PASSWORD_INPUT).fill(password);
        locator(LOGIN_BUTTON).click();
        waitForLoad();
    }

    public String getErrorMessage() {
        if (locator(ERROR_MESSAGE).isVisible()) {
            return locator(ERROR_MESSAGE).innerText();
        }
        return null;
    }

    public boolean verifyLoginError() {
        return locator(ERROR_MESSAGE).isVisible();
    }


}
