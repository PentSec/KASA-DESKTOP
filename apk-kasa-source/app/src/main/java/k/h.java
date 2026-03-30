package k;

import android.graphics.Path;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: ShapeFill.java */
/* JADX INFO: loaded from: classes.dex */
public class h implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f80378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Path.FillType f80379b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f80380c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private final j.a f80381d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private final j.d f80382e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f80383f;

    public h(String str, boolean z11, Path.FillType fillType, @Nullable j.a aVar, @Nullable j.d dVar, boolean z12) {
        this.f80380c = str;
        this.f80378a = z11;
        this.f80379b = fillType;
        this.f80381d = aVar;
        this.f80382e = dVar;
        this.f80383f = z12;
    }

    @Override // k.b
    public f.c a(com.airbnb.lottie.g gVar, com.airbnb.lottie.model.layer.a aVar) {
        return new f.g(gVar, aVar, this);
    }

    @Nullable
    public j.a b() {
        return this.f80381d;
    }

    public Path.FillType c() {
        return this.f80379b;
    }

    public String d() {
        return this.f80380c;
    }

    @Nullable
    public j.d e() {
        return this.f80382e;
    }

    public boolean f() {
        return this.f80383f;
    }

    public String toString() {
        return "ShapeFill{color=, fillEnabled=" + this.f80378a + '}';
    }
}
