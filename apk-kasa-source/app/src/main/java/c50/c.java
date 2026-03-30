package c50;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: AudioProcessLog.java */
/* JADX INFO: loaded from: classes6.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f1668a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Map<String, String> f1669b = new HashMap();

    public static void a(String tag, String msg) {
        if (f1668a) {
            v70.d.c("AudioProcess-" + tag, msg);
        }
    }

    public static void b(String tag, String description, String msg) {
        String str = tag + description;
        if (TextUtils.equals(f1669b.get(str), msg)) {
            return;
        }
        f1669b.put(str, msg);
        if (f1668a) {
            v70.d.c("AudioProcess-" + tag, msg);
        }
    }

    public static void c(String tag, String description, String msg) {
        String str = tag + description;
        if (TextUtils.equals(f1669b.get(str), msg)) {
            return;
        }
        f1669b.put(str, msg);
        if (f1668a) {
            v70.d.e("AudioProcess-" + tag, msg);
        }
    }
}
