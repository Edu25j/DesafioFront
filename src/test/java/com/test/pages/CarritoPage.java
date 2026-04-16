package com.test.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class CarritoPage {

    public Locator checkout;

    public CarritoPage(Page page) {
        this.checkout = page.locator("#checkout");

    }
}
