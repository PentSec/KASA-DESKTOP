package ie;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;

/* JADX INFO: compiled from: SmartPlugFeaturePersistence.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static SharedPreferences f78123a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static b f78124b;

    private b(Context context) {
        f78123a = context.getApplicationContext().getSharedPreferences("smart_plug_feature_persistence", 0);
    }

    public static b c(Context context) {
        if (f78124b == null) {
            f78124b = new b(context);
        }
        return f78124b;
    }

    public boolean a(String str) {
        return f78123a.getBoolean(str, false);
    }

    public boolean b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return a("updating_device_info_" + str);
    }

    public void d(String str, boolean z11) {
        f78123a.edit().putBoolean(str, z11).apply();
    }

    public void e(String str, boolean z11) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        d("updating_device_info_" + str, z11);
    }
}
