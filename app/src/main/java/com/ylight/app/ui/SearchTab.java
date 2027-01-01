package com.ylight.app.ui;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import com.ylight.app.AppWiring;
import com.ylight.app.R;
import com.ylight.app.innertube.Track;
import com.ylight.app.innertube.TrackQueue;
import com.ylight.app.innertube.YtMusic;
import com.ylight.app.ml.MusicFilter;
import com.ylight.app.player.PlaybackService;
import com.ylight.app.search.SuggestionRows;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/** Search tab: query box, recent queries and results. */
public final class SearchTab {

    private final Activity activity;
    private final View view;
    private final ListView list;
    private final TrackAdapter adapter;
    private final EditText queryField;
    private final View filters;
    private final View sourceRow;
    private final TextView sourceLabel;
    private final ImageView sourceIcon;
    private final ExecutorService io = Executors.newSingleThreadExecutor();
    private final Handler main = new Handler(Looper.getMainLooper());
    private boolean showingHistory;
    private boolean showingSuggestions;
    private int suggestionGeneration;
    private YtMusic.SearchResult result;
    private int filterMode;

    private static final int FILTER_ALL = 0;
    private static final int FILTER_TRACKS = 1;
    private static final int FILTER_CHANNELS = 2;
    private static final int FILTER_PLAYLISTS = 3;
    private static final int FILTER_ALBUMS = 4;
    private static final int FILTER_VIDEOS = 5;
    private static final int FILTER_ARTISTS = 6;

