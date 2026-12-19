package com.ylight.app.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ScrollView;

/** ScrollView capped at ~62% of the screen height so dialog buttons stay reachable. */
public final class MaxHeightScrollView extends ScrollView {

    private final int maxHeight;

    public MaxHeightScrollView(Context context) {
        this(context, null);
    }

    public MaxHeightScrollView(Context context, AttributeSet attrs) {
        super(context, attrs);
        maxHeight = Math.round(
                context.getResources().getDisplayMetrics().heightPixels * 0.62f);
    }

    @Override
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int mode = MeasureSpec.getMode(heightMeasureSpec);
        int size = MeasureSpec.getSize(heightMeasureSpec);
        if (mode == MeasureSpec.UNSPECIFIED || size > maxHeight) {
            heightMeasureSpec = MeasureSpec.makeMeasureSpec(maxHeight, MeasureSpec.AT_MOST);
        }
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }
}
