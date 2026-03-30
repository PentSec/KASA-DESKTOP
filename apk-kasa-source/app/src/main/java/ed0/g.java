package ed0;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: compiled from: WidgetSP.java */
/* JADX INFO: loaded from: classes6.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static String f75148a = "DeviceIdMD5s";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static SharedPreferences f75149b;

    public static String a(Context context, String str, int i11) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(str + f75148a, 0);
        f75149b = sharedPreferences;
        return sharedPreferences.getString(Integer.toString(i11), null);
    }

    public static void b(Context context, String str, int i11, String str2) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(str + f75148a, 0);
        f75149b = sharedPreferences;
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString(Integer.toString(i11), str2);
        editorEdit.apply();
    }
}
