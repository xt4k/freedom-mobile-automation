package com.ylogvinov.freedom.tests.tv;

import com.ylogvinov.freedom.core.domain.AccessDecision;
import com.ylogvinov.freedom.core.domain.Channel;
import com.ylogvinov.freedom.core.domain.UserProfile;
import com.ylogvinov.freedom.core.services.ParentalControlService;
import com.ylogvinov.freedom.tests.BaseUiTest;
import com.ylogvinov.freedom.tests.testdata.ParentalControlDataProvider;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.stream.IntStream;

import static io.qameta.allure.Allure.step;
import static org.assertj.core.api.Assertions.assertThat;

public class BruteForcePinTest extends BaseUiTest {

    @Test(
            dataProvider = "firstBlockedChannelDp",
            dataProviderClass = ParentalControlDataProvider.class,
            description = "Brute force protection: after 3 incorrect PIN attempts, even correct PIN does not unlock the channel"
    )
    public void shouldBlockOverrideAfterTooManyIncorrectPinAttempts(UserProfile profile, Channel blockedChannel) {

        step("Initial check: channel with rating %s is blocked for level %s"
                .formatted(blockedChannel.rating(), profile.level()));
        AccessDecision initialDecision = service.checkAccess(profile, blockedChannel);
        assertThat(initialDecision.allowed())
                .withFailMessage("Channel with rating %s must be blocked before PIN for level %s",
                        blockedChannel.rating(), profile.level())
                .isFalse();

        IntStream.rangeClosed(1, 3).forEach(i -> {
            step("%s wrong PIN attempt for level %s".formatted(i, profile.level()));
            AccessDecision wrongPinDecision = service.overrideWithPin(profile, blockedChannel, "0000");

            assertThat(wrongPinDecision.allowed())
                    .withFailMessage("Channel must remain blocked after wrong PIN attempt %d for level %s",
                            i, profile.level())
                    .isFalse();

            assertThat(wrongPinDecision.errorMessage())
                    .withFailMessage("Before reaching max attempts, message should be 'Incorrect PIN' for level %s",
                            profile.level())
                    .contains("Incorrect PIN");
        });

        step("Now even correct PIN not unlock channel");
        AccessDecision decisionAfterCorrectPin = service.overrideWithPin(profile, blockedChannel, "1234");

        assertThat(decisionAfterCorrectPin.allowed())
                .withFailMessage("After lockout, even correct PIN must not unlock the channel for level %s",
                        profile.level())
                .isFalse();

        assertThat(decisionAfterCorrectPin.errorMessage())
                .withFailMessage("User should see lockout message after too many incorrect attempts for level %s",
                        profile.level())
                .contains("Too many incorrect PIN attempts");
    }
}
