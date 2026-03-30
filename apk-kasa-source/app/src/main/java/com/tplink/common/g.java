package com.tplink.common;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.util.Log;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libtpnetwork.robotnetwork.datamodel.ResetParams;

/* JADX INFO: compiled from: NetworkUtil.java */
/* JADX INFO: loaded from: classes3.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f10548a;

    public static String a(Context context) {
        String str = f10548a;
        if (str != null) {
            return str;
        }
        WifiInfo connectionInfo = ((WifiManager) context.getSystemService(ResetParams.WIFI)).getConnectionInfo();
        if (connectionInfo != null) {
            f10548a = connectionInfo.getMacAddress();
        }
        return f10548a;
    }

    public static String b(Context context) {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo == null) {
            return "";
        }
        if (activeNetworkInfo.getType() == 1) {
            return ResetParams.WIFI;
        }
        if (activeNetworkInfo.getType() != 0) {
            return "";
        }
        String subtypeName = activeNetworkInfo.getSubtypeName();
        switch (activeNetworkInfo.getSubtype()) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
                break;
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
                break;
            case 13:
                break;
            default:
                if (subtypeName.equalsIgnoreCase("TD-SCDMA") || subtypeName.equalsIgnoreCase("WCDMA") || subtypeName.equalsIgnoreCase("CDMA2000")) {
                }
                break;
        }
        return "";
    }

    public static String c(WifiManager wifiManager) {
        WifiInfo connectionInfo = wifiManager.getConnectionInfo();
        String ssid = (connectionInfo == null || !wifiManager.isWifiEnabled() || connectionInfo.getIpAddress() == 0) ? "" : connectionInfo.getSSID();
        Log.d("NetwrokUtil", "ssid " + ssid);
        return d(ssid);
    }

    public static String d(String str) {
        return (str.startsWith(SSLClient.DOUBLE_QUOTATION) && str.endsWith(SSLClient.DOUBLE_QUOTATION)) ? str.substring(1, str.length() - 1) : str;
    }
}
