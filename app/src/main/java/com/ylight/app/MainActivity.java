package com.ylight.app;

import android.Manifest;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Gravity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.ylight.app.innertube.Track;
import com.ylight.app.innertube.YtMusic;
import com.ylight.app.player.PlaybackService;
import com.ylight.app.ui.SearchTab;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/** Single-activity shell with a framework-only bottom tab bar and mini-player. */
public class MainActivity extends Activity implements PlaybackService.Listener {
    @Override
    protected void attachBaseContext(android.content.Context base) {
        super.attachBaseContext(com.ylight.app.Themes.wrap(base));
    }


    private static final int TAB_COUNT = 4;

    private TextView[] tabs;
    private ImageView[] tabIconViews;
    private View[] contents;
    private SearchTab searchTab;
    private com.ylight.app.ui.HomeTab homeTab;
    private com.ylight.app.ui.LibraryTab libraryTab;

    private View miniPlayer;
    private TextView miniTitle;
    private ImageView miniToggle;
    private android.widget.SeekBar miniProgress;
    private boolean miniScrubbing;
    private String lastMiniTitle;
    private boolean lastMiniPlaying;
    private final Runnable miniTick = new Runnable() {
        @Override
        public void run() {
            updateMiniPlayer();
            main.postDelayed(this, 500);
        }
    };
    private final Handler main = new Handler(Looper.getMainLooper());
    private final ExecutorService io = Executors.newSingleThreadExecutor();
    private String pendingVideoId;
    private AlertDialog notifDialog;
    private boolean notifDialogWasShowing;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTheme(Themes.accentThemeRes(this));
        getWindow().setStatusBarColor(Themes.statusBarColor(this));
        com.ylight.app.AppWiring.applyOrientation(this);
        setContentView(R.layout.activity_main);
        com.ylight.app.AppWiring.init(this);

        FrameLayout content = findViewById(R.id.content);
        LinearLayout tabBar = findViewById(R.id.tab_bar);
        tabs = new TextView[TAB_COUNT];
        tabIconViews = new ImageView[TAB_COUNT];
        contents = new View[TAB_COUNT];
        String[] names = {
                getString(R.string.tab_home),
                getString(R.string.tab_search),
                getString(R.string.tab_library),
                getString(R.string.tab_settings),
        };
        int[] tabIcons = {
                R.drawable.ic_tab_home,
                R.drawable.ic_tab_search,
                R.drawable.ic_tab_library,
                R.drawable.ic_tab_settings,
        };

