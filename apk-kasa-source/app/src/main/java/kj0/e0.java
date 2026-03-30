package kj0;

import hj0.d;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class e0 extends d.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final BigInteger f80898j = new BigInteger(1, org.bouncycastle.util.encoders.d.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFC2F"));

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected h0 f80899i;

    class a implements hj0.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f80900a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int[] f80901b;

        a(int i11, int[] iArr) {
            this.f80900a = i11;
            this.f80901b = iArr;
        }

        @Override // hj0.f
        public int a() {
            return this.f80900a;
        }

        @Override // hj0.f
        public hj0.h b(int i11) {
            int[] iArrH = pj0.g.h();
            int[] iArrH2 = pj0.g.h();
            int i12 = 0;
            for (int i13 = 0; i13 < this.f80900a; i13++) {
                int i14 = ((i13 ^ i11) - 1) >> 31;
                for (int i15 = 0; i15 < 8; i15++) {
                    int i16 = iArrH[i15];
                    int[] iArr = this.f80901b;
                    iArrH[i15] = i16 ^ (iArr[i12 + i15] & i14);
                    iArrH2[i15] = iArrH2[i15] ^ (iArr[(i12 + 8) + i15] & i14);
                }
                i12 += 16;
            }
            return e0.this.i(new g0(iArrH), new g0(iArrH2), false);
        }
    }

    public e0() {
        super(f80898j);
        this.f80899i = new h0(this, null, null);
        this.f77358b = n(hj0.c.f77351a);
        this.f77359c = n(BigInteger.valueOf(7L));
        this.f77360d = new BigInteger(1, org.bouncycastle.util.encoders.d.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEBAAEDCE6AF48A03BBFD25E8CD0364141"));
        this.f77361e = BigInteger.valueOf(1L);
        this.f77362f = 2;
    }

    @Override // hj0.d
    public boolean C(int i11) {
        return i11 == 2;
    }

    @Override // hj0.d
    protected hj0.d c() {
        return new e0();
    }

    @Override // hj0.d
    public hj0.f e(hj0.h[] hVarArr, int i11, int i12) {
        int[] iArr = new int[i12 * 8 * 2];
        int i13 = 0;
        for (int i14 = 0; i14 < i12; i14++) {
            hj0.h hVar = hVarArr[i11 + i14];
            pj0.g.f(((g0) hVar.n()).f80918g, 0, iArr, i13);
            int i15 = i13 + 8;
            pj0.g.f(((g0) hVar.o()).f80918g, 0, iArr, i15);
            i13 = i15 + 8;
        }
        return new a(i12, iArr);
    }

    @Override // hj0.d
    protected hj0.h i(hj0.e eVar, hj0.e eVar2, boolean z11) {
        return new h0(this, eVar, eVar2, z11);
    }

    @Override // hj0.d
    protected hj0.h j(hj0.e eVar, hj0.e eVar2, hj0.e[] eVarArr, boolean z11) {
        return new h0(this, eVar, eVar2, eVarArr, z11);
    }

    @Override // hj0.d
    public hj0.e n(BigInteger bigInteger) {
        return new g0(bigInteger);
    }

    @Override // hj0.d
    public int t() {
        return f80898j.bitLength();
    }

    @Override // hj0.d
    public hj0.h u() {
        return this.f80899i;
    }
}
