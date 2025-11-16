package com.ylogvinov.freedom.pages;

import com.microsoft.playwright.Page;
import com.ylogvinov.freedom.pages.locators.LoginPageLocators;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class LoginPage extends BasePage<LoginPage> {

    private static final String LOGIN_URL = "https://example.com/login"; // TODO: replace with real URL

    private final LoginPageLocators loc;

    public LoginPage(Page page) {
        super(page);
        this.loc = new LoginPageLocators(page);
    }

    public LoginPage open() {
        open("/login");
        return this;
    }

    public LoginPage typeUsername(String username) {
        loc.usernameInput.fill(username);
        return this;
    }

    public LoginPage typePassword(String password) {
        loc.passwordInput.fill(password);
        return this;
    }

    public DashboardPage clickSignIn() {
        loc.signInButton.click();
        return new DashboardPage(page);
    }

    public DashboardPage signInAs(String username, String password) {
        typeUsername(username);
        typePassword(password);
       return clickSignIn();
    }

    public String getErrorMessage() {
        return loc.errorMessage.textContent();
    }

    public String getSuccessMessage() {
        return loc.successMessage.textContent();
    }
}
