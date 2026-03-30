package hj0;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class j extends a {
    @Override // hj0.a
    protected h c(h hVar, BigInteger bigInteger) {
        d dVarI = hVar.i();
        if (bigInteger.bitLength() > l.a(dVarI)) {
            throw new IllegalStateException("fixed-point comb doesn't support scalars larger than the curve order");
        }
        k kVarB = l.b(hVar);
        f fVarA = kVarB.a();
        int iC = kVarB.c();
        int i11 = ((r1 + iC) - 1) / iC;
        h hVarU = dVarI.u();
        int i12 = iC * i11;
        int[] iArrQ = pj0.m.q(i12, bigInteger);
        int i13 = i12 - 1;
        for (int i14 = 0; i14 < i11; i14++) {
            int i15 = 0;
            for (int i16 = i13 - i14; i16 >= 0; i16 -= i11) {
                int i17 = iArrQ[i16 >>> 5] >>> (i16 & 31);
                i15 = ((i15 ^ (i17 >>> 1)) << 1) ^ i17;
            }
            hVarU = hVarU.K(fVarA.b(i15));
        }
        return hVarU.a(kVarB.b());
    }
}
