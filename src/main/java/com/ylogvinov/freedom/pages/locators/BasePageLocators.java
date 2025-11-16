package com.ylogvinov.freedom.pages.locators;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

/**
 * Contains locators used across all portal pages.
 * Acts as a centralized holder for common elements that indicate the main app layout is present.
 * Instantiated with a {@link Page} and provides typed access to portal-wide selectors.
 */
public class BasePageLocators {
    public final Page page;

    /**
     * The main layout container for the portal.
     * Its presence typically indicates that the user is logged in and the portal is loaded.
     */
    public final Locator portalBaseElement;
    public final Locator pageTitleBreadCrumb;
    public final Locator loader;
    public final Locator userAccountLink;
    public final Locator userAccountSettingsMenu;

    /**
     * Initializes the common portal locators using the provided Playwright Page instance.
     *
     * @param page the Playwright Page instance used to resolve locators
     */
    public BasePageLocators(Page page) {
        this.page = page;
        Locators locators = new Locators(page);
        this.portalBaseElement = locators.getPageLocator("some web locator");
        this.pageTitleBreadCrumb = locators.getPageLocator("some web locator");
        this.loader = locators.getPageLocator("some web locator");
        this.userAccountLink = locators.getPageLocator("some web locator");
        this.userAccountSettingsMenu = locators.getPageLocator("some web locator");
    }
}
