package cn;

import android.text.TextUtils;
import com.tplink.hellotp.model.HostInfo;
import com.tplink.hellotp.shared.ReachabilityEnum;
import com.tplinkra.iot.devices.common.APInfo;
import org.json.JSONException;

/* JADX INFO: compiled from: JSONUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class l {
    public static org.json.b a(String str) {
        try {
            return new org.json.b(str);
        } catch (JSONException unused) {
            return null;
        }
    }

    public static HostInfo b(org.json.b bVar) {
        HostInfo hostInfo = new HostInfo();
        hostInfo.setIpAddress(bVar.optString("KEY_DEVICE_IP_ADDRESS", ""));
        String strOptString = bVar.optString("KEY_RE_REACHABILITY", "");
        if (!TextUtils.isEmpty(strOptString)) {
            hostInfo.setReachability(ReachabilityEnum.valueOf(strOptString));
        }
        hostInfo.setUsername(bVar.optString("KEY_RE_USERNAME", ""));
        hostInfo.setPassword(bVar.optString("KEY_RE_PASSWORD", ""));
        String strOptString2 = bVar.optString("KEY_DEVICE_BSSID_2G", "");
        String strOptString3 = bVar.optString("KEY_DEVICE_BSSID_5G", "");
        if (strOptString2 != null && strOptString2.compareToIgnoreCase("") != 0) {
            APInfo aPInfo = new APInfo();
            aPInfo.setSSID(bVar.optString("KEY_RE_SSID_2G", ""));
            aPInfo.setBSSID(strOptString2);
            aPInfo.setPassphrase(bVar.optString("KEY_RE_PASSPHRASE_2G", ""));
            hostInfo.setWireless24(aPInfo);
        }
        if (strOptString3 != null && strOptString3.compareToIgnoreCase("") != 0) {
            APInfo aPInfo2 = new APInfo();
            aPInfo2.setSSID(bVar.optString("KEY_RE_SSID_5G", ""));
            aPInfo2.setBSSID(strOptString3);
            aPInfo2.setPassphrase(bVar.optString("KEY_RE_PASSPHRASE_5G", ""));
            hostInfo.setWireless5(aPInfo2);
        }
        return hostInfo;
    }
}
