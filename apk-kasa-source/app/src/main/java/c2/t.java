package c2;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: WorkInitializer_Factory.java */
/* JADX INFO: loaded from: classes.dex */
public final class t implements x1.b<s> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final lf0.a<Executor> f1600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final lf0.a<d2.d> f1601b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final lf0.a<u> f1602c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final lf0.a<e2.a> f1603d;

    public t(lf0.a<Executor> aVar, lf0.a<d2.d> aVar2, lf0.a<u> aVar3, lf0.a<e2.a> aVar4) {
        this.f1600a = aVar;
        this.f1601b = aVar2;
        this.f1602c = aVar3;
        this.f1603d = aVar4;
    }

    public static t a(lf0.a<Executor> aVar, lf0.a<d2.d> aVar2, lf0.a<u> aVar3, lf0.a<e2.a> aVar4) {
        return new t(aVar, aVar2, aVar3, aVar4);
    }

    public static s c(Executor executor, d2.d dVar, u uVar, e2.a aVar) {
        return new s(executor, dVar, uVar, aVar);
    }

    @Override // lf0.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public s get() {
        return c(this.f1600a.get(), this.f1601b.get(), this.f1602c.get(), this.f1603d.get());
    }
}
