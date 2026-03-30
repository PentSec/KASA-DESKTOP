package sk0;

import androidx.databinding.library.baseAdapters.BR;

/* JADX INFO: loaded from: classes8.dex */
class r extends q {
    private d A;
    private int B;
    private int[] C;
    private int[] D;
    private int E;
    private n F;
    private n G;
    private int H;
    private d I;
    private int J;
    private d K;
    private int L;
    private d M;
    private int N;
    private d O;
    private int P;
    private b Q;
    private b R;
    private c S;
    private boolean T;
    private int U;
    private final int V;
    private p W;
    private p X;
    private p Y;
    private int Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private int f89226a0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final g f89227c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f89228d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f89229e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f89230f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f89231g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    String f89232h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f89233i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    int f89234j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f89235k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int[] f89236l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private d f89237m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private b f89238n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private b f89239o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private b f89240p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private b f89241q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private b[] f89242r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private b[] f89243s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f89244t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private c f89245u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private d f89246v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f89247w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f89248x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f89249y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f89250z;

    r(g gVar, int i11, String str, String str2, String str3, String[] strArr, boolean z11, boolean z12) {
        super(327680);
        this.f89246v = new d();
        if (gVar.K == null) {
            gVar.K = this;
        } else {
            gVar.L.f89225b = this;
        }
        gVar.L = this;
        this.f89227c = gVar;
        this.f89228d = i11;
        if ("<init>".equals(str)) {
            this.f89228d |= 524288;
        }
        this.f89229e = gVar.N(str);
        this.f89230f = gVar.N(str2);
        this.f89231g = str2;
        this.f89232h = str3;
        if (strArr != null && strArr.length > 0) {
            int length = strArr.length;
            this.f89235k = length;
            this.f89236l = new int[length];
            for (int i12 = 0; i12 < this.f89235k; i12++) {
                this.f89236l[i12] = gVar.H(strArr[i12]);
            }
        }
        this.V = z12 ? 0 : z11 ? 1 : 2;
        if (z11 || z12) {
            int iF = t.f(this.f89231g) >> 2;
            iF = (i11 & 8) != 0 ? iF - 1 : iF;
            this.f89248x = iF;
            this.f89249y = iF;
            p pVar = new p();
            this.W = pVar;
            pVar.f89213a |= 8;
            n(pVar);
        }
    }

    private int G(int i11, int i12, int i13) {
        int i14 = i12 + 3 + i13;
        int[] iArr = this.D;
        if (iArr == null || iArr.length < i14) {
            this.D = new int[i14];
        }
        int[] iArr2 = this.D;
        iArr2[0] = i11;
        iArr2[1] = i12;
        iArr2[2] = i13;
        return 3;
    }

    static int H(byte[] bArr, int i11) {
        return (bArr[i11 + 3] & 255) | ((bArr[i11] & 255) << 24) | ((bArr[i11 + 1] & 255) << 16) | ((bArr[i11 + 2] & 255) << 8);
    }

    static int I(int[] iArr, int[] iArr2, int i11, int i12) {
        int i13 = i12 - i11;
        for (int i14 = 0; i14 < iArr.length; i14++) {
            int i15 = iArr[i14];
            if (i11 < i15 && i15 <= i12) {
                i13 += iArr2[i14];
            } else if (i12 < i15 && i15 <= i11) {
                i13 -= iArr2[i14];
            }
        }
        return i13;
    }

    private void J(int i11, int i12) {
        char c11;
        d dVarE;
        int iH;
        while (i11 < i12) {
            int i13 = this.D[i11];
            int i14 = (-268435456) & i13;
            if (i14 == 0) {
                int i15 = i13 & 1048575;
                int i16 = i13 & 267386880;
                if (i16 == 24117248) {
                    dVarE = this.A.e(7);
                    g gVar = this.f89227c;
                    iH = gVar.H(gVar.f89135m[i15].f89208e);
                } else if (i16 != 25165824) {
                    this.A.e(i15);
                    i11++;
                } else {
                    dVarE = this.A.e(8);
                    iH = this.f89227c.f89135m[i15].f89206c;
                }
            } else {
                StringBuffer stringBuffer = new StringBuffer();
                int i17 = i14 >> 28;
                while (true) {
                    int i18 = i17 - 1;
                    if (i17 > 0) {
                        stringBuffer.append('[');
                        i17 = i18;
                    } else {
                        if ((i13 & 267386880) == 24117248) {
                            stringBuffer.append('L');
                            stringBuffer.append(this.f89227c.f89135m[i13 & 1048575].f89208e);
                            c11 = ';';
                        } else {
                            int i19 = i13 & 15;
                            if (i19 == 1) {
                                c11 = 'I';
                            } else if (i19 == 2) {
                                c11 = 'F';
                            } else if (i19 != 3) {
                                switch (i19) {
                                    case 9:
                                        c11 = 'Z';
                                        break;
                                    case 10:
                                        c11 = 'B';
                                        break;
                                    case 11:
                                        c11 = 'C';
                                        break;
                                    case 12:
                                        c11 = 'S';
                                        break;
                                    default:
                                        c11 = 'J';
                                        break;
                                }
                            } else {
                                c11 = 'D';
                            }
                        }
                        stringBuffer.append(c11);
                        dVarE = this.A.e(7);
                        iH = this.f89227c.H(stringBuffer.toString());
                    }
                }
            }
            dVarE.i(iH);
            i11++;
        }
    }

    private void K(int i11, p pVar) {
        i iVar = new i();
        iVar.f89169a = i11;
        iVar.f89170b = pVar;
        p pVar2 = this.Y;
        iVar.f89171c = pVar2.f89222j;
        pVar2.f89222j = iVar;
    }

    private void L(Object obj) {
        d dVarE;
        int iH;
        if (obj instanceof String) {
            dVarE = this.A.e(7);
            iH = this.f89227c.H((String) obj);
        } else if (obj instanceof Integer) {
            this.A.e(((Integer) obj).intValue());
            return;
        } else {
            dVarE = this.A.e(8);
            iH = ((p) obj).f89215c;
        }
        dVarE.i(iH);
    }

    private void N(p pVar, p[] pVarArr) {
        p pVar2 = this.Y;
        if (pVar2 != null) {
            if (this.V == 0) {
                pVar2.f89220h.f(BR.relayEventSubject, 0, null, null);
                K(0, pVar);
                pVar.a().f89213a |= 16;
                for (int i11 = 0; i11 < pVarArr.length; i11++) {
                    K(0, pVarArr[i11]);
                    pVarArr[i11].a().f89213a |= 16;
                }
            } else {
                int i12 = this.Z - 1;
                this.Z = i12;
                K(i12, pVar);
                for (p pVar3 : pVarArr) {
                    K(this.Z, pVar3);
                }
            }
            W();
        }
    }

