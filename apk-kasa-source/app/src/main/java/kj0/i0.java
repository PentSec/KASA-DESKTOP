package kj0;

import hj0.d;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class i0 extends d.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final BigInteger f80930j = new BigInteger(1, org.bouncycastle.util.encoders.d.a("FFFFFFFF00000001000000000000000000000000FFFFFFFFFFFFFFFFFFFFFFFF"));

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected l0 f80931i;

    class a implements hj0.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f80932a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int[] f80933b;

        a(int i11, int[] iArr) {
            this.f80932a = i11;
            this.f80933b = iArr;
        }

        @Override // hj0.f
        public int a() {
            return this.f80932a;
        }

        @Override // hj0.f
        public hj0.h b(int i11) {
            int[] iArrH = pj0.g.h();
            int[] iArrH2 = pj0.g.h();
            int i12 = 0;
            for (int i13 = 0; i13 < this.f80932a; i13++) {
                int i14 = ((i13 ^ i11) - 1) >> 31;
                for (int i15 = 0; i15 < 8; i15++) {
                    int i16 = iArrH[i15];
                    int[] iArr = this.f80933b;
                    iArrH[i15] = i16 ^ (iArr[i12 + i15] & i14);
                    iArrH2[i15] = iArrH2[i15] ^ (iArr[(i12 + 8) + i15] & i14);
                }
                i12 += 16;
            }
            return i0.this.i(new k0(iArrH), new k0(iArrH2), false);
        }
    }

    public i0() {
        super(f80930j);
        this.f80931i = new l0(this, null, null);
        this.f77358b = n(new BigInteger(1, org.bouncycastle.util.encoders.d.a("FFFFFFFF00000001000000000000000000000000FFFFFFFFFFFFFFFFFFFFFFFC")));
        this.f77359c = n(new BigInteger(1, org.bouncycastle.util.encoders.d.a("5AC635D8AA3A93E7B3EBBD55769886BC651D06B0CC53B0F63BCE3C3E27D2604B")));
        this.f77360d = new BigInteger(1, org.bouncycastle.util.encoders.d.a("FFFFFFFF00000000FFFFFFFFFFFFFFFFBCE6FAADA7179E84F3B9CAC2FC632551"));
        this.f77361e = BigInteger.valueOf(1L);
        this.f77362f = 2;
    }

    @Override // hj0.d
    public boolean C(int i11) {
        return i11 == 2;
    }

    @Override // hj0.d
    protected hj0.d c() {
        return new i0();
    }

    @Override // hj0.d
    public hj0.f e(hj0.h[] hVarArr, int i11, int i12) {
        int[] iArr = new int[i12 * 8 * 2];
        int i13 = 0;
        for (int i14 = 0; i14 < i12; i14++) {
            hj0.h hVar = hVarArr[i11 + i14];
            pj0.g.f(((k0) hVar.n()).f80951g, 0, iArr, i13);
            int i15 = i13 + 8;
            pj0.g.f(((k0) hVar.o()).f80951g, 0, iArr, i15);
            i13 = i15 + 8;
        }
        return new a(i12, iArr);
    }

    @Override // hj0.d
    protected hj0.h i(hj0.e eVar, hj0.e eVar2, boolean z11) {
        return new l0(this, eVar, eVar2, z11);
    }

    @Override // hj0.d
    protected hj0.h j(hj0.e eVar, hj0.e eVar2, hj0.e[] eVarArr, boolean z11) {
        return new l0(this, eVar, eVar2, eVarArr, z11);
    }

    @Override // hj0.d
    public hj0.e n(BigInteger bigInteger) {
        return new k0(bigInteger);
    }

    @Override // hj0.d
    public int t() {
        return f80930j.bitLength();
    }

    @Override // hj0.d
    public hj0.h u() {
        return this.f80931i;
    }
}
