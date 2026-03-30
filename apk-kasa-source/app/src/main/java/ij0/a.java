package ij0;

import hj0.d;
import hj0.e;
import hj0.f;
import hj0.h;
import java.math.BigInteger;
import pj0.g;

/* JADX INFO: loaded from: classes8.dex */
public class a extends d.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final BigInteger f78574j = g.J(b.f78579a);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected d f78575i;

    /* JADX INFO: renamed from: ij0.a$a, reason: collision with other inner class name */
    class C0532a implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f78576a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int[] f78577b;

        C0532a(int i11, int[] iArr) {
            this.f78576a = i11;
            this.f78577b = iArr;
        }

        @Override // hj0.f
        public int a() {
            return this.f78576a;
        }

        @Override // hj0.f
        public h b(int i11) {
            int[] iArrH = g.h();
            int[] iArrH2 = g.h();
            int i12 = 0;
            for (int i13 = 0; i13 < this.f78576a; i13++) {
                int i14 = ((i13 ^ i11) - 1) >> 31;
                for (int i15 = 0; i15 < 8; i15++) {
                    int i16 = iArrH[i15];
                    int[] iArr = this.f78577b;
                    iArrH[i15] = i16 ^ (iArr[i12 + i15] & i14);
                    iArrH2[i15] = iArrH2[i15] ^ (iArr[(i12 + 8) + i15] & i14);
                }
                i12 += 16;
            }
            return a.this.i(new c(iArrH), new c(iArrH2), false);
        }
    }

    public a() {
        super(f78574j);
        this.f78575i = new d(this, null, null);
        this.f77358b = n(new BigInteger(1, org.bouncycastle.util.encoders.d.a("2AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA984914A144")));
        this.f77359c = n(new BigInteger(1, org.bouncycastle.util.encoders.d.a("7B425ED097B425ED097B425ED097B425ED097B425ED097B4260B5E9C7710C864")));
        this.f77360d = new BigInteger(1, org.bouncycastle.util.encoders.d.a("1000000000000000000000000000000014DEF9DEA2F79CD65812631A5CF5D3ED"));
        this.f77361e = BigInteger.valueOf(8L);
        this.f77362f = 4;
    }

    @Override // hj0.d
    public boolean C(int i11) {
        return i11 == 4;
    }

    @Override // hj0.d
    protected hj0.d c() {
        return new a();
    }

    @Override // hj0.d
    public f e(h[] hVarArr, int i11, int i12) {
        int[] iArr = new int[i12 * 8 * 2];
        int i13 = 0;
        for (int i14 = 0; i14 < i12; i14++) {
            h hVar = hVarArr[i11 + i14];
            g.f(((c) hVar.n()).f78583g, 0, iArr, i13);
            int i15 = i13 + 8;
            g.f(((c) hVar.o()).f78583g, 0, iArr, i15);
            i13 = i15 + 8;
        }
        return new C0532a(i12, iArr);
    }

    @Override // hj0.d
    protected h i(e eVar, e eVar2, boolean z11) {
        return new d(this, eVar, eVar2, z11);
    }

    @Override // hj0.d
    protected h j(e eVar, e eVar2, e[] eVarArr, boolean z11) {
        return new d(this, eVar, eVar2, eVarArr, z11);
    }

    @Override // hj0.d
    public e n(BigInteger bigInteger) {
        return new c(bigInteger);
    }

    @Override // hj0.d
    public int t() {
        return f78574j.bitLength();
    }

    @Override // hj0.d
    public h u() {
        return this.f78575i;
    }
}
