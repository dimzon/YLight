package com.ylight.app;

import android.Manifest;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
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
import com.ylight.app.ui.CollectionActivity;
import com.ylight.app.ui.MiniPlayerBar;
import com.ylight.app.ui.SearchTab;
import com.ylight.app.ui.SettingsTab;
import com.ylight.app.ui.TabBar;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/** Single-activity shell with a framework-only bottom tab bar and mini-player. */
public class MainActivity extends Activity implements com.ylight.app.ui.HomeTab.Navigator {
    @Override
    protected void attachBaseContext(android.content.Context base) {
        super.attachBaseContext(com.ylight.app.Themes.wrap(base));
    }


    private static final int TAB_COUNT = TabBar.TAB_COUNT;

    private TextView[] tabs;
    private ImageView[] tabIconViews;
    private View[] contents;
    private SearchTab searchTab;
    private SettingsTab settingsTab;
    private com.ylight.app.ui.HomeTab homeTab;
    private com.ylight.app.ui.LibraryTab libraryTab;
    private MiniPlayerBar miniPlayer;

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
                R.drawable.ic_nav_home,
                R.drawable.ic_nav_search,
                R.drawable.ic_nav_library,
                R.drawable.ic_nav_settings,
        };
        // shared bottom navigation layout is included by activity_main.xml
        // (and by CollectionActivity / LibrarySectionActivity).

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
                homeTab = new com.ylight.app.ui.HomeTab(this, this);
                tabContent = homeTab.getView();
            } else if (i == 1) {
                searchTab = new SearchTab(this);
                tabContent = searchTab.getView();
            } else if (i == 2) {
                libraryTab = new com.ylight.app.ui.LibraryTab(this);
                tabContent = libraryTab.getView();
            } else if (i == 3) {
                settingsTab = new SettingsTab(this);
                tabContent = settingsTab.getView();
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

        miniPlayer = new MiniPlayerBar(this, findViewById(R.id.mini_player));

        if (savedInstanceState != null) {
            notifDialogWasShowing = savedInstanceState.getBoolean(
                    "notifDialogShowing", false);
            selectTab(savedInstanceState.getInt("tab", 0));
        } else {
            int initialTab = getIntent().getIntExtra(TabBar.EXTRA_TAB, 0);
            if (initialTab < 0 || initialTab >= TAB_COUNT) {
                initialTab = 0;
            }
            selectTab(initialTab);
        }
        pendingVideoId = extractVideoId(getIntent());
        if (pendingVideoId == null) {
            openSharedPlaylist(extractPlaylistId(getIntent()));
        }
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        int tab = intent.getIntExtra(TabBar.EXTRA_TAB, -1);
        if (tab >= 0 && tab < TAB_COUNT) {
            selectTab(tab);
        }
        pendingVideoId = extractVideoId(intent);
        if (pendingVideoId == null) {
            openSharedPlaylist(extractPlaylistId(intent));
        }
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

    private static String extractPlaylistId(Intent intent) {
        if (intent == null) {
            return null;
        }
        String text = Intent.ACTION_SEND.equals(intent.getAction())
                ? intent.getStringExtra(Intent.EXTRA_TEXT) : intent.getDataString();
        return DeepLinks.playlistId(text);
    }

    /**
     * Opens a shared {@code /playlist?list=} link: MPRE... as an album,
     * anything else as a read-only YouTube playlist (VL browse prefix).
     */
    private void openSharedPlaylist(String listId) {
        if (listId == null) {
            return;
        }
        Intent target;
        if (listId.startsWith("MPRE")) {
            target = CollectionActivity.albumIntent(this, listId, listId, -1);
        } else {
            target = CollectionActivity.serverPlaylistIntent(this,
                    "VL" + listId, null, listId, -1);
        }
        startActivity(target);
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
        miniPlayer.start();
        playPending();
    }

    @Override
    protected void onStop() {
        miniPlayer.stop();
        super.onStop();
    }

    @Override
    public void openLibrarySection(int titleRes) {
        if (libraryTab == null) {
            return;
        }
        if (!libraryTab.openSectionByTitle(getString(titleRes))) {
            selectTab(TabBar.TAB_LIBRARY);
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (homeTab != null && currentTab() == 0) {
            homeTab.onSelected();
        }
        if (settingsTab != null && currentTab() == 3) {
            settingsTab.onSelected();
        }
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
        if (index == 3 && settingsTab != null) {
            settingsTab.onSelected();
        }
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
