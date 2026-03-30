package kj0;

import hj0.d;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class w extends d.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final BigInteger f81035j = new BigInteger(1, org.bouncycastle.util.encoders.d.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFE56D"));

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected z f81036i;

    class a implements hj0.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f81037a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int[] f81038b;

        a(int i11, int[] iArr) {
            this.f81037a = i11;
            this.f81038b = iArr;
        }

        @Override // hj0.f
        public int a() {
            return this.f81037a;
        }

        @Override // hj0.f
        public hj0.h b(int i11) {
            int[] iArrE = pj0.f.e();
            int[] iArrE2 = pj0.f.e();
            int i12 = 0;
            for (int i13 = 0; i13 < this.f81037a; i13++) {
                int i14 = ((i13 ^ i11) - 1) >> 31;
                for (int i15 = 0; i15 < 7; i15++) {
                    int i16 = iArrE[i15];
                    int[] iArr = this.f81038b;
                    iArrE[i15] = i16 ^ (iArr[i12 + i15] & i14);
                    iArrE2[i15] = iArrE2[i15] ^ (iArr[(i12 + 7) + i15] & i14);
                }
                i12 += 14;
            }
            return w.this.i(new y(iArrE), new y(iArrE2), false);
        }
    }

    public w() {
        super(f81035j);
        this.f81036i = new z(this, null, null);
        this.f77358b = n(hj0.c.f77351a);
        this.f77359c = n(BigInteger.valueOf(5L));
        this.f77360d = new BigInteger(1, org.bouncycastle.util.encoders.d.a("010000000000000000000000000001DCE8D2EC6184CAF0A971769FB1F7"));
        this.f77361e = BigInteger.valueOf(1L);
        this.f77362f = 2;
    }

    @Override // hj0.d
    public boolean C(int i11) {
        return i11 == 2;
    }

    @Override // hj0.d
    protected hj0.d c() {
        return new w();
    }

    @Override // hj0.d
    public hj0.f e(hj0.h[] hVarArr, int i11, int i12) {
        int[] iArr = new int[i12 * 7 * 2];
        int i13 = 0;
        for (int i14 = 0; i14 < i12; i14++) {
            hj0.h hVar = hVarArr[i11 + i14];
            pj0.f.c(((y) hVar.n()).f81053g, 0, iArr, i13);
            int i15 = i13 + 7;
            pj0.f.c(((y) hVar.o()).f81053g, 0, iArr, i15);
            i13 = i15 + 7;
        }
        return new a(i12, iArr);
    }

    @Override // hj0.d
    protected hj0.h i(hj0.e eVar, hj0.e eVar2, boolean z11) {
        return new z(this, eVar, eVar2, z11);
    }

    @Override // hj0.d
    protected hj0.h j(hj0.e eVar, hj0.e eVar2, hj0.e[] eVarArr, boolean z11) {
        return new z(this, eVar, eVar2, eVarArr, z11);
    }

    @Override // hj0.d
    public hj0.e n(BigInteger bigInteger) {
        return new y(bigInteger);
    }

    @Override // hj0.d
    public int t() {
        return f81035j.bitLength();
    }

    @Override // hj0.d
    public hj0.h u() {
        return this.f81036i;
    }
}
