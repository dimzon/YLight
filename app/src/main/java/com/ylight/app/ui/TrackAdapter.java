package com.ylight.app.ui;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.ylight.app.ImageLoader;
import com.ylight.app.R;
import com.ylight.app.innertube.Track;

import java.util.ArrayList;
import java.util.List;

/** Minimal two-line list adapter over framework ListView. */
public final class TrackAdapter extends BaseAdapter {

    private final Activity activity;
    public final List<Track> tracks = new ArrayList<Track>();

    public interface OnTrackLongClick {
        void onLongClick(Track track, int position);
    }

    private OnTrackLongClick longClick;

    public void setOnTrackLongClick(OnTrackLongClick listener) {
        this.longClick = listener;
    }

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
        ImageView thumb = row.findViewById(R.id.track_thumb);
        title.setText(track.title != null ? track.title : track.videoId);
        String sub = track.author != null ? track.author : "";
        if (track.durationText != null) {
            sub = sub.isEmpty() ? track.durationText : sub + " · " + track.durationText;
        }
        subtitle.setText(sub);
        boolean hasThumb = track.thumbnailUrl != null && !track.thumbnailUrl.isEmpty();
        thumb.setVisibility(hasThumb ? View.VISIBLE : View.GONE);
        View text = row.findViewById(R.id.track_text);
        int textStart = hasThumb
                ? (int) (12 * row.getResources().getDisplayMetrics().density) : 0;
        text.setPaddingRelative(textStart, 0, 0, 0);
        if (hasThumb) {
            ImageLoader.load(track.thumbnailUrl, thumb);
        } else {
            ImageLoader.load(null, thumb);
        }
        final Track clickable = track;
        final int itemPosition = position;
        // A row with a long-click listener is long-clickable and swallows the
        // normal tap itself, so forward taps to the ListView's item listener.
        row.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (parent instanceof AdapterView) {
                    ((AdapterView<?>) parent).performItemClick(
                            v, itemPosition, getItemId(itemPosition));
                }
            }
        });
        row.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                if (longClick != null && clickable.videoId != null
                        && !clickable.videoId.isEmpty()) {
                    longClick.onLongClick(clickable, itemPosition);
                    return true;
                }
                return false;
            }
        });
        return row;
    }
}
