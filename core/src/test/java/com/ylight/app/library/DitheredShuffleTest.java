package com.ylight.app.library;

import com.ylight.app.innertube.Track;

import org.junit.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertTrue;

/**
 * JVM tests for the dithered shuffle (KB-03), ported from ytm-rs/Aeri
 * (Kinada) ui/shuffle.rs tests: artists spread out, albums take turns,
 * the track playing before is honoured, deterministic seeds.
 */
public class DitheredShuffleTest {

    /** "artist/album/title" rows. */
    private static List<Track> tracks(String... songs) {
        List<Track> out = new ArrayList<Track>();
        for (String s : songs) {
            String[] p = s.split("/", -1);
            String artist = p.length > 0 ? p[0] : "";
            String album = p.length > 1 ? p[1] : "";
            String title = p.length > 2 ? p[2] : "";
            out.add(new Track(s, title, artist, null, null, album));
        }
        return out;
    }

    private static List<Track> shuffled(String[] songs, String[] before, long seed) {
        List<Track> v = tracks(songs);
        List<Track> beforeList = before != null && before.length > 0
                ? tracks(before) : null;
        List<Track> out = DitheredShuffle.shuffle(v, beforeList != null ? beforeList.get(beforeList.size() - 1) : null, seed);
        // Every song once.
        List<String> a = new ArrayList<String>();
        List<String> b = new ArrayList<String>(Arrays.asList(songs));
        for (Track t : out) {
            a.add(t.videoId);
        }
        java.util.Collections.sort(a);
        java.util.Collections.sort(b);
        assertEquals("every song once", a, b);
        return out;
    }

    private static List<String> artists(List<Track> v) {
        List<String> out = new ArrayList<String>();
        for (Track t : v) {
            out.add(t.author != null ? t.author : "");
        }
        return out;
    }

    private static int repeats(List<Track> v) {
        List<String> a = artists(v);
        int n = 0;
        for (int i = 0; i + 1 < a.size(); i++) {
            if (!a.get(i).isEmpty() && a.get(i).equals(a.get(i + 1))) {
                n++;
            }
        }
        return n;
    }

    private static int longest(List<Track> v) {
        List<String> a = artists(v);
        int best = 0;
        for (int i = 0; i < a.size(); i++) {
            int run = 0;
            for (int j = i; j < a.size() && a.get(j).equals(a.get(i)); j++) {
                run++;
            }
            if (run > best) {
                best = run;
            }
        }
        return best;
    }

    @Test
    public void noArtistPlaysTwiceInARowWhenThatCanBeHelped() {
        String[] songs = {"a/x/1", "a/x/2", "a/y/3", "a/y/4", "b/z/1", "b/z/2",
                "b/z/3", "c/w/1", "c/w/2", "d/v/1"};
        for (long seed = 0; seed < 500; seed++) {
            assertEquals("seed " + seed, 0, repeats(shuffled(songs, null, seed)));
        }
        String[] half = {"a/x/1", "a/x/2", "a/x/3", "b/y/1", "c/z/1", "d/w/1"};
        for (long seed = 0; seed < 500; seed++) {
            assertEquals("seed " + seed, 0, repeats(shuffled(half, null, seed)));
        }
    }

    @Test
    public void theFirstSongIsntByTheArtistPlaying() {
        for (long seed = 0; seed < 200; seed++) {
            List<Track> v = shuffled(new String[]{"a/x/1", "a/x/2", "b/y/1", "c/z/1"},
                    new String[]{"a/x/0"}, seed);
            assertNotEquals("seed " + seed, "a", artists(v).get(0));
            assertEquals("seed " + seed, 0, repeats(v));
        }
        for (long seed = 0; seed < 200; seed++) {
            List<Track> v = shuffled(new String[]{"a/x/1", "a/x/2", "b/y/1"},
                    new String[]{"a/x/0"}, seed);
            assertEquals("seed " + seed, Arrays.asList("b", "a", "a"), artists(v));
        }
    }

    @Test
    public void aRunBeforeCountsWhole() {
        for (long seed = 0; seed < 200; seed++) {
            List<Track> v = new ArrayList<Track>(tracks("a/x/0", "a/x/9"));
            List<Track> rest = tracks("a/x/1", "a/x/2", "b/y/1");
            v.addAll(DitheredShuffle.shuffle(rest, tracks("a/x/9").get(0), seed));
            assertEquals("seed " + seed, 2, longest(v));
        }
    }

    @Test
    public void mostlyOneArtistStillSpreadsOut() {
        String[] songs = {"a/x/1", "a/x/2", "a/x/3", "a/x/4", "a/x/5", "a/x/6",
                "b/y/1", "c/z/1", "d/w/1"};
        for (long seed = 0; seed < 500; seed++) {
            assertEquals("seed " + seed, 2, longest(shuffled(songs, null, seed)));
        }
    }

