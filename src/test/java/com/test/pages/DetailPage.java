package com.test.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class DetailPage {

    public Locator finish;

    public DetailPage(Page page) {
        this.finish = page.locator("#finish");
    }
}
