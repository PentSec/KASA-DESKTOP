package qb0;

import android.content.Context;
import android.util.Pair;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import rb0.s;
import v6.d;
import v6.g;

/* JADX INFO: compiled from: TLog.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f87072a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f87073b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f87074c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static boolean f87075d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Map<String, Pair<Boolean, String>> f87076e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final ConcurrentHashMap<String, String> f87077f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static d f87078g;

    static {
        ConcurrentHashMap<String, String> concurrentHashMap = new ConcurrentHashMap<>();
        f87077f = concurrentHashMap;
        concurrentHashMap.put("tiny_log_block_buffer_size", "2048000");
    }

    public static void a(Object obj) {
        s.a().b(obj);
    }

    public static void b(String str) {
        s.a().n(str);
    }

    public static void c(String str, Object obj) {
        s.a().p(str, obj);
    }

    public static void d(String str, String str2) {
        s.a().f(str, str2);
    }

    public static void e(String str) {
        s.a().m(str);
    }

    public static void f(String str, String str2) {
        s.a().d(str, str2);
    }

    public static void g(String str, Throwable th2, String str2, Object... objArr) {
        s.a().o(str, th2, str2, objArr);
    }

    public static void h(Throwable th2, String str, Object... objArr) {
        s.a().c(th2, str, objArr);
    }

    public static String i(String str) {
        return f87077f.get(str);
    }

    public static void j(String str) {
        s.a().g(str);
    }

    public static void k(String str, String str2) {
        s.a().h(str, str2);
    }

    public static void l(Context context, String str, boolean z11, boolean z12, boolean z13, boolean z14, d dVar) {
        f87072a = z11;
        f87073b = z12;
        f87074c = z13;
        f87075d = z14;
        f87078g = dVar;
        if (z11) {
            g.a(new v6.a());
        }
        if (z12) {
            g.a(sb0.a.e(context, str, 0L));
        }
        if (z13) {
            g.a(tb0.d.f(context, dVar));
        }
        s.b(f87075d);
    }

    public static void m(String str) {
        s.a().a(str);
    }

    public static void n(String str, String str2) {
        s.a().i(str, str2);
    }

    public static void o(String str, String str2) {
        s.a().k(str, str2);
    }

    public static void p(String str) {
        s.a().l(str);
    }

    public static void q(String str, String str2) {
        s.a().j(str, str2);
    }

    public static void r(String str, String str2) {
        s.a().e(str, str2);
    }
}
