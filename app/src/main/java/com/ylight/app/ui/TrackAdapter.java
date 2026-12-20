package com.ylight.app.ui;

import android.app.Activity;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;

import com.ylight.app.Fonts;
import com.ylight.app.ImageLoader;
import com.ylight.app.R;
import com.ylight.app.Themes;
import com.ylight.app.format.TrackFormat;
import com.ylight.app.innertube.Track;
import com.ylight.app.innertube.TrackQueue;
import com.ylight.app.cache.CacheManager;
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
    private android.graphics.drawable.Drawable selectionDrawable;
    private int selectionAccent;
    private ColorStateList selectionTint;
    private int selectionTintAccent;
    private boolean selectionMode;
    private final Set<String> selectedIds = new HashSet<String>();
    private OnSelectionListener selectionListener;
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

    public interface OnSelectionListener {
        void onSelectionChanged(int count, boolean active);
    }

    private OnTrackLongClick longClick;
    private OnDragHandleTouch dragTouch;
    private boolean dragHandleEnabled;

    public void setOnSelectionListener(OnSelectionListener listener) {
        this.selectionListener = listener;
    }

    public boolean isSelectionMode() {
        return selectionMode;
    }

    public int selectedCount() {
        return selectedIds.size();
    }

    public static boolean isSelectable(Track track) {
        return TrackQueue.isPlayable(track);
    }

    public boolean isTrackSelected(Track track) {
        return track != null && track.videoId != null
                && selectedIds.contains(track.videoId);
    }

    public void startSelection(Track track) {
        if (!isSelectable(track)) {
            return;
        }
        selectionMode = true;
        selectedIds.clear();
        selectedIds.add(track.videoId);
        notifyDataSetChanged();
        notifySelectionChanged();
    }

    public void toggleSelection(Track track) {
        if (!isSelectable(track)) {
            return;
        }
        if (!selectionMode) {
            startSelection(track);
            return;
        }
        if (!selectedIds.remove(track.videoId)) {
            selectedIds.add(track.videoId);
        }
        if (selectedIds.isEmpty()) {
            selectionMode = false;
        }
        notifyDataSetChanged();
        notifySelectionChanged();
    }

    public void selectAll() {
        selectedIds.clear();
        for (Track track : tracks) {
            if (isSelectable(track)) {
                selectedIds.add(track.videoId);
            }
        }
        selectionMode = !selectedIds.isEmpty();
        notifyDataSetChanged();
        notifySelectionChanged();
    }

    public void clearSelection() {
        if (!selectionMode && selectedIds.isEmpty()) {
            return;
        }
        selectionMode = false;
        selectedIds.clear();
        notifyDataSetChanged();
        notifySelectionChanged();
    }

    public int selectableCount() {
        int count = 0;
        for (Track track : tracks) {
            if (isSelectable(track)) {
                count++;
            }
        }
        return count;
    }

    public List<Track> selectedTracks() {
        List<Track> out = new ArrayList<Track>();
        for (Track track : tracks) {
            if (isSelectable(track) && selectedIds.contains(track.videoId)) {
                out.add(track);
            }
        }
        return out;
    }

    public boolean allSelected() {
        int selectable = 0;
        int selected = 0;
        for (Track track : tracks) {
            if (isSelectable(track)) {
                selectable++;
                if (selectedIds.contains(track.videoId)) {
                    selected++;
                }
            }
        }
        return selectable > 0 && selected == selectable;
    }

    private void notifySelectionChanged() {
        if (selectionListener != null) {
            selectionListener.onSelectionChanged(selectedIds.size(), selectionMode);
        }
    }

    public void setOnTrackLongClick(OnTrackLongClick listener) {
        this.longClick = listener;
    }

    public void setDragHandleEnabled(boolean enabled) {
        this.dragHandleEnabled = enabled;
    }

    public void setOnDragHandleTouch(OnDragHandleTouch listener) {
        this.dragTouch = listener;
    }

    private final Runnable cacheListener = new Runnable() {
        @Override
        public void run() {
            if (activity.isFinishing() || activity.isDestroyed()) {
                return;
            }
            refreshBadges();
        }
    };

    public TrackAdapter(Activity activity) {
        this.activity = activity;
        CacheManager.addListener(cacheListener);
    }

    public void setTracks(List<Track> tracks) {
        this.tracks.clear();
        this.tracks.addAll(tracks);
        if (selectionMode) {
            Set<String> valid = new HashSet<String>();
            for (Track track : this.tracks) {
                if (isSelectable(track)) {
                    valid.add(track.videoId);
                }
            }
            selectedIds.retainAll(valid);
            if (selectedIds.isEmpty()) {
                selectionMode = false;
            }
        }
        refreshBadges();
        notifySelectionChanged();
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
            com.ylight.app.download.LocalDownloads downloads =
                    com.ylight.app.download.DownloadedProvider.get();
            if (downloads != null) {
                downloadedIds.addAll(downloads.videoIds(ids));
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

    private android.graphics.drawable.Drawable selectionDrawable(int accent) {
        if (selectionDrawable == null || selectionAccent != accent) {
            selectionDrawable = new android.graphics.drawable.ColorDrawable(
                    (accent & 0x00FFFFFF) | (0x44 << 24));
            selectionAccent = accent;
        }
        return selectionDrawable;
    }

    private ColorStateList selectionTint(int accent) {
        if (selectionTint == null || selectionTintAccent != accent) {
            selectionTint = new ColorStateList(
                    new int[][]{new int[]{android.R.attr.state_checked}, new int[]{}},
                    new int[]{accent, Themes.textSecondary(activity)});
            selectionTintAccent = accent;
        }
        return selectionTint;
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
        return thumbUrlFor(track.videoId, track.thumbnailUrl, quality);
    }

    /** Own thumbnail URL, or the standard YouTube frame for a bare video id. */
    public static String thumbUrlFor(String videoId, String ownThumbUrl, String quality) {
        if (ownThumbUrl != null && !ownThumbUrl.isEmpty()) {
            return ownThumbUrl;
        }
        if (videoId != null && VIDEO_ID_PATTERN.matcher(videoId).matches()) {
            return "https://i.ytimg.com/vi/" + videoId + "/" + quality + ".jpg";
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
        CheckBox select;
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
            holder.select = row.findViewById(R.id.track_select);
            row.setTag(holder);
        } else {
            holder = (Holder) row.getTag();
        }
        // Recycled rows must not inherit drag offsets from a previous bind.
        row.setTranslationY(0);
        row.setTranslationZ(0);
        Track track = tracks.get(position);
        final Track clickable = track;
        // Library section headers ride through this adapter with an empty id.
        boolean header = track.videoId == null || track.videoId.isEmpty();
        boolean selectable = isSelectable(track);
        boolean selected = selectionMode && selectable
                && selectedIds.contains(track.videoId);
        // Long-press opens the track menu everywhere; selection is an
        // explicit checkbox affordance when the list has a SelectionBar.
        boolean showSelect = selectable && (selectionMode || selectionListener != null);
        holder.select.setVisibility(showSelect ? View.VISIBLE : View.GONE);
        if (showSelect) {
            holder.select.setChecked(selected);
            holder.select.setButtonTintList(selectionTint(Themes.accentColor(activity)));
            holder.select.setContentDescription(activity.getString(
                    selected ? R.string.selection_deselect_track
                            : R.string.selection_select_track,
                    track.title != null ? track.title : track.videoId));
            holder.select.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (selectionMode) {
                        toggleSelection(clickable);
                    } else {
                        startSelection(clickable);
                    }
                }
            });
        } else {
            holder.select.setChecked(false);
            holder.select.setContentDescription(null);
            holder.select.setOnClickListener(null);
        }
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
        if (selected) {
            if (row.getForeground() != selectionDrawable(accent)) {
                row.setForeground(selectionDrawable(accent));
            }
            holder.title.setTextColor(accent);
            holder.title.setTypeface(Fonts.bold(activity));
        } else if (current) {
            if (row.getForeground() != highlightDrawable(accent)) {
                row.setForeground(highlightDrawable(accent));
            }
            holder.title.setTextColor(accent);
            holder.title.setTypeface(Fonts.bold(activity));
        } else {
            if (row.getForeground() != null) {
                row.setForeground(null);
            }
            holder.title.setTextColor(header
                    ? Themes.textSecondary(activity) : Themes.textPrimary(activity));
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
            holder.badgeCached.setColorFilter(Themes.textSecondary(activity));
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
        final int itemPosition = position;
        final boolean canSelect = selectable;
        // A row with a long-click listener is long-clickable and swallows the
        // normal tap itself, so forward taps to the ListView's item listener.
        row.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (selectionMode) {
                    if (canSelect) {
                        toggleSelection(clickable);
                    }
                    return;
                }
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
                if (canSelect) {
                    if (selectionMode) {
                        toggleSelection(clickable);
                    } else {
                        startSelection(clickable);
                    }
                    return true;
                }
                return false;
            }
        });
        boolean showDrag = dragHandleEnabled && !header && !selectionMode;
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
