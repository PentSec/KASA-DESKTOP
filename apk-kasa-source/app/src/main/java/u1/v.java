package u1;

/* JADX INFO: compiled from: TransportRuntime_Factory.java */
/* JADX INFO: loaded from: classes.dex */
public final class v implements x1.b<t> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final lf0.a<f2.a> f90396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final lf0.a<f2.a> f90397b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final lf0.a<b2.e> f90398c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final lf0.a<c2.o> f90399d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final lf0.a<c2.s> f90400e;

    public v(lf0.a<f2.a> aVar, lf0.a<f2.a> aVar2, lf0.a<b2.e> aVar3, lf0.a<c2.o> aVar4, lf0.a<c2.s> aVar5) {
        this.f90396a = aVar;
        this.f90397b = aVar2;
        this.f90398c = aVar3;
        this.f90399d = aVar4;
        this.f90400e = aVar5;
    }

    public static v a(lf0.a<f2.a> aVar, lf0.a<f2.a> aVar2, lf0.a<b2.e> aVar3, lf0.a<c2.o> aVar4, lf0.a<c2.s> aVar5) {
        return new v(aVar, aVar2, aVar3, aVar4, aVar5);
    }

    public static t c(f2.a aVar, f2.a aVar2, b2.e eVar, c2.o oVar, c2.s sVar) {
        return new t(aVar, aVar2, eVar, oVar, sVar);
    }

    @Override // lf0.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public t get() {
        return c(this.f90396a.get(), this.f90397b.get(), this.f90398c.get(), this.f90399d.get(), this.f90400e.get());
    }
}
