package g80;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.util.Log;
import com.tplink.libtpnetwork.robotnetwork.datamodel.ResetParams;

/* JADX INFO: compiled from: WifiNetworkUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f76483a = 1;

    public static void a(Context context) {
        b(context, null);
    }

    public static void b(Context context, Network network) {
        qb0.a.d("WifiNetworkUtils", "bindProcessToNetwork network =" + network);
        if (context == null) {
            return;
        }
        try {
            qb0.a.d("WifiNetworkUtils", "bindProcessToNetwork bindProcessToNetwork");
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null) {
                return;
            }
            connectivityManager.bindProcessToNetwork(network);
        } catch (Exception e11) {
            qb0.a.f("WifiNetworkUtils", Log.getStackTraceString(e11));
        }
    }

    public static int c(Context context) {
        if (context == null) {
            return f76483a;
        }
        WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService(ResetParams.WIFI);
        if (wifiManager == null || !wifiManager.isWifiEnabled()) {
            return f76483a;
        }
        WifiInfo connectionInfo = wifiManager.getConnectionInfo();
        return connectionInfo == null ? f76483a : connectionInfo.getRssi();
    }

    public static boolean d(Context context) {
        WifiManager wifiManager;
        if (context == null || (wifiManager = (WifiManager) context.getApplicationContext().getSystemService(ResetParams.WIFI)) == null || !wifiManager.isWifiEnabled()) {
            return false;
        }
        WifiInfo connectionInfo = wifiManager.getConnectionInfo();
        return !(connectionInfo == null || connectionInfo.getNetworkId() == -1) || (wb0.b.i(context) && wb0.b.h(context));
    }
}
