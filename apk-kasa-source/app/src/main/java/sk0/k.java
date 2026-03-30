package sk0;

/* JADX INFO: loaded from: classes8.dex */
final class k extends j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f89174c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f89175d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f89176e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f89177f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f89178g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f89179h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private b f89180i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private b f89181j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private b f89182k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private b f89183l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private c f89184m;

    k(g gVar, int i11, String str, String str2, String str3, Object obj) {
        super(327680);
        if (gVar.I == null) {
            gVar.I = this;
        } else {
            gVar.J.f89173b = this;
        }
        gVar.J = this;
        this.f89174c = gVar;
        this.f89175d = i11;
        this.f89176e = gVar.N(str);
        this.f89177f = gVar.N(str2);
        if (str3 != null) {
            this.f89178g = gVar.N(str3);
        }
        if (obj != null) {
            this.f89179h = gVar.s(obj).f89204a;
        }
    }

    @Override // sk0.j
    public a a(String str, boolean z11) {
        d dVar = new d();
        dVar.i(this.f89174c.N(str)).i(0);
        b bVar = new b(this.f89174c, true, dVar, dVar, 2);
        if (z11) {
            bVar.f89111i = this.f89180i;
            this.f89180i = bVar;
        } else {
            bVar.f89111i = this.f89181j;
            this.f89181j = bVar;
        }
        return bVar;
    }

    @Override // sk0.j
    public void b(c cVar) {
        cVar.f89115c = this.f89184m;
        this.f89184m = cVar;
    }

    @Override // sk0.j
    public a d(int i11, u uVar, String str, boolean z11) {
        d dVar = new d();
        b.g(i11, uVar, dVar);
        dVar.i(this.f89174c.N(str)).i(0);
        b bVar = new b(this.f89174c, true, dVar, dVar, dVar.f89117b - 2);
        if (z11) {
            bVar.f89111i = this.f89182k;
            this.f89182k = bVar;
        } else {
            bVar.f89111i = this.f89183l;
            this.f89183l = bVar;
        }
        return bVar;
    }

    int e() {
        int iF;
        if (this.f89179h != 0) {
            this.f89174c.N("ConstantValue");
            iF = 16;
        } else {
            iF = 8;
        }
        int i11 = this.f89175d;
        if ((i11 & 4096) != 0) {
            g gVar = this.f89174c;
            if ((gVar.f89126d & 65535) < 49 || (i11 & 262144) != 0) {
                gVar.N("Synthetic");
                iF += 6;
            }
        }
        if ((this.f89175d & 131072) != 0) {
            this.f89174c.N("Deprecated");
            iF += 6;
        }
        if (this.f89178g != 0) {
            this.f89174c.N("Signature");
            iF += 8;
        }
        if (this.f89180i != null) {
            this.f89174c.N("RuntimeVisibleAnnotations");
            iF += this.f89180i.f() + 8;
        }
        if (this.f89181j != null) {
            this.f89174c.N("RuntimeInvisibleAnnotations");
            iF += this.f89181j.f() + 8;
        }
        if (this.f89182k != null) {
            this.f89174c.N("RuntimeVisibleTypeAnnotations");
            iF += this.f89182k.f() + 8;
        }
        if (this.f89183l != null) {
            this.f89174c.N("RuntimeInvisibleTypeAnnotations");
            iF += this.f89183l.f() + 8;
        }
        c cVar = this.f89184m;
        return cVar != null ? iF + cVar.b(this.f89174c, null, 0, -1, -1) : iF;
    }

    void f(d dVar) {
        int i11 = this.f89175d;
        dVar.i(i11 & (~(((i11 & 262144) / 64) | 393216))).i(this.f89176e).i(this.f89177f);
        int iA = this.f89179h != 0 ? 1 : 0;
        int i12 = this.f89175d;
        if ((i12 & 4096) != 0 && ((this.f89174c.f89126d & 65535) < 49 || (i12 & 262144) != 0)) {
            iA++;
        }
        if ((i12 & 131072) != 0) {
            iA++;
        }
        if (this.f89178g != 0) {
            iA++;
        }
        if (this.f89180i != null) {
            iA++;
        }
        if (this.f89181j != null) {
            iA++;
        }
        if (this.f89182k != null) {
            iA++;
        }
        if (this.f89183l != null) {
            iA++;
        }
        c cVar = this.f89184m;
        if (cVar != null) {
            iA += cVar.a();
        }
        dVar.i(iA);
        if (this.f89179h != 0) {
            dVar.i(this.f89174c.N("ConstantValue"));
            dVar.g(2).i(this.f89179h);
        }
        int i13 = this.f89175d;
        if ((i13 & 4096) != 0) {
            g gVar = this.f89174c;
            if ((65535 & gVar.f89126d) < 49 || (i13 & 262144) != 0) {
                dVar.i(gVar.N("Synthetic")).g(0);
            }
        }
        if ((this.f89175d & 131072) != 0) {
            dVar.i(this.f89174c.N("Deprecated")).g(0);
        }
        if (this.f89178g != 0) {
            dVar.i(this.f89174c.N("Signature"));
            dVar.g(2).i(this.f89178g);
        }
        if (this.f89180i != null) {
            dVar.i(this.f89174c.N("RuntimeVisibleAnnotations"));
            this.f89180i.h(dVar);
        }
        if (this.f89181j != null) {
            dVar.i(this.f89174c.N("RuntimeInvisibleAnnotations"));
            this.f89181j.h(dVar);
        }
        if (this.f89182k != null) {
            dVar.i(this.f89174c.N("RuntimeVisibleTypeAnnotations"));
            this.f89182k.h(dVar);
        }
        if (this.f89183l != null) {
            dVar.i(this.f89174c.N("RuntimeInvisibleTypeAnnotations"));
            this.f89183l.h(dVar);
        }
        c cVar2 = this.f89184m;
        if (cVar2 != null) {
            cVar2.c(this.f89174c, null, 0, -1, -1, dVar);
        }
    }

    @Override // sk0.j
    public void c() {
    }
}
