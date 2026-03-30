package i40;

import android.os.Build;
import java.util.Locale;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: SystemUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class h {
    public static String a() {
        return Build.BRAND;
    }

    public static String b() {
        return Locale.getDefault().getCountry();
    }

    public static String c() {
        return e.a(Locale.getDefault());
    }

    public static String d() {
        return Build.MODEL;
    }

    public static String e() {
        return Build.VERSION.RELEASE;
    }

    public static String f() {
        return Long.toString(System.currentTimeMillis());
    }

    public static int g() {
        int i11;
        String strGroup;
        String displayName = TimeZone.getDefault().getDisplayName(false, 0);
        boolean zContains = displayName.contains("-");
        Matcher matcher = Pattern.compile(".*(\\d{2}):(\\d{2}).*").matcher(displayName);
        if (!matcher.matches() || (strGroup = matcher.group(1)) == null) {
            i11 = 8;
        } else {
            try {
                i11 = Integer.parseInt(strGroup);
            } catch (Exception e11) {
                e11.printStackTrace();
                i11 = 8;
            }
        }
        return zContains ? -i11 : i11;
    }

    public static boolean h(String str, String str2, int i11) {
        try {
            long j11 = Long.parseLong(str2) - Long.parseLong(str);
            long j12 = j11 / 86400000;
            long j13 = j11 - (86400000 * j12);
            long j14 = (j13 - ((j13 / 3600000) * 3600000)) / 60000;
            return j12 >= ((long) i11);
        } catch (Exception e11) {
            i.b("url存储时间计算出错了\n" + e11.getMessage());
            return true;
        }
    }
}
