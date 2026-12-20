package com.ylight.app.player;

import androidx.media3.common.ForwardingPlayer;
import androidx.media3.common.Player;

/**
 * MediaSession-facing wrapper around {@link YLightPlayer}. Exposes the
 * queue's next/previous actions to media buttons/notification and routes
 * them through PlaybackService's queue logic.
 */
final class SessionPlayer extends ForwardingPlayer {

    interface Nav {
        boolean hasNext();
        boolean hasPrevious();
        void skipNext();
        void skipPrevious();
    }

    private final Nav nav;

    SessionPlayer(YLightPlayer delegate, Nav nav) {
        super(delegate);
        this.nav = nav;
    }

    @Override
    public Player.Commands getAvailableCommands() {
        Player.Commands.Builder builder = super.getAvailableCommands().buildUpon();
        if (nav.hasNext()) {
            builder.addAll(Player.COMMAND_SEEK_TO_NEXT,
                    Player.COMMAND_SEEK_TO_NEXT_MEDIA_ITEM);
        }
        if (nav.hasPrevious()) {
            builder.addAll(Player.COMMAND_SEEK_TO_PREVIOUS,
                    Player.COMMAND_SEEK_TO_PREVIOUS_MEDIA_ITEM);
        }
        return builder.build();
    }

    @Override
    public boolean isCommandAvailable(int command) {
        return getAvailableCommands().contains(command);
    }

    @Override
    public boolean hasNext() {
        return nav.hasNext();
    }

    @Override
    public boolean hasNextWindow() {
        return nav.hasNext();
    }

    @Override
    public boolean hasNextMediaItem() {
        return nav.hasNext();
    }

    @Override
    public boolean hasPrevious() {
        return nav.hasPrevious();
    }

    @Override
    public boolean hasPreviousWindow() {
        return nav.hasPrevious();
    }

    @Override
    public boolean hasPreviousMediaItem() {
        return nav.hasPrevious();
    }

    @Override
    public void seekToNext() {
        nav.skipNext();
    }

    @Override
    public void seekToNextWindow() {
        nav.skipNext();
    }

    @Override
    public void seekToNextMediaItem() {
        nav.skipNext();
    }

    @Override
    public void seekToPrevious() {
        nav.skipPrevious();
    }

    @Override
    public void seekToPreviousWindow() {
        nav.skipPrevious();
    }

    @Override
    public void seekToPreviousMediaItem() {
        nav.skipPrevious();
    }
}
