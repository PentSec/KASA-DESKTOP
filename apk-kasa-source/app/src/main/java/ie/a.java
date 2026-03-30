package ie;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: compiled from: CameraCommonFeaturePersistence.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static SharedPreferences f78121a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static a f78122b;

    private a(Context context) {
        f78121a = context.getApplicationContext().getSharedPreferences("camera_common_feature_persistence", 0);
    }

    public static a d(Context context) {
        if (f78122b == null) {
            f78122b = new a(context);
        }
        return f78122b;
    }

    public boolean a(String str) {
        return f78121a.getBoolean(str, false);
    }

    public boolean b(String str) {
        return a("SD_CARD_ILLEGAL_DIALOG_SHOWN_" + str);
    }

    public boolean c(String str) {
        return a("SD_CARD_DILATANT_SUSPECT_DIALOG_SHOWN_" + str);
    }

    public void e(String str, boolean z11) {
        f78121a.edit().putBoolean(str, z11).apply();
    }

    public void f(String str, boolean z11) {
        e("SD_CARD_ILLEGAL_DIALOG_SHOWN_" + str, z11);
    }

    public void g(String str, boolean z11) {
        e("SD_CARD_DILATANT_SUSPECT_DIALOG_SHOWN_" + str, z11);
    }
}
