package com.ylight.app.ui;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.ylight.app.Design;
import com.ylight.app.Fonts;
import com.ylight.app.R;
import com.ylight.app.Themes;

import java.util.List;

/**
 * Shared contextual action bar for multi-select lists: selected count,
 * select-all/clear toggle, close button and a horizontally scrollable row
 * of batch action pills. Screens own the selection state in their adapters.
 */
public final class SelectionBar extends LinearLayout {

    public static final class Action {
        public final int id;
        public final CharSequence label;
        public final boolean danger;

        public Action(int id, CharSequence label) {
            this(id, label, false);
        }

        public Action(int id, CharSequence label, boolean danger) {
            this.id = id;
            this.label = label;
            this.danger = danger;
        }
    }

    public interface Listener {
        void onSelectionClose();

        void onSelectionSelectAll();

        void onSelectionAction(int actionId);
    }

    private final TextView countView;
    private final TextView selectAllView;
    private final LinearLayout actionsView;
    private Listener listener;

    public SelectionBar(Context context) {
        this(context, null);
    }

    public SelectionBar(Context context, AttributeSet attrs) {
        super(context, attrs);
        setOrientation(VERTICAL);
        setBackgroundColor(Themes.elevatedBg(context));
        int padH = dp(context, 12f);
        int padV = dp(context, 4f);
        setPadding(padH, padV, padH, padV);
        setVisibility(GONE);
        LayoutInflater.from(context).inflate(R.layout.selection_bar, this, true);
        countView = findViewById(R.id.selection_count);
        selectAllView = findViewById(R.id.selection_select_all);
        actionsView = findViewById(R.id.selection_actions);
        ImageView close = findViewById(R.id.selection_close);
        close.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View v) {
                if (listener != null) {
                    listener.onSelectionClose();
                }
            }
        });
        selectAllView.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View v) {
                if (listener != null) {
                    listener.onSelectionSelectAll();
                }
            }
        });
    }

    public void render(int selectedCount, int selectableCount, boolean allSelected,
                       List<Action> actions, Listener listener) {
        this.listener = listener;
        if (selectedCount <= 0) {
            setVisibility(GONE);
            return;
        }
        setVisibility(VISIBLE);
        countView.setText(getContext().getString(R.string.selection_count, selectedCount));
        selectAllView.setText(allSelected
                ? R.string.selection_clear : R.string.selection_select_all);
        selectAllView.setVisibility(selectableCount > 0 ? VISIBLE : GONE);
        actionsView.removeAllViews();
        if (actions != null) {
            for (final Action action : actions) {
                actionsView.addView(buildActionButton(action));
            }
        }
    }

    private TextView buildActionButton(final Action action) {
        Context context = getContext();
        TextView button = new TextView(context);
        button.setText(action.label);
        button.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12.5f);
        button.setTypeface(Fonts.bold(context));
        button.setSingleLine(true);
        int color = action.danger ? Themes.danger(context) : Themes.accentColor(context);
        button.setTextColor(color);
        GradientDrawable bg = new GradientDrawable();
        bg.setCornerRadius(dp(context, 999f));
        bg.setColor(Design.withAlpha(color, 0x22));
        button.setBackground(bg);
        int padH = dp(context, 12f);
        int padV = dp(context, 7f);
        button.setPadding(padH, padV, padH, padV);
        LayoutParams lp = new LayoutParams(
                LayoutParams.WRAP_CONTENT, LayoutParams.WRAP_CONTENT);
        lp.rightMargin = dp(context, 8f);
        button.setLayoutParams(lp);
        button.setClickable(true);
        button.setFocusable(true);
        button.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View v) {
                if (listener != null) {
                    listener.onSelectionAction(action.id);
                }
            }
        });
        return button;
    }

    private static int dp(Context context, float value) {
        return Math.round(value * context.getResources().getDisplayMetrics().density);
    }
}
