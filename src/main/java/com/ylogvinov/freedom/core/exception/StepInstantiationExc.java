package com.ylogvinov.freedom.core.exception;

/**
 * Thrown when a step class instance cannot be created.
 */
public class StepInstantiationExc extends RuntimeException {

    public StepInstantiationExc(String message, Throwable cause) {
        super(message, cause);
    }

    public StepInstantiationExc(String message) {
        super(message);
    }
}
