package hj0;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class m extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final d f77409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final lj0.b f77410b;

    public m(d dVar, lj0.b bVar) {
        if (dVar == null || dVar.w() == null) {
            throw new IllegalArgumentException("Need curve with known group order");
        }
        this.f77409a = dVar;
        this.f77410b = bVar;
    }

    @Override // hj0.a
    protected h c(h hVar, BigInteger bigInteger) {
        if (!this.f77409a.m(hVar.i())) {
            throw new IllegalStateException();
        }
        BigInteger[] bigIntegerArrA = this.f77410b.a(bigInteger.mod(hVar.i().w()));
        BigInteger bigInteger2 = bigIntegerArrA[0];
        BigInteger bigInteger3 = bigIntegerArrA[1];
        i iVarC = this.f77410b.c();
        return this.f77410b.b() ? b.d(hVar, bigInteger2, iVarC, bigInteger3) : b.c(hVar, bigInteger2, iVarC.a(hVar), bigInteger3);
    }
}
