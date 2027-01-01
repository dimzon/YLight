package com.ylight.app.ui;

import android.app.Activity;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Outline;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.ylight.app.AppWiring;
import com.ylight.app.Fonts;
import com.ylight.app.ImageLoader;
import com.ylight.app.R;
import com.ylight.app.Themes;
import com.ylight.app.innertube.Track;
import com.ylight.app.innertube.YtMusic;
import com.ylight.app.library.LibraryRepository;
import com.ylight.app.ml.MusicFilter;
import com.ylight.app.player.PlaybackService;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Home tab: hero "Continue / Daily mix", quick access to local library
 * sections, recently played shelf and the recommendation feed. All cards use
 * dp sizing, rounded covers and D-pad focus states.
 */
public final class HomeTab implements PlaybackService.Listener {

    /** Navigation hooks provided by the host activity. */
    public interface Navigator {
        void openLibrarySection(int titleRes);
    }

    private static final int HERO_CONTINUE = 0;
    private static final int HERO_DAILY = 1;

    private static final int DAILY_NONE = 0;
    private static final int DAILY_BUILDING = 1;
    private static final int DAILY_READY = 2;

    private static final int RECENT_PREVIEW = 8;
    private static final int FEED_SHELVES_PREVIEW = 4;

    private final Activity activity;
    private final Navigator navigator;
    private final View view;
    private final PullToRefreshLayout refresh;
    private final LinearLayout content;
    private final boolean wide;

    private final ExecutorService io = Executors.newSingleThreadExecutor();
    private final ExecutorService mixIo = Executors.newSingleThreadExecutor();
    private final Handler main = new Handler(Looper.getMainLooper());
    private final Runnable heroRefreshRunnable;

    private boolean loaded;
    private boolean loading;
    private boolean buildingMix;
    private boolean attached;

    private int dailyState = DAILY_NONE;
    private boolean dailyEmpty;
    private List<Track> lastDailyMix;

    private String loadingMixId;
    private MediaCardView loadingMixCard;

    // Hero views
    private int heroMode = HERO_DAILY;
    private FrameLayout heroCover;
    private FrameLayout heroMosaic;
    private ImageView heroCoverImage;
    private TextView heroCoverGlyph;
    private TextView heroKicker;
    private TextView heroTitle;
    private TextView heroSub;
    private TextView heroAction;
    private ProgressBar heroProgress;
    private String heroCoverUrl;

    // Quick access
    private TextView quickLikedMeta;
    private TextView quickDownloadsMeta;
    private TextView quickPlaylistsMeta;

    // Recent shelf
    private LinearLayout recentSection;
    private LinearLayout recentHeader;
    private LinearLayout recentRow;

    // Feed
    private LinearLayout feedRoot;
    private LinearLayout shelvesContainer;
    private View feedLoading;
    private LinearLayout feedError;
    private TextView feedErrorText;
    private TextView feedBanner;

    private static final class QuickTile {
        LinearLayout root;
        TextView meta;
    }

