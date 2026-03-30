package kj0;

import hj0.d;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class w1 extends d.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected x1 f81044j;

    class a implements hj0.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f81045a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long[] f81046b;

        a(int i11, long[] jArr) {
            this.f81045a = i11;
            this.f81046b = jArr;
        }

        @Override // hj0.f
        public int a() {
            return this.f81045a;
        }

        @Override // hj0.f
        public hj0.h b(int i11) {
            long[] jArrI = pj0.g.i();
            long[] jArrI2 = pj0.g.i();
            int i12 = 0;
            for (int i13 = 0; i13 < this.f81045a; i13++) {
                long j11 = ((i13 ^ i11) - 1) >> 31;
                for (int i14 = 0; i14 < 4; i14++) {
                    long j12 = jArrI[i14];
                    long[] jArr = this.f81046b;
                    jArrI[i14] = j12 ^ (jArr[i12 + i14] & j11);
                    jArrI2[i14] = jArrI2[i14] ^ (jArr[(i12 + 4) + i14] & j11);
                }
                i12 += 8;
            }
            return w1.this.i(new v1(jArrI), new v1(jArrI2), false);
        }
    }

    public w1() {
        super(233, 74, 0, 0);
        this.f81044j = new x1(this, null, null);
        this.f77358b = n(BigInteger.valueOf(0L));
        this.f77359c = n(BigInteger.valueOf(1L));
        this.f77360d = new BigInteger(1, org.bouncycastle.util.encoders.d.a("8000000000000000000000000000069D5BB915BCD46EFB1AD5F173ABDF"));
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
        return new w1();
    }

    @Override // hj0.d
    public hj0.f e(hj0.h[] hVarArr, int i11, int i12) {
        long[] jArr = new long[i12 * 4 * 2];
        int i13 = 0;
        for (int i14 = 0; i14 < i12; i14++) {
            hj0.h hVar = hVarArr[i11 + i14];
            pj0.g.g(((v1) hVar.n()).f81034g, 0, jArr, i13);
            int i15 = i13 + 4;
            pj0.g.g(((v1) hVar.o()).f81034g, 0, jArr, i15);
            i13 = i15 + 4;
        }
        return new a(i12, jArr);
    }

    @Override // hj0.d
    protected hj0.g f() {
        return new hj0.x();
    }

    @Override // hj0.d
    protected hj0.h i(hj0.e eVar, hj0.e eVar2, boolean z11) {
        return new x1(this, eVar, eVar2, z11);
    }

    @Override // hj0.d
    protected hj0.h j(hj0.e eVar, hj0.e eVar2, hj0.e[] eVarArr, boolean z11) {
        return new x1(this, eVar, eVar2, eVarArr, z11);
    }

    @Override // hj0.d
    public hj0.e n(BigInteger bigInteger) {
        return new v1(bigInteger);
    }

    @Override // hj0.d
    public int t() {
        return 233;
    }

    @Override // hj0.d
    public hj0.h u() {
        return this.f81044j;
    }
}
