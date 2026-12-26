package com.ylight.app.library;

import com.ylight.app.innertube.Track;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

/**
 * Shuffle that sounds random to a person: one artist's songs spread out
 * across the queue instead of landing back to back, and their albums take
 * turns among them. Spotify's "dithered" shuffle (2014): each artist's songs
 * get evenly spaced places from a random start, each a little off its spot,
 * and all merge by place.
 *
 * <p>Pure Java port of ytm-rs/Aeri (Kinada) {@code ui/shuffle.rs};
 * GPL-3.0-only. No two songs by one artist in a row, nor the first by the
 * artist that ends {@code before}, where any order can manage that; where
 * none can (mostly one artist), as few in a row as can be.
 */
public final class DitheredShuffle {

    private DitheredShuffle() {
    }

    /**
     * Shuffles a whole list (e.g. "Shuffle" on a playlist). {@code before}
     * is the track playing just before this list, or null.
     */
    public static List<Track> shuffle(List<Track> tracks, Track before) {
        return shuffle(tracks, before, System.nanoTime());
    }

    /** Deterministic-seed variant for tests. */
    public static List<Track> shuffle(List<Track> tracks, Track before, long seed) {
        List<Track> out = new ArrayList<Track>();
        if (tracks == null || tracks.isEmpty()) {
            return out;
        }
        out.addAll(tracks);
        List<Track> beforeList = before != null
                ? Collections.singletonList(before) : Collections.<Track>emptyList();
        List<Integer> indices = new ArrayList<Integer>(out.size());
        for (int i = 0; i < out.size(); i++) {
            indices.add(i);
        }
        List<Integer> order = spread(out, indices, beforeList, new Rng(seed));
        List<Track> shuffled = new ArrayList<Track>(out.size());
        for (int index : order) {
            shuffled.add(out.get(index));
        }
        return shuffled;
    }

    /**
     * Shuffle order for the play queue: returns a permutation of all queue
     * indices with {@code startIndex} first, the rest shuffled after it with
     * {@code startIndex}'s track as the "before" (so the next track is not by
     * the same artist where that can be helped).
     */
    public static int[] order(List<Track> tracks, int startIndex, long seed) {
        if (tracks == null || tracks.isEmpty()) {
            return new int[0];
        }
        int n = tracks.size();
        int start = startIndex >= 0 && startIndex < n ? startIndex : 0;
        int[] result = new int[n];
        result[0] = start;
        if (n == 1) {
            return result;
        }
        List<Integer> rest = new ArrayList<Integer>(n - 1);
        for (int i = 0; i < n; i++) {
            if (i != start) {
                rest.add(i);
            }
        }
        List<Track> before = Collections.singletonList(tracks.get(start));
        List<Integer> order = spread(tracks, rest, before, new Rng(seed));
        for (int i = 0; i < order.size(); i++) {
            result[i + 1] = order.get(i);
        }
        return result;
    }

    /**
     * Shuffles {@code indices} (into {@code tracks}) in place, counting
     * {@code before} as the tracks played just before them.
     */
    private static List<Integer> spread(List<Track> tracks, List<Integer> indices,
                                        List<Track> before, Rng rng) {
        List<List<Integer>> artists = groups(tracks, indices, false);
        // Each artist's songs in order: their albums taking turns, each
        // album's songs shuffled.
        List<List<Integer>> songs = new ArrayList<List<Integer>>(artists.size());
        for (List<Integer> artistSongs : artists) {
            List<List<Integer>> albums = groups(tracks, artistSongs, true);
            for (List<Integer> album : albums) {
                for (int j = album.size() - 1; j >= 1; j--) {
                    swap(album, j, rng.below(j + 1));
                }
            }
            songs.add(merge(albums, null, rng));
        }
        // The artist that ends `before`, and how many of theirs in a row it
        // ends with.
        Last last = null;
        if (!before.isEmpty()) {
            Track lastBefore = before.get(before.size() - 1);
            String key = artistKey(lastBefore);
            if (key != null) {
                for (int g = 0; g < artists.size(); g++) {
                    List<Integer> group = artists.get(g);
                    if (group.isEmpty()) {
                        continue;
                    }
                    if (key.equals(artistKey(tracks.get(group.get(0))))) {
                        int run = 0;
                        for (int i = before.size() - 1; i >= 0; i--) {
                            if (!key.equals(artistKey(before.get(i)))) {
                                break;
                            }
                            run++;
                        }
                        last = new Last(g, run);
                        break;
                    }
                }
            }
        }
        return merge(songs, last, rng);
    }

