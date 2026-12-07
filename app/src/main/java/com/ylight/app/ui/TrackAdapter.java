package com.ylight.app.ui;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.ylight.app.R;
import com.ylight.app.innertube.Track;

import java.util.ArrayList;
import java.util.List;

/** Minimal two-line list adapter over framework ListView. */
public final class TrackAdapter extends BaseAdapter {

    private final Activity activity;
    public final List<Track> tracks = new ArrayList<Track>();

    public TrackAdapter(Activity activity) {
        this.activity = activity;
    }

    public void setTracks(List<Track> tracks) {
        this.tracks.clear();
        this.tracks.addAll(tracks);
        notifyDataSetChanged();
    }

    @Override
    public int getCount() {
        return tracks.size();
    }

    @Override
    public Track getItem(int position) {
        return tracks.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View row = convertView;
        if (row == null) {
            row = LayoutInflater.from(activity)
                    .inflate(R.layout.list_item_track, parent, false);
        }
        Track track = tracks.get(position);
        TextView title = row.findViewById(R.id.track_title);
        TextView subtitle = row.findViewById(R.id.track_subtitle);
        title.setText(track.title != null ? track.title : track.videoId);
        String sub = track.author != null ? track.author : "";
        if (track.durationText != null) {
            sub = sub.isEmpty() ? track.durationText : sub + " · " + track.durationText;
        }
        subtitle.setText(sub);
        return row;
    }
}