    public SearchTab(Activity activity) {
        this.activity = activity;
        view = LayoutInflater.from(activity).inflate(R.layout.search_tab, null);
        queryField = view.findViewById(R.id.search_query);
        View go = view.findViewById(R.id.search_go);
        list = view.findViewById(R.id.search_results);
        filters = view.findViewById(R.id.search_filters);
        sourceRow = view.findViewById(R.id.search_source_row);
        sourceLabel = view.findViewById(R.id.search_source);
        sourceIcon = view.findViewById(R.id.search_source_icon);
        adapter = new TrackAdapter(activity);
        adapter.setOnTrackLongClick(new TrackAdapter.OnTrackLongClick() {
            @Override
            public void onLongClick(Track track, int position) {
                if (isCardRow(track)) {
                    return;
                }
                TrackActions.show(activity, track);
            }
        });
        list.setAdapter(adapter);

        setFilterButton(R.id.search_filter_all, FILTER_ALL);
        setFilterButton(R.id.search_filter_tracks, FILTER_TRACKS);
        setFilterButton(R.id.search_filter_channels, FILTER_CHANNELS);
        setFilterButton(R.id.search_filter_playlists, FILTER_PLAYLISTS);
        setFilterButton(R.id.search_filter_albums, FILTER_ALBUMS);
        setFilterButton(R.id.search_filter_videos, FILTER_VIDEOS);
        setFilterButton(R.id.search_filter_artists, FILTER_ARTISTS);

        go.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                search(String.valueOf(queryField.getText()));
            }
        });
        queryField.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            @Override
            public boolean onEditorAction(TextView v, int actionId, android.view.KeyEvent event) {
                search(String.valueOf(v.getText()));
                return true;
            }
        });
        queryField.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override
            public void afterTextChanged(Editable s) {
                String text = s != null ? s.toString() : "";
                boolean idle = showingHistory || showingSuggestions;
                if (idle && text.trim().length() >= 2) {
                    requestSuggestions(text.trim());
                } else if (idle || text.trim().isEmpty()) {
                    cancelSuggestions();
                    showHistory(text);
                }
            }
        });
        list.setOnItemClickListener(new android.widget.AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(android.widget.AdapterView<?> parent, View view,
                                    int position, long id) {
                if (position < 0 || position >= adapter.tracks.size()) {
                    return;
                }
                Track row = adapter.tracks.get(position);
                if (showingSuggestions || showingHistory) {
                    boolean header = showingSuggestions
                            ? position < suggestionFlags.size()
                            && suggestionFlags.get(position)
                            : row.title != null && row.title.equals(
                            activity.getString(R.string.search_recent));
                    if (row.title != null && !header) {
                        queryField.setText(row.title);
                        queryField.setSelection(row.title.length());
                        search(row.title);
                    }
                    return;
                }
                if (row.videoId != null && row.videoId.startsWith("spelling:")) {
                    // Tap the corrected query: search for it.
                    String corrected = row.videoId.substring("spelling:".length());
                    queryField.setText(corrected);
                    queryField.setSelection(corrected.length());
                    search(corrected);
                    return;
                }
                if (row.videoId != null && row.videoId.startsWith("channel:")) {
                    activity.startActivity(CollectionActivity.channelIntent(activity,
                            row.videoId.substring("channel:".length()), null, row.title,
                            TabBar.TAB_SEARCH));
                    return;
                }
                if (row.videoId != null && row.videoId.startsWith("server:")) {
                    activity.startActivity(CollectionActivity.serverPlaylistIntent(activity,
                            row.videoId.substring("server:".length()), null, row.title,
                            TabBar.TAB_SEARCH));
                    return;
                }
                if (row.videoId != null && row.videoId.startsWith("album:")) {
                    activity.startActivity(CollectionActivity.albumIntent(activity,
                            row.videoId.substring("album:".length()), row.title,
                            TabBar.TAB_SEARCH));
                    return;
                }
                // The adapter list mixes channel:/server:/album: card rows
                // in front of the tracks; the queue snapshot must contain
                // playable tracks only, with the tapped index remapped.
                List<Track> snapshot = TrackQueue.sanitize(adapter.tracks);
                if (snapshot.isEmpty()) {
                    return;
                }
                int cleanIndex = Math.max(0, Math.min(
                        TrackQueue.mappedIndex(adapter.tracks, position),
                        snapshot.size() - 1));
                PlayPrompt.play(activity, row, snapshot, cleanIndex);
            }
        });
    }

    public View getView() {
        return view;
    }

    /** Called when the tab becomes visible: show recent queries if idle. */
    public void onSelected() {
        String query = queryField != null ? String.valueOf(queryField.getText()) : "";
        if (showingHistory || query.trim().isEmpty()) {
            showHistory(query);
        }
    }

    private void showHistory(String filter) {
        filters.setVisibility(View.GONE);
        sourceRow.setVisibility(View.GONE);
        result = null;
        List<String> queries = AppWiring.searchHistory() != null
                ? AppWiring.searchHistory().queries() : new ArrayList<String>();
        String needle = filter != null ? filter.trim().toLowerCase() : "";
        List<Track> rows = new ArrayList<Track>();
        if (!queries.isEmpty()) {
            rows.add(new Track("", activity.getString(R.string.search_recent), null, null, null));
        }
        for (String query : queries) {
            if (needle.isEmpty() || query.toLowerCase().contains(needle)) {
                rows.add(new Track("", query, null, null, null));
            }
        }
        adapter.setTracks(rows);
        showingHistory = !rows.isEmpty();
    }

    /** Debounced server suggestions; local history stays below them. */
    private void requestSuggestions(final String prefix) {
        final int generation = ++suggestionGeneration;
        main.removeCallbacks(suggestRunner);
        suggestRunner = new Runnable() {
            @Override
            public void run() {
                io.execute(new Runnable() {
                    @Override
                    public void run() {
                        List<String> found = null;
                        try {
                            found = YtMusic.suggestions(prefix);
                        } catch (Exception e) {
                            // Suggestions are auxiliary; fall back to history.
                        }
                        final List<String> result = found;
                        main.post(new Runnable() {
                            @Override
                            public void run() {
                                if (generation == suggestionGeneration) {
                                    showSuggestions(prefix, result);
                                }
                            }
                        });
                    }
                });
            }
        };
        main.postDelayed(suggestRunner, 300);
    }

    private Runnable suggestRunner;

    private void cancelSuggestions() {
        suggestionGeneration++;
        if (suggestRunner != null) {
            main.removeCallbacks(suggestRunner);
        }
        showingSuggestions = false;
    }

    /** Suggestion/history merge lives in core ({@link SuggestionRows}). */
    private void showSuggestions(String prefix, List<String> server) {
        filters.setVisibility(View.GONE);
        sourceRow.setVisibility(View.GONE);
        result = null;
        List<String> history = AppWiring.searchHistory() != null
                ? AppWiring.searchHistory().queries() : new ArrayList<String>();
        List<SuggestionRows.Row> merged = SuggestionRows.merge(
                activity.getString(R.string.search_suggestions),
                activity.getString(R.string.search_recent),
                server, history, prefix);
        if (merged.isEmpty()) {
            showHistory(prefix);
            return;
        }
        List<Track> rows = new ArrayList<Track>();
        suggestionFlags = new ArrayList<Boolean>();
        for (SuggestionRows.Row row : merged) {
            rows.add(new Track("", row.text, null, null, null));
            suggestionFlags.add(row.header);
        }
        adapter.setTracks(rows);
        showingSuggestions = true;
        showingHistory = false;
    }

    private List<Boolean> suggestionFlags = new ArrayList<Boolean>();

    private void search(final String q) {
        if (q == null || q.trim().isEmpty()) {
            return;
        }
        cancelSuggestions();
        showingHistory = false;
        goBusy(true);
        io.execute(new Runnable() {
            @Override
            public void run() {
                YtMusic.SearchResult found = null;
                Exception failure = null;
                try {
                    found = YtMusic.searchResult(q.trim());
                } catch (Exception e) {
                    android.util.Log.w("SearchTab", "search failed: " + e, e);
                    failure = e;
                }
                final YtMusic.SearchResult loaded = found;
                final Exception error = failure;
                main.post(new Runnable() {
                    @Override
                    public void run() {
                        goBusy(false);
                        if (error != null) {
                            Toast.makeText(activity,
                                    activity.getString(R.string.search_failed) + ": " + error.getMessage(),
                                    Toast.LENGTH_SHORT).show();
                            return;
                        }
                        if (AppWiring.searchHistory() != null) {
                            AppWiring.searchHistory().add(q.trim());
                        }
                        result = loaded;
                        filterMode = FILTER_ALL;
                        applyFilter();
                        setSource(result.fromMusic);
                        filters.setVisibility(View.VISIBLE);
                    }
                });
            }
        });
    }

    private void setSource(boolean music) {
        sourceLabel.setText(music ? R.string.source_music : R.string.source_youtube);
        sourceIcon.setImageResource(music
                ? R.drawable.ic_source_music : R.drawable.ic_source_video);
        sourceRow.setVisibility(View.VISIBLE);
    }

    private void setFilterButton(int id, final int mode) {
        view.findViewById(id).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                filterMode = mode;
                if (mode == FILTER_VIDEOS || mode == FILTER_ARTISTS) {
                    // These tabs have no rows in the unfiltered result: fetch.
                    searchFiltered(mode);
                } else {
                    applyFilter();
                }
            }
        });
    }

    private static boolean isCardRow(Track row) {
        return row != null && row.videoId != null
                && (row.videoId.startsWith("channel:")
                || row.videoId.startsWith("server:")
                || row.videoId.startsWith("album:"));
    }

    private void applyFilter() {
        if (result == null) {
            return;
        }
        List<Track> rows = new ArrayList<Track>();
        if (filterMode == FILTER_ALL) {
            // The corrected query (did-you-mean) as a tappable hint row.
            if (result.spelling != null && !result.spelling.isEmpty()) {
                rows.add(new Track("spelling:" + result.spelling,
                        activity.getString(R.string.search_did_you_mean,
                                result.spelling), null, null, null));
            }
            // The top result card first, then the grouped cards and tracks.
            if (result.topResult != null) {
                rows.add(cardRow(result.topResult));
            }
        }
        if (filterMode == FILTER_ALL || filterMode == FILTER_CHANNELS) {
            addCards(rows, result.channels, "channel:");
        }
        if (filterMode == FILTER_ALL || filterMode == FILTER_PLAYLISTS) {
            addCards(rows, result.playlists, "server:");
        }
        if (filterMode == FILTER_ALL || filterMode == FILTER_ALBUMS) {
            addCards(rows, result.albums, "album:");
        }
        if (filterMode == FILTER_ALL || filterMode == FILTER_TRACKS) {
            rows.addAll(MusicFilter.filter(result.tracks));
        }
        adapter.setTracks(rows);
    }

    /**
     * Filtered tabs that need their own request (Videos, Artists): the
     * unfiltered result has no such rows, so the tab fetches its filter.
     */
    private void searchFiltered(final int mode) {
        final String q = String.valueOf(queryField.getText()).trim();
        if (q.isEmpty()) {
            return;
        }
        goBusy(true);
        io.execute(new Runnable() {
            @Override
            public void run() {
                List<Track> rows = null;
                Exception failure = null;
                try {
                    if (mode == FILTER_ARTISTS) {
                        // Artist rows are collection cards (browse endpoints).
                        List<YtMusic.MixCard> cards = YtMusic.searchFilteredCards(
                                q, YtMusic.SearchFilter.ARTISTS);
                        rows = new ArrayList<Track>();
                        for (YtMusic.MixCard card : cards) {
                            if (card.browseId != null && (card.browseId.startsWith("UC")
                                    || card.browseId.startsWith("MPLA"))) {
                                rows.add(new Track("channel:" + card.browseId,
                                        card.title, card.subtitle, card.duration,
                                        card.thumbnailUrl));
                            }
                        }
                    } else {
                        rows = YtMusic.searchFiltered(q, YtMusic.SearchFilter.VIDEOS);
                    }
                } catch (Exception e) {
                    failure = e;
                }
                final List<Track> loaded = rows;
                final Exception error = failure;
                main.post(new Runnable() {
                    @Override
                    public void run() {
                        goBusy(false);
                        if (error != null || loaded == null) {
                            Toast.makeText(activity,
                                    activity.getString(R.string.search_failed)
                                            + (error != null && error.getMessage() != null
                                            ? ": " + error.getMessage() : ""),
                                    Toast.LENGTH_SHORT).show();
                            return;
                        }
                        adapter.setTracks(mode == FILTER_VIDEOS
                                ? MusicFilter.filter(loaded) : loaded);
                    }
                });
            }
        });
    }

    /** A top result as a card row, prefixed by its browse target. */
    private Track cardRow(YtMusic.MixCard card) {
        String id = card.browseId != null ? card.browseId : "";
        String prefix = id.startsWith("UC") || id.startsWith("MPLA") ? "channel:"
                : id.startsWith("MPRE") ? "album:" : "server:";
        return new Track(prefix + id, card.title, card.subtitle,
                card.duration, card.thumbnailUrl);
    }

    private static void addCards(List<Track> rows, List<YtMusic.MixCard> cards,
                                 String prefix) {
        if (cards == null) {
            return;
        }
        for (YtMusic.MixCard card : cards) {
            rows.add(new Track(prefix + card.browseId, card.title, card.subtitle,
                    card.duration, card.thumbnailUrl));
        }
    }

    private void goBusy(boolean busy) {
        view.findViewById(R.id.search_go).setEnabled(!busy);
    }
}
