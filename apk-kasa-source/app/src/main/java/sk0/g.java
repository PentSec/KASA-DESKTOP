package sk0;

import androidx.databinding.library.baseAdapters.BR;

/* JADX INFO: loaded from: classes8.dex */
public class g extends f {
    static final byte[] P;
    private b A;
    private b B;
    private b C;
    private c D;
    private int E;
    private d F;
    int G;
    d H;
    k I;
    k J;
    r K;
    r L;
    private boolean M;
    private boolean N;
    boolean O;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    e f89125c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f89126d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f89127e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final d f89128f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    o[] f89129g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f89130h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final o f89131i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final o f89132j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final o f89133k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final o f89134l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    o[] f89135m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private short f89136n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f89137o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f89138p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    String f89139q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f89140r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f89141s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f89142t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int[] f89143u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f89144v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private d f89145w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f89146x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f89147y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private b f89148z;

    static {
        k();
        byte[] bArr = new byte[BR.viewListener];
        for (int i11 = 0; i11 < 220; i11++) {
            bArr[i11] = (byte) ("AAAAAAAAAAAAAAAABCLMMDDDDDEEEEEEEEEEEEEEEEEEEEAAAAAAAADDDDDEEEEEEEEEEEEEEEEEEEEAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAANAAAAAAAAAAAAAAAAAAAAJJJJJJJJJJJJJJJJDOPAAAAAAGGGGGGGHIFBFAAFFAARQJJKKJJJJJJJJJJJJJJJJJJ".charAt(i11) - 'A');
        }
        P = bArr;
    }

    public g(int i11) {
        super(327680);
        this.f89127e = 1;
        this.f89128f = new d();
        o[] oVarArr = new o[256];
        this.f89129g = oVarArr;
        this.f89130h = (int) (((double) oVarArr.length) * 0.75d);
        this.f89131i = new o();
        this.f89132j = new o();
        this.f89133k = new o();
        this.f89134l = new o();
        this.M = (i11 & 1) != 0;
        this.N = (i11 & 2) != 0;
    }

    private o A(String str) {
        this.f89132j.e(8, str, null, null);
        o oVarY = y(this.f89132j);
        if (oVarY != null) {
            return oVarY;
        }
        this.f89128f.c(8, N(str));
        int i11 = this.f89127e;
        this.f89127e = i11 + 1;
        o oVar = new o(i11, this.f89132j);
        C(oVar);
        return oVar;
    }

    private void B(int i11, int i12, int i13) {
        this.f89128f.a(i11, i12).i(i13);
    }

    private void C(o oVar) {
        if (this.f89127e + this.f89136n > this.f89130h) {
            int length = this.f89129g.length;
            int i11 = (length * 2) + 1;
            o[] oVarArr = new o[i11];
            for (int i12 = length - 1; i12 >= 0; i12--) {
                o oVar2 = this.f89129g[i12];
                while (oVar2 != null) {
                    int i13 = oVar2.f89211h % i11;
                    o oVar3 = oVar2.f89212i;
                    oVar2.f89212i = oVarArr[i13];
                    oVarArr[i13] = oVar2;
                    oVar2 = oVar3;
                }
            }
            this.f89129g = oVarArr;
            this.f89130h = (int) (((double) i11) * 0.75d);
        }
        int i14 = oVar.f89211h;
        o[] oVarArr2 = this.f89129g;
        int length2 = i14 % oVarArr2.length;
        oVar.f89212i = oVarArr2[length2];
        oVarArr2[length2] = oVar;
    }

    private o F(o oVar) {
        short s11 = (short) (this.f89136n + 1);
        this.f89136n = s11;
        o oVar2 = new o(s11, this.f89131i);
        C(oVar2);
        if (this.f89135m == null) {
            this.f89135m = new o[16];
        }
        short s12 = this.f89136n;
        o[] oVarArr = this.f89135m;
        if (s12 == oVarArr.length) {
            o[] oVarArr2 = new o[oVarArr.length * 2];
            System.arraycopy(oVarArr, 0, oVarArr2, 0, oVarArr.length);
            this.f89135m = oVarArr2;
        }
        this.f89135m[this.f89136n] = oVar2;
        return oVar2;
    }

