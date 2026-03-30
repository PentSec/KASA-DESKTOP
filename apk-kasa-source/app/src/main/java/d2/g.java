package d2;

/* JADX INFO: compiled from: EventStoreModule_DbNameFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class g implements x1.b<String> {

    /* JADX INFO: compiled from: EventStoreModule_DbNameFactory.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final g f74227a = new g();
    }

    public static g a() {
        return a.f74227a;
    }

    public static String b() {
        return (String) x1.d.c(f.a(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // lf0.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public String get() {
        return b();
    }
}