    @Test
    public void anArtistsAlbumsTakeTurns() {
        String[] songs = {"a/x/1", "a/x/2", "a/y/1", "a/y/2"};
        for (long seed = 0; seed < 200; seed++) {
            List<Track> v = shuffled(songs, null, seed);
            for (int i = 0; i + 1 < v.size(); i++) {
                assertNotEquals("seed " + seed, v.get(i).album, v.get(i + 1).album);
            }
        }
    }

    @Test
    public void theSameSeedGivesTheSameOrderAndOthersDiffer() {
        String[] songs = {"a/x/1", "a/x/2", "b/y/1", "b/y/2", "c/z/1", "c/z/2",
                "d/w/1", "e/v/1"};
        List<String> first = ids(songs, 7);
        assertEquals(first, ids(songs, 7));
        Set<List<String>> orders = new HashSet<List<String>>();
        for (long seed = 0; seed < 50; seed++) {
            orders.add(ids(songs, seed));
        }
        assertTrue("only " + orders.size() + " orders", orders.size() > 20);
    }

    private static List<String> ids(String[] songs, long seed) {
        List<String> out = new ArrayList<String>();
        for (Track t : shuffled(songs, null, seed)) {
            out.add(t.videoId);
        }
        return out;
    }

    @Test
    public void anyMixOfArtistsHasTheFewestInARow() {
        DitheredShuffleAccess.Rng rng = new DitheredShuffleAccess.Rng(42);
        for (long seed = 0; seed < 300; seed++) {
            int count = 2 + rng.below(30);
            int by = 1 + rng.below(8);
            String[] songs = new String[count];
            for (int i = 0; i < count; i++) {
                songs[i] = rng.below(by) + "/" + rng.below(3) + "/" + i;
            }
            List<Track> v = shuffled(songs, null, seed);
            List<String> a = artists(v);
            int most = 1;
            for (String x : a) {
                int c = 0;
                for (String y : a) {
                    if (y.equals(x)) {
                        c++;
                    }
                }
                if (c > most) {
                    most = c;
                }
            }
            int expected = (most + (a.size() - most + 1) - 1) / (a.size() - most + 1);
            assertEquals("seed " + seed, expected, longest(v));
        }
    }

    @Test
    public void orderStartsWithCurrentAndCoversEveryIndex() {
        List<Track> tracks = tracks("a/x/1", "a/x/2", "a/x/3", "b/y/1", "b/y/2", "c/z/1");
        for (long seed = 0; seed < 100; seed++) {
            int start = 2; // a/x/3
            int[] order = DitheredShuffle.order(tracks, start, seed);
            assertEquals(tracks.size(), order.length);
            assertEquals("current first", start, order[0]);
            boolean[] seen = new boolean[tracks.size()];
            for (int i : order) {
                assertTrue("in range", i >= 0 && i < tracks.size());
                assertTrue("unique", !seen[i]);
                seen[i] = true;
            }
            // Next is not by the same artist where that can be helped.
            assertNotEquals("next artist", "a", tracks.get(order[1]).author);
        }
    }

    @Test
    public void edgeCases() {
        assertTrue(DitheredShuffle.shuffle(new ArrayList<Track>(), null, 1).isEmpty());
        assertEquals(1, DitheredShuffle.shuffle(tracks("a/x/1"), null, 1).size());
        assertEquals("a/x/1", DitheredShuffle.shuffle(tracks("a/x/1"),
                tracks("a/x/0").get(0), 1).get(0).videoId);
        // One artist: every song still appears, in some order.
        Set<String> firsts = new HashSet<String>();
        for (long s = 0; s < 50; s++) {
            firsts.add(shuffled(new String[]{"a/x/1", "a/x/2", "a/x/3"}, null, s)
                    .get(0).videoId);
        }
        assertEquals(3, firsts.size());
        // Songs with no artist never count as a repeat.
        assertEquals(0, repeats(shuffled(new String[]{"/x/1", "/x/2", "/x/3", "a/y/1"},
                null, 3)));
        // Order of a single track is just itself.
        int[] one = DitheredShuffle.order(tracks("a/x/1"), 0, 1);
        assertEquals(1, one.length);
        assertEquals(0, one[0]);
    }

    @Test
    public void aBigLibraryShufflesQuickly() {
        String[] artists = {"", "a"};
        for (String artist : artists) {
            String[] songs = new String[5000];
            for (int i = 0; i < songs.length; i++) {
                String a = artist.isEmpty() ? "" : artist + i;
                songs[i] = a + "/x/" + i;
            }
            long start = System.nanoTime();
            List<Track> v = tracks(songs);
            List<Track> out = DitheredShuffle.shuffle(v, null, 1);
            assertEquals(5000, out.size());
            assertEquals(0, repeats(out));
            long ms = (System.nanoTime() - start) / 1_000_000L;
            assertTrue("took " + ms + " ms", ms < 10_000);
        }
    }

    /** Access to the private RNG for the randomized mix test. */
    private static final class DitheredShuffleAccess {
        static final class Rng {
            private final java.util.Random random;

            Rng(long seed) {
                random = new java.util.Random(seed);
            }

            int below(int n) {
                return random.nextInt(n);
            }
        }
    }
}
