/* Small stand-ins for the MediaServiceCore helper methods used by the
 * vendored DTOs. */
package com.ylight.app.core.model;

import java.util.List;

public final class ServiceHelper {

    private ServiceHelper() {
    }

    /** Joins the first three text runs and falls back to simpleText. */
    public static CharSequence combineText(String text1, String text2, String text3,
                                           String fullText) {
        if (fullText != null && !fullText.isEmpty()) {
            return fullText;
        }
        StringBuilder builder = new StringBuilder();
        append(builder, text1);
        append(builder, text2);
        append(builder, text3);
        return builder.length() > 0 ? builder : null;
    }

    /** Joins non-empty items with the separator; null when nothing is left. */
    public static CharSequence combineItems(String separator, Object... items) {
        if (items == null) {
            return null;
        }
        StringBuilder builder = new StringBuilder();
        for (Object item : items) {
            if (item == null) {
                continue;
            }
            String text = item.toString();
            if (text == null || text.trim().isEmpty()) {
                continue;
            }
            if (builder.length() > 0) {
                builder.append(separator);
            }
            builder.append(text);
        }
        return builder.length() > 0 ? builder : null;
    }

    public static String getFirst(List<String> values) {
        return values != null && !values.isEmpty() ? values.get(0) : null;
    }

    private static void append(StringBuilder builder, String text) {
        if (text == null || text.isEmpty()) {
            return;
        }
        builder.append(text);
    }
}
