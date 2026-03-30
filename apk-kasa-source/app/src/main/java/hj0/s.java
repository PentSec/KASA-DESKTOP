package hj0;

import hj0.d;
import hj0.h;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final BigInteger f77421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final BigInteger f77422b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final BigInteger f77423c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final z[] f77424d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[][] f77425e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final z[] f77426f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final byte[][] f77427g;

    static {
        BigInteger bigInteger = c.f77352b;
        BigInteger bigIntegerNegate = bigInteger.negate();
        f77421a = bigIntegerNegate;
        f77422b = c.f77353c.negate();
        BigInteger bigIntegerNegate2 = c.f77354d.negate();
        f77423c = bigIntegerNegate2;
        BigInteger bigInteger2 = c.f77351a;
        f77424d = new z[]{null, new z(bigInteger, bigInteger2), null, new z(bigIntegerNegate2, bigIntegerNegate), null, new z(bigIntegerNegate, bigIntegerNegate), null, new z(bigInteger, bigIntegerNegate), null};
        f77425e = new byte[][]{null, new byte[]{1}, null, new byte[]{-1, 0, 1}, null, new byte[]{1, 0, 1}, null, new byte[]{-1, 0, 0, 1}};
        f77426f = new z[]{null, new z(bigInteger, bigInteger2), null, new z(bigIntegerNegate2, bigInteger), null, new z(bigIntegerNegate, bigInteger), null, new z(bigInteger, bigInteger), null};
        f77427g = new byte[][]{null, new byte[]{1}, null, new byte[]{-1, 0, 1}, null, new byte[]{1, 0, 1}, null, new byte[]{-1, 0, 0, -1}};
    }

    public static r a(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, byte b11, int i11, int i12) {
        BigInteger bigIntegerMultiply = bigInteger2.multiply(bigInteger.shiftRight(((i11 - r0) - 2) + b11));
        BigInteger bigIntegerAdd = bigIntegerMultiply.add(bigInteger3.multiply(bigIntegerMultiply.shiftRight(i11)));
        int i13 = (((i11 + 5) / 2) + i12) - i12;
        BigInteger bigIntegerShiftRight = bigIntegerAdd.shiftRight(i13);
        if (bigIntegerAdd.testBit(i13 - 1)) {
            bigIntegerShiftRight = bigIntegerShiftRight.add(c.f77352b);
        }
        return new r(bigIntegerShiftRight, i12);
    }

    public static BigInteger[] b(byte b11, int i11, boolean z11) {
        BigInteger bigInteger;
        BigInteger bigIntegerSubtract;
        if (b11 != 1 && b11 != -1) {
            throw new IllegalArgumentException("mu must be 1 or -1");
        }
        if (z11) {
            bigInteger = c.f77353c;
            bigIntegerSubtract = BigInteger.valueOf(b11);
        } else {
            bigInteger = c.f77351a;
            bigIntegerSubtract = c.f77352b;
        }
        int i12 = 1;
        while (i12 < i11) {
            i12++;
            BigInteger bigInteger2 = bigIntegerSubtract;
            bigIntegerSubtract = (b11 == 1 ? bigIntegerSubtract : bigIntegerSubtract.negate()).subtract(bigInteger.shiftLeft(1));
            bigInteger = bigInteger2;
        }
        return new BigInteger[]{bigInteger, bigIntegerSubtract};
    }

    public static byte c(int i11) {
        return (byte) (i11 == 0 ? -1 : 1);
    }

    public static h.b[] d(h.b bVar, byte b11) {
        byte[][] bArr = b11 == 0 ? f77425e : f77427g;
        h.b[] bVarArr = new h.b[(bArr.length + 1) >>> 1];
        bVarArr[0] = bVar;
        int length = bArr.length;
        for (int i11 = 3; i11 < length; i11 += 2) {
            bVarArr[i11 >>> 1] = h(bVar, bArr[i11]);
        }
        bVar.i().z(bVarArr);
        return bVarArr;
    }

    protected static int e(BigInteger bigInteger) {
        if (bigInteger != null) {
            if (bigInteger.equals(c.f77353c)) {
                return 1;
            }
            if (bigInteger.equals(c.f77355e)) {
                return 2;
            }
        }
        throw new IllegalArgumentException("h (Cofactor) must be 2 or 4");
    }

    public static BigInteger[] f(d.b bVar) {
        if (!bVar.G()) {
            throw new IllegalArgumentException("si is defined for Koblitz curves only");
        }
        int iT = bVar.t();
        int iIntValue = bVar.o().t().intValue();
        byte bC = c(iIntValue);
        int iE = e(bVar.q());
        BigInteger[] bigIntegerArrB = b(bC, (iT + 3) - iIntValue, false);
        if (bC == 1) {
            bigIntegerArrB[0] = bigIntegerArrB[0].negate();
            bigIntegerArrB[1] = bigIntegerArrB[1].negate();
        }
        BigInteger bigInteger = c.f77352b;
        return new BigInteger[]{bigInteger.add(bigIntegerArrB[1]).shiftRight(iE), bigInteger.add(bigIntegerArrB[0]).shiftRight(iE).negate()};
    }

    public static BigInteger g(byte b11, int i11) {
        if (i11 == 4) {
            return b11 == 1 ? BigInteger.valueOf(6L) : BigInteger.valueOf(10L);
        }
        BigInteger[] bigIntegerArrB = b(b11, i11, false);
        BigInteger bit = c.f77351a.setBit(i11);
        return c.f77353c.multiply(bigIntegerArrB[0]).multiply(bigIntegerArrB[1].modInverse(bit)).mod(bit);
    }

    public static h.b h(h.b bVar, byte[] bArr) {
        h.b bVar2 = (h.b) bVar.i().u();
        h.b bVar3 = (h.b) bVar.z();
        int i11 = 0;
        for (int length = bArr.length - 1; length >= 0; length--) {
            i11++;
            byte b11 = bArr[length];
            if (b11 != 0) {
                bVar2 = (h.b) bVar2.L(i11).a(b11 > 0 ? bVar : bVar3);
                i11 = 0;
            }
        }
        return i11 > 0 ? bVar2.L(i11) : bVar2;
    }

    public static BigInteger i(byte b11, z zVar) {
        BigInteger bigIntegerSubtract;
        BigInteger bigInteger = zVar.f77448a;
        BigInteger bigIntegerMultiply = bigInteger.multiply(bigInteger);
        BigInteger bigIntegerMultiply2 = zVar.f77448a.multiply(zVar.f77449b);
        BigInteger bigInteger2 = zVar.f77449b;
        BigInteger bigIntegerShiftLeft = bigInteger2.multiply(bigInteger2).shiftLeft(1);
        if (b11 == 1) {
            bigIntegerSubtract = bigIntegerMultiply.add(bigIntegerMultiply2);
        } else {
            if (b11 != -1) {
                throw new IllegalArgumentException("mu must be 1 or -1");
            }
            bigIntegerSubtract = bigIntegerMultiply.subtract(bigIntegerMultiply2);
        }
        return bigIntegerSubtract.add(bigIntegerShiftLeft);
    }

    public static z j(BigInteger bigInteger, int i11, byte b11, BigInteger[] bigIntegerArr, byte b12, byte b13) {
        BigInteger bigIntegerAdd = b12 == 1 ? bigIntegerArr[0].add(bigIntegerArr[1]) : bigIntegerArr[0].subtract(bigIntegerArr[1]);
        BigInteger bigInteger2 = b(b12, i11, true)[1];
        z zVarK = k(a(bigInteger, bigIntegerArr[0], bigInteger2, b11, i11, b13), a(bigInteger, bigIntegerArr[1], bigInteger2, b11, i11, b13), b12);
        return new z(bigInteger.subtract(bigIntegerAdd.multiply(zVarK.f77448a)).subtract(BigInteger.valueOf(2L).multiply(bigIntegerArr[1]).multiply(zVarK.f77449b)), bigIntegerArr[1].multiply(zVarK.f77448a).subtract(bigIntegerArr[0].multiply(zVarK.f77449b)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0081, code lost:
    
        if (r5.d(r9) >= 0) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static hj0.z k(hj0.r r8, hj0.r r9, byte r10) {
        /*
            int r0 = r8.f()
            int r1 = r9.f()
            if (r1 != r0) goto La7
            r0 = -1
            r1 = 1
            if (r10 == r1) goto L19
            if (r10 != r0) goto L11
            goto L19
        L11:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "mu must be 1 or -1"
            r8.<init>(r9)
            throw r8
        L19:
            java.math.BigInteger r2 = r8.h()
            java.math.BigInteger r3 = r9.h()
            hj0.r r8 = r8.j(r2)
            hj0.r r9 = r9.j(r3)
            hj0.r r4 = r8.a(r8)
            if (r10 != r1) goto L34
            hj0.r r4 = r4.a(r9)
            goto L38
        L34:
            hj0.r r4 = r4.i(r9)
        L38:
            hj0.r r5 = r9.a(r9)
            hj0.r r5 = r5.a(r9)
            hj0.r r9 = r5.a(r9)
            if (r10 != r1) goto L4f
            hj0.r r5 = r8.i(r5)
            hj0.r r8 = r8.a(r9)
            goto L57
        L4f:
            hj0.r r5 = r8.a(r5)
            hj0.r r8 = r8.i(r9)
        L57:
            java.math.BigInteger r9 = hj0.c.f77352b
            int r6 = r4.d(r9)
            r7 = 0
            if (r6 < 0) goto L69
            java.math.BigInteger r6 = hj0.s.f77421a
            int r6 = r5.d(r6)
            if (r6 >= 0) goto L75
            goto L71
        L69:
            java.math.BigInteger r1 = hj0.c.f77353c
            int r1 = r8.d(r1)
            if (r1 < 0) goto L74
        L71:
            r1 = r7
            r7 = r10
            goto L75
        L74:
            r1 = r7
        L75:
            java.math.BigInteger r6 = hj0.s.f77421a
            int r4 = r4.d(r6)
            if (r4 >= 0) goto L84
            int r8 = r5.d(r9)
            if (r8 < 0) goto L8f
            goto L8c
        L84:
            java.math.BigInteger r9 = hj0.s.f77422b
            int r8 = r8.d(r9)
            if (r8 >= 0) goto L8e
        L8c:
            int r8 = -r10
            byte r7 = (byte) r8
        L8e:
            r0 = r1
        L8f:
            long r8 = (long) r0
            java.math.BigInteger r8 = java.math.BigInteger.valueOf(r8)
            java.math.BigInteger r8 = r2.add(r8)
            long r9 = (long) r7
            java.math.BigInteger r9 = java.math.BigInteger.valueOf(r9)
            java.math.BigInteger r9 = r3.add(r9)
            hj0.z r10 = new hj0.z
            r10.<init>(r8, r9)
            return r10
        La7:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "lambda0 and lambda1 do not have same scale"
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: hj0.s.k(hj0.r, hj0.r, byte):hj0.z");
    }

    public static byte[] l(byte b11, z zVar, byte b12, BigInteger bigInteger, BigInteger bigInteger2, z[] zVarArr) {
        boolean z11;
        if (b11 != 1 && b11 != -1) {
            throw new IllegalArgumentException("mu must be 1 or -1");
        }
        int iBitLength = i(b11, zVar).bitLength();
        byte[] bArr = new byte[iBitLength > 30 ? iBitLength + 4 + b12 : b12 + 34];
        BigInteger bigIntegerShiftRight = bigInteger.shiftRight(1);
        BigInteger bigIntegerAdd = zVar.f77448a;
        BigInteger bigIntegerAdd2 = zVar.f77449b;
        int i11 = 0;
        while (true) {
            BigInteger bigInteger3 = c.f77351a;
            if (bigIntegerAdd.equals(bigInteger3) && bigIntegerAdd2.equals(bigInteger3)) {
                return bArr;
            }
            if (bigIntegerAdd.testBit(0)) {
                BigInteger bigIntegerMod = bigIntegerAdd.add(bigIntegerAdd2.multiply(bigInteger2)).mod(bigInteger);
                if (bigIntegerMod.compareTo(bigIntegerShiftRight) >= 0) {
                    bigIntegerMod = bigIntegerMod.subtract(bigInteger);
                }
                byte bIntValue = (byte) bigIntegerMod.intValue();
                bArr[i11] = bIntValue;
                if (bIntValue < 0) {
                    bIntValue = (byte) (-bIntValue);
                    z11 = false;
                } else {
                    z11 = true;
                }
                if (z11) {
                    bigIntegerAdd = bigIntegerAdd.subtract(zVarArr[bIntValue].f77448a);
                    bigIntegerAdd2 = bigIntegerAdd2.subtract(zVarArr[bIntValue].f77449b);
                } else {
                    bigIntegerAdd = bigIntegerAdd.add(zVarArr[bIntValue].f77448a);
                    bigIntegerAdd2 = bigIntegerAdd2.add(zVarArr[bIntValue].f77449b);
                }
            } else {
                bArr[i11] = 0;
            }
            BigInteger bigIntegerShiftRight2 = bigIntegerAdd.shiftRight(1);
            BigInteger bigIntegerAdd3 = b11 == 1 ? bigIntegerAdd2.add(bigIntegerShiftRight2) : bigIntegerAdd2.subtract(bigIntegerShiftRight2);
            BigInteger bigIntegerNegate = bigIntegerAdd.shiftRight(1).negate();
            i11++;
            bigIntegerAdd = bigIntegerAdd3;
            bigIntegerAdd2 = bigIntegerNegate;
        }
    }
}
