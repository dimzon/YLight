package com.ylight.app.player;

import android.os.Looper;

import androidx.media3.common.AudioAttributes;
import androidx.media3.common.C;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Player;
import androidx.media3.common.SimpleBasePlayer;
import androidx.media3.common.TrackSelectionParameters;

import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;

/**
 * Media3 {@link Player} facade for the PCM engine, used only by
 * MediaSession / media notification. Playback is driven by PlaybackService
 * through {@link Callbacks}; the state is rebuilt from the service on every
 * {@link #invalidate()} call.
 */
final class YLightPlayer extends SimpleBasePlayer {

    interface Callbacks {
        boolean isPlayWhenReady();
        int playbackState();
        boolean isLoading();
        int repeatMode();
        boolean isShuffleEnabled();
        long positionMs();
        long durationMs();
        long bufferedPositionMs();
        MediaItem mediaItem();
        float volume();
        PlaybackParameters playbackParameters();
        void onPlay();
        void onPause();
        void onSeekTo(long positionMs);
        void onStop();
        void onRelease();
        void onVolumeChange(float volume);
        void onPlaybackParametersChange(PlaybackParameters parameters);
    }

    private final Callbacks callbacks;

    YLightPlayer(Looper looper, Callbacks callbacks) {
        super(looper);
        this.callbacks = callbacks;
    }

    void invalidate() {
        invalidateState();
    }

    @Override
    protected State getState() {
        MediaItem item = callbacks.mediaItem();
        int playbackState = callbacks.playbackState();
        boolean loading = callbacks.isLoading();
        ImmutableList<MediaItemData> playlist;
        int index;
        if (item == null) {
            playlist = ImmutableList.of();
            index = 0;
            if (playbackState == Player.STATE_BUFFERING || playbackState == Player.STATE_READY) {
                playbackState = Player.STATE_IDLE;
            }
            loading = false;
        } else {
            long durationUs = callbacks.durationMs() > 0
                    ? callbacks.durationMs() * 1000L : C.TIME_UNSET;
            MediaMetadata metadata = item.mediaMetadata != null
                    ? item.mediaMetadata : new MediaMetadata.Builder().build();
            MediaItemData data = new MediaItemData.Builder(
                    item.mediaId != null ? item.mediaId : "current")
                    .setMediaItem(item)
                    .setMediaMetadata(metadata)
                    .setIsSeekable(true)
                    .setIsDynamic(false)
                    .setDurationUs(durationUs)
                    .setDefaultPositionUs(0)
                    .setPositionInFirstPeriodUs(0)
                    .build();
            playlist = ImmutableList.of(data);
            index = 0;
        }
        if (loading && (playbackState == Player.STATE_IDLE || playbackState == Player.STATE_ENDED)) {
            loading = false;
        }
        Player.Commands commands = Player.Commands.EMPTY.buildUpon()
                .addAll(Player.COMMAND_PLAY_PAUSE,
                        Player.COMMAND_PREPARE,
                        Player.COMMAND_STOP,
                        Player.COMMAND_SEEK_IN_CURRENT_MEDIA_ITEM,
                        Player.COMMAND_SEEK_BACK,
                        Player.COMMAND_SEEK_FORWARD,
                        Player.COMMAND_SET_REPEAT_MODE,
                        Player.COMMAND_SET_SHUFFLE_MODE,
                        Player.COMMAND_SET_SPEED_AND_PITCH,
                        Player.COMMAND_SET_VOLUME,
                        Player.COMMAND_GET_CURRENT_MEDIA_ITEM,
                        Player.COMMAND_GET_TIMELINE,
                        Player.COMMAND_GET_METADATA,
                        Player.COMMAND_GET_TRACKS,
                        Player.COMMAND_GET_AUDIO_ATTRIBUTES,
                        Player.COMMAND_GET_VOLUME,
                        Player.COMMAND_GET_DEVICE_VOLUME)
                .build();
        long durationMs = callbacks.durationMs();
        PositionSupplier positionSupplier = new PositionSupplier() {
            @Override
            public long get() {
                return callbacks.positionMs();
            }
        };
        PositionSupplier bufferedSupplier = new PositionSupplier() {
            @Override
            public long get() {
                long buffered = callbacks.bufferedPositionMs();
                long duration = callbacks.durationMs();
                if (duration > 0 && buffered > duration) {
                    return duration;
                }
                return buffered;
            }
        };
        PositionSupplier totalBufferedSupplier = new PositionSupplier() {
            @Override
            public long get() {
                return Math.max(0L,
                        callbacks.bufferedPositionMs() - callbacks.positionMs());
            }
        };
        State.Builder builder = new State.Builder()
                .setAvailableCommands(commands)
                .setPlayWhenReady(callbacks.isPlayWhenReady(),
                        Player.PLAY_WHEN_READY_CHANGE_REASON_USER_REQUEST)
                .setPlaybackState(playbackState)
                .setPlaybackSuppressionReason(Player.PLAYBACK_SUPPRESSION_REASON_NONE)
                .setRepeatMode(callbacks.repeatMode())
                .setShuffleModeEnabled(callbacks.isShuffleEnabled())
                .setIsLoading(loading)
                .setPlaybackParameters(callbacks.playbackParameters())
                .setTrackSelectionParameters(
                        TrackSelectionParameters.DEFAULT_WITHOUT_CONTEXT)
                .setAudioAttributes(AudioAttributes.DEFAULT)
                .setVolume(callbacks.volume())
                .setDeviceVolume(0)
                .setIsDeviceMuted(false)
                .setPlaylist(playlist)
                .setCurrentMediaItemIndex(index)
                .setContentPositionMs(positionSupplier)
                .setContentBufferedPositionMs(bufferedSupplier)
                .setTotalBufferedDurationMs(totalBufferedSupplier);
        return builder.build();
    }

