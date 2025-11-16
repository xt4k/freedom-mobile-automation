package com.ylogvinov.freedom.core.services;

import com.ylogvinov.freedom.core.domain.AccessDecision;
import com.ylogvinov.freedom.core.domain.Channel;
import com.ylogvinov.freedom.core.domain.Rating;
import com.ylogvinov.freedom.core.domain.UserProfile;
import io.qameta.allure.Step;

import static io.qameta.allure.Allure.step;

public class ParentalControlService {

    private final String correctPin;
    private final int maxFailedPinAttempts;

    private boolean sessionUnlocked = false;
    private int failedPinAttempts = 0;

    public ParentalControlService(String correctPin) {
        this(correctPin, 3); // default: max 3 wrong attempts
    }

    public ParentalControlService(String correctPin, int maxFailedPinAttempts) {
        this.correctPin = correctPin;
        this.maxFailedPinAttempts = maxFailedPinAttempts;
    }

    @Step("If already allowed (OFF / ADULT / unlocked session), just return current decision")
    public AccessDecision checkAccess(UserProfile profile, Channel channel) {

        if (sessionUnlocked) {
            step("Already unlocked for this session");
            return new AccessDecision(true, null);
        }

        if (!profile.level().hasRestriction()) {
            step("No restriction level (OFF) → everything is allowed");
            return new AccessDecision(true, null);
        }

        Rating maxAllowed = profile.level().maxAllowedRating();
        boolean allowed = channel.rating().ordinal() <= maxAllowed.ordinal();

        if (allowed) {
            return new AccessDecision(true, null);
        }

        return new AccessDecision(false, "Content is restricted due to parental control");
    }

    public AccessDecision overrideWithPin(UserProfile profile, Channel channel, String pin) {
        if (failedPinAttempts >= maxFailedPinAttempts) {
            step("Already locked out");
            return new AccessDecision(false, "Too many incorrect PIN attempts, try again later");
        }
        AccessDecision initialDecision = checkAccess(profile, channel);
        if (initialDecision.allowed()) {
            return initialDecision;
        }

        if (!correctPin.equals(pin)) {
            step("Wrong PIN");
            failedPinAttempts++;
            if (failedPinAttempts >= maxFailedPinAttempts) {
                return new AccessDecision(false, "Too many incorrect PIN attempts, try again later");
            }
            return new AccessDecision(false, "Incorrect PIN");
        }

        // Correct PIN → unlock restricted content for this session
        sessionUnlocked = true;
        failedPinAttempts = 0;
        return new AccessDecision(true, null);
    }

    public void resetSession() {
        sessionUnlocked = false;
        failedPinAttempts = 0;
    }
}
