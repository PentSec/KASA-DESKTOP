package sk0;

import androidx.databinding.library.baseAdapters.BR;

/* JADX INFO: loaded from: classes8.dex */
final class l {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final int[] f89185i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    p f89186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int[] f89187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int[] f89188c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int[] f89189d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int[] f89190e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f89191f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f89192g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int[] f89193h;

    static {
        a();
        int[] iArr = new int[BR.supportMap];
        for (int i11 = 0; i11 < 202; i11++) {
            iArr[i11] = "EFFFFFFFFGGFFFGGFFFEEFGFGFEEEEEEEEEEEEEEEEEEEEDEDEDDDDDCDCDEEEEEEEEEEEEEEEEEEEEBABABBBBDCFFFGGGEDCDCDCDCDCDCDCDCDCDCEEEEDDDDDDDCDCDCEFEFDDEEFFDEDEEEBDDBBDDDDDDCCCCCCCCEFEDDDCDCDEEEEEEEEEEFEEEEEEDDEEDDEE".charAt(i11) - 'E';
        }
        f89185i = iArr;
    }

    l() {
    }

    private int b() {
        int i11 = this.f89191f;
        if (i11 > 0) {
            int[] iArr = this.f89190e;
            int i12 = i11 - 1;
            this.f89191f = i12;
            return iArr[i12];
        }
        p pVar = this.f89186a;
        int i13 = pVar.f89218f - 1;
        pVar.f89218f = i13;
        return (-i13) | 50331648;
    }

