package ei0;

import hj0.h;
import java.math.BigInteger;
import java.util.Random;

/* JADX INFO: loaded from: classes8.dex */
public abstract class e {
    public static h a(hj0.d dVar, byte[] bArr) {
        hj0.e eVarJ;
        hj0.e eVarN = dVar.n(BigInteger.valueOf(bArr[bArr.length - 1] & 1));
        hj0.e eVarN2 = dVar.n(new BigInteger(1, bArr));
        if (!d(eVarN2).equals(dVar.o())) {
            eVarN2 = eVarN2.b();
        }
        if (eVarN2.i()) {
            eVarJ = dVar.p().n();
        } else {
            hj0.e eVarC = c(dVar, eVarN2.o().g().j(dVar.p()).a(dVar.o()).a(eVarN2));
            if (eVarC != null) {
                if (!d(eVarC).equals(eVarN)) {
                    eVarC = eVarC.b();
                }
                eVarJ = eVarN2.j(eVarC);
            } else {
                eVarJ = null;
            }
        }
        if (eVarJ != null) {
            return dVar.D(eVarN2.t(), eVarJ.t());
        }
        throw new IllegalArgumentException("Invalid point compression");
    }

    public static byte[] b(h hVar) {
        h hVarA = hVar.A();
        hj0.e eVarF = hVarA.f();
        byte[] bArrE = eVarF.e();
        if (!eVarF.i()) {
            if (d(hVarA.g().d(eVarF)).h()) {
                int length = bArrE.length - 1;
                bArrE[length] = (byte) (bArrE[length] | 1);
            } else {
                int length2 = bArrE.length - 1;
                bArrE[length2] = (byte) (bArrE[length2] & 254);
            }
        }
        return bArrE;
    }

    private static hj0.e c(hj0.d dVar, hj0.e eVar) {
        hj0.e eVarA;
        if (eVar.i()) {
            return eVar;
        }
        hj0.e eVarN = dVar.n(hj0.c.f77351a);
        Random random = new Random();
        int iF = eVar.f();
        do {
            hj0.e eVarN2 = dVar.n(new BigInteger(iF, random));
            hj0.e eVarA2 = eVar;
            eVarA = eVarN;
            for (int i11 = 1; i11 <= iF - 1; i11++) {
                hj0.e eVarO = eVarA2.o();
                eVarA = eVarA.o().a(eVarO.j(eVarN2));
                eVarA2 = eVarO.a(eVar);
            }
            if (!eVarA2.i()) {
                return null;
            }
        } while (eVarA.o().a(eVarA).i());
        return eVarA;
    }

    private static hj0.e d(hj0.e eVar) {
        hj0.e eVarA = eVar;
        for (int i11 = 1; i11 < eVar.f(); i11++) {
            eVarA = eVarA.o().a(eVar);
        }
        return eVarA;
    }
}
