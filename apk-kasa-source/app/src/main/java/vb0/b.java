package vb0;

import java.io.UnsupportedEncodingException;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: NetworkAddressUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class b {
    public static int a(String str) {
        if (str == null || str.length() == 0) {
            return 0;
        }
        String[] strArrSplit = str.split("\\.");
        int i11 = 0;
        for (int i12 = 0; i12 < strArrSplit.length && i12 < 4; i12++) {
            int i13 = Integer.parseInt(strArrSplit[i12]);
            if (i13 > 255) {
                return 0;
            }
            i11 |= (i13 & 255) << (24 - (i12 * 8));
        }
        return i11;
    }

    public static boolean b(String str) {
        if (str != null) {
            return Pattern.compile("^([A-Za-z0-9`~!@#$\\\\%^&*()-=_+\\[\\]{};:'\"|/?.,<> ]{8,63}|[0-9a-fA-F]{8,64})$").matcher(str).matches();
        }
        return false;
    }

    public static boolean c(String str) {
        int length;
        if (str == null) {
            return false;
        }
        try {
            length = str.getBytes("UTF-8").length;
        } catch (UnsupportedEncodingException unused) {
            length = str.length();
        }
        long j11 = length;
        return j11 > 0 && j11 <= 32;
    }

    public static boolean d(String str) {
        if (str.length() == 0) {
            return false;
        }
        int i11 = (~a(str)) + 1;
        return (i11 & (i11 + (-1))) == 0;
    }
}
