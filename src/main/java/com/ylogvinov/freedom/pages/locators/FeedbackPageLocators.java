
package com.ylogvinov.freedom.pages.locators;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class FeedbackPageLocators {

    public final Locator nameInput;
    public final Locator emailInput;
    public final Locator messageTextArea;
    public final Locator sendButton;
    public final Locator confirmationMessage;
    public final Locator validationErrors;

    public FeedbackPageLocators(Page page) {
        Locators loc = new Locators(page);
        this.nameInput = loc.getPageLocator("some web locator");
        this.emailInput = loc.getPageLocator("some web locator");
        this.messageTextArea = loc.getPageLocator("some web locator");
        this.sendButton = loc.getPageLocator("some web locator");
        this.confirmationMessage = loc.getPageLocator("some web locator");
        this.validationErrors = loc.getPageLocator("some web locator");

    }
}