package kj0;

import androidx.databinding.library.baseAdapters.BR;
import hj0.d;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class c1 extends d.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected d1 f80885j;

    class a implements hj0.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f80886a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long[] f80887b;

        a(int i11, long[] jArr) {
            this.f80886a = i11;
            this.f80887b = jArr;
        }

        @Override // hj0.f
        public int a() {
            return this.f80886a;
        }

        @Override // hj0.f
        public hj0.h b(int i11) {
            long[] jArrH = pj0.e.h();
            long[] jArrH2 = pj0.e.h();
            int i12 = 0;
            for (int i13 = 0; i13 < this.f80886a; i13++) {
                long j11 = ((i13 ^ i11) - 1) >> 31;
                for (int i14 = 0; i14 < 3; i14++) {
                    long j12 = jArrH[i14];
                    long[] jArr = this.f80887b;
                    jArrH[i14] = j12 ^ (jArr[i12 + i14] & j11);
                    jArrH2[i14] = jArrH2[i14] ^ (jArr[(i12 + 3) + i14] & j11);
                }
                i12 += 6;
            }
            return c1.this.i(new b1(jArrH), new b1(jArrH2), false);
        }
    }

    public c1() {
        super(BR.macAddress, 2, 3, 8);
        this.f80885j = new d1(this, null, null);
        this.f77358b = n(new BigInteger(1, org.bouncycastle.util.encoders.d.a("07A11B09A76B562144418FF3FF8C2570B8")));
        this.f77359c = n(new BigInteger(1, org.bouncycastle.util.encoders.d.a("0217C05610884B63B9C6C7291678F9D341")));
        this.f77360d = new BigInteger(1, org.bouncycastle.util.encoders.d.a("0400000000000000023123953A9464B54D"));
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
        return new c1();
    }

    @Override // hj0.d
    public hj0.f e(hj0.h[] hVarArr, int i11, int i12) {
        long[] jArr = new long[i12 * 3 * 2];
        int i13 = 0;
        for (int i14 = 0; i14 < i12; i14++) {
            hj0.h hVar = hVarArr[i11 + i14];
            pj0.e.f(((b1) hVar.n()).f80879g, 0, jArr, i13);
            int i15 = i13 + 3;
            pj0.e.f(((b1) hVar.o()).f80879g, 0, jArr, i15);
            i13 = i15 + 3;
        }
        return new a(i12, jArr);
    }

    @Override // hj0.d
    protected hj0.h i(hj0.e eVar, hj0.e eVar2, boolean z11) {
        return new d1(this, eVar, eVar2, z11);
    }

    @Override // hj0.d
    protected hj0.h j(hj0.e eVar, hj0.e eVar2, hj0.e[] eVarArr, boolean z11) {
        return new d1(this, eVar, eVar2, eVarArr, z11);
    }

    @Override // hj0.d
    public hj0.e n(BigInteger bigInteger) {
        return new b1(bigInteger);
    }

    @Override // hj0.d
    public int t() {
        return BR.macAddress;
    }

    @Override // hj0.d
    public hj0.h u() {
        return this.f80885j;
    }
}
