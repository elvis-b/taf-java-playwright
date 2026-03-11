package com.ecommerce.ui.pages;

import com.microsoft.playwright.Page;

public class ProductDetailPage extends BasePage {

    // Selectors
    private static final String PRODUCT_TITLE = ".inventory_details_name";
    private static final String PRODUCT_PRICE = ".inventory_details_price";
    private static final String ADD_TO_CART_BUTTON = "[data-test=\"add-to-cart\"]";

    public ProductDetailPage(Page page) {
        super(page);
    }

    public String getTitle() {
        return locator(PRODUCT_TITLE).innerText();
    }

    public String getPrice() {
        return locator(PRODUCT_PRICE).innerText();
    }

    public void addToCart() {
        locator(ADD_TO_CART_BUTTON).click();
    }

}
