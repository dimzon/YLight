/* Vendored from the MediaServiceCore project (github.com/yuliskov/MediaServiceCore),
 * MIT License, with minimal mechanical changes: only the fields YLight needs
 * (id, title, author line, thumbnail) and plain Java accessors.
 * See THIRD_PARTY_NOTICES.md. */
package com.ylight.app.core.model;

import com.ylight.app.DeepLinks;
import com.ylight.app.core.jsonpath.JsonPath;

import java.util.List;

/**
 * New TV/web item shape: {"lockupViewModel": {...}}. contentId is the videoId
 * (or a playlist id for collection lockups).
 */
public class LockupItem {

    @JsonPath("$.contentId")
    private String mContentId;

    @JsonPath("$.contentType")
    private String mContentType;

    @JsonPath("$.metadata.lockupMetadataViewModel.title.content")
    private String mTitleContent;

    @JsonPath("$.metadata.lockupMetadataViewModel.title")
    private TextItem mTitle;

    @JsonPath({"$.metadata.lockupMetadataViewModel.metadata.contentMetadataViewModel"
            + ".metadataRows[*].metadataParts[*].text.content",
            "$.metadata.lockupMetadataViewModel.metadata.contentMetadataViewModel"
                    + ".metadataRows[*].metadataParts[*].text.simpleText"})
    private List<String> mMetadataLines;

    @JsonPath({"$.contentImage.thumbnailViewModel.image.sources[*].url",
            "$.contentImage.collectionThumbnailViewModel.primaryThumbnail"
                    + ".thumbnailViewModel.image.sources[*].url"})
    private List<String> mThumbnails;

    @JsonPath({"$.contentImage.thumbnailViewModel.overlays[*]"
                    + ".thumbnailBottomOverlayViewModel.badges[*]"
                    + ".thumbnailBadgeViewModel.text",
            "$.contentImage.collectionThumbnailViewModel.primaryThumbnail"
                    + ".thumbnailViewModel.overlays[*]"
                    + ".thumbnailBottomOverlayViewModel.badges[*]"
                    + ".thumbnailBadgeViewModel.text"})
    private List<String> mBadgeTexts;

    public String getContentId() {
        return mContentId;
    }

    public String getContentType() {
        return mContentType;
    }

    public String getTitle() {
        return mTitleContent != null && !mTitleContent.isEmpty()
                ? mTitleContent
                : mTitle != null ? Helpers.toString(mTitle.getText()) : null;
    }

    /** First metadata line is the channel/author. */
    public String getAuthor() {
        return mMetadataLines != null && !mMetadataLines.isEmpty()
                ? mMetadataLines.get(0) : null;
    }

    /** Duration from the thumbnail badge ("4:55"), or null when absent. */
    public String getDurationText() {
        if (mBadgeTexts != null) {
            for (String badge : mBadgeTexts) {
                if (badge != null && badge.trim().matches("\\d{1,2}:\\d{2}(:\\d{2})?")) {
                    return badge.trim();
                }
            }
        }
        return null;
    }

    public String getThumbnailUrl() {
        return mThumbnails != null && !mThumbnails.isEmpty()
                ? mThumbnails.get(mThumbnails.size() - 1) : null;
    }

    /** Playlist/collection lockups must not be treated as videos. */
    public boolean isVideo() {
        if (mContentId == null || mContentId.isEmpty()) {
            return false;
        }
        if (mContentType != null) {
            // LOCKUP_CONTENT_TYPE_MUSIC_PLAYLIST and friends are collections,
            // not songs: the collection markers win over the MUSIC suffix.
            if (mContentType.contains("PLAYLIST") || mContentType.contains("CHANNEL")
                    || mContentType.contains("SHORT")) {
                return false;
            }
            return mContentType.contains("VIDEO") || mContentType.endsWith("MUSIC");
        }
        return DeepLinks.isVideoId(mContentId);
    }
}
