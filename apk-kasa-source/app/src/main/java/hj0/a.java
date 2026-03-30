package hj0;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a implements g {
    @Override // hj0.g
    public h a(h hVar, BigInteger bigInteger) {
        int iSignum = bigInteger.signum();
        if (iSignum == 0 || hVar.u()) {
            return hVar.i().u();
        }
        h hVarC = c(hVar, bigInteger.abs());
        if (iSignum <= 0) {
            hVarC = hVarC.z();
        }
        return b(hVarC);
    }

    protected h b(h hVar) {
        return b.b(hVar);
    }

    protected abstract h c(h hVar, BigInteger bigInteger);
}
