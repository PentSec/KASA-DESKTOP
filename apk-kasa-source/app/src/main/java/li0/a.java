package li0;

import java.math.BigInteger;
import vi0.e;
import vi0.f;
import vi0.g;
import vi0.i0;

/* JADX INFO: loaded from: classes8.dex */
public class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final BigInteger f81941c = BigInteger.valueOf(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private f f81942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private e f81943b;

    public BigInteger a(org.bouncycastle.crypto.e eVar) {
        g gVar = (g) eVar;
        if (!gVar.b().equals(this.f81943b)) {
            throw new IllegalArgumentException("Diffie-Hellman public key has wrong parameters.");
        }
        BigInteger bigIntegerF = this.f81943b.f();
        BigInteger bigIntegerC = gVar.c();
        if (bigIntegerC != null) {
            BigInteger bigInteger = f81941c;
            if (bigIntegerC.compareTo(bigInteger) > 0 && bigIntegerC.compareTo(bigIntegerF.subtract(bigInteger)) < 0) {
                BigInteger bigIntegerModPow = bigIntegerC.modPow(this.f81942a.c(), bigIntegerF);
                if (bigIntegerModPow.equals(bigInteger)) {
                    throw new IllegalStateException("Shared key can't be 1");
                }
                return bigIntegerModPow;
            }
        }
        throw new IllegalArgumentException("Diffie-Hellman public key is weak");
    }

    public void b(org.bouncycastle.crypto.e eVar) {
        if (eVar instanceof i0) {
            eVar = ((i0) eVar).a();
        }
        vi0.b bVar = (vi0.b) eVar;
        if (!(bVar instanceof f)) {
            throw new IllegalArgumentException("DHEngine expects DHPrivateKeyParameters");
        }
        f fVar = (f) bVar;
        this.f81942a = fVar;
        this.f81943b = fVar.b();
    }
}
