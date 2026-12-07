/* Small stand-ins for the MediaServiceCore helper methods used by the
 * vendored DTOs. */
package com.ylight.app.core.model;

public final class Helpers {

    private Helpers() {
    }

    public static String toString(Object value) {
        return value == null ? null : value.toString();
    }

    public static boolean equals(Object first, Object second) {
        return java.util.Objects.equals(first, second);
    }

    public static boolean equalsAny(String value, String... candidates) {
        if (candidates == null) {
            return false;
        }
        for (String candidate : candidates) {
            if (java.util.Objects.equals(value, candidate)) {
                return true;
            }
        }
        return false;
    }
}
