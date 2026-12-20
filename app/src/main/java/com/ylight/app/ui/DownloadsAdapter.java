package com.ylight.app.ui;

import android.app.Activity;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.ylight.app.ImageLoader;
import com.ylight.app.R;
import com.ylight.app.Themes;
import com.ylight.app.download.DownloadJob;
import com.ylight.app.download.DownloadsModel;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/**
 * List adapter for the Downloads manager: section headers (in "All"),
 * pinned download jobs, automatic-cache queue jobs and completed downloads,
 * with the same check-box multi-select model as {@link TrackAdapter}.
 */
public final class DownloadsAdapter extends BaseAdapter {

    public interface OnSelectionListener {
        void onSelectionChanged();
    }

    public interface OnEntryClick {
        void onEntryClick(DownloadsModel.Entry entry);
    }

    public interface OnEntryLongClick {
        void onEntryLongClick(DownloadsModel.Entry entry);
    }

    private static final class Holder {
        CheckBox select;
        ImageView thumb;
        View thumbFrame;
        ImageView badge;
        TextView title;
        TextView subtitle;
        ProgressBar progress;
        TextView status;
    }

    private final Activity activity;
    private final List<DownloadsModel.Entry> entries = new ArrayList<DownloadsModel.Entry>();
    private final Set<String> selectedKeys = new LinkedHashSet<String>();
    private boolean selectionMode;
    private OnSelectionListener selectionListener;
    private OnEntryClick entryClick;
    private OnEntryLongClick entryLongClick;
    private Drawable selectedForeground;
    private int selectedForegroundAccent;
    private ColorStateList checkboxTint;
    private int checkboxTintAccent;

    public DownloadsAdapter(Activity activity) {
        this.activity = activity;
    }

    public void setOnSelectionListener(OnSelectionListener listener) {
        this.selectionListener = listener;
    }

    public void setOnEntryClick(OnEntryClick listener) {
        this.entryClick = listener;
    }

    public void setOnEntryLongClick(OnEntryLongClick listener) {
        this.entryLongClick = listener;
    }

    public void setEntries(List<DownloadsModel.Entry> newEntries) {
        entries.clear();
        if (newEntries != null) {
            entries.addAll(newEntries);
        }
        if (selectionMode) {
            Set<String> valid = new LinkedHashSet<String>();
            for (DownloadsModel.Entry entry : entries) {
                if (!entry.isHeader() && entry.selectionKey() != null) {
                    valid.add(entry.selectionKey());
                }
            }
            selectedKeys.retainAll(valid);
            if (selectedKeys.isEmpty()) {
                selectionMode = false;
            }
        }
        notifyDataSetChanged();
        notifySelectionChanged();
    }

    public boolean isSelectionMode() {
        return selectionMode;
    }

    public int selectedCount() {
        return selectedKeys.size();
    }

    public int selectableCount() {
        int count = 0;
        for (DownloadsModel.Entry entry : entries) {
            if (!entry.isHeader() && entry.selectionKey() != null) {
                count++;
            }
        }
        return count;
    }

    public boolean allSelected() {
        int selectable = 0;
        int selected = 0;
        for (DownloadsModel.Entry entry : entries) {
            if (!entry.isHeader() && entry.selectionKey() != null) {
                selectable++;
                if (selectedKeys.contains(entry.selectionKey())) {
                    selected++;
                }
            }
        }
        return selectable > 0 && selected == selectable;
    }

    public boolean isSelected(DownloadsModel.Entry entry) {
        return entry != null && entry.selectionKey() != null
                && selectedKeys.contains(entry.selectionKey());
    }

    public void startSelection(DownloadsModel.Entry entry) {
        if (entry == null || entry.isHeader() || entry.selectionKey() == null) {
            return;
        }
        selectionMode = true;
        selectedKeys.clear();
        selectedKeys.add(entry.selectionKey());
        notifyDataSetChanged();
        notifySelectionChanged();
    }

    public void toggleSelection(DownloadsModel.Entry entry) {
        if (entry == null || entry.isHeader() || entry.selectionKey() == null) {
            return;
        }
        if (!selectionMode) {
            startSelection(entry);
            return;
        }
        if (!selectedKeys.remove(entry.selectionKey())) {
            selectedKeys.add(entry.selectionKey());
        }
        if (selectedKeys.isEmpty()) {
            selectionMode = false;
        }
        notifyDataSetChanged();
        notifySelectionChanged();
    }

    public void selectAll() {
        selectedKeys.clear();
        for (DownloadsModel.Entry entry : entries) {
            if (!entry.isHeader() && entry.selectionKey() != null) {
                selectedKeys.add(entry.selectionKey());
            }
        }
        selectionMode = !selectedKeys.isEmpty();
        notifyDataSetChanged();
        notifySelectionChanged();
    }

