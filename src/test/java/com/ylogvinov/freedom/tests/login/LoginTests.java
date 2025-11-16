package com.ylogvinov.freedom.tests.login;


import com.ylogvinov.freedom.pages.DashboardPage;
import com.ylogvinov.freedom.pages.LoginPage;
import com.ylogvinov.freedom.tests.BaseUiTest;
import org.assertj.core.api.Assertions;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginTests extends BaseUiTest {

    @Test(description = "Valid user can login with correct username and password")
    public void LoginHappyPathTest() {
        DashboardPage dashboardPage = new LoginPage(page())
                .open()
                .signInAs("validUser", "validPassword");

        Assertions.assertThat(dashboardPage.getWelcomeMessage())
                .withFailMessage("Check success login message")
                .containsIgnoringCase("welcome");
    }

    @DataProvider
    public Object[][] invalidCredentialsDp() {
        return new Object[][]{
                {"", "validPassword", "Username is required"},
                {"validUser", "", "Password is required"},
                {"invalidUser", "validPassword", "Invalid username or password"},
                {"validUser", "wrongPassword", "Invalid username or password"}
        };
    }

    @Test(dataProvider = "invalidCredentialsDp",
            description = "Invalid username/password combinations should show proper error messages")
    public void shouldShowErrorForInvalidCredentials(String username,
                                                     String password,
                                                     String expectedErrorMessage) {
        new LoginPage(page()).open()
                .signInAs(username, password);

        Assertions.assertThat(new LoginPage(page()).getErrorMessage())
                .withFailMessage("Check error message for invalid login attempt")
                .containsIgnoringCase(expectedErrorMessage);
    }
}
