package com.ylight.app.ui;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.provider.Settings;

import com.ylight.app.R;
import com.ylight.app.player.PublicDownloads;

/**
 * Pinned downloads go to the public Music/Gramophone folder. Without direct
 * folder access on Android 11+ they are refused instead of being kept in a
 * hidden internal copy.
 */
public final class DownloadAccess {

    private DownloadAccess() {
    }

    public static boolean granted() {
        return PublicDownloads.canUsePublicFolder();
    }

    /** Returns false and offers to open all-files settings when access is missing. */
    public static boolean ensure(final Activity activity) {
        if (granted()) {
            return true;
        }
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
        return false;
    }

    public static void openSettings(Activity activity) {
        try {
            Intent intent = new Intent(
                    Settings.ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION,
                    Uri.parse("package:" + activity.getPackageName()));
            activity.startActivity(intent);
        } catch (Exception e) {
            try {
                activity.startActivity(new Intent(
                        Settings.ACTION_MANAGE_ALL_FILES_ACCESS_PERMISSION));
            } catch (Exception ignored) {
            }
        }
    }
}
