package hj0;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class l {

    static class a implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d f77407a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ h f77408b;

        a(d dVar, h hVar) {
            this.f77407a = dVar;
            this.f77408b = hVar;
        }

        private boolean b(k kVar, int i11) {
            return kVar != null && c(kVar.a(), i11);
        }

        private boolean c(f fVar, int i11) {
            return fVar != null && fVar.a() >= i11;
        }

        @Override // hj0.o
        public p a(p pVar) {
            k kVar = pVar instanceof k ? (k) pVar : null;
            int iA = l.a(this.f77407a);
            int i11 = iA > 250 ? 6 : 5;
            int i12 = 1 << i11;
            if (b(kVar, i12)) {
                return kVar;
            }
            int i13 = ((iA + i11) - 1) / i11;
            h[] hVarArr = new h[i11 + 1];
            hVarArr[0] = this.f77408b;
            for (int i14 = 1; i14 < i11; i14++) {
                hVarArr[i14] = hVarArr[i14 - 1].I(i13);
            }
            hVarArr[i11] = hVarArr[0].G(hVarArr[1]);
            this.f77407a.z(hVarArr);
            h[] hVarArr2 = new h[i12];
            hVarArr2[0] = hVarArr[0];
            for (int i15 = i11 - 1; i15 >= 0; i15--) {
                h hVar = hVarArr[i15];
                int i16 = 1 << i15;
                for (int i17 = i16; i17 < i12; i17 += i16 << 1) {
                    hVarArr2[i17] = hVarArr2[i17 - i16].a(hVar);
                }
            }
            this.f77407a.z(hVarArr2);
            k kVar2 = new k();
            kVar2.d(this.f77407a.e(hVarArr2, 0, i12));
            kVar2.e(hVarArr[i11]);
            kVar2.f(i11);
            return kVar2;
        }
    }

    public static int a(d dVar) {
        BigInteger bigIntegerW = dVar.w();
        return bigIntegerW == null ? dVar.t() + 1 : bigIntegerW.bitLength();
    }

    public static k b(h hVar) {
        d dVarI = hVar.i();
        return (k) dVarI.B(hVar, "bc_fixed_point", new a(dVarI, hVar));
    }
}
