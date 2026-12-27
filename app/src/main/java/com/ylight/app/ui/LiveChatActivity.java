package com.ylight.app.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;

import com.ylight.app.R;
import com.ylight.app.Themes;
import com.ylight.app.innertube.LiveChat;
import com.ylight.app.innertube.Track;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Read-only live chat of a live stream: the web watch page gives the first
 * continuation, then live_chat/get_live_chat is polled with its wait time.
 */
public final class LiveChatActivity extends Activity {
    @Override
    protected void attachBaseContext(Context base) {
        super.attachBaseContext(Themes.wrap(base));
    }

    private static final String EXTRA_VIDEO_ID = "videoId";
    private static final String EXTRA_TITLE = "title";
    private static final String EXTRA_AUTHOR = "author";
    private static final int MIN_POLL_MS = 8000;
    private static final int MAX_ROWS = 250;

    public static Intent intent(Activity activity, Track track) {
        return new Intent(activity, LiveChatActivity.class)
                .putExtra(EXTRA_VIDEO_ID, track.videoId)
                .putExtra(EXTRA_TITLE, track.title)
                .putExtra(EXTRA_AUTHOR, track.author);
    }

    private final ExecutorService io = Executors.newSingleThreadExecutor();
    private final Handler main = new Handler(Looper.getMainLooper());

    private TextView titleView;
    private TextView subtitleView;
    private TextView statusView;
    private ListView list;
    private ChatAdapter adapter;
    private String videoId;
    private String continuation;
    private boolean polling;
    private boolean started;

