package com.ylight.app.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import com.ylight.app.R;
import com.ylight.app.Themes;
import com.ylight.app.innertube.AccountActions;
import com.ylight.app.innertube.LoginManager;
import com.ylight.app.innertube.Track;
import com.ylight.app.innertube.YtMusic;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Artist page (KB-10): the header (name, listeners, radio) plus the content
 * shelves YTM lays out — Top songs (played as a queue) and the Albums /
 * Singles / Videos / Featured-on carousels (opened through the collection
 * screen). Loaded by the artist's browse id (UC... or MPLA...).
 */
public final class ArtistActivity extends Activity {
    @Override
    protected void attachBaseContext(Context base) {
        super.attachBaseContext(Themes.wrap(base));
    }

    private static final String EXTRA_BROWSE_ID = "browseId";
    private static final String EXTRA_TITLE = "title";

    public static Intent intent(Activity activity, String browseId, String title) {
        return new Intent(activity, ArtistActivity.class)
                .putExtra(EXTRA_BROWSE_ID, browseId)
                .putExtra(EXTRA_TITLE, title);
    }

    private final ExecutorService io = Executors.newSingleThreadExecutor();
    private final Handler main = new Handler(Looper.getMainLooper());

    private TextView titleView;
    private TextView subtitleView;
    private TextView statusView;
    private Button radioButton;
    private Button subscribeButton;
    private Button bellButton;
    private ListView list;
    private ShelfAdapter adapter;
    private MiniPlayerBar miniPlayer;
    private String browseId;
    private String radioPlaylistId;
    private String channelId;
    private String subscribeParams;
    private String unsubscribeParams;
    private boolean subscribed;
    private boolean subscribeBusy;
    private boolean bellBusy;
    private List<AccountActions.NotificationOption> notifications =
            new ArrayList<AccountActions.NotificationOption>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Themes.apply(this);
        com.ylight.app.AppWiring.applyOrientation(this);
        setContentView(R.layout.activity_artist);
        BackButton.bind(this);
        miniPlayer = new MiniPlayerBar(this, findViewById(R.id.mini_player));

        titleView = findViewById(R.id.artist_title);
        subtitleView = findViewById(R.id.artist_subtitle);
        statusView = findViewById(R.id.artist_status);
        radioButton = findViewById(R.id.artist_radio);
        subscribeButton = findViewById(R.id.artist_subscribe);
        bellButton = findViewById(R.id.artist_bell);
        list = findViewById(R.id.artist_list);

        browseId = getIntent().getStringExtra(EXTRA_BROWSE_ID);
        String title = getIntent().getStringExtra(EXTRA_TITLE);
        titleView.setText(title != null ? title : "");
        setTitle(title != null ? title : getString(R.string.app_name));

        adapter = new ShelfAdapter();
        list.setAdapter(adapter);

        radioButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startRadio();
            }
        });
        subscribeButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                toggleSubscribe();
            }
        });
        bellButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                chooseNotification();
            }
        });

        load();
    }

    @Override
    protected void onDestroy() {
        main.removeCallbacksAndMessages(null);
        io.shutdownNow();
        super.onDestroy();
    }

    private void load() {
        statusView.setText(R.string.collection_loading);
        statusView.setVisibility(View.VISIBLE);
        io.execute(new Runnable() {
            @Override
            public void run() {
                YtMusic.ArtistPage loaded = null;
                Exception failure = null;
                try {
                    loaded = YtMusic.artist(browseId);
                } catch (Exception e) {
                    failure = e;
                }
                final YtMusic.ArtistPage page = loaded;
                final Exception error = failure;
                AccountActions.ChannelSubscription subscription = null;
                if (page != null && page.channelId != null && !page.channelId.isEmpty()
                        && LoginManager.isLoggedIn()) {
                    try {
                        subscription = AccountActions.channelSubscription(page.channelId);
                    } catch (Exception ignored) {
                        // The artist page still opens; the subscribe button stays hidden.
                    }
                }
                final AccountActions.ChannelSubscription state = subscription;
                main.post(new Runnable() {
                    @Override
                    public void run() {
                        if (isFinishing() || isDestroyed()) {
                            return;
                        }
                        if (error != null || page == null) {
                            statusView.setText(R.string.library_load_failed);
                            statusView.setVisibility(View.VISIBLE);
                            return;
                        }
                        bind(page, state);
                    }
                });
            }
        });
    }

    private void bind(YtMusic.ArtistPage page,
                      AccountActions.ChannelSubscription subscription) {
        channelId = subscription != null && subscription.channelId != null
                && !subscription.channelId.isEmpty()
                ? subscription.channelId : page.channelId;
        if (subscription != null) {
            subscribed = subscription.subscribed;
            subscribeParams = subscription.subscribeParams;
            unsubscribeParams = subscription.unsubscribeParams;
            notifications = subscription.notifications != null
                    ? subscription.notifications
                    : new ArrayList<AccountActions.NotificationOption>();
            subscribeButton.setVisibility(View.VISIBLE);
        } else {
            subscribeButton.setVisibility(View.GONE);
            notifications = new ArrayList<AccountActions.NotificationOption>();
        }
        updateSubscribeButton();
        updateBellButton();
        if (page.title != null && !page.title.isEmpty()) {
            titleView.setText(page.title);
            setTitle(page.title);
        }
        if (page.subtitle != null && !page.subtitle.isEmpty()) {
            subtitleView.setText(page.subtitle);
            subtitleView.setVisibility(View.VISIBLE);
        } else {
            subtitleView.setVisibility(View.GONE);
        }
        radioPlaylistId = page.radioPlaylistId;
        radioButton.setVisibility(radioPlaylistId != null
                && !radioPlaylistId.isEmpty() ? View.VISIBLE : View.GONE);
        adapter.setShelves(page.shelves);
        if (page.shelves.isEmpty()) {
            statusView.setText(R.string.collection_empty);
            statusView.setVisibility(View.VISIBLE);
        } else {
            statusView.setVisibility(View.GONE);
        }
    }

    private void startRadio() {
        if (radioPlaylistId == null || radioPlaylistId.isEmpty()) {
            return;
        }
        Track seed = new Track(null, titleView.getText().toString(),
                subtitleView.getText().toString(), null, null);
        com.ylight.app.player.PlaybackService.requestMusicMix(this, seed, radioPlaylistId);
    }

    private void updateSubscribeButton() {
        subscribeButton.setText(subscribed
                ? R.string.action_subscribed : R.string.action_subscribe);
        subscribeButton.setEnabled(!subscribeBusy);
    }

    private void updateBellButton() {
        if (!subscribed || notifications.isEmpty()) {
            bellButton.setVisibility(View.GONE);
            return;
        }
        AccountActions.NotificationOption selected = null;
        for (AccountActions.NotificationOption option : notifications) {
            if (option.selected) {
                selected = option;
                break;
            }
        }
        if (selected == null) {
            selected = notifications.get(0);
        }
        bellButton.setText(getString(R.string.artist_bell,
                notificationLabel(selected)));
        bellButton.setEnabled(!bellBusy);
        bellButton.setVisibility(View.VISIBLE);
    }

    private String notificationLabel(AccountActions.NotificationOption option) {
        String state = option.state != null ? option.state : "";
        if (state.endsWith("_ALL")) {
            return getString(R.string.notification_all);
        }
        if (state.endsWith("_OCCASIONAL")) {
            return getString(R.string.notification_personalized);
        }
        if (state.endsWith("_OFF")) {
            return getString(R.string.notification_none);
        }
        return option.label != null ? option.label : state;
    }

    private void chooseNotification() {
        if (notifications.isEmpty() || bellBusy) {
            return;
        }
        final List<AccountActions.NotificationOption> options = notifications;
        final String[] names = new String[options.size()];
        int selectedIndex = 0;
        for (int i = 0; i < options.size(); i++) {
            names[i] = notificationLabel(options.get(i));
            if (options.get(i).selected) {
                selectedIndex = i;
            }
        }
        TokenDialogs.options(this, getString(R.string.artist_bell, "").trim(),
                names, selectedIndex, false, new TokenDialogs.OnPick() {
                    @Override
                    public void onPick(int which) {
                        if (which < 0 || which >= options.size()) {
                            return;
                        }
                        setNotification(options.get(which));
                    }
                });
    }

    private void setNotification(final AccountActions.NotificationOption option) {
        if (option == null || bellBusy) {
            return;
        }
        bellBusy = true;
        updateBellButton();
        io.execute(new Runnable() {
            @Override
            public void run() {
                boolean ok = true;
                try {
                    AccountActions.setChannelNotification(option.params);
                } catch (Exception e) {
                    ok = false;
                }
                final boolean success = ok;
                main.post(new Runnable() {
                    @Override
                    public void run() {
                        if (isFinishing() || isDestroyed()) {
                            return;
                        }
                        bellBusy = false;
                        if (success) {
                            for (AccountActions.NotificationOption current : notifications) {
                                current.selected = current == option;
                            }
                        } else {
                            Toast.makeText(ArtistActivity.this,
                                    R.string.notification_failed,
                                    Toast.LENGTH_SHORT).show();
                        }
                        updateBellButton();
                    }
                });
            }
        });
    }

    private void toggleSubscribe() {
        if (channelId == null || channelId.isEmpty() || subscribeBusy) {
            return;
        }
        final boolean target = !subscribed;
        final String params = target ? subscribeParams : unsubscribeParams;
        subscribeBusy = true;
        updateSubscribeButton();
        io.execute(new Runnable() {
            @Override
            public void run() {
                boolean ok = false;
                AccountActions.ChannelSubscription refreshed = null;
                try {
                    AccountActions.setChannelSubscribed(channelId, target, params);
                    ok = true;
                    if (target) {
                        refreshed = AccountActions.channelSubscription(channelId);
                    }
                } catch (Exception ignored) {
                    // Reported below.
                }
                final boolean success = ok;
                final AccountActions.ChannelSubscription state = refreshed;
                main.post(new Runnable() {
                    @Override
                    public void run() {
                        if (isFinishing() || isDestroyed()) {
                            return;
                        }
                        subscribeBusy = false;
                        if (success) {
                            subscribed = target;
                            if (target && state != null) {
                                subscribed = state.subscribed;
                                subscribeParams = state.subscribeParams;
                                unsubscribeParams = state.unsubscribeParams;
                                notifications = state.notifications != null
                                        ? state.notifications
                                        : new ArrayList<AccountActions.NotificationOption>();
                            } else if (!target) {
                                notifications = new ArrayList<AccountActions.NotificationOption>();
                            }
                        } else {
                            Toast.makeText(ArtistActivity.this,
                                    R.string.subscribe_failed, Toast.LENGTH_SHORT).show();
                        }
                        updateSubscribeButton();
                        updateBellButton();
                    }
                });
            }
        });
    }

    // ------------------------------------------------------------ navigation

    private void playTracks(YtMusic.RelatedShelf shelf, int startIndex) {
        if (shelf == null || shelf.tracks.isEmpty()
                || startIndex < 0 || startIndex >= shelf.tracks.size()) {
            return;
        }
        PlayPrompt.play(this, shelf.tracks.get(startIndex),
                new ArrayList<Track>(shelf.tracks), startIndex);
    }

    private void openCard(YtMusic.MixCard card) {
        if (card == null || card.browseId == null || card.browseId.isEmpty()) {
            return;
        }
        String id = card.browseId;
        if (id.startsWith("VL") || id.startsWith("RD") || id.startsWith("OLAK")) {
            startActivity(CollectionActivity.serverPlaylistIntent(this,
                    id, card.params, card.title, TabBar.TAB_LIBRARY));
        } else if (id.startsWith("MPRE")) {
            startActivity(CollectionActivity.albumIntent(this,
                    id, card.title, TabBar.TAB_LIBRARY));
        } else if (id.startsWith("UC") || id.startsWith("MPLA")) {
            // An artist card on an artist page: open that artist, not a channel feed.
            if (id.equals(browseId)) {
                return;
            }
            startActivity(intent(this, id, card.title));
        } else {
            startActivity(CollectionActivity.serverPlaylistIntent(this,
                    id, card.params, card.title, TabBar.TAB_LIBRARY));
        }
    }

    // -------------------------------------------------------------- adapter

    private static final int TYPE_HEADER = 0;
    private static final int TYPE_TRACK = 1;
    private static final int TYPE_CARDS = 2;

    private static final class Row {
        final int type;
        final YtMusic.RelatedShelf shelf;
        final int trackIndex;

        Row(int type, YtMusic.RelatedShelf shelf, int trackIndex) {
            this.type = type;
            this.shelf = shelf;
            this.trackIndex = trackIndex;
        }
    }

    private final class ShelfAdapter extends BaseAdapter {
        private final List<Row> rows = new ArrayList<Row>();

        void setShelves(List<YtMusic.RelatedShelf> loaded) {
            rows.clear();
            if (loaded != null) {
                for (YtMusic.RelatedShelf shelf : loaded) {
                    if (shelf == null || shelf.isEmpty()) {
                        continue;
                    }
                    rows.add(new Row(TYPE_HEADER, shelf, -1));
                    if (!shelf.tracks.isEmpty()) {
                        for (int i = 0; i < shelf.tracks.size(); i++) {
                            rows.add(new Row(TYPE_TRACK, shelf, i));
                        }
                    } else {
                        rows.add(new Row(TYPE_CARDS, shelf, -1));
                    }
                }
            }
            notifyDataSetChanged();
        }

        @Override
        public int getCount() {
            return rows.size();
        }

        @Override
        public int getViewTypeCount() {
            return 3;
        }

        @Override
        public int getItemViewType(int position) {
            return rows.get(position).type;
        }

        @Override
        public Object getItem(int position) {
            return rows.get(position);
        }

        @Override
        public long getItemId(int position) {
            return position;
        }

        @Override
        public boolean isEnabled(int position) {
            return rows.get(position).type != TYPE_HEADER;
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            Row row = rows.get(position);
            switch (row.type) {
                case TYPE_HEADER:
                    return headerView(row.shelf, convertView, parent);
                case TYPE_TRACK:
                    return trackView(row.shelf, row.trackIndex, convertView, parent);
                default:
                    return cardsView(row.shelf, convertView, parent);
            }
        }

        private View headerView(YtMusic.RelatedShelf shelf, View convertView, ViewGroup parent) {
            LinearLayout header = convertView instanceof LinearLayout
                    ? (LinearLayout) convertView : null;
            int count = !shelf.tracks.isEmpty() ? shelf.tracks.size() : shelf.cards.size();
            if (header == null) {
                header = SectionHeader.build(ArtistActivity.this, shelf.title,
                        String.valueOf(count), null, null);
            } else {
                SectionHeader.updateMeta(header, String.valueOf(count));
            }
            return header;
        }

        private View trackView(final YtMusic.RelatedShelf shelf, final int trackIndex,
                               View convertView, ViewGroup parent) {
            View row = convertView;
            Holder holder;
            if (row == null || row.getTag() == null) {
                row = LayoutInflater.from(ArtistActivity.this)
                        .inflate(R.layout.list_item_track, parent, false);
                holder = new Holder();
                holder.title = row.findViewById(R.id.track_title);
                holder.subtitle = row.findViewById(R.id.track_subtitle);
                holder.duration = row.findViewById(R.id.track_duration);
                row.findViewById(R.id.track_drag).setVisibility(View.GONE);
                row.findViewById(R.id.track_select).setVisibility(View.GONE);
                row.setTag(holder);
            } else {
                holder = (Holder) row.getTag();
            }
            Track track = shelf.tracks.get(trackIndex);
            holder.title.setText(track.title != null ? track.title : track.videoId);
            String subtitle = track.author != null ? track.author : "";
            holder.subtitle.setText(subtitle);
            holder.subtitle.setVisibility(subtitle.isEmpty() ? View.GONE : View.VISIBLE);
            holder.duration.setText(track.durationText != null ? track.durationText : "");
            holder.duration.setVisibility(track.durationText != null
                    && !track.durationText.isEmpty() ? View.VISIBLE : View.GONE);
            row.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    playTracks(shelf, trackIndex);
                }
            });
            row.setOnLongClickListener(new View.OnLongClickListener() {
                @Override
                public boolean onLongClick(View v) {
                    TrackActions.show(ArtistActivity.this, shelf.tracks.get(trackIndex));
                    return true;
                }
            });
            return row;
        }

        private View cardsView(final YtMusic.RelatedShelf shelf, View convertView, ViewGroup parent) {
            HorizontalScrollView scroll = new HorizontalScrollView(ArtistActivity.this);
            scroll.setHorizontalScrollBarEnabled(false);
            LinearLayout rowLayout = new LinearLayout(ArtistActivity.this);
            rowLayout.setOrientation(LinearLayout.HORIZONTAL);
            for (final YtMusic.MixCard card : shelf.cards) {
                MediaCardView cardView = new MediaCardView(ArtistActivity.this,
                        MediaCardView.shelfWidth(false), false, false);
                String glyph = card.title != null && !card.title.isEmpty()
                        ? card.title.substring(0, 1).toUpperCase() : "\u266a";
                cardView.setContent(card.title, card.subtitle, card.thumbnailUrl, glyph);
                cardView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        openCard(card);
                    }
                });
                rowLayout.addView(cardView);
            }
            scroll.addView(rowLayout);
            return scroll;
        }
    }

    private static final class Holder {
        TextView title;
        TextView subtitle;
        TextView duration;
    }
}
