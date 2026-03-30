package com.tplink.iot.view.quicksetup.base.ble;

import android.app.Activity;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.content.Intent;
import android.location.LocationManager;
import androidx.core.content.ContextCompat;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplinkra.iot.authentication.AuthenticationConstants;

/* JADX INFO: compiled from: BlePrepareUtils.java */
/* JADX INFO: loaded from: classes5.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f55534a = 257;

    private static BluetoothAdapter a(Context context) {
        BluetoothManager bluetoothManager;
        if (context == null || (bluetoothManager = (BluetoothManager) context.getSystemService("bluetooth")) == null) {
            return null;
        }
        return bluetoothManager.getAdapter();
    }

    public static boolean b(Activity activity) {
        return z70.b.d() ? e(activity) && d(activity) : d(activity) && c(activity) && h(activity);
    }

    public static boolean c(Activity activity) {
        if (activity == null) {
            return false;
        }
        return g(activity);
    }

    public static boolean d(Activity activity) {
        BluetoothAdapter bluetoothAdapterA = a(activity);
        return bluetoothAdapterA != null && bluetoothAdapterA.isEnabled();
    }

    public static boolean e(Activity activity) {
        if (z70.b.d()) {
            return ContextCompat.checkSelfPermission(activity, "android.permission.BLUETOOTH_SCAN") == 0 && ContextCompat.checkSelfPermission(activity, "android.permission.BLUETOOTH_CONNECT") == 0;
        }
        return true;
    }

    public static boolean f(Activity activity) {
        if (e(activity)) {
            return d(activity);
        }
        return false;
    }

    private static boolean g(Activity activity) {
        LocationManager locationManager;
        if (activity == null || (locationManager = (LocationManager) activity.getSystemService(FirebaseAnalytics.Param.LOCATION)) == null) {
            return false;
        }
        return locationManager.isProviderEnabled("gps") || locationManager.isProviderEnabled(AuthenticationConstants.FACET_NETWORK);
    }

    public static boolean h(Activity activity) {
        return activity != null && ContextCompat.checkSelfPermission(activity, "android.permission.ACCESS_COARSE_LOCATION") == 0 && ContextCompat.checkSelfPermission(activity, "android.permission.ACCESS_FINE_LOCATION") == 0;
    }

    public static boolean i(Activity activity) {
        if (z70.b.d() && ContextCompat.checkSelfPermission(activity, "android.permission.BLUETOOTH_CONNECT") != 0) {
            return false;
        }
        activity.startActivityForResult(new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE"), f55534a);
        return true;
    }
}
