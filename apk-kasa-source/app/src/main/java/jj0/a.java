package jj0;

import hj0.d;
import hj0.e;
import hj0.f;
import hj0.h;
import java.math.BigInteger;
import pj0.g;

/* JADX INFO: loaded from: classes8.dex */
public class a extends d.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final BigInteger f80173j = new BigInteger(1, org.bouncycastle.util.encoders.d.a("FFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF00000000FFFFFFFFFFFFFFFF"));

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected d f80174i;

    /* JADX INFO: renamed from: jj0.a$a, reason: collision with other inner class name */
    class C0566a implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f80175a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int[] f80176b;

        C0566a(int i11, int[] iArr) {
            this.f80175a = i11;
            this.f80176b = iArr;
        }

        @Override // hj0.f
        public int a() {
            return this.f80175a;
        }

        @Override // hj0.f
        public h b(int i11) {
            int[] iArrH = g.h();
            int[] iArrH2 = g.h();
            int i12 = 0;
            for (int i13 = 0; i13 < this.f80175a; i13++) {
                int i14 = ((i13 ^ i11) - 1) >> 31;
                for (int i15 = 0; i15 < 8; i15++) {
                    int i16 = iArrH[i15];
                    int[] iArr = this.f80176b;
                    iArrH[i15] = i16 ^ (iArr[i12 + i15] & i14);
                    iArrH2[i15] = iArrH2[i15] ^ (iArr[(i12 + 8) + i15] & i14);
                }
                i12 += 16;
            }
            return a.this.i(new c(iArrH), new c(iArrH2), false);
        }
    }

    public a() {
        super(f80173j);
        this.f80174i = new d(this, null, null);
        this.f77358b = n(new BigInteger(1, org.bouncycastle.util.encoders.d.a("FFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF00000000FFFFFFFFFFFFFFFC")));
        this.f77359c = n(new BigInteger(1, org.bouncycastle.util.encoders.d.a("28E9FA9E9D9F5E344D5A9E4BCF6509A7F39789F515AB8F92DDBCBD414D940E93")));
        this.f77360d = new BigInteger(1, org.bouncycastle.util.encoders.d.a("FFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFF7203DF6B21C6052B53BBF40939D54123"));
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
    public f e(h[] hVarArr, int i11, int i12) {
        int[] iArr = new int[i12 * 8 * 2];
        int i13 = 0;
        for (int i14 = 0; i14 < i12; i14++) {
            h hVar = hVarArr[i11 + i14];
            g.f(((c) hVar.n()).f80181g, 0, iArr, i13);
            int i15 = i13 + 8;
            g.f(((c) hVar.o()).f80181g, 0, iArr, i15);
            i13 = i15 + 8;
        }
        return new C0566a(i12, iArr);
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
        return f80173j.bitLength();
    }

    @Override // hj0.d
    public h u() {
        return this.f80174i;
    }
}