    private o y(o oVar) {
        o[] oVarArr = this.f89129g;
        o oVar2 = oVarArr[oVar.f89211h % oVarArr.length];
        while (oVar2 != null && (oVar2.f89205b != oVar.f89205b || !oVar.h(oVar2))) {
            oVar2 = oVar2.f89212i;
        }
        return oVar2;
    }

    private void z(int i11, int i12, int i13) {
        this.f89128f.c(i11, i12).i(i13);
    }

    int D(String str) {
        this.f89131i.e(30, str, null, null);
        o oVarY = y(this.f89131i);
        if (oVarY == null) {
            oVarY = F(this.f89131i);
        }
        return oVarY.f89204a;
    }

    o E(String str) {
        this.f89132j.e(16, str, null, null);
        o oVarY = y(this.f89132j);
        if (oVarY != null) {
            return oVarY;
        }
        this.f89128f.c(16, N(str));
        int i11 = this.f89127e;
        this.f89127e = i11 + 1;
        o oVar = new o(i11, this.f89132j);
        C(oVar);
        return oVar;
    }

    protected String G(String str, String str2) {
        ClassLoader classLoader = getClass().getClassLoader();
        try {
            Class<?> cls = Class.forName(str.replace('/', '.'), false, classLoader);
            Class<?> cls2 = Class.forName(str2.replace('/', '.'), false, classLoader);
            if (cls.isAssignableFrom(cls2)) {
                return str;
            }
            if (cls2.isAssignableFrom(cls)) {
                return str2;
            }
            if (cls.isInterface() || cls2.isInterface()) {
                return "java/lang/Object";
            }
            do {
                cls = cls.getSuperclass();
            } while (!cls.isAssignableFrom(cls2));
            return cls.getName().replace('.', '/');
        } catch (Exception e11) {
            throw new RuntimeException(e11.toString());
        }
    }

    public int H(String str) {
        return t(str).f89204a;
    }

    public int I(Object obj) {
        return s(obj).f89204a;
    }

    public int J(String str, String str2, String str3) {
        return v(str, str2, str3).f89204a;
    }

    public int K(int i11, String str, String str2, String str3) {
        return q(i11, str, str2, str3).f89204a;
    }

    public int L(String str, String str2, String str3, boolean z11) {
        return w(str, str2, str3, z11).f89204a;
    }

    public int M(String str, String str2) {
        return u(str, str2).f89204a;
    }

    public int N(String str) {
        this.f89131i.e(1, str, null, null);
        o oVarY = y(this.f89131i);
        if (oVarY == null) {
            this.f89128f.e(1).j(str);
            int i11 = this.f89127e;
            this.f89127e = i11 + 1;
            oVarY = new o(i11, this.f89131i);
            C(oVarY);
        }
        return oVarY.f89204a;
    }

