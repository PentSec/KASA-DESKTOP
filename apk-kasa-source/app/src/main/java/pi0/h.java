package pi0;

import java.math.BigInteger;
import java.security.SecureRandom;
import vi0.i0;
import vi0.j0;
import vi0.k0;

/* JADX INFO: loaded from: classes8.dex */
public class h implements org.bouncycastle.crypto.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final BigInteger f86640d = BigInteger.valueOf(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private i f86641a = new i();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private j0 f86642b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SecureRandom f86643c;

    @Override // org.bouncycastle.crypto.a
    public void a(boolean z11, org.bouncycastle.crypto.e eVar) {
        SecureRandom secureRandomB;
        this.f86641a.e(z11, eVar);
        if (eVar instanceof i0) {
            i0 i0Var = (i0) eVar;
            this.f86642b = (j0) i0Var.a();
            secureRandomB = i0Var.b();
        } else {
            this.f86642b = (j0) eVar;
            secureRandomB = org.bouncycastle.crypto.f.b();
        }
        this.f86643c = secureRandomB;
    }

    @Override // org.bouncycastle.crypto.a
    public byte[] b(byte[] bArr, int i11, int i12) {
        BigInteger bigIntegerF;
        k0 k0Var;
        BigInteger bigIntegerH;
        if (this.f86642b == null) {
            throw new IllegalStateException("RSA engine not initialised");
        }
        BigInteger bigIntegerA = this.f86641a.a(bArr, i11, i12);
        j0 j0Var = this.f86642b;
        if (!(j0Var instanceof k0) || (bigIntegerH = (k0Var = (k0) j0Var).h()) == null) {
            bigIntegerF = this.f86641a.f(bigIntegerA);
        } else {
            BigInteger bigIntegerC = k0Var.c();
            BigInteger bigInteger = f86640d;
            BigInteger bigIntegerE = org.bouncycastle.util.b.e(bigInteger, bigIntegerC.subtract(bigInteger), this.f86643c);
            bigIntegerF = this.f86641a.f(bigIntegerE.modPow(bigIntegerH, bigIntegerC).multiply(bigIntegerA).mod(bigIntegerC)).multiply(bigIntegerE.modInverse(bigIntegerC)).mod(bigIntegerC);
            if (!bigIntegerA.equals(bigIntegerF.modPow(bigIntegerH, bigIntegerC))) {
                throw new IllegalStateException("RSA engine faulty decryption/signing detected");
            }
        }
        return this.f86641a.b(bigIntegerF);
    }

    @Override // org.bouncycastle.crypto.a
    public int c() {
        return this.f86641a.d();
    }

    @Override // org.bouncycastle.crypto.a
    public int d() {
        return this.f86641a.c();
    }
}
