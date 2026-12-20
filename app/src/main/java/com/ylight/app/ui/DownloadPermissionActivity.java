package com.ylight.app.ui;

import android.Manifest;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.pm.PackageManager;
import android.os.Bundle;

import com.ylight.app.player.PublicDownloads;

/**
 * Transparent helper that requests WRITE_EXTERNAL_STORAGE on Android 8-9,
 * where downloads are written directly into the public Music/Gramophone folder.
 */
public final class DownloadPermissionActivity extends Activity {

    private static final int REQUEST_STORAGE = 5101;
    private boolean handled;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (PublicDownloads.canUsePublicFolder(this)) {
            handled = true;
            DownloadAccess.deliverPending(true);
            finish();
            return;
        }
        requestPermissions(new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE},
                REQUEST_STORAGE);
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions,
                                           int[] grantResults) {
        if (requestCode != REQUEST_STORAGE) {
            super.onRequestPermissionsResult(requestCode, permissions, grantResults);
            return;
        }
        handled = true;
        boolean granted = grantResults.length > 0
                && grantResults[0] == PackageManager.PERMISSION_GRANTED;
        DownloadAccess.deliverPending(granted);
        if (granted) {
            finish();
            return;
        }
        TokenDialogs.DialogHandle dialog = TokenDialogs.alert(this,
                getString(com.ylight.app.R.string.download_no_access_title),
                getString(com.ylight.app.R.string.download_no_access_message),
                getString(com.ylight.app.R.string.download_no_access_settings), false,
                new TokenDialogs.OnAction() {
                    @Override
                    public void onClick(TokenDialogs.DialogHandle d) {
                        DownloadAccess.openSettings(DownloadPermissionActivity.this);
                    }
                },
                getString(com.ylight.app.R.string.appearance_cancel), null, true);
        dialog.setOnDismissListener(new DialogInterface.OnDismissListener() {
            @Override
            public void onDismiss(DialogInterface d) {
                finish();
            }
        });
    }

    @Override
    protected void onDestroy() {
        if (!handled) {
            DownloadAccess.clearPending();
        }
        super.onDestroy();
    }
}
