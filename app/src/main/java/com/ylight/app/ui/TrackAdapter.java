package com.ylight.app.ui;

import android.app.Activity;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.ylight.app.Fonts;
import com.ylight.app.ImageLoader;
import com.ylight.app.R;
import com.ylight.app.Themes;
import com.ylight.app.format.TrackFormat;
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
    private android.graphics.drawable.Drawable highlightDrawable;
    private int highlightAccent;
    /** Live queue index of the current track when known (>= 0): highlight
     *  by position so duplicate videoIds do not all look "playing".
     *  -2 = fall back to videoId equality (non-queue lists). */
    private int currentIndex = -2;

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

    public void setCurrentIndex(int index) {
        this.currentIndex = index;
    }

    /** Rebind visible rows (highlight moved) without re-running the
     *  badge DB queries: the id set did not change. */
    public void notifyHighlightOnly() {
        notifyDataSetChanged();
    }

    /** Rebuilds downloaded/cached badge sets with two IN queries. */
    public void refreshBadges() {
        downloadedIds.clear();
        cachedIds.clear();
        if (tracks.isEmpty()) {
            notifyDataSetChanged();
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
        notifyDataSetChanged();
    }

    private android.graphics.drawable.Drawable highlightDrawable(int accent) {
        if (highlightDrawable == null || highlightAccent != accent) {
            highlightDrawable = new android.graphics.drawable.ColorDrawable(
                    (accent & 0x00FFFFFF) | (0x33 << 24));
            highlightAccent = accent;
        }
        return highlightDrawable;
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

    private static final class Holder {
        TextView title;
        TextView subtitle;
        TextView duration;
        ImageView thumb;
        View thumbFrame;
        ImageView badgeDownloaded;
        ImageView badgeCached;
        View text;
        ImageView drag;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View row = convertView;
        Holder holder;
        if (row == null) {
            row = LayoutInflater.from(activity)
                    .inflate(R.layout.list_item_track, parent, false);
            holder = new Holder();
            holder.title = row.findViewById(R.id.track_title);
            holder.subtitle = row.findViewById(R.id.track_subtitle);
            holder.duration = row.findViewById(R.id.track_duration);
            holder.thumb = row.findViewById(R.id.track_thumb);
            holder.thumbFrame = row.findViewById(R.id.track_thumb_frame);
            holder.badgeDownloaded = row.findViewById(R.id.track_badge_downloaded);
            holder.badgeCached = row.findViewById(R.id.track_badge_cached);
            holder.text = row.findViewById(R.id.track_text);
            holder.drag = row.findViewById(R.id.track_drag);
            row.setTag(holder);
        } else {
            holder = (Holder) row.getTag();
        }
        // Recycled rows must not inherit drag offsets from a previous bind.
        row.setTranslationY(0);
        row.setTranslationZ(0);
        Track track = tracks.get(position);
        // Library section headers ride through this adapter with an empty id.
        boolean header = track.videoId == null || track.videoId.isEmpty();
        holder.title.setTextSize(header ? 14 : 16);
        if (header) {
            holder.title.setText(track.title != null ? track.title : track.videoId);
            holder.title.setMaxLines(1);
            holder.title.setEllipsize(TextUtils.TruncateAt.END);
            holder.title.setSelected(false);
            holder.subtitle.setText("");
            holder.subtitle.setVisibility(View.GONE);
        } else {
            TrackFormat.Spec spec =
                    TrackFormats.specFor(activity, TrackFormat.Surface.LIST);
            TrackFormat.Lines lines = TrackFormat.format(track, spec);
            holder.title.setText(lines.title);
            if (spec.marquee) {
                // Marquee needs a single horizontally scrolling line;
                // maxLines(1) alone keeps the text static.
                holder.title.setSingleLine(true);
                holder.title.setHorizontallyScrolling(true);
                holder.title.setEllipsize(TextUtils.TruncateAt.MARQUEE);
                holder.title.setMarqueeRepeatLimit(-1);
                holder.title.setSelected(true);
            } else {
                holder.title.setSelected(false);
                holder.title.setSingleLine(false);
                holder.title.setMaxLines(spec.titleLines);
                holder.title.setHorizontallyScrolling(false);
                holder.title.setEllipsize(TextUtils.TruncateAt.END);
            }
            holder.subtitle.setText(lines.subtitle != null ? lines.subtitle : "");
            holder.subtitle.setVisibility(View.VISIBLE);
        }
        boolean hasDuration = !header && track.durationText != null
                && !track.durationText.isEmpty();
        holder.duration.setVisibility(hasDuration ? View.VISIBLE : View.GONE);
        if (hasDuration) {
            holder.duration.setText(track.durationText);
        }
        boolean current = false;
        if (!header) {
            if (currentIndex >= 0) {
                current = position == currentIndex;
            } else {
                try {
                    Track now = PlaybackService.currentTrack();
                    current = now != null && track.videoId != null
                            && track.videoId.equals(now.videoId);
                } catch (Exception ignored) {
                }
            }
        }
        int accent = Themes.accentColor(activity);
        // Highlight via foreground, never by replacing the row
        // background: swapping background drawables on every bind
        // (and sharing one ripple across rows) made the whole
        // list flash gray on each rebind.
        if (current) {
            if (row.getForeground() != highlightDrawable(accent)) {
                row.setForeground(highlightDrawable(accent));
            }
            holder.title.setTextColor(accent);
            holder.title.setTypeface(Fonts.bold(activity));
        } else {
            if (row.getForeground() != null) {
                row.setForeground(null);
            }
            holder.title.setTextColor(activity.getColor(header
                    ? R.color.text_secondary : R.color.text_primary));
            holder.title.setTypeface(header
                    ? Fonts.bold(activity) : Fonts.regular(activity));
        }
        boolean downloaded = !header && downloadedIds.contains(track.videoId);
        boolean cached = !downloaded && !header && cachedIds.contains(track.videoId);
        holder.badgeDownloaded.setVisibility(downloaded ? View.VISIBLE : View.GONE);
        holder.badgeDownloaded.setContentDescription(downloaded
                ? activity.getString(R.string.track_badge_downloaded) : null);
        if (downloaded) {
            holder.badgeDownloaded.setColorFilter(accent);
        }
        holder.badgeCached.setVisibility(cached ? View.VISIBLE : View.GONE);
        holder.badgeCached.setContentDescription(cached
                ? activity.getString(R.string.track_badge_cached) : null);
        if (cached) {
            holder.badgeCached.setColorFilter(activity.getColor(R.color.text_secondary));
        }
        String thumbUrl = !header ? thumbUrlFor(track, "mqdefault") : null;
        boolean hasThumb = thumbUrl != null && !thumbUrl.isEmpty();
        holder.thumb.setVisibility(hasThumb ? View.VISIBLE : View.GONE);
        boolean showFrame = hasThumb || downloaded || cached;
        holder.thumbFrame.setVisibility(showFrame ? View.VISIBLE : View.GONE);
        int textStart = showFrame
                ? (int) (12 * row.getResources().getDisplayMetrics().density) : 0;
        holder.text.setPaddingRelative(textStart, 0, 0, 0);
        if (hasThumb) {
            ImageLoader.load(thumbUrl, holder.thumb);
        } else {
            ImageLoader.load(null, holder.thumb);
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
        boolean showDrag = dragHandleEnabled && !header;
        holder.drag.setVisibility(showDrag ? View.VISIBLE : View.GONE);
        if (showDrag) {
            holder.drag.setOnTouchListener(new View.OnTouchListener() {
                @Override
                public boolean onTouch(View v, MotionEvent event) {
                    return dragTouch != null && dragTouch.onDragTouch(v, event, itemPosition);
                }
            });
            // The handle's own gestures never open the row menu.
            holder.drag.setOnLongClickListener(new View.OnLongClickListener() {
                @Override
                public boolean onLongClick(View v) {
                    return true;
                }
            });
        } else {
            holder.drag.setOnTouchListener(null);
            holder.drag.setOnLongClickListener(null);
        }
        return row;
    }
}
