package kj0;

import hj0.d;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class i2 extends d.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected j2 f80939j;

    class a implements hj0.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f80940a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long[] f80941b;

        a(int i11, long[] jArr) {
            this.f80940a = i11;
            this.f80941b = jArr;
        }

        @Override // hj0.f
        public int a() {
            return this.f80940a;
        }

        @Override // hj0.f
        public hj0.h b(int i11) {
            long[] jArrB = pj0.h.b();
            long[] jArrB2 = pj0.h.b();
            int i12 = 0;
            for (int i13 = 0; i13 < this.f80940a; i13++) {
                long j11 = ((i13 ^ i11) - 1) >> 31;
                for (int i14 = 0; i14 < 5; i14++) {
                    long j12 = jArrB[i14];
                    long[] jArr = this.f80941b;
                    jArrB[i14] = j12 ^ (jArr[i12 + i14] & j11);
                    jArrB2[i14] = jArrB2[i14] ^ (jArr[(i12 + 5) + i14] & j11);
                }
                i12 += 10;
            }
            return i2.this.i(new f2(jArrB), new f2(jArrB2), false);
        }
    }

    public i2() {
        super(283, 5, 7, 12);
        this.f80939j = new j2(this, null, null);
        this.f77358b = n(BigInteger.valueOf(1L));
        this.f77359c = n(new BigInteger(1, org.bouncycastle.util.encoders.d.a("027B680AC8B8596DA5A4AF8A19A0303FCA97FD7645309FA2A581485AF6263E313B79A2F5")));
        this.f77360d = new BigInteger(1, org.bouncycastle.util.encoders.d.a("03FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEF90399660FC938A90165B042A7CEFADB307"));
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
        return new i2();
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
    protected hj0.h i(hj0.e eVar, hj0.e eVar2, boolean z11) {
        return new j2(this, eVar, eVar2, z11);
    }

    @Override // hj0.d
    protected hj0.h j(hj0.e eVar, hj0.e eVar2, hj0.e[] eVarArr, boolean z11) {
        return new j2(this, eVar, eVar2, eVarArr, z11);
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
        return this.f80939j;
    }
}
