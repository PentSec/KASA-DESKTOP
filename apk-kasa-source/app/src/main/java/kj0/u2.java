package kj0;

import hj0.d;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class u2 extends d.b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final r2 f81027k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final r2 f81028l;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected v2 f81029j;

    class a implements hj0.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f81030a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long[] f81031b;

        a(int i11, long[] jArr) {
            this.f81030a = i11;
            this.f81031b = jArr;
        }

        @Override // hj0.f
        public int a() {
            return this.f81030a;
        }

        @Override // hj0.f
        public hj0.h b(int i11) {
            long[] jArrB = pj0.l.b();
            long[] jArrB2 = pj0.l.b();
            int i12 = 0;
            for (int i13 = 0; i13 < this.f81030a; i13++) {
                long j11 = ((i13 ^ i11) - 1) >> 31;
                for (int i14 = 0; i14 < 9; i14++) {
                    long j12 = jArrB[i14];
                    long[] jArr = this.f81031b;
                    jArrB[i14] = j12 ^ (jArr[i12 + i14] & j11);
                    jArrB2[i14] = jArrB2[i14] ^ (jArr[(i12 + 9) + i14] & j11);
                }
                i12 += 18;
            }
            return u2.this.i(new r2(jArrB), new r2(jArrB2), false);
        }
    }

    static {
        r2 r2Var = new r2(new BigInteger(1, org.bouncycastle.util.encoders.d.a("02F40E7E2221F295DE297117B7F3D62F5C6A97FFCB8CEFF1CD6BA8CE4A9A18AD84FFABBD8EFA59332BE7AD6756A66E294AFD185A78FF12AA520E4DE739BACA0C7FFEFF7F2955727A")));
        f81027k = r2Var;
        f81028l = (r2) r2Var.n();
    }

    public u2() {
        super(571, 2, 5, 10);
        this.f81029j = new v2(this, null, null);
        this.f77358b = n(BigInteger.valueOf(1L));
        this.f77359c = f81027k;
        this.f77360d = new BigInteger(1, org.bouncycastle.util.encoders.d.a("03FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFE661CE18FF55987308059B186823851EC7DD9CA1161DE93D5174D66E8382E9BB2FE84E47"));
        this.f77361e = BigInteger.valueOf(2L);
        this.f77362f = 6;
    }

    @Override // hj0.d
    public boolean C(int i11) {
        return i11 == 6;
    }

    @Override // hj0.d.b
    public boolean G() {
        return false;
    }

    @Override // hj0.d
    protected hj0.d c() {
        return new u2();
    }

    @Override // hj0.d
    public hj0.f e(hj0.h[] hVarArr, int i11, int i12) {
        long[] jArr = new long[i12 * 9 * 2];
        int i13 = 0;
        for (int i14 = 0; i14 < i12; i14++) {
            hj0.h hVar = hVarArr[i11 + i14];
            pj0.l.a(((r2) hVar.n()).f81006g, 0, jArr, i13);
            int i15 = i13 + 9;
            pj0.l.a(((r2) hVar.o()).f81006g, 0, jArr, i15);
            i13 = i15 + 9;
        }
        return new a(i12, jArr);
    }

    @Override // hj0.d
    protected hj0.h i(hj0.e eVar, hj0.e eVar2, boolean z11) {
        return new v2(this, eVar, eVar2, z11);
    }

    @Override // hj0.d
    protected hj0.h j(hj0.e eVar, hj0.e eVar2, hj0.e[] eVarArr, boolean z11) {
        return new v2(this, eVar, eVar2, eVarArr, z11);
    }

    @Override // hj0.d
    public hj0.e n(BigInteger bigInteger) {
        return new r2(bigInteger);
    }

    @Override // hj0.d
    public int t() {
        return 571;
    }

    @Override // hj0.d
    public hj0.h u() {
        return this.f81029j;
    }
}
