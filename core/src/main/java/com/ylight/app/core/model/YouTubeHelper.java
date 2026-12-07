/* Small stand-ins for the MediaServiceCore helper methods used by the
 * vendored DTOs. */
package com.ylight.app.core.model;

public final class YouTubeHelper {

    /** Separator used by music metadata strings ("views • date"). */
    public static final String TEXT_DELIM = " • ";

    private YouTubeHelper() {
    }

    /** The original substitutes a fallback host for blocked avatar domains; not needed here. */
    public static String avatarBlockFix(String url) {
        return url;
    }

    /** Joins two info fragments with a space, skipping empty ones. */
    public static CharSequence createInfo(CharSequence first, CharSequence second) {
        StringBuilder builder = new StringBuilder();
        if (first != null && first.length() > 0) {
            builder.append(first);
        }
        if (second != null && second.length() > 0) {
            if (builder.length() > 0) {
                builder.append(' ');
            }
            builder.append(second);
        }
        return builder.length() > 0 ? builder : null;
    }
}