    public void clearSelection() {
        if (!selectionMode && selectedKeys.isEmpty()) {
            return;
        }
        selectionMode = false;
        selectedKeys.clear();
        notifyDataSetChanged();
        notifySelectionChanged();
    }

    public List<DownloadsModel.Entry> selectedEntries() {
        List<DownloadsModel.Entry> out = new ArrayList<DownloadsModel.Entry>();
        for (DownloadsModel.Entry entry : entries) {
            if (!entry.isHeader() && entry.selectionKey() != null
                    && selectedKeys.contains(entry.selectionKey())) {
                out.add(entry);
            }
        }
        return out;
    }

    private void notifySelectionChanged() {
        if (selectionListener != null) {
            selectionListener.onSelectionChanged();
        }
    }

    @Override
    public int getCount() {
        return entries.size();
    }

    @Override
    public DownloadsModel.Entry getItem(int position) {
        return entries.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public int getViewTypeCount() {
        return 2;
    }

    @Override
    public int getItemViewType(int position) {
        return entries.get(position).isHeader() ? 1 : 0;
    }

    @Override
    public boolean areAllItemsEnabled() {
        return false;
    }

    @Override
    public boolean isEnabled(int position) {
        return !entries.get(position).isHeader();
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        final DownloadsModel.Entry entry = entries.get(position);
        if (entry.isHeader()) {
            return buildHeader(entry);
        }
        View row = convertView;
        Holder holder;
        if (row == null || !(row.getTag() instanceof Holder)) {
            row = LayoutInflater.from(activity)
                    .inflate(R.layout.list_item_download, parent, false);
            holder = new Holder();
            holder.select = row.findViewById(R.id.download_select);
            holder.thumb = row.findViewById(R.id.download_thumb);
            holder.thumbFrame = row.findViewById(R.id.download_thumb_frame);
            holder.badge = row.findViewById(R.id.download_badge);
            holder.title = row.findViewById(R.id.download_title);
            holder.subtitle = row.findViewById(R.id.download_subtitle);
            holder.progress = row.findViewById(R.id.download_progress);
            holder.status = row.findViewById(R.id.download_status);
            row.setTag(holder);
        } else {
            holder = (Holder) row.getTag();
        }
        int accent = Themes.accentColor(activity);
        final DownloadsModel.Entry clickEntry = entry;
        boolean selectable = entry.selectionKey() != null;
        boolean selected = selectionMode && selectable && isSelected(entry);
        boolean showSelect = selectable && (selectionMode || selectionListener != null);
        holder.select.setVisibility(showSelect ? View.VISIBLE : View.GONE);
        if (showSelect) {
            holder.select.setChecked(selected);
            holder.select.setButtonTintList(checkboxTint(accent));
            holder.select.setContentDescription(activity.getString(
                    selected ? R.string.selection_deselect_track
                            : R.string.selection_select_track,
                    entry.title() != null ? entry.title() : entry.videoId()));
            holder.select.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (selectionMode) {
                        toggleSelection(clickEntry);
                    } else {
                        startSelection(clickEntry);
                    }
                }
            });
        } else {
            holder.select.setChecked(false);
            holder.select.setContentDescription(null);
            holder.select.setOnClickListener(null);
        }
        if (selected) {
            if (row.getForeground() != selectedDrawable(accent)) {
                row.setForeground(selectedDrawable(accent));
            }
        } else if (row.getForeground() != null) {
            row.setForeground(null);
        }
        holder.title.setText(entry.title() != null ? entry.title() : entry.videoId());
        holder.title.setTextColor(selected ? accent : Themes.textPrimary(activity));
        String author = entry.author();
        String sub = author != null ? author
                : (entry.videoId() != null ? entry.videoId() : "");
        String duration = entry.durationText();
        if (duration != null && !duration.isEmpty()) {
            sub = sub.isEmpty() ? duration : sub + " · " + duration;
        }
        holder.subtitle.setText(sub);
        String thumbUrl = entry.downloaded != null
                ? com.ylight.app.player.DownloadedLibrary.coverUrl(entry.downloaded)
                : TrackAdapter.thumbUrlFor(entry.videoId(), entry.thumbnailUrl(), "mqdefault");
        ImageLoader.load(thumbUrl, holder.thumb);
        holder.badge.setVisibility(entry.isCompleted() ? View.VISIBLE : View.GONE);
        if (entry.isCompleted()) {
            holder.badge.setColorFilter(accent);
        } else {
            holder.badge.clearColorFilter();
        }
        bindStatus(entry, holder, accent);
        row.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (selectionMode) {
                    toggleSelection(clickEntry);
                } else if (clickEntry.isCompleted() && entryClick != null) {
                    entryClick.onEntryClick(clickEntry);
                }
            }
        });
        row.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                if (entryLongClick != null) {
                    entryLongClick.onEntryLongClick(clickEntry);
                    return true;
                }
                if (clickEntry.selectionKey() == null) {
                    return false;
                }
                if (selectionMode) {
                    toggleSelection(clickEntry);
                } else {
                    startSelection(clickEntry);
                }
                return true;
            }
        });
        return row;
    }

    private View buildHeader(DownloadsModel.Entry entry) {
        String title;
        switch (entry.headerSection) {
            case DownloadsModel.SECTION_ACTIVE:
                title = activity.getString(R.string.downloads_section_active);
                break;
            case DownloadsModel.SECTION_FAILED:
                title = activity.getString(R.string.downloads_section_failed);
                break;
            default:
                title = activity.getString(R.string.downloads_section_done);
                break;
        }
        LinearLayout header = SectionHeader.build(activity, title,
                String.valueOf(entry.headerCount), null, null);
        return header;
    }

    private void bindStatus(DownloadsModel.Entry entry, Holder holder, int accent) {
        int state = entry.state();
        if (entry.isCompleted()) {
            holder.progress.setVisibility(View.GONE);
            holder.status.setVisibility(View.VISIBLE);
            holder.status.setTextColor(Themes.textSecondary(activity));
            holder.status.setText(activity.getString(R.string.downloads_status_done,
                    humanSize(entry.sizeBytes)));
            return;
        }
        String prefix = entry.kind == DownloadsModel.Kind.CACHE_JOB
                ? activity.getString(R.string.downloads_cache_prefix) + " · " : "";
        if (state == DownloadJob.STATE_RUNNING) {
            holder.status.setVisibility(View.VISIBLE);
            holder.status.setTextColor(accent);
            holder.progress.setVisibility(View.VISIBLE);
            holder.progress.setProgressTintList(ColorStateList.valueOf(accent));
            long total = entry.totalBytes();
            long written = entry.writtenBytes();
            if (total > 0) {
                int percent = (int) Math.max(0L, Math.min(100L,
                        written * 100L / total));
                holder.progress.setIndeterminate(false);
                holder.progress.setProgress(percent);
                holder.status.setText(prefix + activity.getString(
                        R.string.downloads_status_running, percent));
            } else {
                holder.progress.setIndeterminate(true);
                holder.status.setText(prefix + activity.getString(
                        R.string.downloads_status_running_indeterminate));
            }
        } else if (state == DownloadJob.STATE_PAUSED) {
            holder.status.setVisibility(View.VISIBLE);
            holder.status.setTextColor(accent);
            holder.progress.setVisibility(View.GONE);
            holder.status.setText(prefix + activity.getString(
                    R.string.downloads_status_paused));
        } else if (state == DownloadJob.STATE_FAILED) {
            holder.status.setVisibility(View.VISIBLE);
            holder.status.setTextColor(Themes.danger(activity));
            holder.progress.setVisibility(View.GONE);
            String error = entry.error();
            String base = prefix + activity.getString(R.string.downloads_status_failed);
            holder.status.setText(error != null && !error.isEmpty()
                    ? base + ": " + error : base);
        } else {
            holder.status.setVisibility(View.VISIBLE);
            holder.status.setTextColor(Themes.textSecondary(activity));
            holder.progress.setVisibility(View.GONE);
            holder.status.setText(prefix + activity.getString(
                    R.string.downloads_status_queued));
        }
    }

    private Drawable selectedDrawable(int accent) {
        if (selectedForeground == null || selectedForegroundAccent != accent) {
            selectedForeground = new ColorDrawable(
                    (accent & 0x00FFFFFF) | (0x44 << 24));
            selectedForegroundAccent = accent;
        }
        return selectedForeground;
    }

    private ColorStateList checkboxTint(int accent) {
        if (checkboxTint == null || checkboxTintAccent != accent) {
            checkboxTint = new ColorStateList(
                    new int[][]{new int[]{android.R.attr.state_checked}, new int[]{}},
                    new int[]{accent, Themes.textSecondary(activity)});
            checkboxTintAccent = accent;
        }
        return checkboxTint;
    }

    private static String humanSize(long bytes) {
        if (bytes <= 0) {
            return "0 KB";
        }
        if (bytes < 1024L * 1024L) {
            return String.format(Locale.US, "%.0f KB", bytes / 1024.0);
        }
        return String.format(Locale.US, "%.1f MB", bytes / (1024.0 * 1024.0));
    }
}
