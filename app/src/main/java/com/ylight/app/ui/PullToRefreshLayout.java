package com.ylight.app.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;

import com.ylight.app.R;
import com.ylight.app.Themes;

/**
 * Pull-to-refresh for one scrollable child, framework-only (no AndroidX).
 *
 * At the top of the content a downward drag moves the content with
 * resistance and slides in a status line:
 * "Pull to refresh" -> "Release to refresh" -> "Refreshing…".
 * Releasing past the threshold starts the refresh; keeping the finger
 * down past the threshold for a moment does the same (hold to refresh).
 */
public final class PullToRefreshLayout extends FrameLayout {

    /** Receives the refresh request; call {@link #setRefreshing(boolean)} when done. */
    public interface OnRefreshListener {
        void onRefresh();
    }

    /** Fraction of the finger travel the content follows. */
    private static final float RESISTANCE = 0.5f;
    /** How long the pull must sit past the threshold to fire by itself. */
    private static final long HOLD_MS = 700;
    private static final long SETTLE_MS = 180;

    private final TextView indicator;
    private final int touchSlop;
    private final int triggerDistance;
    private final int maxDistance;

    private OnRefreshListener listener;
    private float downX;
    private float downY;
    private float offset;
    private boolean dragging;
    private boolean refreshing;
    private android.animation.ValueAnimator animator;

    private final Runnable holdTrigger = new Runnable() {
        @Override
        public void run() {
            if (dragging && !refreshing && offset >= triggerDistance) {
                startRefresh();
            }
        }
    };

    public PullToRefreshLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        touchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        triggerDistance = dp(64);
        maxDistance = dp(112);
        indicator = new TextView(context);
        indicator.setText(R.string.pull_to_refresh);
        indicator.setTextSize(13);
        indicator.setTextColor(Themes.textSecondary(context));
        indicator.setGravity(Gravity.CENTER);
        indicator.setPadding(0, dp(6), 0, dp(6));
        indicator.setVisibility(INVISIBLE);
        addView(indicator, new LayoutParams(LayoutParams.MATCH_PARENT,
                LayoutParams.WRAP_CONTENT, Gravity.TOP));
    }

    public void setOnRefreshListener(OnRefreshListener listener) {
        this.listener = listener;
    }

    public boolean isRefreshing() {
        return refreshing;
    }

    /** Ends (or forces) the refresh state and settles the content back. */
    public void setRefreshing(boolean value) {
        if (refreshing == value) {
            if (!value && !dragging && offset > 0f) {
                animateOffsetTo(0);
            }
            return;
        }
        refreshing = value;
        removeCallbacks(holdTrigger);
        if (value) {
            indicator.setText(R.string.refreshing);
            animateOffsetTo(triggerDistance);
        } else {
            indicator.setText(R.string.pull_to_refresh);
            animateOffsetTo(0);
        }
    }

    // -------------------------------------------------------------- touch

    @Override
    public boolean onInterceptTouchEvent(MotionEvent ev) {
        switch (ev.getActionMasked()) {
            case MotionEvent.ACTION_DOWN:
                downX = ev.getX();
                downY = ev.getY();
                dragging = false;
                break;
            case MotionEvent.ACTION_MOVE:
                if (refreshing || dragging) {
                    break;
                }
                float dy = ev.getY() - downY;
                float dx = ev.getX() - downX;
                if (dy > touchSlop && dy > Math.abs(dx) && !canChildScrollUp()) {
                    dragging = true;
                    // Start the pull from zero, not from the slop distance.
                    downY = ev.getY() - touchSlop;
                    return true;
                }
                break;
            case MotionEvent.ACTION_UP:
            case MotionEvent.ACTION_CANCEL:
                dragging = false;
                break;
        }
        return false;
    }

    @Override
    public boolean onTouchEvent(MotionEvent ev) {
        switch (ev.getActionMasked()) {
            case MotionEvent.ACTION_MOVE:
                if (dragging && !refreshing) {
                    pull(ev.getY());
                }
                return true;
            case MotionEvent.ACTION_UP:
            case MotionEvent.ACTION_CANCEL:
                if (dragging) {
                    dragging = false;
                    removeCallbacks(holdTrigger);
                    if (!refreshing) {
                        if (offset >= triggerDistance) {
                            startRefresh();
                        } else {
                            animateOffsetTo(0);
                        }
                    }
                }
                return true;
            default:
                return true;
        }
    }

    private void pull(float y) {
        setOffset(Math.max(0, Math.min(maxDistance, (y - downY) * RESISTANCE)));
        removeCallbacks(holdTrigger);
        if (offset >= triggerDistance) {
            postDelayed(holdTrigger, HOLD_MS);
        }
        if (!refreshing) {
            indicator.setText(offset >= triggerDistance
                    ? R.string.release_to_refresh : R.string.pull_to_refresh);
        }
    }

    private void startRefresh() {
        if (refreshing) {
            return;
        }
        refreshing = true;
        removeCallbacks(holdTrigger);
        indicator.setText(R.string.refreshing);
        animateOffsetTo(triggerDistance);
        if (listener != null) {
            listener.onRefresh();
        }
    }

    // ------------------------------------------------------------- layout

    /** True when the scrollable child still has content above the fold. */
    private boolean canChildScrollUp() {
        for (int i = 0; i < getChildCount(); i++) {
            View child = getChildAt(i);
            if (child != indicator) {
                return child.canScrollVertically(-1);
            }
        }
        return false;
    }

    private void setOffset(float value) {
        offset = value;
        for (int i = 0; i < getChildCount(); i++) {
            View child = getChildAt(i);
            if (child != indicator) {
                child.setTranslationY(offset);
            }
        }
        // The indicator sits right above the content edge: hidden at rest,
        // fully visible once the pull passes its own height.
        indicator.setTranslationY(offset - indicator.getHeight());
        int visibility = offset > 0f ? VISIBLE : INVISIBLE;
        if (indicator.getVisibility() != visibility) {
            indicator.setVisibility(visibility);
        }
    }

    @Override
    protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
        super.onLayout(changed, left, top, right, bottom);
        // The indicator height is only known after layout; keep it aligned
        // above the content even before the first pull.
        indicator.setTranslationY(offset - indicator.getHeight());
    }

    private void animateOffsetTo(float target) {
        if (animator != null) {
            animator.cancel();
        }
        android.animation.ValueAnimator anim =
                android.animation.ValueAnimator.ofFloat(offset, target);
        anim.setDuration(SETTLE_MS);
        anim.setInterpolator(new DecelerateInterpolator());
        anim.addUpdateListener(new android.animation.ValueAnimator.AnimatorUpdateListener() {
            @Override
            public void onAnimationUpdate(android.animation.ValueAnimator animation) {
                setOffset((Float) animation.getAnimatedValue());
            }
        });
        anim.start();
        animator = anim;
    }

    private int dp(float value) {
        return (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP,
                value, getResources().getDisplayMetrics());
    }
}
