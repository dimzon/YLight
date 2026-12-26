package com.ylight.app.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;

import com.ylight.app.R;
import com.ylight.app.Themes;
import com.ylight.app.innertube.Comments;
import com.ylight.app.innertube.Track;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Read-only comments screen (KB-11a): YouTube Music's Comments tab, Top or
 * Newest, replies opening inline, "Show more" pages.
 */
public final class CommentsActivity extends Activity {
    @Override
    protected void attachBaseContext(Context base) {
        super.attachBaseContext(Themes.wrap(base));
    }

    private static final String EXTRA_VIDEO_ID = "videoId";
    private static final String EXTRA_TITLE = "title";
    private static final String EXTRA_AUTHOR = "author";

    public static Intent intent(Activity activity, Track track) {
        return new Intent(activity, CommentsActivity.class)
                .putExtra(EXTRA_VIDEO_ID, track.videoId)
                .putExtra(EXTRA_TITLE, track.title)
                .putExtra(EXTRA_AUTHOR, track.author);
    }

    private final ExecutorService io = Executors.newSingleThreadExecutor();
    private final Handler main = new Handler(Looper.getMainLooper());

    private TextView titleView;
    private TextView subtitleView;
    private TextView countView;
    private TextView topView;
    private TextView newestView;
    private TextView statusView;
    private ListView list;
    private CommentsAdapter adapter;
    private String videoId;

    private Comments.Page page;
    private boolean newest;
    private final List<Comments.Node> rows = new ArrayList<Comments.Node>();
    private final Map<String, List<Comments.Node>> threads =
            new HashMap<String, List<Comments.Node>>();
    private final Set<String> open = new HashSet<String>();
    private final Set<String> pending = new HashSet<String>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Themes.apply(this);
        com.ylight.app.AppWiring.applyOrientation(this);
        setContentView(R.layout.activity_comments);
        BackButton.bind(this);
        new MiniPlayerBar(this, findViewById(R.id.mini_player));

        titleView = findViewById(R.id.comments_title);
        subtitleView = findViewById(R.id.comments_subtitle);
        countView = findViewById(R.id.comments_count);
        topView = findViewById(R.id.comments_top);
        newestView = findViewById(R.id.comments_newest);
        statusView = findViewById(R.id.comments_status);
        list = findViewById(R.id.comments_list);

        videoId = getIntent().getStringExtra(EXTRA_VIDEO_ID);
        String title = getIntent().getStringExtra(EXTRA_TITLE);
        String author = getIntent().getStringExtra(EXTRA_AUTHOR);
        titleView.setText(title != null && !title.isEmpty()
                ? title : (videoId != null ? videoId : ""));
        subtitleView.setText(author != null ? author : "");
        setTitle(R.string.action_comments);

