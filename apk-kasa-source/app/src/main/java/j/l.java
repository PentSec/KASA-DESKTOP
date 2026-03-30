package j;

import android.graphics.PointF;
import androidx.annotation.Nullable;
import g.o;

/* JADX INFO: compiled from: AnimatableTransform.java */
/* JADX INFO: loaded from: classes.dex */
public class l implements k.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final e f79681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final m<PointF, PointF> f79682b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final g f79683c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private final b f79684d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private final d f79685e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private final b f79686f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private final b f79687g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    private final b f79688h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private final b f79689i;

    public l() {
        this(null, null, null, null, null, null, null, null, null);
    }

    @Override // k.b
    @Nullable
    public f.c a(com.airbnb.lottie.g gVar, com.airbnb.lottie.model.layer.a aVar) {
        return null;
    }

    public o b() {
        return new o(this);
    }

    @Nullable
    public e c() {
        return this.f79681a;
    }

    @Nullable
    public b d() {
        return this.f79689i;
    }

    @Nullable
    public d e() {
        return this.f79685e;
    }

    @Nullable
    public m<PointF, PointF> f() {
        return this.f79682b;
    }

    @Nullable
    public b g() {
        return this.f79684d;
    }

    @Nullable
    public g h() {
        return this.f79683c;
    }

    @Nullable
    public b i() {
        return this.f79686f;
    }

    @Nullable
    public b j() {
        return this.f79687g;
    }

    @Nullable
    public b k() {
        return this.f79688h;
    }

    public l(@Nullable e eVar, @Nullable m<PointF, PointF> mVar, @Nullable g gVar, @Nullable b bVar, @Nullable d dVar, @Nullable b bVar2, @Nullable b bVar3, @Nullable b bVar4, @Nullable b bVar5) {
        this.f79681a = eVar;
        this.f79682b = mVar;
        this.f79683c = gVar;
        this.f79684d = bVar;
        this.f79685e = dVar;
        this.f79688h = bVar2;
        this.f79689i = bVar3;
        this.f79686f = bVar4;
        this.f79687g = bVar5;
    }
}
