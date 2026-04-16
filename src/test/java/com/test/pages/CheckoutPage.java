package com.test.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class CheckoutPage {

    public Locator nombre;
    public Locator apellido;
    public Locator zipcode;
    public Locator continuar;

    public CheckoutPage(Page page) {
        this.nombre = page.locator("#first-name");
        this.apellido = page.locator("#last-name");
        this.zipcode = page.locator("#postal-code");
        this.continuar = page.locator("#continue");
    }
}
