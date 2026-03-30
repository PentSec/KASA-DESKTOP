package d2;

import android.content.Context;

/* JADX INFO: compiled from: SchemaManager_Factory.java */
/* JADX INFO: loaded from: classes.dex */
public final class u0 implements x1.b<t0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final lf0.a<Context> f74279a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final lf0.a<String> f74280b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final lf0.a<Integer> f74281c;

    public u0(lf0.a<Context> aVar, lf0.a<String> aVar2, lf0.a<Integer> aVar3) {
        this.f74279a = aVar;
        this.f74280b = aVar2;
        this.f74281c = aVar3;
    }

    public static u0 a(lf0.a<Context> aVar, lf0.a<String> aVar2, lf0.a<Integer> aVar3) {
        return new u0(aVar, aVar2, aVar3);
    }

    public static t0 c(Context context, String str, int i11) {
        return new t0(context, str, i11);
    }

    @Override // lf0.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public t0 get() {
        return c(this.f74279a.get(), this.f74280b.get(), this.f74281c.get().intValue());
    }
}
