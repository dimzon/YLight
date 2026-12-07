/* Vendored from the MediaServiceCore project (github.com/yuliskov/MediaServiceCore),
 * MIT License, with minimal mechanical changes (package, annotation and
 * helper imports). See THIRD_PARTY_NOTICES.md. */
package com.ylight.app.core.model;

import com.ylight.app.core.jsonpath.JsonPath;

import java.util.List;

/**
 * Used as Channel content
 */
public class SectionList {
    /**
     * Sections == Rows in web app version
     */
    @JsonPath("$.contents.tvBrowseRenderer.content.tvSurfaceContentRenderer.content.sectionListRenderer.contents[*].shelfRenderer")
    private List<Section> mSections;

    /**
     * New type of playlist. Example: type in search page: "Сто лучших клипов 90-х"
     */
    @JsonPath("$.contents.tvBrowseRenderer.content.tvSurfaceContentRenderer.content.twoColumnRenderer")
    

    @JsonPath("$.contents.tvBrowseRenderer.content.tvSurfaceContentRenderer.content.sectionListRenderer.continuations[0].nextContinuationData.continuation")
    private String mNextPageKey;

    @JsonPath("$.contents.tvBrowseRenderer.content.tvSurfaceContentRenderer.continuation.reloadContinuationData.continuation")
    private String mReloadPageKey;

    public List<Section> getSections() {
        return mSections;
    }
    
    public String getNextPageKey() {
        return mNextPageKey;
    }

    public String getReloadPageKey() {
        return mReloadPageKey;
    }
}
