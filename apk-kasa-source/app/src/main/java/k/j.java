package k;

import f.q;

/* JADX INFO: compiled from: ShapePath.java */
/* JADX INFO: loaded from: classes.dex */
public class j implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f80387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f80388b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final j.h f80389c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f80390d;

    public j(String str, int i11, j.h hVar, boolean z11) {
        this.f80387a = str;
        this.f80388b = i11;
        this.f80389c = hVar;
        this.f80390d = z11;
    }

    @Override // k.b
    public f.c a(com.airbnb.lottie.g gVar, com.airbnb.lottie.model.layer.a aVar) {
        return new q(gVar, aVar, this);
    }

    public String b() {
        return this.f80387a;
    }

    public j.h c() {
        return this.f80389c;
    }

    public boolean d() {
        return this.f80390d;
    }

    public String toString() {
        return "ShapePath{name=" + this.f80387a + ", index=" + this.f80388b + '}';
    }
}
