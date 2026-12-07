/* Vendored from the MediaServiceCore project (github.com/yuliskov/MediaServiceCore),
 * MIT License, with minimal mechanical changes (package, annotation and
 * helper imports). See THIRD_PARTY_NOTICES.md. */
package com.ylight.app.core.model;

import com.ylight.app.core.jsonpath.JsonPath;

import java.util.List;

public class GridTab {
    private static final String PRESENTATION_NEW_CONTENT = "NEW_CONTENT";

    @JsonPath("$.title")
    private String mTitle;

    @JsonPath("$.accessibility.accessibilityData.label")
    private String mTitleAlt;

    @JsonPath("$.thumbnail.thumbnails[*]")
    private List<Thumbnail> mThumbnails;

    @JsonPath("$.endpoint.browseEndpoint.browseId")
    private String mBrowseId;

    /**
     * Not used
     */
    @JsonPath("$.endpoint.browseEndpoint.params")
    private String mParams;

    @JsonPath({"$.content.tvSurfaceContentRenderer.content.gridRenderer.items[*]",
               "$.contents[0].itemSectionRenderer.contents[*]" // web history section format (with ability to remove any item)
    })
    private List<ItemWrapper> mItemWrappers;

    /**
     * Used in continue Tabs
     */
    @JsonPath({"$.content.tvSurfaceContentRenderer.content.gridRenderer.continuations[0].nextContinuationData.continuation",
               "$.continuations[0].nextContinuationData.continuation" // web history section format (with ability to remove any item)
    })
    private String mNextPageKey;

    /**
     * Used in query User Library: Playlist, Watch Later, My videos
     */
    @JsonPath("$.content.tvSurfaceContentRenderer.continuation.reloadContinuationData.continuation")
    private String mReloadPageKey;

    /**
     * Marks tab after that should come Playlists
     */
    @JsonPath("$.unselectable")
    private boolean mUnselectable;

    /**
     * Channel mark that there is new content available
     */
    @JsonPath("$.presentationStyle.style")
    private String mPresentationStyle;

    public String getTitle() {
        return mTitle;
    }

    public String getTitleAlt() {
        return mTitleAlt;
    }

    public List<Thumbnail> getThumbnails() {
        return mThumbnails;
    }

    public String getBrowseId() {
        return mBrowseId;
    }

    public String getNextPageKey() {
        return mNextPageKey;
    }

    public String getReloadPageKey() {
        return mReloadPageKey;
    }

    public String getParams() {
        return mParams;
    }

    public boolean isUnselectable() {
        return mUnselectable;
    }

    public List<ItemWrapper> getItemWrappers() {
        return mItemWrappers;
    }

    public boolean hasNewContent() {
        return PRESENTATION_NEW_CONTENT.equals(mPresentationStyle);
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof GridTab) {
            GridTab tab = (GridTab) obj;
            return Helpers.equals(mTitle, tab.getTitle()) &&
                   Helpers.equals(mReloadPageKey, tab.getReloadPageKey()) &&
                   Helpers.equals(mNextPageKey, tab.getNextPageKey());
        }

        return false;
    }
}
