package com.ylight.app.ui;

import android.app.Activity;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.ylight.app.ImageLoader;
import com.ylight.app.R;
import com.ylight.app.Themes;
import com.ylight.app.innertube.Track;
import com.ylight.app.cache.CacheProvider;
import com.ylight.app.cache.CacheStore;
import com.ylight.app.library.LibraryProvider;
import com.ylight.app.library.LibraryRepository;
import com.ylight.app.player.PlaybackService;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/** Minimal two-line list adapter over framework ListView. */
public final class TrackAdapter extends BaseAdapter {

    private final Activity activity;
    public final List<Track> tracks = new ArrayList<Track>();
    private final Set<String> downloadedIds = new HashSet<>();
    private final Set<String> cachedIds = new HashSet<>();
    private android.graphics.drawable.Drawable rippleBackground;

    public interface OnTrackLongClick {
        void onLongClick(Track track, int position);
    }

    public interface OnDragHandleTouch {
        boolean onDragTouch(View handle, MotionEvent event, int position);
    }

    private OnTrackLongClick longClick;
    private OnDragHandleTouch dragTouch;
    private boolean dragHandleEnabled;

    public void setOnTrackLongClick(OnTrackLongClick listener) {
        this.longClick = listener;
    }

    public void setDragHandleEnabled(boolean enabled) {
        this.dragHandleEnabled = enabled;
    }

    public void setOnDragHandleTouch(OnDragHandleTouch listener) {
        this.dragTouch = listener;
    }

    public TrackAdapter(Activity activity) {
        this.activity = activity;
    }

    public void setTracks(List<Track> tracks) {
        this.tracks.clear();
        this.tracks.addAll(tracks);
        refreshBadges();
        notifyDataSetChanged();
    }

    /** Rebuilds downloaded/cached badge sets with two IN queries. */
    public void refreshBadges() {
        downloadedIds.clear();
        cachedIds.clear();
        if (tracks.isEmpty()) {
            return;
        }
        List<String> ids = new ArrayList<>(tracks.size());
        for (Track t : tracks) {
            if (t.videoId != null) {
                ids.add(t.videoId);
            }
        }
        try {
            LibraryRepository repo = LibraryProvider.get();
            if (repo != null) {
                downloadedIds.addAll(repo.downloadedIds(ids));
            }
        } catch (Exception ignored) {
        }
        try {
            CacheStore cache = CacheProvider.get();
            if (cache != null) {
                cachedIds.addAll(cache.cachedIds(ids));
            }
        } catch (Exception ignored) {
        }
    }

    private android.graphics.drawable.Drawable rippleBackground() {
        if (rippleBackground == null) {
            android.content.res.TypedArray ta = activity.getTheme()
                    .obtainStyledAttributes(
                            new int[]{android.R.attr.selectableItemBackground});
            try {
                rippleBackground = ta.getDrawable(0);
            } finally {
                ta.recycle();
            }
        }
        // Never share one RippleDrawable across rows: its bounds/state
        // are per-view, a shared instance stomps every row in turn
        // (whole-list gray flicker). Mutate gives each row its own.
        return rippleBackground.mutate();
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

    private static final java.util.regex.Pattern VIDEO_ID_PATTERN =
            java.util.regex.Pattern.compile("[A-Za-z0-9_-]{11}");

    /** Thumbnail URL: the track's own, or the standard video thumbnail by id. */
    public static String thumbUrlFor(Track track) {
        return thumbUrlFor(track, "hqdefault");
    }

    /** Rows use mqdefault, the player artwork hqdefault: same fallback frame, half the bytes. */
    public static String thumbUrlFor(Track track, String quality) {
        if (track.thumbnailUrl != null && !track.thumbnailUrl.isEmpty()) {
            return track.thumbnailUrl;
        }
        if (track.videoId != null && VIDEO_ID_PATTERN.matcher(track.videoId).matches()) {
            return "https://i.ytimg.com/vi/" + track.videoId + "/" + quality + ".jpg";
        }
        return null;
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
        boolean current = false;
        try {
            Track now = PlaybackService.currentTrack();
            current = now != null && track.videoId != null
                    && track.videoId.equals(now.videoId);
        } catch (Exception ignored) {
        }
        int accent = Themes.accentColor(activity);
        if (current) {
            row.setBackground(new android.graphics.drawable.ColorDrawable(
                    (accent & 0x00FFFFFF) | (0x33 << 24)));
            title.setTextColor(accent);
            title.setTypeface(Typeface.DEFAULT_BOLD);
        } else {
            row.setBackground(rippleBackground());
            title.setTextColor(activity.getColor(R.color.text_primary));
            title.setTypeface(Typeface.DEFAULT);
        }
        boolean downloaded = downloadedIds.contains(track.videoId);
        boolean cached = !downloaded && cachedIds.contains(track.videoId);
        ImageView dlBadge = row.findViewById(R.id.track_badge_downloaded);
        dlBadge.setVisibility(downloaded ? View.VISIBLE : View.GONE);
        if (downloaded) {
            dlBadge.setColorFilter(accent);
        }
        ImageView cacheBadge = row.findViewById(R.id.track_badge_cached);
        cacheBadge.setVisibility(cached ? View.VISIBLE : View.GONE);
        if (cached) {
            cacheBadge.setColorFilter(activity.getColor(R.color.text_secondary));
        }
        String thumbUrl = thumbUrlFor(track, "mqdefault");
        boolean hasThumb = thumbUrl != null && !thumbUrl.isEmpty();
        thumb.setVisibility(hasThumb ? View.VISIBLE : View.GONE);
        View thumbFrame = row.findViewById(R.id.track_thumb_frame);
        boolean showFrame = hasThumb || downloaded || cached;
        thumbFrame.setVisibility(showFrame ? View.VISIBLE : View.GONE);
        View text = row.findViewById(R.id.track_text);
        int textStart = showFrame
                ? (int) (12 * row.getResources().getDisplayMetrics().density) : 0;
        text.setPaddingRelative(textStart, 0, 0, 0);
        if (hasThumb) {
            ImageLoader.load(thumbUrl, thumb);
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
        ImageView drag = row.findViewById(R.id.track_drag);
        drag.setVisibility(dragHandleEnabled ? View.VISIBLE : View.GONE);
        if (dragHandleEnabled) {
            drag.setOnTouchListener(new View.OnTouchListener() {
                @Override
                public boolean onTouch(View v, MotionEvent event) {
                    return dragTouch != null && dragTouch.onDragTouch(v, event, itemPosition);
                }
            });
            // The handle's own gestures never open the row menu.
            drag.setOnLongClickListener(new View.OnLongClickListener() {
                @Override
                public boolean onLongClick(View v) {
                    return true;
                }
            });
        } else {
            drag.setOnTouchListener(null);
            drag.setOnLongClickListener(null);
        }
        return row;
    }
}
