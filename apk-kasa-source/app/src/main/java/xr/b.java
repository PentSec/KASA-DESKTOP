package xr;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Map;

/* JADX INFO: compiled from: AppRatingPersistence.java */
/* JADX INFO: loaded from: classes4.dex */
class b {
    private static SharedPreferences a(Context context) {
        return context.getSharedPreferences("app_rating_pref_file", 0);
    }

    private static SharedPreferences.Editor b(Context context) {
        return a(context).edit();
    }

    private static String c(String str) {
        return "app_rating_" + str;
    }

    @Nullable
    static <T> T d(Context context, @NonNull String str) {
        String strC = c(str);
        for (Map.Entry<String, ?> entry : a(context).getAll().entrySet()) {
            if (entry.getKey().equals(strC)) {
                return (T) entry.getValue();
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static <T> void e(Context context, @NonNull String str, T t11) {
        SharedPreferences.Editor editorB = b(context);
        String strC = c(str);
        if (t11.getClass().equals(String.class)) {
            editorB.putString(strC, (String) t11);
        } else if (t11.getClass().equals(Boolean.class)) {
            editorB.putBoolean(strC, ((Boolean) t11).booleanValue());
        } else if (t11.getClass().equals(Long.class)) {
            editorB.putLong(strC, ((Long) t11).longValue());
        } else if (t11.getClass().equals(Integer.class)) {
            editorB.putInt(strC, ((Integer) t11).intValue());
        } else {
            if (!t11.getClass().equals(Float.class)) {
                throw new IllegalArgumentException("Event value must be one of String, Boolean, Long, Integer or Float");
            }
            editorB.putLong(strC, ((Long) t11).longValue());
        }
        editorB.apply();
    }
}
