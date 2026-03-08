package com.ecommerce.ui.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public abstract class BasePage {

    protected final Page page;

    protected BasePage(Page page) {
        this.page = page;
    }

    public void navigateTo(String url) {
        page.navigate(url);
        waitForLoad();
    }

    public void waitForLoad() {
        page.waitForLoadState();
    }

    protected Locator locator(String selector) {
        return page.locator(selector);
    }

    public byte[] takeScreenshot() {
        return page.screenshot(new Page.ScreenshotOptions().setFullPage(true));
    }

}
