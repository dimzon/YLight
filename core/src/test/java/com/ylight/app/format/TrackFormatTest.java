package com.ylight.app.format;

import com.ylight.app.innertube.Track;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

/** JVM tests for the pure track line formatter. */
public class TrackFormatTest {

    private static Track track(String title, String author, String album, String duration) {
        return new Track("dQw4w9WgXcQ", title, author, duration, null, album);
    }

    private static TrackFormat.Lines format(TrackFormat.Mode mode, Track track) {
        return TrackFormat.format(track, new TrackFormat.Spec(mode, 1, false));
    }

    @Test
    public void titleArtistIsTheDefault() {
        Track track = track("Song", "Artist", null, "3:45");
        TrackFormat.Lines lines = TrackFormat.format(track, null);
        assertEquals("Song", lines.title);
        assertEquals("Artist", lines.subtitle);
    }

    @Test
    public void titleOnlyDropsTheSecondLine() {
        TrackFormat.Lines lines = format(TrackFormat.Mode.TITLE_ONLY,
                track("Song", "Artist", "Album", "3:45"));
        assertEquals("Song", lines.title);
        assertNull(lines.subtitle);
    }

    @Test
    public void artistTitleMergesIntoOneLine() {
        TrackFormat.Lines lines = format(TrackFormat.Mode.ARTIST_TITLE,
                track("Song", "Artist", null, "3:45"));
        assertEquals("Artist - Song", lines.title);
        assertNull(lines.subtitle);
    }

    @Test
    public void artistTitleWithoutArtistKeepsTitle() {
        TrackFormat.Lines lines = format(TrackFormat.Mode.ARTIST_TITLE,
                track("Song", null, null, null));
        assertEquals("Song", lines.title);
        assertNull(lines.subtitle);
    }

    @Test
    public void titleArtistDurationJoinsBoth() {
        TrackFormat.Lines lines = format(TrackFormat.Mode.TITLE_ARTIST_DURATION,
                track("Song", "Artist", null, "3:45"));
        assertEquals("Song", lines.title);
        assertEquals("Artist · 3:45", lines.subtitle);

        TrackFormat.Lines noAuthor = format(TrackFormat.Mode.TITLE_ARTIST_DURATION,
                track("Song", null, null, "3:45"));
        assertEquals("3:45", noAuthor.subtitle);
    }

    @Test
    public void titleAlbumFallsBackToArtistWhenAlbumIsUnknown() {
        TrackFormat.Lines withAlbum = format(TrackFormat.Mode.TITLE_ALBUM,
                track("Song", "Artist", "Album", null));
        assertEquals("Album", withAlbum.subtitle);

        TrackFormat.Lines noAlbum = format(TrackFormat.Mode.TITLE_ALBUM,
                track("Song", "Artist", null, null));
        assertEquals("Artist", noAlbum.subtitle);
    }

    @Test
    public void blankFieldsAreTreatedAsMissing() {
        TrackFormat.Lines lines = format(TrackFormat.Mode.TITLE_ARTIST,
                track("Song", "   ", null, null));
        assertEquals("Song", lines.title);
        assertNull(lines.subtitle);
    }

    @Test
    public void titleFallsBackToVideoId() {
        TrackFormat.Lines lines = format(TrackFormat.Mode.TITLE_ONLY,
                track(null, "Artist", null, null));
        assertEquals("dQw4w9WgXcQ", lines.title);
    }

    @Test
    public void withAlbumKeepsEverythingElse() {
        Track original = track("Song", "Artist", null, "3:45");
        Track tagged = original.withAlbum("Album");
        assertEquals("Album", tagged.album);
        assertEquals(original.title, tagged.title);
        assertEquals(original.author, tagged.author);
        assertEquals(original.durationText, tagged.durationText);
        assertEquals(original.videoId, tagged.videoId);
        assertNull(original.album);
    }

    @Test
    public void specNormalizesTitleLines() {
        assertEquals(1, new TrackFormat.Spec(TrackFormat.Mode.TITLE_ONLY, 0, false)
                .titleLines);
        assertEquals(2, new TrackFormat.Spec(TrackFormat.Mode.TITLE_ONLY, 2, false)
                .titleLines);
        assertEquals(2, new TrackFormat.Spec(TrackFormat.Mode.TITLE_ONLY, 5, false)
                .titleLines);
    }
}
