package kj0;

import hj0.d;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class k extends d.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final BigInteger f80945j = new BigInteger(1, org.bouncycastle.util.encoders.d.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFAC73"));

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected n f80946i;

    class a implements hj0.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f80947a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int[] f80948b;

        a(int i11, int[] iArr) {
            this.f80947a = i11;
            this.f80948b = iArr;
        }

        @Override // hj0.f
        public int a() {
            return this.f80947a;
        }

        @Override // hj0.f
        public hj0.h b(int i11) {
            int[] iArrD = pj0.d.d();
            int[] iArrD2 = pj0.d.d();
            int i12 = 0;
            for (int i13 = 0; i13 < this.f80947a; i13++) {
                int i14 = ((i13 ^ i11) - 1) >> 31;
                for (int i15 = 0; i15 < 5; i15++) {
                    int i16 = iArrD[i15];
                    int[] iArr = this.f80948b;
                    iArrD[i15] = i16 ^ (iArr[i12 + i15] & i14);
                    iArrD2[i15] = iArrD2[i15] ^ (iArr[(i12 + 5) + i15] & i14);
                }
                i12 += 10;
            }
            return k.this.i(new m(iArrD), new m(iArrD2), false);
        }
    }

    public k() {
        super(f80945j);
        this.f80946i = new n(this, null, null);
        this.f77358b = n(new BigInteger(1, org.bouncycastle.util.encoders.d.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFAC70")));
        this.f77359c = n(new BigInteger(1, org.bouncycastle.util.encoders.d.a("B4E134D3FB59EB8BAB57274904664D5AF50388BA")));
        this.f77360d = new BigInteger(1, org.bouncycastle.util.encoders.d.a("0100000000000000000000351EE786A818F3A1A16B"));
        this.f77361e = BigInteger.valueOf(1L);
        this.f77362f = 2;
    }

    @Override // hj0.d
    public boolean C(int i11) {
        return i11 == 2;
    }

    @Override // hj0.d
    protected hj0.d c() {
        return new k();
    }

    @Override // hj0.d
    public hj0.f e(hj0.h[] hVarArr, int i11, int i12) {
        int[] iArr = new int[i12 * 5 * 2];
        int i13 = 0;
        for (int i14 = 0; i14 < i12; i14++) {
            hj0.h hVar = hVarArr[i11 + i14];
            pj0.d.c(((m) hVar.n()).f80961g, 0, iArr, i13);
            int i15 = i13 + 5;
            pj0.d.c(((m) hVar.o()).f80961g, 0, iArr, i15);
            i13 = i15 + 5;
        }
        return new a(i12, iArr);
    }

    @Override // hj0.d
    protected hj0.h i(hj0.e eVar, hj0.e eVar2, boolean z11) {
        return new n(this, eVar, eVar2, z11);
    }

    @Override // hj0.d
    protected hj0.h j(hj0.e eVar, hj0.e eVar2, hj0.e[] eVarArr, boolean z11) {
        return new n(this, eVar, eVar2, eVarArr, z11);
    }

    @Override // hj0.d
    public hj0.e n(BigInteger bigInteger) {
        return new m(bigInteger);
    }

    @Override // hj0.d
    public int t() {
        return f80945j.bitLength();
    }

    @Override // hj0.d
    public hj0.h u() {
        return this.f80946i;
    }
}
