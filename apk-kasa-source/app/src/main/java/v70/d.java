package v70;

import org.json.JSONException;
import v6.g;

/* JADX INFO: compiled from: TMLog.java */
/* JADX INFO: loaded from: classes6.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f91254a = false;

    public static void a(String msg) {
        g.b(msg);
    }

    public static void b(String tag, Object object) {
        g.g(tag).b(object);
    }

    public static void c(String tag, String msg) {
        g.g(tag).b(msg);
    }

    public static void d(String msg) {
        g.c(msg, new Object[0]);
    }

    public static void e(String tag, String msg) {
        g.g(tag).g(msg, new Object[0]);
    }

    public static void f(String tag, Throwable throwable, String msg, Object... args) {
        g.g(tag).c(throwable, msg, args);
    }

    public static void g(String msg) {
        g.e(msg, new Object[0]);
    }

    public static void h(boolean debugLog) {
        f91254a = debugLog;
    }

    public static void i(String tag, String jsonContent) {
        g.g(tag).a(jsonContent);
    }

    public static void j(String tag) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        org.json.b bVar = new org.json.b();
        for (int i11 = 0; i11 < stackTrace.length; i11++) {
            try {
                bVar.put(i11 + "", stackTrace[i11].toString());
            } catch (JSONException e11) {
                d(e11.toString());
            }
        }
        i(tag, bVar.toString());
    }

    public static void k(String tag, String msg) {
        g.g(tag).j(msg, new Object[0]);
    }
}
