package com.ylight.app.ui;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import com.ylight.app.AppWiring;
import com.ylight.app.R;
import com.ylight.app.innertube.Track;
import com.ylight.app.innertube.YtMusic;
import com.ylight.app.player.PlaybackService;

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
    private final ExecutorService io = Executors.newSingleThreadExecutor();
    private final Handler main = new Handler(Looper.getMainLooper());
    private boolean showingHistory;
    private boolean showingSuggestions;
    private int suggestionGeneration;

    public SearchTab(Activity activity) {
        this.activity = activity;
        view = LayoutInflater.from(activity).inflate(R.layout.search_tab, null);
        queryField = view.findViewById(R.id.search_query);
        View go = view.findViewById(R.id.search_go);
        list = view.findViewById(R.id.search_results);
        adapter = new TrackAdapter(activity);
        adapter.setOnTrackLongClick(new TrackAdapter.OnTrackLongClick() {
            @Override
            public void onLongClick(Track track, int position) {
                TrackActions.show(activity, track);
            }
        });
        list.setAdapter(adapter);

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
                    if (row.title != null && !row.title.equals(
                            activity.getString(R.string.search_recent))
                            && !row.title.equals(activity.getString(R.string.search_suggestions))) {
                        queryField.setText(row.title);
                        queryField.setSelection(row.title.length());
                        search(row.title);
                    }
                    return;
                }
                List<Track> snapshot = new ArrayList<Track>(adapter.tracks);
                PlaybackService.playNow(snapshot, position);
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

    private void showSuggestions(String prefix, List<String> server) {
        List<String> history = AppWiring.searchHistory() != null
                ? AppWiring.searchHistory().queries() : new ArrayList<String>();
        String needle = prefix.toLowerCase();
        List<Track> rows = new ArrayList<Track>();
        if (server != null && !server.isEmpty()) {
            rows.add(new Track("", activity.getString(R.string.search_suggestions),
                    null, null, null));
            for (String suggestion : server) {
                rows.add(new Track("", suggestion, null, null, null));
            }
        }
        boolean anyHistory = false;
        for (String query : history) {
            if (query.toLowerCase().contains(needle)
                    && (server == null || !server.contains(query))) {
                if (!anyHistory) {
                    rows.add(new Track("", activity.getString(R.string.search_recent),
                            null, null, null));
                    anyHistory = true;
                }
                rows.add(new Track("", query, null, null, null));
            }
        }
        if (rows.isEmpty()) {
            showHistory(prefix);
            return;
        }
        adapter.setTracks(rows);
        showingSuggestions = true;
        showingHistory = false;
    }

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
                List<Track> found = null;
                Exception failure = null;
                try {
                    found = YtMusic.search(q.trim());
                } catch (Exception e) {
                    android.util.Log.w("SearchTab", "search failed: " + e, e);
                    failure = e;
                }
                final List<Track> result = found;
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
                        adapter.setTracks(result);
                    }
                });
            }
        });
    }

    private void goBusy(boolean busy) {
        view.findViewById(R.id.search_go).setEnabled(!busy);
    }
}
