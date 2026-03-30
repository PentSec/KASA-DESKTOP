package kj0;

import hj0.d;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class m0 extends d.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final BigInteger f80962j = new BigInteger(1, org.bouncycastle.util.encoders.d.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFF0000000000000000FFFFFFFF"));

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected p0 f80963i;

    class a implements hj0.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f80964a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int[] f80965b;

        a(int i11, int[] iArr) {
            this.f80964a = i11;
            this.f80965b = iArr;
        }

        @Override // hj0.f
        public int a() {
            return this.f80964a;
        }

        @Override // hj0.f
        public hj0.h b(int i11) {
            int[] iArrL = pj0.m.l(12);
            int[] iArrL2 = pj0.m.l(12);
            int i12 = 0;
            for (int i13 = 0; i13 < this.f80964a; i13++) {
                int i14 = ((i13 ^ i11) - 1) >> 31;
                for (int i15 = 0; i15 < 12; i15++) {
                    int i16 = iArrL[i15];
                    int[] iArr = this.f80965b;
                    iArrL[i15] = i16 ^ (iArr[i12 + i15] & i14);
                    iArrL2[i15] = iArrL2[i15] ^ (iArr[(i12 + 12) + i15] & i14);
                }
                i12 += 24;
            }
            return m0.this.i(new o0(iArrL), new o0(iArrL2), false);
        }
    }

    public m0() {
        super(f80962j);
        this.f80963i = new p0(this, null, null);
        this.f77358b = n(new BigInteger(1, org.bouncycastle.util.encoders.d.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFF0000000000000000FFFFFFFC")));
        this.f77359c = n(new BigInteger(1, org.bouncycastle.util.encoders.d.a("B3312FA7E23EE7E4988E056BE3F82D19181D9C6EFE8141120314088F5013875AC656398D8A2ED19D2A85C8EDD3EC2AEF")));
        this.f77360d = new BigInteger(1, org.bouncycastle.util.encoders.d.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFC7634D81F4372DDF581A0DB248B0A77AECEC196ACCC52973"));
        this.f77361e = BigInteger.valueOf(1L);
        this.f77362f = 2;
    }

    @Override // hj0.d
    public boolean C(int i11) {
        return i11 == 2;
    }

    @Override // hj0.d
    protected hj0.d c() {
        return new m0();
    }

    @Override // hj0.d
    public hj0.f e(hj0.h[] hVarArr, int i11, int i12) {
        int[] iArr = new int[i12 * 12 * 2];
        int i13 = 0;
        for (int i14 = 0; i14 < i12; i14++) {
            hj0.h hVar = hVarArr[i11 + i14];
            pj0.m.j(12, ((o0) hVar.n()).f80984g, 0, iArr, i13);
            int i15 = i13 + 12;
            pj0.m.j(12, ((o0) hVar.o()).f80984g, 0, iArr, i15);
            i13 = i15 + 12;
        }
        return new a(i12, iArr);
    }

    @Override // hj0.d
    protected hj0.h i(hj0.e eVar, hj0.e eVar2, boolean z11) {
        return new p0(this, eVar, eVar2, z11);
    }

    @Override // hj0.d
    protected hj0.h j(hj0.e eVar, hj0.e eVar2, hj0.e[] eVarArr, boolean z11) {
        return new p0(this, eVar, eVar2, eVarArr, z11);
    }

    @Override // hj0.d
    public hj0.e n(BigInteger bigInteger) {
        return new o0(bigInteger);
    }

    @Override // hj0.d
    public int t() {
        return f80962j.bitLength();
    }

    @Override // hj0.d
    public hj0.h u() {
        return this.f80963i;
    }
}
