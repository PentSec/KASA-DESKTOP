package kj0;

import hj0.d;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class q0 extends d.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final BigInteger f80995j = new BigInteger(1, org.bouncycastle.util.encoders.d.a("01FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF"));

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected t0 f80996i;

    class a implements hj0.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f80997a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int[] f80998b;

        a(int i11, int[] iArr) {
            this.f80997a = i11;
            this.f80998b = iArr;
        }

        @Override // hj0.f
        public int a() {
            return this.f80997a;
        }

        @Override // hj0.f
        public hj0.h b(int i11) {
            int[] iArrL = pj0.m.l(17);
            int[] iArrL2 = pj0.m.l(17);
            int i12 = 0;
            for (int i13 = 0; i13 < this.f80997a; i13++) {
                int i14 = ((i13 ^ i11) - 1) >> 31;
                for (int i15 = 0; i15 < 17; i15++) {
                    int i16 = iArrL[i15];
                    int[] iArr = this.f80998b;
                    iArrL[i15] = i16 ^ (iArr[i12 + i15] & i14);
                    iArrL2[i15] = iArrL2[i15] ^ (iArr[(i12 + 17) + i15] & i14);
                }
                i12 += 34;
            }
            return q0.this.i(new s0(iArrL), new s0(iArrL2), false);
        }
    }

    public q0() {
        super(f80995j);
        this.f80996i = new t0(this, null, null);
        this.f77358b = n(new BigInteger(1, org.bouncycastle.util.encoders.d.a("01FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFC")));
        this.f77359c = n(new BigInteger(1, org.bouncycastle.util.encoders.d.a("0051953EB9618E1C9A1F929A21A0B68540EEA2DA725B99B315F3B8B489918EF109E156193951EC7E937B1652C0BD3BB1BF073573DF883D2C34F1EF451FD46B503F00")));
        this.f77360d = new BigInteger(1, org.bouncycastle.util.encoders.d.a("01FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFA51868783BF2F966B7FCC0148F709A5D03BB5C9B8899C47AEBB6FB71E91386409"));
        this.f77361e = BigInteger.valueOf(1L);
        this.f77362f = 2;
    }

    @Override // hj0.d
    public boolean C(int i11) {
        return i11 == 2;
    }

    @Override // hj0.d
    protected hj0.d c() {
        return new q0();
    }

    @Override // hj0.d
    public hj0.f e(hj0.h[] hVarArr, int i11, int i12) {
        int[] iArr = new int[i12 * 17 * 2];
        int i13 = 0;
        for (int i14 = 0; i14 < i12; i14++) {
            hj0.h hVar = hVarArr[i11 + i14];
            pj0.m.j(17, ((s0) hVar.n()).f81013g, 0, iArr, i13);
            int i15 = i13 + 17;
            pj0.m.j(17, ((s0) hVar.o()).f81013g, 0, iArr, i15);
            i13 = i15 + 17;
        }
        return new a(i12, iArr);
    }

    @Override // hj0.d
    protected hj0.h i(hj0.e eVar, hj0.e eVar2, boolean z11) {
        return new t0(this, eVar, eVar2, z11);
    }

    @Override // hj0.d
    protected hj0.h j(hj0.e eVar, hj0.e eVar2, hj0.e[] eVarArr, boolean z11) {
        return new t0(this, eVar, eVar2, eVarArr, z11);
    }

    @Override // hj0.d
    public hj0.e n(BigInteger bigInteger) {
        return new s0(bigInteger);
    }

    @Override // hj0.d
    public int t() {
        return f80995j.bitLength();
    }

    @Override // hj0.d
    public hj0.h u() {
        return this.f80996i;
    }
}
