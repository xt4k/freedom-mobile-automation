package com.ylogvinov.freedom.tests.tv;

import com.ylogvinov.freedom.core.domain.AccessDecision;
import com.ylogvinov.freedom.core.domain.Channel;
import com.ylogvinov.freedom.core.domain.UserProfile;
import com.ylogvinov.freedom.tests.BaseUiTest;
import com.ylogvinov.freedom.tests.testdata.ParentalControlDataProvider;
import org.testng.annotations.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class FirstBlockedChannelPerLevelTest extends BaseUiTest {

    @Test(
            dataProvider = "firstBlockedChannelDp",
            dataProviderClass = ParentalControlDataProvider.class,
            description = "For each restricted parental level the first higher rating channel must be blocked"
    )
    public void shouldBlockFirstUnavailableRatingForEachLevel(UserProfile profile,
                                                              Channel channel) {
        AccessDecision decision = service.checkAccess(profile, channel);
        assertThat(decision.allowed())
                .withFailMessage("Channel with rating %s must be blocked for level %s",
                        channel.rating(), profile.level())
                .isFalse();
        assertThat(decision.errorMessage())
                .withFailMessage("Blocked channel for level %s must show parental control message",
                        profile.level())
                .contains("restricted");
    }
}