        for (int i = 0; i < TAB_COUNT; i++) {
            View root = tabBar.getChildAt(i);
            TextView label = root.findViewById(R.id.tab_label);
            label.setText(names[i]);
            tabs[i] = label;
            ImageView icon = root.findViewById(R.id.tab_icon);
            icon.setImageResource(tabIcons[i]);
            tabIconViews[i] = icon;
            View tabContent;
            if (i == 0) {
                homeTab = new com.ylight.app.ui.HomeTab(this);
                tabContent = homeTab.getView();
            } else if (i == 1) {
                searchTab = new SearchTab(this);
                tabContent = searchTab.getView();
            } else if (i == 2) {
                libraryTab = new com.ylight.app.ui.LibraryTab(this);
                tabContent = libraryTab.getView();
            } else if (i == 3) {
                tabContent = new com.ylight.app.ui.SettingsTab(this).getView();
            } else {
                TextView placeholder = new TextView(this);
                placeholder.setText(names[i] + " (phase " + (i + 3) + ")");
                placeholder.setTextSize(18);
                placeholder.setGravity(Gravity.CENTER);
                tabContent = placeholder;
            }
            tabContent.setVisibility(View.GONE);
            content.addView(tabContent);
            contents[i] = tabContent;

            final int index = i;
            root.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    selectTab(index);
                }
            });
        }

        miniPlayer = findViewById(R.id.mini_player);
        miniTitle = findViewById(R.id.mini_title);
        miniToggle = findViewById(R.id.mini_toggle);
        miniProgress = findViewById(R.id.mini_progress);
        miniProgress.setOnSeekBarChangeListener(
                new android.widget.SeekBar.OnSeekBarChangeListener() {
                    @Override
                    public void onProgressChanged(android.widget.SeekBar seekBar,
                                                  int progress, boolean fromUser) {
                    }

                    @Override
                    public void onStartTrackingTouch(android.widget.SeekBar seekBar) {
                        miniScrubbing = true;
                    }

                    @Override
                    public void onStopTrackingTouch(android.widget.SeekBar seekBar) {
                        miniScrubbing = false;
                        long duration = PlaybackService.durationMs();
                        if (duration > 0) {
                            PlaybackService.seekToMs(
                                    seekBar.getProgress() * duration / 1000);
                        }
                    }
                });
        View.OnClickListener openPlayer = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this,
                        com.ylight.app.player.PlayerActivity.class));
            }
        };
        miniPlayer.setOnClickListener(openPlayer);
        miniTitle.setOnClickListener(openPlayer);
        miniToggle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                PlaybackService.togglePlayPause();
                updateMiniPlayer();
            }
        });
        findViewById(R.id.mini_dsp).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this,
                        com.ylight.app.player.DspActivity.class));
            }
        });
        findViewById(R.id.mini_prev).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                PlaybackService.skipPrevious();
                updateMiniPlayer();
            }
        });
        findViewById(R.id.mini_next).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                PlaybackService.skipNext();
                updateMiniPlayer();
            }
        });

        if (savedInstanceState != null) {
            notifDialogWasShowing = savedInstanceState.getBoolean(
                    "notifDialogShowing", false);
            selectTab(savedInstanceState.getInt("tab", 0));
        } else {
            selectTab(0); // Home with recommendations, like YMusic
        }
        pendingVideoId = extractVideoId(getIntent());
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        pendingVideoId = extractVideoId(intent);
        startService(new Intent(this, PlaybackService.class));
        playPending();
    }

    private static String extractVideoId(Intent intent) {
        if (intent == null) {
            return null;
        }
        if (Intent.ACTION_SEND.equals(intent.getAction())) {
            return DeepLinks.videoId(intent.getStringExtra(Intent.EXTRA_TEXT));
        }
        return DeepLinks.videoId(intent.getDataString());
    }

    /** Plays a shared/deeplinked video once the playback service is up. */
    private void playPending() {
        final String videoId = pendingVideoId;
        if (videoId == null) {
            return;
        }
        pendingVideoId = null;
        io.execute(new Runnable() {
            @Override
            public void run() {
                Track track;
                try {
                    track = YtMusic.trackDetails(videoId);
                } catch (Exception e) {
                    track = new Track(videoId, videoId, null, null, null);
                }
                final Track resolved = track;
                main.post(new Runnable() {
                    @Override
                    public void run() {
                        List<Track> one = Collections.singletonList(resolved);
                        PlaybackService.playNow(one, 0);
                    }
                });
            }
        });
    }

    @Override
    protected void onStart() {
        super.onStart();
        // Bring the playback service up so playNow() has an instance to talk to.
        // startService() is fine from a foreground activity and avoids the
        // 5-second startForeground deadline while playback has not begun yet.
        startService(new Intent(this, PlaybackService.class));
        PlaybackService.addListener(this);
        main.post(miniTick);
        playPending();
    }

    @Override
    protected void onStop() {
        main.removeCallbacks(miniTick);
        PlaybackService.removeListener(this);
        super.onStop();
    }

    @Override
    protected void onResume() {
        super.onResume();
        maybeShowNotificationPrompt();
    }

    @Override
    protected void onPause() {
        // Our dialog's dim window must never outlive the activity: dismiss
        // here and restore in onResume after recreation (rotation etc.).
        if (notifDialog != null && notifDialog.isShowing()) {
            notifDialogWasShowing = true;
            notifDialog.dismiss();
        } else {
            notifDialogWasShowing = false;
        }
        super.onPause();
    }

    /**
     * Own modal prompt instead of firing the system permission dialog from
     * onCreate: the system window once got stuck invisibly dimming the app
     * after a rotation mid-request. Here the lifecycle is fully ours -
     * dismissed in onPause, restored after recreation, asked at most once.
     * The system request fires only from an explicit tap in this dialog.
     */
    private void maybeShowNotificationPrompt() {
        if (Build.VERSION.SDK_INT < 33
                || checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS)
                        == PackageManager.PERMISSION_GRANTED) {
            return;
        }
        if (notifDialog != null && notifDialog.isShowing()) {
            return;
        }
        android.content.SharedPreferences prefs = getSharedPreferences(
                "ylight_settings", MODE_PRIVATE);
        if (!notifDialogWasShowing && prefs.getBoolean("notif_asked", false)) {
            return;
        }
        notifDialog = new AlertDialog.Builder(this)
                .setTitle(R.string.notif_prompt_title)
                .setMessage(R.string.notif_prompt_text)
                .setCancelable(false)
                .setPositiveButton(android.R.string.ok,
                        new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                prefs.edit().putBoolean("notif_asked", true).apply();
                                requestPermissions(new String[]{
                                        Manifest.permission.POST_NOTIFICATIONS}, 1);
                            }
                        })
                .setNegativeButton(R.string.notif_prompt_deny,
                        new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                prefs.edit().putBoolean("notif_asked", true).apply();
                            }
                        })
                .create();
        notifDialog.show();
    }

    private void selectTab(int index) {
        for (int i = 0; i < TAB_COUNT; i++) {
            boolean active = i == index;
            contents[i].setVisibility(active ? View.VISIBLE : View.GONE);
            int color = active ? Themes.accentColor(this)
                    : getColor(R.color.tab_inactive);
            tabs[i].setTextColor(color);
            tabIconViews[i].setColorFilter(color);
        }
        if (index == 0 && homeTab != null) {
            homeTab.onSelected();
        }
        if (index == 1 && searchTab != null) {
            searchTab.onSelected();
        }
        if (index == 2 && libraryTab != null) {
            libraryTab.onSelected();
        }
    }

    private void updateMiniPlayer() {
        String title = PlaybackService.currentTitle();
        if (title == null) {
            miniPlayer.setVisibility(View.GONE);
            lastMiniTitle = null;
            return;
        }
        miniPlayer.setVisibility(View.VISIBLE);
        if (!title.equals(lastMiniTitle)) {
            miniTitle.setText(title);
            lastMiniTitle = title;
        }
        int accent = Themes.accentColor(this);
        // The toggle shows pause whenever playback is wanted — already
        // while the first track is still resolving/buffering, not only
        // once audio actually plays — so it can stop the load at any
        // point. Showing play during the load looked like the tap had
        // no effect at all.
        boolean showPause = PlaybackService.isPlaying()
                || PlaybackService.isLoadingItem() || PlaybackService.isBuffering();
        if (showPause != lastMiniPlaying) {
            miniToggle.setImageResource(showPause
                    ? R.drawable.ic_transport_pause : R.drawable.ic_transport_play);
            lastMiniPlaying = showPause;
        }
        if (miniProgress != null && !miniScrubbing) {
            miniProgress.setProgressTintList(ColorStateList.valueOf(accent));
            miniProgress.setThumbTintList(ColorStateList.valueOf(accent));
            long duration = PlaybackService.durationMs();
            long position = PlaybackService.currentPositionMs();
            miniProgress.setProgress(duration > 0
                    ? (int) Math.min(1000, position * 1000 / duration) : 0);
        }
    }

    @Override
    public void onChanged() {
        main.post(new Runnable() {
            @Override
            public void run() {
                updateMiniPlayer();
            }
        });
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt("tab", currentTab());
        outState.putBoolean("notifDialogShowing", notifDialogWasShowing
                || (notifDialog != null && notifDialog.isShowing()));
    }

    private int currentTab() {
        for (int i = 0; i < TAB_COUNT; i++) {
            if (contents[i].getVisibility() == View.VISIBLE) {
                return i;
            }
        }
        return 0;
    }
}
