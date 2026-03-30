package k;

import android.graphics.Path;
import androidx.annotation.Nullable;
import com.airbnb.lottie.model.content.GradientType;

/* JADX INFO: compiled from: GradientFill.java */
/* JADX INFO: loaded from: classes.dex */
public class d implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final GradientType f80355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Path.FillType f80356b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final j.c f80357c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final j.d f80358d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final j.f f80359e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final j.f f80360f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f80361g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    private final j.b f80362h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private final j.b f80363i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f80364j;

    public d(String str, GradientType gradientType, Path.FillType fillType, j.c cVar, j.d dVar, j.f fVar, j.f fVar2, j.b bVar, j.b bVar2, boolean z11) {
        this.f80355a = gradientType;
        this.f80356b = fillType;
        this.f80357c = cVar;
        this.f80358d = dVar;
        this.f80359e = fVar;
        this.f80360f = fVar2;
        this.f80361g = str;
        this.f80362h = bVar;
        this.f80363i = bVar2;
        this.f80364j = z11;
    }

    @Override // k.b
    public f.c a(com.airbnb.lottie.g gVar, com.airbnb.lottie.model.layer.a aVar) {
        return new f.h(gVar, aVar, this);
    }

    public j.f b() {
        return this.f80360f;
    }

    public Path.FillType c() {
        return this.f80356b;
    }

    public j.c d() {
        return this.f80357c;
    }

    public GradientType e() {
        return this.f80355a;
    }

    public String f() {
        return this.f80361g;
    }

    public j.d g() {
        return this.f80358d;
    }

    public j.f h() {
        return this.f80359e;
    }

    public boolean i() {
        return this.f80364j;
    }
}
