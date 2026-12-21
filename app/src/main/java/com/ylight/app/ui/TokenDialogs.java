package com.ylight.app.ui;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.ylight.app.Design;
import com.ylight.app.R;
import com.ylight.app.Themes;

/**
 * Design-system dialog shell: confirmations, alerts, option lists and custom
 * forms drawn with the same token surface/typography/buttons as the
 * Appearance pickers. Replaces AlertDialog.Builder across the app.
 */
public final class TokenDialogs {

    private TokenDialogs() {
    }

    public interface OnAction {
        void onClick(DialogHandle dialog);
    }

    public interface OnPick {
        void onPick(int which);
    }

    /** Handle around the shown dialog; flip {@link #dismissOnAction} in a callback to keep it open. */
    public static final class DialogHandle {
        public final Dialog dialog;
        final TextView positive;
        final TextView negative;
        final TextView neutral;
        public boolean dismissOnAction = true;

        DialogHandle(Dialog dialog, TextView positive, TextView negative, TextView neutral) {
            this.dialog = dialog;
            this.positive = positive;
            this.negative = negative;
            this.neutral = neutral;
        }

        public boolean isShowing() {
            return dialog.isShowing();
        }

        public void dismiss() {
            dialog.dismiss();
        }

        public void setOnDismissListener(DialogInterface.OnDismissListener listener) {
            dialog.setOnDismissListener(listener);
        }
    }

    /** Title + message + Cancel/positive (danger colors positive red). */
    public static DialogHandle confirm(Activity activity, CharSequence title, CharSequence message,
                                       CharSequence positiveLabel, boolean danger,
                                       OnAction onPositive) {
        return buttons(activity, title, message, null, positiveLabel, danger, onPositive,
                activity.getString(R.string.appearance_cancel), null, null, null, true);
    }

    /** Title + message + cancelable negative/positive buttons. */
    public static DialogHandle alert(Activity activity, CharSequence title, CharSequence message,
                                     CharSequence positiveLabel, boolean danger,
                                     OnAction onPositive, CharSequence negativeLabel,
                                     OnAction onNegative, boolean cancelable) {
        return buttons(activity, title, message, null, positiveLabel, danger, onPositive,
                negativeLabel, onNegative, null, null, cancelable);
    }

    /** Title + custom view + Cancel/positive. */
    public static DialogHandle custom(Activity activity, CharSequence title, View content,
                                      CharSequence positiveLabel, boolean danger,
                                      OnAction onPositive, boolean cancelable) {
        return buttons(activity, title, null, content, positiveLabel, danger, onPositive,
                activity.getString(R.string.appearance_cancel), null, null, null, cancelable);
    }

    /**
     * Generic token dialog with optional message, custom content and any
     * combination of neutral / negative / positive buttons.
     */
    public static DialogHandle buttons(Activity activity, CharSequence title,
                                       CharSequence message, View customContent,
                                       CharSequence positiveLabel, boolean danger,
                                       OnAction onPositive, CharSequence negativeLabel,
                                       OnAction onNegative, CharSequence neutralLabel,
                                       OnAction onNeutral, boolean cancelable) {
        View content = LayoutInflater.from(activity)
                .inflate(R.layout.dialog_message, null, false);
        Dialog dialog = createDialog(activity, content);
        dialog.setCancelable(cancelable);
        dialog.setCanceledOnTouchOutside(cancelable);

        TextView titleView = content.findViewById(R.id.token_dialog_title);
        if (title == null || title.length() == 0) {
            titleView.setVisibility(View.GONE);
        } else {
            titleView.setText(title);
        }
        TextView messageView = content.findViewById(R.id.token_dialog_message);
        if (message == null || message.length() == 0) {
            messageView.setVisibility(View.GONE);
        } else {
            messageView.setText(message);
            messageView.setVisibility(View.VISIBLE);
        }
        FrameLayout host = content.findViewById(R.id.token_dialog_custom_host);
        if (customContent != null) {
            host.setVisibility(View.VISIBLE);
            if (customContent.getParent() instanceof ViewGroup) {
                ((ViewGroup) customContent.getParent()).removeView(customContent);
            }
            host.addView(customContent, new FrameLayout.LayoutParams(
                    FrameLayout.LayoutParams.MATCH_PARENT,
                    FrameLayout.LayoutParams.WRAP_CONTENT));
        }

        TextView positive = content.findViewById(R.id.token_dialog_positive);
        TextView negative = content.findViewById(R.id.token_dialog_negative);
        TextView neutral = content.findViewById(R.id.token_dialog_neutral);
        final DialogHandle handle = new DialogHandle(dialog, positive, negative, neutral);
        styleButton(handle, positive, positiveLabel,
                danger ? Themes.danger(activity) : Themes.accentColor(activity), onPositive);
        styleButton(handle, negative, negativeLabel, Themes.textSecondary(activity), onNegative);
        styleButton(handle, neutral, neutralLabel, Themes.accentColor(activity), onNeutral);

        UiStyle.tintControls(content, activity);
        presentShell(activity, dialog);
        return handle;
    }

