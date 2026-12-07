package com.ylight.app.ui;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ListView;
import android.widget.TextView;

import com.ylight.app.AppWiring;
import com.ylight.app.R;
import com.ylight.app.innertube.LoginManager;
import com.ylight.app.innertube.Track;
import com.ylight.app.innertube.YtMusic;
import com.ylight.app.library.LibraryRepository;
import com.ylight.app.player.PlaybackService;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Library tab: local sections (Downloads, Liked, Recently played) followed by
 * the account subscriptions feed. Section headers are rows with an empty id;
 * a track row click plays its whole section, a channel row opens its feed.
 */
public final class LibraryTab {

    private final Activity activity;
    private final View view;
    private final TextView status;
    private final TrackAdapter adapter;
    private final ExecutorService io = Executors.newSingleThreadExecutor();
    private final Handler main = new Handler(Looper.getMainLooper());

    private YtMusic.SubscriptionFeed feed;
    private boolean loading;
    private final List<YtMusic.ChannelItem> rowChannels = new ArrayList<YtMusic.ChannelItem>();

    public LibraryTab(Activity activity) {
        this.activity = activity;
        view = LayoutInflater.from(activity).inflate(R.layout.library_tab, null);
        status = view.findViewById(R.id.library_status);
        ListView list = view.findViewById(R.id.library_list);
        adapter = new TrackAdapter(activity);
        list.setAdapter(adapter);
        adapter.setOnTrackLongClick(new TrackAdapter.OnTrackLongClick() {
            @Override
            public void onLongClick(Track track) {
                TrackActions.show(activity, track);
            }
        });
        list.setOnItemClickListener(new android.widget.AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(android.widget.AdapterView<?> parent, View v,
                                    int position, long id) {
                handleClick(position);
            }
        });
    }

    public View getView() {
        return view;
    }

    public void onSelected() {
        if (LoginManager.isLoggedIn() && feed == null && !loading) {
            loadSubscriptions();
        }
        rebuild();
    }

    // ---------------------------------------------------------------- rows

    private void rebuild() {
        LibraryRepository repository = AppWiring.library();
        List<Track> rows = new ArrayList<Track>();
        rowChannels.clear();

        if (repository != null) {
            addGroup(rows, activity.getString(R.string.library_downloads),
                    toTracks(repository.downloaded()));
            addGroup(rows, activity.getString(R.string.library_liked),
                    toTracks(repository.liked()));
            addGroup(rows, activity.getString(R.string.library_history),
                    toTracks(repository.history()));
        }
        if (feed != null && (!feed.channels.isEmpty() || !feed.videos.isEmpty())) {
            rows.add(header(activity.getString(R.string.tab_library) + " · "
                    + activity.getString(R.string.library_subscriptions_count,
                    feed.videos.size())));
            for (YtMusic.ChannelItem channel : feed.channels) {
                rowChannels.add(channel);
                rows.add(new Track("channel:" + channel.channelId,
                        channel.title != null ? channel.title : channel.channelId,
                        null, null, channel.thumbnailUrl));
            }
            rows.addAll(feed.videos);
        }

        adapter.setTracks(rows);
        if (rows.isEmpty()) {
            status.setText(R.string.library_empty);
        } else if (!LoginManager.isLoggedIn()) {
            status.setText(R.string.library_not_signed_in);
        } else {
            status.setText(activity.getString(R.string.library_feed_count,
                    feed != null ? feed.videos.size() : 0,
                    feed != null ? feed.channels.size() : 0));
        }
    }

    private void addGroup(List<Track> rows, String title, List<Track> tracks) {
        if (tracks.isEmpty()) {
            return;
        }
        rows.add(header(title));
        rows.addAll(tracks);
    }

    private static Track header(String title) {
        return new Track("", title, null, null, null);
    }

    private static List<Track> toTracks(List<LibraryRepository.Item> items) {
        List<Track> tracks = new ArrayList<Track>();
        for (LibraryRepository.Item item : items) {
            if (item.filePath != null && !new File(item.filePath).exists()) {
                continue; // stale index entry
            }
            tracks.add(new Track(item.videoId, item.title, item.author,
                    item.durationText, item.thumbnailUrl));
        }
        return tracks;
    }

    private void handleClick(int position) {
        if (position < 0 || position >= adapter.tracks.size()) {
            return;
        }
        Track row = adapter.tracks.get(position);
        if (row.videoId == null || row.videoId.isEmpty()) {
            return; // header
        }
        if (row.videoId.startsWith("channel:")) {
            synchronized (rowChannels) {
                for (YtMusic.ChannelItem channel : rowChannels) {
                    if (row.videoId.equals("channel:" + channel.channelId)) {
                        openChannel(channel);
                        return;
                    }
                }
            }
            return;
        }
        // Play the whole section this row belongs to.
        int start = position;
        while (start > 0 && !adapter.tracks.get(start - 1).videoId.isEmpty()) {
            start--;
        }
        int end = position;
        while (end + 1 < adapter.tracks.size()
                && !adapter.tracks.get(end + 1).videoId.isEmpty()
                && !adapter.tracks.get(end + 1).videoId.startsWith("channel:")) {
            end++;
        }
        List<Track> group = new ArrayList<Track>();
        int playIndex = 0;
        for (int i = start; i <= end; i++) {
            Track track = adapter.tracks.get(i);
            if (!track.videoId.isEmpty() && !track.videoId.startsWith("channel:")) {
                if (i == position) {
                    playIndex = group.size();
                }
                group.add(track);
            }
        }
        if (!group.isEmpty()) {
            PlaybackService.playNow(group, playIndex);
        }
    }

    // -------------------------------------------------------- subscriptions

    private void loadSubscriptions() {
        loading = true;
        io.execute(new Runnable() {
            @Override
            public void run() {
                YtMusic.SubscriptionFeed result = null;
                Exception failure = null;
                try {
                    result = YtMusic.subscriptionsFeed();
                } catch (Exception e) {
                    failure = e;
                }
                final YtMusic.SubscriptionFeed finalResult = result;
                final Exception error = failure;
                main.post(new Runnable() {
                    @Override
                    public void run() {
                        loading = false;
                        if (error == null) {
                            feed = finalResult;
                        }
                        rebuild();
                    }
                });
            }
        });
    }

    private void openChannel(final YtMusic.ChannelItem channel) {
        if (loading) {
            return;
        }
        loading = true;
        status.setText(activity.getString(R.string.library_channel_loading,
                channel.title != null ? channel.title : channel.channelId));
        io.execute(new Runnable() {
            @Override
            public void run() {
                List<Track> result = null;
                Exception failure = null;
                try {
                    result = YtMusic.channelVideos(channel.channelId, channel.params);
                } catch (Exception e) {
                    failure = e;
                }
                final List<Track> finalResult = result;
                final Exception error = failure;
                main.post(new Runnable() {
                    @Override
                    public void run() {
                        loading = false;
                        if (error != null || finalResult == null) {
                            status.setText(activity.getString(R.string.library_load_failed)
                                    + ": " + (error != null ? error.getMessage() : ""));
                            return;
                        }
                        adapter.setTracks(finalResult);
                        rowChannels.clear();
                        status.setText(activity.getString(R.string.library_channel_videos,
                                channel.title != null ? channel.title : channel.channelId,
                                finalResult.size()));
                    }
                });
            }
        });
    }
}
