package com.ylogvinov.freedom.core.config;

import org.aeonbits.owner.Config;

@Config.LoadPolicy(Config.LoadType.MERGE)
@Config.Sources({
        "system:properties",
        "system:env",
        "classpath:config/common.properties",
        "classpath:config/user.properties",
        "classpath:config/${environment}.properties"
})
public interface ProjectConfig extends Config {
    //WEB

    @Key("browser")
    String getBrowser();

    @Key("full_screen")
    @DefaultValue("false")
    boolean fullScreen();

    @Key("screen_width")
    int getScreenWidth();

    @Key("screen_height")
    int getScreenHeight();

    @Key("headless")
    boolean getHeadless();

    @Key("portal_url")
    String getPortalUrl();

    @Key("api_base_url")
    String getApiBaseUrl();

    //USERS:
    //user admin
    @Key("user_admin_login")
    String getUserAdminLogin();

    @Key("user_admin_pass")
    String getUserAdminPass();


    //srv
    @Key("environment")
    String environment();

    @Key("skip_known_bug")
    @DefaultValue("false")
    boolean skipKnownBug();

    @Key("log_level")
    String logLevel();

    @Key("login_strategy")
    @DefaultValue("api")
    String loginStrategy();

    @Key("general_timeout")
    int defaultTimeOut();

    @Key("threads_count")
    String getThreadsCount();

    @Key("parallel_mode")
    String getParallelMode();

    // TEST_RAIL
    @Key("testrail_url")
    String testrailUrl();

    @Key("testrail_username")
    String testrailUsername();

    @Key("testrail_password")
    String testrailPassword();

    @Key("testrail_export_results")
    boolean exportToTestRail();

    @Key("testrail_testRunId")
    int testRunId();

    @Key("testrail_project_name")
    String getProjectName();

    @Key("testrail_project_id")
    int getProjectId();

    @Key("allure.link.tms.pattern")
    String tmsLinkPattern();

}