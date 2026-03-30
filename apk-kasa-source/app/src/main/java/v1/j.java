package v1;

import android.content.Context;

/* JADX INFO: compiled from: MetadataBackendRegistry_Factory.java */
/* JADX INFO: loaded from: classes.dex */
public final class j implements x1.b<i> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final lf0.a<Context> f91052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final lf0.a<g> f91053b;

    public j(lf0.a<Context> aVar, lf0.a<g> aVar2) {
        this.f91052a = aVar;
        this.f91053b = aVar2;
    }

    public static j a(lf0.a<Context> aVar, lf0.a<g> aVar2) {
        return new j(aVar, aVar2);
    }

    public static i c(Context context, Object obj) {
        return new i(context, (g) obj);
    }

    @Override // lf0.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i get() {
        return c(this.f91052a.get(), this.f91053b.get());
    }
}
