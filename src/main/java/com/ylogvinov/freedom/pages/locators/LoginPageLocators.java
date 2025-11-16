package com.ylogvinov.freedom.pages.locators;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class LoginPageLocators {

    public final Locator usernameInput;
    public final Locator passwordInput;
    public final Locator signInButton;
    public final Locator errorMessage;
    public final Locator successMessage;

    public LoginPageLocators(Page page) {
        Locators loc = new Locators(page);
        this.usernameInput = loc.getPageLocator("some web locator");
        this.passwordInput = loc.getPageLocator("some web locator");
        this.signInButton = loc.getPageLocator("some web locator");
        this.errorMessage = loc.getPageLocator("some web locator");
        this.successMessage = loc.getPageLocator("some web locator");

    }
}