    private final Runnable pollRunnable = new Runnable() {
        @Override
        public void run() {
            pollOnce();
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Themes.apply(this);
        com.ylight.app.AppWiring.applyOrientation(this);
        setContentView(R.layout.activity_live_chat);
        BackButton.bind(this);
        new MiniPlayerBar(this, findViewById(R.id.mini_player));

        titleView = findViewById(R.id.live_chat_title);
        subtitleView = findViewById(R.id.live_chat_subtitle);
        statusView = findViewById(R.id.live_chat_status);
        list = findViewById(R.id.live_chat_list);

        videoId = getIntent().getStringExtra(EXTRA_VIDEO_ID);
        String title = getIntent().getStringExtra(EXTRA_TITLE);
        String author = getIntent().getStringExtra(EXTRA_AUTHOR);
        titleView.setText(title != null && !title.isEmpty()
                ? title : (videoId != null ? videoId : ""));
        subtitleView.setText(author != null ? author : "");
        setTitle(R.string.action_live_chat);

        adapter = new ChatAdapter();
        list.setAdapter(adapter);
        loadFirst();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (started && continuation != null && !polling) {
            schedulePoll(MIN_POLL_MS);
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        main.removeCallbacks(pollRunnable);
    }

    @Override
    protected void onDestroy() {
        main.removeCallbacksAndMessages(null);
        io.shutdownNow();
        super.onDestroy();
    }

    private void showStatus(int resId) {
        statusView.setText(resId);
        statusView.setVisibility(View.VISIBLE);
        list.setVisibility(View.GONE);
    }

    private void loadFirst() {
        showStatus(R.string.collection_loading);
        io.execute(new Runnable() {
            @Override
            public void run() {
                String token = null;
                LiveChat.Page page = null;
                Exception failure = null;
                try {
                    token = LiveChat.firstContinuation(videoId);
                    if (token != null) {
                        page = LiveChat.fetch(token);
                    }
                } catch (Exception e) {
                    failure = e;
                }
                final String tokenResult = token;
                final LiveChat.Page pageResult = page;
                final Exception error = failure;
                main.post(new Runnable() {
                    @Override
                    public void run() {
                        if (isFinishing() || isDestroyed()) {
                            return;
                        }
                        started = true;
                        if (error != null) {
                            showStatus(R.string.live_chat_failed);
                            return;
                        }
                        if (tokenResult == null) {
                            showStatus(R.string.live_chat_unavailable);
                            return;
                        }
                        if (pageResult == null) {
                            showStatus(R.string.live_chat_failed);
                            return;
                        }
                        applyPage(pageResult);
                        continuation = pageResult.continuation;
                        if (adapter.getCount() == 0) {
                            showStatus(R.string.live_chat_empty);
                        } else {
                            statusView.setVisibility(View.GONE);
                            list.setVisibility(View.VISIBLE);
                        }
                        if (continuation != null) {
                            schedulePoll(delayFor(pageResult));
                        }
                    }
                });
            }
        });
    }

    private void pollOnce() {
        if (polling || continuation == null || isFinishing() || isDestroyed()) {
            return;
        }
        polling = true;
        final String token = continuation;
        io.execute(new Runnable() {
            @Override
            public void run() {
                LiveChat.Page page = null;
                Exception failure = null;
                try {
                    page = LiveChat.fetch(token);
                } catch (Exception e) {
                    failure = e;
                }
                final LiveChat.Page pageResult = page;
                final Exception error = failure;
                main.post(new Runnable() {
                    @Override
                    public void run() {
                        polling = false;
                        if (isFinishing() || isDestroyed()) {
                            return;
                        }
                        if (error != null || pageResult == null) {
                            schedulePoll(15000);
                            return;
                        }
                        int before = adapter.getCount();
                        applyPage(pageResult);
                        continuation = pageResult.continuation;
                        if (adapter.getCount() > 0) {
                            statusView.setVisibility(View.GONE);
                            list.setVisibility(View.VISIBLE);
                        } else if (before == 0) {
                            showStatus(R.string.live_chat_empty);
                        }
                        if (continuation != null) {
                            schedulePoll(delayFor(pageResult));
                        }
                    }
                });
            }
        });
    }

    private static long delayFor(LiveChat.Page page) {
        return page.timeoutMs > 0
                ? Math.max(MIN_POLL_MS, page.timeoutMs)
                : MIN_POLL_MS;
    }

    private void schedulePoll(long delayMs) {
        main.removeCallbacks(pollRunnable);
        main.postDelayed(pollRunnable, delayMs);
    }

    private void applyPage(LiveChat.Page page) {
        boolean atBottom = adapter.getCount() == 0
                || list.getLastVisiblePosition() >= adapter.getCount() - 2;
        for (String id : page.removed) {
            adapter.removeById(id);
        }
        for (LiveChat.ChatMessage message : page.messages) {
            adapter.add(message);
        }
        adapter.trim(MAX_ROWS);
        adapter.notifyDataSetChanged();
        if (atBottom && adapter.getCount() > 0) {
            list.setSelection(adapter.getCount() - 1);
        }
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }

    private final class ChatAdapter extends BaseAdapter {
        private final List<LiveChat.ChatMessage> rows =
                new ArrayList<LiveChat.ChatMessage>();

        void add(LiveChat.ChatMessage message) {
            rows.add(message);
        }

        void trim(int max) {
            while (rows.size() > max) {
                rows.remove(0);
            }
        }

        void removeById(String id) {
            for (int i = rows.size() - 1; i >= 0; i--) {
                if (id.equals(rows.get(i).id)) {
                    rows.remove(i);
                }
            }
        }

        @Override
        public int getCount() {
            return rows.size();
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
        public View getView(int position, View convertView, ViewGroup parent) {
            LiveChat.ChatMessage message = rows.get(position);
            int accent = Themes.accentColor(LiveChatActivity.this);
            int primary = Themes.textPrimary(LiveChatActivity.this);
            int secondary = Themes.textSecondary(LiveChatActivity.this);

            LinearLayout box = new LinearLayout(LiveChatActivity.this);
            box.setOrientation(LinearLayout.VERTICAL);
            box.setPadding(dp(12), dp(4), dp(12), dp(4));

            if (message.kind == LiveChat.Kind.PAID && !message.amount.isEmpty()) {
                TextView badge = new TextView(LiveChatActivity.this);
                badge.setText(message.amount);
                badge.setTextSize(12);
                badge.setTypeface(Typeface.DEFAULT_BOLD);
                badge.setTextColor(accent);
                box.addView(badge);
            } else if (message.kind == LiveChat.Kind.MEMBERSHIP
                    && !message.header.isEmpty()) {
                TextView header = new TextView(LiveChatActivity.this);
                header.setText(message.header);
                header.setTextSize(12);
                header.setTypeface(Typeface.DEFAULT_BOLD);
                header.setTextColor(accent);
                box.addView(header);
            }

            String bodyText = message.text;
            if (bodyText.isEmpty() && message.kind != LiveChat.Kind.MEMBERSHIP) {
                bodyText = message.author;
            }
            SpannableStringBuilder span = new SpannableStringBuilder();
            if (!message.author.isEmpty() && !message.text.isEmpty()) {
                int start = span.length();
                span.append(message.author);
                span.setSpan(new StyleSpan(Typeface.BOLD), start, span.length(),
                        Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
                int authorColor = message.role == LiveChat.Role.OWNER
                        || message.role == LiveChat.Role.MODERATOR
                        ? accent : secondary;
                span.setSpan(new ForegroundColorSpan(authorColor), start,
                        span.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
                span.append(": ");
            }
            span.append(bodyText);
            TextView text = new TextView(LiveChatActivity.this);
            text.setText(span);
            text.setTextSize(14);
            text.setTextColor(primary);
            text.setLineSpacing(0f, 1.05f);
            box.addView(text);
            return box;
        }
    }
}
