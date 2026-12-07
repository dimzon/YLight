/* Vendored from the MediaServiceCore project (github.com/yuliskov/MediaServiceCore), MIT License, with minimal
 * mechanical changes (package, annotation and helper imports). See THIRD_PARTY_NOTICES.md. */
package com.ylight.app.core.model;

import com.ylight.app.core.jsonpath.JsonPath;

import java.util.List;

public class Chip {
    @JsonPath("$.text.simpleText")
    private String mTitle;

    @JsonPath("$.content.horizontalListRenderer.continuations[0].reloadContinuationData.continuation")
    private String mReloadPageKey;

    @JsonPath("$.content.horizontalListRenderer.continuations[0].nextContinuationData.continuation")
    private String mNextPageKey;

    // Next section presents only inside suggestions
    @JsonPath("$.content.horizontalListRenderer.items[*]")
    private List<ItemWrapper> mItemWrappers;

    public String getTitle() {
        return mTitle;
    }

    public String getReloadPageKey() {
        return mReloadPageKey;
    }

    public String getNextPageKey() {
        return mNextPageKey;
    }

    public List<ItemWrapper> getItemWrappers() {
        return mItemWrappers;
    }
}
