package com.ylogvinov.freedom.tests;

import com.microsoft.playwright.Page;
import com.ylogvinov.freedom.core.browser.PlaywrightFactory;
import com.ylogvinov.freedom.core.services.ParentalControlService;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public abstract class BaseUiTest {
    protected ParentalControlService service;

    @BeforeClass
    public void preparationStep() {
        service = new ParentalControlService("1234", 3);
    }


    @BeforeMethod
    public void setUp() {
        PlaywrightFactory.init();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        PlaywrightFactory.cleanup();
    }

    protected Page page() {
        return PlaywrightFactory.page();
    }
}
