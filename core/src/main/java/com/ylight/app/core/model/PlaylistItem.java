/* Vendored from the MediaServiceCore project (github.com/yuliskov/MediaServiceCore), MIT License, with minimal
 * mechanical changes (package, annotation and helper imports). See THIRD_PARTY_NOTICES.md. */
package com.ylight.app.core.model;

import com.ylight.app.core.jsonpath.JsonPath;

import java.util.List;

// root element: pivotPlaylistRenderer (e.g. Album)
public class PlaylistItem {
    @JsonPath({"$.thumbnail.thumbnails[*]",
               "$.thumbnailRenderer.playlistCustomThumbnailRenderer.thumbnail.thumbnails[*]",
               "$.thumbnailRenderer.playlistVideoThumbnailRenderer.thumbnail.thumbnails[*]"})
    private List<Thumbnail> mThumbnails;
    @JsonPath({"$.title.simpleText", "$.title.runs[0].text"})
    private String mTitle;
    @JsonPath("$.shortBylineText.runs[0].text")
    private String mDescription;
    @JsonPath("$.navigationEndpoint.watchEndpoint.videoId")
    private String mVideoId;
    @JsonPath("$.shortBylineText.runs[0].navigationEndpoint.browseEndpoint.browseId")
    private String mChannelId;
    @JsonPath({"$.playlistId", "$.navigationEndpoint.watchEndpoint.playlistId"})
    private String mPlaylistId;
    @JsonPath("$.videoCountText.runs[0].text")
    private String mVideoCountText;
    @JsonPath("$.navigationEndpoint.watchEndpoint.params")
    private String mParams;

    public String getPlaylistId() {
        return mPlaylistId;
    }

    public String getTitle() {
        return mTitle;
    }

    public String getVideoId() {
        return mVideoId;
    }

    public String getVideoCountText() {
        return mVideoCountText;
    }

    public String getDescription() {
        return mDescription;
    }

    public List<Thumbnail> getThumbnails() {
        return mThumbnails;
    }

    public String getChannelId() {
        return mChannelId;
    }

    public String getParams() {
        return mParams;
    }
}
