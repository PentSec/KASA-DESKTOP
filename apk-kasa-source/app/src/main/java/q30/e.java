package q30;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Trace;
import android.provider.Settings;
import android.text.TextUtils;
import java.security.MessageDigest;
import java.util.Locale;
import java.util.UUID;

/* JADX INFO: compiled from: UuidHelper.java */
/* JADX INFO: loaded from: classes6.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f87000a;

    private static String a(Context context) {
        try {
            return Settings.Secure.getString(context.getContentResolver(), "android_id");
        } catch (Exception unused) {
            return "";
        }
    }

    public static String b() {
        Trace.beginSection("UuidHelp.getTermUuid");
        String string = f87000a.getSharedPreferences("term_uuid_pref", 0).getString("term_uuid_new", "");
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        String strC = c(f87000a);
        if (TextUtils.isEmpty(strC)) {
            strC = UUID.randomUUID().toString();
        }
        SharedPreferences.Editor editorEdit = f87000a.getSharedPreferences("term_uuid_pref", 0).edit();
        editorEdit.putString("term_uuid_new", strC);
        editorEdit.apply();
        Trace.endSection();
        return strC;
    }

    private static String c(Context context) {
        String str = d() + a(context);
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes(), 0, str.length());
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb2 = new StringBuilder();
            for (byte b11 : bArrDigest) {
                int i11 = b11 & 255;
                if (i11 <= 15) {
                    sb2.append("0");
                }
                sb2.append(Integer.toHexString(i11));
            }
            return sb2.toString().toUpperCase(Locale.ENGLISH);
        } catch (Exception e11) {
            e11.printStackTrace();
            return str.toUpperCase(Locale.ENGLISH);
        }
    }

    private static String d() {
        return "35" + (Build.BOARD.length() % 10) + (Build.BRAND.length() % 10) + (Build.CPU_ABI.length() % 10) + (Build.DEVICE.length() % 10) + (Build.DISPLAY.length() % 10) + (Build.HOST.length() % 10) + (Build.ID.length() % 10) + (Build.MANUFACTURER.length() % 10) + (Build.MODEL.length() % 10) + (Build.PRODUCT.length() % 10) + (Build.TAGS.length() % 10) + (Build.TYPE.length() % 10) + (Build.USER.length() % 10);
    }

    public static void e(Context context) {
        f87000a = context;
    }
}
