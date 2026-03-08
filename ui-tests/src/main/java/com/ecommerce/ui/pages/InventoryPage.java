package com.ecommerce.ui.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import java.util.List;

public class InventoryPage extends BasePage {

    public InventoryPage(Page page) {
        super(page);
    }

    public List<String> getProducts() {
        return locator(".inventory_item_name").allInnerTexts();
    }

    public void addToCart(String productName) {
        Locator item = locator(".inventory_item").filter(new Locator.FilterOptions().setHasText(productName));
        item.locator("button").click();
    }

    public void sortBy(String option) {
        locator("[data-test=\"product_sort_container\"]").selectOption(option);
    }

}
