package oj0;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final a f84196a = new g(BigInteger.valueOf(2));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final a f84197b = new g(BigInteger.valueOf(3));

    public static f a(int[] iArr) {
        if (iArr[0] != 0) {
            throw new IllegalArgumentException("Irreducible polynomials in GF(2) must have constant term");
        }
        for (int i11 = 1; i11 < iArr.length; i11++) {
            if (iArr[i11] <= iArr[i11 - 1]) {
                throw new IllegalArgumentException("Polynomial exponents must be montonically increasing");
            }
        }
        return new d(f84196a, new c(iArr));
    }

    public static a b(BigInteger bigInteger) {
        int iBitLength = bigInteger.bitLength();
        if (bigInteger.signum() <= 0 || iBitLength < 2) {
            throw new IllegalArgumentException("'characteristic' must be >= 2");
        }
        if (iBitLength < 3) {
            int iIntValue = bigInteger.intValue();
            if (iIntValue == 2) {
                return f84196a;
            }
            if (iIntValue == 3) {
                return f84197b;
            }
        }
        return new g(bigInteger);
    }
}
