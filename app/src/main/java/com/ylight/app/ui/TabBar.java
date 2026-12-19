package com.ylight.app.ui;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.ylight.app.MainActivity;
import com.ylight.app.R;
import com.ylight.app.Themes;

/** Shared bottom tab bar used on secondary screens that navigate to MainActivity tabs. */
public final class TabBar {
    public static final int TAB_HOME = 0;
    public static final int TAB_SEARCH = 1;
    public static final int TAB_LIBRARY = 2;
    public static final int TAB_SETTINGS = 3;
    public static final int TAB_COUNT = 4;
    public static final String EXTRA_TAB = "ylight_tab";

    private static final int[] LABEL_RES = {
            R.string.tab_home,
            R.string.tab_search,
            R.string.tab_library,
            R.string.tab_settings,
    };

    private static final int[] ICON_RES = {
            R.drawable.ic_nav_home,
            R.drawable.ic_nav_search,
            R.drawable.ic_nav_library,
            R.drawable.ic_nav_settings,
    };

    public interface Listener {
        void onTabSelected(int index);
    }

    private final Activity activity;
    private final TextView[] labels = new TextView[TAB_COUNT];
    private final ImageView[] icons = new ImageView[TAB_COUNT];

    public TabBar(Activity activity, View bar, final Listener listener) {
        this.activity = activity;
        ViewGroup group = (ViewGroup) bar;
        for (int i = 0; i < TAB_COUNT; i++) {
            View root = group.getChildAt(i);
            TextView label = root.findViewById(R.id.tab_label);
            ImageView icon = root.findViewById(R.id.tab_icon);
            label.setText(activity.getString(LABEL_RES[i]));
            icon.setImageResource(ICON_RES[i]);
            labels[i] = label;
            icons[i] = icon;
            final int index = i;
            root.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (listener != null) {
                        listener.onTabSelected(index);
                    }
                }
            });
        }
        setActive(-1);
    }

    public void setActive(int index) {
        for (int i = 0; i < TAB_COUNT; i++) {
            boolean active = i == index;
            int color = active ? Themes.accentColor(activity)
                    : activity.getColor(R.color.tab_inactive);
            labels[i].setTextColor(color);
            icons[i].setColorFilter(color);
        }
    }

    /** Brings MainActivity to the front and selects the requested tab. */
    public static void openMainTab(Activity activity, int index) {
        Intent intent = new Intent(activity, MainActivity.class);
        intent.putExtra(EXTRA_TAB, index);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP
                | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        activity.startActivity(intent);
    }
}
