/* Vendored from the MediaServiceCore project (github.com/yuliskov/MediaServiceCore),
 * MIT License, with minimal mechanical changes (package, annotation and
 * helper imports). See THIRD_PARTY_NOTICES.md. */
package com.ylight.app.core.model;

import com.ylight.app.core.jsonpath.JsonPath;

public class Thumbnail {
    @JsonPath("$.url")
    private String url;
    @JsonPath("$.width")
    private int width;
    @JsonPath("$.height")
    private int height;

    public String getUrl() {
        // Glide: fix urls without prefix
        if (url != null && url.startsWith("//")) {
            url = "https:" + url;
        }

        url = YouTubeHelper.avatarBlockFix(url);

        return url;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }
}
