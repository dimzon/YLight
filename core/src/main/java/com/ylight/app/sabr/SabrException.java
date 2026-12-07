package com.ylight.app.sabr;

/** SABR/UMP protocol failure. */
public class SabrException extends RuntimeException {
    public SabrException(String message) {
        super(message);
    }

    public SabrException(String message, Throwable cause) {
        super(message, cause);
    }
}
