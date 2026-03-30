package kj0;

import hj0.d;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class s2 extends d.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected t2 f81018j;

    class a implements hj0.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f81019a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long[] f81020b;

        a(int i11, long[] jArr) {
            this.f81019a = i11;
            this.f81020b = jArr;
        }

        @Override // hj0.f
        public int a() {
            return this.f81019a;
        }

        @Override // hj0.f
        public hj0.h b(int i11) {
            long[] jArrB = pj0.l.b();
            long[] jArrB2 = pj0.l.b();
            int i12 = 0;
            for (int i13 = 0; i13 < this.f81019a; i13++) {
                long j11 = ((i13 ^ i11) - 1) >> 31;
                for (int i14 = 0; i14 < 9; i14++) {
                    long j12 = jArrB[i14];
                    long[] jArr = this.f81020b;
                    jArrB[i14] = j12 ^ (jArr[i12 + i14] & j11);
                    jArrB2[i14] = jArrB2[i14] ^ (jArr[(i12 + 9) + i14] & j11);
                }
                i12 += 18;
            }
            return s2.this.i(new r2(jArrB), new r2(jArrB2), false);
        }
    }

    public s2() {
        super(571, 2, 5, 10);
        this.f81018j = new t2(this, null, null);
        this.f77358b = n(BigInteger.valueOf(0L));
        this.f77359c = n(BigInteger.valueOf(1L));
        this.f77360d = new BigInteger(1, org.bouncycastle.util.encoders.d.a("020000000000000000000000000000000000000000000000000000000000000000000000131850E1F19A63E4B391A8DB917F4138B630D84BE5D639381E91DEB45CFE778F637C1001"));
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
        return new s2();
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
    protected hj0.g f() {
        return new hj0.x();
    }

    @Override // hj0.d
    protected hj0.h i(hj0.e eVar, hj0.e eVar2, boolean z11) {
        return new t2(this, eVar, eVar2, z11);
    }

    @Override // hj0.d
    protected hj0.h j(hj0.e eVar, hj0.e eVar2, hj0.e[] eVarArr, boolean z11) {
        return new t2(this, eVar, eVar2, eVarArr, z11);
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
        return this.f81018j;
    }
}
