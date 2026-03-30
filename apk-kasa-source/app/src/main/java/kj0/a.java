package kj0;

import hj0.d;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class a extends d.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final BigInteger f80862j = new BigInteger(1, org.bouncycastle.util.encoders.d.a("FFFFFFFDFFFFFFFFFFFFFFFFFFFFFFFF"));

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected d f80863i;

    /* JADX INFO: renamed from: kj0.a$a, reason: collision with other inner class name */
    class C0581a implements hj0.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f80864a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int[] f80865b;

        C0581a(int i11, int[] iArr) {
            this.f80864a = i11;
            this.f80865b = iArr;
        }

        @Override // hj0.f
        public int a() {
            return this.f80864a;
        }

        @Override // hj0.f
        public hj0.h b(int i11) {
            int[] iArrE = pj0.c.e();
            int[] iArrE2 = pj0.c.e();
            int i12 = 0;
            for (int i13 = 0; i13 < this.f80864a; i13++) {
                int i14 = ((i13 ^ i11) - 1) >> 31;
                for (int i15 = 0; i15 < 4; i15++) {
                    int i16 = iArrE[i15];
                    int[] iArr = this.f80865b;
                    iArrE[i15] = i16 ^ (iArr[i12 + i15] & i14);
                    iArrE2[i15] = iArrE2[i15] ^ (iArr[(i12 + 4) + i15] & i14);
                }
                i12 += 8;
            }
            return a.this.i(new c(iArrE), new c(iArrE2), false);
        }
    }

    public a() {
        super(f80862j);
        this.f80863i = new d(this, null, null);
        this.f77358b = n(new BigInteger(1, org.bouncycastle.util.encoders.d.a("FFFFFFFDFFFFFFFFFFFFFFFFFFFFFFFC")));
        this.f77359c = n(new BigInteger(1, org.bouncycastle.util.encoders.d.a("E87579C11079F43DD824993C2CEE5ED3")));
        this.f77360d = new BigInteger(1, org.bouncycastle.util.encoders.d.a("FFFFFFFE0000000075A30D1B9038A115"));
        this.f77361e = BigInteger.valueOf(1L);
        this.f77362f = 2;
    }

    @Override // hj0.d
    public boolean C(int i11) {
        return i11 == 2;
    }

    @Override // hj0.d
    protected hj0.d c() {
        return new a();
    }

    @Override // hj0.d
    public hj0.f e(hj0.h[] hVarArr, int i11, int i12) {
        int[] iArr = new int[i12 * 4 * 2];
        int i13 = 0;
        for (int i14 = 0; i14 < i12; i14++) {
            hj0.h hVar = hVarArr[i11 + i14];
            pj0.c.c(((c) hVar.n()).f80882g, 0, iArr, i13);
            int i15 = i13 + 4;
            pj0.c.c(((c) hVar.o()).f80882g, 0, iArr, i15);
            i13 = i15 + 4;
        }
        return new C0581a(i12, iArr);
    }

    @Override // hj0.d
    protected hj0.h i(hj0.e eVar, hj0.e eVar2, boolean z11) {
        return new d(this, eVar, eVar2, z11);
    }

    @Override // hj0.d
    protected hj0.h j(hj0.e eVar, hj0.e eVar2, hj0.e[] eVarArr, boolean z11) {
        return new d(this, eVar, eVar2, eVarArr, z11);
    }

    @Override // hj0.d
    public hj0.e n(BigInteger bigInteger) {
        return new c(bigInteger);
    }

    @Override // hj0.d
    public int t() {
        return f80862j.bitLength();
    }

    @Override // hj0.d
    public hj0.h u() {
        return this.f80863i;
    }
}