    @Override
    protected ListenableFuture<?> handleSetPlayWhenReady(boolean playWhenReady) {
        if (playWhenReady) {
            callbacks.onPlay();
        } else {
            callbacks.onPause();
        }
        return Futures.immediateVoidFuture();
    }

    @Override
    protected ListenableFuture<?> handlePrepare() {
        return Futures.immediateVoidFuture();
    }

    @Override
    protected ListenableFuture<?> handleStop() {
        callbacks.onStop();
        return Futures.immediateVoidFuture();
    }

    @Override
    protected ListenableFuture<?> handleRelease() {
        callbacks.onRelease();
        return Futures.immediateVoidFuture();
    }

    @Override
    protected ListenableFuture<?> handleSeek(int mediaItemIndex, long positionMs,
                                             int seekCommand) {
        callbacks.onSeekTo(positionMs);
        return Futures.immediateVoidFuture();
    }

    @Override
    protected ListenableFuture<?> handleSetPlaybackParameters(
            PlaybackParameters playbackParameters) {
        callbacks.onPlaybackParametersChange(playbackParameters);
        return Futures.immediateVoidFuture();
    }

    @Override
    protected ListenableFuture<?> handleSetRepeatMode(int repeatMode) {
        // Handled by the service; it calls invalidate() when the mode changes.
        return Futures.immediateVoidFuture();
    }

    @Override
    protected ListenableFuture<?> handleSetShuffleModeEnabled(boolean shuffleModeEnabled) {
        return Futures.immediateVoidFuture();
    }

    @Override
    protected ListenableFuture<?> handleSetVolume(float volume) {
        callbacks.onVolumeChange(volume);
        return Futures.immediateVoidFuture();
    }

    @Override
    protected ListenableFuture<?> handleSetAudioAttributes(
            AudioAttributes audioAttributes, boolean handleAudioFocus) {
        return Futures.immediateVoidFuture();
    }

    @Override
    protected ListenableFuture<?> handleSetTrackSelectionParameters(
            TrackSelectionParameters trackSelectionParameters) {
        return Futures.immediateVoidFuture();
    }

    @Override
    protected ListenableFuture<?> handleSetPlaylistMetadata(MediaMetadata playlistMetadata) {
        return Futures.immediateVoidFuture();
    }

    @Override
    protected ListenableFuture<?> handleSetMediaItems(
            java.util.List<MediaItem> mediaItems, int startIndex, long startPositionMs) {
        return Futures.immediateVoidFuture();
    }

    @Override
    protected ListenableFuture<?> handleAddMediaItems(int index,
                                                       java.util.List<MediaItem> mediaItems) {
        return Futures.immediateVoidFuture();
    }

    @Override
    protected ListenableFuture<?> handleMoveMediaItems(int fromIndex, int toIndex, int newIndex) {
        return Futures.immediateVoidFuture();
    }

    @Override
    protected ListenableFuture<?> handleReplaceMediaItems(int fromIndex, int toIndex,
                                                           java.util.List<MediaItem> mediaItems) {
        return Futures.immediateVoidFuture();
    }

    @Override
    protected ListenableFuture<?> handleRemoveMediaItems(int fromIndex, int toIndex) {
        return Futures.immediateVoidFuture();
    }
}
