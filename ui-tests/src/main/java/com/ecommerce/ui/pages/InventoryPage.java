package com.ecommerce.ui.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import java.util.List;

public class InventoryPage extends BasePage {

    // Selectors
    private static final String INVENTORY_ITEM = ".inventory_item";
    private static final String ITEM_NAME = ".inventory_item_name";
    private static final String ADD_TO_CART_BUTTON = "button";
    private static final String SORT_DROPDOWN = "[data-test=\"product_sort_container\"]";

    public InventoryPage(Page page) {
        super(page);
    }

    public List<String> getProducts() {
        return locator(ITEM_NAME).allInnerTexts();
    }

    public void addToCart(String productName) {
        Locator item = locator(INVENTORY_ITEM).filter(new Locator.FilterOptions().setHasText(productName));
        item.locator(ADD_TO_CART_BUTTON).click();
    }

    public void sortBy(String option) {
        locator(SORT_DROPDOWN).selectOption(option);
    }

}
