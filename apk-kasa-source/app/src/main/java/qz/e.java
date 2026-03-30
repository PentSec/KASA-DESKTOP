package qz;

import android.text.TextUtils;
import com.tplink.libtpmediastatistics.SSLClient;

/* JADX INFO: compiled from: FfsMacUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class e {
    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (str.contains("-")) {
            return str.replace("-", SSLClient.COLON);
        }
        if (str.contains(SSLClient.COLON) || str.length() != 12) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < 12; i11++) {
            sb2.append(str.charAt(i11));
            if (i11 % 2 == 1 && i11 <= 9) {
                sb2.append(SSLClient.COLON);
            }
        }
        return sb2.toString();
    }
}
