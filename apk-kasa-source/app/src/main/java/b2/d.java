package b2;

import c2.u;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: DefaultScheduler_Factory.java */
/* JADX INFO: loaded from: classes.dex */
public final class d implements x1.b<c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final lf0.a<Executor> f970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final lf0.a<v1.d> f971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final lf0.a<u> f972c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final lf0.a<d2.d> f973d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final lf0.a<e2.a> f974e;

    public d(lf0.a<Executor> aVar, lf0.a<v1.d> aVar2, lf0.a<u> aVar3, lf0.a<d2.d> aVar4, lf0.a<e2.a> aVar5) {
        this.f970a = aVar;
        this.f971b = aVar2;
        this.f972c = aVar3;
        this.f973d = aVar4;
        this.f974e = aVar5;
    }

    public static d a(lf0.a<Executor> aVar, lf0.a<v1.d> aVar2, lf0.a<u> aVar3, lf0.a<d2.d> aVar4, lf0.a<e2.a> aVar5) {
        return new d(aVar, aVar2, aVar3, aVar4, aVar5);
    }

    public static c c(Executor executor, v1.d dVar, u uVar, d2.d dVar2, e2.a aVar) {
        return new c(executor, dVar, uVar, dVar2, aVar);
    }

    @Override // lf0.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c(this.f970a.get(), this.f971b.get(), this.f972c.get(), this.f973d.get(), this.f974e.get());
    }
}
