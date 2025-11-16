package com.ylogvinov.freedom.tests.testdata;

import com.ylogvinov.freedom.core.domain.Channel;
import com.ylogvinov.freedom.core.domain.ParentalControlLevel;
import com.ylogvinov.freedom.core.domain.Rating;
import com.ylogvinov.freedom.core.domain.UserProfile;
import lombok.experimental.UtilityClass;
import org.testng.annotations.DataProvider;

@UtilityClass
public final class ParentalControlDataProvider {

    /**
     * Provides, for each restricted parental level,
     * the first channel rating that must be blocked:
     * KIDS  -> first blocked = PG
     * CHILD -> first blocked = R
     * TEEN  -> first blocked = NC-17
     */
    @DataProvider(name = "firstBlockedChannelDp")
    public static Object[][] firstBlockedChannelDp() {
        return new Object[][]{
                {
                        new UserProfile("Kids profile (G only)", ParentalControlLevel.KIDS),
                        new Channel("First blocked PG channel", Rating.PG)
                },
                {
                        new UserProfile("Child profile (PG)", ParentalControlLevel.CHILD),
                        new Channel("First blocked R channel", Rating.R)
                },
                {
                        new UserProfile("Teen profile (R)", ParentalControlLevel.TEEN),
                        new Channel("First blocked NC-17 channel", Rating.NC_17)
                }
        };
    }

    @DataProvider
    public Object[][] allowedChannelsDp() {
        return new Object[][]{ // profile, channel, scenarioDescription
                {
                        new UserProfile("Kids profile (G only)", ParentalControlLevel.KIDS),
                        new Channel("Kids-only channel", Rating.G),
                        "G <= G → allowed"
                },
                {
                        new UserProfile("Child profile (PG)", ParentalControlLevel.CHILD),
                        new Channel("Cartoons G", Rating.G),
                        "G <= PG → allowed"
                },
                {
                        new UserProfile("Child profile (PG)", ParentalControlLevel.CHILD),
                        new Channel("Family PG", Rating.PG),
                        "PG <= PG → allowed"
                },
                {
                        new UserProfile("Teen profile (R)", ParentalControlLevel.TEEN),
                        new Channel("Family PG", Rating.PG),
                        "PG <= R → allowed"
                },
                {
                        new UserProfile("Teen profile (R)", ParentalControlLevel.TEEN),
                        new Channel("Action R", Rating.R),
                        "R <= R → allowed"
                },
                {  // NC-17 and 18+ allowed for adult level
                        new UserProfile("Adult profile (18+)", ParentalControlLevel.ADULT),
                        new Channel("NC-17 movie", Rating.NC_17),
                        "NC-17 <= 18+ → allowed"
                },
                {
                        new UserProfile("Adult profile (18+)", ParentalControlLevel.ADULT),
                        new Channel("Adult 18+ channel", Rating.ADULT_18_PLUS),
                        "18+ <= 18+ → allowed"
                },
                { // OFF: no restriction at all
                        new UserProfile("No restriction profile", ParentalControlLevel.OFF),
                        new Channel("Any adult channel", Rating.ADULT_18_PLUS),
                        "OFF level → all ratings allowed"
                }
        };
    }

}
