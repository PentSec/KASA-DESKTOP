package kj0;

import hj0.d;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class w0 extends d.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected x0 f81040j;

    class a implements hj0.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f81041a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long[] f81042b;

        a(int i11, long[] jArr) {
            this.f81041a = i11;
            this.f81042b = jArr;
        }

        @Override // hj0.f
        public int a() {
            return this.f81041a;
        }

        @Override // hj0.f
        public hj0.h b(int i11) {
            long[] jArrF = pj0.c.f();
            long[] jArrF2 = pj0.c.f();
            int i12 = 0;
            for (int i13 = 0; i13 < this.f81041a; i13++) {
                long j11 = ((i13 ^ i11) - 1) >> 31;
                for (int i14 = 0; i14 < 2; i14++) {
                    long j12 = jArrF[i14];
                    long[] jArr = this.f81042b;
                    jArrF[i14] = j12 ^ (jArr[i12 + i14] & j11);
                    jArrF2[i14] = jArrF2[i14] ^ (jArr[(i12 + 2) + i14] & j11);
                }
                i12 += 4;
            }
            return w0.this.i(new v0(jArrF), new v0(jArrF2), false);
        }
    }

    public w0() {
        super(113, 9, 0, 0);
        this.f81040j = new x0(this, null, null);
        this.f77358b = n(new BigInteger(1, org.bouncycastle.util.encoders.d.a("003088250CA6E7C7FE649CE85820F7")));
        this.f77359c = n(new BigInteger(1, org.bouncycastle.util.encoders.d.a("00E8BEE4D3E2260744188BE0E9C723")));
        this.f77360d = new BigInteger(1, org.bouncycastle.util.encoders.d.a("0100000000000000D9CCEC8A39E56F"));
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
        return new w0();
    }

    @Override // hj0.d
    public hj0.f e(hj0.h[] hVarArr, int i11, int i12) {
        long[] jArr = new long[i12 * 2 * 2];
        int i13 = 0;
        for (int i14 = 0; i14 < i12; i14++) {
            hj0.h hVar = hVarArr[i11 + i14];
            pj0.c.d(((v0) hVar.n()).f81033g, 0, jArr, i13);
            int i15 = i13 + 2;
            pj0.c.d(((v0) hVar.o()).f81033g, 0, jArr, i15);
            i13 = i15 + 2;
        }
        return new a(i12, jArr);
    }

    @Override // hj0.d
    protected hj0.h i(hj0.e eVar, hj0.e eVar2, boolean z11) {
        return new x0(this, eVar, eVar2, z11);
    }

    @Override // hj0.d
    protected hj0.h j(hj0.e eVar, hj0.e eVar2, hj0.e[] eVarArr, boolean z11) {
        return new x0(this, eVar, eVar2, eVarArr, z11);
    }

    @Override // hj0.d
    public hj0.e n(BigInteger bigInteger) {
        return new v0(bigInteger);
    }

    @Override // hj0.d
    public int t() {
        return 113;
    }

    @Override // hj0.d
    public hj0.h u() {
        return this.f81040j;
    }
}
