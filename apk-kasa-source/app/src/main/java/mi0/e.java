package mi0;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;

/* JADX INFO: loaded from: classes8.dex */
public class e extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f82949d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f82950e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f82951f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f82952g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f82953h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int[] f82954i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f82955j;

    public e() {
        this.f82954i = new int[80];
        reset();
    }

    private void q(e eVar) {
        this.f82949d = eVar.f82949d;
        this.f82950e = eVar.f82950e;
        this.f82951f = eVar.f82951f;
        this.f82952g = eVar.f82952g;
        this.f82953h = eVar.f82953h;
        int[] iArr = eVar.f82954i;
        System.arraycopy(iArr, 0, this.f82954i, 0, iArr.length);
        this.f82955j = eVar.f82955j;
    }

    private int r(int i11, int i12, int i13) {
        return ((~i11) & i13) | (i12 & i11);
    }

    private int s(int i11, int i12, int i13) {
        return (i11 & i13) | (i11 & i12) | (i12 & i13);
    }

    private int t(int i11, int i12, int i13) {
        return (i11 ^ i12) ^ i13;
    }

    @Override // org.bouncycastle.crypto.g
    public String b() {
        return "SHA-1";
    }

    @Override // org.bouncycastle.util.e
    public org.bouncycastle.util.e copy() {
        return new e(this);
    }

    @Override // org.bouncycastle.crypto.g
    public int doFinal(byte[] bArr, int i11) {
        m();
        org.bouncycastle.util.f.d(this.f82949d, bArr, i11);
        org.bouncycastle.util.f.d(this.f82950e, bArr, i11 + 4);
        org.bouncycastle.util.f.d(this.f82951f, bArr, i11 + 8);
        org.bouncycastle.util.f.d(this.f82952g, bArr, i11 + 12);
        org.bouncycastle.util.f.d(this.f82953h, bArr, i11 + 16);
        reset();
        return 20;
    }

    @Override // org.bouncycastle.crypto.g
    public int g() {
        return 20;
    }

    @Override // org.bouncycastle.util.e
    public void k(org.bouncycastle.util.e eVar) {
        e eVar2 = (e) eVar;
        super.l(eVar2);
        q(eVar2);
    }

    @Override // mi0.a
    protected void n() {
        for (int i11 = 16; i11 < 80; i11++) {
            int[] iArr = this.f82954i;
            int i12 = ((iArr[i11 - 3] ^ iArr[i11 - 8]) ^ iArr[i11 - 14]) ^ iArr[i11 - 16];
            iArr[i11] = (i12 >>> 31) | (i12 << 1);
        }
        int iT = this.f82949d;
        int iT2 = this.f82950e;
        int i13 = this.f82951f;
        int i14 = this.f82952g;
        int i15 = this.f82953h;
        int i16 = 0;
        int i17 = 0;
        while (i16 < 4) {
            int i18 = i17 + 1;
            int iR = i15 + ((iT << 5) | (iT >>> 27)) + r(iT2, i13, i14) + this.f82954i[i17] + 1518500249;
            int i19 = (iT2 >>> 2) | (iT2 << 30);
            int i21 = i18 + 1;
            int iR2 = i14 + ((iR << 5) | (iR >>> 27)) + r(iT, i19, i13) + this.f82954i[i18] + 1518500249;
            int i22 = (iT >>> 2) | (iT << 30);
            int i23 = i21 + 1;
            int iR3 = i13 + ((iR2 << 5) | (iR2 >>> 27)) + r(iR, i22, i19) + this.f82954i[i21] + 1518500249;
            i15 = (iR >>> 2) | (iR << 30);
            int i24 = i23 + 1;
            iT2 = i19 + ((iR3 << 5) | (iR3 >>> 27)) + r(iR2, i15, i22) + this.f82954i[i23] + 1518500249;
            i14 = (iR2 >>> 2) | (iR2 << 30);
            iT = i22 + ((iT2 << 5) | (iT2 >>> 27)) + r(iR3, i14, i15) + this.f82954i[i24] + 1518500249;
            i13 = (iR3 >>> 2) | (iR3 << 30);
            i16++;
            i17 = i24 + 1;
        }
        int i25 = 0;
        while (i25 < 4) {
            int i26 = i17 + 1;
            int iT3 = i15 + ((iT << 5) | (iT >>> 27)) + t(iT2, i13, i14) + this.f82954i[i17] + 1859775393;
            int i27 = (iT2 >>> 2) | (iT2 << 30);
            int i28 = i26 + 1;
            int iT4 = i14 + ((iT3 << 5) | (iT3 >>> 27)) + t(iT, i27, i13) + this.f82954i[i26] + 1859775393;
            int i29 = (iT >>> 2) | (iT << 30);
            int i31 = i28 + 1;
            int iT5 = i13 + ((iT4 << 5) | (iT4 >>> 27)) + t(iT3, i29, i27) + this.f82954i[i28] + 1859775393;
            i15 = (iT3 >>> 2) | (iT3 << 30);
            int i32 = i31 + 1;
            iT2 = i27 + ((iT5 << 5) | (iT5 >>> 27)) + t(iT4, i15, i29) + this.f82954i[i31] + 1859775393;
            i14 = (iT4 >>> 2) | (iT4 << 30);
            iT = i29 + ((iT2 << 5) | (iT2 >>> 27)) + t(iT5, i14, i15) + this.f82954i[i32] + 1859775393;
            i13 = (iT5 >>> 2) | (iT5 << 30);
            i25++;
            i17 = i32 + 1;
        }
        int i33 = 0;
        while (i33 < 4) {
            int iS = i15 + (((((iT << 5) | (iT >>> 27)) + s(iT2, i13, i14)) + this.f82954i[i17]) - 1894007588);
            int iS2 = i14 + (((((iS << 5) | (iS >>> 27)) + s(iT, r2, i13)) + this.f82954i[r12]) - 1894007588);
            int iS3 = i13 + (((((iS2 << 5) | (iS2 >>> 27)) + s(iS, r1, r2)) + this.f82954i[r13]) - 1894007588);
            i15 = (iS >>> 2) | (iS << 30);
            iT2 = ((iT2 >>> 2) | (iT2 << 30)) + (((((iS3 << 5) | (iS3 >>> 27)) + s(iS2, i15, r1)) + this.f82954i[r12]) - 1894007588);
            i14 = (iS2 >>> 2) | (iS2 << 30);
            iT = ((iT >>> 2) | (iT << 30)) + (((((iT2 << 5) | (iT2 >>> 27)) + s(iS3, i14, i15)) + this.f82954i[r13]) - 1894007588);
            i13 = (iS3 >>> 2) | (iS3 << 30);
            i33++;
            i17 = i17 + 1 + 1 + 1 + 1 + 1;
        }
        int i34 = 0;
        while (i34 <= 3) {
            int iT6 = i15 + (((((iT << 5) | (iT >>> 27)) + t(iT2, i13, i14)) + this.f82954i[i17]) - 899497514);
            int iT7 = i14 + (((((iT6 << 5) | (iT6 >>> 27)) + t(iT, r2, i13)) + this.f82954i[r11]) - 899497514);
            int iT8 = i13 + (((((iT7 << 5) | (iT7 >>> 27)) + t(iT6, r1, r2)) + this.f82954i[r12]) - 899497514);
            i15 = (iT6 >>> 2) | (iT6 << 30);
            iT2 = ((iT2 >>> 2) | (iT2 << 30)) + (((((iT8 << 5) | (iT8 >>> 27)) + t(iT7, i15, r1)) + this.f82954i[r11]) - 899497514);
            i14 = (iT7 >>> 2) | (iT7 << 30);
            iT = ((iT >>> 2) | (iT << 30)) + (((((iT2 << 5) | (iT2 >>> 27)) + t(iT8, i14, i15)) + this.f82954i[r12]) - 899497514);
            i13 = (iT8 >>> 2) | (iT8 << 30);
            i34++;
            i17 = i17 + 1 + 1 + 1 + 1 + 1;
        }
        this.f82949d += iT;
        this.f82950e += iT2;
        this.f82951f += i13;
        this.f82952g += i14;
        this.f82953h += i15;
        this.f82955j = 0;
        for (int i35 = 0; i35 < 16; i35++) {
            this.f82954i[i35] = 0;
        }
    }

    @Override // mi0.a
    protected void o(long j11) {
        if (this.f82955j > 14) {
            n();
        }
        int[] iArr = this.f82954i;
        iArr[14] = (int) (j11 >>> 32);
        iArr[15] = (int) j11;
    }

    @Override // mi0.a
    protected void p(byte[] bArr, int i11) {
        int i12 = bArr[i11] << BinaryMemcacheOpcodes.FLUSHQ;
        int i13 = i11 + 1;
        int i14 = i12 | ((bArr[i13] & 255) << 16);
        int i15 = i13 + 1;
        int i16 = (bArr[i15 + 1] & 255) | i14 | ((bArr[i15] & 255) << 8);
        int[] iArr = this.f82954i;
        int i17 = this.f82955j;
        iArr[i17] = i16;
        int i18 = i17 + 1;
        this.f82955j = i18;
        if (i18 == 16) {
            n();
        }
    }

    @Override // mi0.a, org.bouncycastle.crypto.g
    public void reset() {
        super.reset();
        this.f82949d = 1732584193;
        this.f82950e = -271733879;
        this.f82951f = -1732584194;
        this.f82952g = 271733878;
        this.f82953h = -1009589776;
        this.f82955j = 0;
        int i11 = 0;
        while (true) {
            int[] iArr = this.f82954i;
            if (i11 == iArr.length) {
                return;
            }
            iArr[i11] = 0;
            i11++;
        }
    }

    public e(e eVar) {
        super(eVar);
        this.f82954i = new int[80];
        q(eVar);
    }
}
