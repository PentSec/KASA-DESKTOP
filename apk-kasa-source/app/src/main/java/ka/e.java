package ka;

import com.tplink.libtpmediastatistics.SSLClient;
import java.net.NetworkInterface;
import java.util.Collections;

/* JADX INFO: compiled from: ClientListHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public class e {
    public static String a() {
        try {
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        for (NetworkInterface networkInterface : Collections.list(NetworkInterface.getNetworkInterfaces())) {
            if (networkInterface.getName().equalsIgnoreCase("wlan0")) {
                byte[] hardwareAddress = networkInterface.getHardwareAddress();
                if (hardwareAddress == null) {
                    return "";
                }
                StringBuilder sb2 = new StringBuilder();
                for (byte b11 : hardwareAddress) {
                    sb2.append(Integer.toHexString(b11 & 255) + SSLClient.COLON);
                }
                if (sb2.length() > 0) {
                    sb2.deleteCharAt(sb2.length() - 1);
                }
                return sb2.toString();
            }
            return "";
        }
        return "";
    }
}
