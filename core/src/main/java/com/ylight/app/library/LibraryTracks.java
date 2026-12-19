package com.ylight.app.library;

import com.ylight.app.innertube.Track;

import java.util.ArrayList;
import java.util.List;

/** Shared repository-item -> Track mapping for views and models. */
public final class LibraryTracks {

    private LibraryTracks() {
    }

    public static List<Track> of(List<LibraryRepository.Item> items) {
        List<Track> tracks = new ArrayList<Track>();
        if (items == null) {
            return tracks;
        }
        for (LibraryRepository.Item item : items) {
            tracks.add(new Track(item.videoId, item.title, item.author,
                    item.durationText, item.thumbnailUrl));
        }
        return tracks;
    }
}
