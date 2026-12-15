package com.ylight.app.innertube;

import com.ylight.app.DeepLinks;
import com.ylight.app.core.YLog;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/**
 * The playback queue as a list that enforces its invariant: only playable
 * tracks are stored. A playable track is a non-null {@link Track} whose
 * videoId is a bare 11-char YouTube video id (see {@link DeepLinks#isVideoId}).
 * Everything else — nulls, empty ids, UI pseudo-rows ("channel:UC...",
 * "server:VL...", "album:MPRE...", "mix:...") and browse ids (UC/VL/PL/RD/
 * MPRE...) — is silently dropped at insertion, with one log line per batch.
 *
 * <p>Every insertion path the service uses is covered: {@code add},
 * {@code add(int)}, {@code addAll} and {@code addAll(int)}. Removal and
 * reordering of already-stored (hence valid) items are unaffected.
 * Duplicates are NOT filtered here: dedupe policy differs per entry point
 * (play-now keeps the caller's list verbatim) and stays with the callers.
 *
 * <p>Filtering changes indices, so bulk installs that carry a start index
 * into the raw list must remap it with {@link #mappedIndex} (or sanitize
 * first and count playable items before the raw index).
 */
public final class TrackQueue extends ArrayList<Track> {

    private static final String TAG = "TrackQueue";

    public TrackQueue() {
        super();
    }

    public TrackQueue(Collection<? extends Track> tracks) {
        super();
        super.addAll(sanitize(tracks));
    }

    /** True when the track can enter the queue: a real bare video id. */
    public static boolean isPlayable(Track track) {
        return track != null && DeepLinks.isVideoId(track.videoId);
    }

    public static boolean isPlayableVideoId(String videoId) {
        return DeepLinks.isVideoId(videoId);
    }

    /** Filtered copy of the input, order preserved; null input yields empty. */
    public static List<Track> sanitize(Collection<? extends Track> tracks) {
        List<Track> clean = new ArrayList<Track>();
        if (tracks != null) {
            for (Track track : tracks) {
                if (isPlayable(track)) {
                    clean.add(track);
                }
            }
        }
        return clean;
    }

    /**
     * Index in the sanitized list corresponding to {@code rawIndex} in the
     * raw list: the number of playable items before it. When the item at
     * {@code rawIndex} itself is garbage, this points at the next playable
     * item (or at the sanitized size when none follows); callers clamp.
     */
    public static int mappedIndex(List<Track> raw, int rawIndex) {
        if (raw == null || rawIndex <= 0) {
            return 0;
        }
        int limit = Math.min(rawIndex, raw.size());
        int index = 0;
        for (int i = 0; i < limit; i++) {
            if (isPlayable(raw.get(i))) {
                index++;
            }
        }
        return index;
    }

    @Override
    public boolean add(Track track) {
        if (!isPlayable(track)) {
            YLog.w(TAG, "dropped invalid queue item: "
                    + (track == null ? "null track" : String.valueOf(track.videoId)));
            return false;
        }
        return super.add(track);
    }

    @Override
    public void add(int index, Track track) {
        if (!isPlayable(track)) {
            YLog.w(TAG, "dropped invalid queue item: "
                    + (track == null ? "null track" : String.valueOf(track.videoId)));
            return;
        }
        super.add(index, track);
    }

    @Override
    public boolean addAll(Collection<? extends Track> tracks) {
        List<Track> clean = sanitize(tracks);
        logDropped(tracks, clean.size());
        return super.addAll(clean);
    }

    @Override
    public boolean addAll(int index, Collection<? extends Track> tracks) {
        List<Track> clean = sanitize(tracks);
        logDropped(tracks, clean.size());
        return super.addAll(index, clean);
    }

    private static void logDropped(Collection<? extends Track> raw, int kept) {
        if (raw != null && raw.size() != kept) {
            YLog.w(TAG, "dropped " + (raw.size() - kept) + " invalid queue items");
        }
    }
}