    private static void swap(List<Integer> list, int a, int b) {
        Integer tmp = list.get(a);
        list.set(a, list.get(b));
        list.set(b, tmp);
    }

    /** One placed item: its dithered place in 0..1 and its original index. */
    private static final class Placed {
        final double place;
        final int index;

        Placed(double place, int index) {
            this.place = place;
            this.index = index;
        }
    }

    /** The group just before, and how many of its items in a row it ends with. */
    private static final class Last {
        final int group;
        final int count;

        Last(int group, int count) {
            this.group = group;
            this.count = count;
        }
    }

    /** A group's next item, by its place (and the group, for a tie). */
    private static final class Front {
        final double place;
        final int group;
        /** Which of the group's items: no longer its next once that's taken. */
        final int at;

        Front(double place, int group, int at) {
            this.place = place;
            this.group = group;
            this.at = at;
        }
    }

    private static final Comparator<Front> FRONT_ORDER = new Comparator<Front>() {
        @Override
        public int compare(Front a, Front b) {
            int c = Double.compare(a.place, b.place);
            return c != 0 ? c : Integer.compare(a.group, b.group);
        }
    };

    /** Groups by remaining count (most first), then by group index. */
    private static final class Size {
        final int len;
        final int group;

        Size(int len, int group) {
            this.len = len;
            this.group = group;
        }
    }

    private static final Comparator<Size> SIZE_ORDER = new Comparator<Size>() {
        @Override
        public int compare(Size a, Size b) {
            int c = Integer.compare(b.len, a.len);
            return c != 0 ? c : Integer.compare(a.group, b.group);
        }
    };

    /**
     * All of {@code groups}' items: each group's given evenly spaced places
     * (in its order) and all merged by place, with as few from one group in
     * a row as can be, counting {@code last}: the group just before, and how
     * many of its items in a row that ended with.
     *
     * <p>Heaps keep it quick for a big library: each item costs a few steps
     * whatever the number of groups.
     */
    private static List<Integer> merge(List<List<Integer>> groups, Last last, Rng rng) {
        List<List<Placed>> placed = new ArrayList<List<Placed>>(groups.size());
        int total = 0;
        for (List<Integer> group : groups) {
            placed.add(dither(group, rng));
            total += group.size();
        }
        // The fewest in a row any order manages: a group's runs (for `last`'s,
        // the first going on from before) need one of the others between each two.
        int most = 1;
        for (int g = 0; g < placed.size(); g++) {
            int len = placed.get(g).size();
            int ahead = last != null && last.group == g ? last.count : 0;
            int needed = (len + ahead + (total - len + 1) - 1) / (total - len + 1);
            if (needed > most) {
                most = needed;
            }
        }
        // How far into each group, and how many it has left.
        final int[] taken = new int[placed.size()];
        PriorityQueue<Front> fronts = new PriorityQueue<Front>(16, FRONT_ORDER);
        PriorityQueue<Size> sizes = new PriorityQueue<Size>(16, SIZE_ORDER);
        for (int g = 0; g < placed.size(); g++) {
            List<Placed> group = placed.get(g);
            sizes.add(new Size(group.size(), g));
            if (!group.isEmpty()) {
                fronts.add(new Front(group.get(0).place, g, 0));
            }
        }
        List<Integer> order = new ArrayList<Integer>(total);
        int lastGroup = last != null ? last.group : -1;
        for (int left = total; left >= 1; left--) {
            // A group with too many left for the others to keep its runs that
            // short goes now (only the biggest can be: two at once would need
            // more than are left); otherwise the earliest place by another
            // group than the last.
            while (!sizes.isEmpty() && sizes.peek().len != leftIn(placed, taken, sizes.peek().group)) {
                sizes.poll();
            }
            Size top = sizes.peek();
            int tight = -1;
            if (top != null && top.len > most * (left - top.len)) {
                tight = top.group;
            }
            int g = tight != -1 ? tight : earliest(fronts, taken, lastGroup);
            if (g == -1) {
                g = earliest(fronts, taken, -1);
            }
            if (g == -1) {
                break;
            }
            order.add(placed.get(g).get(taken[g]).index);
            taken[g]++;
            lastGroup = g;
            if (taken[g] < placed.get(g).size()) {
                fronts.add(new Front(placed.get(g).get(taken[g]).place, g, taken[g]));
            }
            sizes.add(new Size(leftIn(placed, taken, g), g));
        }
        return order;
    }

