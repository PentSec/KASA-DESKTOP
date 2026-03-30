package xc0;

import com.tplink.libtpmediastatistics.SSLClient;
import java.util.Locale;

/* JADX INFO: compiled from: NetworkUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class d {
    public static String a(String str) {
        return org.apache.commons.lang.e.d(str) ? "" : str.contains(SSLClient.COLON) ? str.replaceAll(SSLClient.COLON, "").toUpperCase(Locale.getDefault()) : str.contains("-") ? str.replaceAll("-", "").toUpperCase(Locale.getDefault()) : str.toUpperCase(Locale.getDefault());
    }
}
