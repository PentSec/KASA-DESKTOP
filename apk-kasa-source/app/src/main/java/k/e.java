package k;

import android.graphics.PointF;
import f.o;
import j.m;

/* JADX INFO: compiled from: RectangleShape.java */
/* JADX INFO: loaded from: classes.dex */
public class e implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f80365a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m<PointF, PointF> f80366b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final j.f f80367c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final j.b f80368d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f80369e;

    public e(String str, m<PointF, PointF> mVar, j.f fVar, j.b bVar, boolean z11) {
        this.f80365a = str;
        this.f80366b = mVar;
        this.f80367c = fVar;
        this.f80368d = bVar;
        this.f80369e = z11;
    }

    @Override // k.b
    public f.c a(com.airbnb.lottie.g gVar, com.airbnb.lottie.model.layer.a aVar) {
        return new o(gVar, aVar, this);
    }

    public j.b b() {
        return this.f80368d;
    }

    public String c() {
        return this.f80365a;
    }

    public m<PointF, PointF> d() {
        return this.f80366b;
    }

    public j.f e() {
        return this.f80367c;
    }

    public boolean f() {
        return this.f80369e;
    }

    public String toString() {
        return "RectangleShape{position=" + this.f80366b + ", size=" + this.f80367c + '}';
    }
}
