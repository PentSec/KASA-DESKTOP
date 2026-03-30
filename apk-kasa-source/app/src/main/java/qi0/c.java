package qi0;

import hj0.g;
import hj0.j;
import hj0.w;
import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.i;
import vi0.n;
import vi0.p;
import vi0.s;
import vi0.t;

/* JADX INFO: loaded from: classes8.dex */
public class c implements hj0.c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    n f87170g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    SecureRandom f87171h;

    protected g a() {
        return new j();
    }

    public org.bouncycastle.crypto.b b() {
        BigInteger bigIntegerE = this.f87170g.e();
        int iBitLength = bigIntegerE.bitLength();
        int i11 = iBitLength >>> 2;
        while (true) {
            BigInteger bigIntegerD = org.bouncycastle.util.b.d(iBitLength, this.f87171h);
            if (bigIntegerD.compareTo(hj0.c.f77353c) >= 0 && bigIntegerD.compareTo(bigIntegerE) < 0 && w.g(bigIntegerD) >= i11) {
                return new org.bouncycastle.crypto.b(new t(a().a(this.f87170g.b(), bigIntegerD), this.f87170g), new s(bigIntegerD, this.f87170g));
            }
        }
    }

    public void c(i iVar) {
        p pVar = (p) iVar;
        this.f87171h = pVar.a();
        this.f87170g = pVar.b();
        if (this.f87171h == null) {
            this.f87171h = f.b();
        }
    }
}
