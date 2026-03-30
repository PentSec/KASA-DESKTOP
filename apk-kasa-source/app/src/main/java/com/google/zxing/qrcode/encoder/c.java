package com.google.zxing.qrcode.encoder;

/* JADX INFO: compiled from: MaskUtil.java */
/* JADX INFO: loaded from: classes2.dex */
final class c {
    static int a(m4.a aVar) {
        return b(aVar, true) + b(aVar, false);
    }

    private static int b(m4.a aVar, boolean z11) {
        int iD = z11 ? aVar.d() : aVar.e();
        int iE = z11 ? aVar.e() : aVar.d();
        byte[][] bArrC = aVar.c();
        int i11 = 0;
        for (int i12 = 0; i12 < iD; i12++) {
            byte b11 = -1;
            int i13 = 0;
            for (int i14 = 0; i14 < iE; i14++) {
                byte b12 = z11 ? bArrC[i12][i14] : bArrC[i14][i12];
                if (b12 == b11) {
                    i13++;
                } else {
                    if (i13 >= 5) {
                        i11 += (i13 - 5) + 3;
                    }
                    i13 = 1;
                    b11 = b12;
                }
            }
            if (i13 >= 5) {
                i11 += (i13 - 5) + 3;
            }
        }
        return i11;
    }

    static int c(m4.a aVar) {
        byte[][] bArrC = aVar.c();
        int iE = aVar.e();
        int iD = aVar.d();
        int i11 = 0;
        for (int i12 = 0; i12 < iD - 1; i12++) {
            byte[] bArr = bArrC[i12];
            int i13 = 0;
            while (i13 < iE - 1) {
                byte b11 = bArr[i13];
                int i14 = i13 + 1;
                if (b11 == bArr[i14]) {
                    byte[] bArr2 = bArrC[i12 + 1];
                    if (b11 == bArr2[i13] && b11 == bArr2[i14]) {
                        i11++;
                    }
                }
                i13 = i14;
            }
        }
        return i11 * 3;
    }

    static int d(m4.a aVar) {
        byte[][] bArrC = aVar.c();
        int iE = aVar.e();
        int iD = aVar.d();
        int i11 = 0;
        for (int i12 = 0; i12 < iD; i12++) {
            for (int i13 = 0; i13 < iE; i13++) {
                byte[] bArr = bArrC[i12];
                int i14 = i13 + 6;
                if (i14 < iE && bArr[i13] == 1 && bArr[i13 + 1] == 0 && bArr[i13 + 2] == 1 && bArr[i13 + 3] == 1 && bArr[i13 + 4] == 1 && bArr[i13 + 5] == 0 && bArr[i14] == 1 && (g(bArr, i13 - 4, i13) || g(bArr, i13 + 7, i13 + 11))) {
                    i11++;
                }
                int i15 = i12 + 6;
                if (i15 < iD && bArrC[i12][i13] == 1 && bArrC[i12 + 1][i13] == 0 && bArrC[i12 + 2][i13] == 1 && bArrC[i12 + 3][i13] == 1 && bArrC[i12 + 4][i13] == 1 && bArrC[i12 + 5][i13] == 0 && bArrC[i15][i13] == 1 && (h(bArrC, i13, i12 - 4, i12) || h(bArrC, i13, i12 + 7, i12 + 11))) {
                    i11++;
                }
            }
        }
        return i11 * 40;
    }

    static int e(m4.a aVar) {
        byte[][] bArrC = aVar.c();
        int iE = aVar.e();
        int iD = aVar.d();
        int i11 = 0;
        for (int i12 = 0; i12 < iD; i12++) {
            byte[] bArr = bArrC[i12];
            for (int i13 = 0; i13 < iE; i13++) {
                if (bArr[i13] == 1) {
                    i11++;
                }
            }
        }
        int iD2 = aVar.d() * aVar.e();
        return ((Math.abs((i11 * 2) - iD2) * 10) / iD2) * 10;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0045 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static boolean f(int r1, int r2, int r3) {
        /*
            r0 = 1
            switch(r1) {
                case 0: goto L3f;
                case 1: goto L40;
                case 2: goto L3c;
                case 3: goto L38;
                case 4: goto L33;
                case 5: goto L2c;
                case 6: goto L24;
                case 7: goto L1b;
                default: goto L4;
            }
        L4:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r0 = "Invalid mask pattern: "
            r3.append(r0)
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            r2.<init>(r1)
            throw r2
        L1b:
            int r1 = r3 * r2
            int r1 = r1 % 3
            int r3 = r3 + r2
            r2 = r3 & 1
            int r1 = r1 + r2
            goto L2a
        L24:
            int r3 = r3 * r2
            r1 = r3 & 1
            int r3 = r3 % 3
            int r1 = r1 + r3
        L2a:
            r1 = r1 & r0
            goto L42
        L2c:
            int r3 = r3 * r2
            r1 = r3 & 1
            int r3 = r3 % 3
            int r1 = r1 + r3
            goto L42
        L33:
            int r3 = r3 / 2
            int r2 = r2 / 3
            goto L3f
        L38:
            int r3 = r3 + r2
            int r1 = r3 % 3
            goto L42
        L3c:
            int r1 = r2 % 3
            goto L42
        L3f:
            int r3 = r3 + r2
        L40:
            r1 = r3 & 1
        L42:
            if (r1 != 0) goto L45
            goto L46
        L45:
            r0 = 0
        L46:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.encoder.c.f(int, int, int):boolean");
    }

    private static boolean g(byte[] bArr, int i11, int i12) {
        if (i11 < 0 || bArr.length < i12) {
            return false;
        }
        while (i11 < i12) {
            if (bArr[i11] == 1) {
                return false;
            }
            i11++;
        }
        return true;
    }

    private static boolean h(byte[][] bArr, int i11, int i12, int i13) {
        if (i12 < 0 || bArr.length < i13) {
            return false;
        }
        while (i12 < i13) {
            if (bArr[i12][i11] == 1) {
                return false;
            }
            i12++;
        }
        return true;
    }
}
