package d2;

import android.content.Context;

/* JADX INFO: compiled from: EventStoreModule_PackageNameFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class h implements x1.b<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final lf0.a<Context> f74229a;

    public h(lf0.a<Context> aVar) {
        this.f74229a = aVar;
    }

    public static h a(lf0.a<Context> aVar) {
        return new h(aVar);
    }

    public static String c(Context context) {
        return (String) x1.d.c(f.b(context), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // lf0.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get() {
        return c(this.f74229a.get());
    }
}