    public byte[] O() {
        int i11;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        int i12;
        d dVar;
        if (this.f89127e > 65535) {
            throw new RuntimeException("Class file too large!");
        }
        int iF = (this.f89142t * 2) + 24;
        int i13 = 0;
        for (k kVar = this.I; kVar != null; kVar = (k) kVar.f89173b) {
            i13++;
            iF += kVar.e();
        }
        int i14 = 0;
        for (r rVar = this.K; rVar != null; rVar = (r) rVar.f89225b) {
            i14++;
            iF += rVar.F();
        }
        d dVar2 = this.H;
        if (dVar2 != null) {
            iF += dVar2.f89117b + 8;
            N("BootstrapMethods");
            i11 = 1;
        } else {
            i11 = 0;
        }
        if (this.f89140r != 0) {
            i11++;
            iF += 8;
            N("Signature");
        }
        if (this.f89144v != 0) {
            i11++;
            iF += 8;
            N("SourceFile");
        }
        d dVar3 = this.f89145w;
        if (dVar3 != null) {
            i11++;
            iF += dVar3.f89117b + 6;
            N("SourceDebugExtension");
        }
        if (this.f89146x != 0) {
            i11++;
            iF += 10;
            N("EnclosingMethod");
        }
        if ((this.f89137o & 131072) != 0) {
            i11++;
            iF += 6;
            N("Deprecated");
        }
        int i15 = this.f89137o;
        if ((i15 & 4096) != 0 && ((this.f89126d & 65535) < 49 || (i15 & 262144) != 0)) {
            i11++;
            iF += 6;
            N("Synthetic");
        }
        d dVar4 = this.F;
        if (dVar4 != null) {
            i11++;
            iF += dVar4.f89117b + 8;
            N("InnerClasses");
        }
        b bVar = this.f89148z;
        if (bVar != null) {
            i11++;
            iF += bVar.f() + 8;
            N("RuntimeVisibleAnnotations");
        }
        b bVar2 = this.A;
        if (bVar2 != null) {
            i11++;
            iF += bVar2.f() + 8;
            N("RuntimeInvisibleAnnotations");
        }
        b bVar3 = this.B;
        if (bVar3 != null) {
            i11++;
            iF += bVar3.f() + 8;
            N("RuntimeVisibleTypeAnnotations");
        }
        b bVar4 = this.C;
        if (bVar4 != null) {
            i11++;
            iF += bVar4.f() + 8;
            N("RuntimeInvisibleTypeAnnotations");
        }
        int iB = iF;
        c cVar = this.D;
        if (cVar != null) {
            int iA = i11 + cVar.a();
            str = "Deprecated";
            str2 = "EnclosingMethod";
            str3 = "RuntimeVisibleTypeAnnotations";
            str4 = "RuntimeInvisibleAnnotations";
            str5 = "SourceDebugExtension";
            iB += this.D.b(this, null, 0, -1, -1);
            i11 = iA;
        } else {
            str = "Deprecated";
            str2 = "EnclosingMethod";
            str3 = "RuntimeVisibleTypeAnnotations";
            str4 = "RuntimeInvisibleAnnotations";
            str5 = "SourceDebugExtension";
        }
        d dVar5 = new d(iB + this.f89128f.f89117b);
        dVar5.g(-889275714).g(this.f89126d);
        d dVarI = dVar5.i(this.f89127e);
        d dVar6 = this.f89128f;
        dVarI.f(dVar6.f89116a, 0, dVar6.f89117b);
        int i16 = this.f89137o;
        dVar5.i(i16 & (~(((i16 & 262144) / 64) | 393216))).i(this.f89138p).i(this.f89141s);
        dVar5.i(this.f89142t);
        for (int i17 = 0; i17 < this.f89142t; i17++) {
            dVar5.i(this.f89143u[i17]);
        }
        dVar5.i(i13);
        for (k kVar2 = this.I; kVar2 != null; kVar2 = (k) kVar2.f89173b) {
            kVar2.f(dVar5);
        }
        dVar5.i(i14);
        for (r rVar2 = this.K; rVar2 != null; rVar2 = (r) rVar2.f89225b) {
            rVar2.M(dVar5);
        }
        dVar5.i(i11);
        if (this.H != null) {
            dVar5.i(N("BootstrapMethods"));
            dVar5.g(this.H.f89117b + 2).i(this.G);
            d dVar7 = this.H;
            dVar5.f(dVar7.f89116a, 0, dVar7.f89117b);
        }
        if (this.f89140r != 0) {
            i12 = 2;
            dVar5.i(N("Signature")).g(2).i(this.f89140r);
        } else {
            i12 = 2;
        }
        if (this.f89144v != 0) {
            dVar5.i(N("SourceFile")).g(i12).i(this.f89144v);
        }
        d dVar8 = this.f89145w;
        if (dVar8 != null) {
            int i18 = dVar8.f89117b;
            dVar5.i(N(str5)).g(i18);
            dVar5.f(this.f89145w.f89116a, 0, i18);
        }
        if (this.f89146x != 0) {
            dVar5.i(N(str2)).g(4);
            dVar5.i(this.f89146x).i(this.f89147y);
        }
        if ((this.f89137o & 131072) != 0) {
            dVar5.i(N(str)).g(0);
        }
        int i19 = this.f89137o;
        if ((i19 & 4096) != 0 && ((this.f89126d & 65535) < 49 || (i19 & 262144) != 0)) {
            dVar5.i(N("Synthetic")).g(0);
        }
        if (this.F != null) {
            dVar5.i(N("InnerClasses"));
            dVar5.g(this.F.f89117b + 2).i(this.E);
            d dVar9 = this.F;
            dVar5.f(dVar9.f89116a, 0, dVar9.f89117b);
        }
        if (this.f89148z != null) {
            dVar5.i(N("RuntimeVisibleAnnotations"));
            this.f89148z.h(dVar5);
        }
        if (this.A != null) {
            dVar5.i(N(str4));
            this.A.h(dVar5);
        }
        if (this.B != null) {
            dVar5.i(N(str3));
            this.B.h(dVar5);
        }
        if (this.C != null) {
            dVar5.i(N("RuntimeInvisibleTypeAnnotations"));
            this.C.h(dVar5);
        }
        c cVar2 = this.D;
        if (cVar2 != null) {
            dVar = dVar5;
            cVar2.c(this, null, 0, -1, -1, dVar);
        } else {
            dVar = dVar5;
        }
        if (!this.O) {
            return dVar.f89116a;
        }
        this.f89148z = null;
        this.A = null;
        this.D = null;
        this.E = 0;
        this.F = null;
        this.G = 0;
        this.H = null;
        this.I = null;
        this.J = null;
        this.K = null;
        this.L = null;
        this.M = false;
        this.N = true;
        this.O = false;
        new e(dVar.f89116a).m(this, 4);
        return O();
    }