    static void O(byte[] bArr, int i11, int i12) {
        bArr[i11] = (byte) (i12 >>> 8);
        bArr[i11 + 1] = (byte) i12;
    }

    static void P(int[] iArr, int[] iArr2, p pVar) {
        if ((pVar.f89213a & 4) == 0) {
            pVar.f89215c = I(iArr, iArr2, 0, pVar.f89215c);
            pVar.f89213a |= 4;
        }
    }

    static short Q(byte[] bArr, int i11) {
        return (short) ((bArr[i11 + 1] & 255) | ((bArr[i11] & 255) << 8));
    }

    private void R() {
        if (this.C != null) {
            if (this.A == null) {
                this.A = new d();
            }
            U();
            this.f89250z++;
        }
        this.C = this.D;
        this.D = null;
    }

    private void S(l lVar) {
        int[] iArr = lVar.f89187b;
        int[] iArr2 = lVar.f89188c;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        while (i12 < iArr.length) {
            int i15 = iArr[i12];
            i14++;
            if (i15 != 16777216) {
                i13 += i14;
                i14 = 0;
            }
            if (i15 == 16777220 || i15 == 16777219) {
                i12++;
            }
            i12++;
        }
        int i16 = 0;
        int i17 = 0;
        while (i16 < iArr2.length) {
            int i18 = iArr2[i16];
            i17++;
            if (i18 == 16777220 || i18 == 16777219) {
                i16++;
            }
            i16++;
        }
        int iG = G(lVar.f89186a.f89215c, i13, i17);
        int i19 = 0;
        while (i13 > 0) {
            int i21 = iArr[i19];
            int i22 = iG + 1;
            this.D[iG] = i21;
            if (i21 == 16777220 || i21 == 16777219) {
                i19++;
            }
            i19++;
            i13--;
            iG = i22;
        }
        while (i11 < iArr2.length) {
            int i23 = iArr2[i11];
            int i24 = iG + 1;
            this.D[iG] = i23;
            if (i23 == 16777220 || i23 == 16777219) {
                i11++;
            }
            i11++;
            iG = i24;
        }
        R();
    }

    static int T(byte[] bArr, int i11) {
        return (bArr[i11 + 1] & 255) | ((bArr[i11] & 255) << 8);
    }

    private void U() {
        int i11;
        char c11;
        d dVarE;
        int[] iArr = this.D;
        int i12 = iArr[1];
        int i13 = iArr[2];
        int i14 = 0;
        if ((this.f89227c.f89126d & 65535) < 50) {
            this.A.i(iArr[0]).i(i12);
            int i15 = i12 + 3;
            J(3, i15);
            this.A.i(i13);
            J(i15, i13 + i15);
            return;
        }
        int[] iArr2 = this.C;
        int i16 = iArr2[1];
        int i17 = this.f89250z == 0 ? iArr[0] : (iArr[0] - iArr2[0]) - 1;
        if (i13 == 0) {
            i11 = i12 - i16;
            switch (i11) {
                case -3:
                case -2:
                case -1:
                    i16 = i12;
                    c11 = 248;
                    break;
                case 0:
                    c11 = i17 >= 64 ? (char) 251 : (char) 0;
                    break;
                case 1:
                case 2:
                case 3:
                    c11 = 252;
                    break;
                default:
                    c11 = 255;
                    break;
            }
        } else if (i12 == i16 && i13 == 1) {
            c11 = i17 < 63 ? '@' : (char) 247;
            i11 = 0;
        } else {
            i11 = 0;
            c11 = 255;
        }
        if (c11 != 255) {
            int i18 = 3;
            while (true) {
                if (i14 < i16) {
                    if (this.D[i18] != this.C[i18]) {
                        c11 = 255;
                    } else {
                        i18++;
                        i14++;
                    }
                }
            }
        }
        if (c11 == 0) {
            this.A.e(i17);
            return;
        }
        if (c11 == '@') {
            this.A.e(i17 + 64);
        } else {
            if (c11 != 247) {
                if (c11 == 248) {
                    dVarE = this.A.e(i11 + 251);
                } else {
                    if (c11 != 251) {
                        if (c11 == 252) {
                            this.A.e(i11 + 251).i(i17);
                            J(i16 + 3, i12 + 3);
                            return;
                        }
                        this.A.e(255).i(i17).i(i12);
                        int i19 = i12 + 3;
                        J(3, i19);
                        this.A.i(i13);
                        J(i19, i13 + i19);
                        return;
                    }
                    dVarE = this.A.e(251);
                }
                dVarE.i(i17);
                return;
            }
            this.A.e(247).i(i17);
        }
        J(i12 + 3, i12 + 4);
    }

