package an;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: AppPermissionPersistence.java */
/* JADX INFO: loaded from: classes3.dex */
class d {
    @NonNull
    private static Set<String> a(Context context) {
        return b(context).getStringSet("asked_for_permission_set", new HashSet());
    }

    private static SharedPreferences b(Context context) {
        return context.getSharedPreferences("app_permission_pref_file", 0);
    }

    private static SharedPreferences.Editor c(Context context) {
        return b(context).edit();
    }

    static boolean d(Context context, String str) {
        return !a(context).contains(str);
    }

    static void e(Context context, String[] strArr) {
        SharedPreferences.Editor editorC = c(context);
        Set<String> setA = a(context);
        for (String str : strArr) {
            setA.add(str);
        }
        editorC.putStringSet("asked_for_permission_set", setA);
        editorC.apply();
    }
}
