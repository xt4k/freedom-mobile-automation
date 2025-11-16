package com.ylogvinov.freedom.tests.tv;

import com.ylogvinov.freedom.core.domain.AccessDecision;
import com.ylogvinov.freedom.core.domain.Channel;
import com.ylogvinov.freedom.core.domain.UserProfile;
import com.ylogvinov.freedom.tests.BaseUiTest;
import com.ylogvinov.freedom.tests.testdata.ParentalControlDataProvider;
import org.testng.annotations.Test;

import static io.qameta.allure.Allure.step;
import static org.assertj.core.api.Assertions.assertThat;

public class ParentalControlPinOverrideTest extends BaseUiTest {

    @Test(
            dataProvider = "firstBlockedChannelDp",
            dataProviderClass = ParentalControlDataProvider.class,
            description = "Blocked channel becomes allowed after correct parental PIN and stays unlocked for the session"
    )
    public void shouldUnlockBlockedChannelAfterCorrectPin(UserProfile profile, Channel blockedChannel) {

        step("Initial check: channel is blocked for level %s".formatted(profile.level()));
        AccessDecision initialDecision = service.checkAccess(profile, blockedChannel);

        assertThat(initialDecision.allowed())
                .withFailMessage("Channel with rating %s must be blocked before PIN for level %s",
                        blockedChannel.rating(), profile.level())
                .isFalse();

        assertThat(initialDecision.errorMessage())
                .withFailMessage("Blocked channel must show parental control message for level %s",
                        profile.level())
                .contains("restricted");

        step("Parent enters correct PIN for profile %s".formatted(profile.level()));
        AccessDecision decisionAfterPin = service.overrideWithPin(profile, blockedChannel, "1234");

        assertThat(decisionAfterPin.allowed())
                .withFailMessage("After correct PIN the channel with rating %s must be allowed for level %s",
                        blockedChannel.rating(), profile.level())
                .isTrue();

        assertThat(decisionAfterPin.errorMessage())
                .withFailMessage("No error message is expected after successful PIN override for level %s",
                        profile.level())
                .isNull();

        step("Second attempt in the same session without PIN");
        AccessDecision decisionInSameSession = service.checkAccess(profile, blockedChannel);

        assertThat(decisionInSameSession.allowed())
                .withFailMessage("Channel should remain unlocked for the active session for level %s",
                        profile.level())
                .isTrue();
    }
}
