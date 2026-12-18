package com.ylight.app.ui;

import android.app.Activity;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.ylight.app.ImageLoader;
import com.ylight.app.R;
import com.ylight.app.innertube.Track;
import com.ylight.app.innertube.YtMusic;
import com.ylight.app.player.PlaybackService;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Home tab, organized like the original YMusic: a vertical stack of shelves
 * (carousels) filled with cards. Here the cards are YTM mixes; tapping one
 * loads the mix tracks and starts playback.
 */
public final class HomeTab {

    private final Activity activity;
    private final View view;
    private final TextView status;
    private final TextView sourceLabel;
    private final ImageView sourceIcon;
    private final LinearLayout sections;
    private final Button dailyMix;
    private final PullToRefreshLayout refresh;
    private final ExecutorService io = Executors.newSingleThreadExecutor();
    private final Handler main = new Handler(Looper.getMainLooper());
    private boolean loaded;
    private boolean loading;
    private boolean buildingMix;

    public HomeTab(Activity activity) {
        this.activity = activity;
        view = LayoutInflater.from(activity).inflate(R.layout.home_tab, null);
        status = view.findViewById(R.id.home_status);
        sourceLabel = view.findViewById(R.id.home_source);
        sourceIcon = view.findViewById(R.id.home_source_icon);
        sections = view.findViewById(R.id.home_sections);
        dailyMix = view.findViewById(R.id.home_daily_mix);
        dailyMix.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                buildDailyMix();
            }
        });
        refresh = view.findViewById(R.id.home_refresh);
        refresh.setOnRefreshListener(new PullToRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {
                reload();
            }
        });
    }

    public View getView() {
        return view;
    }

    public void onSelected() {
        if (loaded || loading) {
            return;
        }
        load();
    }

    /** Merges radios seeded by recent tracks into one queue and plays it. */
    private void buildDailyMix() {
        if (buildingMix) {
            return;
        }
        final com.ylight.app.library.LibraryRepository repository =
                com.ylight.app.library.LibraryProvider.get();
        if (repository == null) {
            return;
        }
        buildingMix = true;
        dailyMix.setEnabled(false);
        status.setText(R.string.home_daily_mix_loading);
        io.execute(new Runnable() {
            @Override
            public void run() {
                final List<Track> mix = com.ylight.app.library.DailyMix.build(repository);
                main.post(new Runnable() {
                    @Override
                    public void run() {
                        buildingMix = false;
                        dailyMix.setEnabled(true);
                        if (mix.isEmpty()) {
                            status.setText(R.string.home_daily_mix_empty);
                            Toast.makeText(activity, R.string.home_daily_mix_empty,
                                    Toast.LENGTH_SHORT).show();
                            return;
                        }
                        PlaybackService.startMix(activity, mix);
                        status.setText(activity.getString(
                                R.string.home_daily_mix_started, mix.size()));
                    }
                });
            }
        });
    }

    /** Re-reads the home surface from the server (pull-to-refresh). */
    private void reload() {
        if (loading) {
            refresh.setRefreshing(false);
            return;
        }
        loaded = false;
        load();
    }

    private void load() {
        loading = true;
        status.setText(R.string.home_loading);
        io.execute(new Runnable() {
            @Override
            public void run() {
                YtMusic.HomeSurface surface = null;
                Exception failure = null;
                try {
                    surface = YtMusic.homeSurface();
                } catch (Exception e) {
                    failure = e;
                }
                final YtMusic.HomeSurface finalSurface = surface;
                final Exception error = failure;
                main.post(new Runnable() {
                    @Override
                    public void run() {
                        loading = false;
                        if (error != null) {
                            status.setText(activity.getString(R.string.home_failed)
                                    + ": " + error.getMessage());
                            refresh.setRefreshing(false);
                            return;
                        }
                        loaded = true;
                        if (finalSurface.hasMusicShelves()) {
                            setSource(true);
                            status.setText(activity.getString(R.string.home_recommendations));
                            renderShelves(finalSurface.music.shelves);
                            refresh.setRefreshing(false);
                        } else if (finalSurface.fallbackShelves != null
                                && !finalSurface.fallbackShelves.isEmpty()) {
                            setSource(false);
                            renderFallback(finalSurface.fallbackShelves,
                                    finalSurface.fallbackVideos, finalSurface.notice);
                            refresh.setRefreshing(false);
                        } else if (finalSurface.fallbackVideos != null
                                && !finalSurface.fallbackVideos.isEmpty()) {
                            setSource(false);
                            renderFallback(null, finalSurface.fallbackVideos,
                                    finalSurface.notice);
                            refresh.setRefreshing(false);
                        } else {
                            setSource(false);
                            // TV home is empty for this session: build mixes
                            // from the local play history instead.
                            loadLocalMixes(finalSurface.notice);
                        }
                    }
                });
            }
        });
    }

    private void setSource(boolean music) {
        sourceLabel.setText(music ? R.string.source_music : R.string.source_youtube);
        sourceIcon.setImageResource(music
                ? R.drawable.ic_source_music : R.drawable.ic_source_youtube);
        sourceLabel.setVisibility(View.VISIBLE);
        sourceIcon.setVisibility(View.VISIBLE);
    }

    /** Geo-blocked YTM: the notice (if any) plus the TV recommendations. */
    private void renderFallback(List<YtMusic.HomeShelf> shelves, List<Track> videos,
                                String notice) {
        sections.removeAllViews();
        boolean hasShelves = shelves != null && !shelves.isEmpty();
        if (!hasShelves && (videos == null || videos.isEmpty())) {
            status.setText(notice != null ? notice
                    : activity.getString(R.string.home_failed));
            return;
        }
        status.setText(notice != null ? notice
                : activity.getString(R.string.home_fallback));
        if (hasShelves) {
            for (YtMusic.HomeShelf shelf : shelves) {
                addShelfHeader(shelf.title != null && !shelf.title.isEmpty()
                        ? shelf.title : activity.getString(R.string.home_fallback));
                for (int i = 0; i < shelf.tracks.size(); i++) {
                    sections.addView(buildFallbackRow(shelf.tracks.get(i), i,
                            shelf.tracks));
                }
            }
            return;
        }
        addShelfHeader(activity.getString(R.string.home_fallback));
        fallbackTracks = videos;
        for (int i = 0; i < videos.size(); i++) {
            sections.addView(buildFallbackRow(videos.get(i), i, fallbackTracks));
        }
    }

    private void addShelfHeader(String text) {
        TextView header = new TextView(activity);
        header.setText(text);
        header.setTextSize(18);
        header.setTypeface(com.ylight.app.Fonts.bold(activity));
        header.setPadding(8, 16, 8, 8);
        sections.addView(header);
    }

    /**
     * Nothing came from YouTube: seed radio mixes from the store's own play
     * history. Two most recent distinct tracks, each as its own shelf.
     */
    private void loadLocalMixes(final String notice) {
        status.setText(R.string.home_loading);
        io.execute(new Runnable() {
            @Override
            public void run() {
                final List<YtMusic.HomeShelf> shelves = localMixShelves();
                main.post(new Runnable() {
                    @Override
                    public void run() {
                        refresh.setRefreshing(false);
                        if (!shelves.isEmpty()) {
                            renderFallback(shelves, null, notice);
                        } else {
                            status.setText(notice != null ? notice
                                    : activity.getString(R.string.home_failed));
                        }
                    }
                });
            }
        });
    }

    private List<YtMusic.HomeShelf> localMixShelves() {
        List<YtMusic.HomeShelf> shelves = new java.util.ArrayList<YtMusic.HomeShelf>();
        com.ylight.app.library.LibraryRepository repository =
                com.ylight.app.library.LibraryProvider.get();
        if (repository == null) {
            return shelves;
        }
        java.util.Set<String> seeds = new java.util.HashSet<String>();
        for (com.ylight.app.library.LibraryRepository.Item item : repository.history()) {
            if (shelves.size() >= 2 || item == null || item.videoId == null
                    || item.videoId.isEmpty() || !seeds.add(item.videoId)) {
                continue;
            }
            try {
                List<Track> tracks = YtMusic.radio(item.videoId);
                if (tracks.isEmpty()) {
                    continue;
                }
                List<Track> limited = new java.util.ArrayList<Track>(
                        tracks.subList(0, Math.min(20, tracks.size())));
                String title = item.title != null && !item.title.isEmpty()
                        ? item.title : item.videoId;
                shelves.add(new YtMusic.HomeShelf(
                        activity.getString(R.string.home_similar_to, title), limited));
            } catch (Exception e) {
                // One seed failing must not hide the other shelf.
            }
        }
        return shelves;
    }

    private List<Track> fallbackTracks = new java.util.ArrayList<Track>();

    private View buildFallbackRow(final Track track, final int index,
                                  final List<Track> source) {
        LinearLayout row = new LinearLayout(activity);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.CENTER_VERTICAL);
        row.setPadding(12, 8, 12, 8);

        ImageView cover = new ImageView(activity);
        cover.setScaleType(ImageView.ScaleType.CENTER_CROP);
        LinearLayout.LayoutParams coverParams =
                new LinearLayout.LayoutParams(140, 80);
        coverParams.setMargins(0, 0, 14, 0);
        cover.setLayoutParams(coverParams);
        if (track.thumbnailUrl != null) {
            ImageLoader.load(track.thumbnailUrl, cover);
        }
        row.addView(cover);

        LinearLayout texts = new LinearLayout(activity);
        texts.setOrientation(LinearLayout.VERTICAL);
        TextView title = new TextView(activity);
        title.setText(track.title != null ? track.title : track.videoId);
        title.setTextSize(15);
        title.setMaxLines(2);
        texts.addView(title);
        if (track.author != null) {
            TextView author = new TextView(activity);
            author.setText(track.author);
            author.setTextSize(12);
            author.setMaxLines(1);
            texts.addView(author);
        }
        row.addView(texts, new LinearLayout.LayoutParams(
                0, LinearLayout.LayoutParams.WRAP_CONTENT, 1));

        row.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (source != null && !source.isEmpty()) {
                    PlayPrompt.play(activity, track, source, index);
                }
            }
        });
        row.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                TrackActions.show(activity, track);
                return true;
            }
        });
        return row;
    }

    private void renderShelves(List<YtMusic.MusicShelf> shelves) {
        sections.removeAllViews();
        if (shelves == null) {
            return;
        }
        for (YtMusic.MusicShelf shelf : shelves) {
            TextView header = new TextView(activity);
            header.setText(shelf.title);
            header.setTextSize(18);
            header.setTypeface(com.ylight.app.Fonts.bold(activity));
            header.setPadding(8, 16, 8, 8);
            sections.addView(header);

            HorizontalScrollView scroll = new HorizontalScrollView(activity);
            LinearLayout row = new LinearLayout(activity);
            row.setOrientation(LinearLayout.HORIZONTAL);
            for (YtMusic.MixCard card : shelf.mixes) {
                row.addView(buildCard(card));
            }
            scroll.addView(row);
            sections.addView(scroll);
        }
    }

    private View buildCard(final YtMusic.MixCard card) {
        LinearLayout layout = new LinearLayout(activity);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(12, 10, 12, 10);
        layout.setGravity(Gravity.CENTER_VERTICAL);
        layout.setBackgroundColor(activity.getColor(R.color.card_bg));

        if (card.thumbnailUrl != null && !card.thumbnailUrl.isEmpty()) {
            ImageView cover = new ImageView(activity);
            cover.setScaleType(ImageView.ScaleType.CENTER_CROP);
            layout.addView(cover, new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT, 180));
            ImageLoader.load(card.thumbnailUrl, cover);
        }

        TextView title = new TextView(activity);
        title.setText(card.title != null ? card.title : card.browseId);
        title.setTextSize(15);
        title.setTypeface(com.ylight.app.Fonts.bold(activity));
        title.setTextColor(activity.getColor(R.color.card_title));
        title.setMaxLines(2);
        layout.addView(title);

        if (card.subtitle != null) {
            TextView subtitle = new TextView(activity);
            subtitle.setText(card.subtitle);
            subtitle.setTextSize(12);
            subtitle.setTextColor(activity.getColor(R.color.card_subtitle));
            subtitle.setMaxLines(1);
            layout.addView(subtitle);
        }

        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(360,
                LinearLayout.LayoutParams.WRAP_CONTENT);
        params.setMargins(8, 0, 8, 0);
        layout.setLayoutParams(params);

        layout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openMix(card);
            }
        });
        return layout;
    }

    private void openMix(final YtMusic.MixCard card) {
        status.setText(activity.getString(R.string.home_loading_mix, card.title));
        io.execute(new Runnable() {
            @Override
            public void run() {
                List<Track> tracks = null;
                Exception failure = null;
                try {
                    tracks = YtMusic.musicPlaylist(card.browseId, card.params);
                } catch (Exception e) {
                    failure = e;
                }
                final List<Track> finalTracks = tracks;
                final Exception error = failure;
                main.post(new Runnable() {
                    @Override
                    public void run() {
                        if (error != null || finalTracks == null || finalTracks.isEmpty()) {
                            status.setText(activity.getString(R.string.home_failed)
                                    + ": " + (error != null ? error.getMessage()
                                    : activity.getString(R.string.home_empty_mix)));
                            return;
                        }
                        status.setText(activity.getString(R.string.home_recommendations));
                        PlaybackService.playNow(finalTracks, 0);
                        Toast.makeText(activity,
                                activity.getString(R.string.home_playing_mix,
                                        card.title != null ? card.title : ""),
                                Toast.LENGTH_SHORT).show();
                    }
                });
            }
        });
    }
}
