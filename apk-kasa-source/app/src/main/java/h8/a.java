package h8;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: compiled from: CameraTimeZonePersistence.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static SharedPreferences f77098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static a f77099b;

    private a(Context context) {
        f77098a = context.getApplicationContext().getSharedPreferences("camera_time_zone", 0);
    }

    private String a(String str, String str2) {
        return str + str2;
    }

    public static a c(Context context) {
        if (f77099b == null) {
            f77099b = new a(context);
        }
        return f77099b;
    }

    public String b(String str) {
        return f77098a.getString(a(str, "DEVICE_TIMEZONE_UTC_OFFSET"), "");
    }

    public void d(String str, String str2) {
        e(a(str, "DEVICE_TIMEZONE_UTC_OFFSET"), str2);
    }

    public void e(String str, String str2) {
        f77098a.edit().putString(str, str2).apply();
    }
}
