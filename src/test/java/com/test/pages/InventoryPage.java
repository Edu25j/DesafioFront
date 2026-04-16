package com.test.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class InventoryPage {

    public Locator productsTitle;
    public Locator itemsCards;
    public Locator carrito;

    public InventoryPage(Page page) {
        this.productsTitle = page.locator("span.title");
        this.itemsCards = page.locator("div.inventory_item");
        this.carrito = page.locator("div.shopping_cart_container");
    }
}
