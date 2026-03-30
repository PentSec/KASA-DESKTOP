package i40;

import android.content.Context;
import com.tplink.libtpmediastatistics.SSLClient;
import java.net.NetworkInterface;
import java.util.Collections;

/* JADX INFO: compiled from: IpUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class d {
    public static String a(Context context) {
        String string;
        String str = "";
        try {
            loop0: while (true) {
                string = "";
                for (NetworkInterface networkInterface : Collections.list(NetworkInterface.getNetworkInterfaces())) {
                    try {
                        if (networkInterface.getName().equalsIgnoreCase("wlan0")) {
                            byte[] hardwareAddress = networkInterface.getHardwareAddress();
                            if (hardwareAddress == null) {
                                break;
                            }
                            StringBuilder sb2 = new StringBuilder();
                            for (byte b11 : hardwareAddress) {
                                sb2.append(String.format("%02X:", Byte.valueOf(b11)));
                            }
                            if (sb2.length() > 0) {
                                sb2.deleteCharAt(sb2.length() - 1);
                            }
                            string = sb2.toString();
                        }
                    } catch (Exception unused) {
                        str = string;
                        string = str;
                    }
                }
            }
        } catch (Exception unused2) {
        }
        return string.toUpperCase().replaceAll(SSLClient.COLON, "-");
    }
}