    @Override // sk0.f
    public final void a(int i11, int i12, String str, String str2, String str3, String[] strArr) {
        this.f89126d = i11;
        this.f89137o = i12;
        this.f89138p = H(str);
        this.f89139q = str;
        if (str2 != null) {
            this.f89140r = N(str2);
        }
        this.f89141s = str3 == null ? 0 : H(str3);
        if (strArr == null || strArr.length <= 0) {
            return;
        }
        int length = strArr.length;
        this.f89142t = length;
        this.f89143u = new int[length];
        for (int i13 = 0; i13 < this.f89142t; i13++) {
            this.f89143u[i13] = H(strArr[i13]);
        }
    }

    @Override // sk0.f
    public final a b(String str, boolean z11) {
        d dVar = new d();
        dVar.i(N(str)).i(0);
        b bVar = new b(this, true, dVar, dVar, 2);
        if (z11) {
            bVar.f89111i = this.f89148z;
            this.f89148z = bVar;
        } else {
            bVar.f89111i = this.A;
            this.A = bVar;
        }
        return bVar;
    }

    @Override // sk0.f
    public final void c(c cVar) {
        cVar.f89115c = this.D;
        this.D = cVar;
    }

    @Override // sk0.f
    public final j e(int i11, String str, String str2, String str3, Object obj) {
        return new k(this, i11, str, str2, str3, obj);
    }

    @Override // sk0.f
    public final void f(String str, String str2, String str3, int i11) {
        if (this.F == null) {
            this.F = new d();
        }
        o oVarT = t(str);
        if (oVarT.f89206c == 0) {
            this.E++;
            this.F.i(oVarT.f89204a);
            this.F.i(str2 == null ? 0 : H(str2));
            this.F.i(str3 != null ? N(str3) : 0);
            this.F.i(i11);
            oVarT.f89206c = this.E;
        }
    }

    @Override // sk0.f
    public final q g(int i11, String str, String str2, String str3, String[] strArr) {
        return new r(this, i11, str, str2, str3, strArr, this.M, this.N);
    }

    @Override // sk0.f
    public final void h(String str, String str2, String str3) {
        this.f89146x = H(str);
        if (str2 == null || str3 == null) {
            return;
        }
        this.f89147y = M(str2, str3);
    }

    @Override // sk0.f
    public final void i(String str, String str2) {
        if (str != null) {
            this.f89144v = N(str);
        }
        if (str2 != null) {
            this.f89145w = new d().d(str2, 0, Integer.MAX_VALUE);
        }
    }

    @Override // sk0.f
    public final a j(int i11, u uVar, String str, boolean z11) {
        d dVar = new d();
        b.g(i11, uVar, dVar);
        dVar.i(N(str)).i(0);
        b bVar = new b(this, true, dVar, dVar, dVar.f89117b - 2);
        if (z11) {
            bVar.f89111i = this.B;
            this.B = bVar;
        } else {
            bVar.f89111i = this.C;
            this.C = bVar;
        }
        return bVar;
    }

