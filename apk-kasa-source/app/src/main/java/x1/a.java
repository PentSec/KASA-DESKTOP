package x1;

/* JADX INFO: compiled from: DoubleCheck.java */
/* JADX INFO: loaded from: classes.dex */
public final class a<T> implements lf0.a<T>, w1.a<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f92430c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile lf0.a<T> f92431a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Object f92432b = f92430c;

    private a(lf0.a<T> aVar) {
        this.f92431a = aVar;
    }

    public static <P extends lf0.a<T>, T> w1.a<T> a(P p11) {
        return p11 instanceof w1.a ? (w1.a) p11 : new a((lf0.a) d.b(p11));
    }

    public static <P extends lf0.a<T>, T> lf0.a<T> b(P p11) {
        d.b(p11);
        return p11 instanceof a ? p11 : new a(p11);
    }

    public static Object c(Object obj, Object obj2) {
        if (!(obj != f92430c) || obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    @Override // lf0.a
    public T get() {
        T t11 = (T) this.f92432b;
        Object obj = f92430c;
        if (t11 == obj) {
            synchronized (this) {
                t11 = (T) this.f92432b;
                if (t11 == obj) {
                    t11 = this.f92431a.get();
                    this.f92432b = c(this.f92432b, t11);
                    this.f92431a = null;
                }
            }
        }
        return t11;
    }
}
