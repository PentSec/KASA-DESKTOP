package hj0;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class u extends a {
    @Override // hj0.a
    protected h c(h hVar, BigInteger bigInteger) {
        h hVarA;
        int iMax = Math.max(2, Math.min(16, d(bigInteger.bitLength())));
        v vVarM = w.m(hVar, iMax, true);
        h[] hVarArrA = vVarM.a();
        h[] hVarArrB = vVarM.b();
        int[] iArrD = w.d(iMax, bigInteger);
        h hVarU = hVar.i().u();
        int length = iArrD.length;
        if (length > 1) {
            length--;
            int i11 = iArrD[length];
            int i12 = i11 >> 16;
            int i13 = i11 & 65535;
            int iAbs = Math.abs(i12);
            h[] hVarArr = i12 < 0 ? hVarArrB : hVarArrA;
            if ((iAbs << 2) < (1 << iMax)) {
                byte b11 = n.f77416g[iAbs];
                int i14 = iMax - b11;
                hVarA = hVarArr[((1 << (iMax - 1)) - 1) >>> 1].a(hVarArr[(((iAbs ^ (1 << (b11 - 1))) << i14) + 1) >>> 1]);
                i13 -= i14;
            } else {
                hVarA = hVarArr[iAbs >>> 1];
            }
            hVarU = hVarA.I(i13);
        }
        while (length > 0) {
            length--;
            int i15 = iArrD[length];
            int i16 = i15 >> 16;
            hVarU = hVarU.K((i16 < 0 ? hVarArrB : hVarArrA)[Math.abs(i16) >>> 1]).I(i15 & 65535);
        }
        return hVarU;
    }

    protected int d(int i11) {
        return w.j(i11);
    }
}
