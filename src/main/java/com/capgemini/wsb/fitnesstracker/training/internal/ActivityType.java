package com.capgemini.wsb.fitnesstracker.training.internal;

import com.capgemini.wsb.fitnesstracker.training.api.Training;
import lombok.Getter;

/**
 * Activity type used in trainings {@link Training}.
 */
@Getter
public enum ActivityType {

    /**
     * Running activity type.
     */
    RUNNING("Running"),

    /**
     * Cycling activity type.
     */
    CYCLING("Cycling"),

    /**
     * Walking activity type.
     */
    WALKING("Walking"),

    /**
     * Swimming activity type.
     */
    SWIMMING("Swimming"),

    /**
     * Tennis activity type.
     */
    TENNIS("Tennis");

    private final String displayName;

    ActivityType(String displayName) {
        this.displayName = displayName;
    }

}
