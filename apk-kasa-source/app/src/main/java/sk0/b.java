package sk0;

/* JADX INFO: loaded from: classes8.dex */
final class b extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f89105c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f89106d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f89107e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final d f89108f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final d f89109g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f89110h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    b f89111i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    b f89112j;

    b(g gVar, boolean z11, d dVar, d dVar2, int i11) {
        super(327680);
        this.f89105c = gVar;
        this.f89107e = z11;
        this.f89108f = dVar;
        this.f89109g = dVar2;
        this.f89110h = i11;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static void g(int r3, sk0.u r4, sk0.d r5) {
        /*
            int r0 = r3 >>> 24
            r1 = 1
            if (r0 == 0) goto L1f
            if (r0 == r1) goto L1f
            switch(r0) {
                case 19: goto L1b;
                case 20: goto L1b;
                case 21: goto L1b;
                case 22: goto L1f;
                default: goto La;
            }
        La:
            switch(r0) {
                case 71: goto L17;
                case 72: goto L17;
                case 73: goto L17;
                case 74: goto L17;
                case 75: goto L17;
                default: goto Ld;
            }
        Ld:
            r2 = 16776960(0xffff00, float:2.3509528E-38)
            r3 = r3 & r2
            int r3 = r3 >> 8
            r5.c(r0, r3)
            goto L24
        L17:
            r5.g(r3)
            goto L24
        L1b:
            r5.e(r0)
            goto L24
        L1f:
            int r3 = r3 >>> 16
            r5.i(r3)
        L24:
            if (r4 != 0) goto L2b
            r3 = 0
            r5.e(r3)
            goto L37
        L2b:
            byte[] r3 = r4.f89271a
            int r4 = r4.f89272b
            r0 = r3[r4]
            int r0 = r0 * 2
            int r0 = r0 + r1
            r5.f(r3, r4, r0)
        L37:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: sk0.b.g(int, sk0.u, sk0.d):void");
    }

    static void i(b[] bVarArr, int i11, d dVar) {
        int length = ((bVarArr.length - i11) * 2) + 1;
        int i12 = i11;
        while (true) {
            int iF = 0;
            if (i12 >= bVarArr.length) {
                break;
            }
            b bVar = bVarArr[i12];
            if (bVar != null) {
                iF = bVar.f();
            }
            length += iF;
            i12++;
        }
        dVar.g(length).e(bVarArr.length - i11);
        while (i11 < bVarArr.length) {
            b bVar2 = null;
            int i13 = 0;
            for (b bVar3 = bVarArr[i11]; bVar3 != null; bVar3 = bVar3.f89111i) {
                i13++;
                bVar3.d();
                bVar3.f89112j = bVar2;
                bVar2 = bVar3;
            }
            dVar.i(i13);
            while (bVar2 != null) {
                d dVar2 = bVar2.f89108f;
                dVar.f(dVar2.f89116a, 0, dVar2.f89117b);
                bVar2 = bVar2.f89112j;
            }
            i11++;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // sk0.a
    public void a(String str, Object obj) {
        int i11;
        d dVar;
        int iN;
        this.f89106d++;
        if (this.f89107e) {
            this.f89108f.i(this.f89105c.N(str));
        }
        if (obj instanceof String) {
            dVar = this.f89108f;
            iN = this.f89105c.N((String) obj);
            i11 = 115;
        } else {
            i11 = 66;
            if (obj instanceof Byte) {
                dVar = this.f89108f;
                iN = this.f89105c.p(((Byte) obj).byteValue()).f89204a;
            } else {
                if (obj instanceof Boolean) {
                    this.f89108f.c(90, this.f89105c.p(((Boolean) obj).booleanValue() ? 1 : 0).f89204a);
                    return;
                }
                if (obj instanceof Character) {
                    this.f89108f.c(67, this.f89105c.p(((Character) obj).charValue()).f89204a);
                    return;
                }
                if (obj instanceof Short) {
                    this.f89108f.c(83, this.f89105c.p(((Short) obj).shortValue()).f89204a);
                    return;
                }
                if (!(obj instanceof t)) {
                    int i12 = 0;
                    if (obj instanceof byte[]) {
                        byte[] bArr = (byte[]) obj;
                        this.f89108f.c(91, bArr.length);
                        while (i12 < bArr.length) {
                            this.f89108f.c(66, this.f89105c.p(bArr[i12]).f89204a);
                            i12++;
                        }
                        return;
                    }
                    if (obj instanceof boolean[]) {
                        boolean[] zArr = (boolean[]) obj;
                        this.f89108f.c(91, zArr.length);
                        while (i12 < zArr.length) {
                            this.f89108f.c(90, this.f89105c.p(zArr[i12] ? 1 : 0).f89204a);
                            i12++;
                        }
                        return;
                    }
                    if (obj instanceof short[]) {
                        short[] sArr = (short[]) obj;
                        this.f89108f.c(91, sArr.length);
                        while (i12 < sArr.length) {
                            this.f89108f.c(83, this.f89105c.p(sArr[i12]).f89204a);
                            i12++;
                        }
                        return;
                    }
                    if (obj instanceof char[]) {
                        char[] cArr = (char[]) obj;
                        this.f89108f.c(91, cArr.length);
                        while (i12 < cArr.length) {
                            this.f89108f.c(67, this.f89105c.p(cArr[i12]).f89204a);
                            i12++;
                        }
                        return;
                    }
                    if (obj instanceof int[]) {
                        int[] iArr = (int[]) obj;
                        this.f89108f.c(91, iArr.length);
                        while (i12 < iArr.length) {
                            this.f89108f.c(73, this.f89105c.p(iArr[i12]).f89204a);
                            i12++;
                        }
                        return;
                    }
                    if (obj instanceof long[]) {
                        long[] jArr = (long[]) obj;
                        this.f89108f.c(91, jArr.length);
                        while (i12 < jArr.length) {
                            this.f89108f.c(74, this.f89105c.r(jArr[i12]).f89204a);
                            i12++;
                        }
                        return;
                    }
                    if (obj instanceof float[]) {
                        float[] fArr = (float[]) obj;
                        this.f89108f.c(91, fArr.length);
                        while (i12 < fArr.length) {
                            this.f89108f.c(70, this.f89105c.o(fArr[i12]).f89204a);
                            i12++;
                        }
                        return;
                    }
                    if (!(obj instanceof double[])) {
                        o oVarS = this.f89105c.s(obj);
                        this.f89108f.c(".s.IFJDCS".charAt(oVarS.f89205b), oVarS.f89204a);
                        return;
                    }
                    double[] dArr = (double[]) obj;
                    this.f89108f.c(91, dArr.length);
                    while (i12 < dArr.length) {
                        this.f89108f.c(68, this.f89105c.n(dArr[i12]).f89204a);
                        i12++;
                    }
                    return;
                }
                dVar = this.f89108f;
                iN = this.f89105c.N(((t) obj).g());
                i11 = 99;
            }
        }
        dVar.c(i11, iN);
    }

    @Override // sk0.a
    public a b(String str, String str2) {
        this.f89106d++;
        if (this.f89107e) {
            this.f89108f.i(this.f89105c.N(str));
        }
        this.f89108f.c(64, this.f89105c.N(str2)).i(0);
        g gVar = this.f89105c;
        d dVar = this.f89108f;
        return new b(gVar, true, dVar, dVar, dVar.f89117b - 2);
    }

    @Override // sk0.a
    public a c(String str) {
        this.f89106d++;
        if (this.f89107e) {
            this.f89108f.i(this.f89105c.N(str));
        }
        this.f89108f.c(91, 0);
        g gVar = this.f89105c;
        d dVar = this.f89108f;
        return new b(gVar, false, dVar, dVar, dVar.f89117b - 2);
    }

    @Override // sk0.a
    public void d() {
        d dVar = this.f89109g;
        if (dVar != null) {
            byte[] bArr = dVar.f89116a;
            int i11 = this.f89110h;
            int i12 = this.f89106d;
            bArr[i11] = (byte) (i12 >>> 8);
            bArr[i11 + 1] = (byte) i12;
        }
    }

    @Override // sk0.a
    public void e(String str, String str2, String str3) {
        this.f89106d++;
        if (this.f89107e) {
            this.f89108f.i(this.f89105c.N(str));
        }
        this.f89108f.c(101, this.f89105c.N(str2)).i(this.f89105c.N(str3));
    }

    int f() {
        int i11 = 0;
        for (b bVar = this; bVar != null; bVar = bVar.f89111i) {
            i11 += bVar.f89108f.f89117b;
        }
        return i11;
    }

    void h(d dVar) {
        int i11 = 2;
        int i12 = 0;
        b bVar = null;
        for (b bVar2 = this; bVar2 != null; bVar2 = bVar2.f89111i) {
            i12++;
            i11 += bVar2.f89108f.f89117b;
            bVar2.d();
            bVar2.f89112j = bVar;
            bVar = bVar2;
        }
        dVar.g(i11);
        dVar.i(i12);
        while (bVar != null) {
            d dVar2 = bVar.f89108f;
            dVar.f(dVar2.f89116a, 0, dVar2.f89117b);
            bVar = bVar.f89112j;
        }
    }
}
