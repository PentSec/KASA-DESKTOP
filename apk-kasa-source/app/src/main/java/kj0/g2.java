package kj0;

import hj0.d;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class g2 extends d.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected h2 f80920j;

    class a implements hj0.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f80921a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long[] f80922b;

        a(int i11, long[] jArr) {
            this.f80921a = i11;
            this.f80922b = jArr;
        }

        @Override // hj0.f
        public int a() {
            return this.f80921a;
        }

        @Override // hj0.f
        public hj0.h b(int i11) {
            long[] jArrB = pj0.h.b();
            long[] jArrB2 = pj0.h.b();
            int i12 = 0;
            for (int i13 = 0; i13 < this.f80921a; i13++) {
                long j11 = ((i13 ^ i11) - 1) >> 31;
                for (int i14 = 0; i14 < 5; i14++) {
                    long j12 = jArrB[i14];
                    long[] jArr = this.f80922b;
                    jArrB[i14] = j12 ^ (jArr[i12 + i14] & j11);
                    jArrB2[i14] = jArrB2[i14] ^ (jArr[(i12 + 5) + i14] & j11);
                }
                i12 += 10;
            }
            return g2.this.i(new f2(jArrB), new f2(jArrB2), false);
        }
    }

    public g2() {
        super(283, 5, 7, 12);
        this.f80920j = new h2(this, null, null);
        this.f77358b = n(BigInteger.valueOf(0L));
        this.f77359c = n(BigInteger.valueOf(1L));
        this.f77360d = new BigInteger(1, org.bouncycastle.util.encoders.d.a("01FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFE9AE2ED07577265DFF7F94451E061E163C61"));
        this.f77361e = BigInteger.valueOf(4L);
        this.f77362f = 6;
    }

    @Override // hj0.d
    public boolean C(int i11) {
        return i11 == 6;
    }

    @Override // hj0.d.b
    public boolean G() {
        return true;
    }

    @Override // hj0.d
    protected hj0.d c() {
        return new g2();
    }

    @Override // hj0.d
    public hj0.f e(hj0.h[] hVarArr, int i11, int i12) {
        long[] jArr = new long[i12 * 5 * 2];
        int i13 = 0;
        for (int i14 = 0; i14 < i12; i14++) {
            hj0.h hVar = hVarArr[i11 + i14];
            pj0.h.a(((f2) hVar.n()).f80911g, 0, jArr, i13);
            int i15 = i13 + 5;
            pj0.h.a(((f2) hVar.o()).f80911g, 0, jArr, i15);
            i13 = i15 + 5;
        }
        return new a(i12, jArr);
    }

    @Override // hj0.d
    protected hj0.g f() {
        return new hj0.x();
    }

    @Override // hj0.d
    protected hj0.h i(hj0.e eVar, hj0.e eVar2, boolean z11) {
        return new h2(this, eVar, eVar2, z11);
    }

    @Override // hj0.d
    protected hj0.h j(hj0.e eVar, hj0.e eVar2, hj0.e[] eVarArr, boolean z11) {
        return new h2(this, eVar, eVar2, eVarArr, z11);
    }

    @Override // hj0.d
    public hj0.e n(BigInteger bigInteger) {
        return new f2(bigInteger);
    }

    @Override // hj0.d
    public int t() {
        return 283;
    }

    @Override // hj0.d
    public hj0.h u() {
        return this.f80920j;
    }
}
