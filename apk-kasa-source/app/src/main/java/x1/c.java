package x1;

/* JADX INFO: compiled from: InstanceFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class c<T> implements b<T>, w1.a<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c<Object> f92433b = new c<>(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f92434a;

    private c(T t11) {
        this.f92434a = t11;
    }

    public static <T> b<T> a(T t11) {
        return new c(d.c(t11, "instance cannot be null"));
    }

    @Override // lf0.a
    public T get() {
        return this.f92434a;
    }
}