    int l(int i11, int i12) {
        o oVar = this.f89132j;
        oVar.f89205b = 32;
        oVar.f89207d = ((long) i11) | (((long) i12) << 32);
        oVar.f89211h = (i11 + 32 + i12) & Integer.MAX_VALUE;
        o oVarY = y(oVar);
        if (oVarY == null) {
            o[] oVarArr = this.f89135m;
            String str = oVarArr[i11].f89208e;
            String str2 = oVarArr[i12].f89208e;
            this.f89132j.f89206c = D(G(str, str2));
            oVarY = new o(0, this.f89132j);
            C(oVarY);
        }
        return oVarY.f89206c;
    }

    int m(String str, int i11) {
        o oVar = this.f89131i;
        oVar.f89205b = 31;
        oVar.f89206c = i11;
        oVar.f89208e = str;
        oVar.f89211h = (str.hashCode() + 31 + i11) & Integer.MAX_VALUE;
        o oVarY = y(this.f89131i);
        if (oVarY == null) {
            oVarY = F(this.f89131i);
        }
        return oVarY.f89204a;
    }

    o n(double d11) {
        this.f89131i.a(d11);
        o oVarY = y(this.f89131i);
        if (oVarY != null) {
            return oVarY;
        }
        this.f89128f.e(6).h(this.f89131i.f89207d);
        o oVar = new o(this.f89127e, this.f89131i);
        this.f89127e += 2;
        C(oVar);
        return oVar;
    }

    o o(float f11) {
        this.f89131i.b(f11);
        o oVarY = y(this.f89131i);
        if (oVarY != null) {
            return oVarY;
        }
        this.f89128f.e(4).g(this.f89131i.f89206c);
        int i11 = this.f89127e;
        this.f89127e = i11 + 1;
        o oVar = new o(i11, this.f89131i);
        C(oVar);
        return oVar;
    }

    o p(int i11) {
        this.f89131i.c(i11);
        o oVarY = y(this.f89131i);
        if (oVarY != null) {
            return oVarY;
        }
        this.f89128f.e(3).g(i11);
        int i12 = this.f89127e;
        this.f89127e = i12 + 1;
        o oVar = new o(i12, this.f89131i);
        C(oVar);
        return oVar;
    }

    o q(int i11, String str, String str2, String str3) {
        int iL;
        this.f89134l.e(i11 + 20, str, str2, str3);
        o oVarY = y(this.f89134l);
        if (oVarY != null) {
            return oVarY;
        }
        if (i11 <= 4) {
            iL = J(str, str2, str3);
        } else {
            iL = L(str, str2, str3, i11 == 9);
        }
        B(15, i11, iL);
        int i12 = this.f89127e;
        this.f89127e = i12 + 1;
        o oVar = new o(i12, this.f89134l);
        C(oVar);
        return oVar;
    }

    o r(long j11) {
        this.f89131i.f(j11);
        o oVarY = y(this.f89131i);
        if (oVarY != null) {
            return oVarY;
        }
        this.f89128f.e(5).h(j11);
        o oVar = new o(this.f89127e, this.f89131i);
        this.f89127e += 2;
        C(oVar);
        return oVar;
    }

