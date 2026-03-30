package ba;

import android.content.Context;
import android.content.SharedPreferences;
import com.tplinkra.common.utils.Utils;

/* JADX INFO: compiled from: OverheatNotificationSettingPersistence.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f1107a = a.class.getSimpleName() + "_SHARED_PREF_NAME";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static SharedPreferences f1108b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static a f1109c;

    public a(Context context) {
        f1108b = b(context);
    }

    public static a a(Context context) {
        if (f1109c == null) {
            f1109c = new a(context);
        }
        return f1109c;
    }

    private static SharedPreferences b(Context context) {
        return context.getSharedPreferences(f1107a, 0);
    }

    public Boolean c(String str) {
        if (f1108b == null) {
            return Boolean.FALSE;
        }
        String strC0 = Utils.c0(str);
        return !f1108b.contains(strC0) ? Boolean.FALSE : Boolean.valueOf(f1108b.getBoolean(strC0, false));
    }

    public void d(String str) {
        if (f1108b == null) {
            return;
        }
        f1108b.edit().putBoolean(Utils.c0(str), true).apply();
    }
}
