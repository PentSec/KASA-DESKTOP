package kj0;

import androidx.databinding.library.baseAdapters.BR;
import hj0.d;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class k1 extends d.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected l1 f80952j;

    class a implements hj0.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f80953a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long[] f80954b;

        a(int i11, long[] jArr) {
            this.f80953a = i11;
            this.f80954b = jArr;
        }

        @Override // hj0.f
        public int a() {
            return this.f80953a;
        }

        @Override // hj0.f
        public hj0.h b(int i11) {
            long[] jArrH = pj0.e.h();
            long[] jArrH2 = pj0.e.h();
            int i12 = 0;
            for (int i13 = 0; i13 < this.f80953a; i13++) {
                long j11 = ((i13 ^ i11) - 1) >> 31;
                for (int i14 = 0; i14 < 3; i14++) {
                    long j12 = jArrH[i14];
                    long[] jArr = this.f80954b;
                    jArrH[i14] = j12 ^ (jArr[i12 + i14] & j11);
                    jArrH2[i14] = jArrH2[i14] ^ (jArr[(i12 + 3) + i14] & j11);
                }
                i12 += 6;
            }
            return k1.this.i(new h1(jArrH), new h1(jArrH2), false);
        }
    }

    public k1() {
        super(BR.presenter, 3, 6, 7);
        this.f80952j = new l1(this, null, null);
        this.f77358b = n(new BigInteger(1, org.bouncycastle.util.encoders.d.a("07B6882CAAEFA84F9554FF8428BD88E246D2782AE2")));
        this.f77359c = n(new BigInteger(1, org.bouncycastle.util.encoders.d.a("0713612DCDDCB40AAB946BDA29CA91F73AF958AFD9")));
        this.f77360d = new BigInteger(1, org.bouncycastle.util.encoders.d.a("03FFFFFFFFFFFFFFFFFFFF48AAB689C29CA710279B"));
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
        return new k1();
    }

    @Override // hj0.d
    public hj0.f e(hj0.h[] hVarArr, int i11, int i12) {
        long[] jArr = new long[i12 * 3 * 2];
        int i13 = 0;
        for (int i14 = 0; i14 < i12; i14++) {
            hj0.h hVar = hVarArr[i11 + i14];
            pj0.e.f(((h1) hVar.n()).f80927g, 0, jArr, i13);
            int i15 = i13 + 3;
            pj0.e.f(((h1) hVar.o()).f80927g, 0, jArr, i15);
            i13 = i15 + 3;
        }
        return new a(i12, jArr);
    }

    @Override // hj0.d
    protected hj0.h i(hj0.e eVar, hj0.e eVar2, boolean z11) {
        return new l1(this, eVar, eVar2, z11);
    }

    @Override // hj0.d
    protected hj0.h j(hj0.e eVar, hj0.e eVar2, hj0.e[] eVarArr, boolean z11) {
        return new l1(this, eVar, eVar2, eVarArr, z11);
    }

    @Override // hj0.d
    public hj0.e n(BigInteger bigInteger) {
        return new h1(bigInteger);
    }

    @Override // hj0.d
    public int t() {
        return BR.presenter;
    }

    @Override // hj0.d
    public hj0.h u() {
        return this.f80952j;
    }
}
