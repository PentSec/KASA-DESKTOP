package vv;

import android.content.Context;
import android.net.wifi.SupplicantState;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import com.tplink.libtpnetwork.robotnetwork.datamodel.ResetParams;

/* JADX INFO: compiled from: OnBoardingUtils.java */
/* JADX INFO: loaded from: classes5.dex */
public class e {
    public static boolean a(Context context) {
        WifiManager wifiManager = (WifiManager) context.getSystemService(ResetParams.WIFI);
        WifiInfo connectionInfo = wifiManager.getConnectionInfo();
        return wifiManager.getWifiState() == 3 && connectionInfo != null && connectionInfo.getSupplicantState() == SupplicantState.COMPLETED;
    }
}
