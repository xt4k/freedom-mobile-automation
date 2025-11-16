package com.ylogvinov.freedom.pages;

import com.microsoft.playwright.Page;
import com.ylogvinov.freedom.pages.locators.DashboardPageLocators;

public class DashboardPage extends BasePage<DashboardPage> {

    private final DashboardPageLocators loc;


    public DashboardPage(Page page) {
        super(page);
        this.loc = new DashboardPageLocators(page);
    }

    public String getWelcomeMessage() {
        return loc.welcomeMessage.textContent();
    }

}
