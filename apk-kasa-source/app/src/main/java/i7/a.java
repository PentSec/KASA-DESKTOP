package i7;

import android.util.Log;

/* JADX INFO: compiled from: AsyncInitLog.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {
    public static void a(String str, String str2, Throwable th2) {
        Log.e("AsyncInit", "[" + str + "] " + str2, th2);
    }

    public static void b(String str, String str2) {
        Log.w("AsyncInit", "[" + str + "] " + str2);
    }
}
