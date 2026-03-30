package lj0;

import hj0.i;
import hj0.q;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final hj0.d f81973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final d f81974b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final i f81975c;

    public c(hj0.d dVar, d dVar2) {
        this.f81973a = dVar;
        this.f81974b = dVar2;
        this.f81975c = new q(dVar.n(dVar2.b()));
    }

    @Override // lj0.b
    public BigInteger[] a(BigInteger bigInteger) {
        int iC = this.f81974b.c();
        BigInteger bigIntegerD = d(bigInteger, this.f81974b.d(), iC);
        BigInteger bigIntegerD2 = d(bigInteger, this.f81974b.e(), iC);
        d dVar = this.f81974b;
        return new BigInteger[]{bigInteger.subtract(bigIntegerD.multiply(dVar.f()).add(bigIntegerD2.multiply(dVar.h()))), bigIntegerD.multiply(dVar.g()).add(bigIntegerD2.multiply(dVar.i())).negate()};
    }

    @Override // lj0.a
    public boolean b() {
        return true;
    }

    @Override // lj0.a
    public i c() {
        return this.f81975c;
    }

    protected BigInteger d(BigInteger bigInteger, BigInteger bigInteger2, int i11) {
        boolean z11 = bigInteger2.signum() < 0;
        BigInteger bigIntegerMultiply = bigInteger.multiply(bigInteger2.abs());
        boolean zTestBit = bigIntegerMultiply.testBit(i11 - 1);
        BigInteger bigIntegerShiftRight = bigIntegerMultiply.shiftRight(i11);
        if (zTestBit) {
            bigIntegerShiftRight = bigIntegerShiftRight.add(hj0.c.f77352b);
        }
        return z11 ? bigIntegerShiftRight.negate() : bigIntegerShiftRight;
    }
}
