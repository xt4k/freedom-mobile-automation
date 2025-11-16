package com.ylogvinov.freedom.core.browser;


import com.microsoft.playwright.*;

public final class PlaywrightFactory {

    private static final ThreadLocal<Playwright> PLAYWRIGHT = new ThreadLocal<>();
    private static final ThreadLocal<Browser> BROWSER = new ThreadLocal<>();
    private static final ThreadLocal<BrowserContext> CONTEXT = new ThreadLocal<>();
    private static final ThreadLocal<Page> PAGE = new ThreadLocal<>();

    private PlaywrightFactory() {
    }

    public static void init() {
        Playwright playwright = Playwright.create();

        Browser browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions()
                        .setHeadless(true) // set to false for local debug
        );

        Browser.NewContextOptions contextOptions = new Browser.NewContextOptions()
                .setViewportSize(1280, 720);

        BrowserContext context = browser.newContext(contextOptions);
        Page page = context.newPage();

        PLAYWRIGHT.set(playwright);
        BROWSER.set(browser);
        CONTEXT.set(context);
        PAGE.set(page);
    }

    public static Page page() {
        Page page = PAGE.get();
        if (page == null) {
            throw new IllegalStateException("Playwright Page is not initialized. Call init() first.");
        }
        return page;
    }

    public static void cleanup() {
        Page page = PAGE.get();
        if (page != null) {
            page.close();
        }

        BrowserContext context = CONTEXT.get();
        if (context != null) {
            context.close();
        }

        Browser browser = BROWSER.get();
        if (browser != null) {
            browser.close();
        }

        Playwright playwright = PLAYWRIGHT.get();
        if (playwright != null) {
            playwright.close();
        }

        PAGE.remove();
        CONTEXT.remove();
        BROWSER.remove();
        PLAYWRIGHT.remove();
    }
}
