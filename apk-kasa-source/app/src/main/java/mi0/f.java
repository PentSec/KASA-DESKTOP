package mi0;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;

/* JADX INFO: loaded from: classes8.dex */
public class f extends a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static final int[] f82956n = {1116352408, 1899447441, -1245643825, -373957723, 961987163, 1508970993, -1841331548, -1424204075, -670586216, 310598401, 607225278, 1426881987, 1925078388, -2132889090, -1680079193, -1046744716, -459576895, -272742522, 264347078, 604807628, 770255983, 1249150122, 1555081692, 1996064986, -1740746414, -1473132947, -1341970488, -1084653625, -958395405, -710438585, 113926993, 338241895, 666307205, 773529912, 1294757372, 1396182291, 1695183700, 1986661051, -2117940946, -1838011259, -1564481375, -1474664885, -1035236496, -949202525, -778901479, -694614492, -200395387, 275423344, 430227734, 506948616, 659060556, 883997877, 958139571, 1322822218, 1537002063, 1747873779, 1955562222, 2024104815, -2067236844, -1933114872, -1866530822, -1538233109, -1090935817, -965641998};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f82957d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f82958e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f82959f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f82960g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f82961h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f82962i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f82963j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f82964k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int[] f82965l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f82966m;

    public f() {
        this.f82965l = new int[64];
        reset();
    }

    private int q(int i11, int i12, int i13) {
        return ((~i11) & i13) ^ (i12 & i11);
    }

    private int r(int i11, int i12, int i13) {
        return ((i11 & i13) ^ (i11 & i12)) ^ (i12 & i13);
    }

    private int s(int i11) {
        return ((i11 << 10) | (i11 >>> 22)) ^ (((i11 >>> 2) | (i11 << 30)) ^ ((i11 >>> 13) | (i11 << 19)));
    }

    private int t(int i11) {
        return ((i11 << 7) | (i11 >>> 25)) ^ (((i11 >>> 6) | (i11 << 26)) ^ ((i11 >>> 11) | (i11 << 21)));
    }

    private int u(int i11) {
        return (i11 >>> 3) ^ (((i11 >>> 7) | (i11 << 25)) ^ ((i11 >>> 18) | (i11 << 14)));
    }

    private int v(int i11) {
        return (i11 >>> 10) ^ (((i11 >>> 17) | (i11 << 15)) ^ ((i11 >>> 19) | (i11 << 13)));
    }

    private void w(f fVar) {
        super.l(fVar);
        this.f82957d = fVar.f82957d;
        this.f82958e = fVar.f82958e;
        this.f82959f = fVar.f82959f;
        this.f82960g = fVar.f82960g;
        this.f82961h = fVar.f82961h;
        this.f82962i = fVar.f82962i;
        this.f82963j = fVar.f82963j;
        this.f82964k = fVar.f82964k;
        int[] iArr = fVar.f82965l;
        System.arraycopy(iArr, 0, this.f82965l, 0, iArr.length);
        this.f82966m = fVar.f82966m;
    }

    @Override // org.bouncycastle.crypto.g
    public String b() {
        return "SHA-224";
    }

    @Override // org.bouncycastle.util.e
    public org.bouncycastle.util.e copy() {
        return new f(this);
    }

    @Override // org.bouncycastle.crypto.g
    public int doFinal(byte[] bArr, int i11) {
        m();
        org.bouncycastle.util.f.d(this.f82957d, bArr, i11);
        org.bouncycastle.util.f.d(this.f82958e, bArr, i11 + 4);
        org.bouncycastle.util.f.d(this.f82959f, bArr, i11 + 8);
        org.bouncycastle.util.f.d(this.f82960g, bArr, i11 + 12);
        org.bouncycastle.util.f.d(this.f82961h, bArr, i11 + 16);
        org.bouncycastle.util.f.d(this.f82962i, bArr, i11 + 20);
        org.bouncycastle.util.f.d(this.f82963j, bArr, i11 + 24);
        reset();
        return 28;
    }

    @Override // org.bouncycastle.crypto.g
    public int g() {
        return 28;
    }

    @Override // org.bouncycastle.util.e
    public void k(org.bouncycastle.util.e eVar) {
        w((f) eVar);
    }

    @Override // mi0.a
    protected void n() {
        for (int i11 = 16; i11 <= 63; i11++) {
            int[] iArr = this.f82965l;
            int iV = v(iArr[i11 - 2]);
            int[] iArr2 = this.f82965l;
            iArr[i11] = iV + iArr2[i11 - 7] + u(iArr2[i11 - 15]) + this.f82965l[i11 - 16];
        }
        int iS = this.f82957d;
        int iS2 = this.f82958e;
        int iS3 = this.f82959f;
        int iS4 = this.f82960g;
        int i12 = this.f82961h;
        int i13 = this.f82962i;
        int i14 = this.f82963j;
        int i15 = this.f82964k;
        int i16 = 0;
        for (int i17 = 0; i17 < 8; i17++) {
            int iT = t(i12) + q(i12, i13, i14);
            int[] iArr3 = f82956n;
            int i18 = i15 + iT + iArr3[i16] + this.f82965l[i16];
            int i19 = iS4 + i18;
            int iS5 = i18 + s(iS) + r(iS, iS2, iS3);
            int i21 = i16 + 1;
            int iT2 = i14 + t(i19) + q(i19, i12, i13) + iArr3[i21] + this.f82965l[i21];
            int i22 = iS3 + iT2;
            int iS6 = iT2 + s(iS5) + r(iS5, iS, iS2);
            int i23 = i21 + 1;
            int iT3 = i13 + t(i22) + q(i22, i19, i12) + iArr3[i23] + this.f82965l[i23];
            int i24 = iS2 + iT3;
            int iS7 = iT3 + s(iS6) + r(iS6, iS5, iS);
            int i25 = i23 + 1;
            int iT4 = i12 + t(i24) + q(i24, i22, i19) + iArr3[i25] + this.f82965l[i25];
            int i26 = iS + iT4;
            int iS8 = iT4 + s(iS7) + r(iS7, iS6, iS5);
            int i27 = i25 + 1;
            int iT5 = i19 + t(i26) + q(i26, i24, i22) + iArr3[i27] + this.f82965l[i27];
            i15 = iS5 + iT5;
            iS4 = iT5 + s(iS8) + r(iS8, iS7, iS6);
            int i28 = i27 + 1;
            int iT6 = i22 + t(i15) + q(i15, i26, i24) + iArr3[i28] + this.f82965l[i28];
            i14 = iS6 + iT6;
            iS3 = iT6 + s(iS4) + r(iS4, iS8, iS7);
            int i29 = i28 + 1;
            int iT7 = i24 + t(i14) + q(i14, i15, i26) + iArr3[i29] + this.f82965l[i29];
            i13 = iS7 + iT7;
            iS2 = iT7 + s(iS3) + r(iS3, iS4, iS8);
            int i31 = i29 + 1;
            int iT8 = i26 + t(i13) + q(i13, i14, i15) + iArr3[i31] + this.f82965l[i31];
            i12 = iS8 + iT8;
            iS = iT8 + s(iS2) + r(iS2, iS3, iS4);
            i16 = i31 + 1;
        }
        this.f82957d += iS;
        this.f82958e += iS2;
        this.f82959f += iS3;
        this.f82960g += iS4;
        this.f82961h += i12;
        this.f82962i += i13;
        this.f82963j += i14;
        this.f82964k += i15;
        this.f82966m = 0;
        for (int i32 = 0; i32 < 16; i32++) {
            this.f82965l[i32] = 0;
        }
    }

    @Override // mi0.a
    protected void o(long j11) {
        if (this.f82966m > 14) {
            n();
        }
        int[] iArr = this.f82965l;
        iArr[14] = (int) (j11 >>> 32);
        iArr[15] = (int) (j11 & (-1));
    }

    @Override // mi0.a
    protected void p(byte[] bArr, int i11) {
        int i12 = bArr[i11] << BinaryMemcacheOpcodes.FLUSHQ;
        int i13 = i11 + 1;
        int i14 = i12 | ((bArr[i13] & 255) << 16);
        int i15 = i13 + 1;
        int i16 = (bArr[i15 + 1] & 255) | i14 | ((bArr[i15] & 255) << 8);
        int[] iArr = this.f82965l;
        int i17 = this.f82966m;
        iArr[i17] = i16;
        int i18 = i17 + 1;
        this.f82966m = i18;
        if (i18 == 16) {
            n();
        }
    }

    @Override // mi0.a, org.bouncycastle.crypto.g
    public void reset() {
        super.reset();
        this.f82957d = -1056596264;
        this.f82958e = 914150663;
        this.f82959f = 812702999;
        this.f82960g = -150054599;
        this.f82961h = -4191439;
        this.f82962i = 1750603025;
        this.f82963j = 1694076839;
        this.f82964k = -1090891868;
        this.f82966m = 0;
        int i11 = 0;
        while (true) {
            int[] iArr = this.f82965l;
            if (i11 == iArr.length) {
                return;
            }
            iArr[i11] = 0;
            i11++;
        }
    }

    public f(f fVar) {
        super(fVar);
        this.f82965l = new int[64];
        w(fVar);
    }
}
