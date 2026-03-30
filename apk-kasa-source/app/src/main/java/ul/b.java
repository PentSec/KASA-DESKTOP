package ul;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.tplink.hellotp.util.r;

/* JADX INFO: compiled from: KasaAppPromotionDataPersistence.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f90929a = "b";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f90930b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f90931c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f90932d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Long f90933e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Long f90934f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static SharedPreferences f90935g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static b f90936h;

    static {
        String simpleName = b.class.getSimpleName();
        f90930b = simpleName + ".KEY_KASA_APP_PROMOTION_EXPIRES_ON";
        f90931c = simpleName + ".KEY_KASA_APP_PROMOTION_UPDATED_ON";
        f90932d = simpleName + ".KEY_KASA_APP_PROMOTION_LAST_VIEWED_ON";
        f90933e = 0L;
        f90934f = -1L;
    }

    private b(Context context) {
        f90935g = context.getApplicationContext().getSharedPreferences("kasa_app_promotion_pref_file", 0);
    }

    public static b b(Context context) {
        if (f90936h == null) {
            f90936h = new b(context);
        }
        return f90936h;
    }

    public void a() {
        SharedPreferences.Editor editorEdit = f90935g.edit();
        editorEdit.clear();
        editorEdit.apply();
    }

    public Long c(String str) {
        try {
            return Long.valueOf(f90935g.getLong(str, f90933e.longValue()));
        } catch (Exception e11) {
            r.b(f90929a, Log.getStackTraceString(e11));
            return f90933e;
        }
    }

    public void d(String str, Long l11) {
        if (l11 == null) {
            return;
        }
        try {
            SharedPreferences.Editor editorEdit = f90935g.edit();
            editorEdit.putLong(str, l11.longValue());
            editorEdit.apply();
        } catch (Exception e11) {
            r.b(f90929a, Log.getStackTraceString(e11));
        }
    }
}
