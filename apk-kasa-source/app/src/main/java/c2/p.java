package c2;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Uploader_Factory.java */
/* JADX INFO: loaded from: classes.dex */
public final class p implements x1.b<o> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final lf0.a<Context> f1585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final lf0.a<v1.d> f1586b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final lf0.a<d2.d> f1587c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final lf0.a<u> f1588d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final lf0.a<Executor> f1589e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final lf0.a<e2.a> f1590f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final lf0.a<f2.a> f1591g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final lf0.a<f2.a> f1592h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final lf0.a<d2.c> f1593i;

    public p(lf0.a<Context> aVar, lf0.a<v1.d> aVar2, lf0.a<d2.d> aVar3, lf0.a<u> aVar4, lf0.a<Executor> aVar5, lf0.a<e2.a> aVar6, lf0.a<f2.a> aVar7, lf0.a<f2.a> aVar8, lf0.a<d2.c> aVar9) {
        this.f1585a = aVar;
        this.f1586b = aVar2;
        this.f1587c = aVar3;
        this.f1588d = aVar4;
        this.f1589e = aVar5;
        this.f1590f = aVar6;
        this.f1591g = aVar7;
        this.f1592h = aVar8;
        this.f1593i = aVar9;
    }

    public static p a(lf0.a<Context> aVar, lf0.a<v1.d> aVar2, lf0.a<d2.d> aVar3, lf0.a<u> aVar4, lf0.a<Executor> aVar5, lf0.a<e2.a> aVar6, lf0.a<f2.a> aVar7, lf0.a<f2.a> aVar8, lf0.a<d2.c> aVar9) {
        return new p(aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9);
    }

    public static o c(Context context, v1.d dVar, d2.d dVar2, u uVar, Executor executor, e2.a aVar, f2.a aVar2, f2.a aVar3, d2.c cVar) {
        return new o(context, dVar, dVar2, uVar, executor, aVar, aVar2, aVar3, cVar);
    }

    @Override // lf0.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public o get() {
        return c(this.f1585a.get(), this.f1586b.get(), this.f1587c.get(), this.f1588d.get(), this.f1589e.get(), this.f1590f.get(), this.f1591g.get(), this.f1592h.get(), this.f1593i.get());
    }
}
