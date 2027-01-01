package com.ylight.app.library;

import com.ylight.app.core.Storage;
import com.ylight.app.innertube.Track;
import com.ylight.app.innertube.YtMusic;

import org.junit.Test;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

/** JVM tests for the presentation-agnostic Library model and mutations. */
public class LibraryModelTest {

    private static final LibraryModel.Labels LABELS =
            new LibraryModel.Labels("Downloads", "Liked", "History",
                    "Playlists", "New playlist", "Account", "Subscriptions",
                    "YouTube playlists", "Music");

    private static final class MapStorage implements Storage {
        final Map<String, String> map = new HashMap<String, String>();

        @Override
        public String get(String key) {
            return map.get(key);
        }

        @Override
        public void put(String key, String value) {
            map.put(key, value);
        }

        @Override
        public void remove(String key) {
            map.remove(key);
        }
    }

    private static LibraryRepository.Item item(String id, String title) {
        return new LibraryRepository.Item(id, title, "Author", "3:45",
                "https://example/" + id + ".jpg", 1_700_000_000_000L);
    }

    @Test
    public void rowsAndSectionPlayback() {
        JsonLibraryStore store = new JsonLibraryStore(new MapStorage());
        store.addHistory(item("a", "A"));
        store.addHistory(item("b", "B"));

        LibraryModel model = new LibraryModel(store, null, null, null, null, null, LABELS);
        List<LibraryModel.Row> rows = model.rows();

        // Newest first: history header, b, a, playlists header, new-playlist row.
        assertEquals(LibraryModel.Kind.HEADER, rows.get(0).kind);
        assertEquals("History", rows.get(0).title);
        assertEquals("b", rows.get(1).id);
        assertEquals("a", rows.get(2).id);
        assertEquals(LibraryModel.Kind.HEADER, rows.get(3).kind);
        assertEquals("Playlists", rows.get(3).title);
        assertEquals(LibraryModel.Kind.NEW_PLAYLIST, rows.get(4).kind);

        LibraryModel.Intent first = model.resolveClick(1);
        assertEquals(LibraryModel.IntentType.PLAY, first.type);
        assertEquals(2, first.tracks.size());
        assertEquals(0, first.startIndex);

        LibraryModel.Intent second = model.resolveClick(2);
        assertEquals(LibraryModel.IntentType.PLAY, second.type);
        assertEquals(1, second.startIndex);

        assertEquals(LibraryModel.IntentType.NONE, model.resolveClick(0).type);
        assertEquals(LibraryModel.IntentType.CREATE_PLAYLIST,
                model.resolveClick(4).type);
    }

    @Test
    public void trackFilterHidesAccountHistoryButNotDownloadsOrLocalPlaylists() {
        JsonLibraryStore store = new JsonLibraryStore(new MapStorage());
        store.addHistory(item("keep", "Keep"));
        store.addHistory(item("drop", "Drop"));
        LibraryRepository.Playlist playlist = store.createPlaylist("Mix");
        store.addToPlaylist(playlist.id, item("local", "Local"));

        LibraryModel model = new LibraryModel(store,
                java.util.Arrays.asList(item("dl", "Downloaded")), null, null, null, null,
                LABELS, track -> !"drop".equals(track.videoId));

        boolean sawKeep = false;
        boolean sawDrop = false;
        boolean sawDownloaded = false;
        boolean sawLocal = false;
        for (LibraryModel.Row row : model.rows()) {
            if (row.kind == LibraryModel.Kind.TRACK) {
                sawKeep |= "keep".equals(row.id);
                sawDrop |= "drop".equals(row.id);
                sawDownloaded |= "dl".equals(row.id);
                sawLocal |= "local".equals(row.id);
            }
        }
        assertTrue(sawKeep);
        assertFalse(sawDrop);
        assertTrue(sawDownloaded);
        assertTrue(sawLocal);
    }

    @Test
    public void playlistRowPlaysItsTracksAndBoundariesHold() {
        JsonLibraryStore store = new JsonLibraryStore(new MapStorage());
        store.addHistory(item("a", "A"));
        LibraryRepository.Playlist playlist = store.createPlaylist("Mix");
        store.addToPlaylist(playlist.id, item("c", "C"));
        store.addToPlaylist(playlist.id, item("d", "D"));

        LibraryModel model = new LibraryModel(store, null, null, null, null, null, LABELS);
        int playlistRow = -1;
        int newRow = -1;
        for (int i = 0; i < model.rows().size(); i++) {
            if (model.rows().get(i).kind == LibraryModel.Kind.PLAYLIST) {
                playlistRow = i;
            }
            if (model.rows().get(i).kind == LibraryModel.Kind.NEW_PLAYLIST) {
                newRow = i;
            }
        }
        assertTrue(playlistRow > 0);
        assertEquals(playlistRow + 3, newRow); // header + c + d

        LibraryModel.Intent whole = model.resolveClick(playlistRow);
        assertEquals(LibraryModel.IntentType.PLAY, whole.type);
        assertEquals(2, whole.tracks.size());
        assertEquals("c", whole.tracks.get(0).videoId);

        // A track inside the playlist plays only the playlist run.
        LibraryModel.Intent fromTrack = model.resolveClick(playlistRow + 2);
        assertEquals(2, fromTrack.tracks.size());
        assertEquals(1, fromTrack.startIndex);

        assertEquals(playlist.id, model.playlistIdAt(playlistRow));
        assertNull(model.playlistIdAt(playlistRow + 1));
        assertTrue(model.isActionable(playlistRow + 1));
    }

