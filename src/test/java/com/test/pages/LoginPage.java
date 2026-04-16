package com.test.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class LoginPage {

    public Locator userInput;
    public Locator passInput;
    public Locator loginButton;
    public Locator errorMessage;

    public LoginPage(Page page) {
        this.userInput = page.locator("#user-name");
        this.passInput = page.locator("#password");
        this.loginButton = page.locator("#login-button");
        this.errorMessage = page.locator("h3[data-test='error']");
    }
}
