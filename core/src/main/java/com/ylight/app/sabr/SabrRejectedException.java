package com.ylight.app.sabr;

import java.io.IOException;

/** The SABR endpoint returned a non-successful HTTP status. */
public final class SabrRejectedException extends IOException {

    public final int status;

    public SabrRejectedException(int status, String detail) {
        super("SABR HTTP " + status + (detail == null || detail.isEmpty()
                ? "" : ": " + detail));
        this.status = status;
    }
}
