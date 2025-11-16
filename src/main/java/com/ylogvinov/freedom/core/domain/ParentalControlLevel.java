package com.ylogvinov.freedom.core.domain;

public enum ParentalControlLevel {
    /**
     * No parental control, all ratings are allowed.
     */
    OFF(null),

    /**
     * Young kids: only G content is allowed.
     */
    KIDS(Rating.G),

    /**
     * Older kids / children: G and PG content are allowed.
     */
    CHILD(Rating.PG),

    /**
     * Teens: G, PG and R content are allowed.
     */
    TEEN(Rating.R),

    /**
     * Adults: all ratings are allowed, including NC-17 and 18+.
     */
    ADULT(Rating.ADULT_18_PLUS);

    private final Rating maxAllowedRating;

    ParentalControlLevel(Rating maxAllowedRating) {
        this.maxAllowedRating = maxAllowedRating;
    }

    public Rating maxAllowedRating() {
        return maxAllowedRating;
    }

    public boolean hasRestriction() {
        return this != OFF;
    }
}