    @Test
    public void sectionsGroupRowsAndSkipPlaylistContents() {
        JsonLibraryStore store = new JsonLibraryStore(new MapStorage());
        store.addHistory(item("a", "A"));
        store.addHistory(item("b", "B"));
        LibraryRepository.Playlist playlist = store.createPlaylist("Mix");
        store.addToPlaylist(playlist.id, item("c", "C"));
        store.addToPlaylist(playlist.id, item("d", "D"));

        LibraryModel model = new LibraryModel(store, null, null, null, null, null, LABELS);
        java.util.List<LibraryModel.Section> sections = model.sections();

        assertEquals(2, sections.size());
        LibraryModel.Section history = sections.get(0);
        assertEquals(LibraryModel.SectionKind.TRACKS, history.kind);
        assertEquals("History", history.title);
        assertEquals(2, history.positions.size());
        assertEquals("b", model.row(history.positions.get(0)).id);

        LibraryModel.Section playlists = sections.get(1);
        assertEquals(LibraryModel.SectionKind.PLAYLISTS, playlists.kind);
        assertEquals("Playlists", playlists.title);
        // Playlist row + new-playlist row; c/d sit between them in the flat
        // rows but are playlist contents and stay out of the shelf.
        assertEquals(2, playlists.positions.size());
        assertEquals(LibraryModel.Kind.PLAYLIST,
                model.row(playlists.positions.get(0)).kind);
        assertEquals(LibraryModel.Kind.NEW_PLAYLIST,
                model.row(playlists.positions.get(1)).kind);
    }

    @Test
    public void pollutedHistoryAuthorDurationSuffixIsDropped() {
        LibraryRepository.Item item = new LibraryRepository.Item(
                "v1", "Song", "Artist \u00B7 2:33", "2:33", null, 1L);
        assertEquals("Artist", item.author);
        assertEquals("Another Artist", new LibraryRepository.Item(
                "v2", "Song", "Another Artist", "2:33", null, 1L).author);
    }

    @Test
    public void downloadedFilesComeFromSuppliedCatalog() {
        JsonLibraryStore store = new JsonLibraryStore(new MapStorage());
        java.util.List<LibraryRepository.Item> downloaded = java.util.Arrays.asList(
                item("first", "First"), item("second", "Second"));
        LibraryModel model = new LibraryModel(store, downloaded, null, null, null, null, LABELS);
        boolean sawFirst = false;
        boolean sawSecond = false;
        for (LibraryModel.Row row : model.rows()) {
            if ("first".equals(row.id)) {
                sawFirst = true;
            }
            if ("second".equals(row.id)) {
                sawSecond = true;
            }
        }
        assertTrue(sawFirst);
        assertTrue(sawSecond);
    }

    @Test
    public void actionsToggleLikeDislikeAndPlaylists() {
        JsonLibraryStore store = new JsonLibraryStore(new MapStorage());
        LibraryActions actions = new LibraryActions(store);
        Track track = new Track("v1", "One", "Artist", "3:00", null);

        assertTrue(actions.toggleLike(track));
        assertTrue(actions.isLiked("v1"));
        assertTrue(actions.toggleDislike(track));
        assertTrue(actions.isDisliked("v1"));
        assertFalse(actions.isLiked("v1"));

        LibraryRepository.Playlist playlist = actions.createPlaylist("Mix");
        assertEquals(1, actions.playlists().size());
        assertTrue(actions.addToPlaylist(playlist.id, track));
        assertTrue(actions.deletePlaylist(playlist.id));
        assertTrue(actions.playlists().isEmpty());

        actions.clearLocalHistory();
        assertTrue(actions.history().isEmpty());
        assertNull(actions.feedbackSync("v1", true, false)); // signed out
    }

    @Test
    public void accountTabsRenderAndOpen() {
        java.util.List<YtMusic.AccountTab> tabs =
                new java.util.ArrayList<YtMusic.AccountTab>();
        tabs.add(new YtMusic.AccountTab("History (paused)", "cAg%3D", true));
        tabs.add(new YtMusic.AccountTab("Playlists", null, false)); // separator
        tabs.add(new YtMusic.AccountTab("My playlist", "cASyBCJQTF", true));

        LibraryModel model = new LibraryModel(null, null, null, tabs, null, null, LABELS);
        int header = -1;
        int historyRow = -1;
        int playlistRow = -1;
        for (int i = 0; i < model.rows().size(); i++) {
            LibraryModel.Row row = model.rows().get(i);
            if (row.kind == LibraryModel.Kind.HEADER && "Account".equals(row.title)) {
                header = i;
            }
            if ("cAg%3D".equals(row.channelParams)) {
                historyRow = i;
            }
            if ("cASyBCJQTF".equals(row.channelParams)) {
                playlistRow = i;
            }
        }
        assertTrue("account header", header >= 0);
        assertTrue("history tab row", historyRow == header + 1);

        // The "Playlists" separator is never rendered.
        assertEquals(historyRow + 1, playlistRow);

        LibraryModel.Intent open = model.resolveClick(historyRow);
        assertEquals(LibraryModel.IntentType.OPEN_ACCOUNT_TAB, open.type);
        assertEquals("FEmy_youtube", open.channelId);
        assertEquals("cAg%3D", open.channelParams);
        assertEquals("History (paused)", open.channelTitle);
        assertFalse("tab rows are not playable tracks", model.isActionable(historyRow));
    }
}