    private void V() {
        int i11;
        char c11;
        int iQ;
        int i12;
        int iQ2;
        int i13;
        int i14;
        d dVar = this.f89246v;
        byte[] bArr = dVar.f89116a;
        int[] iArr = new int[0];
        int[] iArr2 = new int[0];
        boolean[] zArr = new boolean[dVar.f89117b];
        int i15 = 3;
        do {
            if (i15 == 3) {
                i15 = 2;
            }
            int iH = 0;
            while (true) {
                int length = bArr.length;
                i11 = BR.viewChangeEventSubject;
                c11 = 132;
                if (iH < length) {
                    int i16 = bArr[iH] & 255;
                    switch (g.P[i16]) {
                        case 0:
                        case 4:
                            iH++;
                            i13 = 0;
                            break;
                        case 1:
                        case 3:
                        case 11:
                            iH += 2;
                            i13 = 0;
                            break;
                        case 2:
                        case 5:
                        case 6:
                        case 12:
                        case 13:
                            iH += 3;
                            i13 = 0;
                            break;
                        case 7:
                        case 8:
                        case 10:
                            iH += 5;
                            i13 = 0;
                            break;
                        case 9:
                            if (i16 > 201) {
                                i16 = i16 < 218 ? i16 - 49 : i16 - 20;
                                iQ2 = T(bArr, iH + 1);
                            } else {
                                iQ2 = Q(bArr, iH + 1);
                            }
                            int I = I(iArr, iArr2, iH, iQ2 + iH);
                            if ((I < -32768 || I > 32767) && !zArr[iH]) {
                                int i17 = (i16 == 167 || i16 == 168) ? 2 : 5;
                                zArr[iH] = true;
                                i13 = i17;
                            } else {
                                i13 = 0;
                            }
                            iH += 3;
                            break;
                        case 14:
                            if (i15 == 1) {
                                i14 = -(I(iArr, iArr2, 0, iH) & 3);
                            } else if (zArr[iH]) {
                                i13 = 0;
                                int i18 = (iH + 4) - (iH & 3);
                                iH = i18 + (((H(bArr, i18 + 8) - H(bArr, i18 + 4)) + 1) * 4) + 12;
                            } else {
                                i14 = iH & 3;
                                zArr[iH] = true;
                            }
                            i13 = i14;
                            int i182 = (iH + 4) - (iH & 3);
                            iH = i182 + (((H(bArr, i182 + 8) - H(bArr, i182 + 4)) + 1) * 4) + 12;
                            break;
                        case 15:
                            if (i15 == 1) {
                                i13 = -(I(iArr, iArr2, 0, iH) & 3);
                            } else if (zArr[iH]) {
                                i13 = 0;
                            } else {
                                i13 = iH & 3;
                                zArr[iH] = true;
                            }
                            int i19 = (iH + 4) - (iH & 3);
                            iH = i19 + (H(bArr, i19 + 4) * 8) + 8;
                            break;
                        case 17:
                            if ((bArr[iH + 1] & 255) == 132) {
                                iH += 6;
                            }
                            i13 = 0;
                        case 16:
                        default:
                            iH += 4;
                            i13 = 0;
                            break;
                    }
                    if (i13 != 0) {
                        int[] iArr3 = new int[iArr.length + 1];
                        int[] iArr4 = new int[iArr2.length + 1];
                        System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                        System.arraycopy(iArr2, 0, iArr4, 0, iArr2.length);
                        iArr3[iArr.length] = iH;
                        iArr4[iArr2.length] = i13;
                        if (i13 > 0) {
                            i15 = 3;
                        }
                        iArr = iArr3;
                        iArr2 = iArr4;
                    }
                } else if (i15 < 3) {
                    i15--;
                }
            }
        } while (i15 != 0);
        d dVar2 = new d(this.f89246v.f89117b);
        int i21 = 0;
        while (i21 < this.f89246v.f89117b) {
            int i22 = bArr[i21] & 255;
            switch (g.P[i22]) {
                case 0:
                case 4:
                    dVar2.e(i22);
                    i21++;
                    break;
                case 1:
                case 3:
                case 11:
                    dVar2.f(bArr, i21, 2);
                    i21 += 2;
                    break;
                case 2:
                case 5:
                case 6:
                case 12:
                case 13:
                    dVar2.f(bArr, i21, 3);
                    i21 += 3;
                    break;
                case 7:
                case 8:
                    dVar2.f(bArr, i21, 5);
                    i21 += 5;
                    break;
                case 9:
                    if (i22 > 201) {
                        i22 = i22 < i11 ? i22 - 49 : i22 - 20;
                        iQ = T(bArr, i21 + 1);
                    } else {
                        iQ = Q(bArr, i21 + 1);
                    }
                    int I2 = I(iArr, iArr2, i21, iQ + i21);
                    if (zArr[i21]) {
                        if (i22 == 167) {
                            dVar2.e(200);
                        } else if (i22 == 168) {
                            dVar2.e(BR.supportLanguage);
                        } else {
                            dVar2.e(i22 <= 166 ? ((i22 + 1) ^ 1) - 1 : i22 ^ 1);
                            dVar2.i(8);
                            dVar2.e(200);
                            I2 -= 3;
                        }
                        dVar2.g(I2);
                    } else {
                        dVar2.e(i22);
                        dVar2.i(I2);
                    }
                    i21 += 3;
                    break;
                case 10:
                    int I3 = I(iArr, iArr2, i21, H(bArr, i21 + 1) + i21);
                    dVar2.e(i22);
                    dVar2.g(I3);
                    i21 += 5;
                    break;
                case 14:
                    int i23 = (i21 + 4) - (i21 & 3);
                    dVar2.e(BR.recordDuration);
                    dVar2.f(null, 0, (4 - (dVar2.f89117b % 4)) % 4);
                    int iH2 = H(bArr, i23) + i21;
                    int i24 = i23 + 4;
                    dVar2.g(I(iArr, iArr2, i21, iH2));
                    int iH3 = H(bArr, i24);
                    int i25 = i24 + 4;
                    dVar2.g(iH3);
                    i12 = i25 + 4;
                    dVar2.g(H(bArr, i12 - 4));
                    for (int iH4 = (H(bArr, i25) - iH3) + 1; iH4 > 0; iH4--) {
                        int iH5 = H(bArr, i12) + i21;
                        i12 += 4;
                        dVar2.g(I(iArr, iArr2, i21, iH5));
                    }
                    i21 = i12;
                    break;
                case 15:
                    int i26 = (i21 + 4) - (i21 & 3);
                    dVar2.e(BR.relayEventSubject);
                    dVar2.f(null, 0, (4 - (dVar2.f89117b % 4)) % 4);
                    int iH6 = H(bArr, i26) + i21;
                    int i27 = i26 + 4;
                    dVar2.g(I(iArr, iArr2, i21, iH6));
                    int iH7 = H(bArr, i27);
                    i12 = i27 + 4;
                    dVar2.g(iH7);
                    while (iH7 > 0) {
                        dVar2.g(H(bArr, i12));
                        int i28 = i12 + 4;
                        int iH8 = H(bArr, i28) + i21;
                        i12 = i28 + 4;
                        dVar2.g(I(iArr, iArr2, i21, iH8));
                        iH7--;
                    }
                    i21 = i12;
                    break;
                case 16:
                default:
                    dVar2.f(bArr, i21, 4);
                    i21 += 4;
                    break;
                case 17:
                    if ((bArr[i21 + 1] & 255) == c11) {
                        dVar2.f(bArr, i21, 6);
                        i21 += 6;
                    } else {
                        dVar2.f(bArr, i21, 4);
                        i21 += 4;
                    }
                    break;
            }
            i11 = BR.viewChangeEventSubject;
            c11 = 132;
        }
        if (this.V == 0) {
            for (p pVar = this.W; pVar != null; pVar = pVar.f89221i) {
                int i29 = pVar.f89215c - 3;
                if (i29 >= 0 && zArr[i29]) {
                    pVar.f89213a |= 16;
                }
                P(iArr, iArr2, pVar);
            }
            int i31 = 0;
            while (true) {
                o[] oVarArr = this.f89227c.f89135m;
                if (i31 < oVarArr.length) {
                    o oVar = oVarArr[i31];
                    if (oVar != null && oVar.f89205b == 31) {
                        oVar.f89206c = I(iArr, iArr2, 0, oVar.f89206c);
                    }
                    i31++;
                }
            }
        } else if (this.f89250z > 0) {
            this.f89227c.O = true;
        }
        for (n nVar = this.F; nVar != null; nVar = nVar.f89203f) {
            P(iArr, iArr2, nVar.f89198a);
            P(iArr, iArr2, nVar.f89199b);
            P(iArr, iArr2, nVar.f89200c);
        }
        int i32 = 0;
        while (i32 < 2) {
            d dVar3 = i32 == 0 ? this.K : this.M;
            if (dVar3 != null) {
                byte[] bArr2 = dVar3.f89116a;
                for (int i33 = 0; i33 < dVar3.f89117b; i33 += 10) {
                    int iT = T(bArr2, i33);
                    int I4 = I(iArr, iArr2, 0, iT);
                    O(bArr2, i33, I4);
                    int i34 = i33 + 2;
                    O(bArr2, i34, I(iArr, iArr2, 0, iT + T(bArr2, i34)) - I4);
                }
            }
            i32++;
        }
        d dVar4 = this.O;
        if (dVar4 != null) {
            byte[] bArr3 = dVar4.f89116a;
            for (int i35 = 0; i35 < this.O.f89117b; i35 += 4) {
                O(bArr3, i35, I(iArr, iArr2, 0, T(bArr3, i35)));
            }
        }
        for (c cVar = this.S; cVar != null; cVar = cVar.f89115c) {
            p[] pVarArrD = cVar.d();
            if (pVarArrD != null) {
                for (int length2 = pVarArrD.length - 1; length2 >= 0; length2--) {
                    P(iArr, iArr2, pVarArrD[length2]);
                }
            }
        }
        this.f89246v = dVar2;
    }

