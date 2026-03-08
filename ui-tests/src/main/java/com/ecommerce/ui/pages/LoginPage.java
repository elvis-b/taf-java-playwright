package com.ecommerce.ui.pages;

import com.microsoft.playwright.Page;

public class LoginPage extends BasePage {

    public LoginPage(Page page) {
        super(page);
    }

    public void login(String username, String password) {
        locator("#user-name").fill(username);
        locator("#password").fill(password);
        locator("#login-button").click();
        waitForLoad();
    }

    public String getErrorMessage() {
        if (locator("[data-test=\"error\"]").isVisible()) {
            return locator("[data-test=\"error\"]").innerText();
        }
        return null;
    }

    public boolean verifyLoginError() {
        return locator("[data-test=\"error\"]").isVisible();
    }


}
