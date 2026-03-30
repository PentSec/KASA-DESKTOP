package f2;

/* JADX INFO: compiled from: TimeModule_UptimeClockFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class d implements x1.b<f2.a> {

    /* JADX INFO: compiled from: TimeModule_UptimeClockFactory.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final d f75627a = new d();
    }

    public static d a() {
        return a.f75627a;
    }

    public static f2.a c() {
        return (f2.a) x1.d.c(b.b(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // lf0.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f2.a get() {
        return c();
    }
}
