package com.ylogvinov.freedom.tests.tv;

import com.ylogvinov.freedom.core.domain.AccessDecision;
import com.ylogvinov.freedom.core.domain.Channel;
import com.ylogvinov.freedom.core.domain.UserProfile;
import com.ylogvinov.freedom.tests.BaseUiTest;
import com.ylogvinov.freedom.tests.testdata.ParentalControlDataProvider;
import org.testng.annotations.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class ParentalControlHappyPathTest extends BaseUiTest {

    @Test(
            dataProviderClass = ParentalControlDataProvider.class,
            dataProvider = "allowedChannelsDp",
            description = "Happy path: channel rating <= limit or OFF: channel is allowed")
    public void shouldAllowChannelWhenRatingIsWithinLimitTest(UserProfile profile,
                                                              Channel channel,
                                                              String scenarioDescription) {
        AccessDecision decision = service.checkAccess(profile, channel);
        assertThat(decision.allowed())
                .withFailMessage("Channel should be allowed: %s", scenarioDescription)
                .isTrue();
        assertThat(decision.errorMessage())
                .withFailMessage("No error message expected for allowed content")
                .isNull();
    }
}
