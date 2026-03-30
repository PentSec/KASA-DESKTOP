package com.tplink.iot.view.quicksetup.base.wifi;

import android.app.Activity;
import android.content.Intent;
import android.location.LocationManager;
import android.net.wifi.WifiManager;
import android.os.Build;
import androidx.core.content.ContextCompat;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.libtpnetwork.robotnetwork.datamodel.ResetParams;
import com.tplinkra.iot.authentication.AuthenticationConstants;

/* JADX INFO: compiled from: WiFiPrepareUtils.java */
/* JADX INFO: loaded from: classes5.dex */
public class d {
    public static boolean a(Activity activity) {
        return f(activity) && e(activity) && c(activity) && d(activity);
    }

    private static boolean b(Activity activity) {
        LocationManager locationManager;
        if (activity == null || (locationManager = (LocationManager) activity.getSystemService(FirebaseAnalytics.Param.LOCATION)) == null) {
            return false;
        }
        return locationManager.isProviderEnabled("gps") || locationManager.isProviderEnabled(AuthenticationConstants.FACET_NETWORK);
    }

    public static boolean c(Activity activity) {
        return activity != null && ContextCompat.checkSelfPermission(activity, "android.permission.ACCESS_COARSE_LOCATION") == 0 && ContextCompat.checkSelfPermission(activity, "android.permission.ACCESS_FINE_LOCATION") == 0;
    }

    public static boolean d(Activity activity) {
        if (activity == null) {
            return false;
        }
        return Build.VERSION.SDK_INT < 33 || ContextCompat.checkSelfPermission(activity, "android.permission.NEARBY_WIFI_DEVICES") == 0;
    }

    public static boolean e(Activity activity) {
        if (activity == null) {
            return false;
        }
        return b(activity);
    }

    public static boolean f(Activity activity) {
        WifiManager wifiManager;
        if (activity == null || (wifiManager = (WifiManager) activity.getApplicationContext().getSystemService(ResetParams.WIFI)) == null) {
            return false;
        }
        return wifiManager.isWifiEnabled();
    }

    public static void g(Activity activity) {
        WifiManager wifiManager;
        if (activity == null || (wifiManager = (WifiManager) activity.getApplicationContext().getSystemService(ResetParams.WIFI)) == null || wifiManager.isWifiEnabled()) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            activity.startActivityForResult(new Intent("android.settings.panel.action.WIFI"), 0);
        } else {
            wifiManager.setWifiEnabled(true);
        }
    }
}
