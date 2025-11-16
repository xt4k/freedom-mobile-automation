
package com.ylogvinov.freedom.pages.locators;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class DashboardPageLocators {
    public final Locator welcomeMessage;

    public DashboardPageLocators(Page page) {
        Locators loc = new Locators(page);
        this.welcomeMessage = loc.getPageLocator("some web locator");


    }
}