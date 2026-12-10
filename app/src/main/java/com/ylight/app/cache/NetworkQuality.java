package com.ylight.app.cache;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;

import com.ylight.app.core.UserSettings;
import com.ylight.app.core.UserSettingsStore;

/** Picks the configured quality tier for the active network. */
public final class NetworkQuality {

    private NetworkQuality() {
    }

    public static boolean isWifi(Context context) {
        if (context == null) {
            return true;
        }
        try {
            ConnectivityManager manager = (ConnectivityManager)
                    context.getSystemService(Context.CONNECTIVITY_SERVICE);
            if (manager == null) {
                return true;
            }
            Network network = manager.getActiveNetwork();
            NetworkCapabilities capabilities = manager.getNetworkCapabilities(network);
            if (capabilities == null) {
                return true;
            }
            return capabilities.hasTransport(NetworkCapabilities.TRANSPORT_WIFI)
                    || capabilities.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET);
        } catch (RuntimeException e) {
            return true;
        }
    }

    public static boolean isCellular(Context context) {
        if (context == null) {
            return false;
        }
        try {
            ConnectivityManager manager = (ConnectivityManager)
                    context.getSystemService(Context.CONNECTIVITY_SERVICE);
            NetworkCapabilities capabilities = manager != null
                    ? manager.getNetworkCapabilities(manager.getActiveNetwork()) : null;
            return capabilities != null
                    && capabilities.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR);
        } catch (RuntimeException e) {
            return false;
        }
    }

    public static boolean isOnline(Context context) {
        if (context == null) {
            return true;
        }
        try {
            ConnectivityManager manager = (ConnectivityManager)
                    context.getSystemService(Context.CONNECTIVITY_SERVICE);
            NetworkCapabilities capabilities = manager != null
                    ? manager.getNetworkCapabilities(manager.getActiveNetwork()) : null;
            return capabilities != null
                    && capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET);
        } catch (RuntimeException e) {
            return true;
        }
    }

    /** 0 = high, 1 = medium, 2 = low. */
    public static int tier(Context context) {
        UserSettings settings = UserSettingsStore.get();
        return isWifi(context) ? settings.qualityWifi() : settings.qualityMobile();
    }
}
