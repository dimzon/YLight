package com.ylight.app.ml;

import com.ylight.app.AppWiring;
import com.ylight.app.innertube.Track;
import com.ylight.app.library.LibraryModel;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/** Loads the bundled (classpath resource) music model and filters track lists. */
public final class MusicFilter {
    private static volatile TitleMusicClassifier shared;
    private static volatile boolean loadFailed;

    private MusicFilter() {
    }

    /** Returns the shared classifier, or null when the bundled model fails to load. */
    public static TitleMusicClassifier get() {
        TitleMusicClassifier result = shared;
        if (result != null || loadFailed) {
            return result;
        }
        synchronized (MusicFilter.class) {
            result = shared;
            if (result != null || loadFailed) {
                return result;
            }
            try {
                result = TitleMusicClassifier.loadBundled();
                shared = result;
            } catch (IOException | RuntimeException ignored) {
                loadFailed = true;
                return null;
            }
            return result;
        }
    }

    /** True when the track looks like music (or no model is available). */
    public static boolean isMusic(Track track) {
        if (track == null) {
            return false;
        }
        TitleMusicClassifier classifier = get();
        return classifier == null || classifier.isMusic(track.title, track.author);
    }

    /** Copy of the list without likely non-music items, honouring the setting. */
    public static List<Track> filter(List<Track> tracks) {
        if (tracks == null || !AppWiring.musicOnlyEnabled()) {
            return tracks;
        }
        TitleMusicClassifier classifier = get();
        if (classifier == null) {
            return tracks;
        }
        List<Track> kept = new ArrayList<>(tracks.size());
        for (Track track : tracks) {
            if (track != null && classifier.isMusic(track.title, track.author)) {
                kept.add(track);
            }
        }
        return kept;
    }

    /** LibraryModel filter honouring the setting; null means keep everything. */
    public static LibraryModel.TrackFilter libraryFilter() {
        if (!AppWiring.musicOnlyEnabled()) {
            return null;
        }
        return new LibraryModel.TrackFilter() {
            @Override
            public boolean keep(Track track) {
                return isMusic(track);
            }
        };
    }
}