    private void W() {
        if (this.V == 0) {
            p pVar = new p();
            l lVar = new l();
            pVar.f89220h = lVar;
            lVar.f89186a = pVar;
            d dVar = this.f89246v;
            pVar.g(this, dVar.f89117b, dVar.f89116a);
            this.X.f89221i = pVar;
            this.X = pVar;
        } else {
            this.Y.f89219g = this.f89226a0;
        }
        this.Y = null;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:25:0x005a. Please report as an issue. */
    private void X() {
        int i11;
        int i12;
        int i13;
        int iG = G(0, this.f89231g.length() + 1, 0);
        int i14 = this.f89228d;
        if ((i14 & 8) == 0) {
            if ((i14 & 524288) == 0) {
                int[] iArr = this.D;
                i13 = iG + 1;
                g gVar = this.f89227c;
                iArr[iG] = gVar.D(gVar.f89139q) | 24117248;
            } else {
                i13 = iG + 1;
                this.D[iG] = 6;
            }
            iG = i13;
        }
        int i15 = 1;
        while (true) {
            int i16 = i15 + 1;
            char cCharAt = this.f89231g.charAt(i15);
            if (cCharAt == 'F') {
                i11 = iG + 1;
                this.D[iG] = 2;
            } else if (cCharAt != 'L') {
                if (cCharAt != 'S' && cCharAt != 'I') {
                    if (cCharAt == 'J') {
                        i11 = iG + 1;
                        this.D[iG] = 4;
                    } else if (cCharAt != 'Z') {
                        if (cCharAt != '[') {
                            switch (cCharAt) {
                                case 'D':
                                    i12 = iG + 1;
                                    this.D[iG] = 3;
                                    break;
                            }
                            this.D[1] = iG - 3;
                            R();
                            return;
                        }
                        while (this.f89231g.charAt(i16) == '[') {
                            i16++;
                        }
                        if (this.f89231g.charAt(i16) == 'L') {
                            do {
                                i16++;
                            } while (this.f89231g.charAt(i16) != ';');
                        }
                        i12 = iG + 1;
                        i16++;
                        this.D[iG] = this.f89227c.D(this.f89231g.substring(i15, i16)) | 24117248;
                        i15 = i16;
                        iG = i12;
                    }
                }
                i11 = iG + 1;
                this.D[iG] = 1;
            } else {
                int i17 = i16;
                while (this.f89231g.charAt(i17) != ';') {
                    i17++;
                }
                this.D[iG] = this.f89227c.D(this.f89231g.substring(i16, i17)) | 24117248;
                iG++;
                i15 = i17 + 1;
            }
            iG = i11;
            i15 = i16;
        }
    }

    @Override // sk0.q
    public a A(int i11, u uVar, String str, boolean z11) {
        d dVar = new d();
        b.g(i11, uVar, dVar);
        dVar.i(this.f89227c.N(str)).i(0);
        b bVar = new b(this.f89227c, true, dVar, dVar, dVar.f89117b - 2);
        if (z11) {
            bVar.f89111i = this.Q;
            this.Q = bVar;
        } else {
            bVar.f89111i = this.R;
            this.R = bVar;
        }
        return bVar;
    }

    @Override // sk0.q
    public void B(p pVar, p pVar2, p pVar3, String str) {
        this.E++;
        n nVar = new n();
        nVar.f89198a = pVar;
        nVar.f89199b = pVar2;
        nVar.f89200c = pVar3;
        nVar.f89201d = str;
        nVar.f89202e = str != null ? this.f89227c.H(str) : 0;
        n nVar2 = this.G;
        if (nVar2 == null) {
            this.F = nVar;
        } else {
            nVar2.f89203f = nVar;
        }
        this.G = nVar;
    }

    @Override // sk0.q
    public a C(int i11, u uVar, String str, boolean z11) {
        d dVar = new d();
        b.g(i11, uVar, dVar);
        dVar.i(this.f89227c.N(str)).i(0);
        b bVar = new b(this.f89227c, true, dVar, dVar, dVar.f89117b - 2);
        if (z11) {
            bVar.f89111i = this.f89240p;
            this.f89240p = bVar;
        } else {
            bVar.f89111i = this.f89241q;
            this.f89241q = bVar;
        }
        return bVar;
    }

    @Override // sk0.q
    public void D(int i11, String str) {
        this.P = this.f89246v.f89117b;
        o oVarT = this.f89227c.t(str);
        p pVar = this.Y;
        if (pVar != null) {
            if (this.V == 0) {
                pVar.f89220h.f(i11, this.f89246v.f89117b, this.f89227c, oVarT);
            } else if (i11 == 187) {
                int i12 = this.Z + 1;
                if (i12 > this.f89226a0) {
                    this.f89226a0 = i12;
                }
                this.Z = i12;
            }
        }
        this.f89246v.c(i11, oVarT.f89204a);
    }

    @Override // sk0.q
    public void E(int i11, int i12) {
        this.P = this.f89246v.f89117b;
        p pVar = this.Y;
        if (pVar != null) {
            if (this.V == 0) {
                pVar.f89220h.f(i11, i12, null, null);
            } else if (i11 == 169) {
                pVar.f89213a |= 256;
                pVar.f89218f = this.Z;
                W();
            } else {
                int i13 = this.Z + l.f89185i[i11];
                if (i13 > this.f89226a0) {
                    this.f89226a0 = i13;
                }
                this.Z = i13;
            }
        }
        if (this.V != 2) {
            int i14 = (i11 == 22 || i11 == 24 || i11 == 55 || i11 == 57) ? i12 + 2 : i12 + 1;
            if (i14 > this.f89248x) {
                this.f89248x = i14;
            }
        }
        if (i12 >= 4 || i11 == 169) {
            d dVar = this.f89246v;
            if (i12 >= 256) {
                dVar.e(BR.stopTrackingListener).c(i11, i12);
            } else {
                dVar.a(i11, i12);
            }
        } else {
            this.f89246v.e((i11 < 54 ? ((i11 - 21) << 2) + 26 : ((i11 - 54) << 2) + 59) + i12);
        }
        if (i11 < 54 || this.V != 0 || this.E <= 0) {
            return;
        }
        n(new p());
    }

    final int F() {
        int length;
        if (this.f89233i != 0) {
            return this.f89234j + 6;
        }
        int i11 = this.f89246v.f89117b;
        if (i11 <= 0) {
            length = 8;
        } else {
            if (i11 > 65536) {
                throw new RuntimeException("Method code too large!");
            }
            this.f89227c.N("Code");
            length = this.f89246v.f89117b + 18 + (this.E * 8) + 8;
            if (this.K != null) {
                this.f89227c.N("LocalVariableTable");
                length += this.K.f89117b + 8;
            }
            if (this.M != null) {
                this.f89227c.N("LocalVariableTypeTable");
                length += this.M.f89117b + 8;
            }
            if (this.O != null) {
                this.f89227c.N("LineNumberTable");
                length += this.O.f89117b + 8;
            }
            if (this.A != null) {
                g gVar = this.f89227c;
                gVar.N((gVar.f89126d & 65535) >= 50 ? "StackMapTable" : "StackMap");
                length += this.A.f89117b + 8;
            }
            if (this.Q != null) {
                this.f89227c.N("RuntimeVisibleTypeAnnotations");
                length += this.Q.f() + 8;
            }
            if (this.R != null) {
                this.f89227c.N("RuntimeInvisibleTypeAnnotations");
                length += this.R.f() + 8;
            }
            c cVar = this.S;
            if (cVar != null) {
                g gVar2 = this.f89227c;
                d dVar = this.f89246v;
                length += cVar.b(gVar2, dVar.f89116a, dVar.f89117b, this.f89247w, this.f89248x);
            }
        }
        if (this.f89235k > 0) {
            this.f89227c.N("Exceptions");
            length += (this.f89235k * 2) + 8;
        }
        int i12 = this.f89228d;
        if ((i12 & 4096) != 0) {
            g gVar3 = this.f89227c;
            if ((65535 & gVar3.f89126d) < 49 || (262144 & i12) != 0) {
                gVar3.N("Synthetic");
                length += 6;
            }
        }
        if ((this.f89228d & 131072) != 0) {
            this.f89227c.N("Deprecated");
            length += 6;
        }
        if (this.f89232h != null) {
            this.f89227c.N("Signature");
            this.f89227c.N(this.f89232h);
            length += 8;
        }
        if (this.I != null) {
            this.f89227c.N("MethodParameters");
            length += this.I.f89117b + 7;
        }
        if (this.f89237m != null) {
            this.f89227c.N("AnnotationDefault");
            length += this.f89237m.f89117b + 6;
        }
        if (this.f89238n != null) {
            this.f89227c.N("RuntimeVisibleAnnotations");
            length += this.f89238n.f() + 8;
        }
        if (this.f89239o != null) {
            this.f89227c.N("RuntimeInvisibleAnnotations");
            length += this.f89239o.f() + 8;
        }
        if (this.f89240p != null) {
            this.f89227c.N("RuntimeVisibleTypeAnnotations");
            length += this.f89240p.f() + 8;
        }
        if (this.f89241q != null) {
            this.f89227c.N("RuntimeInvisibleTypeAnnotations");
            length += this.f89241q.f() + 8;
        }
        if (this.f89242r != null) {
            this.f89227c.N("RuntimeVisibleParameterAnnotations");
            b[] bVarArr = this.f89242r;
            length += ((bVarArr.length - this.f89244t) * 2) + 7;
            for (int length2 = bVarArr.length - 1; length2 >= this.f89244t; length2--) {
                b bVar = this.f89242r[length2];
                length += bVar == null ? 0 : bVar.f();
            }
        }
        if (this.f89243s != null) {
            this.f89227c.N("RuntimeInvisibleParameterAnnotations");
            b[] bVarArr2 = this.f89243s;
            length += ((bVarArr2.length - this.f89244t) * 2) + 7;
            for (int length3 = bVarArr2.length - 1; length3 >= this.f89244t; length3--) {
                b bVar2 = this.f89243s[length3];
                length += bVar2 == null ? 0 : bVar2.f();
            }
        }
        c cVar2 = this.f89245u;
        return cVar2 != null ? length + cVar2.b(this.f89227c, null, 0, -1, -1) : length;
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x027e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final void M(sk0.d r23) {
        /*
            Method dump skipped, instruction units count: 971
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sk0.r.M(sk0.d):void");
    }

    @Override // sk0.q
    public a a(String str, boolean z11) {
        d dVar = new d();
        dVar.i(this.f89227c.N(str)).i(0);
        b bVar = new b(this.f89227c, true, dVar, dVar, 2);
        if (z11) {
            bVar.f89111i = this.f89238n;
            this.f89238n = bVar;
        } else {
            bVar.f89111i = this.f89239o;
            this.f89239o = bVar;
        }
        return bVar;
    }

    @Override // sk0.q
    public a b() {
        d dVar = new d();
        this.f89237m = dVar;
        return new b(this.f89227c, false, dVar, null, 0);
    }

    @Override // sk0.q
    public void c(c cVar) {
        if (cVar.e()) {
            cVar.f89115c = this.S;
            this.S = cVar;
        } else {
            cVar.f89115c = this.f89245u;
            this.f89245u = cVar;
        }
    }

    @Override // sk0.q
    public void f(int i11, String str, String str2, String str3) {
        int i12;
        int i13;
        this.P = this.f89246v.f89117b;
        o oVarV = this.f89227c.v(str, str2, str3);
        p pVar = this.Y;
        if (pVar != null) {
            if (this.V == 0) {
                pVar.f89220h.f(i11, 0, this.f89227c, oVarV);
            } else {
                char cCharAt = str3.charAt(0);
                int i14 = -2;
                switch (i11) {
                    case BR.screenSetting /* 178 */:
                        i12 = this.Z + ((cCharAt == 'D' || cCharAt == 'J') ? 2 : 1);
                        break;
                    case BR.sendClickListener /* 179 */:
                        i13 = this.Z;
                        if (cCharAt != 'D' && cCharAt != 'J') {
                            i14 = -1;
                        }
                        i12 = i14 + i13;
                        break;
                    case 180:
                        i12 = this.Z + ((cCharAt == 'D' || cCharAt == 'J') ? 1 : 0);
                        break;
                    default:
                        i13 = this.Z;
                        if (cCharAt == 'D' || cCharAt == 'J') {
                            i14 = -3;
                        }
                        i12 = i14 + i13;
                        break;
                }
                if (i12 > this.f89226a0) {
                    this.f89226a0 = i12;
                }
                this.Z = i12;
            }
        }
        this.f89246v.c(i11, oVarV.f89204a);
    }

    @Override // sk0.q
    public void g(int i11, int i12, Object[] objArr, int i13, Object[] objArr2) {
        int i14;
        d dVar;
        int i15;
        int i16;
        if (this.V == 0) {
            return;
        }
        int i17 = 0;
        if (i11 == -1) {
            if (this.C == null) {
                X();
            }
            this.f89249y = i12;
            int iG = G(this.f89246v.f89117b, i12, i13);
            for (int i18 = 0; i18 < i12; i18++) {
                Object obj = objArr[i18];
                if (obj instanceof String) {
                    i16 = iG + 1;
                    this.D[iG] = 24117248 | this.f89227c.D((String) obj);
                } else if (obj instanceof Integer) {
                    i16 = iG + 1;
                    this.D[iG] = ((Integer) obj).intValue();
                } else {
                    this.D[iG] = this.f89227c.m("", ((p) obj).f89215c) | 25165824;
                    iG++;
                }
                iG = i16;
            }
            while (i17 < i13) {
                Object obj2 = objArr2[i17];
                if (obj2 instanceof String) {
                    i15 = iG + 1;
                    this.D[iG] = this.f89227c.D((String) obj2) | 24117248;
                } else if (obj2 instanceof Integer) {
                    i15 = iG + 1;
                    this.D[iG] = ((Integer) obj2).intValue();
                } else {
                    i15 = iG + 1;
                    this.D[iG] = this.f89227c.m("", ((p) obj2).f89215c) | 25165824;
                }
                iG = i15;
                i17++;
            }
            R();
        } else {
            if (this.A == null) {
                this.A = new d();
                i14 = this.f89246v.f89117b;
            } else {
                i14 = (this.f89246v.f89117b - this.B) - 1;
                if (i14 < 0) {
                    if (i11 != 3) {
                        throw new IllegalStateException();
                    }
                    return;
                }
            }
            if (i11 == 0) {
                this.f89249y = i12;
                this.A.e(255).i(i14).i(i12);
                for (int i19 = 0; i19 < i12; i19++) {
                    L(objArr[i19]);
                }
                this.A.i(i13);
                while (i17 < i13) {
                    L(objArr2[i17]);
                    i17++;
                }
            } else if (i11 != 1) {
                int i21 = 251;
                if (i11 == 2) {
                    this.f89249y -= i12;
                    dVar = this.A;
                    i21 = 251 - i12;
                } else if (i11 == 3) {
                    dVar = this.A;
                    if (i14 < 64) {
                        dVar.e(i14);
                    }
                } else if (i11 == 4) {
                    d dVar2 = this.A;
                    if (i14 < 64) {
                        dVar2.e(i14 + 64);
                    } else {
                        dVar2.e(247).i(i14);
                    }
                    L(objArr2[0]);
                }
                dVar.e(i21).i(i14);
            } else {
                this.f89249y += i12;
                this.A.e(i12 + 251).i(i14);
                while (i17 < i12) {
                    L(objArr[i17]);
                    i17++;
                }
            }
            this.B = this.f89246v.f89117b;
            this.f89250z++;
        }
        this.f89247w = Math.max(this.f89247w, i13);
        this.f89248x = Math.max(this.f89248x, this.f89249y);
    }

    @Override // sk0.q
    public void h(int i11, int i12) {
        int i13;
        this.P = this.f89246v.f89117b;
        p pVar = this.Y;
        if (pVar != null && this.V == 0) {
            pVar.f89220h.f(BR.mainViewModel, i11, null, null);
        }
        if (this.V != 2 && (i13 = i11 + 1) > this.f89248x) {
            this.f89248x = i13;
        }
        if (i11 > 255 || i12 > 127 || i12 < -128) {
            this.f89246v.e(BR.stopTrackingListener).c(BR.mainViewModel, i11).i(i12);
        } else {
            this.f89246v.e(BR.mainViewModel).a(i11, i12);
        }
    }

    @Override // sk0.q
    public void i(int i11) {
        d dVar = this.f89246v;
        this.P = dVar.f89117b;
        dVar.e(i11);
        p pVar = this.Y;
        if (pVar != null) {
            if (this.V == 0) {
                pVar.f89220h.f(i11, 0, null, null);
            } else {
                int i12 = this.Z + l.f89185i[i11];
                if (i12 > this.f89226a0) {
                    this.f89226a0 = i12;
                }
                this.Z = i12;
            }
            if ((i11 < 172 || i11 > 177) && i11 != 191) {
                return;
            }
            W();
        }
    }

    @Override // sk0.q
    public a j(int i11, u uVar, String str, boolean z11) {
        d dVar = new d();
        b.g((i11 & (-16776961)) | (this.P << 8), uVar, dVar);
        dVar.i(this.f89227c.N(str)).i(0);
        b bVar = new b(this.f89227c, true, dVar, dVar, dVar.f89117b - 2);
        if (z11) {
            bVar.f89111i = this.Q;
            this.Q = bVar;
        } else {
            bVar.f89111i = this.R;
            this.R = bVar;
        }
        return bVar;
    }

    @Override // sk0.q
    public void k(int i11, int i12) {
        this.P = this.f89246v.f89117b;
        p pVar = this.Y;
        if (pVar != null) {
            if (this.V == 0) {
                pVar.f89220h.f(i11, i12, null, null);
            } else if (i11 != 188) {
                int i13 = this.Z + 1;
                if (i13 > this.f89226a0) {
                    this.f89226a0 = i13;
                }
                this.Z = i13;
            }
        }
        if (i11 == 17) {
            this.f89246v.c(i11, i12);
        } else {
            this.f89246v.a(i11, i12);
        }
    }

    @Override // sk0.q
    public void l(String str, String str2, m mVar, Object... objArr) {
        this.P = this.f89246v.f89117b;
        o oVarX = this.f89227c.x(str, str2, mVar, objArr);
        int iF = oVarX.f89206c;
        p pVar = this.Y;
        if (pVar != null) {
            if (this.V == 0) {
                pVar.f89220h.f(BR.sirenDuration, 0, this.f89227c, oVarX);
            } else {
                if (iF == 0) {
                    iF = t.f(str2);
                    oVarX.f89206c = iF;
                }
                int i11 = (this.Z - (iF >> 2)) + (iF & 3) + 1;
                if (i11 > this.f89226a0) {
                    this.f89226a0 = i11;
                }
                this.Z = i11;
            }
        }
        this.f89246v.c(BR.sirenDuration, oVarX.f89204a);
        this.f89246v.i(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00a7  */
    @Override // sk0.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m(int r9, sk0.p r10) {
        /*
            r8 = this;
            sk0.d r0 = r8.f89246v
            int r0 = r0.f89117b
            r8.P = r0
            sk0.p r0 = r8.Y
            r1 = 168(0xa8, float:2.35E-43)
            r2 = 167(0xa7, float:2.34E-43)
            r3 = 0
            r4 = 1
            r5 = 0
            if (r0 == 0) goto L5e
            int r6 = r8.V
            if (r6 != 0) goto L2f
            sk0.l r0 = r0.f89220h
            r0.f(r9, r3, r5, r5)
            sk0.p r0 = r10.a()
            int r6 = r0.f89213a
            r6 = r6 | 16
            r0.f89213a = r6
            r8.K(r3, r10)
            if (r9 == r2) goto L5e
            sk0.p r5 = new sk0.p
            r5.<init>()
            goto L5e
        L2f:
            if (r9 != r1) goto L52
            int r5 = r10.f89213a
            r6 = r5 & 512(0x200, float:7.17E-43)
            if (r6 != 0) goto L40
            r5 = r5 | 512(0x200, float:7.17E-43)
            r10.f89213a = r5
            int r5 = r8.U
            int r5 = r5 + r4
            r8.U = r5
        L40:
            int r5 = r0.f89213a
            r5 = r5 | 128(0x80, float:1.8E-43)
            r0.f89213a = r5
            int r0 = r8.Z
            int r0 = r0 + r4
            r8.K(r0, r10)
            sk0.p r5 = new sk0.p
            r5.<init>()
            goto L5e
        L52:
            int r0 = r8.Z
            int[] r6 = sk0.l.f89185i
            r6 = r6[r9]
            int r0 = r0 + r6
            r8.Z = r0
            r8.K(r0, r10)
        L5e:
            int r0 = r10.f89213a
            r0 = r0 & 2
            if (r0 == 0) goto La7
            int r0 = r10.f89215c
            sk0.d r6 = r8.f89246v
            int r7 = r6.f89117b
            int r0 = r0 - r7
            r7 = -32768(0xffffffffffff8000, float:NaN)
            if (r0 >= r7) goto La7
            r0 = 200(0xc8, float:2.8E-43)
            if (r9 != r2) goto L77
        L73:
            r6.e(r0)
            goto L9e
        L77:
            if (r9 != r1) goto L7c
            r0 = 201(0xc9, float:2.82E-43)
            goto L73
        L7c:
            if (r5 == 0) goto L84
            int r1 = r5.f89213a
            r1 = r1 | 16
            r5.f89213a = r1
        L84:
            r1 = 166(0xa6, float:2.33E-43)
            if (r9 > r1) goto L8d
            int r1 = r9 + 1
            r1 = r1 ^ r4
            int r1 = r1 - r4
            goto L8f
        L8d:
            r1 = r9 ^ 1
        L8f:
            r6.e(r1)
            sk0.d r1 = r8.f89246v
            r3 = 8
            r1.i(r3)
            sk0.d r1 = r8.f89246v
            r1.e(r0)
        L9e:
            sk0.d r0 = r8.f89246v
            int r1 = r0.f89117b
            int r1 = r1 - r4
            r10.d(r8, r0, r1, r4)
            goto Lb4
        La7:
            sk0.d r0 = r8.f89246v
            r0.e(r9)
            sk0.d r0 = r8.f89246v
            int r1 = r0.f89117b
            int r1 = r1 - r4
            r10.d(r8, r0, r1, r3)
        Lb4:
            sk0.p r10 = r8.Y
            if (r10 == 0) goto Lc2
            if (r5 == 0) goto Lbd
            r8.n(r5)
        Lbd:
            if (r9 != r2) goto Lc2
            r8.W()
        Lc2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: sk0.r.m(int, sk0.p):void");
    }

    @Override // sk0.q
    public void n(p pVar) {
        p pVar2;
        boolean z11 = this.T;
        d dVar = this.f89246v;
        this.T = z11 | pVar.g(this, dVar.f89117b, dVar.f89116a);
        int i11 = pVar.f89213a;
        if ((i11 & 1) != 0) {
            return;
        }
        int i12 = this.V;
        if (i12 == 0) {
            p pVar3 = this.Y;
            if (pVar3 != null) {
                if (pVar.f89215c == pVar3.f89215c) {
                    pVar3.f89213a = (i11 & 16) | pVar3.f89213a;
                    pVar.f89220h = pVar3.f89220h;
                    return;
                }
                K(0, pVar);
            }
            this.Y = pVar;
            if (pVar.f89220h == null) {
                l lVar = new l();
                pVar.f89220h = lVar;
                lVar.f89186a = pVar;
            }
            pVar2 = this.X;
            if (pVar2 != null) {
                if (pVar.f89215c == pVar2.f89215c) {
                    pVar2.f89213a |= pVar.f89213a & 16;
                    pVar.f89220h = pVar2.f89220h;
                    this.Y = pVar2;
                    return;
                }
                pVar2.f89221i = pVar;
            }
        } else {
            if (i12 != 1) {
                return;
            }
            p pVar4 = this.Y;
            if (pVar4 != null) {
                pVar4.f89219g = this.f89226a0;
                K(this.Z, pVar);
            }
            this.Y = pVar;
            this.Z = 0;
            this.f89226a0 = 0;
            pVar2 = this.X;
            if (pVar2 != null) {
                pVar2.f89221i = pVar;
            }
        }
        this.X = pVar;
    }

    @Override // sk0.q
    public void o(Object obj) {
        d dVar;
        int i11;
        this.P = this.f89246v.f89117b;
        o oVarS = this.f89227c.s(obj);
        p pVar = this.Y;
        if (pVar != null) {
            if (this.V == 0) {
                pVar.f89220h.f(18, 0, this.f89227c, oVarS);
            } else {
                int i12 = oVarS.f89205b;
                int i13 = (i12 == 5 || i12 == 6) ? this.Z + 2 : this.Z + 1;
                if (i13 > this.f89226a0) {
                    this.f89226a0 = i13;
                }
                this.Z = i13;
            }
        }
        int i14 = oVarS.f89204a;
        int i15 = oVarS.f89205b;
        if (i15 == 5 || i15 == 6) {
            dVar = this.f89246v;
            i11 = 20;
        } else if (i14 < 256) {
            this.f89246v.a(18, i14);
            return;
        } else {
            dVar = this.f89246v;
            i11 = 19;
        }
        dVar.c(i11, i14);
    }

    @Override // sk0.q
    public void p(int i11, p pVar) {
        if (this.O == null) {
            this.O = new d();
        }
        this.N++;
        this.O.i(pVar.f89215c);
        this.O.i(i11);
    }

    @Override // sk0.q
    public void q(String str, String str2, String str3, p pVar, p pVar2, int i11) {
        if (str3 != null) {
            if (this.M == null) {
                this.M = new d();
            }
            this.L++;
            this.M.i(pVar.f89215c).i(pVar2.f89215c - pVar.f89215c).i(this.f89227c.N(str)).i(this.f89227c.N(str3)).i(i11);
        }
        if (this.K == null) {
            this.K = new d();
        }
        this.J++;
        this.K.i(pVar.f89215c).i(pVar2.f89215c - pVar.f89215c).i(this.f89227c.N(str)).i(this.f89227c.N(str2)).i(i11);
        if (this.V != 2) {
            char cCharAt = str2.charAt(0);
            int i12 = i11 + ((cCharAt == 'J' || cCharAt == 'D') ? 2 : 1);
            if (i12 > this.f89248x) {
                this.f89248x = i12;
            }
        }
    }

    @Override // sk0.q
    public a r(int i11, u uVar, p[] pVarArr, p[] pVarArr2, int[] iArr, String str, boolean z11) {
        d dVar = new d();
        dVar.e(i11 >>> 24).i(pVarArr.length);
        for (int i12 = 0; i12 < pVarArr.length; i12++) {
            dVar.i(pVarArr[i12].f89215c).i(pVarArr2[i12].f89215c - pVarArr[i12].f89215c).i(iArr[i12]);
        }
        if (uVar == null) {
            dVar.e(0);
        } else {
            byte[] bArr = uVar.f89271a;
            int i13 = uVar.f89272b;
            dVar.f(bArr, i13, (bArr[i13] * 2) + 1);
        }
        dVar.i(this.f89227c.N(str)).i(0);
        b bVar = new b(this.f89227c, true, dVar, dVar, dVar.f89117b - 2);
        if (z11) {
            bVar.f89111i = this.Q;
            this.Q = bVar;
        } else {
            bVar.f89111i = this.R;
            this.R = bVar;
        }
        return bVar;
    }

    @Override // sk0.q
    public void s(p pVar, int[] iArr, p[] pVarArr) {
        d dVar = this.f89246v;
        int i11 = dVar.f89117b;
        this.P = i11;
        dVar.e(BR.relayEventSubject);
        d dVar2 = this.f89246v;
        dVar2.f(null, 0, (4 - (dVar2.f89117b % 4)) % 4);
        pVar.d(this, this.f89246v, i11, true);
        this.f89246v.g(pVarArr.length);
        for (int i12 = 0; i12 < pVarArr.length; i12++) {
            this.f89246v.g(iArr[i12]);
            pVarArr[i12].d(this, this.f89246v, i11, true);
        }
        N(pVar, pVarArr);
    }

    /*  JADX ERROR: JadxOverflowException in pass: LoopRegionVisitor
        jadx.core.utils.exceptions.JadxOverflowException: LoopRegionVisitor.assignOnlyInLoop endless recursion
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // sk0.q
    public void t(int r14, int r15) {
        /*
            Method dump skipped, instruction units count: 499
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sk0.r.t(int, int):void");
    }

    @Override // sk0.q
    public void v(int i11, String str, String str2, String str3, boolean z11) {
        this.P = this.f89246v.f89117b;
        o oVarW = this.f89227c.w(str, str2, str3, z11);
        int iF = oVarW.f89206c;
        p pVar = this.Y;
        if (pVar != null) {
            if (this.V == 0) {
                pVar.f89220h.f(i11, 0, this.f89227c, oVarW);
            } else {
                if (iF == 0) {
                    iF = t.f(str3);
                    oVarW.f89206c = iF;
                }
                int i12 = i11 == 184 ? (this.Z - (iF >> 2)) + (iF & 3) + 1 : (this.Z - (iF >> 2)) + (iF & 3);
                if (i12 > this.f89226a0) {
                    this.f89226a0 = i12;
                }
                this.Z = i12;
            }
        }
        if (i11 != 185) {
            this.f89246v.c(i11, oVarW.f89204a);
            return;
        }
        if (iF == 0) {
            iF = t.f(str3);
            oVarW.f89206c = iF;
        }
        this.f89246v.c(BR.showNextDay, oVarW.f89204a).a(iF >> 2, 0);
    }

    @Override // sk0.q
    public void w(String str, int i11) {
        this.P = this.f89246v.f89117b;
        o oVarT = this.f89227c.t(str);
        p pVar = this.Y;
        if (pVar != null) {
            if (this.V == 0) {
                pVar.f89220h.f(BR.streamBitrateEventSubject, i11, this.f89227c, oVarT);
            } else {
                this.Z += 1 - i11;
            }
        }
        this.f89246v.c(BR.streamBitrateEventSubject, oVarT.f89204a).e(i11);
    }

    @Override // sk0.q
    public void x(String str, int i11) {
        if (this.I == null) {
            this.I = new d();
        }
        this.H++;
        this.I.i(str == null ? 0 : this.f89227c.N(str)).i(i11);
    }

    @Override // sk0.q
    public a y(int i11, String str, boolean z11) {
        d dVar = new d();
        if ("Ljava/lang/Synthetic;".equals(str)) {
            this.f89244t = Math.max(this.f89244t, i11 + 1);
            return new b(this.f89227c, false, dVar, null, 0);
        }
        dVar.i(this.f89227c.N(str)).i(0);
        b bVar = new b(this.f89227c, true, dVar, dVar, 2);
        if (z11) {
            if (this.f89242r == null) {
                this.f89242r = new b[t.e(this.f89231g).length];
            }
            b[] bVarArr = this.f89242r;
            bVar.f89111i = bVarArr[i11];
            bVarArr[i11] = bVar;
        } else {
            if (this.f89243s == null) {
                this.f89243s = new b[t.e(this.f89231g).length];
            }
            b[] bVarArr2 = this.f89243s;
            bVar.f89111i = bVarArr2[i11];
            bVarArr2[i11] = bVar;
        }
        return bVar;
    }

    @Override // sk0.q
    public void z(int i11, int i12, p pVar, p... pVarArr) {
        d dVar = this.f89246v;
        int i13 = dVar.f89117b;
        this.P = i13;
        dVar.e(BR.recordDuration);
        d dVar2 = this.f89246v;
        dVar2.f(null, 0, (4 - (dVar2.f89117b % 4)) % 4);
        pVar.d(this, this.f89246v, i13, true);
        this.f89246v.g(i11).g(i12);
        for (p pVar2 : pVarArr) {
            pVar2.d(this, this.f89246v, i13, true);
        }
        N(pVar, pVarArr);
    }

    @Override // sk0.q
    public void d() {
    }

    @Override // sk0.q
    public void e() {
    }
}
