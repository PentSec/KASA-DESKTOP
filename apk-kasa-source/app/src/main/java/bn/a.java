package bn;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: HelloIOTCloudPersistence.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f1348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f1349b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static SharedPreferences f1350c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static a f1351d;

    static {
        String simpleName = a.class.getSimpleName();
        f1348a = simpleName + "_SHARE_PREF_NAME";
        f1349b = simpleName + "_KEY_TERMINAL_ID";
    }

    private a(Context context) {
        f1350c = b(context);
    }

    public static a a(Context context) {
        if (f1351d == null) {
            f1351d = new a(context);
        }
        return f1351d;
    }

    private static SharedPreferences b(Context context) {
        return context.getSharedPreferences(f1348a, 0);
    }

    @Nullable
    public String c() {
        SharedPreferences sharedPreferences = f1350c;
        if (sharedPreferences == null) {
            return null;
        }
        String str = f1349b;
        if (sharedPreferences.contains(str)) {
            return f1350c.getString(str, "");
        }
        return null;
    }

    public void d(String str) {
        SharedPreferences sharedPreferences = f1350c;
        if (sharedPreferences == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString(f1349b, str);
        editorEdit.commit();
    }
}
