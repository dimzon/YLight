package com.ylight.app.ui;

import android.app.Activity;
import android.view.View;

import com.ylight.app.R;

/** Wires the shared back_button.xml include to finish the activity. */
public final class BackButton {
    private BackButton() {
    }

    public static void bind(final Activity activity) {
        View back = activity.findViewById(R.id.back_button);
        if (back != null) {
            back.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    activity.finish();
                }
            });
        }
    }
}
