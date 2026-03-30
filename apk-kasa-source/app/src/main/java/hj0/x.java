package hj0;

import hj0.d;
import hj0.h;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class x extends hj0.a {

    static class a implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ h.b f77445a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ byte f77446b;

        a(h.b bVar, byte b11) {
            this.f77445a = bVar;
            this.f77446b = b11;
        }

        @Override // hj0.o
        public p a(p pVar) {
            if (pVar instanceof y) {
                return pVar;
            }
            y yVar = new y();
            yVar.b(s.d(this.f77445a, this.f77446b));
            return yVar;
        }
    }

    private static h.b d(h.b bVar, byte[] bArr) {
        d.b bVar2 = (d.b) bVar.i();
        h.b[] bVarArrA = ((y) bVar2.B(bVar, "bc_wtnaf", new a(bVar, bVar2.o().t().byteValue()))).a();
        h.b[] bVarArr = new h.b[bVarArrA.length];
        for (int i11 = 0; i11 < bVarArrA.length; i11++) {
            bVarArr[i11] = (h.b) bVarArrA[i11].z();
        }
        h.b bVar3 = (h.b) bVar.i().u();
        int i12 = 0;
        for (int length = bArr.length - 1; length >= 0; length--) {
            i12++;
            byte b11 = bArr[length];
            if (b11 != 0) {
                bVar3 = (h.b) bVar3.L(i12).a(b11 > 0 ? bVarArrA[b11 >>> 1] : bVarArr[(-b11) >>> 1]);
                i12 = 0;
            }
        }
        return i12 > 0 ? bVar3.L(i12) : bVar3;
    }

    private h.b e(h.b bVar, z zVar, byte b11, byte b12) {
        z[] zVarArr = b11 == 0 ? s.f77424d : s.f77426f;
        return d(bVar, s.l(b12, zVar, (byte) 4, BigInteger.valueOf(16L), s.g(b12, 4), zVarArr));
    }

    @Override // hj0.a
    protected h c(h hVar, BigInteger bigInteger) {
        if (!(hVar instanceof h.b)) {
            throw new IllegalArgumentException("Only ECPoint.AbstractF2m can be used in WTauNafMultiplier");
        }
        h.b bVar = (h.b) hVar;
        d.b bVar2 = (d.b) bVar.i();
        int iT = bVar2.t();
        byte bByteValue = bVar2.o().t().byteValue();
        byte bC = s.c(bByteValue);
        return e(bVar, s.j(bigInteger, iT, bByteValue, bVar2.F(), bC, (byte) 10), bByteValue, bC);
    }
}
