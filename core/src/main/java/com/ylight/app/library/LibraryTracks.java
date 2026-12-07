package com.ylight.app.library;

import com.ylight.app.innertube.Track;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

/**
 * Shared repository-item -> Track mapping. Views and models both use this so
 * the stale-file rule lives in one pure-Java place.
 */
public final class LibraryTracks {

    private LibraryTracks() {
    }

    public static List<Track> of(List<LibraryRepository.Item> items) {
        List<Track> tracks = new ArrayList<Track>();
        if (items == null) {
            return tracks;
        }
        for (LibraryRepository.Item item : items) {
            if (item.filePath != null && !new File(item.filePath).exists()) {
                continue; // stale index entry
            }
            tracks.add(new Track(item.videoId, item.title, item.author,
                    item.durationText, item.thumbnailUrl));
        }
        return tracks;
    }
}