    private int c(int i11) {
        int[] iArr = this.f89189d;
        if (iArr == null || i11 >= iArr.length) {
            return i11 | 33554432;
        }
        int i12 = iArr[i11];
        if (i12 != 0) {
            return i12;
        }
        int i13 = i11 | 33554432;
        iArr[i11] = i13;
        return i13;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004d A[LOOP:0: B:10:0x0022->B:21:0x004d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int d(sk0.g r7, int r8) {
        /*
            r6 = this;
            r0 = 16777222(0x1000006, float:2.3509904E-38)
            r1 = 24117248(0x1700000, float:4.4081038E-38)
            if (r8 != r0) goto Lf
            java.lang.String r0 = r7.f89139q
        L9:
            int r7 = r7.D(r0)
            r7 = r7 | r1
            goto L21
        Lf:
            r0 = -1048576(0xfffffffffff00000, float:NaN)
            r0 = r0 & r8
            r2 = 25165824(0x1800000, float:4.7019774E-38)
            if (r0 != r2) goto L50
            sk0.o[] r0 = r7.f89135m
            r2 = 1048575(0xfffff, float:1.469367E-39)
            r2 = r2 & r8
            r0 = r0[r2]
            java.lang.String r0 = r0.f89208e
            goto L9
        L21:
            r0 = 0
        L22:
            int r1 = r6.f89192g
            if (r0 >= r1) goto L50
            int[] r1 = r6.f89193h
            r1 = r1[r0]
            r2 = -268435456(0xfffffffff0000000, float:-1.5845633E29)
            r2 = r2 & r1
            r3 = 251658240(0xf000000, float:6.3108872E-30)
            r3 = r3 & r1
            r4 = 33554432(0x2000000, float:9.403955E-38)
            r5 = 8388607(0x7fffff, float:1.1754942E-38)
            if (r3 != r4) goto L3e
            int[] r3 = r6.f89187b
            r1 = r1 & r5
            r1 = r3[r1]
        L3c:
            int r1 = r1 + r2
            goto L4a
        L3e:
            r4 = 50331648(0x3000000, float:3.761582E-37)
            if (r3 != r4) goto L4a
            int[] r3 = r6.f89188c
            int r4 = r3.length
            r1 = r1 & r5
            int r4 = r4 - r1
            r1 = r3[r4]
            goto L3c
        L4a:
            if (r8 != r1) goto L4d
            return r7
        L4d:
            int r0 = r0 + 1
            goto L22
        L50:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: sk0.l.d(sk0.g, int):int");
    }

    private void e(int i11, int i12) {
        if (this.f89189d == null) {
            this.f89189d = new int[10];
        }
        int length = this.f89189d.length;
        if (i11 >= length) {
            int[] iArr = new int[Math.max(i11 + 1, length * 2)];
            System.arraycopy(this.f89189d, 0, iArr, 0, length);
            this.f89189d = iArr;
        }
        this.f89189d[i11] = i12;
    }

    private void g(String str) {
        char cCharAt = str.charAt(0);
        if (cCharAt == '(') {
            n((t.f(str) >> 2) - 1);
        } else if (cCharAt == 'J' || cCharAt == 'D') {
            n(2);
        } else {
            n(1);
        }
    }

    private void i(g gVar, String str) {
        int iL = l(gVar, str);
        if (iL != 0) {
            m(iL);
            if (iL == 16777220 || iL == 16777219) {
                m(16777216);
            }
        }
    }

    private static boolean j(g gVar, int i11, int[] iArr, int i12) {
        int iMin;
        int i13 = iArr[i12];
        if (i13 == i11) {
            return false;
        }
        if ((268435455 & i11) == 16777221) {
            if (i13 == 16777221) {
                return false;
            }
            i11 = 16777221;
        }
        if (i13 == 0) {
            iArr[i12] = i11;
            return true;
        }
        int i14 = i13 & 267386880;
        int iD = 16777216;
        if (i14 == 24117248 || (i13 & (-268435456)) != 0) {
            if (i11 == 16777221) {
                return false;
            }
            if ((i11 & (-1048576)) != ((-1048576) & i13)) {
                int i15 = i11 & 267386880;
                if (i15 == 24117248 || (i11 & (-268435456)) != 0) {
                    int i16 = i11 & (-268435456);
                    int i17 = ((i16 == 0 || i15 == 24117248) ? 0 : -268435456) + i16;
                    int i18 = i13 & (-268435456);
                    iMin = Math.min(i17, ((i18 == 0 || i14 == 24117248) ? 0 : -268435456) + i18);
                    iD = iMin | 24117248 | gVar.D("java/lang/Object");
                }
            } else if (i14 == 24117248) {
                iD = (i11 & (-268435456)) | 24117248 | gVar.l(i11 & 1048575, 1048575 & i13);
            } else {
                iMin = (i13 & (-268435456)) - 268435456;
                iD = iMin | 24117248 | gVar.D("java/lang/Object");
            }
        } else if (i13 == 16777221) {
            if ((i11 & 267386880) != 24117248 && (i11 & (-268435456)) == 0) {
                i11 = 16777216;
            }
            iD = i11;
        }
        if (i13 == iD) {
            return false;
        }
        iArr[i12] = iD;
        return true;
    }

    private static int l(g gVar, String str) {
        int iIndexOf = str.charAt(0) == '(' ? str.indexOf(41) + 1 : 0;
        char cCharAt = str.charAt(iIndexOf);
        int iD = 16777218;
        if (cCharAt == 'F') {
            return 16777218;
        }
        if (cCharAt == 'L') {
            return gVar.D(str.substring(iIndexOf + 1, str.length() - 1)) | 24117248;
        }
        if (cCharAt != 'S') {
            if (cCharAt == 'V') {
                return 0;
            }
            if (cCharAt != 'Z' && cCharAt != 'I') {
                if (cCharAt == 'J') {
                    return 16777220;
                }
                switch (cCharAt) {
                    case 'B':
                    case 'C':
                        break;
                    case 'D':
                        return 16777219;
                    default:
                        int i11 = iIndexOf + 1;
                        while (str.charAt(i11) == '[') {
                            i11++;
                        }
                        char cCharAt2 = str.charAt(i11);
                        if (cCharAt2 != 'F') {
                            if (cCharAt2 == 'S') {
                                iD = 16777228;
                            } else if (cCharAt2 == 'Z') {
                                iD = 16777225;
                            } else if (cCharAt2 == 'I') {
                                iD = 16777217;
                            } else if (cCharAt2 != 'J') {
                                switch (cCharAt2) {
                                    case 'B':
                                        iD = 16777226;
                                        break;
                                    case 'C':
                                        iD = 16777227;
                                        break;
                                    case 'D':
                                        iD = 16777219;
                                        break;
                                    default:
                                        iD = gVar.D(str.substring(i11 + 1, str.length() - 1)) | 24117248;
                                        break;
                                }
                            } else {
                                iD = 16777220;
                            }
                        }
                        return ((i11 - iIndexOf) << 28) | iD;
                }
            }
        }
        return 16777217;
    }

    private void m(int i11) {
        if (this.f89190e == null) {
            this.f89190e = new int[10];
        }
        int length = this.f89190e.length;
        int i12 = this.f89191f;
        if (i12 >= length) {
            int[] iArr = new int[Math.max(i12 + 1, length * 2)];
            System.arraycopy(this.f89190e, 0, iArr, 0, length);
            this.f89190e = iArr;
        }
        int[] iArr2 = this.f89190e;
        int i13 = this.f89191f;
        int i14 = i13 + 1;
        this.f89191f = i14;
        iArr2[i13] = i11;
        p pVar = this.f89186a;
        int i15 = pVar.f89218f + i14;
        if (i15 > pVar.f89219g) {
            pVar.f89219g = i15;
        }
    }

    private void n(int i11) {
        int i12 = this.f89191f;
        if (i12 >= i11) {
            this.f89191f = i12 - i11;
            return;
        }
        this.f89186a.f89218f -= i11 - i12;
        this.f89191f = 0;
    }

    private void o(int i11) {
        if (this.f89193h == null) {
            this.f89193h = new int[2];
        }
        int length = this.f89193h.length;
        int i12 = this.f89192g;
        if (i12 >= length) {
            int[] iArr = new int[Math.max(i12 + 1, length * 2)];
            System.arraycopy(this.f89193h, 0, iArr, 0, length);
            this.f89193h = iArr;
        }
        int[] iArr2 = this.f89193h;
        int i13 = this.f89192g;
        this.f89192g = i13 + 1;
        iArr2[i13] = i11;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x004b, code lost:
    
        if (r1.charAt(0) == '[') goto L14;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0201  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void f(int r17, int r18, sk0.g r19, sk0.o r20) {
        /*
            Method dump skipped, instruction units count: 938
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sk0.l.f(int, int, sk0.g, sk0.o):void");
    }

    void h(g gVar, int i11, t[] tVarArr, int i12) {
        int i13;
        int[] iArr = new int[i12];
        this.f89187b = iArr;
        this.f89188c = new int[0];
        if ((i11 & 8) == 0) {
            i13 = 1;
            if ((i11 & 524288) == 0) {
                iArr[0] = gVar.D(gVar.f89139q) | 24117248;
            } else {
                iArr[0] = 16777222;
            }
        } else {
            i13 = 0;
        }
        for (t tVar : tVarArr) {
            int iL = l(gVar, tVar.g());
            int[] iArr2 = this.f89187b;
            int i14 = i13 + 1;
            iArr2[i13] = iL;
            if (iL == 16777220 || iL == 16777219) {
                iArr2[i14] = 16777216;
                i13 = i14 + 1;
            } else {
                i13 = i14;
            }
        }
        while (i13 < i12) {
            this.f89187b[i13] = 16777216;
            i13++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0109 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    boolean k(sk0.g r19, sk0.l r20, int r21) {
        /*
            Method dump skipped, instruction units count: 278
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sk0.l.k(sk0.g, sk0.l, int):boolean");
    }

    static /* synthetic */ void a() {
    }
}
