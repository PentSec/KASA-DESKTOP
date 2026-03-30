package com.airbnb.lottie.model.layer;

import androidx.annotation.Nullable;
import com.airbnb.lottie.model.content.Mask;
import j.j;
import j.k;
import j.l;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class Layer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<k.b> f2460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.airbnb.lottie.e f2461b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f2462c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f2463d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final LayerType f2464e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f2465f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private final String f2466g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List<Mask> f2467h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final l f2468i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f2469j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f2470k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f2471l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final float f2472m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final float f2473n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f2474o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f2475p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private final j f2476q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private final k f2477r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private final j.b f2478s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final List<o.a<Float>> f2479t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final MatteType f2480u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final boolean f2481v;

    public enum LayerType {
        PRE_COMP,
        SOLID,
        IMAGE,
        NULL,
        SHAPE,
        TEXT,
        UNKNOWN
    }

    public enum MatteType {
        NONE,
        ADD,
        INVERT,
        UNKNOWN
    }

    public Layer(List<k.b> list, com.airbnb.lottie.e eVar, String str, long j11, LayerType layerType, long j12, @Nullable String str2, List<Mask> list2, l lVar, int i11, int i12, int i13, float f11, float f12, int i14, int i15, @Nullable j jVar, @Nullable k kVar, List<o.a<Float>> list3, MatteType matteType, @Nullable j.b bVar, boolean z11) {
        this.f2460a = list;
        this.f2461b = eVar;
        this.f2462c = str;
        this.f2463d = j11;
        this.f2464e = layerType;
        this.f2465f = j12;
        this.f2466g = str2;
        this.f2467h = list2;
        this.f2468i = lVar;
        this.f2469j = i11;
        this.f2470k = i12;
        this.f2471l = i13;
        this.f2472m = f11;
        this.f2473n = f12;
        this.f2474o = i14;
        this.f2475p = i15;
        this.f2476q = jVar;
        this.f2477r = kVar;
        this.f2479t = list3;
        this.f2480u = matteType;
        this.f2478s = bVar;
        this.f2481v = z11;
    }

    com.airbnb.lottie.e a() {
        return this.f2461b;
    }

    public long b() {
        return this.f2463d;
    }

    List<o.a<Float>> c() {
        return this.f2479t;
    }

    public LayerType d() {
        return this.f2464e;
    }

    List<Mask> e() {
        return this.f2467h;
    }

    MatteType f() {
        return this.f2480u;
    }

    String g() {
        return this.f2462c;
    }

    long h() {
        return this.f2465f;
    }

    int i() {
        return this.f2475p;
    }

    int j() {
        return this.f2474o;
    }

    @Nullable
    String k() {
        return this.f2466g;
    }

    List<k.b> l() {
        return this.f2460a;
    }

    int m() {
        return this.f2471l;
    }

    int n() {
        return this.f2470k;
    }

    int o() {
        return this.f2469j;
    }

    float p() {
        return this.f2473n / this.f2461b.e();
    }

    @Nullable
    j q() {
        return this.f2476q;
    }

    @Nullable
    k r() {
        return this.f2477r;
    }

    @Nullable
    j.b s() {
        return this.f2478s;
    }

    float t() {
        return this.f2472m;
    }

    public String toString() {
        return w("");
    }

    l u() {
        return this.f2468i;
    }

    public boolean v() {
        return this.f2481v;
    }

    public String w(String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(g());
        sb2.append("\n");
        Layer layerS = this.f2461b.s(h());
        if (layerS != null) {
            sb2.append("\t\tParents: ");
            sb2.append(layerS.g());
            Layer layerS2 = this.f2461b.s(layerS.h());
            while (layerS2 != null) {
                sb2.append("->");
                sb2.append(layerS2.g());
                layerS2 = this.f2461b.s(layerS2.h());
            }
            sb2.append(str);
            sb2.append("\n");
        }
        if (!e().isEmpty()) {
            sb2.append(str);
            sb2.append("\tMasks: ");
            sb2.append(e().size());
            sb2.append("\n");
        }
        if (o() != 0 && n() != 0) {
            sb2.append(str);
            sb2.append("\tBackground: ");
            sb2.append(String.format(Locale.US, "%dx%d %X\n", Integer.valueOf(o()), Integer.valueOf(n()), Integer.valueOf(m())));
        }
        if (!this.f2460a.isEmpty()) {
            sb2.append(str);
            sb2.append("\tShapes:\n");
            for (k.b bVar : this.f2460a) {
                sb2.append(str);
                sb2.append("\t\t");
                sb2.append(bVar);
                sb2.append("\n");
            }
        }
        return sb2.toString();
    }
}
