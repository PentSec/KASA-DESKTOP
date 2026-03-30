package f2;

/* JADX INFO: compiled from: TimeModule_EventClockFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class c implements x1.b<f2.a> {

    /* JADX INFO: compiled from: TimeModule_EventClockFactory.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final c f75626a = new c();
    }

    public static c a() {
        return a.f75626a;
    }

    public static f2.a b() {
        return (f2.a) x1.d.c(b.a(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // lf0.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public f2.a get() {
        return b();
    }
}
