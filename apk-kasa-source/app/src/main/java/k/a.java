package k;

import android.graphics.PointF;
import j.m;

/* JADX INFO: compiled from: CircleShape.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f80348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m<PointF, PointF> f80349b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final j.f f80350c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f80351d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f80352e;

    public a(String str, m<PointF, PointF> mVar, j.f fVar, boolean z11, boolean z12) {
        this.f80348a = str;
        this.f80349b = mVar;
        this.f80350c = fVar;
        this.f80351d = z11;
        this.f80352e = z12;
    }

    @Override // k.b
    public f.c a(com.airbnb.lottie.g gVar, com.airbnb.lottie.model.layer.a aVar) {
        return new f.f(gVar, aVar, this);
    }

    public String b() {
        return this.f80348a;
    }

    public m<PointF, PointF> c() {
        return this.f80349b;
    }

    public j.f d() {
        return this.f80350c;
    }

    public boolean e() {
        return this.f80352e;
    }

    public boolean f() {
        return this.f80351d;
    }
}
