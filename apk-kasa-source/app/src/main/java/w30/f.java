package w30;

/* JADX INFO: compiled from: TASessionManager.java */
/* JADX INFO: loaded from: classes6.dex */
public class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static f f91979b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f91980a = 0;

    private f() {
    }

    public static f a() {
        if (f91979b == null) {
            synchronized (f.class) {
                if (f91979b == null) {
                    f91979b = new f();
                }
            }
        }
        return f91979b;
    }

    public int b() {
        return this.f91980a;
    }

    public void c() {
        this.f91980a = (int) (System.currentTimeMillis() / 1000);
    }
}
