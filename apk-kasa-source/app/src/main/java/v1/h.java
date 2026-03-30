package v1;

import android.content.Context;

/* JADX INFO: compiled from: CreationContextFactory_Factory.java */
/* JADX INFO: loaded from: classes.dex */
public final class h implements x1.b<g> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final lf0.a<Context> f91044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final lf0.a<f2.a> f91045b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final lf0.a<f2.a> f91046c;

    public h(lf0.a<Context> aVar, lf0.a<f2.a> aVar2, lf0.a<f2.a> aVar3) {
        this.f91044a = aVar;
        this.f91045b = aVar2;
        this.f91046c = aVar3;
    }

    public static h a(lf0.a<Context> aVar, lf0.a<f2.a> aVar2, lf0.a<f2.a> aVar3) {
        return new h(aVar, aVar2, aVar3);
    }

    public static g c(Context context, f2.a aVar, f2.a aVar2) {
        return new g(context, aVar, aVar2);
    }

    @Override // lf0.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g get() {
        return c(this.f91044a.get(), this.f91045b.get(), this.f91046c.get());
    }
}
