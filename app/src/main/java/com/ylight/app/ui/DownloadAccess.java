package com.ylight.app.ui;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;

import com.ylight.app.R;
import com.ylight.app.player.PublicDownloads;

/**
 * Pinned downloads go only to the public Music/Gramophone folder. Without
 * folder access they are refused instead of being kept in a hidden internal
 * copy.
 */
public final class DownloadAccess {

    private static Runnable pending;

    private DownloadAccess() {
    }

    public static boolean granted(Activity activity) {
        return PublicDownloads.canUsePublicFolder(activity);
    }

    /**
     * Runs {@code onGranted} immediately when Music/Gramophone is accessible,
     * after the storage permission prompt on Android 8-9, or offers settings
     * when all-files access is missing on Android 11+.
     */
    public static void ensure(final Activity activity, final Runnable onGranted) {
        if (activity == null || onGranted == null) {
            return;
        }
        if (PublicDownloads.canUsePublicFolder(activity)) {
            onGranted.run();
            return;
        }
        if (Build.VERSION.SDK_INT < 29) {
            pending = onGranted;
            activity.startActivity(new Intent(activity, DownloadPermissionActivity.class));
            return;
        }
        showNoAccessDialog(activity);
    }

    static void deliverPending(boolean granted) {
        Runnable action = pending;
        pending = null;
        if (granted && action != null) {
            action.run();
        }
    }

    static void clearPending() {
        pending = null;
    }

    static void showNoAccessDialog(final Activity activity) {
        TokenDialogs.alert(activity,
                activity.getString(R.string.download_no_access_title),
                activity.getString(R.string.download_no_access_message),
                activity.getString(R.string.download_no_access_settings), false,
                new TokenDialogs.OnAction() {
                    @Override
                    public void onClick(TokenDialogs.DialogHandle dialog) {
                        openSettings(activity);
                    }
                },
                activity.getString(R.string.appearance_cancel), null, true);
    }

    public static void openSettings(Activity activity) {
        try {
            if (Build.VERSION.SDK_INT < 29) {
                activity.startActivity(new Intent(
                        Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
                        Uri.parse("package:" + activity.getPackageName())));
                return;
            }
            Intent intent = new Intent(
                    Settings.ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION,
                    Uri.parse("package:" + activity.getPackageName()));
            activity.startActivity(intent);
        } catch (Exception e) {
            try {
                if (Build.VERSION.SDK_INT < 29) {
                    activity.startActivity(new Intent(
                            Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
                            Uri.parse("package:" + activity.getPackageName())));
                } else {
                    activity.startActivity(new Intent(
                            Settings.ACTION_MANAGE_ALL_FILES_ACCESS_PERMISSION));
                }
            } catch (Exception ignored) {
            }
        }
    }
}
