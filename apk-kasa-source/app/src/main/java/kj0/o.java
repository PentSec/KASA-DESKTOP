package kj0;

import hj0.d;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class o extends d.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final BigInteger f80978j = new BigInteger(1, org.bouncycastle.util.encoders.d.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFEE37"));

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected r f80979i;

    class a implements hj0.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f80980a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int[] f80981b;

        a(int i11, int[] iArr) {
            this.f80980a = i11;
            this.f80981b = iArr;
        }

        @Override // hj0.f
        public int a() {
            return this.f80980a;
        }

        @Override // hj0.f
        public hj0.h b(int i11) {
            int[] iArrG = pj0.e.g();
            int[] iArrG2 = pj0.e.g();
            int i12 = 0;
            for (int i13 = 0; i13 < this.f80980a; i13++) {
                int i14 = ((i13 ^ i11) - 1) >> 31;
                for (int i15 = 0; i15 < 6; i15++) {
                    int i16 = iArrG[i15];
                    int[] iArr = this.f80981b;
                    iArrG[i15] = i16 ^ (iArr[i12 + i15] & i14);
                    iArrG2[i15] = iArrG2[i15] ^ (iArr[(i12 + 6) + i15] & i14);
                }
                i12 += 12;
            }
            return o.this.i(new q(iArrG), new q(iArrG2), false);
        }
    }

    public o() {
        super(f80978j);
        this.f80979i = new r(this, null, null);
        this.f77358b = n(hj0.c.f77351a);
        this.f77359c = n(BigInteger.valueOf(3L));
        this.f77360d = new BigInteger(1, org.bouncycastle.util.encoders.d.a("FFFFFFFFFFFFFFFFFFFFFFFE26F2FC170F69466A74DEFD8D"));
        this.f77361e = BigInteger.valueOf(1L);
        this.f77362f = 2;
    }

    @Override // hj0.d
    public boolean C(int i11) {
        return i11 == 2;
    }

    @Override // hj0.d
    protected hj0.d c() {
        return new o();
    }

    @Override // hj0.d
    public hj0.f e(hj0.h[] hVarArr, int i11, int i12) {
        int[] iArr = new int[i12 * 6 * 2];
        int i13 = 0;
        for (int i14 = 0; i14 < i12; i14++) {
            hj0.h hVar = hVarArr[i11 + i14];
            pj0.e.e(((q) hVar.n()).f80994g, 0, iArr, i13);
            int i15 = i13 + 6;
            pj0.e.e(((q) hVar.o()).f80994g, 0, iArr, i15);
            i13 = i15 + 6;
        }
        return new a(i12, iArr);
    }

    @Override // hj0.d
    protected hj0.h i(hj0.e eVar, hj0.e eVar2, boolean z11) {
        return new r(this, eVar, eVar2, z11);
    }

    @Override // hj0.d
    protected hj0.h j(hj0.e eVar, hj0.e eVar2, hj0.e[] eVarArr, boolean z11) {
        return new r(this, eVar, eVar2, eVarArr, z11);
    }

    @Override // hj0.d
    public hj0.e n(BigInteger bigInteger) {
        return new q(bigInteger);
    }

    @Override // hj0.d
    public int t() {
        return f80978j.bitLength();
    }

    @Override // hj0.d
    public hj0.h u() {
        return this.f80979i;
    }
}
