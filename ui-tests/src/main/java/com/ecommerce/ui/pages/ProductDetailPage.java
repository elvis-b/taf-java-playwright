package com.ecommerce.ui.pages;

import com.microsoft.playwright.Page;

public class ProductDetailPage extends BasePage {

    public ProductDetailPage(Page page) {
        super(page);
    }

    public String getTitle() {
        return locator(".inventory_details_name").innerText();
    }

    public String getPrice() {
        return locator(".inventory_details_price").innerText();
    }

    public void addToCart() {
        locator("[data-test=\"add-to-cart\"]").click();
    }

}
