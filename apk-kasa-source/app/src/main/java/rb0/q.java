package rb0;

/* JADX INFO: compiled from: DefaultLogger.java */
/* JADX INFO: loaded from: classes6.dex */
public class q implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile q f87911a;

    private q() {
    }

    public static q q() {
        if (f87911a == null) {
            synchronized (q.class) {
                if (f87911a == null) {
                    f87911a = new q();
                }
            }
        }
        return f87911a;
    }

    @Override // rb0.r
    public void a(String str) {
        v6.g.f(str);
    }

    @Override // rb0.r
    public void b(Object obj) {
        v6.g.b(obj);
    }

    @Override // rb0.r
    public void c(Throwable th2, String str, Object... objArr) {
        v6.g.d(th2, str, objArr);
    }

    @Override // rb0.r
    public void d(String str, String str2) {
        v6.g.g(str).g(str2, new Object[0]);
    }

    @Override // rb0.r
    public void e(String str, String str2) {
        v6.g.g(str).d(str2, new Object[0]);
    }

    @Override // rb0.r
    public void f(String str, String str2) {
        v6.g.g(str).b(str2);
    }

    @Override // rb0.r
    public void g(String str) {
        v6.g.e(str, new Object[0]);
    }

    @Override // rb0.r
    public void h(String str, String str2) {
        v6.g.g(str).e(str2, new Object[0]);
    }

    @Override // rb0.r
    public void i(String str, String str2) {
        v6.g.g(str).a(str2);
    }

    @Override // rb0.r
    public void j(String str, String str2) {
        v6.g.g(str).j(str2, new Object[0]);
    }

    @Override // rb0.r
    public void k(String str, String str2) {
        v6.g.g(str).i(str2, new Object[0]);
    }

    @Override // rb0.r
    public void l(String str) {
        v6.g.h(str, new Object[0]);
    }

    @Override // rb0.r
    public void m(String str) {
        v6.g.c(str, new Object[0]);
    }

    @Override // rb0.r
    public void n(String str) {
        v6.g.b(str);
    }

    @Override // rb0.r
    public void o(String str, Throwable th2, String str2, Object... objArr) {
        v6.g.g(str).c(th2, str2, objArr);
    }

    @Override // rb0.r
    public void p(String str, Object obj) {
        v6.g.g(str).b(obj);
    }
}
