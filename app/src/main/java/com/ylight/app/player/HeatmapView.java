package com.ylight.app.player;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;

/**
 * Draws YouTube's "Most replayed" graph as a smooth filled curve along the
 * seek bar (the most replayed stretch stands taller).
 */
public final class HeatmapView extends View {

    private Heatmap heatmap;
    private int accent = Color.WHITE;
    private final Paint fill = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint stroke = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Path path = new Path();

    public HeatmapView(Context context) {
        super(context);
        init();
    }

    public HeatmapView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public HeatmapView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        init();
    }

    private void init() {
        fill.setStyle(Paint.Style.FILL);
        stroke.setStyle(Paint.Style.STROKE);
        stroke.setStrokeWidth(getResources().getDisplayMetrics().density * 1.5f);
    }

    public void setHeatmap(Heatmap value) {
        if (heatmap != value) {
            heatmap = value;
            invalidate();
        }
    }

    public Heatmap heatmap() {
        return heatmap;
    }

    public void setAccent(int color) {
        if (accent != color) {
            accent = color;
            invalidate();
        }
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Heatmap h = heatmap;
        if (h == null || h.points().length < 2) {
            return;
        }
        float width = getWidth();
        float height = getHeight();
        if (width <= 0f || height <= 0f) {
            return;
        }
        fill.setColor(Color.argb(70, Color.red(accent), Color.green(accent),
                Color.blue(accent)));
        stroke.setColor(Color.argb(200, Color.red(accent), Color.green(accent),
                Color.blue(accent)));
        int samples = Math.max(2, Math.min(240, (int) (width / 2f)));
        path.reset();
        path.moveTo(0f, height);
        for (int i = 0; i < samples; i++) {
            float t = i / (float) (samples - 1);
            path.lineTo(t * width, height - h.at(t) * height);
        }
        path.lineTo(width, height);
        path.close();
        canvas.drawPath(path, fill);
        path.reset();
        for (int i = 0; i < samples; i++) {
            float t = i / (float) (samples - 1);
            float y = height - h.at(t) * height;
            if (i == 0) {
                path.moveTo(0f, y);
            } else {
                path.lineTo(t * width, y);
            }
        }
        canvas.drawPath(path, stroke);
    }
}
