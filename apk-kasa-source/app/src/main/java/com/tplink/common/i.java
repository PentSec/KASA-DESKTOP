package com.tplink.common;

import android.text.TextUtils;
import com.google.android.exoplayer2.PlaybackException;
import com.tplink.libtpmediastatistics.SSLClient;
import java.text.SimpleDateFormat;
import java.util.HashSet;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: StringUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f10549a = Pattern.compile("\\w+([-+.]\\w+)*@\\w+([-.]\\w+)*\\.\\w+([-.]\\w+)*");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ThreadLocal<SimpleDateFormat> f10550b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ThreadLocal<SimpleDateFormat> f10551c = new b();

    /* JADX INFO: compiled from: StringUtils.java */
    class a extends ThreadLocal<SimpleDateFormat> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        }
    }

    /* JADX INFO: compiled from: StringUtils.java */
    class b extends ThreadLocal<SimpleDateFormat> {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("yyyy-MM-dd");
        }
    }

    public static int a(String str) {
        if (str.length() < 1) {
            return 5000;
        }
        if (!(str.length() >= 1 && str.length() <= 15)) {
            return PlaybackException.ERROR_CODE_AUDIO_TRACK_INIT_FAILED;
        }
        if (Pattern.compile("[\\-0-9.]{1,15}$").matcher(str).find()) {
            return 0;
        }
        return PlaybackException.ERROR_CODE_AUDIO_TRACK_WRITE_FAILED;
    }

    public static int b(String str) {
        if (i(str) || str.length() < 1) {
            return 4000;
        }
        if (str.length() < 1 || str.length() > 32) {
            return PlaybackException.ERROR_CODE_DECODER_INIT_FAILED;
        }
        return 0;
    }

    public static int c(String str) {
        if (i(str) || str.length() < 1) {
            return 4000;
        }
        if (str.length() < 1 || str.length() > 64) {
            return PlaybackException.ERROR_CODE_DECODER_INIT_FAILED;
        }
        return 0;
    }

    public static int d(String str) {
        if (str.length() < 6) {
            return 1004;
        }
        return !(str.length() >= 6 && str.length() <= 32) ? 1002 : 0;
    }

    public static int e(String str, String str2) {
        String[] strArrSplit = str.split("\\.");
        String[] strArrSplit2 = str2.split("\\.");
        int i11 = 0;
        while (true) {
            if (i11 >= strArrSplit.length && i11 >= strArrSplit2.length) {
                return 0;
            }
            if (i11 >= strArrSplit.length || i11 >= strArrSplit2.length) {
                if (i11 < strArrSplit.length) {
                    if (Integer.parseInt(strArrSplit[i11]) != 0) {
                        return 1;
                    }
                } else if (i11 < strArrSplit2.length && Integer.parseInt(strArrSplit2[i11]) != 0) {
                    return -1;
                }
            } else {
                if (Integer.parseInt(strArrSplit[i11]) < Integer.parseInt(strArrSplit2[i11])) {
                    return -1;
                }
                if (Integer.parseInt(strArrSplit[i11]) > Integer.parseInt(strArrSplit2[i11])) {
                    return 1;
                }
            }
            i11++;
        }
    }

    public static String f(String str) {
        if (j(str)) {
            return "";
        }
        String[] strArrSplit = str.split(SSLClient.WHITE_SPACE);
        return (strArrSplit == null || strArrSplit.length <= 0) ? str : strArrSplit[0];
    }

    public static String g(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder(str);
        sb2.reverse();
        StringBuilder sb3 = new StringBuilder(sb2.toString().replaceFirst("_", "@"));
        sb3.reverse();
        return sb3.toString();
    }

    public static boolean h(String str) {
        if (str == null || str.trim().length() == 0) {
            return false;
        }
        return f10549a.matcher(str).matches();
    }

    public static boolean i(String str) {
        if (str != null && !"".equals(str)) {
            for (int i11 = 0; i11 < str.length(); i11++) {
                char cCharAt = str.charAt(i11);
                if (cCharAt != ' ' && cCharAt != '\t' && cCharAt != '\r' && cCharAt != '\n') {
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean j(String str) {
        return str == null || "".equals(str);
    }

    public static boolean k(String str) {
        for (char c11 : str.toCharArray()) {
            if (c11 < '!' || c11 > '~') {
                return true;
            }
        }
        return false;
    }

    public static boolean l(String str) {
        if (TextUtils.isEmpty(str) || str.length() < 8 || str.length() > 32) {
            return false;
        }
        HashSet hashSet = new HashSet();
        for (char c11 : str.toCharArray()) {
            if (c11 < '!' || c11 > '~') {
                return false;
            }
            if (c11 >= '0' && c11 <= '9') {
                hashSet.add("NUM");
            } else if ((c11 < 'A' || c11 > 'Z') && (c11 < 'a' || c11 > 'z')) {
                hashSet.add("SYMBOLS");
            } else {
                hashSet.add("LETTER");
            }
        }
        return hashSet.size() >= 2;
    }
}
