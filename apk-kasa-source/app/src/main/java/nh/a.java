package nh;

import android.content.Context;
import android.content.SharedPreferences;
import com.tplinkra.common.utils.Utils;

/* JADX INFO: compiled from: KasaCareExpiredNotificationSettingPersistence.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f83501a = a.class.getSimpleName() + "_SHARED_PREF_NAME";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static SharedPreferences f83502b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static a f83503c;

    private a(Context context) {
        f83502b = b(context);
    }

    public static a a(Context context) {
        if (f83503c == null) {
            f83503c = new a(context);
        }
        return f83503c;
    }

    private static SharedPreferences b(Context context) {
        return context.getSharedPreferences(f83501a, 0);
    }

    public Boolean c(String str) {
        if (f83502b == null) {
            return Boolean.FALSE;
        }
        String str2 = "FREE_TRAIL_" + Utils.c0(str);
        return !f83502b.contains(str2) ? Boolean.FALSE : Boolean.valueOf(f83502b.getBoolean(str2, false));
    }

    public Boolean d(String str) {
        if (f83502b == null) {
            return Boolean.FALSE;
        }
        String str2 = "PAYMENT" + Utils.c0(str);
        return !f83502b.contains(str2) ? Boolean.FALSE : Boolean.valueOf(f83502b.getBoolean(str2, false));
    }

    public Boolean e(String str) {
        if (f83502b == null) {
            return Boolean.FALSE;
        }
        String str2 = "SUBSCRIPTION_" + Utils.c0(str);
        return !f83502b.contains(str2) ? Boolean.FALSE : Boolean.valueOf(f83502b.getBoolean(str2, false));
    }

    public void f(String str) {
        if (f83502b == null) {
            return;
        }
        f83502b.edit().putBoolean("FREE_TRAIL_" + Utils.c0(str), true).apply();
    }

    public void g(String str) {
        if (f83502b == null) {
            return;
        }
        f83502b.edit().putBoolean("SUBSCRIPTION_" + Utils.c0(str), true).apply();
    }
}
