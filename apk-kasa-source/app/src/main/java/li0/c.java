package li0;

import hj0.h;
import java.math.BigInteger;
import org.bouncycastle.crypto.e;
import vi0.n;
import vi0.s;
import vi0.t;

/* JADX INFO: loaded from: classes8.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private s f81965a;

    public BigInteger a(e eVar) {
        t tVar = (t) eVar;
        n nVarB = this.f81965a.b();
        if (!nVarB.equals(tVar.b())) {
            throw new IllegalStateException("ECDH public key has wrong domain parameters");
        }
        BigInteger bigIntegerC = this.f81965a.c();
        h hVarA = hj0.b.a(nVarB.a(), tVar.c());
        if (hVarA.u()) {
            throw new IllegalStateException("Infinity is not a valid public key for ECDH");
        }
        BigInteger bigIntegerC2 = nVarB.c();
        if (!bigIntegerC2.equals(hj0.c.f77352b)) {
            bigIntegerC = nVarB.d().multiply(bigIntegerC).mod(nVarB.e());
            hVarA = hj0.b.l(hVarA, bigIntegerC2);
        }
        h hVarA2 = hVarA.y(bigIntegerC).A();
        if (hVarA2.u()) {
            throw new IllegalStateException("Infinity is not a valid agreement value for ECDH");
        }
        return hVarA2.f().t();
    }

    public int b() {
        return (this.f81965a.b().a().t() + 7) / 8;
    }

    public void c(e eVar) {
        this.f81965a = (s) eVar;
    }
}
