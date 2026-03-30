package sk0;

/* JADX INFO: loaded from: classes8.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f89118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f89119b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String[] f89120c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f89121d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f89122e;

    public e(byte[] bArr) {
        this(bArr, 0, bArr.length);
    }

    private int a() {
        int i11 = this.f89122e;
        int iY = i11 + 8 + (y(i11 + 6) * 2);
        for (int iY2 = y(iY); iY2 > 0; iY2--) {
            for (int iY3 = y(iY + 8); iY3 > 0; iY3--) {
                iY += t(iY + 12) + 6;
            }
            iY += 8;
        }
        int iT = iY + 2;
        for (int iY4 = y(iT); iY4 > 0; iY4--) {
            for (int iY5 = y(iT + 8); iY5 > 0; iY5--) {
                iT += t(iT + 12) + 6;
            }
            iT += 8;
        }
        return iT + 2;
    }

    private int b(int i11, boolean z11, boolean z12, h hVar) {
        int iG;
        int i12;
        char[] cArr = hVar.f89151c;
        p[] pVarArr = hVar.f89156h;
        if (z11) {
            int i13 = i11 + 1;
            i12 = this.f89118a[i11] & 255;
            iG = i13;
        } else {
            hVar.f89159k = -1;
            iG = i11;
            i12 = 255;
        }
        int i14 = 0;
        hVar.f89165q = 0;
        if (i12 < 64) {
            hVar.f89163o = 3;
            hVar.f89167s = 0;
        } else if (i12 < 128) {
            i12 -= 64;
            iG = g(hVar.f89168t, 0, iG, cArr, pVarArr);
            hVar.f89163o = 4;
            hVar.f89167s = 1;
        } else {
            int iY = y(iG);
            iG += 2;
            if (i12 == 247) {
                iG = g(hVar.f89168t, 0, iG, cArr, pVarArr);
                hVar.f89163o = 4;
                hVar.f89167s = 1;
            } else {
                if (i12 >= 248 && i12 < 251) {
                    hVar.f89163o = 2;
                    int i15 = 251 - i12;
                    hVar.f89165q = i15;
                    hVar.f89164p -= i15;
                } else if (i12 != 251) {
                    if (i12 >= 255) {
                        hVar.f89163o = 0;
                        int iY2 = y(iG);
                        int iG2 = iG + 2;
                        hVar.f89165q = iY2;
                        hVar.f89164p = iY2;
                        int i16 = 0;
                        while (iY2 > 0) {
                            iG2 = g(hVar.f89166r, i16, iG2, cArr, pVarArr);
                            iY2--;
                            i16++;
                        }
                        int iY3 = y(iG2);
                        iG = iG2 + 2;
                        hVar.f89167s = iY3;
                        while (true) {
                            int i17 = i14;
                            if (iY3 <= 0) {
                                break;
                            }
                            i14 = i17 + 1;
                            iG = g(hVar.f89168t, i17, iG, cArr, pVarArr);
                            iY3--;
                        }
                    } else {
                        int i18 = i12 - 251;
                        int i19 = z12 ? hVar.f89164p : 0;
                        int i21 = i18;
                        while (i21 > 0) {
                            iG = g(hVar.f89166r, i19, iG, cArr, pVarArr);
                            i21--;
                            i19++;
                        }
                        hVar.f89163o = 1;
                        hVar.f89165q = i18;
                        hVar.f89164p += i18;
                    }
                } else {
                    hVar.f89163o = 3;
                }
                hVar.f89167s = 0;
            }
            i12 = iY;
        }
        int i22 = hVar.f89159k + i12 + 1;
        hVar.f89159k = i22;
        u(i22, pVarArr);
        return iG;
    }

    /* JADX WARN: Removed duplicated region for block: B:96:0x01f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int c(int r11, char[] r12, java.lang.String r13, sk0.a r14) {
        /*
            Method dump skipped, instruction units count: 542
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sk0.e.c(int, char[], java.lang.String, sk0.a):int");
    }

    private int d(int i11, char[] cArr, boolean z11, a aVar) {
        int iY = y(i11);
        int iC = i11 + 2;
        if (z11) {
            while (iY > 0) {
                iC = c(iC + 2, cArr, x(iC, cArr), aVar);
                iY--;
            }
        } else {
            while (iY > 0) {
                iC = c(iC, cArr, null, aVar);
                iY--;
            }
        }
        if (aVar != null) {
            aVar.d();
        }
        return iC;
    }

    private int e(f fVar, h hVar, int i11) {
        int i12;
        h hVar2 = hVar;
        char[] cArr = hVar2.f89151c;
        int iY = y(i11);
        String strX = x(i11 + 2, cArr);
        String strX2 = x(i11 + 4, cArr);
        int i13 = i11 + 6;
        int iT = i13;
        int i14 = iY;
        int iY2 = y(i13);
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        c cVarI = null;
        String strX3 = null;
        Object objS = null;
        while (iY2 > 0) {
            String strX4 = x(iT + 2, cArr);
            if ("ConstantValue".equals(strX4)) {
                int iY3 = y(iT + 8);
                objS = iY3 == 0 ? null : s(iY3, cArr);
            } else if ("Signature".equals(strX4)) {
                strX3 = x(iT + 8, cArr);
            } else {
                if ("Deprecated".equals(strX4)) {
                    i12 = 131072;
                } else if ("Synthetic".equals(strX4)) {
                    i12 = 266240;
                } else if ("RuntimeVisibleAnnotations".equals(strX4)) {
                    i18 = iT + 8;
                } else if ("RuntimeVisibleTypeAnnotations".equals(strX4)) {
                    i16 = iT + 8;
                } else if ("RuntimeInvisibleAnnotations".equals(strX4)) {
                    i17 = iT + 8;
                } else if ("RuntimeInvisibleTypeAnnotations".equals(strX4)) {
                    i15 = iT + 8;
                } else {
                    c cVar = cVarI;
                    int i19 = i15;
                    int i21 = i16;
                    int i22 = i17;
                    int i23 = i18;
                    cVarI = i(hVar2.f89149a, strX4, iT + 8, t(iT + 4), cArr, -1, null);
                    if (cVarI != null) {
                        cVarI.f89115c = cVar;
                        i17 = i22;
                    } else {
                        i17 = i22;
                        cVarI = cVar;
                    }
                    i18 = i23;
                    i15 = i19;
                    i16 = i21;
                }
                i14 |= i12;
            }
            iT += t(iT + 4) + 6;
            iY2--;
            hVar2 = hVar;
        }
        c cVar2 = cVarI;
        int i24 = i15;
        int i25 = i16;
        int i26 = i17;
        int i27 = i18;
        int i28 = iT + 2;
        j jVarE = fVar.e(i14, strX, strX2, strX3, objS);
        if (jVarE == null) {
            return i28;
        }
        if (i27 != 0) {
            int iD = i27 + 2;
            for (int iY4 = y(i27); iY4 > 0; iY4--) {
                iD = d(iD + 2, cArr, true, jVarE.a(x(iD, cArr), true));
            }
        }
        if (i26 != 0) {
            int iD2 = i26 + 2;
            for (int iY5 = y(i26); iY5 > 0; iY5--) {
                iD2 = d(iD2 + 2, cArr, true, jVarE.a(x(iD2, cArr), false));
            }
        }
        if (i25 != 0) {
            int iD3 = i25 + 2;
            for (int iY6 = y(i25); iY6 > 0; iY6--) {
                int iF = f(hVar, iD3);
                iD3 = d(iF + 2, cArr, true, jVarE.d(hVar.f89157i, hVar.f89158j, x(iF, cArr), true));
            }
        }
        if (i24 != 0) {
            int iD4 = i24 + 2;
            for (int iY7 = y(i24); iY7 > 0; iY7--) {
                int iF2 = f(hVar, iD4);
                iD4 = d(iF2 + 2, cArr, true, jVarE.d(hVar.f89157i, hVar.f89158j, x(iF2, cArr), false));
            }
        }
        while (cVar2 != null) {
            c cVar3 = cVar2.f89115c;
            cVar2.f89115c = null;
            jVarE.b(cVar2);
            cVar2 = cVar3;
        }
        jVarE.c();
        return i28;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int f(sk0.h r9, int r10) {
        /*
            r8 = this;
            int r0 = r8.t(r10)
            int r1 = r0 >>> 24
            r2 = 1
            if (r1 == 0) goto L75
            if (r1 == r2) goto L75
            r3 = 64
            r4 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            if (r1 == r3) goto L2f
            r3 = 65
            if (r1 == r3) goto L2f
            switch(r1) {
                case 19: goto L2c;
                case 20: goto L2c;
                case 21: goto L2c;
                case 22: goto L75;
                default: goto L18;
            }
        L18:
            switch(r1) {
                case 71: goto L25;
                case 72: goto L25;
                case 73: goto L25;
                case 74: goto L25;
                case 75: goto L25;
                default: goto L1b;
            }
        L1b:
            r3 = 67
            if (r1 >= r3) goto L21
            r4 = -256(0xffffffffffffff00, float:NaN)
        L21:
            r0 = r0 & r4
            int r10 = r10 + 3
            goto L7a
        L25:
            r1 = -16776961(0xffffffffff0000ff, float:-1.7014636E38)
            r0 = r0 & r1
            int r10 = r10 + 4
            goto L7a
        L2c:
            r0 = r0 & r4
            int r10 = r10 + r2
            goto L7a
        L2f:
            r0 = r0 & r4
            int r1 = r10 + 1
            int r1 = r8.y(r1)
            sk0.p[] r3 = new sk0.p[r1]
            r9.f89160l = r3
            sk0.p[] r3 = new sk0.p[r1]
            r9.f89161m = r3
            int[] r3 = new int[r1]
            r9.f89162n = r3
            int r10 = r10 + 3
            r3 = 0
        L45:
            if (r3 >= r1) goto L7a
            int r4 = r8.y(r10)
            int r5 = r10 + 2
            int r5 = r8.y(r5)
            sk0.p[] r6 = r9.f89160l
            sk0.p[] r7 = r9.f89156h
            sk0.p r7 = r8.u(r4, r7)
            r6[r3] = r7
            sk0.p[] r6 = r9.f89161m
            int r4 = r4 + r5
            sk0.p[] r5 = r9.f89156h
            sk0.p r4 = r8.u(r4, r5)
            r6[r3] = r4
            int[] r4 = r9.f89162n
            int r5 = r10 + 4
            int r5 = r8.y(r5)
            r4[r3] = r5
            int r10 = r10 + 6
            int r3 = r3 + 1
            goto L45
        L75:
            r1 = -65536(0xffffffffffff0000, float:NaN)
            r0 = r0 & r1
            int r10 = r10 + 2
        L7a:
            int r1 = r8.q(r10)
            r9.f89157i = r0
            if (r1 != 0) goto L84
            r0 = 0
            goto L8b
        L84:
            sk0.u r0 = new sk0.u
            byte[] r3 = r8.f89118a
            r0.<init>(r3, r10)
        L8b:
            r9.f89158j = r0
            int r10 = r10 + r2
            int r1 = r1 * 2
            int r10 = r10 + r1
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: sk0.e.f(sk0.h, int):int");
    }

    private int g(Object[] objArr, int i11, int i12, char[] cArr, p[] pVarArr) {
        int i13 = i12 + 1;
        switch (this.f89118a[i12] & 255) {
            case 0:
                objArr[i11] = s.f89251a;
                return i13;
            case 1:
                objArr[i11] = s.f89252b;
                return i13;
            case 2:
                objArr[i11] = s.f89253c;
                return i13;
            case 3:
                objArr[i11] = s.f89254d;
                return i13;
            case 4:
                objArr[i11] = s.f89255e;
                return i13;
            case 5:
                objArr[i11] = s.f89256f;
                return i13;
            case 6:
                objArr[i11] = s.f89257g;
                return i13;
            case 7:
                objArr[i11] = r(i13, cArr);
                break;
            default:
                objArr[i11] = u(y(i13), pVarArr);
                break;
        }
        return i13 + 2;
    }

    private String h(int i11, int i12, char[] cArr) {
        int i13;
        int i14 = i12 + i11;
        byte[] bArr = this.f89118a;
        int i15 = 0;
        char c11 = 0;
        char c12 = 0;
        while (i11 < i14) {
            int i16 = i11 + 1;
            byte b11 = bArr[i11];
            if (c11 == 0) {
                int i17 = b11 & 255;
                if (i17 < 128) {
                    cArr[i15] = (char) i17;
                    i15++;
                } else if (i17 >= 224 || i17 <= 191) {
                    c12 = (char) (i17 & 15);
                    c11 = 2;
                } else {
                    i13 = i17 & 31;
                    c12 = (char) i13;
                    c11 = 1;
                }
            } else if (c11 == 1) {
                cArr[i15] = (char) ((b11 & 63) | (c12 << 6));
                i15++;
                c11 = 0;
            } else if (c11 == 2) {
                i13 = (b11 & 63) | (c12 << 6);
                c12 = (char) i13;
                c11 = 1;
            }
            i11 = i16;
        }
        return new String(cArr, 0, i15);
    }

    private c i(c[] cVarArr, String str, int i11, int i12, char[] cArr, int i13, p[] pVarArr) {
        for (int i14 = 0; i14 < cVarArr.length; i14++) {
            if (cVarArr[i14].f89113a.equals(str)) {
                return cVarArr[i14].f(this, i11, i12, cArr, i13, pVarArr);
            }
        }
        return new c(str).f(this, i11, i12, null, -1, null);
    }

    private void j(h hVar) {
        int i11;
        String str = hVar.f89155g;
        Object[] objArr = hVar.f89166r;
        int i12 = 0;
        if ((hVar.f89153e & 8) == 0) {
            if ("<init>".equals(hVar.f89154f)) {
                objArr[0] = s.f89257g;
            } else {
                objArr[0] = r(this.f89122e + 2, hVar.f89151c);
            }
            i12 = 1;
        }
        int i13 = 1;
        while (true) {
            int i14 = i13 + 1;
            char cCharAt = str.charAt(i13);
            if (cCharAt == 'F') {
                i11 = i12 + 1;
                objArr[i12] = s.f89253c;
            } else if (cCharAt != 'L') {
                if (cCharAt != 'S' && cCharAt != 'I') {
                    if (cCharAt == 'J') {
                        i11 = i12 + 1;
                        objArr[i12] = s.f89255e;
                    } else if (cCharAt != 'Z') {
                        if (cCharAt != '[') {
                            switch (cCharAt) {
                                case 'B':
                                case 'C':
                                    break;
                                case 'D':
                                    i11 = i12 + 1;
                                    objArr[i12] = s.f89254d;
                                    break;
                                default:
                                    hVar.f89164p = i12;
                                    return;
                            }
                        } else {
                            while (str.charAt(i14) == '[') {
                                i14++;
                            }
                            if (str.charAt(i14) == 'L') {
                                do {
                                    i14++;
                                } while (str.charAt(i14) != ';');
                            }
                            int i15 = i14 + 1;
                            objArr[i12] = str.substring(i13, i15);
                            i13 = i15;
                            i12++;
                        }
                    }
                }
                i11 = i12 + 1;
                objArr[i12] = s.f89252b;
            } else {
                int i16 = i14;
                while (str.charAt(i16) != ';') {
                    i16++;
                }
                objArr[i12] = str.substring(i14, i16);
                i12++;
                i13 = i16 + 1;
            }
            i12 = i11;
            i13 = i14;
        }
    }

    private void k(q qVar, h hVar, int i11) {
        p[] pVarArr;
        boolean z11;
        h hVar2;
        int[] iArr;
        int[] iArr2;
        char[] cArr;
        h hVar3;
        boolean z12;
        int i12;
        int i13;
        int[] iArr3;
        String strX;
        q qVar2;
        int i14;
        int i15;
        p[] pVarArr2;
        int i16;
        int i17;
        int i18;
        boolean z13;
        int i19;
        int i21;
        boolean z14;
        int i22;
        int i23;
        int i24;
        int iY;
        int[] iArr4;
        int i25;
        int i26;
        int i27;
        h hVar4;
        int i28;
        int i29;
        int i31;
        p[] pVarArr3;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        boolean z15;
        int i37;
        p[] pVarArr4;
        int iY2;
        int[] iArr5;
        int[] iArr6;
        boolean z16;
        p[] pVarArr5;
        int i38;
        int i39;
        String str;
        boolean z17;
        p[] pVarArr6;
        int i41;
        int[] iArr7;
        int[] iArr8;
        int i42;
        int i43;
        q qVar3 = qVar;
        h hVar5 = hVar;
        byte[] bArr = this.f89118a;
        char[] cArr2 = hVar5.f89151c;
        int iY3 = y(i11);
        int iY4 = y(i11 + 2);
        int iT = t(i11 + 4);
        int i44 = i11 + 8;
        int i45 = i44 + iT;
        p[] pVarArr7 = new p[iT + 2];
        hVar5.f89156h = pVarArr7;
        u(iT + 1, pVarArr7);
        int i46 = i44;
        while (i46 < i45) {
            int i47 = i46 - i44;
            switch (g.P[bArr[i46] & 255]) {
                case 0:
                case 4:
                    i46++;
                    break;
                case 1:
                case 3:
                case 11:
                    i46 += 2;
                    break;
                case 2:
                case 5:
                case 6:
                case 12:
                case 13:
                    i46 += 3;
                    break;
                case 7:
                case 8:
                    i46 += 5;
                    break;
                case 9:
                    u(i47 + w(i46 + 1), pVarArr7);
                    i46 += 3;
                    break;
                case 10:
                    u(i47 + t(i46 + 1), pVarArr7);
                    i46 += 5;
                    break;
                case 14:
                    int i48 = (i46 + 4) - (i47 & 3);
                    u(t(i48) + i47, pVarArr7);
                    for (int iT2 = (t(i48 + 8) - t(i48 + 4)) + 1; iT2 > 0; iT2--) {
                        u(t(i48 + 12) + i47, pVarArr7);
                        i48 += 4;
                    }
                    i46 = i48 + 12;
                    break;
                case 15:
                    int i49 = (i46 + 4) - (i47 & 3);
                    u(t(i49) + i47, pVarArr7);
                    for (int iT3 = t(i49 + 4); iT3 > 0; iT3--) {
                        u(t(i49 + 12) + i47, pVarArr7);
                        i49 += 8;
                    }
                    i46 = i49 + 8;
                    break;
                case 16:
                default:
                    break;
                case 17:
                    i46 = (bArr[i46 + 1] & 255) == 132 ? i46 + 6 : i46 + 4;
                    break;
            }
        }
        for (int iY5 = y(i46); iY5 > 0; iY5--) {
            p pVarU = u(y(i46 + 2), pVarArr7);
            p pVarU2 = u(y(i46 + 4), pVarArr7);
            p pVarU3 = u(y(i46 + 6), pVarArr7);
            i46 += 8;
            qVar3.B(pVarU, pVarU2, pVarU3, x(this.f89119b[y(i46)], cArr2));
        }
        int i51 = i46 + 2;
        boolean z18 = (hVar5.f89150b & 8) != 0;
        int iT4 = i51;
        int iY6 = y(i51);
        int[] iArrL = null;
        int[] iArr9 = null;
        int i52 = 0;
        int iT5 = 0;
        int i53 = 0;
        int i54 = 0;
        boolean z19 = true;
        c cVar = null;
        int iY7 = 0;
        int iY8 = -1;
        int iY9 = -1;
        while (iY6 > 0) {
            String strX2 = x(iT4 + 2, cArr2);
            if (!"LocalVariableTable".equals(strX2)) {
                iArr5 = iArrL;
                iArr6 = iArr9;
                if ("LocalVariableTypeTable".equals(strX2)) {
                    i54 = iT4 + 8;
                } else if (!"LineNumberTable".equals(strX2)) {
                    if ("RuntimeVisibleTypeAnnotations".equals(strX2)) {
                        int[] iArrL2 = l(qVar3, hVar5, iT4 + 8, true);
                        iY8 = (iArrL2.length == 0 || q(iArrL2[0]) < 67) ? -1 : y(iArrL2[0] + 1);
                        z16 = z18;
                        pVarArr5 = pVarArr7;
                        i38 = i45;
                        iArr9 = iArrL2;
                        iArrL = iArr5;
                    } else if ("RuntimeInvisibleTypeAnnotations".equals(strX2)) {
                        iArrL = l(qVar3, hVar5, iT4 + 8, false);
                        iY9 = (iArrL.length == 0 || q(iArrL[0]) < 67) ? -1 : y(iArrL[0] + 1);
                        z16 = z18;
                        pVarArr5 = pVarArr7;
                        i38 = i45;
                        iArr9 = iArr6;
                    } else if ("StackMapTable".equals(strX2)) {
                        if ((hVar5.f89150b & 4) == 0) {
                            i52 = iT4 + 10;
                            iT5 = t(iT4 + 4);
                            iY7 = y(iT4 + 8);
                        }
                    } else if (!"StackMap".equals(strX2)) {
                        c cVar2 = cVar;
                        int i55 = 0;
                        while (true) {
                            c[] cVarArr = hVar5.f89149a;
                            if (i55 < cVarArr.length) {
                                if (cVarArr[i55].f89113a.equals(strX2)) {
                                    i39 = i55;
                                    iArr7 = iArr5;
                                    iArr8 = iArr6;
                                    str = strX2;
                                    z17 = z18;
                                    pVarArr6 = pVarArr7;
                                    i41 = i45;
                                    c cVarF = hVar5.f89149a[i55].f(this, iT4 + 8, t(iT4 + 4), cArr2, i44 - 8, pVarArr6);
                                    if (cVarF != null) {
                                        cVarF.f89115c = cVar2;
                                        cVar2 = cVarF;
                                    }
                                } else {
                                    i39 = i55;
                                    str = strX2;
                                    z17 = z18;
                                    pVarArr6 = pVarArr7;
                                    i41 = i45;
                                    iArr7 = iArr5;
                                    iArr8 = iArr6;
                                }
                                i55 = i39 + 1;
                                pVarArr7 = pVarArr6;
                                strX2 = str;
                                iArr6 = iArr8;
                                iArr5 = iArr7;
                                z18 = z17;
                                i45 = i41;
                            } else {
                                z16 = z18;
                                pVarArr5 = pVarArr7;
                                i38 = i45;
                                cVar = cVar2;
                                iArr9 = iArr6;
                                iArrL = iArr5;
                            }
                        }
                    } else if ((hVar5.f89150b & 4) == 0) {
                        i52 = iT4 + 10;
                        iT5 = t(iT4 + 4);
                        iY7 = y(iT4 + 8);
                        z16 = z18;
                        pVarArr5 = pVarArr7;
                        i38 = i45;
                        iArrL = iArr5;
                        iArr9 = iArr6;
                        z19 = false;
                    }
                    iT4 += t(iT4 + 4) + 6;
                    iY6--;
                    qVar3 = qVar;
                    pVarArr7 = pVarArr5;
                    z18 = z16;
                    i45 = i38;
                } else if ((hVar5.f89150b & 2) == 0) {
                    int i56 = iT4;
                    for (int iY10 = y(iT4 + 8); iY10 > 0; iY10--) {
                        int iY11 = y(i56 + 10);
                        if (pVarArr7[iY11] == null) {
                            u(iY11, pVarArr7).f89213a |= 1;
                        }
                        pVarArr7[iY11].f89214b = y(i56 + 12);
                        i56 += 4;
                    }
                }
                z16 = z18;
                pVarArr5 = pVarArr7;
                i38 = i45;
                iArrL = iArr5;
                iArr9 = iArr6;
                iT4 += t(iT4 + 4) + 6;
                iY6--;
                qVar3 = qVar;
                pVarArr7 = pVarArr5;
                z18 = z16;
                i45 = i38;
            } else if ((hVar5.f89150b & 2) == 0) {
                int i57 = iT4 + 8;
                int iY12 = y(i57);
                int i58 = iT4;
                while (iY12 > 0) {
                    int[] iArr10 = iArrL;
                    int i59 = i58 + 10;
                    int[] iArr11 = iArr9;
                    int iY13 = y(i59);
                    if (pVarArr7[iY13] == null) {
                        i42 = i59;
                        i43 = i57;
                        u(iY13, pVarArr7).f89213a |= 1;
                    } else {
                        i42 = i59;
                        i43 = i57;
                    }
                    int iY14 = iY13 + y(i58 + 12);
                    if (pVarArr7[iY14] == null) {
                        u(iY14, pVarArr7).f89213a |= 1;
                    }
                    iY12--;
                    i58 = i42;
                    iArrL = iArr10;
                    iArr9 = iArr11;
                    i57 = i43;
                }
                z16 = z18;
                pVarArr5 = pVarArr7;
                i38 = i45;
                i53 = i57;
                iT4 += t(iT4 + 4) + 6;
                iY6--;
                qVar3 = qVar;
                pVarArr7 = pVarArr5;
                z18 = z16;
                i45 = i38;
            } else {
                iArr5 = iArrL;
                iArr6 = iArr9;
            }
            z16 = z18;
            pVarArr5 = pVarArr7;
            i38 = i45;
            iArrL = iArr5;
            iArr9 = iArr6;
            iT4 += t(iT4 + 4) + 6;
            iY6--;
            qVar3 = qVar;
            pVarArr7 = pVarArr5;
            z18 = z16;
            i45 = i38;
        }
        int[] iArr12 = iArrL;
        int[] iArr13 = iArr9;
        boolean z21 = z18;
        p[] pVarArr8 = pVarArr7;
        int i61 = i45;
        byte b11 = -1;
        if (i52 != 0) {
            hVar5.f89159k = -1;
            hVar5.f89163o = 0;
            hVar5.f89164p = 0;
            hVar5.f89165q = 0;
            hVar5.f89167s = 0;
            hVar5.f89166r = new Object[iY4];
            hVar5.f89168t = new Object[iY3];
            z11 = z21;
            if (z11) {
                j(hVar5);
            }
            int i62 = i52;
            while (i62 < (i52 + iT5) - 2) {
                if (bArr[i62] != 8 || (iY2 = y(i62 + 1)) < 0 || iY2 >= iT || (bArr[i44 + iY2] & 255) != 187) {
                    pVarArr4 = pVarArr8;
                } else {
                    pVarArr4 = pVarArr8;
                    u(iY2, pVarArr4);
                }
                i62++;
                pVarArr8 = pVarArr4;
            }
            pVarArr = pVarArr8;
            hVar2 = hVar5;
        } else {
            pVarArr = pVarArr8;
            z11 = z21;
            hVar2 = null;
        }
        int i63 = i44;
        int i64 = 0;
        int i65 = 0;
        while (true) {
            int i66 = i61;
            if (i63 >= i66) {
                p[] pVarArr9 = pVarArr;
                int i67 = iT;
                int i68 = iY4;
                int i69 = iY3;
                int[] iArr14 = iArr13;
                int[] iArr15 = iArr12;
                boolean z22 = false;
                p pVar = pVarArr9[i67];
                if (pVar != null) {
                    qVar.n(pVar);
                }
                if ((hVar5.f89150b & 2) == 0 && (i13 = i53) != 0) {
                    int i71 = i54;
                    if (i71 != 0) {
                        int i72 = i71 + 2;
                        int iY15 = y(i71) * 3;
                        int[] iArr16 = new int[iY15];
                        int i73 = i72;
                        while (iY15 > 0) {
                            int i74 = iY15 - 1;
                            iArr16[i74] = i73 + 6;
                            int i75 = i74 - 1;
                            iArr16[i75] = y(i73 + 8);
                            iY15 = i75 - 1;
                            iArr16[iY15] = y(i73);
                            i73 += 10;
                        }
                        iArr3 = iArr16;
                    } else {
                        iArr3 = null;
                    }
                    int iY16 = y(i13);
                    int i76 = i13 + 2;
                    while (iY16 > 0) {
                        int iY17 = y(i76);
                        int iY18 = y(i76 + 2);
                        int iY19 = y(i76 + 8);
                        if (iArr3 != null) {
                            for (int i77 = 0; i77 < iArr3.length; i77 += 3) {
                                if (iArr3[i77] == iY17 && iArr3[i77 + 1] == iY19) {
                                    strX = x(iArr3[i77 + 2], cArr2);
                                }
                            }
                            strX = null;
                        } else {
                            strX = null;
                        }
                        qVar.q(x(i76 + 4, cArr2), x(i76 + 6, cArr2), strX, pVarArr9[iY17], pVarArr9[iY17 + iY18], iY19);
                        i76 += 10;
                        iY16--;
                        iArr15 = iArr15;
                    }
                }
                int[] iArr17 = iArr15;
                boolean z23 = true;
                int i78 = 32;
                if (iArr14 != null) {
                    int i79 = 0;
                    while (i79 < iArr14.length) {
                        if ((q(iArr14[i79]) >> (z23 ? 1 : 0)) == i78) {
                            int iF = f(hVar5, iArr14[i79]);
                            int i81 = iF + 2;
                            int i82 = hVar5.f89157i;
                            u uVar = hVar5.f89158j;
                            p[] pVarArr10 = hVar5.f89160l;
                            p[] pVarArr11 = hVar5.f89161m;
                            int[] iArr18 = hVar5.f89162n;
                            String strX3 = x(iF, cArr2);
                            iArr2 = iArr14;
                            i12 = i68;
                            cArr = cArr2;
                            hVar3 = hVar5;
                            z12 = z23 ? 1 : 0;
                            d(i81, cArr, z12, qVar.r(i82, uVar, pVarArr10, pVarArr11, iArr18, strX3, true));
                        } else {
                            iArr2 = iArr14;
                            cArr = cArr2;
                            hVar3 = hVar5;
                            z12 = z23 ? 1 : 0;
                            i12 = i68;
                        }
                        i79++;
                        cArr2 = cArr;
                        z23 = z12;
                        i68 = i12;
                        hVar5 = hVar3;
                        iArr14 = iArr2;
                        i78 = 32;
                        z22 = false;
                    }
                }
                char[] cArr3 = cArr2;
                h hVar6 = hVar5;
                boolean z24 = z23;
                int i83 = i68;
                int[] iArr19 = iArr17;
                if (iArr19 != null) {
                    int i84 = 0;
                    while (i84 < iArr19.length) {
                        if ((q(iArr19[i84]) >> (z24 ? 1 : 0)) == 32) {
                            int iF2 = f(hVar6, iArr19[i84]);
                            iArr = iArr19;
                            d(iF2 + 2, cArr3, z24, qVar.r(hVar6.f89157i, hVar6.f89158j, hVar6.f89160l, hVar6.f89161m, hVar6.f89162n, x(iF2, cArr3), false));
                        } else {
                            iArr = iArr19;
                        }
                        i84++;
                        iArr19 = iArr;
                    }
                }
                c cVar3 = cVar;
                while (cVar3 != null) {
                    c cVar4 = cVar3.f89115c;
                    cVar3.f89115c = null;
                    qVar.c(cVar3);
                    cVar3 = cVar4;
                }
                qVar.t(i69, i83);
                return;
            }
            int i85 = i63 - i44;
            p pVar2 = pVarArr[i85];
            if (pVar2 != null) {
                qVar2 = qVar;
                qVar2.n(pVar2);
                if ((hVar5.f89150b & 2) == 0 && (i37 = pVar2.f89214b) > 0) {
                    qVar2.p(i37, pVar2);
                }
            } else {
                qVar2 = qVar;
            }
            h hVar7 = hVar2;
            int iB = i52;
            while (true) {
                if (hVar7 != null) {
                    int i86 = hVar7.f89159k;
                    int i87 = i85;
                    if (i86 != i85) {
                        i28 = -1;
                        if (i86 != -1) {
                            i14 = i66;
                            i15 = i63;
                            pVarArr2 = pVarArr;
                            i16 = iT;
                            i17 = iY4;
                            i19 = i87;
                            i21 = iB;
                            i18 = iY3;
                            z13 = z19;
                        }
                    } else {
                        i28 = -1;
                    }
                    if (i86 != i28) {
                        boolean z25 = z19;
                        if (!z25 || z11) {
                            i29 = i66;
                            i31 = i63;
                            pVarArr3 = pVarArr;
                            i32 = iT;
                            i33 = iY4;
                            i34 = i87;
                            i35 = iB;
                            i36 = iY3;
                            z15 = z25;
                            qVar.g(-1, hVar7.f89164p, hVar7.f89166r, hVar7.f89167s, hVar7.f89168t);
                        } else {
                            i33 = iY4;
                            i34 = i87;
                            i36 = iY3;
                            z15 = z25;
                            i29 = i66;
                            i32 = iT;
                            i35 = iB;
                            i31 = i63;
                            pVarArr3 = pVarArr;
                            qVar.g(hVar7.f89163o, hVar7.f89165q, hVar7.f89166r, hVar7.f89167s, hVar7.f89168t);
                        }
                    } else {
                        i29 = i66;
                        i31 = i63;
                        pVarArr3 = pVarArr;
                        i32 = iT;
                        i33 = iY4;
                        i34 = i87;
                        i35 = iB;
                        i36 = iY3;
                        z15 = z19;
                    }
                    if (iY7 > 0) {
                        iB = b(i35, z15, z11, hVar7);
                        iY7--;
                        i85 = i34;
                        z19 = z15;
                        iY3 = i36;
                        i63 = i31;
                        pVarArr = pVarArr3;
                        i66 = i29;
                        iY4 = i33;
                        iT = i32;
                    } else {
                        iB = i35;
                        i85 = i34;
                        z19 = z15;
                        iY3 = i36;
                        i63 = i31;
                        pVarArr = pVarArr3;
                        i66 = i29;
                        iY4 = i33;
                        iT = i32;
                        hVar7 = null;
                    }
                } else {
                    i14 = i66;
                    i15 = i63;
                    pVarArr2 = pVarArr;
                    i16 = iT;
                    i17 = iY4;
                    i18 = iY3;
                    z13 = z19;
                    i19 = i85;
                    i21 = iB;
                }
            }
            int i88 = bArr[i15] & 255;
            switch (g.P[i88]) {
                case 0:
                    z14 = z11;
                    i22 = i21;
                    qVar2.i(i88);
                    i63 = i15 + 1;
                    i24 = i64;
                    iY = iY8;
                    iArr4 = iArr13;
                    break;
                case 1:
                    z14 = z11;
                    i22 = i21;
                    qVar2.k(i88, bArr[i15 + 1]);
                    i63 = i15 + 2;
                    i24 = i64;
                    iY = iY8;
                    iArr4 = iArr13;
                    break;
                case 2:
                    z14 = z11;
                    i22 = i21;
                    qVar2.k(i88, w(i15 + 1));
                    i24 = i64;
                    iY = iY8;
                    iArr4 = iArr13;
                    break;
                case 3:
                    z14 = z11;
                    i22 = i21;
                    qVar2.E(i88, bArr[i15 + 1] & 255);
                    i63 = i15 + 2;
                    i24 = i64;
                    iY = iY8;
                    iArr4 = iArr13;
                    break;
                case 4:
                    z14 = z11;
                    i22 = i21;
                    if (i88 > 54) {
                        int i89 = i88 - 59;
                        qVar2.E((i89 >> 2) + 54, i89 & 3);
                    } else {
                        int i91 = i88 - 26;
                        qVar2.E((i91 >> 2) + 21, i91 & 3);
                    }
                    i63 = i15 + 1;
                    i24 = i64;
                    iY = iY8;
                    iArr4 = iArr13;
                    break;
                case 5:
                    z14 = z11;
                    i22 = i21;
                    qVar2.D(i88, r(i15 + 1, cArr2));
                    i24 = i64;
                    iY = iY8;
                    iArr4 = iArr13;
                    break;
                case 6:
                case 7:
                    z14 = z11;
                    int i92 = this.f89119b[y(i15 + 1)];
                    boolean z26 = bArr[i92 + (-1)] == 11;
                    String strR = r(i92, cArr2);
                    int i93 = this.f89119b[y(i92 + 2)];
                    String strX4 = x(i93, cArr2);
                    String strX5 = x(i93 + 2, cArr2);
                    if (i88 < 182) {
                        qVar2.f(i88, strR, strX4, strX5);
                        i22 = i21;
                        i23 = i88;
                    } else {
                        i22 = i21;
                        i23 = i88;
                        qVar.v(i88, strR, strX4, strX5, z26);
                    }
                    i63 = i23 == 185 ? i15 + 5 : i15 + 3;
                    i24 = i64;
                    iY = iY8;
                    iArr4 = iArr13;
                    break;
                case 8:
                    z14 = z11;
                    int i94 = this.f89119b[y(i15 + 1)];
                    int i95 = hVar5.f89152d[y(i94)];
                    m mVar = (m) s(y(i95), cArr2);
                    int iY20 = y(i95 + 2);
                    Object[] objArr = new Object[iY20];
                    int i96 = i95 + 4;
                    for (int i97 = 0; i97 < iY20; i97++) {
                        objArr[i97] = s(y(i96), cArr2);
                        i96 += 2;
                    }
                    int i98 = this.f89119b[y(i94 + 2)];
                    qVar2.l(x(i98, cArr2), x(i98 + 2, cArr2), mVar, objArr);
                    i63 = i15 + 5;
                    i22 = i21;
                    i24 = i64;
                    iY = iY8;
                    iArr4 = iArr13;
                    break;
                case 9:
                    z14 = z11;
                    qVar2.m(i88, pVarArr2[i19 + w(i15 + 1)]);
                    i63 = i15 + 3;
                    i22 = i21;
                    i24 = i64;
                    iY = iY8;
                    iArr4 = iArr13;
                    break;
                case 10:
                    z14 = z11;
                    qVar2.m(i88 - 33, pVarArr2[i19 + t(i15 + 1)]);
                    i63 = i15 + 5;
                    i22 = i21;
                    i24 = i64;
                    iY = iY8;
                    iArr4 = iArr13;
                    break;
                case 11:
                    z14 = z11;
                    qVar2.o(s(bArr[i15 + 1] & 255, cArr2));
                    i63 = i15 + 2;
                    i22 = i21;
                    i24 = i64;
                    iY = iY8;
                    iArr4 = iArr13;
                    break;
                case 12:
                    z14 = z11;
                    qVar2.o(s(y(i15 + 1), cArr2));
                    i63 = i15 + 3;
                    i22 = i21;
                    i24 = i64;
                    iY = iY8;
                    iArr4 = iArr13;
                    break;
                case 13:
                    z14 = z11;
                    qVar2.h(bArr[i15 + 1] & 255, bArr[i15 + 2]);
                    i63 = i15 + 3;
                    i22 = i21;
                    i24 = i64;
                    iY = iY8;
                    iArr4 = iArr13;
                    break;
                case 14:
                    int i99 = (i15 + 4) - (i19 & 3);
                    int iT6 = i19 + t(i99);
                    int iT7 = t(i99 + 4);
                    int iT8 = t(i99 + 8);
                    int i100 = (iT8 - iT7) + 1;
                    p[] pVarArr12 = new p[i100];
                    z14 = z11;
                    int i101 = i99 + 12;
                    for (int i102 = 0; i102 < i100; i102++) {
                        pVarArr12[i102] = pVarArr2[i19 + t(i101)];
                        i101 += 4;
                    }
                    qVar2.z(iT7, iT8, pVarArr2[iT6], pVarArr12);
                    i63 = i101;
                    i22 = i21;
                    i24 = i64;
                    iY = iY8;
                    iArr4 = iArr13;
                    break;
                case 15:
                    int i103 = (i15 + 4) - (i19 & 3);
                    int iT9 = t(i103) + i19;
                    int iT10 = t(i103 + 4);
                    int[] iArr20 = new int[iT10];
                    p[] pVarArr13 = new p[iT10];
                    int i104 = i103 + 8;
                    int i105 = 0;
                    while (i105 < iT10) {
                        iArr20[i105] = t(i104);
                        pVarArr13[i105] = pVarArr2[t(i104 + 4) + i19];
                        i104 += 8;
                        i105++;
                        iT10 = iT10;
                    }
                    qVar2.s(pVarArr2[iT9], iArr20, pVarArr13);
                    i63 = i104;
                    z14 = z11;
                    i22 = i21;
                    i24 = i64;
                    iY = iY8;
                    iArr4 = iArr13;
                    break;
                case 16:
                default:
                    z14 = z11;
                    i22 = i21;
                    qVar2.w(r(i15 + 1, cArr2), bArr[i15 + 3] & 255);
                    i63 = i15 + 4;
                    i24 = i64;
                    iY = iY8;
                    iArr4 = iArr13;
                    break;
                case 17:
                    int i106 = bArr[i15 + 1] & 255;
                    if (i106 == 132) {
                        qVar2.h(y(i15 + 2), w(i15 + 4));
                        i25 = i15 + 6;
                    } else {
                        qVar2.E(i106, y(i15 + 2));
                        i25 = i15 + 4;
                    }
                    z14 = z11;
                    i22 = i21;
                    iY = iY8;
                    iArr4 = iArr13;
                    i63 = i25;
                    i24 = i64;
                    break;
            }
            while (iArr4 != null && i24 < iArr4.length && iY <= i19) {
                if (iY == i19) {
                    int iF3 = f(hVar5, iArr4[i24]);
                    d(iF3 + 2, cArr2, true, qVar2.j(hVar5.f89157i, hVar5.f89158j, x(iF3, cArr2), true));
                }
                i24++;
                iY = (i24 >= iArr4.length || q(iArr4[i24]) < 67) ? -1 : y(iArr4[i24] + 1);
            }
            int i107 = i65;
            int iY21 = iY9;
            int[] iArr21 = iArr12;
            while (iArr21 != null && i107 < iArr21.length && iY21 <= i19) {
                if (iY21 == i19) {
                    int iF4 = f(hVar5, iArr21[i107]);
                    i26 = i24;
                    i27 = iY;
                    hVar4 = hVar7;
                    d(iF4 + 2, cArr2, true, qVar2.j(hVar5.f89157i, hVar5.f89158j, x(iF4, cArr2), false));
                } else {
                    i26 = i24;
                    i27 = iY;
                    hVar4 = hVar7;
                }
                i107++;
                iY21 = (i107 >= iArr21.length || q(iArr21[i107]) < 67) ? -1 : y(iArr21[i107] + 1);
                i24 = i26;
                iY = i27;
                hVar7 = hVar4;
            }
            i64 = i24;
            iY9 = iY21;
            iArr12 = iArr21;
            iArr13 = iArr4;
            z19 = z13;
            iY8 = iY;
            iY3 = i18;
            hVar2 = hVar7;
            pVarArr = pVarArr2;
            i61 = i14;
            iY4 = i17;
            iT = i16;
            i52 = i22;
            z11 = z14;
            b11 = -1;
            i65 = i107;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int[] l(sk0.q r12, sk0.h r13, int r14, boolean r15) {
        /*
            r11 = this;
            char[] r0 = r13.f89151c
            int r1 = r11.y(r14)
            int[] r2 = new int[r1]
            int r14 = r14 + 2
            r3 = 0
        Lb:
            if (r3 >= r1) goto L89
            r2[r3] = r14
            int r4 = r11.t(r14)
            int r5 = r4 >>> 24
            r6 = 1
            if (r5 == 0) goto L55
            if (r5 == r6) goto L55
            r7 = 64
            if (r5 == r7) goto L31
            r7 = 65
            if (r5 == r7) goto L31
            switch(r5) {
                case 19: goto L2e;
                case 20: goto L2e;
                case 21: goto L2e;
                case 22: goto L55;
                default: goto L25;
            }
        L25:
            switch(r5) {
                case 71: goto L2b;
                case 72: goto L2b;
                case 73: goto L2b;
                case 74: goto L2b;
                case 75: goto L2b;
                default: goto L28;
            }
        L28:
            int r14 = r14 + 3
            goto L57
        L2b:
            int r14 = r14 + 4
            goto L57
        L2e:
            int r14 = r14 + 1
            goto L57
        L31:
            int r7 = r14 + 1
            int r7 = r11.y(r7)
        L37:
            if (r7 <= 0) goto L28
            int r8 = r14 + 3
            int r8 = r11.y(r8)
            int r9 = r14 + 5
            int r9 = r11.y(r9)
            sk0.p[] r10 = r13.f89156h
            r11.u(r8, r10)
            int r8 = r8 + r9
            sk0.p[] r9 = r13.f89156h
            r11.u(r8, r9)
            int r14 = r14 + 6
            int r7 = r7 + (-1)
            goto L37
        L55:
            int r14 = r14 + 2
        L57:
            int r7 = r11.q(r14)
            r8 = 66
            r9 = 0
            if (r5 != r8) goto L7d
            if (r7 != 0) goto L63
            goto L6a
        L63:
            sk0.u r9 = new sk0.u
            byte[] r5 = r11.f89118a
            r9.<init>(r5, r14)
        L6a:
            int r7 = r7 * 2
            int r7 = r7 + r6
            int r14 = r14 + r7
            int r5 = r14 + 2
            java.lang.String r14 = r11.x(r14, r0)
            sk0.a r14 = r12.A(r4, r9, r14, r15)
            int r14 = r11.d(r5, r0, r6, r14)
            goto L86
        L7d:
            int r14 = r14 + 3
            int r7 = r7 * 2
            int r14 = r14 + r7
            int r14 = r11.d(r14, r0, r6, r9)
        L86:
            int r3 = r3 + 1
            goto Lb
        L89:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: sk0.e.l(sk0.q, sk0.h, int, boolean):int[]");
    }

    private int o(f fVar, h hVar, int i11) {
        boolean z11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        String[] strArr;
        String str;
        int i19;
        int i21;
        char[] cArr = hVar.f89151c;
        hVar.f89153e = y(i11);
        hVar.f89154f = x(i11 + 2, cArr);
        hVar.f89155g = x(i11 + 4, cArr);
        int i22 = i11 + 6;
        int iT = i22;
        int i23 = 0;
        int i24 = 0;
        int i25 = 0;
        int i26 = 0;
        int i27 = 0;
        int i28 = 0;
        String[] strArr2 = null;
        String strX = null;
        c cVar = null;
        int i29 = 0;
        int i31 = 0;
        int i32 = 0;
        int i33 = 0;
        for (int iY = y(i22); iY > 0; iY--) {
            String strX2 = x(iT + 2, cArr);
            int i34 = i23;
            if (!"Code".equals(strX2)) {
                if ("Exceptions".equals(strX2)) {
                    int iY2 = y(iT + 8);
                    strArr2 = new String[iY2];
                    i12 = i24;
                    int i35 = iT + 10;
                    for (int i36 = 0; i36 < iY2; i36++) {
                        strArr2[i36] = r(i35, cArr);
                        i35 += 2;
                    }
                    i31 = i35;
                } else {
                    i12 = i24;
                    if ("Signature".equals(strX2)) {
                        strX = x(iT + 8, cArr);
                    } else {
                        if ("Deprecated".equals(strX2)) {
                            i19 = hVar.f89153e;
                            i21 = 131072;
                        } else if ("RuntimeVisibleAnnotations".equals(strX2)) {
                            i28 = iT + 8;
                        } else if ("RuntimeVisibleTypeAnnotations".equals(strX2)) {
                            i25 = iT + 8;
                        } else if ("AnnotationDefault".equals(strX2)) {
                            i26 = iT + 8;
                        } else if ("Synthetic".equals(strX2)) {
                            i19 = hVar.f89153e;
                            i21 = 266240;
                        } else if ("RuntimeInvisibleAnnotations".equals(strX2)) {
                            i27 = iT + 8;
                        } else if ("RuntimeInvisibleTypeAnnotations".equals(strX2)) {
                            i24 = iT + 8;
                            i23 = i34;
                        } else if ("RuntimeVisibleParameterAnnotations".equals(strX2)) {
                            i32 = iT + 8;
                        } else if ("RuntimeInvisibleParameterAnnotations".equals(strX2)) {
                            i23 = iT + 8;
                            i24 = i12;
                        } else if ("MethodParameters".equals(strX2)) {
                            i29 = iT + 8;
                        } else {
                            i13 = i34;
                            i14 = i12;
                            i15 = i25;
                            i16 = i26;
                            i17 = i27;
                            i18 = i28;
                            strArr = strArr2;
                            str = strX;
                            c cVarI = i(hVar.f89149a, strX2, iT + 8, t(iT + 4), cArr, -1, null);
                            if (cVarI != null) {
                                cVarI.f89115c = cVar;
                                cVar = cVarI;
                            }
                            i26 = i16;
                            strArr2 = strArr;
                            strX = str;
                            i23 = i13;
                            i24 = i14;
                            i25 = i15;
                            i27 = i17;
                            i28 = i18;
                        }
                        hVar.f89153e = i19 | i21;
                        i15 = i25;
                        i16 = i26;
                        i17 = i27;
                        i18 = i28;
                        str = strX;
                        i14 = i12;
                        i13 = i34;
                        strArr = strArr2;
                        i26 = i16;
                        strArr2 = strArr;
                        strX = str;
                        i23 = i13;
                        i24 = i14;
                        i25 = i15;
                        i27 = i17;
                        i28 = i18;
                    }
                }
                i24 = i12;
                i23 = i34;
            } else if ((hVar.f89150b & 1) == 0) {
                i33 = iT + 8;
                i23 = i34;
            } else {
                i14 = i24;
                i15 = i25;
                i16 = i26;
                i17 = i27;
                i18 = i28;
                str = strX;
                i13 = i34;
                strArr = strArr2;
                i26 = i16;
                strArr2 = strArr;
                strX = str;
                i23 = i13;
                i24 = i14;
                i25 = i15;
                i27 = i17;
                i28 = i18;
            }
            iT += t(iT + 4) + 6;
        }
        int i37 = i23;
        int i38 = i24;
        int i39 = i25;
        int i41 = i26;
        int i42 = i27;
        int i43 = i28;
        String[] strArr3 = strArr2;
        String str2 = strX;
        int i44 = iT + 2;
        q qVarG = fVar.g(hVar.f89153e, hVar.f89154f, hVar.f89155g, str2, strArr3);
        if (qVarG == null) {
            return i44;
        }
        if (qVarG instanceof r) {
            r rVar = (r) qVarG;
            if (rVar.f89227c.f89125c == this && str2 == rVar.f89232h) {
                if (strArr3 != null) {
                    if (strArr3.length == rVar.f89235k) {
                        int length = strArr3.length - 1;
                        while (length >= 0) {
                            int i45 = i31 - 2;
                            if (rVar.f89236l[length] == y(i45)) {
                                length--;
                                i31 = i45;
                            }
                        }
                        z11 = true;
                    }
                    z11 = false;
                    break;
                } else {
                    if (rVar.f89235k != 0) {
                        z11 = false;
                        break;
                    }
                    z11 = true;
                }
                if (z11) {
                    rVar.f89233i = i22;
                    rVar.f89234j = i44 - i22;
                    return i44;
                }
            }
        }
        if (i29 != 0) {
            int i46 = this.f89118a[i29] & 255;
            int i47 = i29 + 1;
            while (i46 > 0) {
                qVarG.x(x(i47, cArr), y(i47 + 2));
                i46--;
                i47 += 4;
            }
        }
        if (i41 != 0) {
            a aVarB = qVarG.b();
            c(i41, cArr, null, aVarB);
            if (aVarB != null) {
                aVarB.d();
            }
        }
        if (i43 != 0) {
            int iD = i43 + 2;
            for (int iY3 = y(i43); iY3 > 0; iY3--) {
                iD = d(iD + 2, cArr, true, qVarG.a(x(iD, cArr), true));
            }
        }
        if (i42 != 0) {
            int iY4 = y(i42);
            int iD2 = i42 + 2;
            while (iY4 > 0) {
                iY4--;
                iD2 = d(iD2 + 2, cArr, true, qVarG.a(x(iD2, cArr), false));
            }
        }
        if (i39 != 0) {
            int iD3 = i39 + 2;
            for (int iY5 = y(i39); iY5 > 0; iY5--) {
                int iF = f(hVar, iD3);
                iD3 = d(iF + 2, cArr, true, qVarG.C(hVar.f89157i, hVar.f89158j, x(iF, cArr), true));
            }
        }
        if (i38 != 0) {
            int iD4 = i38 + 2;
            for (int iY6 = y(i38); iY6 > 0; iY6--) {
                int iF2 = f(hVar, iD4);
                iD4 = d(iF2 + 2, cArr, true, qVarG.C(hVar.f89157i, hVar.f89158j, x(iF2, cArr), false));
            }
        }
        int i48 = i32;
        if (i48 != 0) {
            p(qVarG, hVar, i48, true);
        }
        if (i37 != 0) {
            p(qVarG, hVar, i37, false);
        }
        while (cVar != null) {
            c cVar2 = cVar.f89115c;
            cVar.f89115c = null;
            qVarG.c(cVar);
            cVar = cVar2;
        }
        int i49 = i33;
        if (i49 != 0) {
            qVarG.d();
            k(qVarG, hVar, i49);
        }
        qVarG.e();
        return i44;
    }

    private void p(q qVar, h hVar, int i11, boolean z11) {
        int iD = i11 + 1;
        int i12 = this.f89118a[i11] & 255;
        int length = t.e(hVar.f89155g).length - i12;
        int i13 = 0;
        while (i13 < length) {
            a aVarY = qVar.y(i13, "Ljava/lang/Synthetic;", false);
            if (aVarY != null) {
                aVarY.d();
            }
            i13++;
        }
        char[] cArr = hVar.f89151c;
        while (i13 < i12 + length) {
            iD += 2;
            for (int iY = y(iD); iY > 0; iY--) {
                iD = d(iD + 2, cArr, true, qVar.y(i13, x(iD, cArr), z11));
            }
            i13++;
        }
    }

    public void m(f fVar, int i11) {
        n(fVar, new c[0], i11);
    }

    public void n(f fVar, c[] cVarArr, int i11) {
        int i12;
        String str;
        String str2;
        String[] strArr;
        String str3;
        c cVar;
        int i13;
        int i14 = this.f89122e;
        char[] cArr = new char[this.f89121d];
        h hVar = new h();
        hVar.f89149a = cVarArr;
        hVar.f89150b = i11;
        hVar.f89151c = cArr;
        int iY = y(i14);
        String strR = r(i14 + 2, cArr);
        String strR2 = r(i14 + 4, cArr);
        int iY2 = y(i14 + 6);
        String[] strArr2 = new String[iY2];
        int i15 = i14 + 8;
        for (int i16 = 0; i16 < iY2; i16++) {
            strArr2[i16] = r(i15, cArr);
            i15 += 2;
        }
        int iA = a();
        int iT = iA;
        int i17 = iY;
        int iY3 = y(iA);
        int i18 = 0;
        String strX = null;
        String strH = null;
        String strX2 = null;
        String strX3 = null;
        String str4 = null;
        String strX4 = null;
        int i19 = 0;
        int i21 = 0;
        int i22 = 0;
        int i23 = 0;
        c cVar2 = null;
        while (iY3 > 0) {
            String strX5 = x(iT + 2, cArr);
            if ("SourceFile".equals(strX5)) {
                strX2 = x(iT + 8, cArr);
            } else if ("InnerClasses".equals(strX5)) {
                i23 = iT + 8;
            } else if ("EnclosingMethod".equals(strX5)) {
                String strR3 = r(iT + 8, cArr);
                int iY4 = y(iT + 10);
                if (iY4 != 0) {
                    strX4 = x(this.f89119b[iY4], cArr);
                    strX = x(this.f89119b[iY4] + 2, cArr);
                }
                str4 = strR3;
            } else if ("Signature".equals(strX5)) {
                strX3 = x(iT + 8, cArr);
            } else if ("RuntimeVisibleAnnotations".equals(strX5)) {
                i18 = iT + 8;
            } else if ("RuntimeVisibleTypeAnnotations".equals(strX5)) {
                i21 = iT + 8;
            } else {
                if ("Deprecated".equals(strX5)) {
                    i13 = 131072;
                } else if ("Synthetic".equals(strX5)) {
                    i13 = 266240;
                } else if ("SourceDebugExtension".equals(strX5)) {
                    int iT2 = t(iT + 4);
                    strH = h(iT + 8, iT2, new char[iT2]);
                } else if ("RuntimeInvisibleAnnotations".equals(strX5)) {
                    i19 = iT + 8;
                } else if ("RuntimeInvisibleTypeAnnotations".equals(strX5)) {
                    i22 = iT + 8;
                } else {
                    if ("BootstrapMethods".equals(strX5)) {
                        int iY5 = y(iT + 8);
                        int[] iArr = new int[iY5];
                        int iY6 = iT + 10;
                        int i24 = 0;
                        while (i24 < iY5) {
                            iArr[i24] = iY6;
                            iY6 += (y(iY6 + 2) + 2) << 1;
                            i24++;
                            i18 = i18;
                        }
                        hVar.f89152d = iArr;
                        str = strX;
                        str2 = strH;
                        str3 = strX2;
                        strArr = strArr2;
                        cVar = cVar2;
                        i12 = i18;
                    } else {
                        i12 = i18;
                        str = strX;
                        str2 = strH;
                        strArr = strArr2;
                        str3 = strX2;
                        c cVarI = i(cVarArr, strX5, iT + 8, t(iT + 4), cArr, -1, null);
                        cVar = cVar2;
                        if (cVarI != null) {
                            cVarI.f89115c = cVar;
                            cVar2 = cVarI;
                        }
                        strX2 = str3;
                        i18 = i12;
                        strX = str;
                        strH = str2;
                        iT += t(iT + 4) + 6;
                        iY3--;
                        strArr2 = strArr;
                    }
                    cVar2 = cVar;
                    strX2 = str3;
                    i18 = i12;
                    strX = str;
                    strH = str2;
                    iT += t(iT + 4) + 6;
                    iY3--;
                    strArr2 = strArr;
                }
                i17 |= i13;
            }
            strArr = strArr2;
            iT += t(iT + 4) + 6;
            iY3--;
            strArr2 = strArr;
        }
        int i25 = i18;
        String str5 = strX;
        String str6 = strH;
        String str7 = strX2;
        c cVar3 = cVar2;
        fVar.a(t(this.f89119b[1] - 7), i17, strR, strX3, strR2, strArr2);
        if ((i11 & 2) == 0 && (str7 != null || str6 != null)) {
            fVar.i(str7, str6);
        }
        String str8 = str4;
        if (str8 != null) {
            fVar.h(str8, strX4, str5);
        }
        if (i25 != 0) {
            int iD = i25 + 2;
            for (int iY7 = y(i25); iY7 > 0; iY7--) {
                iD = d(iD + 2, cArr, true, fVar.b(x(iD, cArr), true));
            }
        }
        int i26 = i19;
        if (i26 != 0) {
            int iD2 = i26 + 2;
            for (int iY8 = y(i26); iY8 > 0; iY8--) {
                iD2 = d(iD2 + 2, cArr, true, fVar.b(x(iD2, cArr), false));
            }
        }
        int i27 = i21;
        if (i27 != 0) {
            int iD3 = i27 + 2;
            for (int iY9 = y(i27); iY9 > 0; iY9--) {
                int iF = f(hVar, iD3);
                iD3 = d(iF + 2, cArr, true, fVar.j(hVar.f89157i, hVar.f89158j, x(iF, cArr), true));
            }
        }
        int i28 = i22;
        if (i28 != 0) {
            int iD4 = i28 + 2;
            for (int iY10 = y(i28); iY10 > 0; iY10--) {
                int iF2 = f(hVar, iD4);
                iD4 = d(iF2 + 2, cArr, true, fVar.j(hVar.f89157i, hVar.f89158j, x(iF2, cArr), false));
            }
        }
        while (cVar3 != null) {
            c cVar4 = cVar3.f89115c;
            cVar3.f89115c = null;
            fVar.c(cVar3);
            cVar3 = cVar4;
        }
        int i29 = i23;
        if (i29 != 0) {
            int i31 = i29 + 2;
            for (int iY11 = y(i29); iY11 > 0; iY11--) {
                fVar.f(r(i31, cArr), r(i31 + 2, cArr), x(i31 + 4, cArr), y(i31 + 6));
                i31 += 8;
            }
        }
        int iE = this.f89122e + 10 + (iY2 * 2);
        for (int iY12 = y(iE - 2); iY12 > 0; iY12--) {
            iE = e(fVar, hVar, iE);
        }
        int iO = iE + 2;
        for (int iY13 = y(iO - 2); iY13 > 0; iY13--) {
            iO = o(fVar, hVar, iO);
        }
        fVar.d();
    }

    public int q(int i11) {
        return this.f89118a[i11] & 255;
    }

    public String r(int i11, char[] cArr) {
        return x(this.f89119b[y(i11)], cArr);
    }

    public Object s(int i11, char[] cArr) {
        int i12 = this.f89119b[i11];
        byte b11 = this.f89118a[i12 - 1];
        if (b11 == 16) {
            return t.l(x(i12, cArr));
        }
        switch (b11) {
            case 3:
                return new Integer(t(i12));
            case 4:
                return new Float(Float.intBitsToFloat(t(i12)));
            case 5:
                return new Long(v(i12));
            case 6:
                return new Double(Double.longBitsToDouble(v(i12)));
            case 7:
                return t.m(x(i12, cArr));
            case 8:
                return x(i12, cArr);
            default:
                int iQ = q(i12);
                int[] iArr = this.f89119b;
                int i13 = iArr[y(i12 + 1)];
                String strR = r(i13, cArr);
                int i14 = iArr[y(i13 + 2)];
                return new m(iQ, strR, x(i14, cArr), x(i14 + 2, cArr));
        }
    }

    public int t(int i11) {
        byte[] bArr = this.f89118a;
        return (bArr[i11 + 3] & 255) | ((bArr[i11] & 255) << 24) | ((bArr[i11 + 1] & 255) << 16) | ((bArr[i11 + 2] & 255) << 8);
    }

    protected p u(int i11, p[] pVarArr) {
        if (pVarArr[i11] == null) {
            pVarArr[i11] = new p();
        }
        return pVarArr[i11];
    }

    public long v(int i11) {
        return (((long) t(i11)) << 32) | (((long) t(i11 + 4)) & 4294967295L);
    }

    public short w(int i11) {
        byte[] bArr = this.f89118a;
        return (short) ((bArr[i11 + 1] & 255) | ((bArr[i11] & 255) << 8));
    }

    public String x(int i11, char[] cArr) {
        int iY = y(i11);
        if (i11 == 0 || iY == 0) {
            return null;
        }
        String[] strArr = this.f89120c;
        String str = strArr[iY];
        if (str != null) {
            return str;
        }
        int i12 = this.f89119b[iY];
        String strH = h(i12 + 2, y(i12), cArr);
        strArr[iY] = strH;
        return strH;
    }

    public int y(int i11) {
        byte[] bArr = this.f89118a;
        return (bArr[i11 + 1] & 255) | ((bArr[i11] & 255) << 8);
    }

    public e(byte[] bArr, int i11, int i12) {
        this.f89118a = bArr;
        if (w(i11 + 6) > 52) {
            throw new IllegalArgumentException();
        }
        int[] iArr = new int[y(i11 + 8)];
        this.f89119b = iArr;
        int length = iArr.length;
        this.f89120c = new String[length];
        int i13 = i11 + 10;
        int i14 = 0;
        int i15 = 1;
        while (i15 < length) {
            int i16 = i13 + 1;
            this.f89119b[i15] = i16;
            byte b11 = bArr[i13];
            int iY = 3;
            if (b11 == 1) {
                iY = 3 + y(i16);
                if (iY > i14) {
                    i14 = iY;
                }
            } else if (b11 == 15) {
                iY = 4;
            } else if (b11 != 18 && b11 != 3 && b11 != 4) {
                if (b11 != 5 && b11 != 6) {
                    switch (b11) {
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                            iY = 5;
                            break;
                    }
                } else {
                    i15++;
                    iY = 9;
                }
            } else {
                iY = 5;
            }
            i13 += iY;
            i15++;
        }
        this.f89121d = i14;
        this.f89122e = i13;
    }
}
