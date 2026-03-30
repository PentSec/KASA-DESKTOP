package s6;

/* JADX INFO: compiled from: Property.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class c<T, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f88743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class<V> f88744b;

    public c(Class<V> cls, String str) {
        this.f88743a = str;
        this.f88744b = cls;
    }

    public abstract V a(T t11);

    public String b() {
        return this.f88743a;
    }

    public void c(T t11, V v11) {
        throw new UnsupportedOperationException("Property " + b() + " is read-only");
    }
}
