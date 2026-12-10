package com.ylight.app.library;

import com.ylight.app.core.YLog;
import com.ylight.app.innertube.Track;
import com.ylight.app.innertube.YtMusic;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/**
 * Builds the "mix of the day": radio queues seeded by the most recent tracks
 * of different artists, merged round-robin into one queue.
 */
public final class DailyMix {

    private static final String TAG = "DailyMix";
    private static final int SEED_COUNT = 3;
    private static final int LIMIT = 25;

    private DailyMix() {
    }

    /** Returns a ready-to-play queue, or an empty list when there is no seed. */
    public static List<Track> build(LibraryRepository repository) {
        List<Track> seeds = seeds(repository);
        if (seeds.isEmpty()) {
            return Collections.emptyList();
        }
        List<List<Track>> radios = new ArrayList<List<Track>>();
        for (Track seed : seeds) {
            try {
                List<Track> tracks = YtMusic.radio(seed.videoId);
                if (tracks != null && !tracks.isEmpty()) {
                    radios.add(tracks);
                }
            } catch (Exception e) {
                YLog.w(TAG, "radio failed for " + seed.videoId + ": " + e);
            }
        }
        List<Track> mix = new ArrayList<Track>();
        Set<String> seen = new HashSet<String>();
        int longest = 0;
        for (List<Track> radio : radios) {
            longest = Math.max(longest, radio.size());
        }
        for (int i = 0; i < longest && mix.size() < LIMIT; i++) {
            for (List<Track> radio : radios) {
                if (i >= radio.size()) {
                    continue;
                }
                Track track = radio.get(i);
                if (track == null || track.videoId == null || track.videoId.isEmpty()
                        || !seen.add(track.videoId) || repository.isDisliked(track.videoId)) {
                    continue;
                }
                mix.add(track);
                if (mix.size() >= LIMIT) {
                    break;
                }
            }
        }
        YLog.i(TAG, "mix -> " + mix.size() + " tracks from " + radios.size() + " radios");
        return mix;
    }

    private static List<Track> seeds(LibraryRepository repository) {
        List<Track> seeds = new ArrayList<Track>();
        Set<String> artists = new HashSet<String>();
        addSeeds(seeds, artists, repository.history());
        if (seeds.size() < SEED_COUNT) {
            addSeeds(seeds, artists, repository.liked());
        }
        return seeds;
    }

    private static void addSeeds(List<Track> seeds, Set<String> artists,
                                 List<LibraryRepository.Item> items) {
        if (items == null) {
            return;
        }
        for (LibraryRepository.Item item : items) {
            if (seeds.size() >= SEED_COUNT) {
                return;
            }
            if (item == null || item.videoId == null || item.videoId.isEmpty()) {
                continue;
            }
            String key = item.author != null && !item.author.isEmpty()
                    ? item.author.toLowerCase(Locale.ROOT) : item.videoId;
            if (!artists.add(key)) {
                continue;
            }
            seeds.add(new Track(item.videoId, item.title, item.author,
                    item.durationText, item.thumbnailUrl));
        }
    }
}
