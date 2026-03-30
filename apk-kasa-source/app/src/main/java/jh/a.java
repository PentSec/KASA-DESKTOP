package jh;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: compiled from: AppFeatureTutorialDisplayPersistence.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f80006a = a.class.getSimpleName() + "_SHARED_PREF_NAME";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static SharedPreferences f80007b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static a f80008c;

    public a(Context context) {
        f80007b = b(context);
    }

    public static a a(Context context) {
        if (f80008c == null) {
            f80008c = new a(context);
        }
        return f80008c;
    }

    private static SharedPreferences b(Context context) {
        return context.getSharedPreferences(f80006a, 0);
    }

    public Boolean c(String str) {
        return Boolean.valueOf(f80007b.getBoolean(str, false));
    }

    public void d(String str) {
        SharedPreferences sharedPreferences = f80007b;
        if (sharedPreferences == null) {
            return;
        }
        sharedPreferences.edit().putBoolean(str, true).apply();
    }
}
