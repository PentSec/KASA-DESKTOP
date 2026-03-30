package qi0;

import hj0.w;
import java.math.BigInteger;
import java.security.SecureRandom;
import vi0.e;

/* JADX INFO: loaded from: classes8.dex */
class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final b f87167a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final BigInteger f87168b = BigInteger.valueOf(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final BigInteger f87169c = BigInteger.valueOf(2);

    private b() {
    }

    BigInteger a(e eVar, SecureRandom secureRandom) {
        BigInteger bigIntegerE;
        BigInteger bit;
        int iD = eVar.d();
        if (iD != 0) {
            int i11 = iD >>> 2;
            do {
                bit = org.bouncycastle.util.b.d(iD, secureRandom).setBit(iD - 1);
            } while (w.g(bit) < i11);
            return bit;
        }
        BigInteger bigInteger = f87169c;
        int iE = eVar.e();
        BigInteger bigIntegerShiftLeft = iE != 0 ? f87168b.shiftLeft(iE - 1) : bigInteger;
        BigInteger bigIntegerG = eVar.g();
        if (bigIntegerG == null) {
            bigIntegerG = eVar.f();
        }
        BigInteger bigIntegerSubtract = bigIntegerG.subtract(bigInteger);
        int iBitLength = bigIntegerSubtract.bitLength() >>> 2;
        do {
            bigIntegerE = org.bouncycastle.util.b.e(bigIntegerShiftLeft, bigIntegerSubtract, secureRandom);
        } while (w.g(bigIntegerE) < iBitLength);
        return bigIntegerE;
    }

    BigInteger b(e eVar, BigInteger bigInteger) {
        return eVar.b().modPow(bigInteger, eVar.f());
    }
}