    public HomeTab(Activity activity, Navigator navigator) {
        this.activity = activity;
        this.navigator = navigator;
        wide = activity.getResources().getConfiguration().screenWidthDp >= 600;
        view = LayoutInflater.from(activity).inflate(R.layout.home_tab, null);
        refresh = view.findViewById(R.id.home_refresh);
        content = view.findViewById(R.id.home_content);
        heroRefreshRunnable = new Runnable() {
            @Override
            public void run() {
                if (attached && view.getVisibility() == View.VISIBLE) {
                    updateHero();
                }
            }
        };
        refresh.setOnRefreshListener(new PullToRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {
                reload();
            }
        });
        buildContent();
        view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() {
            @Override
            public void onViewAttachedToWindow(View v) {
                attached = true;
                PlaybackService.addListener(HomeTab.this);
                updateHero();
            }

            @Override
            public void onViewDetachedFromWindow(View v) {
                attached = false;
                PlaybackService.removeListener(HomeTab.this);
                main.removeCallbacks(heroRefreshRunnable);
            }
        });
        refreshQuickAccess();
        refreshRecentShelf();
        updateHero();
    }

    public View getView() {
        return view;
    }

    public void onSelected() {
        refreshQuickAccess();
        refreshRecentShelf();
        updateHero();
        if (!loaded && !loading) {
            load();
        }
    }

    @Override
    public void onChanged() {
        main.post(heroRefreshRunnable);
    }

    // ---------------------------------------------------------- content build

    private void buildContent() {
        View hero = LayoutInflater.from(activity).inflate(
                R.layout.home_hero, content, false);
        content.addView(hero);
        heroCover = hero.findViewById(R.id.home_hero_cover);
        heroMosaic = hero.findViewById(R.id.home_hero_mosaic);
        heroCoverImage = hero.findViewById(R.id.home_hero_cover_image);
        heroCoverGlyph = hero.findViewById(R.id.home_hero_cover_glyph);
        heroKicker = hero.findViewById(R.id.home_hero_kicker);
        heroTitle = hero.findViewById(R.id.home_hero_title);
        heroSub = hero.findViewById(R.id.home_hero_sub);
        heroProgress = hero.findViewById(R.id.home_hero_progress);
        heroAction = hero.findViewById(R.id.home_hero_action);
        UiStyle.clipRounded(heroCover, 12f);
        UiStyle.clipRounded(heroMosaic, 12f);
        buildHeroMosaic();
        UiStyle.styleAccentButton(heroAction, 11, 9);
        heroAction.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onHeroAction();
            }
        });

        buildQuickAccess();
        buildRecentSection();
        buildFeedArea();
    }

    private void buildHeroMosaic() {
        LinearLayout grid = new LinearLayout(activity);
        grid.setOrientation(LinearLayout.VERTICAL);
        String[] colors = {"#B45309", "#2B5876", "#0F766E", "#6D28D9"};
        for (int r = 0; r < 2; r++) {
            LinearLayout row = new LinearLayout(activity);
            row.setOrientation(LinearLayout.HORIZONTAL);
            for (int c = 0; c < 2; c++) {
                View cell = new View(activity);
                cell.setBackgroundColor(Color.parseColor(colors[r * 2 + c]));
                LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                        0, LinearLayout.LayoutParams.MATCH_PARENT, 1f);
                lp.setMargins(dp(1), dp(1), dp(1), dp(1));
                row.addView(cell, lp);
            }
            LinearLayout.LayoutParams rlp = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f);
            grid.addView(row, rlp);
        }
        heroMosaic.addView(grid, new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.MATCH_PARENT));
    }

    private void buildQuickAccess() {
        content.addView(makeSectionHeader(R.string.home_quick_access, null, null));
        LinearLayout grid = new LinearLayout(activity);
        grid.setOrientation(LinearLayout.HORIZONTAL);
        LinearLayout.LayoutParams gridLp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT);
        grid.setLayoutParams(gridLp);
        content.addView(grid);

        QuickTile liked = makeQuickTile(R.drawable.ic_rating_liked,
                R.string.library_liked, 0, new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        if (navigator != null) {
                            navigator.openLibrarySection(R.string.library_liked);
                        }
                    }
                });
        quickLikedMeta = liked.meta;
        grid.addView(liked.root, tileParams(0));

        QuickTile downloads = makeQuickTile(R.drawable.ic_download,
                R.string.library_downloads, 1, new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        activity.startActivity(DownloadsActivity.intent(
                                activity, TabBar.TAB_HOME));
                    }
                });
        quickDownloadsMeta = downloads.meta;
        grid.addView(downloads.root, tileParams(1));

        QuickTile playlists = makeQuickTile(R.drawable.ic_media_playlist,
                R.string.playlists_title, 2, new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        if (navigator != null) {
                            navigator.openLibrarySection(R.string.playlists_title);
                        }
                    }
                });
        quickPlaylistsMeta = playlists.meta;
        grid.addView(playlists.root, tileParams(2));

        QuickTile explore = makeQuickTile(R.drawable.ic_nav_search,
                R.string.tab_explore, 3, new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        activity.startActivity(ExploreActivity.intent(activity));
                    }
                });
        grid.addView(explore.root, tileParams(3));
    }

    private LinearLayout.LayoutParams tileParams(int index) {
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f);
        int gap = dp(4);
        lp.setMargins(index == 0 ? 0 : gap, 0, index == 3 ? 0 : gap, 0);
        return lp;
    }

    private QuickTile makeQuickTile(int iconRes, int titleRes, int index,
                                    View.OnClickListener click) {
        final int accent = Themes.accentColor(activity);
        QuickTile holder = new QuickTile();
        LinearLayout root = new LinearLayout(activity);
        root.setOrientation(wide ? LinearLayout.HORIZONTAL : LinearLayout.VERTICAL);
        root.setGravity(wide ? Gravity.CENTER_VERTICAL : Gravity.CENTER_HORIZONTAL);
        root.setBackgroundResource(R.drawable.bg_dsp_card);
        root.setForeground(UiStyle.focusForeground(activity, 12f));
        root.setClickable(true);
        root.setFocusable(true);
        root.setContentDescription(activity.getString(titleRes));
        if (wide) {
            root.setPadding(dp(10), dp(9), dp(10), dp(9));
        } else {
            root.setPadding(dp(6), dp(8), dp(6), dp(8));
        }
        root.setOnClickListener(click);

        FrameLayout iconBox = new FrameLayout(activity);
        GradientDrawable circle = new GradientDrawable();
        circle.setShape(GradientDrawable.OVAL);
        circle.setColor(UiStyle.withAlpha(accent, 0x20));
        iconBox.setBackground(circle);
        ImageView icon = new ImageView(activity);
        icon.setImageResource(iconRes);
        icon.setColorFilter(accent);
        icon.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        iconBox.addView(icon, new FrameLayout.LayoutParams(dp(16), dp(16), Gravity.CENTER));
        root.addView(iconBox, new LinearLayout.LayoutParams(dp(30), dp(30)));

        LinearLayout textBox = new LinearLayout(activity);
        textBox.setOrientation(LinearLayout.VERTICAL);
        if (wide) {
            LinearLayout.LayoutParams tlp = new LinearLayout.LayoutParams(
                    0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f);
            tlp.setMarginStart(dp(9));
            root.addView(textBox, tlp);
        } else {
            LinearLayout.LayoutParams tlp = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT);
            tlp.topMargin = dp(5);
            root.addView(textBox, tlp);
        }

        TextView title = new TextView(activity);
        title.setText(titleRes);
        title.setTextSize(TypedValue.COMPLEX_UNIT_SP, 11.5f);
        title.setTypeface(Fonts.bold(activity));
        title.setTextColor(Themes.textPrimary(activity));
        title.setMaxLines(1);
        title.setEllipsize(TextUtils.TruncateAt.END);
        title.setGravity(wide ? Gravity.START : Gravity.CENTER_HORIZONTAL);
        textBox.addView(title, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT));

        TextView meta = new TextView(activity);
        meta.setTextSize(TypedValue.COMPLEX_UNIT_SP, 10f);
        meta.setTextColor(Themes.textSecondary(activity));
        meta.setMaxLines(1);
        meta.setEllipsize(TextUtils.TruncateAt.END);
        meta.setGravity(wide ? Gravity.START : Gravity.CENTER_HORIZONTAL);
        LinearLayout.LayoutParams mlp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT);
        mlp.topMargin = dp(2);
        textBox.addView(meta, mlp);

        holder.root = root;
        holder.meta = meta;
        return holder;
    }

    private void buildRecentSection() {
        recentSection = new LinearLayout(activity);
        recentSection.setOrientation(LinearLayout.VERTICAL);
        recentSection.setVisibility(View.GONE);
        content.addView(recentSection);

        recentHeader = makeSectionHeader(R.string.library_history,
                activity.getString(R.string.library_all) + " ›",
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        if (navigator != null) {
                            navigator.openLibrarySection(R.string.library_history);
                        }
                    }
                });
        recentSection.addView(recentHeader);

        HorizontalScrollView scroll = new HorizontalScrollView(activity);
        scroll.setHorizontalScrollBarEnabled(false);
        recentRow = new LinearLayout(activity);
        recentRow.setOrientation(LinearLayout.HORIZONTAL);
        scroll.addView(recentRow);
        recentSection.addView(scroll);
    }

    private void buildFeedArea() {
        feedRoot = new LinearLayout(activity);
        feedRoot.setOrientation(LinearLayout.VERTICAL);
        content.addView(feedRoot);

        feedLoading = buildLoadingView();
        feedLoading.setVisibility(View.GONE);
        feedRoot.addView(feedLoading);

        feedBanner = new TextView(activity);
        feedBanner.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12f);
        feedBanner.setTextColor(activity.getColor(R.color.dsp_note_info_text));
        GradientDrawable bannerBg = new GradientDrawable();
        bannerBg.setCornerRadius(dp(10));
        bannerBg.setColor(activity.getColor(R.color.dsp_note_info_bg));
        feedBanner.setBackground(bannerBg);
        feedBanner.setPadding(dp(10), dp(8), dp(10), dp(8));
        LinearLayout.LayoutParams blp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT);
        blp.bottomMargin = dp(8);
        feedBanner.setLayoutParams(blp);
        feedBanner.setVisibility(View.GONE);
        feedRoot.addView(feedBanner);

        feedError = buildErrorView();
        feedError.setVisibility(View.GONE);
        feedRoot.addView(feedError);

        shelvesContainer = new LinearLayout(activity);
        shelvesContainer.setOrientation(LinearLayout.VERTICAL);
        feedRoot.addView(shelvesContainer);
    }

    private View buildLoadingView() {
        LinearLayout box = new LinearLayout(activity);
        box.setOrientation(LinearLayout.HORIZONTAL);
        box.setGravity(Gravity.CENTER);
        box.setPadding(dp(12), dp(18), dp(12), dp(18));
        ProgressBar progress = new ProgressBar(activity, null,
                android.R.attr.progressBarStyleSmall);
        progress.setIndeterminateTintList(
                ColorStateList.valueOf(Themes.accentColor(activity)));
        box.addView(progress, new LinearLayout.LayoutParams(dp(20), dp(20)));
        TextView text = new TextView(activity);
        text.setText(R.string.home_loading);
        text.setTextSize(TypedValue.COMPLEX_UNIT_SP, 13f);
        text.setTextColor(Themes.textSecondary(activity));
        LinearLayout.LayoutParams tlp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT);
        tlp.setMarginStart(dp(8));
        box.addView(text, tlp);
        return box;
    }

    private LinearLayout buildErrorView() {
        LinearLayout box = new LinearLayout(activity);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setBackgroundResource(R.drawable.bg_dsp_card);
        box.setPadding(dp(14), dp(14), dp(14), dp(14));
        LinearLayout.LayoutParams blp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT);
        blp.bottomMargin = dp(8);
        box.setLayoutParams(blp);

        feedErrorText = new TextView(activity);
        feedErrorText.setTextSize(TypedValue.COMPLEX_UNIT_SP, 13f);
        feedErrorText.setTextColor(Themes.textPrimary(activity));
        feedErrorText.setText(R.string.home_failed);
        box.addView(feedErrorText);

        TextView retry = new TextView(activity);
        retry.setText(R.string.home_retry);
        retry.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12f);
        retry.setTypeface(Fonts.bold(activity));
        UiStyle.styleAccentButton(retry, 12, 7);
        retry.setClickable(true);
        retry.setFocusable(true);
        retry.setForeground(UiStyle.focusForeground(activity, 10f));
        retry.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!loading) {
                    load();
                }
            }
        });
        LinearLayout.LayoutParams rlp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT);
        rlp.topMargin = dp(10);
        box.addView(retry, rlp);
        return box;
    }

    private LinearLayout makeSectionHeader(int titleRes, CharSequence linkText,
                                           View.OnClickListener linkClick) {
        return SectionHeader.build(activity, activity.getString(titleRes),
                null, linkText, linkClick);
    }

    // ---------------------------------------------------------- quick access / recent

    private void refreshQuickAccess() {
        if (AppWiring.downloaded() != null) {
            AppWiring.downloaded().refresh();
        }
        LibraryRepository repository = AppWiring.library();
        int liked = repository != null ? repository.liked().size() : 0;
        int downloads = AppWiring.downloaded() != null
                ? AppWiring.downloaded().list().size() : 0;
        int playlists = repository != null ? repository.playlists().size() : 0;
        quickLikedMeta.setText(activity.getResources().getQuantityString(
                R.plurals.home_track_count, liked, liked));
        quickDownloadsMeta.setText(activity.getResources().getQuantityString(
                R.plurals.home_track_count, downloads, downloads));
        quickPlaylistsMeta.setText(activity.getResources().getQuantityString(
                R.plurals.home_playlist_count, playlists, playlists));
    }

    private void refreshRecentShelf() {
        recentRow.removeAllViews();
        LibraryRepository repository = AppWiring.library();
        List<LibraryRepository.Item> items = repository != null
                ? repository.history() : null;
        if (items == null || items.isEmpty()) {
            recentSection.setVisibility(View.GONE);
            return;
        }
        SectionHeader.updateMeta(recentHeader, activity.getResources().getQuantityString(
                R.plurals.home_track_count, items.size(), items.size()));
        final List<Track> source = new ArrayList<>();
        for (LibraryRepository.Item item : items) {
            source.add(toTrack(item));
        }
        int shown = Math.min(items.size(), RECENT_PREVIEW);
        int cardWidth = MediaCardView.recentWidth(wide);
        for (int i = 0; i < shown; i++) {
            LibraryRepository.Item item = items.get(i);
            final int index = i;
            final Track track = source.get(i);
            String title = item.title != null && !item.title.isEmpty()
                    ? item.title : item.videoId;
            String artist = item.author != null ? item.author : "";
            MediaCardView card = new MediaCardView(activity, cardWidth, true, false);
            card.setContent(title, artist, item.thumbnailUrl, null);
            card.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    PlayPrompt.play(activity, track, source, index);
                }
            });
            card.setOnLongClickListener(new View.OnLongClickListener() {
                @Override
                public boolean onLongClick(View v) {
                    TrackActions.show(activity, track);
                    return true;
                }
            });
            recentRow.addView(card);
        }
        recentSection.setVisibility(View.VISIBLE);
    }

    private static Track toTrack(LibraryRepository.Item item) {
        return new Track(item.videoId, item.title, item.author,
                item.durationText, item.thumbnailUrl);
    }

    // ---------------------------------------------------------- hero

    private void updateHero() {
        Track current = PlaybackService.currentTrack();
        boolean showContinue = current != null && PlaybackService.hasQueue()
                && !PlaybackService.isPlaying()
                && !PlaybackService.isLoadingItem()
                && !PlaybackService.isBuffering();

        int accent = Themes.accentColor(activity);
        if (showContinue) {
            heroMode = HERO_CONTINUE;
            heroCover.setVisibility(View.VISIBLE);
            heroMosaic.setVisibility(View.GONE);
            heroProgress.setVisibility(View.VISIBLE);
            heroKicker.setText(R.string.home_continue);
            heroKicker.setTextColor(accent);
            String title = current.title != null && !current.title.isEmpty()
                    ? current.title : current.videoId;
            heroTitle.setText(title);
            heroCoverGlyph.setText(glyphFor(title));
            String thumb = current.thumbnailUrl;
            if (thumb != null && !thumb.isEmpty()) {
                heroCoverImage.setVisibility(View.VISIBLE);
                if (!thumb.equals(heroCoverUrl)) {
                    heroCoverUrl = thumb;
                    heroCoverImage.setImageDrawable(null);
                    ImageLoader.load(thumb, heroCoverImage);
                }
            } else {
                heroCoverImage.setVisibility(View.GONE);
                heroCoverUrl = null;
            }
            long duration = PlaybackService.durationMs();
            long position = PlaybackService.currentPositionMs();
            String artist = current.author != null ? current.author : "";
            String time = duration > 0
                    ? fmtTime(position) + " / " + fmtTime(duration) : "";
            String sub;
            if (!artist.isEmpty() && !time.isEmpty()) {
                sub = artist + " · " + time;
            } else if (!artist.isEmpty()) {
                sub = artist;
            } else {
                sub = time;
            }
            heroSub.setText(sub);
            heroProgress.setProgress(duration > 0
                    ? (int) Math.max(0, Math.min(1000, position * 1000 / duration))
                    : 0);
            heroAction.setText(R.string.home_continue);
            setHeroActionEnabled(true);
            return;
        }

        heroMode = HERO_DAILY;
        heroCover.setVisibility(View.GONE);
        heroMosaic.setVisibility(View.VISIBLE);
        heroProgress.setVisibility(View.GONE);
        heroKicker.setText(R.string.home_daily_mix);
        heroKicker.setTextColor(accent);
        heroTitle.setText(R.string.home_daily_mix);
        if (dailyState == DAILY_BUILDING) {
            heroSub.setText(R.string.home_daily_mix_loading);
            heroAction.setText(R.string.home_daily_mix_building_button);
            setHeroActionEnabled(false);
        } else if (dailyState == DAILY_READY) {
            int count = lastDailyMix != null ? lastDailyMix.size() : 0;
            String countText = activity.getResources().getQuantityString(
                    R.plurals.home_track_count, count, count);
            heroSub.setText(activity.getString(
                    R.string.home_daily_mix_ready_sub, countText));
            heroAction.setText(R.string.home_play);
            setHeroActionEnabled(true);
        } else {
            heroSub.setText(dailyEmpty
                    ? R.string.home_daily_mix_empty
                    : R.string.home_daily_mix_subtitle);
            heroAction.setText(R.string.home_daily_mix_build);
            setHeroActionEnabled(true);
        }
    }

    private void setHeroActionEnabled(boolean enabled) {
        heroAction.setEnabled(enabled);
        heroAction.setClickable(enabled);
        heroAction.setFocusable(enabled);
        heroAction.setAlpha(enabled ? 1f : 0.68f);
    }

    private void onHeroAction() {
        if (heroMode == HERO_CONTINUE) {
            PlaybackService.togglePlayPause();
            main.postDelayed(heroRefreshRunnable, 80);
        } else if (heroMode == HERO_DAILY) {
            if (dailyState == DAILY_NONE) {
                buildDailyMix();
            } else if (dailyState == DAILY_READY) {
                playDailyMix();
            }
        }
    }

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
        dailyState = DAILY_BUILDING;
        dailyEmpty = false;
        updateHero();
        io.execute(new Runnable() {
            @Override
            public void run() {
                List<Track> mix;
                try {
                    mix = com.ylight.app.library.DailyMix.build(repository);
                } catch (Exception e) {
                    mix = new ArrayList<>();
                }
                final List<Track> finalMix = mix;
                main.post(new Runnable() {
                    @Override
                    public void run() {
                        if (activity.isFinishing() || activity.isDestroyed()) {
                            return;
                        }
                        buildingMix = false;
                        if (finalMix == null || finalMix.isEmpty()) {
                            dailyState = DAILY_NONE;
                            dailyEmpty = true;
                            updateHero();
                            Toast.makeText(activity, R.string.home_daily_mix_empty,
                                    Toast.LENGTH_LONG).show();
                            return;
                        }
                        lastDailyMix = finalMix;
                        dailyState = DAILY_READY;
                        updateHero();
                        PlaybackService.startMix(activity, finalMix);
                        Toast.makeText(activity, activity.getString(
                                R.string.home_daily_mix_started, finalMix.size()),
                                Toast.LENGTH_SHORT).show();
                    }
                });
            }
        });
    }

    private void playDailyMix() {
        if (lastDailyMix == null || lastDailyMix.isEmpty()) {
            return;
        }
        PlaybackService.startMix(activity, lastDailyMix);
        Toast.makeText(activity, activity.getString(
                R.string.home_playing_mix, activity.getString(R.string.home_daily_mix)),
                Toast.LENGTH_SHORT).show();
        main.postDelayed(heroRefreshRunnable, 80);
    }

    // ---------------------------------------------------------- feed load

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
        feedError.setVisibility(View.GONE);
        showBanner(null);
        feedLoading.setVisibility(
                shelvesContainer.getChildCount() == 0 ? View.VISIBLE : View.GONE);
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
                        if (activity.isFinishing() || activity.isDestroyed()) {
                            return;
                        }
                        if (error != null) {
                            loading = false;
                            refresh.setRefreshing(false);
                            showFeedError(activity.getString(R.string.home_failed)
                                    + ": " + error.getMessage());
                            return;
                        }
                        if (finalSurface.hasMusicShelves()) {
                            loading = false;
                            refresh.setRefreshing(false);
                            loaded = true;
                            renderShelves(finalSurface.music.shelves);
                            return;
                        }
                        if (finalSurface.fallbackShelves != null
                                && !finalSurface.fallbackShelves.isEmpty()) {
                            loading = false;
                            refresh.setRefreshing(false);
                            loaded = true;
                            renderFallback(finalSurface.fallbackShelves,
                                    finalSurface.fallbackVideos,
                                    finalSurface.notice, true);
                            return;
                        }
                        if (finalSurface.fallbackVideos != null
                                && !finalSurface.fallbackVideos.isEmpty()) {
                            loading = false;
                            refresh.setRefreshing(false);
                            loaded = true;
                            renderFallback(null, finalSurface.fallbackVideos,
                                    finalSurface.notice, true);
                            return;
                        }
                        // TV home is empty for this session: build mixes from
                        // the local play history instead.
                        loadLocalMixes(finalSurface.notice);
                    }
                });
            }
        });
    }

    private void loadLocalMixes(final String notice) {
        feedLoading.setVisibility(
                shelvesContainer.getChildCount() == 0 ? View.VISIBLE : View.GONE);
        io.execute(new Runnable() {
            @Override
            public void run() {
                final List<YtMusic.HomeShelf> shelves = localMixShelves();
                main.post(new Runnable() {
                    @Override
                    public void run() {
                        if (activity.isFinishing() || activity.isDestroyed()) {
                            return;
                        }
                        loading = false;
                        refresh.setRefreshing(false);
                        if (!shelves.isEmpty()) {
                            loaded = true;
                            renderFallback(shelves, null, notice, false);
                        } else {
                            loaded = false;
                            showFeedError(notice != null ? notice
                                    : activity.getString(R.string.home_failed));
                        }
                    }
                });
            }
        });
    }

    private List<YtMusic.HomeShelf> localMixShelves() {
        List<YtMusic.HomeShelf> shelves = new ArrayList<>();
        com.ylight.app.library.LibraryRepository repository =
                com.ylight.app.library.LibraryProvider.get();
        if (repository == null) {
            return shelves;
        }
        java.util.Set<String> seeds = new java.util.HashSet<>();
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
                List<Track> limited = new ArrayList<>(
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

    private void showFeedError(String message) {
        feedLoading.setVisibility(View.GONE);
        feedErrorText.setText(message);
        feedError.setVisibility(View.VISIBLE);
    }

    private void showBanner(String text) {
        if (text == null || text.isEmpty()) {
            feedBanner.setVisibility(View.GONE);
        } else {
            feedBanner.setText(text);
            feedBanner.setVisibility(View.VISIBLE);
        }
    }

    // ---------------------------------------------------------- feed render

    private void renderShelves(List<YtMusic.MusicShelf> shelves) {
        shelvesContainer.removeAllViews();
        feedLoading.setVisibility(View.GONE);
        feedError.setVisibility(View.GONE);
        showBanner(null);
        if (shelves == null) {
            return;
        }
        int cardWidth = MediaCardView.shelfWidth(wide);
        final List<View> extraViews = new ArrayList<>();
        int hiddenGroups = 0;
        int groupIndex = 0;
        for (YtMusic.MusicShelf shelf : shelves) {
            if (shelf == null || shelf.mixes == null || shelf.mixes.isEmpty()) {
                continue;
            }
            int before = shelvesContainer.getChildCount();
            int count = shelf.mixes.size();
            String headerTitle = shelf.title != null && !shelf.title.isEmpty()
                    ? shelf.title : activity.getString(R.string.home_recommendations);
            addFeedHeader(headerTitle,
                    activity.getResources().getQuantityString(
                            R.plurals.home_playlist_count, count, count),
                    null, null);
            LinearLayout row = addShelfRow();
            for (int i = 0; i < shelf.mixes.size(); i++) {
                final YtMusic.MixCard card = shelf.mixes.get(i);
                String title = card.title != null ? card.title : card.browseId;
                String subtitle = card.subtitle != null ? card.subtitle : "";
                final MediaCardView cardView = new MediaCardView(
                        activity, cardWidth, false, true);
                cardView.setContent(title, subtitle, card.thumbnailUrl, "♪");
                cardView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        openMix(card, cardView);
                    }
                });
                row.addView(cardView);
            }
            if (groupIndex >= FEED_SHELVES_PREVIEW) {
                hideShelfRange(before, extraViews);
                hiddenGroups++;
            }
            groupIndex++;
        }
        addShowMore(extraViews, hiddenGroups);
    }

    private void renderFallback(List<YtMusic.HomeShelf> shelves, List<Track> videos,
                                String notice, boolean fromYoutube) {
        shelvesContainer.removeAllViews();
        feedLoading.setVisibility(View.GONE);
        feedError.setVisibility(View.GONE);
        String banner = notice;
        if ((banner == null || banner.isEmpty()) && fromYoutube) {
            banner = activity.getString(R.string.home_fallback_notice);
        }
        showBanner(banner);

        List<YtMusic.HomeShelf> filteredShelves = null;
        if (shelves != null) {
            filteredShelves = new ArrayList<>();
            for (YtMusic.HomeShelf shelf : shelves) {
                if (shelf != null) {
                    filteredShelves.add(new YtMusic.HomeShelf(shelf.title,
                            MusicFilter.filter(shelf.tracks)));
                }
            }
        }
        List<Track> filteredVideos = MusicFilter.filter(videos);

        final List<View> extraViews = new ArrayList<>();
        int hiddenGroups = 0;
        boolean hasShelves = filteredShelves != null && !filteredShelves.isEmpty();
        if (hasShelves) {
            int groupIndex = 0;
            for (YtMusic.HomeShelf shelf : filteredShelves) {
                if (shelf == null || shelf.tracks == null || shelf.tracks.isEmpty()) {
                    continue;
                }
                int before = shelvesContainer.getChildCount();
                addTrackShelfGroup(shelf.title != null && !shelf.title.isEmpty()
                        ? shelf.title : activity.getString(R.string.home_fallback),
                        shelf.tracks);
                if (groupIndex >= FEED_SHELVES_PREVIEW) {
                    hideShelfRange(before, extraViews);
                    hiddenGroups++;
                }
                groupIndex++;
            }
            addShowMore(extraViews, hiddenGroups);
            return;
        }
        if (filteredVideos == null || filteredVideos.isEmpty()) {
            showFeedError(notice != null && !notice.isEmpty()
                    ? notice : activity.getString(R.string.home_failed));
            return;
        }
        addTrackShelfGroup(activity.getString(R.string.home_fallback), filteredVideos);
    }

    /** Header with track count + Play all CTA, then the horizontal card row. */
    private void addTrackShelfGroup(String title, List<Track> tracks) {
        final List<Track> source = new ArrayList<>(tracks);
        String meta = activity.getResources().getQuantityString(
                R.plurals.home_track_count, source.size(), source.size());
        addFeedHeader(title, meta, activity.getString(R.string.section_play_all),
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        PlaybackService.playNow(new ArrayList<Track>(source), 0);
                    }
                });
        addTrackShelf(source);
    }

    private void addTrackShelf(List<Track> tracks) {
        final List<Track> source = new ArrayList<>(tracks);
        int cardWidth = MediaCardView.shelfWidth(wide);
        LinearLayout row = addShelfRow();
        for (int i = 0; i < source.size(); i++) {
            final int index = i;
            final Track track = source.get(i);
            String title = track.title != null && !track.title.isEmpty()
                    ? track.title : track.videoId;
            String subtitle = track.author != null ? track.author : "";
            MediaCardView cardView = new MediaCardView(activity, cardWidth, false, true);
            cardView.setContent(title, subtitle, track.thumbnailUrl, null);
            cardView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    PlayPrompt.play(activity, track, source, index);
                }
            });
            cardView.setOnLongClickListener(new View.OnLongClickListener() {
                @Override
                public boolean onLongClick(View v) {
                    TrackActions.show(activity, track);
                    return true;
                }
            });
            row.addView(cardView);
        }
    }

    private void addFeedHeader(String title, CharSequence meta, CharSequence action,
                               View.OnClickListener actionClick) {
        shelvesContainer.addView(SectionHeader.build(activity, title, meta, action, actionClick));
    }

    private void hideShelfRange(int fromIndex, List<View> extraViews) {
        for (int i = fromIndex; i < shelvesContainer.getChildCount(); i++) {
            View child = shelvesContainer.getChildAt(i);
            child.setVisibility(View.GONE);
            extraViews.add(child);
        }
    }

    private void addShowMore(final List<View> extraViews, final int hiddenGroups) {
        if (extraViews.isEmpty() || hiddenGroups <= 0) {
            return;
        }
        final boolean[] expanded = {false};
        final TextView button = SectionHeader.showMoreButton(activity, false, hiddenGroups);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                expanded[0] = !expanded[0];
                for (View view : extraViews) {
                    view.setVisibility(expanded[0] ? View.VISIBLE : View.GONE);
                }
                SectionHeader.updateToggle(button, activity, expanded[0],
                        activity.getString(R.string.show_more_count, hiddenGroups),
                        activity.getString(R.string.show_less));
            }
        });
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT);
        int horizontal = dp(2);
        lp.setMargins(horizontal, dp(4), horizontal, dp(8));
        shelvesContainer.addView(button, lp);
    }

    private LinearLayout addShelfRow() {
        HorizontalScrollView scroll = new HorizontalScrollView(activity);
        scroll.setHorizontalScrollBarEnabled(false);
        LinearLayout row = new LinearLayout(activity);
        row.setOrientation(LinearLayout.HORIZONTAL);
        scroll.addView(row);
        shelvesContainer.addView(scroll);
        return row;
    }

    // ---------------------------------------------------------- mix opening

    private void openMix(final YtMusic.MixCard card, final MediaCardView cardView) {
        if (loadingMixId != null) {
            return;
        }
        loadingMixId = card.browseId;
        loadingMixCard = cardView;
        cardView.setLoading(true);
        cardView.setClickable(false);
        cardView.setFocusable(false);
        mixIo.execute(new Runnable() {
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
                        if (activity.isFinishing() || activity.isDestroyed()) {
                            return;
                        }
                        finishMixLoading();
                        if (error != null || finalTracks == null
                                || finalTracks.isEmpty()) {
                            Toast.makeText(activity, activity.getString(
                                    R.string.home_failed) + ": "
                                    + (error != null ? error.getMessage()
                                    : activity.getString(R.string.home_empty_mix)),
                                    Toast.LENGTH_LONG).show();
                            return;
                        }
                        PlaybackService.playNow(finalTracks, 0);
                        Toast.makeText(activity, activity.getString(
                                R.string.home_playing_mix,
                                card.title != null ? card.title : ""),
                                Toast.LENGTH_SHORT).show();
                    }
                });
            }
        });
    }

    private void finishMixLoading() {
        if (loadingMixCard != null) {
            loadingMixCard.setLoading(false);
            loadingMixCard.setClickable(true);
            loadingMixCard.setFocusable(true);
        }
        loadingMixId = null;
        loadingMixCard = null;
    }

    // ---------------------------------------------------------- helpers

    private static String glyphFor(String title) {
        if (title == null || title.trim().isEmpty()) {
            return "♪";
        }
        return title.trim().substring(0, 1).toUpperCase(Locale.getDefault());
    }

    private static String fmtTime(long ms) {
        long total = Math.max(0, ms / 1000);
        long m = total / 60;
        long s = total % 60;
        return String.format(Locale.US, "%d:%02d", m, s);
    }

    private int dp(float value) {
        return Math.round(value * activity.getResources().getDisplayMetrics().density);
    }
}