    /**
     * Scrollable option list. {@code selectedIndex} >= 0 marks the current
     * choice with the accent; picking an option dismisses the dialog first.
     */
    public static DialogHandle options(Activity activity, CharSequence title, String[] items,
                                       int selectedIndex, boolean showCancel, final OnPick onPick) {
        return options(activity, title, items, null, selectedIndex, showCancel, onPick);
    }

    /**
     * Option list with an optional second line under each item, explaining
     * what the choice does (for modes whose names alone are not obvious).
     */
    public static DialogHandle options(Activity activity, CharSequence title, String[] items,
                                       String[] hints, int selectedIndex, boolean showCancel,
                                       final OnPick onPick) {
        View content = LayoutInflater.from(activity)
                .inflate(R.layout.dialog_message, null, false);
        final Dialog dialog = createDialog(activity, content);
        dialog.setCancelable(true);
        dialog.setCanceledOnTouchOutside(true);

        TextView titleView = content.findViewById(R.id.token_dialog_title);
        if (title == null || title.length() == 0) {
            titleView.setVisibility(View.GONE);
        } else {
            titleView.setText(title);
        }
        LinearLayout list = content.findViewById(R.id.token_dialog_list);
        list.setVisibility(View.VISIBLE);
        LayoutInflater inflater = LayoutInflater.from(activity);
        int accent = Themes.accentColor(activity);
        int soft = Design.withAlpha(accent, Themes.isNight(activity) ? 0x2E : 0x1F);
        for (int i = 0; i < items.length; i++) {
            View row = inflater.inflate(R.layout.item_choice_row, list, false);
            TextView label = row.findViewById(R.id.token_choice_title);
            label.setText(items[i]);
            TextView hint = row.findViewById(R.id.token_choice_hint);
            if (hints != null && i < hints.length
                    && hints[i] != null && hints[i].length() > 0) {
                hint.setText(hints[i]);
                hint.setVisibility(View.VISIBLE);
            }
            TextView check = row.findViewById(R.id.token_choice_check);
            check.setTypeface(Typeface.DEFAULT_BOLD);
            if (i == selectedIndex) {
                label.setTextColor(accent);
                check.setVisibility(View.VISIBLE);
                check.setTextColor(accent);
                GradientDrawable bg = new GradientDrawable();
                bg.setCornerRadius(dp(activity, 10));
                bg.setColor(soft);
                row.setBackground(bg);
            }
            final int which = i;
            row.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    dialog.dismiss();
                    if (onPick != null) {
                        onPick.onPick(which);
                    }
                }
            });
            list.addView(row);
        }

        TextView positive = content.findViewById(R.id.token_dialog_positive);
        TextView negative = content.findViewById(R.id.token_dialog_negative);
        TextView neutral = content.findViewById(R.id.token_dialog_neutral);
        final DialogHandle handle = new DialogHandle(dialog, positive, negative, neutral);
        final CharSequence cancelLabel = showCancel
                ? activity.getString(R.string.appearance_cancel) : null;
        styleButton(handle, negative, cancelLabel, Themes.textSecondary(activity), null);
        positive.setVisibility(View.GONE);
        neutral.setVisibility(View.GONE);

        UiStyle.tintControls(content, activity);
        presentShell(activity, dialog);
        return handle;
    }

    /** Styles an EditText as a token field (rounded surface field, token colors). */
    public static void styleInput(EditText input) {
        Context context = input.getContext();
        input.setBackgroundResource(R.drawable.bg_hex_field);
        int padH = dp(context, Design.SPACE_12);
        int padV = dp(context, Design.SPACE_8) + dp(context, 2);
        input.setPadding(padH, padV, padH, padV);
        input.setTextColor(Themes.textPrimary(context));
        input.setHintTextColor(Themes.textSecondary(context));
        input.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14f);
    }

    // ---------------------------------------------------------- plumbing

    private static void styleButton(final DialogHandle handle, TextView button,
                                    CharSequence label, int color, final OnAction action) {
        if (label == null || label.length() == 0) {
            button.setVisibility(View.GONE);
            return;
        }
        button.setVisibility(View.VISIBLE);
        button.setText(label);
        button.setTextColor(color);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handle.dismissOnAction = true;
                if (action != null) {
                    action.onClick(handle);
                }
                if (handle.dismissOnAction) {
                    handle.dismiss();
                }
            }
        });
    }

    /** Shared dialog creation used by AppearanceDialogs pickers too. */
    static Dialog createDialog(Activity activity, View content) {
        Dialog dialog = new Dialog(activity);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(content);
        dialog.setCanceledOnTouchOutside(true);
        return dialog;
    }

    /** Shared presentation: transparent window, dim, capped width. */
    static void presentShell(Activity activity, Dialog dialog) {
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        dialog.show();
        Window window = dialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            WindowManager.LayoutParams lp = window.getAttributes();
            lp.dimAmount = 0.45f;
            window.addFlags(WindowManager.LayoutParams.FLAG_DIM_BEHIND);
            window.setAttributes(lp);
            int width = Math.min(
                    Math.round(activity.getResources().getDisplayMetrics().widthPixels * 0.92f),
                    dp(activity, 420));
            window.setLayout(width, ViewGroup.LayoutParams.WRAP_CONTENT);
        }
    }

    private static int dp(Context context, float value) {
        return Math.round(value * context.getResources().getDisplayMetrics().density);
    }
}
