package com.ylight.app.ui;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Outline;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.Settings;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import com.ylight.app.AppWiring;
import com.ylight.app.HistoryController;
import com.ylight.app.ImageLoader;
import com.ylight.app.LoginController;
import com.ylight.app.R;
import com.ylight.app.Themes;
import com.ylight.app.cache.CacheManager;
import com.ylight.app.player.DspActivity;
import com.ylight.app.player.PlaybackService;
import com.ylight.app.scrobble.Scrobbler;
import com.ylight.app.update.UpdateChecker;

import androidx.core.content.FileProvider;

import java.io.File;
import java.util.Locale;

/** Settings view: section cards (portrait) or master-detail (landscape). */
public final class SettingsTab implements LoginController.Listener,
        UpdateController.Listener {

    private static final int SEC_ACCOUNT = 0;
    private static final int SEC_PLAYBACK = 1;
    private static final int SEC_QUALITY = 2;
    private static final int SEC_DISPLAY = 3;
    private static final int SEC_NETWORK = 4;
    private static final int SEC_SOUND = 5;
    private static final int SEC_FILES = 6;
    private static final int SEC_ABOUT = 7;
    private static final int SECTION_COUNT = 8;

    private static final int ROW_NORMAL = 0;
    private static final int ROW_DANGER = 1;
    private static final int ROW_PRIMARY = 2;

    private final Activity activity;
    private final View view;
    private final boolean landscape;
    private final Section[] sections = new Section[SECTION_COUNT];
    private NavItem[] navItems;
    private int selectedSection;

    private LinearLayout landNav;
    private LinearLayout landDetail;
    private ScrollView landScroll;

    // ---------------------------------------------------------- account / login
    private TextView accountAvatar;
    private ImageView accountAvatarPhoto;
    private TextView accountTitle;
    private TextView accountSub;
    private TextView accountAction;
    private View loginPanel;
    private TextView authCode;
    private TextView authOpenPage;
    private TextView authCopyCode;
    private SwitchRow historyRow;
    private SwitchRow musicOnlyRow;
    private View clearYoutubeHistoryRow;
    private View clearLocalHistoryRow;
    private View clearSearchHistoryRow;
    private String verificationUrl;
    private String signInUrl;
    private String userCode;
    private String accountName;
    private String accountAvatarUrl;
    private boolean signedInUi;
    private boolean loginActionEnabled = true;
    private boolean bindingSwitch;
    private boolean signingOut;

    // ---------------------------------------------------------- other sections
    private SwitchRow confirmPlayRow;
    private SwitchRow lyricsYtmRow;
    private ValueRow audioFocusRow;
    private ValueRow orientationRow;

    private ValueRow qualityWifiRow;
    private ValueRow qualityMobileRow;
    private ValueRow downloadFormatRow;
    private ValueRow cacheLimitRow;
    private SwitchRow cacheAutoRow;
    private SwitchRow cacheMobileRow;
    private TextView cacheUsage;
    private ActionRow cacheClearRow;

    private ValueRow themeRow;
    private ValueRow accentRow;
    private ValueRow fontRow;
    private ValueRow trackFormatRow;
    private ValueRow trackTitleLinesRow;

    private ValueRow networkRow;
    private ValueRow proxyRow;
    private View proxyDivider;

    private ValueRow dspRow;
    private ValueRow normalizeRow;
    private ValueRow filesRow;

    private ValueRow listenbrainzRow;
    private View listenbrainzAction;

    private StaticRow versionRow;
    private ActionRow updateRow;

    private final UpdateController updater;
    private ProgressDialog progressDialog;
    private final LoginController login = new LoginController();
    private final HistoryController history = new HistoryController();
    private String installedVersion;

    // ---------------------------------------------------------- holders

    private static final class Section {
        View root;
        View header;
        TextView chevron;
        TextView title;
        TextView summary;
        LinearLayout body;
        boolean collapsed;
        boolean lastWasSubhead;
    }

    private static final class SwitchRow {
        View root;
        TextView title;
        TextView sub;
        Switch toggle;
    }

    private static final class ValueRow {
        View root;
        TextView title;
        TextView sub;
        TextView value;
        View swatch;
    }

    private static final class ActionRow {
        View root;
        TextView title;
    }

    private static final class StaticRow {
        View root;
        TextView title;
        TextView value;
    }

    private static final class NavItem {
        View root;
        TextView title;
        TextView summary;
    }

    public SettingsTab(Activity activity) {
        this.activity = activity;
        updater = new UpdateController(activity);
        view = LayoutInflater.from(activity).inflate(R.layout.settings_tab, null);
        landscape = view.findViewById(R.id.settings_land_nav) != null;

        ViewGroup sectionParent;
        LinearLayout portraitContainer = null;
        if (landscape) {
            landNav = view.findViewById(R.id.settings_land_nav);
            landDetail = view.findViewById(R.id.settings_land_detail);
            landScroll = view.findViewById(R.id.settings_land_scroll);
            sectionParent = landDetail;
        } else {
            portraitContainer = view.findViewById(R.id.settings_portrait_sections);
            sectionParent = portraitContainer;
        }

        sections[SEC_ACCOUNT] = createSection(R.string.settings_section_account, sectionParent);
        sections[SEC_PLAYBACK] = createSection(R.string.settings_section_playback, sectionParent);
        sections[SEC_QUALITY] = createSection(R.string.settings_section_quality, sectionParent);
        sections[SEC_DISPLAY] = createSection(R.string.settings_section_display, sectionParent);
        sections[SEC_NETWORK] = createSection(R.string.settings_section_network, sectionParent);
        sections[SEC_SOUND] = createSection(R.string.settings_section_sound, sectionParent);
        sections[SEC_FILES] = createSection(R.string.settings_section_files, sectionParent);
        sections[SEC_ABOUT] = createSection(R.string.settings_section_about, sectionParent);

        buildAccountSection(sections[SEC_ACCOUNT]);
        buildPlaybackSection(sections[SEC_PLAYBACK]);
        buildQualitySection(sections[SEC_QUALITY]);
        buildDisplaySection(sections[SEC_DISPLAY]);
        buildNetworkSection(sections[SEC_NETWORK]);
        buildSoundSection(sections[SEC_SOUND]);
        buildFilesSection(sections[SEC_FILES]);
        buildAboutSection(sections[SEC_ABOUT]);

        if (landscape) {
            buildNav();
            selectSection(0, false);
        } else {
            for (Section section : sections) {
                portraitContainer.addView(section.root);
            }
        }

        refreshDynamicState();
        UiStyle.tintControls(view, activity);
        login.refresh(this);
    }

    public View getView() {
        return view;
    }

    /** Called when the settings tab is shown or the activity resumes on it. */
    public void onSelected() {
        boolean signed = login.isSignedIn();
        if (signed != signedInUi) {
            if (signed) {
                applySignedIn(accountName, accountAvatarUrl);
            } else {
                renderSignedOutUi();
            }
        }
        refreshDynamicState();
    }

    // ---------------------------------------------------------- section plumbing

    private Section createSection(int titleRes, ViewGroup parent) {
        View root = LayoutInflater.from(activity).inflate(
                R.layout.settings_section_card, parent, false);
        Section section = new Section();
        section.root = root;
        section.header = root.findViewById(R.id.settings_section_header);
        section.chevron = root.findViewById(R.id.settings_section_chevron);
        section.chevron.setTypeface(Typeface.DEFAULT_BOLD);
        section.title = root.findViewById(R.id.settings_section_title);
        section.summary = root.findViewById(R.id.settings_section_summary);
        section.body = root.findViewById(R.id.settings_section_body);
        section.title.setText(titleRes);
        View tick = root.findViewById(R.id.settings_section_tick);
        if (tick != null) {
            tick.setBackground(UiStyle.accentTick(activity));
        }
        if (landscape) {
            section.chevron.setVisibility(View.GONE);
            section.title.setTextSize(TypedValue.COMPLEX_UNIT_SP, 19f);
            section.header.setClickable(false);
            section.header.setFocusable(false);
            section.header.setBackground(null);
            section.header.setPadding(dp(12), section.header.getPaddingTop(),
                    section.header.getPaddingRight(), section.header.getPaddingBottom());
        } else {
            final Section ref = section;
            section.header.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    ref.collapsed = !ref.collapsed;
                    ref.body.setVisibility(ref.collapsed ? View.GONE : View.VISIBLE);
                    ref.chevron.setText(ref.collapsed ? "▸" : "▾");
                }
            });
        }
        return section;
    }

    private View addRow(Section section, View row) {
        View divider = null;
        if (section.body.getChildCount() > 0 && !section.lastWasSubhead) {
            divider = makeDivider(section.body);
            section.body.addView(divider);
        }
        section.body.addView(row);
        section.lastWasSubhead = false;
        return divider;
    }

    private void addSubhead(Section section, int textRes) {
        if (section.body.getChildCount() > 0) {
            section.body.addView(makeDivider(section.body));
        }
        TextView tv = (TextView) LayoutInflater.from(activity).inflate(
                R.layout.settings_subhead, section.body, false);
        tv.setText(textRes);
        section.body.addView(tv);
        section.lastWasSubhead = true;
    }

    private void addRaw(Section section, View child) {
        section.body.addView(child);
        section.lastWasSubhead = false;
    }

    private View makeDivider(LinearLayout parent) {
        View divider = new View(activity);
        divider.setBackgroundColor(Themes.dividerColor(activity));
        divider.setLayoutParams(new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, Math.max(1, dp(1))));
        return divider;
    }

    private SwitchRow newSwitchRow(LinearLayout parent, int titleRes, int subRes,
                                   CompoundButton.OnCheckedChangeListener listener) {
        View root = LayoutInflater.from(activity).inflate(
                R.layout.settings_row_switch, parent, false);
        SwitchRow row = new SwitchRow();
        row.root = root;
        row.title = root.findViewById(R.id.settings_row_title);
        row.sub = root.findViewById(R.id.settings_row_sub);
        row.toggle = root.findViewById(R.id.settings_row_switch);
        row.title.setText(titleRes);
        if (subRes != 0) {
            row.sub.setText(subRes);
            row.sub.setVisibility(View.VISIBLE);
        } else {
            row.sub.setVisibility(View.GONE);
        }
        row.toggle.setContentDescription(activity.getString(titleRes));
        if (listener != null) {
            row.toggle.setOnCheckedChangeListener(listener);
        }
        UiStyle.tintControls(row.root, activity);
        return row;
    }

    private ValueRow newValueRow(LinearLayout parent, int titleRes, int subRes,
                                 View.OnClickListener click) {
        View root = LayoutInflater.from(activity).inflate(
                R.layout.settings_row_value, parent, false);
        ValueRow row = new ValueRow();
        row.root = root;
        row.title = root.findViewById(R.id.settings_row_title);
        row.sub = root.findViewById(R.id.settings_row_sub);
        row.value = root.findViewById(R.id.settings_row_value);
        row.swatch = root.findViewById(R.id.settings_row_swatch);
        row.title.setText(titleRes);
        if (subRes != 0) {
            row.sub.setText(subRes);
            row.sub.setVisibility(View.VISIBLE);
        } else {
            row.sub.setVisibility(View.GONE);
        }
        if (click != null) {
            root.setOnClickListener(click);
        }
        return row;
    }

    private ActionRow newActionRow(LinearLayout parent, int titleRes, int kind,
                                   View.OnClickListener click) {
        View root = LayoutInflater.from(activity).inflate(
                R.layout.settings_row_action, parent, false);
        ActionRow row = new ActionRow();
        row.root = root;
        row.title = root.findViewById(R.id.settings_row_title);
        row.title.setText(titleRes);
        if (kind == ROW_DANGER) {
            row.title.setTextColor(Themes.danger(activity));
        } else if (kind == ROW_PRIMARY) {
            row.title.setTextColor(Themes.accentColor(activity));
        } else {
            row.title.setTextColor(Themes.textPrimary(activity));
        }
        if (click != null) {
            root.setOnClickListener(click);
        }
        return row;
    }

    private StaticRow newStaticRow(LinearLayout parent, int titleRes) {
        View root = LayoutInflater.from(activity).inflate(
                R.layout.settings_row_static, parent, false);
        StaticRow row = new StaticRow();
        row.root = root;
        row.title = root.findViewById(R.id.settings_row_title);
        row.value = root.findViewById(R.id.settings_row_value);
        row.title.setText(titleRes);
        return row;
    }

    // ---------------------------------------------------------- build sections

    private void buildAccountSection(final Section sec) {
        View account = LayoutInflater.from(activity).inflate(
                R.layout.settings_row_account, sec.body, false);
        accountAvatar = account.findViewById(R.id.settings_account_avatar_letter);
        accountAvatarPhoto = account.findViewById(R.id.settings_account_avatar_photo);
        accountAvatarPhoto.setOutlineProvider(new ViewOutlineProvider() {
            @Override
            public void getOutline(View view, Outline outline) {
                outline.setOval(0, 0, view.getWidth(), view.getHeight());
            }
        });
        accountAvatarPhoto.setClipToOutline(true);
        accountTitle = account.findViewById(R.id.settings_account_title);
        accountSub = account.findViewById(R.id.settings_account_sub);
        accountAction = account.findViewById(R.id.settings_account_action);
        addRaw(sec, account);
        accountAction.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (login.isSignedIn()) {
                    confirmSignOut();
                } else if (loginActionEnabled) {
                    login.signIn(SettingsTab.this);
                }
            }
        });

        loginPanel = LayoutInflater.from(activity).inflate(
                R.layout.settings_login_panel, sec.body, false);
        authCode = loginPanel.findViewById(R.id.auth_code);
        authOpenPage = loginPanel.findViewById(R.id.auth_open_page);
        authCopyCode = loginPanel.findViewById(R.id.auth_copy_code);
        stylePill(authOpenPage, Themes.accentColor(activity), true);
        stylePill(authCopyCode, Themes.textPrimary(activity), false);
        authOpenPage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String url = signInUrl != null && !signInUrl.isEmpty()
                        ? signInUrl : withUserCode(null, userCode);
                try {
                    activity.startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url)));
                } catch (RuntimeException e) {
                    Toast.makeText(activity,
                            activity.getString(R.string.auth_failed)
                                    + ": " + e.getMessage(),
                            Toast.LENGTH_LONG).show();
                }
            }
        });
        authCopyCode.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyToClipboard(userCode);
            }
        });
        addRaw(sec, loginPanel);

        addSubhead(sec, R.string.settings_subhead_history);
        historyRow = newSwitchRow(sec.body,
                R.string.settings_history_title, R.string.settings_history_summary,
                new CompoundButton.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(CompoundButton button, boolean checked) {
                        if (!bindingSwitch) {
                            onHistoryToggled(checked);
                        }
                    }
                });
        addRow(sec, historyRow.root);

        musicOnlyRow = newSwitchRow(sec.body,
                R.string.settings_music_only_title, R.string.settings_music_only_summary,
                new CompoundButton.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(CompoundButton button, boolean checked) {
                        if (!bindingSwitch) {
                            AppWiring.setMusicOnlyEnabled(checked);
                        }
                    }
                });
        addRow(sec, musicOnlyRow.root);

        clearYoutubeHistoryRow = newActionRow(sec.body,
                R.string.settings_clear_youtube_history, ROW_DANGER,
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        confirmClearYoutubeHistory();
                    }
                }).root;
        addRow(sec, clearYoutubeHistoryRow);

        clearLocalHistoryRow = newActionRow(sec.body,
                R.string.settings_clear_history, ROW_DANGER,
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        confirmClearLocalHistory();
                    }
                }).root;
        addRow(sec, clearLocalHistoryRow);

        clearSearchHistoryRow = newActionRow(sec.body,
                R.string.settings_clear_search, ROW_DANGER,
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        confirmClearSearchHistory();
                    }
                }).root;
        addRow(sec, clearSearchHistoryRow);

        addSubhead(sec, R.string.settings_listenbrainz_title);
        listenbrainzRow = newValueRow(sec.body,
                R.string.settings_listenbrainz_title, R.string.settings_listenbrainz_summary,
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        showListenbrainzDialog();
                    }
                });
        addRow(sec, listenbrainzRow.root);
    }

    private void buildPlaybackSection(Section sec) {
        confirmPlayRow = newSwitchRow(sec.body,
                R.string.settings_confirm_play_title, R.string.settings_confirm_play_summary,
                new CompoundButton.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(CompoundButton button, boolean checked) {
                        if (!bindingSwitch) {
                            AppWiring.setConfirmPlayEnabled(checked);
                            refreshSummaries();
                        }
                    }
                });
        addRow(sec, confirmPlayRow.root);

        lyricsYtmRow = newSwitchRow(sec.body,
                R.string.settings_lyrics_ytm_title, R.string.settings_lyrics_ytm_summary,
                new CompoundButton.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(CompoundButton button, boolean checked) {
                        if (!bindingSwitch) {
                            AppWiring.setLyricsYtmFirst(checked);
                        }
                    }
                });
        addRow(sec, lyricsYtmRow.root);

        audioFocusRow = newValueRow(sec.body,
                R.string.settings_audio_focus_title, R.string.settings_audio_focus_summary,
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        showAudioFocusDialog();
                    }
                });
        addRow(sec, audioFocusRow.root);

        orientationRow = newValueRow(sec.body,
                R.string.settings_orientation_title, 0,
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        showOrientationDialog();
                    }
                });
        addRow(sec, orientationRow.root);
    }

    private void buildQualitySection(final Section sec) {
        addSubhead(sec, R.string.settings_subhead_quality);
        qualityWifiRow = newValueRow(sec.body, R.string.settings_quality_wifi, 0,
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        showQualityDialog(true);
                    }
                });
        addRow(sec, qualityWifiRow.root);
        qualityMobileRow = newValueRow(sec.body, R.string.settings_quality_mobile, 0,
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        showQualityDialog(false);
                    }
                });
        addRow(sec, qualityMobileRow.root);

        addSubhead(sec, R.string.settings_subhead_downloads);
        downloadFormatRow = newValueRow(sec.body, R.string.settings_download_format, 0,
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        showDownloadFormatDialog();
                    }
                });
        addRow(sec, downloadFormatRow.root);

        ValueRow downloads = newValueRow(sec.body, R.string.settings_downloads_title,
                R.string.settings_downloads_summary,
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        activity.startActivity(DownloadsActivity.intent(
                                activity, TabBar.TAB_SETTINGS));
                    }
                });
        downloads.value.setVisibility(View.GONE);
        addRow(sec, downloads.root);

        addSubhead(sec, R.string.settings_subhead_cache);
        cacheAutoRow = newSwitchRow(sec.body, R.string.settings_cache_auto,
                R.string.settings_cache_auto_summary,
                new CompoundButton.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(CompoundButton button, boolean checked) {
                        if (bindingSwitch) {
                            return;
                        }
                        AppWiring.setAutoCacheEnabled(checked);
                        updateCacheLabels();
                        refreshSummaries();
                    }
                });
        addRow(sec, cacheAutoRow.root);

        cacheMobileRow = newSwitchRow(sec.body, R.string.settings_cache_mobile, 0,
                new CompoundButton.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(CompoundButton button, boolean checked) {
                        if (bindingSwitch) {
                            return;
                        }
                        AppWiring.setCacheOnMobile(checked);
                        refreshSummaries();
                    }
                });
        addRow(sec, cacheMobileRow.root);

        cacheLimitRow = newValueRow(sec.body, R.string.settings_cache_limit, 0,
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        showCacheLimitDialog();
                    }
                });
        addRow(sec, cacheLimitRow.root);

        cacheUsage = (TextView) LayoutInflater.from(activity).inflate(
                R.layout.settings_status_line, sec.body, false);
        addRaw(sec, cacheUsage);

        cacheClearRow = newActionRow(sec.body, R.string.settings_cache_clear, ROW_DANGER,
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        confirmClearCache();
                    }
                });
        addRow(sec, cacheClearRow.root);
    }

    private void buildDisplaySection(Section sec) {
        themeRow = newValueRow(sec.body, R.string.settings_theme, 0,
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        showThemeDialog();
                    }
                });
        addRow(sec, themeRow.root);

        accentRow = newValueRow(sec.body, R.string.settings_accent_color, 0,
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        showAccentDialog();
                    }
                });
        addRow(sec, accentRow.root);

        fontRow = newValueRow(sec.body, R.string.settings_font_title, 0,
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        showFontDialog();
                    }
                });
        addRow(sec, fontRow.root);

        addSubhead(sec, R.string.settings_subhead_track);
        trackFormatRow = newValueRow(sec.body, R.string.settings_track_format, 0,
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        showTrackFormatDialog();
                    }
                });
        addRow(sec, trackFormatRow.root);
        trackTitleLinesRow = newValueRow(sec.body, R.string.settings_track_title_lines, 0,
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        showTrackTitleLinesDialog();
                    }
                });
        addRow(sec, trackTitleLinesRow.root);
    }

    private void buildNetworkSection(final Section sec) {
        networkRow = newValueRow(sec.body, R.string.settings_network_mode, 0,
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        showNetworkDialog();
                    }
                });
        addRow(sec, networkRow.root);

        proxyRow = newValueRow(sec.body, R.string.settings_proxy_server, 0,
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        int mode = AppWiring.networkMode();
                        if (mode == com.ylight.app.core.UserSettings.NETWORK_HTTP
                                || mode == com.ylight.app.core.UserSettings.NETWORK_SOCKS) {
                            showProxyEndpointDialog(mode);
                        }
                    }
                });
        proxyDivider = addRow(sec, proxyRow.root);
        proxyRow.root.setVisibility(View.GONE);
    }

    private void buildSoundSection(Section sec) {
        dspRow = newValueRow(sec.body, R.string.settings_dsp_title,
                R.string.settings_dsp_summary,
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        activity.startActivity(new Intent(activity, DspActivity.class));
                    }
                });
        addRow(sec, dspRow.root);

        normalizeRow = newValueRow(sec.body, R.string.settings_normalize_title,
                R.string.settings_normalize_summary,
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        showNormalizeDialog();
                    }
                });
        addRow(sec, normalizeRow.root);
    }

    private void buildFilesSection(Section sec) {
        filesRow = newValueRow(sec.body, R.string.settings_files_access,
                R.string.settings_files_access_summary,
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        openAllFilesAccessSettings();
                    }
                });
        addRow(sec, filesRow.root);
    }

    private void buildAboutSection(Section sec) {
        versionRow = newStaticRow(sec.body, R.string.settings_version_title);
        addRow(sec, versionRow.root);
        installedVersion = UpdateController.installedVersion(activity);
        versionRow.value.setText(installedVersion);

        updateRow = newActionRow(sec.body, R.string.settings_update, ROW_PRIMARY,
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        updater.check(SettingsTab.this);
                    }
                });
        addRow(sec, updateRow.root);
        setUpdateIdle();
    }

    // ---------------------------------------------------------- landscape nav

    private void buildNav() {
        navItems = new NavItem[sections.length];
        LayoutInflater inflater = LayoutInflater.from(activity);
        for (int i = 0; i < sections.length; i++) {
            final int index = i;
            View item = inflater.inflate(R.layout.settings_nav_item, landNav, false);
            NavItem nav = new NavItem();
            nav.root = item;
            nav.title = item.findViewById(R.id.settings_nav_title);
            nav.summary = item.findViewById(R.id.settings_nav_summary);
            nav.title.setText(sections[i].title.getText());
            item.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    selectSection(index, true);
                }
            });
            landNav.addView(item);
            navItems[i] = nav;
        }
    }

    private void selectSection(int index, boolean scrollToTop) {
        if (index < 0 || index >= sections.length) {
            return;
        }
        selectedSection = index;
        if (landscape && landDetail != null) {
            landDetail.removeAllViews();
            landDetail.addView(sections[index].root);
            if (scrollToTop && landScroll != null) {
                landScroll.scrollTo(0, 0);
            }
        }
        applyNavSelection();
    }

    private void applyNavSelection() {
        if (!landscape || navItems == null) {
            return;
        }
        int accent = Themes.accentColor(activity);
        TypedValue out = new TypedValue();
        boolean hasSelectable = activity.getTheme().resolveAttribute(
                android.R.attr.selectableItemBackground, out, true) && out.resourceId != 0;
        for (int i = 0; i < navItems.length; i++) {
            if (i == selectedSection) {
                GradientDrawable shape = new GradientDrawable();
                shape.setCornerRadius(dp(10));
                shape.setColor(withAlpha(accent, 0x1F));
                navItems[i].root.setBackground(shape);
            } else if (hasSelectable) {
                navItems[i].root.setBackgroundResource(out.resourceId);
            } else {
                navItems[i].root.setBackground(null);
            }
        }
    }

    // ---------------------------------------------------------- refresh / state

    private void refreshDynamicState() {
        bindingSwitch = true;
        confirmPlayRow.toggle.setChecked(AppWiring.confirmPlayEnabled());
        lyricsYtmRow.toggle.setChecked(AppWiring.lyricsYtmFirst());
        historyRow.toggle.setChecked(AppWiring.isYoutubeHistoryEnabled());
        musicOnlyRow.toggle.setChecked(AppWiring.musicOnlyEnabled());
        cacheAutoRow.toggle.setChecked(AppWiring.autoCacheEnabled());
        cacheMobileRow.toggle.setChecked(AppWiring.cacheOnMobile());
        bindingSwitch = false;

        updateAccountAvailability();
        updateQualityLabels();
        updateDownloadFormatLabel();
        updateNormalizeLabel();
        updateTrackFormatLabel();
        updateTrackTitleLinesLabel();
        updateOrientationLabel();
        updateAudioFocusLabel();
        updateFontLabel();
        updateThemeLabel();
        updateAccentLabel();
        updateNetworkLabel();
        updateFileAccessLabel();
        updateDspSummary();
        updateCacheLabels();
        updateListenbrainzLabel();
        refreshSummaries();
    }

    private CharSequence summaryFor(int index) {
        switch (index) {
            case SEC_ACCOUNT: {
                if (!login.isSignedIn()) {
                    return activity.getString(R.string.auth_not_signed_in);
                }
                String name = accountName != null && !accountName.isEmpty()
                        ? accountName : activity.getString(R.string.auth_signed_in);
                String hist = activity.getString(AppWiring.isYoutubeHistoryEnabled()
                        ? R.string.settings_history_state_on : R.string.settings_history_state_off);
                return activity.getString(R.string.settings_summary_account, name, hist);
            }
            case SEC_PLAYBACK: {
                int focus = AppWiring.audioFocusMode();
                int focusRes = focus == 1 ? R.string.settings_audio_focus_short_duck
                        : focus == 2 ? R.string.settings_audio_focus_short_ignore
                        : R.string.settings_audio_focus_short_pause;
                return activity.getString(R.string.settings_summary_playback,
                        activity.getString(focusRes),
                        orientationLabels()[AppWiring.orientationMode()]);
            }
            case SEC_QUALITY: {
                long limit = AppWiring.cacheLimitBytes();
                String cache = !AppWiring.autoCacheEnabled() || limit <= 0
                        ? activity.getString(R.string.settings_summary_cache_off)
                        : activity.getString(R.string.settings_summary_cache_size,
                        (int) (limit / (1024L * 1024 * 1024)));
                return activity.getString(R.string.settings_summary_quality,
                        qualityLabel(AppWiring.qualityWifi()),
                        qualityLabel(AppWiring.qualityMobile()),
                        cache);
            }
            case SEC_DISPLAY:
                return activity.getString(R.string.settings_summary_display,
                        activity.getString(themeLabelRes(AppWiring.themeMode())),
                        accentDisplayName());
            case SEC_NETWORK: {
                int mode = AppWiring.networkMode();
                String summary = activity.getString(R.string.settings_summary_network,
                        activity.getString(networkShortLabel(mode)));
                if (AppWiring.isProxyMode() && !AppWiring.proxyHost().isEmpty()
                        && !AppWiring.proxyPort().isEmpty()) {
                    summary += " · " + AppWiring.proxyHost() + ":" + AppWiring.proxyPort();
                }
                return summary;
            }
            case SEC_SOUND: {
                boolean direct = AppWiring.dsp().settings().isDirect();
                String state = activity.getString(direct
                        ? R.string.dsp_direct : R.string.dsp_processing);
                return activity.getString(R.string.settings_summary_sound, state);
            }
            case SEC_FILES:
                return activity.getString(isAllFilesAccessGranted()
                        ? R.string.settings_files_granted : R.string.settings_files_denied);
            case SEC_ABOUT:
                return activity.getString(R.string.settings_summary_about, installedVersion);
        }
        return "";
    }

    private void refreshSummaries() {
        for (int i = 0; i < sections.length; i++) {
            CharSequence text = summaryFor(i);
            sections[i].summary.setText(text);
            sections[i].summary.setVisibility(
                    text == null || text.length() == 0 ? View.GONE : View.VISIBLE);
        }
        if (landscape && navItems != null) {
            for (int i = 0; i < navItems.length; i++) {
                navItems[i].summary.setText(summaryFor(i));
            }
        }
    }

    private void updateAccountAvailability() {
        boolean signed = login.isSignedIn();
        historyRow.toggle.setEnabled(signed);
        historyRow.root.setAlpha(signed ? 1f : 0.55f);
        historyRow.sub.setText(signed
                ? R.string.settings_history_summary
                : R.string.settings_history_sign_in_required);
        setRowEnabled(clearYoutubeHistoryRow, signed);
    }

    // ---------------------------------------------------------- labels

    private void updateQualityLabels() {
        qualityWifiRow.value.setText(qualityLabel(AppWiring.qualityWifi()));
        qualityMobileRow.value.setText(qualityLabel(AppWiring.qualityMobile()));
    }

    private String qualityLabel(int quality) {
        int label = quality == 1 ? R.string.quality_medium
                : quality == 2 ? R.string.quality_low : R.string.quality_high;
        return activity.getString(label);
    }

    private void updateDownloadFormatLabel() {
        int format = AppWiring.downloadFormat();
        downloadFormatRow.value.setText(format == 1
                ? R.string.format_mka : R.string.format_m4a);
    }

    private void updateListenbrainzLabel() {
        String user = Scrobbler.get().user();
        listenbrainzRow.value.setText(user != null && !user.isEmpty()
                ? activity.getString(R.string.listenbrainz_connected_as, user)
                : activity.getString(R.string.listenbrainz_not_connected));
    }

    private void showListenbrainzDialog() {
        final LinearLayout box = new LinearLayout(activity);
        box.setOrientation(LinearLayout.VERTICAL);
        final android.widget.EditText token = new android.widget.EditText(activity);
        token.setSingleLine(true);
        token.setHint(R.string.listenbrainz_token_hint);
        String existing = Scrobbler.get().token();
        if (existing != null) {
            token.setText(existing);
        }
        TokenDialogs.styleInput(token);
        final android.widget.EditText server = new android.widget.EditText(activity);
        server.setSingleLine(true);
        server.setHint(R.string.listenbrainz_server_hint);
        String existingServer = Scrobbler.get().server();
        if (existingServer != null) {
            server.setText(existingServer);
        }
        TokenDialogs.styleInput(server);
        box.addView(token);
        box.addView(server);
        boolean connected = Scrobbler.get().isEnabled();
        TokenDialogs.buttons(activity,
                activity.getString(R.string.settings_listenbrainz_title),
                null, box,
                activity.getString(connected
                        ? R.string.listenbrainz_disconnect : R.string.listenbrainz_connect),
                connected, new TokenDialogs.OnAction() {
                    @Override
                    public void onClick(TokenDialogs.DialogHandle dialog) {
                        if (Scrobbler.get().isEnabled()) {
                            Scrobbler.get().signOut();
                            updateListenbrainzLabel();
                            refreshSummaries();
                            dialog.dismiss();
                        } else {
                            String t = token.getText().toString().trim();
                            if (t.isEmpty()) {
                                Toast.makeText(activity, R.string.listenbrainz_token_required,
                                        Toast.LENGTH_SHORT).show();
                                return;
                            }
                            connectListenbrainz(t, server.getText().toString().trim(), dialog);
                        }
                    }
                },
                activity.getString(R.string.appearance_cancel), null, null, null, true);
    }

    private void connectListenbrainz(String token, String server,
                                     final TokenDialogs.DialogHandle dialog) {
        Toast.makeText(activity, R.string.listenbrainz_connecting, Toast.LENGTH_SHORT).show();
        Scrobbler.get().connect(token, server, new Scrobbler.Callback() {
            @Override
            public void onResult(String user, Exception error) {
                activity.runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        if (error != null || user == null) {
                            Toast.makeText(activity,
                                    activity.getString(R.string.listenbrainz_failed)
                                            + (error != null && error.getMessage() != null
                                            ? ": " + error.getMessage() : ""),
                                    Toast.LENGTH_LONG).show();
                            return;
                        }
                        dialog.dismiss();
                        updateListenbrainzLabel();
                        refreshSummaries();
                        Toast.makeText(activity,
                                activity.getString(R.string.listenbrainz_connected_as, user),
                                Toast.LENGTH_SHORT).show();
                    }
                });
            }
        });
    }

    private void updateNormalizeLabel() {
        int mode = AppWiring.normalizationMode();
        int label = mode == 1 ? R.string.normalize_loud
                : mode == 2 ? R.string.normalize_normal
                : mode == 3 ? R.string.normalize_quiet
                : R.string.normalize_off;
        normalizeRow.value.setText(label);
    }

    private void showNormalizeDialog() {
        final String[] labels = {
                activity.getString(R.string.normalize_off),
                activity.getString(R.string.normalize_loud),
                activity.getString(R.string.normalize_normal),
                activity.getString(R.string.normalize_quiet)
        };
        int current = AppWiring.normalizationMode();
        TokenDialogs.options(activity,
                activity.getString(R.string.settings_normalize_title),
                labels, current, false, new TokenDialogs.OnPick() {
                    @Override
                    public void onPick(int which) {
                        AppWiring.setNormalizationMode(which);
                        PlaybackService.reapplyLoudnessNormalization();
                        updateNormalizeLabel();
                        refreshSummaries();
                    }
                });
    }

    private void updateTrackFormatLabel() {
        trackFormatRow.value.setText(activity.getString(
                TrackFormats.modeLabel(TrackFormats.mode(activity))));
    }

    private void updateTrackTitleLinesLabel() {
        trackTitleLinesRow.value.setText(activity.getString(
                TrackFormats.linesLabel(TrackFormats.titleLines(activity))));
    }

    private String[] orientationLabels() {
        return new String[]{
                activity.getString(R.string.orientation_auto),
                activity.getString(R.string.orientation_portrait),
                activity.getString(R.string.orientation_landscape),
                activity.getString(R.string.orientation_reverse_portrait),
                activity.getString(R.string.orientation_reverse_landscape),
                activity.getString(R.string.orientation_sensor),
                activity.getString(R.string.orientation_sensor_portrait),
                activity.getString(R.string.orientation_sensor_landscape),
                activity.getString(R.string.orientation_full_sensor),
                activity.getString(R.string.orientation_user),
                activity.getString(R.string.orientation_locked),
        };
    }

    /** Plain-language explanation of each Android screen-orientation mode. */
    private String[] orientationHints() {
        return new String[]{
                activity.getString(R.string.orientation_auto_hint),
                activity.getString(R.string.orientation_portrait_hint),
                activity.getString(R.string.orientation_landscape_hint),
                activity.getString(R.string.orientation_reverse_portrait_hint),
                activity.getString(R.string.orientation_reverse_landscape_hint),
                activity.getString(R.string.orientation_sensor_hint),
                activity.getString(R.string.orientation_sensor_portrait_hint),
                activity.getString(R.string.orientation_sensor_landscape_hint),
                activity.getString(R.string.orientation_full_sensor_hint),
                activity.getString(R.string.orientation_user_hint),
                activity.getString(R.string.orientation_locked_hint),
        };
    }

    private void updateOrientationLabel() {
        orientationRow.value.setText(orientationLabels()[AppWiring.orientationMode()]);
    }

    private String[] audioFocusLabels() {
        return new String[]{
                activity.getString(R.string.audio_focus_pause),
                activity.getString(R.string.audio_focus_duck),
                activity.getString(R.string.audio_focus_ignore),
        };
    }

    private void updateAudioFocusLabel() {
        audioFocusRow.value.setText(audioFocusLabels()[AppWiring.audioFocusMode()]);
    }

    private String[] fontLabels() {
        return new String[]{
                activity.getString(R.string.font_system),
                activity.getString(R.string.font_play),
                activity.getString(R.string.font_pt_sans_narrow),
        };
    }

    private void updateFontLabel() {
        fontRow.value.setText(fontLabels()[AppWiring.fontMode()]);
    }

    private void updateThemeLabel() {
        themeRow.value.setText(themeLabelRes(AppWiring.themeMode()));
    }

    private int themeLabelRes(int mode) {
        int clamped = Themes.clampThemeMode(mode);
        int[] labels = {
                R.string.theme_system, R.string.theme_light,
                R.string.theme_dark, R.string.theme_amoled};
        return labels[clamped];
    }

    private void updateAccentLabel() {
        String custom = AppWiring.customAccentHex();
        if (custom != null && !custom.isEmpty()) {
            accentRow.value.setText(activity.getString(
                    R.string.accent_custom_value, "#" + custom));
        } else {
            accentRow.value.setText(accentLabelRes(AppWiring.accentIndex()));
        }
        if (accentRow.swatch != null) {
            accentRow.swatch.setVisibility(View.VISIBLE);
            GradientDrawable dot = new GradientDrawable();
            dot.setShape(GradientDrawable.OVAL);
            dot.setColor(Themes.accentColor(activity));
            dot.setStroke(Math.max(1, dp(1)), Themes.dividerColor(activity));
            accentRow.swatch.setBackground(dot);
        }
    }

    private String accentDisplayName() {
        String custom = AppWiring.customAccentHex();
        if (custom != null && !custom.isEmpty()) {
            return activity.getString(R.string.accent_custom_value, "#" + custom);
        }
        return activity.getString(accentLabelRes(AppWiring.accentIndex()));
    }

    private int accentLabelRes(int index) {
        int clamped = Math.max(0, Math.min(3, index));
        int[] labels = {
                R.string.accent_teal, R.string.accent_gold,
                R.string.accent_red, R.string.accent_copper};
        return labels[clamped];
    }

    private int networkShortLabel(int mode) {
        if (mode == com.ylight.app.core.UserSettings.NETWORK_TRICKS) {
            return R.string.settings_network_short_tricks;
        }
        if (mode == com.ylight.app.core.UserSettings.NETWORK_HTTP) {
            return R.string.settings_network_http;
        }
        if (mode == com.ylight.app.core.UserSettings.NETWORK_SOCKS) {
            return R.string.settings_network_socks;
        }
        return R.string.settings_network_short_system;
    }

    private void updateNetworkLabel() {
        int mode = AppWiring.networkMode();
        networkRow.value.setText(networkShortLabel(mode));
        int hintRes;
        if (mode == com.ylight.app.core.UserSettings.NETWORK_SYSTEM) {
            hintRes = R.string.settings_network_system_hint;
        } else if (mode == com.ylight.app.core.UserSettings.NETWORK_TRICKS) {
            hintRes = R.string.settings_network_tricks;
        } else {
            hintRes = R.string.settings_network_proxy_hint;
        }
        networkRow.sub.setText(hintRes);
        networkRow.sub.setVisibility(View.VISIBLE);

        boolean proxy = AppWiring.isProxyMode();
        proxyRow.root.setVisibility(proxy ? View.VISIBLE : View.GONE);
        if (proxyDivider != null) {
            proxyDivider.setVisibility(proxy ? View.VISIBLE : View.GONE);
        }
        if (proxy) {
            proxyRow.sub.setText(mode == com.ylight.app.core.UserSettings.NETWORK_HTTP
                    ? R.string.settings_network_http : R.string.settings_network_socks);
            proxyRow.sub.setVisibility(View.VISIBLE);
            proxyRow.value.setText(AppWiring.proxyHost() + ":" + AppWiring.proxyPort());
        }
    }

    private void updateCacheLabels() {
        long limit = AppWiring.cacheLimitBytes();
        boolean off = limit <= 0;
        boolean auto = AppWiring.autoCacheEnabled();
        cacheMobileRow.toggle.setEnabled(auto);
        cacheMobileRow.root.setAlpha(auto ? 1f : 0.55f);

        long used = CacheManager.usageBytes();
        if (off) {
            cacheUsage.setText(R.string.settings_cache_off);
        } else {
            cacheUsage.setText(activity.getString(R.string.settings_cache_usage,
                    formatBytes(used), formatBytes(limit)));
        }
        cacheLimitRow.value.setText(limit <= 0
                ? activity.getString(R.string.settings_cache_limit_off)
                : activity.getString(R.string.settings_cache_limit_value,
                (int) (limit / (1024L * 1024 * 1024))));
        setRowEnabled(cacheClearRow.root, used > 0);
    }

    private boolean isAllFilesAccessGranted() {
        return DownloadAccess.granted(activity);
    }

    private void updateFileAccessLabel() {
        boolean granted = isAllFilesAccessGranted();
        filesRow.value.setText(granted
                ? R.string.settings_files_granted : R.string.settings_files_denied);
        filesRow.value.setTextColor(granted
                ? Themes.accentColor(activity)
                : Themes.textSecondary(activity));
    }

    private void updateDspSummary() {
        boolean direct = AppWiring.dsp().settings().isDirect();
        dspRow.value.setText(direct
                ? R.string.dsp_direct : R.string.dsp_processing);
    }

    private static String formatBytes(long bytes) {
        if (bytes >= 1024L * 1024 * 1024) {
            return String.format(Locale.US, "%.1f GB",
                    bytes / (1024.0 * 1024 * 1024));
        }
        return String.format(Locale.US, "%d MB",
                Math.max(0, bytes / (1024 * 1024)));
    }

    // ---------------------------------------------------------- dialogs: choices

    private void showQualityDialog(final boolean wifi) {
        final String[] labels = {
                activity.getString(R.string.quality_high),
                activity.getString(R.string.quality_medium),
                activity.getString(R.string.quality_low)
        };
        int current = wifi ? AppWiring.qualityWifi() : AppWiring.qualityMobile();
        TokenDialogs.options(activity,
                activity.getString(wifi ? R.string.settings_quality_wifi
                        : R.string.settings_quality_mobile),
                labels, current, false, new TokenDialogs.OnPick() {
                    @Override
                    public void onPick(int which) {
                        if (wifi) {
                            AppWiring.setQualityWifi(which);
                        } else {
                            AppWiring.setQualityMobile(which);
                        }
                        updateQualityLabels();
                        refreshSummaries();
                    }
                });
    }

    private void showDownloadFormatDialog() {
        final String[] labels = {
                activity.getString(R.string.format_m4a),
                activity.getString(R.string.format_mka)
        };
        int current = AppWiring.downloadFormat() == 1 ? 1 : 0;
        TokenDialogs.options(activity, activity.getString(R.string.settings_download_format),
                labels, current, false, new TokenDialogs.OnPick() {
                    @Override
                    public void onPick(int which) {
                        AppWiring.setDownloadFormat(which);
                        updateDownloadFormatLabel();
                        refreshSummaries();
                    }
                });
    }

    private void showTrackFormatDialog() {
        final String[] labels = new String[TrackFormats.MODES.length];
        for (int i = 0; i < labels.length; i++) {
            labels[i] = activity.getString(TrackFormats.modeLabel(i));
        }
        TokenDialogs.options(activity, activity.getString(R.string.settings_track_format),
                labels, TrackFormats.mode(activity), false, new TokenDialogs.OnPick() {
                    @Override
                    public void onPick(int which) {
                        TrackFormats.setMode(activity, which);
                        updateTrackFormatLabel();
                        refreshSummaries();
                    }
                });
    }

    private void showTrackTitleLinesDialog() {
        final String[] labels = {
                activity.getString(TrackFormats.linesLabel(TrackFormats.LINES_ONE)),
                activity.getString(TrackFormats.linesLabel(TrackFormats.LINES_TWO)),
                activity.getString(TrackFormats.linesLabel(TrackFormats.LINES_MARQUEE))
        };
        TokenDialogs.options(activity, activity.getString(R.string.settings_track_title_lines),
                labels, TrackFormats.titleLines(activity), false, new TokenDialogs.OnPick() {
                    @Override
                    public void onPick(int which) {
                        TrackFormats.setTitleLines(activity, which);
                        updateTrackTitleLinesLabel();
                        refreshSummaries();
                    }
                });
    }

    private void showOrientationDialog() {
        TokenDialogs.options(activity, activity.getString(R.string.settings_orientation_title),
                orientationLabels(), orientationHints(), AppWiring.orientationMode(), false,
                new TokenDialogs.OnPick() {
                    @Override
                    public void onPick(int which) {
                        AppWiring.setOrientationMode(which);
                        AppWiring.applyOrientation(activity);
                        updateOrientationLabel();
                        refreshSummaries();
                    }
                });
    }

    private void showAudioFocusDialog() {
        TokenDialogs.options(activity, activity.getString(R.string.settings_audio_focus_title),
                audioFocusLabels(), AppWiring.audioFocusMode(), false, new TokenDialogs.OnPick() {
                    @Override
                    public void onPick(int which) {
                        AppWiring.setAudioFocusMode(which);
                        PlaybackService.applyAudioFocusMode();
                        updateAudioFocusLabel();
                        refreshSummaries();
                    }
                });
    }

    private void showFontDialog() {
        AppearanceDialogs.showFont(activity);
    }

    private void showThemeDialog() {
        AppearanceDialogs.showTheme(activity);
    }

    private void showAccentDialog() {
        AppearanceDialogs.showAccent(activity);
    }

    private void showCacheLimitDialog() {
        final long gb = 1024L * 1024 * 1024;
        final long[] values = {0, 2 * gb, 4 * gb, 8 * gb};
        final String[] labels = {
                activity.getString(R.string.settings_cache_limit_off),
                activity.getString(R.string.settings_cache_limit_value, 2),
                activity.getString(R.string.settings_cache_limit_value, 4),
                activity.getString(R.string.settings_cache_limit_value, 8)
        };
        long currentLimit = AppWiring.cacheLimitBytes();
        int current = -1;
        for (int i = 0; i < values.length; i++) {
            if (values[i] == currentLimit) {
                current = i;
                break;
            }
        }
        TokenDialogs.options(activity, activity.getString(R.string.settings_cache_limit),
                labels, current, false, new TokenDialogs.OnPick() {
                    @Override
                    public void onPick(int which) {
                        AppWiring.setCacheLimitBytes(values[which]);
                        CacheManager.evictIfNeeded();
                        updateCacheLabels();
                        refreshSummaries();
                    }
                });
    }

    // ---------------------------------------------------------- dialogs: network

    private void showNetworkDialog() {
        final String[] labels = {
                activity.getString(R.string.settings_network_system),
                activity.getString(R.string.settings_network_tricks),
                activity.getString(R.string.settings_network_http),
                activity.getString(R.string.settings_network_socks)
        };
        final int[] modes = {
                com.ylight.app.core.UserSettings.NETWORK_SYSTEM,
                com.ylight.app.core.UserSettings.NETWORK_TRICKS,
                com.ylight.app.core.UserSettings.NETWORK_HTTP,
                com.ylight.app.core.UserSettings.NETWORK_SOCKS
        };
        int current = 0;
        int mode = AppWiring.networkMode();
        for (int i = 0; i < modes.length; i++) {
            if (modes[i] == mode) {
                current = i;
                break;
            }
        }
        TokenDialogs.options(activity, activity.getString(R.string.settings_network_mode),
                labels, current, false, new TokenDialogs.OnPick() {
                    @Override
                    public void onPick(int which) {
                        int mode = modes[which];
                        if (mode == com.ylight.app.core.UserSettings.NETWORK_HTTP
                                || mode == com.ylight.app.core.UserSettings.NETWORK_SOCKS) {
                            showProxyEndpointDialog(mode);
                            return;
                        }
                        AppWiring.setNetworkMode(mode, null, null);
                        updateNetworkLabel();
                        refreshSummaries();
                        Toast.makeText(activity, labels[which],
                                Toast.LENGTH_SHORT).show();
                    }
                });
    }

    /** Host/port form for the HTTP and SOCKS proxy modes. */
    private void showProxyEndpointDialog(final int mode) {
        LinearLayout form = new LinearLayout(activity);
        form.setOrientation(LinearLayout.VERTICAL);

        final EditText host = new EditText(activity);
        host.setHint(R.string.settings_proxy_host);
        host.setSingleLine(true);
        host.setText(AppWiring.proxyHost());
        TokenDialogs.styleInput(host);
        LinearLayout.LayoutParams hostLp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT);
        hostLp.bottomMargin = dp(8);
        form.addView(host, hostLp);

        final EditText port = new EditText(activity);
        port.setHint(R.string.settings_proxy_port);
        port.setSingleLine(true);
        port.setText(AppWiring.proxyPort());
        TokenDialogs.styleInput(port);
        form.addView(port, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT));

        int title = mode == com.ylight.app.core.UserSettings.NETWORK_SOCKS
                ? R.string.settings_network_socks : R.string.settings_network_http;
        TokenDialogs.custom(activity, activity.getString(title), form,
                activity.getString(android.R.string.ok), false,
                new TokenDialogs.OnAction() {
                    @Override
                    public void onClick(TokenDialogs.DialogHandle dialog) {
                        String h = host.getText().toString().trim();
                        String p = port.getText().toString().trim();
                        if (h.isEmpty() || p.isEmpty()) {
                            Toast.makeText(activity,
                                    R.string.settings_proxy_incomplete,
                                    Toast.LENGTH_SHORT).show();
                            dialog.dismissOnAction = false;
                            return;
                        }
                        AppWiring.setNetworkMode(mode, h, p);
                        updateNetworkLabel();
                        refreshSummaries();
                        Toast.makeText(activity,
                                activity.getString(
                                        R.string.settings_proxy_saved,
                                        h + ":" + p),
                                Toast.LENGTH_SHORT).show();
                    }
                }, true);
    }

    // ---------------------------------------------------------- account callbacks

    @Override
    public void onRequestingCode() {
        loginActionEnabled = false;
        setAccountActionEnabled(false);
        accountTitle.setText(R.string.auth_requesting_code);
        loginPanel.setVisibility(View.GONE);
        authCode.setVisibility(View.GONE);
        authOpenPage.setVisibility(View.GONE);
        authCopyCode.setVisibility(View.GONE);
    }

    @Override
    public void onCodeReady(String userCode, String verificationUrl) {
        this.userCode = userCode;
        this.verificationUrl = verificationUrl;
        this.signInUrl = withUserCode(verificationUrl, userCode);
        loginPanel.setVisibility(View.VISIBLE);
        authCode.setVisibility(View.VISIBLE);
        authCode.setText(activity.getString(R.string.auth_enter_code,
                userCode, verificationUrl));
        authOpenPage.setVisibility(View.VISIBLE);
        authCopyCode.setVisibility(View.VISIBLE);
        accountTitle.setText(R.string.auth_waiting_confirmation);
        copyToClipboard(userCode);
    }

    /**
     * URL the "open page" button launches: the direct accounts.google.com
     * device page with the code pre-filled. Only the button uses this; the
     * verification URL shown in the text above is unchanged.
     */
    private static String withUserCode(String url, String code) {
        String base = "https://accounts.google.com/o/oauth2/device/usercode";
        if (code == null || code.isEmpty()) {
            return base;
        }
        return base + "?user_code=" + Uri.encode(code);
    }

    private void copyToClipboard(String code) {
        if (code == null || code.isEmpty()) {
            return;
        }
        try {
            ClipboardManager clipboard = (ClipboardManager)
                    activity.getSystemService(Context.CLIPBOARD_SERVICE);
            clipboard.setPrimaryClip(ClipData.newPlainText("device code", code));
            Toast.makeText(activity, R.string.auth_code_copied, Toast.LENGTH_SHORT).show();
        } catch (RuntimeException ignored) {
            // The code is still on screen; copying is a convenience.
        }
    }

    @Override
    public void onSignInSucceeded(String channelTitle, String avatarUrl) {
        loginActionEnabled = true;
        applySignedIn(channelTitle, avatarUrl);
        Toast.makeText(activity, R.string.auth_success, Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onSignedIn(String channelTitle, String avatarUrl) {
        loginActionEnabled = true;
        applySignedIn(channelTitle, avatarUrl);
    }

    @Override
    public void onSignedOut() {
        loginActionEnabled = true;
        renderSignedOutUi();
        if (signingOut) {
            signingOut = false;
            Toast.makeText(activity, R.string.auth_signed_out, Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onError(String message) {
        loginActionEnabled = true;
        renderSignedOutUi();
        Toast.makeText(activity,
                activity.getString(R.string.auth_failed)
                        + (message != null ? ": " + message : ""),
                Toast.LENGTH_LONG).show();
    }

    private void applySignedIn(String channelTitle, String avatarUrl) {
        if (channelTitle != null && !channelTitle.isEmpty()) {
            accountName = channelTitle;
        }
        if (avatarUrl != null && !avatarUrl.isEmpty()) {
            accountAvatarUrl = avatarUrl;
        }
        signedInUi = true;
        loginActionEnabled = true;
        setAccountActionEnabled(true);
        hideLoginPanel();
        String title = accountName != null && !accountName.isEmpty()
                ? accountName : activity.getString(R.string.auth_signed_in);
        String avatar = accountName != null && !accountName.isEmpty()
                ? accountName.substring(0, 1).toUpperCase(Locale.getDefault()) : "✓";
        styleAvatar(accountAvatar, avatar, false);
        ImageLoader.load(accountAvatarUrl, accountAvatarPhoto);
        accountTitle.setText(title);
        accountSub.setText(R.string.settings_account_youtube);
        accountSub.setVisibility(View.VISIBLE);
        accountAction.setText(R.string.auth_sign_out);
        stylePill(accountAction, Themes.danger(activity), false);
        updateAccountAvailability();
        refreshSummaries();
    }

    private void renderSignedOutUi() {
        signedInUi = false;
        accountName = null;
        accountAvatarUrl = null;
        loginActionEnabled = true;
        setAccountActionEnabled(true);
        hideLoginPanel();
        styleAvatar(accountAvatar, "?", true);
        ImageLoader.load(null, accountAvatarPhoto);
        accountTitle.setText(R.string.auth_not_signed_in);
        accountSub.setText(R.string.settings_account_signed_out_hint);
        accountSub.setVisibility(View.VISIBLE);
        accountAction.setText(R.string.auth_sign_in);
        stylePill(accountAction, Themes.accentColor(activity), true);
        updateAccountAvailability();
        refreshSummaries();
    }

    private void hideLoginPanel() {
        loginPanel.setVisibility(View.GONE);
        authCode.setVisibility(View.GONE);
        authOpenPage.setVisibility(View.GONE);
        authCopyCode.setVisibility(View.GONE);
    }

    private void setAccountActionEnabled(boolean enabled) {
        accountAction.setEnabled(enabled);
        accountAction.setClickable(enabled);
        accountAction.setFocusable(enabled);
        accountAction.setAlpha(enabled ? 1f : 0.45f);
    }

    private void confirmSignOut() {
        TokenDialogs.confirm(activity,
                activity.getString(R.string.settings_sign_out_confirm_title),
                activity.getString(R.string.settings_sign_out_confirm_text),
                activity.getString(R.string.auth_sign_out), false,
                new TokenDialogs.OnAction() {
                    @Override
                    public void onClick(TokenDialogs.DialogHandle dialog) {
                        signingOut = true;
                        login.signOut(SettingsTab.this);
                    }
                });
    }

    // ---------------------------------------------------------- history actions

    private void onHistoryToggled(final boolean enabled) {
        if (enabled && !login.isSignedIn()) {
            setSwitchSilently(false);
            Toast.makeText(activity, R.string.settings_sign_in_required,
                    Toast.LENGTH_LONG).show();
            return;
        }
        AppWiring.setYoutubeHistoryEnabled(enabled);
        refreshSummaries();
        history.setYoutubeHistoryEnabled(enabled, new HistoryController.Callback() {
            @Override
            public void onDone(boolean success, String error) {
                if (success) {
                    Toast.makeText(activity,
                            enabled ? R.string.settings_youtube_history_on
                                    : R.string.settings_youtube_history_off,
                            Toast.LENGTH_SHORT).show();
                    refreshSummaries();
                } else {
                    AppWiring.setYoutubeHistoryEnabled(!enabled);
                    setSwitchSilently(!enabled);
                    refreshSummaries();
                    Toast.makeText(activity,
                            activity.getString(R.string.settings_youtube_history_failed)
                                    + (error != null ? ": " + error : ""),
                            Toast.LENGTH_LONG).show();
                }
            }
        });
    }

    private void setSwitchSilently(boolean checked) {
        bindingSwitch = true;
        historyRow.toggle.setChecked(checked);
        bindingSwitch = false;
    }

    private void confirmClearYoutubeHistory() {
        if (!login.isSignedIn()) {
            Toast.makeText(activity, R.string.settings_sign_in_required,
                    Toast.LENGTH_LONG).show();
            return;
        }
        TokenDialogs.confirm(activity,
                activity.getString(R.string.settings_clear_youtube_history),
                activity.getString(R.string.settings_clear_youtube_confirm),
                activity.getString(R.string.settings_action_clear), true,
                new TokenDialogs.OnAction() {
                    @Override
                    public void onClick(TokenDialogs.DialogHandle dialog) {
                        clearYoutubeHistory();
                    }
                });
    }

    private void clearYoutubeHistory() {
        history.clearYoutubeHistory(new HistoryController.Callback() {
            @Override
            public void onDone(boolean success, String error) {
                Toast.makeText(activity,
                        success ? activity.getString(R.string.settings_youtube_history_cleared)
                                : activity.getString(R.string.settings_youtube_history_failed)
                                + (error != null ? ": " + error : ""),
                        Toast.LENGTH_LONG).show();
            }
        });
    }

    private void confirmClearLocalHistory() {
        TokenDialogs.confirm(activity,
                activity.getString(R.string.settings_clear_history),
                activity.getString(R.string.settings_clear_local_confirm),
                activity.getString(R.string.settings_action_clear), true,
                new TokenDialogs.OnAction() {
                    @Override
                    public void onClick(TokenDialogs.DialogHandle dialog) {
                        history.clearLocalHistory();
                        Toast.makeText(activity, R.string.settings_history_cleared,
                                Toast.LENGTH_SHORT).show();
                    }
                });
    }

    private void confirmClearSearchHistory() {
        TokenDialogs.confirm(activity,
                activity.getString(R.string.settings_clear_search),
                activity.getString(R.string.settings_clear_search_confirm),
                activity.getString(R.string.settings_action_clear), true,
                new TokenDialogs.OnAction() {
                    @Override
                    public void onClick(TokenDialogs.DialogHandle dialog) {
                        history.clearSearchHistory();
                        Toast.makeText(activity, R.string.settings_search_cleared,
                                Toast.LENGTH_SHORT).show();
                    }
                });
    }

    // ---------------------------------------------------------- cache actions

    private void confirmClearCache() {
        TokenDialogs.confirm(activity,
                activity.getString(R.string.settings_cache_clear),
                activity.getString(R.string.settings_cache_clear_confirm),
                activity.getString(R.string.settings_action_clear), true,
                new TokenDialogs.OnAction() {
                    @Override
                    public void onClick(TokenDialogs.DialogHandle dialog) {
                        CacheManager.clear();
                        updateCacheLabels();
                        refreshSummaries();
                        Toast.makeText(activity, R.string.settings_cache_cleared,
                                Toast.LENGTH_SHORT).show();
                    }
                });
    }

    // ---------------------------------------------------------- file access

    private void openAllFilesAccessSettings() {
        DownloadAccess.openSettings(activity);
    }

    // ---------------------------------------------------------- self-update

    @Override
    public void onChecking() {
        setRowEnabled(updateRow.root, false);
        updateRow.title.setText(R.string.settings_update_checking);
    }

    @Override
    public void onUpToDate(String installedVersion) {
        setUpdateIdle();
        Toast.makeText(activity, activity.getString(
                R.string.settings_update_latest, installedVersion),
                Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onUpdateAvailable(final UpdateChecker.Release release,
                                  String installedVersion) {
        setUpdateIdle();
        String head = release.apkSize > 0
                ? activity.getString(R.string.settings_update_available_size,
                        release.versionName, formatBytes(release.apkSize))
                : activity.getString(R.string.settings_update_available,
                        release.versionName);
        String notes = release.notes != null ? release.notes.trim() : "";
        if (notes.length() > 1200) {
            notes = notes.substring(0, 1200) + "…";
        }
        TokenDialogs.alert(activity,
                activity.getString(R.string.settings_update_available_title),
                notes.isEmpty() ? head : head + "\n\n" + notes,
                activity.getString(R.string.settings_update_download_install), false,
                new TokenDialogs.OnAction() {
                    @Override
                    public void onClick(TokenDialogs.DialogHandle dialog) {
                        // Keep this dialog up when the install permission is
                        // missing: after granting it in system settings the
                        // user simply taps the button again.
                        if (!canInstallPackages()) {
                            showInstallPermissionDialog();
                            dialog.dismissOnAction = false;
                            return;
                        }
                        updater.download(release, SettingsTab.this);
                    }
                },
                activity.getString(android.R.string.cancel), null, true);
    }

    @Override
    public void onDownloadStarted() {
        setRowEnabled(updateRow.root, false);
        updateRow.title.setText(R.string.settings_update_downloading);
        progressDialog = new ProgressDialog(activity);
        progressDialog.setTitle(R.string.settings_update_downloading);
        progressDialog.setProgressStyle(ProgressDialog.STYLE_HORIZONTAL);
        progressDialog.setIndeterminate(true);
        progressDialog.setCancelable(true);
        progressDialog.setOnCancelListener(new DialogInterface.OnCancelListener() {
            @Override
            public void onCancel(DialogInterface dialog) {
                updater.cancelDownload();
            }
        });
        progressDialog.show();
    }

    @Override
    public void onDownloadProgress(long done, long total) {
        if (progressDialog == null || !progressDialog.isShowing()) {
            return;
        }
        if (total > 0) {
            progressDialog.setIndeterminate(false);
            progressDialog.setMax(100);
            progressDialog.setProgress((int) Math.min(100, done * 100 / total));
        } else {
            progressDialog.setIndeterminate(true);
        }
    }

    @Override
    public void onDownloaded(File apk, UpdateChecker.Release release) {
        dismissProgress();
        setUpdateIdle();
        installApk(apk, release);
    }

    @Override
    public void onDownloadCancelled() {
        dismissProgress();
        setUpdateIdle();
    }

    @Override
    public void onCheckFailed(String message) {
        setUpdateIdle();
        showUpdateError(activity.getString(
                R.string.settings_update_failed_check, message),
                UpdateChecker.RELEASES_URL);
    }

    @Override
    public void onDownloadFailed(String message, String pageUrl) {
        dismissProgress();
        setUpdateIdle();
        showUpdateError(message, pageUrl);
    }

    private void setUpdateIdle() {
        setRowEnabled(updateRow.root, true);
        updateRow.title.setText(R.string.settings_update);
    }

    private void dismissProgress() {
        if (progressDialog != null) {
            progressDialog.dismiss();
            progressDialog = null;
        }
    }

    private boolean canInstallPackages() {
        return Build.VERSION.SDK_INT < Build.VERSION_CODES.O
                || activity.getPackageManager().canRequestPackageInstalls();
    }

    private void showInstallPermissionDialog() {
        TokenDialogs.alert(activity, null,
                activity.getString(R.string.settings_update_install_permission),
                activity.getString(R.string.settings_update_open_settings), false,
                new TokenDialogs.OnAction() {
                    @Override
                    public void onClick(TokenDialogs.DialogHandle dialog) {
                        openInstallSettings();
                    }
                },
                activity.getString(android.R.string.cancel), null, true);
    }

    private void openInstallSettings() {
        try {
            activity.startActivity(new Intent(
                    Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES,
                    Uri.parse("package:" + activity.getPackageName())));
        } catch (RuntimeException e) {
            try {
                activity.startActivity(new Intent(
                        Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES));
            } catch (RuntimeException e2) {
                Toast.makeText(activity, activity.getString(
                        R.string.settings_update_install_failed,
                        e2.getMessage()), Toast.LENGTH_LONG).show();
            }
        }
    }

    private void installApk(File apk, UpdateChecker.Release release) {
        if (!canInstallPackages()) {
            showInstallPermissionDialog();
            return;
        }
        try {
            Uri uri = FileProvider.getUriForFile(activity,
                    activity.getPackageName() + ".files", apk);
            Intent intent = new Intent(Intent.ACTION_VIEW)
                    .setDataAndType(uri, "application/vnd.android.package-archive")
                    .addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
            activity.startActivity(intent);
        } catch (RuntimeException e) {
            showUpdateError(activity.getString(
                    R.string.settings_update_install_failed, e.getMessage()),
                    release != null ? release.htmlUrl : null);
        }
    }

    private void showUpdateError(String message, final String pageUrl) {
        TokenDialogs.buttons(activity,
                activity.getString(R.string.settings_update_failed_title),
                message, null,
                activity.getString(android.R.string.ok), false, null,
                null, null,
                pageUrl != null && !pageUrl.isEmpty()
                        ? activity.getString(R.string.settings_update_open_page) : null,
                new TokenDialogs.OnAction() {
                    @Override
                    public void onClick(TokenDialogs.DialogHandle dialog) {
                        try {
                            activity.startActivity(new Intent(
                                    Intent.ACTION_VIEW, Uri.parse(pageUrl)));
                        } catch (RuntimeException e) {
                            Toast.makeText(activity,
                                    String.valueOf(e.getMessage()), Toast.LENGTH_LONG).show();
                        }
                    }
                }, true);
    }

    // ---------------------------------------------------------- view helpers

    private int dp(int value) {
        return Math.round(value * activity.getResources().getDisplayMetrics().density);
    }

    private void setRowEnabled(View row, boolean enabled) {
        row.setEnabled(enabled);
        row.setClickable(enabled);
        row.setFocusable(enabled);
        row.setAlpha(enabled ? 1f : 0.42f);
    }

    private static int withAlpha(int color, int alpha) {
        return UiStyle.withAlpha(color, alpha);
    }

    private static int contrastTextColor(int color) {
        return UiStyle.contrastTextColor(color);
    }

    private void styleAvatar(TextView avatar, String text, boolean muted) {
        GradientDrawable shape = new GradientDrawable();
        shape.setShape(GradientDrawable.OVAL);
        if (muted) {
            shape.setColor(Themes.dividerColor(activity));
            avatar.setTextColor(Themes.textSecondary(activity));
        } else {
            int accent = Themes.accentColor(activity);
            shape.setColor(withAlpha(accent, 0x20));
            avatar.setTextColor(accent);
        }
        avatar.setBackground(shape);
        avatar.setText(text);
        avatar.setTypeface("✓".equals(text) ? Typeface.DEFAULT_BOLD
                : com.ylight.app.Fonts.bold(activity));
    }

    private void stylePill(TextView view, int color, boolean filled) {
        GradientDrawable shape = new GradientDrawable();
        shape.setCornerRadius(dp(9));
        if (filled) {
            shape.setColor(color);
            view.setTextColor(contrastTextColor(color));
        } else {
            shape.setColor(Color.TRANSPARENT);
            shape.setStroke(Math.max(1, dp(1)), Themes.dividerColor(activity));
            view.setTextColor(color);
        }
        view.setBackground(shape);
        view.setGravity(android.view.Gravity.CENTER);
        view.setPadding(dp(10), dp(6), dp(10), dp(6));
        view.setMinimumWidth(0);
        view.setMinimumHeight(0);
    }
}