        adapter = new CommentsAdapter();
        list.setAdapter(adapter);
        topView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                selectSort(false);
            }
        });
        newestView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                selectSort(true);
            }
        });
        updateSortTabs();
        load();
    }

    @Override
    protected void onDestroy() {
        main.removeCallbacksAndMessages(null);
        io.shutdownNow();
        super.onDestroy();
    }

    // ---------------------------------------------------------------- loading

    private void load() {
        statusView.setText(R.string.collection_loading);
        statusView.setVisibility(View.VISIBLE);
        list.setVisibility(View.GONE);
        io.execute(new Runnable() {
            @Override
            public void run() {
                Comments.Page loaded = null;
                Exception failure = null;
                try {
                    loaded = Comments.fetch(videoId);
                } catch (Exception e) {
                    failure = e;
                }
                final Comments.Page result = loaded;
                final Exception error = failure;
                main.post(new Runnable() {
                    @Override
                    public void run() {
                        if (isFinishing() || isDestroyed()) {
                            return;
                        }
                        if (error != null || result == null) {
                            statusView.setText(R.string.library_load_failed);
                            statusView.setVisibility(View.VISIBLE);
                            return;
                        }
                        page = result;
                        countView.setText(page.count != null ? page.count : "");
                        if (page.commentsOff) {
                            statusView.setText(R.string.comments_off);
                            statusView.setVisibility(View.VISIBLE);
                            return;
                        }
                        if (page.nodes.isEmpty()) {
                            statusView.setText(R.string.comments_empty);
                            statusView.setVisibility(View.VISIBLE);
                            return;
                        }
                        statusView.setVisibility(View.GONE);
                        list.setVisibility(View.VISIBLE);
                        updateSortTabs();
                        render();
                    }
                });
            }
        });
    }

    private void selectSort(final boolean wantNewest) {
        if (page == null || newest == wantNewest || !pending.add("sort")) {
            return;
        }
        final String token = wantNewest ? page.newestToken : page.topToken;
        if (token == null || token.isEmpty()) {
            pending.remove("sort");
            return;
        }
        io.execute(new Runnable() {
            @Override
            public void run() {
                Comments.Page loaded = null;
                Exception failure = null;
                try {
                    loaded = Comments.fetchPage(token);
                } catch (Exception e) {
                    failure = e;
                }
                final Comments.Page result = loaded;
                final Exception error = failure;
                main.post(new Runnable() {
                    @Override
                    public void run() {
                        pending.remove("sort");
                        if (isFinishing() || isDestroyed()) {
                            return;
                        }
                        if (error != null || result == null) {
                            return;
                        }
                        page = result;
                        newest = wantNewest;
                        open.clear();
                        threads.clear();
                        if (page.count != null && !page.count.isEmpty()) {
                            countView.setText(page.count);
                        }
                        updateSortTabs();
                        render();
                    }
                });
            }
        });
    }

    private void toggleThread(final Comments.Comment comment) {
        if (comment.repliesToken == null) {
            return;
        }
        final String id = comment.id;
        if (open.contains(id)) {
            open.remove(id);
            render();
            return;
        }
        open.add(id);
        if (threads.containsKey(id)) {
            render();
            return;
        }
        final String tag = "thread:" + id;
        if (!pending.add(tag)) {
            render();
            return;
        }
        render();
        io.execute(new Runnable() {
            @Override
            public void run() {
                List<Comments.Node> loaded = null;
                Exception failure = null;
                try {
                    loaded = Comments.fetchMore(comment.repliesToken, 1);
                } catch (Exception e) {
                    failure = e;
                }
                final List<Comments.Node> result = loaded;
                final Exception error = failure;
                main.post(new Runnable() {
                    @Override
                    public void run() {
                        pending.remove(tag);
                        if (isFinishing() || isDestroyed()) {
                            return;
                        }
                        if (error != null || result == null) {
                            open.remove(id);
                            render();
                            return;
                        }
                        threads.put(id, new ArrayList<Comments.Node>(result));
                        render();
                    }
                });
            }
        });
    }

    private void loadMore(final Comments.More more) {
        final String tag = "more:" + more.token;
        if (!pending.add(tag)) {
            return;
        }
        io.execute(new Runnable() {
            @Override
            public void run() {
                List<Comments.Node> loaded = null;
                Exception failure = null;
                try {
                    loaded = Comments.fetchMore(more.token, more.depth);
                } catch (Exception e) {
                    failure = e;
                }
                final List<Comments.Node> result = loaded;
                final Exception error = failure;
                main.post(new Runnable() {
                    @Override
                    public void run() {
                        pending.remove(tag);
                        if (isFinishing() || isDestroyed()) {
                            return;
                        }
                        if (error != null || result == null) {
                            return;
                        }
                        replaceMore(more, result);
                        render();
                    }
                });
            }
        });
    }

    private void replaceMore(Comments.More more, List<Comments.Node> fresh) {
        if (page != null && splice(page.nodes, more, fresh)) {
            return;
        }
        for (List<Comments.Node> thread : threads.values()) {
            if (splice(thread, more, fresh)) {
                return;
            }
        }
    }

    private static boolean splice(List<Comments.Node> nodes, Comments.More more,
                                  List<Comments.Node> fresh) {
        for (int i = 0; i < nodes.size(); i++) {
            Comments.Node node = nodes.get(i);
            if (!node.isComment() && node.more != null
                    && (node.more == more || more.token.equals(node.more.token))) {
                nodes.remove(i);
                nodes.addAll(i, fresh);
                return true;
            }
        }
        return false;
    }

    // ---------------------------------------------------------------- render

    private void updateSortTabs() {
        int accent = Themes.accentColor(this);
        int dim = Themes.textSecondary(this);
        boolean hasTop = page != null && page.topToken != null;
        boolean hasNewest = page != null && page.newestToken != null;
        topView.setTextColor(!newest ? accent : dim);
        newestView.setTextColor(newest ? accent : dim);
        topView.setTypeface(Typeface.DEFAULT, !newest ? Typeface.BOLD : Typeface.NORMAL);
        newestView.setTypeface(Typeface.DEFAULT, newest ? Typeface.BOLD : Typeface.NORMAL);
        topView.setVisibility(hasTop || page == null ? View.VISIBLE : View.GONE);
        newestView.setVisibility(hasNewest || page == null ? View.VISIBLE : View.GONE);
    }

    private void render() {
        rows.clear();
        if (page != null) {
            appendNodes(page.nodes);
        }
        adapter.notifyDataSetChanged();
    }

    private void appendNodes(List<Comments.Node> nodes) {
        for (Comments.Node node : nodes) {
            rows.add(node);
            if (node.isComment() && node.comment.repliesToken != null
                    && open.contains(node.comment.id)) {
                List<Comments.Node> replies = threads.get(node.comment.id);
                if (replies != null) {
                    rows.addAll(replies);
                }
            }
        }
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }

    private View commentView(final Comments.Node node) {
        Comments.Comment c = node.comment;
        int accent = Themes.accentColor(this);
        int primary = Themes.textPrimary(this);
        int secondary = Themes.textSecondary(this);

        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        int start = 12 + Math.min(3, node.depth) * 18;
        box.setPadding(dp(start), dp(6), dp(12), dp(6));

        LinearLayout head = new LinearLayout(this);
        head.setOrientation(LinearLayout.HORIZONTAL);
        head.setGravity(android.view.Gravity.CENTER_VERTICAL);
        TextView author = new TextView(this);
        author.setText(c.author);
        author.setTextSize(13);
        author.setTypeface(Typeface.DEFAULT_BOLD);
        author.setTextColor(c.creator ? accent : primary);
        author.setSingleLine(true);
        author.setEllipsize(android.text.TextUtils.TruncateAt.END);
        head.addView(author, new LinearLayout.LayoutParams(
                0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f));
        TextView time = new TextView(this);
        time.setText(c.published);
        time.setTextSize(12);
        time.setTextColor(secondary);
        time.setPadding(dp(8), 0, 0, 0);
        head.addView(time);
        box.addView(head);

        TextView text = new TextView(this);
        text.setText(c.text);
        text.setTextSize(14);
        text.setTextColor(primary);
        text.setLineSpacing(0f, 1.1f);
        text.setPadding(0, dp(2), 0, dp(2));
        box.addView(text);

        LinearLayout foot = new LinearLayout(this);
        foot.setOrientation(LinearLayout.HORIZONTAL);
        foot.setGravity(android.view.Gravity.CENTER_VERTICAL);
        if (c.likes != null && !c.likes.isEmpty()) {
            TextView likes = new TextView(this);
            likes.setText(getString(R.string.comments_likes, c.likes));
            likes.setTextSize(12);
            likes.setTextColor(c.hearted ? accent : secondary);
            likes.setPadding(0, 0, dp(12), 0);
            foot.addView(likes);
        }
        if (c.repliesToken != null) {
            boolean expanded = open.contains(c.id);
            TextView replies = new TextView(this);
            replies.setText((expanded ? "\u25be " : "\u25b8 ")
                    + getString(R.string.comments_replies_count, c.replies));
            replies.setTextSize(12);
            replies.setTextColor(accent);
            replies.setPadding(0, dp(2), dp(8), dp(2));
            foot.addView(replies);
        }
        box.addView(foot);

        if (c.repliesToken != null) {
            box.setClickable(true);
            box.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    toggleThread(c);
                }
            });
        }
        return box;
    }

    private View moreView(final Comments.Node node) {
        TextView view = new TextView(this);
        String label = node.more.label;
        if (label == null || label.isEmpty()) {
            label = getString(node.more.depth == 0
                    ? R.string.comments_more : R.string.comments_more_replies);
        }
        view.setText(label);
        view.setTextSize(13);
        view.setTextColor(Themes.accentColor(this));
        int start = 12 + Math.min(3, node.more.depth) * 18;
        view.setPadding(dp(start), dp(10), dp(12), dp(10));
        view.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                loadMore(node.more);
            }
        });
        return view;
    }

    private final class CommentsAdapter extends BaseAdapter {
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
            Comments.Node node = rows.get(position);
            if (node.isComment()) {
                return commentView(node);
            }
            return moreView(node);
        }
    }
}
