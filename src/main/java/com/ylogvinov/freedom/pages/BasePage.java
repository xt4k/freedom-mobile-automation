package com.ylogvinov.freedom.pages;


import com.microsoft.playwright.Page;
import com.ylogvinov.freedom.core.config.ConfigConst;
import com.ylogvinov.freedom.pages.locators.BasePageLocators;
import lombok.extern.slf4j.Slf4j;

/**
 * Portal base page: shared UI components (left menu, breadcrumbs, toast),
 * loader waits, and API synchronization helpers.
 *
 * @param <P> concrete page type
 */
@Slf4j
public abstract class BasePage<P extends BasePage<P>> {

    /**
     * Common root-level locators.
     */
    protected final BasePageLocators baseLocators;
    protected final Page page;

    protected BasePage(Page page) {
        this.page = page;
        this.baseLocators = new BasePageLocators(page);
    }

    protected P open(String relativePath) {
        page.navigate(ConfigConst.PORTAL_URL + relativePath);
        return self();
    }

    @SuppressWarnings("unchecked")
    protected P self() {
        return (P) this;
    }
}