    o s(Object obj) {
        if (obj instanceof Integer) {
            return p(((Integer) obj).intValue());
        }
        if (obj instanceof Byte) {
            return p(((Byte) obj).intValue());
        }
        if (obj instanceof Character) {
            return p(((Character) obj).charValue());
        }
        if (obj instanceof Short) {
            return p(((Short) obj).intValue());
        }
        if (obj instanceof Boolean) {
            return p(((Boolean) obj).booleanValue() ? 1 : 0);
        }
        if (obj instanceof Float) {
            return o(((Float) obj).floatValue());
        }
        if (obj instanceof Long) {
            return r(((Long) obj).longValue());
        }
        if (obj instanceof Double) {
            return n(((Double) obj).doubleValue());
        }
        if (obj instanceof String) {
            return A((String) obj);
        }
        if (obj instanceof t) {
            t tVar = (t) obj;
            int iN = tVar.n();
            if (iN == 10) {
                return t(tVar.i());
            }
            String strG = tVar.g();
            return iN == 11 ? E(strG) : t(strG);
        }
        if (obj instanceof m) {
            m mVar = (m) obj;
            return q(mVar.f89194a, mVar.f89195b, mVar.f89196c, mVar.f89197d);
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("value ");
        stringBuffer.append(obj);
        throw new IllegalArgumentException(stringBuffer.toString());
    }

    o t(String str) {
        this.f89132j.e(7, str, null, null);
        o oVarY = y(this.f89132j);
        if (oVarY != null) {
            return oVarY;
        }
        this.f89128f.c(7, N(str));
        int i11 = this.f89127e;
        this.f89127e = i11 + 1;
        o oVar = new o(i11, this.f89132j);
        C(oVar);
        return oVar;
    }

    o u(String str, String str2) {
        this.f89132j.e(12, str, str2, null);
        o oVarY = y(this.f89132j);
        if (oVarY != null) {
            return oVarY;
        }
        z(12, N(str), N(str2));
        int i11 = this.f89127e;
        this.f89127e = i11 + 1;
        o oVar = new o(i11, this.f89132j);
        C(oVar);
        return oVar;
    }

    o v(String str, String str2, String str3) {
        this.f89133k.e(9, str, str2, str3);
        o oVarY = y(this.f89133k);
        if (oVarY != null) {
            return oVarY;
        }
        z(9, H(str), M(str2, str3));
        int i11 = this.f89127e;
        this.f89127e = i11 + 1;
        o oVar = new o(i11, this.f89133k);
        C(oVar);
        return oVar;
    }

    o w(String str, String str2, String str3, boolean z11) {
        int i11 = z11 ? 11 : 10;
        this.f89133k.e(i11, str, str2, str3);
        o oVarY = y(this.f89133k);
        if (oVarY != null) {
            return oVarY;
        }
        z(i11, H(str), M(str2, str3));
        int i12 = this.f89127e;
        this.f89127e = i12 + 1;
        o oVar = new o(i12, this.f89133k);
        C(oVar);
        return oVar;
    }

    o x(String str, String str2, m mVar, Object... objArr) {
        int i11;
        d dVar = this.H;
        if (dVar == null) {
            dVar = new d();
            this.H = dVar;
        }
        int i12 = dVar.f89117b;
        int iHashCode = mVar.hashCode();
        dVar.i(K(mVar.f89194a, mVar.f89195b, mVar.f89196c, mVar.f89197d));
        int length = objArr.length;
        dVar.i(length);
        for (Object obj : objArr) {
            iHashCode ^= obj.hashCode();
            dVar.i(I(obj));
        }
        byte[] bArr = dVar.f89116a;
        int i13 = (length + 2) << 1;
        int i14 = iHashCode & Integer.MAX_VALUE;
        o[] oVarArr = this.f89129g;
        o oVar = oVarArr[i14 % oVarArr.length];
        loop1: while (oVar != null) {
            if (oVar.f89205b == 33 && oVar.f89211h == i14) {
                int i15 = oVar.f89206c;
                for (int i16 = 0; i16 < i13; i16++) {
                    if (bArr[i12 + i16] != bArr[i15 + i16]) {
                        break;
                    }
                }
                break loop1;
            }
            oVar = oVar.f89212i;
        }
        if (oVar != null) {
            i11 = oVar.f89204a;
            dVar.f89117b = i12;
        } else {
            i11 = this.G;
            this.G = i11 + 1;
            o oVar2 = new o(i11);
            oVar2.d(i12, i14);
            C(oVar2);
        }
        this.f89133k.g(str, str2, i11);
        o oVarY = y(this.f89133k);
        if (oVarY != null) {
            return oVarY;
        }
        z(18, i11, M(str, str2));
        int i17 = this.f89127e;
        this.f89127e = i17 + 1;
        o oVar3 = new o(i17, this.f89133k);
        C(oVar3);
        return oVar3;
    }

    static /* synthetic */ void k() {
    }

    @Override // sk0.f
    public final void d() {
    }
}