    private static int leftIn(List<List<Placed>> placed, int[] taken, int g) {
        return placed.get(g).size() - taken[g];
    }

    /** The group whose next item has the earliest place, other than {@code skip}. */
    private static int earliest(PriorityQueue<Front> fronts, int[] taken, int skip) {
        Front held = null;
        int found = -1;
        while (true) {
            Front f = fronts.peek();
            if (f == null) {
                break;
            }
            if (f.at != taken[f.group]) {
                fronts.poll();
            } else if (f.group == skip && held == null) {
                held = fronts.poll();
            } else {
                found = f.group;
                break;
            }
        }
        if (held != null) {
            fronts.add(held);
        }
        return found;
    }

    /**
     * Evenly spaced places in 0..1 for the group's items, in their order:
     * from a random start, each up to a tenth of the spacing off its spot
     * (so never past its neighbours).
     */
    private static List<Placed> dither(List<Integer> items, Rng rng) {
        int n = items.size();
        double start = rng.unit();
        List<Placed> out = new ArrayList<Placed>(n);
        for (int j = 0; j < n; j++) {
            double place = (j + start + (rng.unit() - 0.5) * 0.2) / n;
            out.add(new Placed(place, items.get(j)));
        }
        return out;
    }

    /**
     * {@code items} grouped by key (artist, or album when {@code byAlbum}),
     * in order of first appearance; one without a key is a group of its own.
     */
    private static List<List<Integer>> groups(List<Track> tracks,
                                              List<Integer> items, boolean byAlbum) {
        Map<String, Integer> at = new HashMap<String, Integer>();
        List<List<Integer>> out = new ArrayList<List<Integer>>();
        for (int index : items) {
            Track track = tracks.get(index);
            String key = byAlbum ? albumKey(track) : artistKey(track);
            if (key != null) {
                Integer g = at.get(key);
                if (g == null) {
                    g = out.size();
                    at.put(key, g);
                    out.add(new ArrayList<Integer>());
                }
                out.get(g).add(index);
            } else {
                List<Integer> single = new ArrayList<Integer>();
                single.add(index);
                out.add(single);
            }
        }
        return out;
    }

    /** The track's (first) artist, by name: YLight keeps it in {@code author}. */
    static String artistKey(Track track) {
        if (track == null || track.author == null) {
            return null;
        }
        String name = track.author;
        int bullet = name.indexOf(" • ");
        if (bullet >= 0) {
            name = name.substring(0, bullet);
        }
        String lower = name.toLowerCase(java.util.Locale.ROOT);
        int cut = lower.length();
        for (String sep : new String[]{" & ", ",", " feat.", " feat ", " ft.", " ft ",
                " featuring ", " x ", " × "}) {
            int at = lower.indexOf(sep);
            if (at >= 0 && at < cut) {
                cut = at;
            }
        }
        name = name.substring(0, cut).trim().toLowerCase(java.util.Locale.ROOT);
        // Collapse runs of whitespace so "A  B" and "A B" group together.
        name = name.replaceAll("\\s+", " ");
        return name.isEmpty() ? null : name;
    }

    static String albumKey(Track track) {
        if (track == null || track.album == null) {
            return null;
        }
        String name = track.album.trim().toLowerCase(java.util.Locale.ROOT)
                .replaceAll("\\s+", " ");
        return name.isEmpty() ? null : name;
    }

    /** xorshift64: shuffling doesn't need a real RNG crate. */
    private static final class Rng {
        private long state;

        Rng(long seed) {
            state = seed * 0x9e3779b97f4a7c15L | 1L;
        }

        long next() {
            state ^= state << 13;
            state ^= state >>> 7;
            state ^= state << 17;
            return state;
        }

        int below(int n) {
            return (int) Long.remainderUnsigned(next(), (long) n);
        }

        /** In 0..1. */
        double unit() {
            return (double) (next() >>> 11) / (double) (1L << 53);
        }
    }
}
