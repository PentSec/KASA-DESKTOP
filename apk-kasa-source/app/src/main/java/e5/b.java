package e5;

/* JADX INFO: compiled from: CacheProvider.java */
/* JADX INFO: loaded from: classes2.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static a f74941a;

    public static a a() {
        if (f74941a == null) {
            synchronized (b.class) {
                if (f74941a == null) {
                    f74941a = b();
                }
            }
        }
        return f74941a;
    }

    private static a b() {
        return new c(400);
    }
}
