package com.ylight.app.ui;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import com.ylight.app.R;
import com.ylight.app.innertube.Track;
import com.ylight.app.innertube.YtMusic;
import com.ylight.app.player.PlaybackService;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/** Search tab: query box + results list; tap plays the tapped track. */
public final class SearchTab {

    private final Activity activity;
    private final View view;
    private final ListView list;
    private final TrackAdapter adapter;
    private final ExecutorService io = Executors.newSingleThreadExecutor();
    private final Handler main = new Handler(Looper.getMainLooper());

    public SearchTab(Activity activity) {
        this.activity = activity;
        view = LayoutInflater.from(activity).inflate(R.layout.search_tab, null);
        final EditText query = view.findViewById(R.id.search_query);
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
                search(String.valueOf(query.getText()));
            }
        });
        query.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            @Override
            public boolean onEditorAction(TextView v, int actionId, android.view.KeyEvent event) {
                search(String.valueOf(v.getText()));
                return true;
            }
        });
        list.setOnItemClickListener(new android.widget.AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(android.widget.AdapterView<?> parent, View view,
                                    int position, long id) {
                List<Track> snapshot = new ArrayList<Track>(adapter.tracks);
                PlaybackService.playNow(snapshot, position);
            }
        });
    }

    public View getView() {
        return view;
    }

    private void search(final String q) {
        if (q == null || q.trim().isEmpty()) {
            return;
        }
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
