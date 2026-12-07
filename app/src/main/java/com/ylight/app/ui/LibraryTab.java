package com.ylight.app.ui;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ListView;
import android.widget.TextView;

import com.ylight.app.R;
import com.ylight.app.innertube.LoginManager;
import com.ylight.app.innertube.Track;
import com.ylight.app.innertube.YtMusic;
import com.ylight.app.player.PlaybackService;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Library tab: the account's subscriptions. The TV surface returns channel
 * tiles (MSC model); tap a channel to open its videos. When the feed carries
 * videos directly, they are listed and playable right away.
 */
public final class LibraryTab {

    private final Activity activity;
    private final View view;
    private final TextView status;
    private final TrackAdapter adapter;
    private final ExecutorService io = Executors.newSingleThreadExecutor();
    private final Handler main = new Handler(Looper.getMainLooper());

    private YtMusic.SubscriptionFeed feed;
    private boolean inChannel;
    private boolean loading;
    private final List<YtMusic.ChannelItem> rowChannels = new ArrayList<YtMusic.ChannelItem>();

    public LibraryTab(Activity activity) {
        this.activity = activity;
        view = LayoutInflater.from(activity).inflate(R.layout.library_tab, null);
        status = view.findViewById(R.id.library_status);
        ListView list = view.findViewById(R.id.library_list);
        adapter = new TrackAdapter(activity);
        list.setAdapter(adapter);
        list.setOnItemClickListener(new android.widget.AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(android.widget.AdapterView<?> parent, View v,
                                    int position, long id) {
                synchronized (rowChannels) {
                    if (position < rowChannels.size()) {
                        openChannel(rowChannels.get(position));
                        return;
                    }
                }
                List<Track> snapshot = new ArrayList<Track>(adapter.tracks);
                PlaybackService.playNow(snapshot, position);
            }
        });
    }

    public View getView() {
        return view;
    }

    /** Called every time the tab becomes visible; second tap leaves a channel. */
    public void onSelected() {
        if (!LoginManager.isLoggedIn()) {
            status.setText(R.string.library_not_signed_in);
            setRows(new ArrayList<Track>(), new ArrayList<YtMusic.ChannelItem>());
            feed = null;
            inChannel = false;
            return;
        }
        if (inChannel) {
            inChannel = false;
            showFeed();
            return;
        }
        if (loading || feed != null) {
            return;
        }
        load();
    }

    private void setRows(List<Track> tracks, List<YtMusic.ChannelItem> channels) {
        synchronized (rowChannels) {
            rowChannels.clear();
            rowChannels.addAll(channels);
        }
        List<Track> display = new ArrayList<Track>();
        for (YtMusic.ChannelItem channel : channels) {
            display.add(new Track("channel:" + channel.channelId,
                    channel.title != null ? channel.title : channel.channelId,
                    null, null, channel.thumbnailUrl));
        }
        display.addAll(tracks);
        adapter.setTracks(display);
    }

    private void showFeed() {
        if (feed == null) {
            return;
        }
        status.setText(activity.getString(R.string.library_feed_count,
                feed.videos.size(), feed.channels.size()));
        setRows(feed.videos, feed.channels);
    }

    private void load() {
        loading = true;
        status.setText(R.string.library_loading);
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
                        if (error != null) {
                            status.setText(activity.getString(R.string.library_load_failed)
                                    + ": " + error.getMessage());
                            return;
                        }
                        feed = finalResult;
                        showFeed();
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
        inChannel = true;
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
                        if (error != null) {
                            status.setText(activity.getString(R.string.library_load_failed)
                                    + ": " + error.getMessage());
                            inChannel = false;
                            return;
                        }
                        status.setText(activity.getString(R.string.library_channel_videos,
                                channel.title != null ? channel.title : channel.channelId,
                                finalResult.size()));
                        setRows(finalResult, new ArrayList<YtMusic.ChannelItem>());
                    }
                });
            }
        });
    }
}
