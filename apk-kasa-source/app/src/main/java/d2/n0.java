package d2;

/* JADX INFO: compiled from: SQLiteEventStore_Factory.java */
/* JADX INFO: loaded from: classes.dex */
public final class n0 implements x1.b<m0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final lf0.a<f2.a> f74252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final lf0.a<f2.a> f74253b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final lf0.a<e> f74254c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final lf0.a<t0> f74255d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final lf0.a<String> f74256e;

    public n0(lf0.a<f2.a> aVar, lf0.a<f2.a> aVar2, lf0.a<e> aVar3, lf0.a<t0> aVar4, lf0.a<String> aVar5) {
        this.f74252a = aVar;
        this.f74253b = aVar2;
        this.f74254c = aVar3;
        this.f74255d = aVar4;
        this.f74256e = aVar5;
    }

    public static n0 a(lf0.a<f2.a> aVar, lf0.a<f2.a> aVar2, lf0.a<e> aVar3, lf0.a<t0> aVar4, lf0.a<String> aVar5) {
        return new n0(aVar, aVar2, aVar3, aVar4, aVar5);
    }

    public static m0 c(f2.a aVar, f2.a aVar2, Object obj, Object obj2, w1.a<String> aVar3) {
        return new m0(aVar, aVar2, (e) obj, (t0) obj2, aVar3);
    }

    @Override // lf0.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public m0 get() {
        return c(this.f74252a.get(), this.f74253b.get(), this.f74254c.get(), this.f74255d.get(), x1.a.a(this.f74256e));
    }
}
