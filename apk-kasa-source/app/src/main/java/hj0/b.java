package hj0;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class b {
    public static h a(d dVar, h hVar) {
        if (dVar.m(hVar.i())) {
            return dVar.k(hVar.l(false));
        }
        throw new IllegalArgumentException("Point must be on the same curve");
    }

    static h b(h hVar) {
        if (hVar.x()) {
            return hVar;
        }
        throw new IllegalStateException("Invalid result");
    }

    static h c(h hVar, BigInteger bigInteger, h hVar2, BigInteger bigInteger2) {
        boolean z11 = bigInteger.signum() < 0;
        boolean z12 = bigInteger2.signum() < 0;
        BigInteger bigIntegerAbs = bigInteger.abs();
        BigInteger bigIntegerAbs2 = bigInteger2.abs();
        int iMax = Math.max(2, Math.min(16, w.j(bigIntegerAbs.bitLength())));
        int iMax2 = Math.max(2, Math.min(16, w.j(bigIntegerAbs2.bitLength())));
        v vVarM = w.m(hVar, iMax, true);
        v vVarM2 = w.m(hVar2, iMax2, true);
        return e(z11 ? vVarM.b() : vVarM.a(), z11 ? vVarM.a() : vVarM.b(), w.f(iMax, bigIntegerAbs), z12 ? vVarM2.b() : vVarM2.a(), z12 ? vVarM2.a() : vVarM2.b(), w.f(iMax2, bigIntegerAbs2));
    }

    static h d(h hVar, BigInteger bigInteger, i iVar, BigInteger bigInteger2) {
        boolean z11 = bigInteger.signum() < 0;
        boolean z12 = bigInteger2.signum() < 0;
        BigInteger bigIntegerAbs = bigInteger.abs();
        BigInteger bigIntegerAbs2 = bigInteger2.abs();
        int iMax = Math.max(2, Math.min(16, w.j(Math.max(bigIntegerAbs.bitLength(), bigIntegerAbs2.bitLength()))));
        h hVarL = w.l(hVar, iMax, true, iVar);
        v vVarH = w.h(hVar);
        v vVarH2 = w.h(hVarL);
        return e(z11 ? vVarH.b() : vVarH.a(), z11 ? vVarH.a() : vVarH.b(), w.f(iMax, bigIntegerAbs), z12 ? vVarH2.b() : vVarH2.a(), z12 ? vVarH2.a() : vVarH2.b(), w.f(iMax, bigIntegerAbs2));
    }

    private static h e(h[] hVarArr, h[] hVarArr2, byte[] bArr, h[] hVarArr3, h[] hVarArr4, byte[] bArr2) {
        h hVarA;
        int iMax = Math.max(bArr.length, bArr2.length);
        h hVarU = hVarArr[0].i().u();
        int i11 = iMax - 1;
        int i12 = 0;
        h hVarK = hVarU;
        while (i11 >= 0) {
            byte b11 = i11 < bArr.length ? bArr[i11] : (byte) 0;
            byte b12 = i11 < bArr2.length ? bArr2[i11] : (byte) 0;
            if ((b11 | b12) == 0) {
                i12++;
            } else {
                if (b11 != 0) {
                    hVarA = hVarU.a((b11 < 0 ? hVarArr2 : hVarArr)[Math.abs((int) b11) >>> 1]);
                } else {
                    hVarA = hVarU;
                }
                if (b12 != 0) {
                    hVarA = hVarA.a((b12 < 0 ? hVarArr4 : hVarArr3)[Math.abs((int) b12) >>> 1]);
                }
                if (i12 > 0) {
                    hVarK = hVarK.I(i12);
                    i12 = 0;
                }
                hVarK = hVarK.K(hVarA);
            }
            i11--;
        }
        return i12 > 0 ? hVarK.I(i12) : hVarK;
    }

    public static h f(d dVar, h hVar) {
        if (dVar.m(hVar.i())) {
            return dVar.y(hVar);
        }
        throw new IllegalArgumentException("Point must be on the same curve");
    }

    public static boolean g(d dVar) {
        return h(dVar.s());
    }

    public static boolean h(oj0.a aVar) {
        return aVar.a() > 1 && aVar.b().equals(c.f77353c) && (aVar instanceof oj0.f);
    }

    public static boolean i(d dVar) {
        return j(dVar.s());
    }

    public static boolean j(oj0.a aVar) {
        return aVar.a() == 1;
    }

    public static void k(e[] eVarArr, int i11, int i12, e eVar) {
        e[] eVarArr2 = new e[i12];
        int i13 = 0;
        eVarArr2[0] = eVarArr[i11];
        while (true) {
            i13++;
            if (i13 >= i12) {
                break;
            } else {
                eVarArr2[i13] = eVarArr2[i13 - 1].j(eVarArr[i11 + i13]);
            }
        }
        int i14 = i13 - 1;
        if (eVar != null) {
            eVarArr2[i14] = eVarArr2[i14].j(eVar);
        }
        e eVarG = eVarArr2[i14].g();
        while (i14 > 0) {
            int i15 = i14 - 1;
            int i16 = i14 + i11;
            e eVar2 = eVarArr[i16];
            eVarArr[i16] = eVarArr2[i15].j(eVarG);
            eVarG = eVarG.j(eVar2);
            i14 = i15;
        }
        eVarArr[i11] = eVarG;
    }

    public static h l(h hVar, BigInteger bigInteger) {
        BigInteger bigIntegerAbs = bigInteger.abs();
        h hVarU = hVar.i().u();
        int iBitLength = bigIntegerAbs.bitLength();
        if (iBitLength > 0) {
            if (bigIntegerAbs.testBit(0)) {
                hVarU = hVar;
            }
            for (int i11 = 1; i11 < iBitLength; i11++) {
                hVar = hVar.J();
                if (bigIntegerAbs.testBit(i11)) {
                    hVarU = hVarU.a(hVar);
                }
            }
        }
        return bigInteger.signum() < 0 ? hVarU.z() : hVarU;
    }
}
