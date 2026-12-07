/* Vendored from the MediaServiceCore project (github.com/yuliskov/MediaServiceCore),
 * MIT License, with minimal mechanical changes (package, annotation and
 * helper imports). See THIRD_PARTY_NOTICES.md. */
package com.ylight.app.core.model;

import com.ylight.app.core.jsonpath.JsonPath;

public class ItemWrapper {
    @JsonPath("$.tileRenderer")
    private TileItem mTileItem;

    @JsonPath({"$.gridVideoRenderer",
               "$.pivotVideoRenderer", // suggested item
               "$.compactVideoRenderer"}) // history/search result item
    private VideoItem mVideoItem;

    @JsonPath("$.tvMusicVideoRenderer")
    private MusicItem mMusicItem;

    @JsonPath({"$.gridRadioRenderer",
               "$.pivotRadioRenderer",
               "$.compactRadioRenderer"})
    private RadioItem mRadioItem;

    @JsonPath({"$.gridChannelRenderer",
               "$.pivotChannelRenderer",
               "$.compactChannelRenderer"})
    private ChannelItem mChannelItem;

    @JsonPath({"$.gridPlaylistRenderer",
               "$.pivotPlaylistRenderer",
               "$.compactPlaylistRenderer"})
    private PlaylistItem mPlaylistItem;

    @JsonPath("$.lockupViewModel")
    private LockupItem mLockupItem;

    public VideoItem getVideoItem() {
        return mVideoItem;
    }

    public MusicItem getMusicItem() {
        return mMusicItem;
    }

    public RadioItem getRadioItem() {
        return mRadioItem;
    }

    public ChannelItem getChannelItem() {
        return mChannelItem;
    }

    public PlaylistItem getPlaylistItem() {
        return mPlaylistItem;
    }

    public TileItem getTileItem() {
        return mTileItem;
    }

    public LockupItem getLockupItem() {
        return mLockupItem;
    }

    public boolean isLive() {
        return mVideoItem != null ? mVideoItem.isLive() : mTileItem != null ? mTileItem.isLive() : false;
    }

    public boolean isUpcoming() {
        return mVideoItem != null ? mVideoItem.isUpcoming() : mTileItem != null ? mTileItem.isUpcoming() : false;
    }

    public boolean isMovie() {
        return  mVideoItem != null ? mVideoItem.isMovie() : mTileItem != null ? mTileItem.isMovie() : false;
    }
}
