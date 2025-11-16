package com.ylogvinov.freedom.core.config;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.net.URI;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class ConfigConst {
    public static final ProjectConfig CONFIG = ConfigLoader.getInstance().getConfig();

    //USERS
    public static final String USER_ADMIN_LOGIN = CONFIG.getUserAdminLogin();
    public static final String USER_ADMIN_PASSWORD = CONFIG.getUserAdminPass();

    public static final String PORTAL_URL = CONFIG.getPortalUrl();
    public static final String PORTAL_ENV = CONFIG.environment();
    public static final String DOMAIN = URI.create(PORTAL_URL).getHost();
    public static final String LOGO_FOR_API_LOGIN = PORTAL_URL + "some-logo.png";
    // Child pages
    public static final String DASHBOARD_PAGE = PORTAL_URL + "/app/dashboard";
    public static final String EQUIPMENT_PAGE = PORTAL_URL + "/app/equipment";
    public static final String API_BASE_URL = CONFIG.getApiBaseUrl();
    public static final boolean FULLSCREEN = CONFIG.fullScreen();
    // DYNAMIC BROWSER & ENVIRONMENT CHOICE
    public static final Boolean HEADLESS_MODE = CONFIG.getHeadless();
    public static final String BROWSER = CONFIG.getBrowser();
    public static final int SCREEN_WIDTH = CONFIG.getScreenWidth();
    public static final int SCREEN_HEIGHT = CONFIG.getScreenHeight();
    public static final double TIME_OUT = CONFIG.defaultTimeOut() * 1_000d;
    public static final String LOG_LEVEL = CONFIG.logLevel();
    public static final String LOGIN_STRATEGY = CONFIG.loginStrategy();
    public static final String PARALLEL_MODE = CONFIG.getParallelMode();
    public static final String THREADS_COUNT = CONFIG.getThreadsCount();
    public static final String SCREENSHOT_FILE_LOCATION = "./src/test/resources/screenshots/";
    public static final String IMAGE_FORMAT = ".png";

    public static final String FEEDBACK_URL = "/app/feedback"; ;
}