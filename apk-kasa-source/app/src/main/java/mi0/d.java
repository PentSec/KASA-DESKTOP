package mi0;

/* JADX INFO: loaded from: classes8.dex */
public class d extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f82943d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f82944e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f82945f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f82946g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int[] f82947h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f82948i;

    public d() {
        this.f82947h = new int[16];
        reset();
    }

    private int q(int i11, int i12, int i13) {
        return ((~i11) & i13) | (i12 & i11);
    }

    private int r(int i11, int i12, int i13) {
        return (i11 & i13) | (i12 & (~i13));
    }

    private int s(int i11, int i12, int i13) {
        return (i11 ^ i12) ^ i13;
    }

    private int t(int i11, int i12, int i13) {
        return (i11 | (~i13)) ^ i12;
    }

    private void u(d dVar) {
        super.l(dVar);
        this.f82943d = dVar.f82943d;
        this.f82944e = dVar.f82944e;
        this.f82945f = dVar.f82945f;
        this.f82946g = dVar.f82946g;
        int[] iArr = dVar.f82947h;
        System.arraycopy(iArr, 0, this.f82947h, 0, iArr.length);
        this.f82948i = dVar.f82948i;
    }

    private int v(int i11, int i12) {
        return (i11 >>> (32 - i12)) | (i11 << i12);
    }

    private void w(int i11, byte[] bArr, int i12) {
        bArr[i12] = (byte) i11;
        bArr[i12 + 1] = (byte) (i11 >>> 8);
        bArr[i12 + 2] = (byte) (i11 >>> 16);
        bArr[i12 + 3] = (byte) (i11 >>> 24);
    }

    @Override // org.bouncycastle.crypto.g
    public String b() {
        return "MD5";
    }

    @Override // org.bouncycastle.util.e
    public org.bouncycastle.util.e copy() {
        return new d(this);
    }

    @Override // org.bouncycastle.crypto.g
    public int doFinal(byte[] bArr, int i11) {
        m();
        w(this.f82943d, bArr, i11);
        w(this.f82944e, bArr, i11 + 4);
        w(this.f82945f, bArr, i11 + 8);
        w(this.f82946g, bArr, i11 + 12);
        reset();
        return 16;
    }

    @Override // org.bouncycastle.crypto.g
    public int g() {
        return 16;
    }

    @Override // org.bouncycastle.util.e
    public void k(org.bouncycastle.util.e eVar) {
        u((d) eVar);
    }

    @Override // mi0.a
    protected void n() {
        int i11 = this.f82943d;
        int i12 = this.f82944e;
        int i13 = this.f82945f;
        int i14 = this.f82946g;
        int iV = v(((i11 + q(i12, i13, i14)) + this.f82947h[0]) - 680876936, 7) + i12;
        int iV2 = v(((i14 + q(iV, i12, i13)) + this.f82947h[1]) - 389564586, 12) + iV;
        int iV3 = v(i13 + q(iV2, iV, i12) + this.f82947h[2] + 606105819, 17) + iV2;
        int iV4 = v(((i12 + q(iV3, iV2, iV)) + this.f82947h[3]) - 1044525330, 22) + iV3;
        int iV5 = v(((iV + q(iV4, iV3, iV2)) + this.f82947h[4]) - 176418897, 7) + iV4;
        int iV6 = v(iV2 + q(iV5, iV4, iV3) + this.f82947h[5] + 1200080426, 12) + iV5;
        int iV7 = v(((iV3 + q(iV6, iV5, iV4)) + this.f82947h[6]) - 1473231341, 17) + iV6;
        int iV8 = v(((iV4 + q(iV7, iV6, iV5)) + this.f82947h[7]) - 45705983, 22) + iV7;
        int iV9 = v(iV5 + q(iV8, iV7, iV6) + this.f82947h[8] + 1770035416, 7) + iV8;
        int iV10 = v(((iV6 + q(iV9, iV8, iV7)) + this.f82947h[9]) - 1958414417, 12) + iV9;
        int iV11 = v(((iV7 + q(iV10, iV9, iV8)) + this.f82947h[10]) - 42063, 17) + iV10;
        int iV12 = v(((iV8 + q(iV11, iV10, iV9)) + this.f82947h[11]) - 1990404162, 22) + iV11;
        int iV13 = v(iV9 + q(iV12, iV11, iV10) + this.f82947h[12] + 1804603682, 7) + iV12;
        int iV14 = v(((iV10 + q(iV13, iV12, iV11)) + this.f82947h[13]) - 40341101, 12) + iV13;
        int iV15 = v(((iV11 + q(iV14, iV13, iV12)) + this.f82947h[14]) - 1502002290, 17) + iV14;
        int iV16 = v(iV12 + q(iV15, iV14, iV13) + this.f82947h[15] + 1236535329, 22) + iV15;
        int iV17 = v(((iV13 + r(iV16, iV15, iV14)) + this.f82947h[1]) - 165796510, 5) + iV16;
        int iV18 = v(((iV14 + r(iV17, iV16, iV15)) + this.f82947h[6]) - 1069501632, 9) + iV17;
        int iV19 = v(iV15 + r(iV18, iV17, iV16) + this.f82947h[11] + 643717713, 14) + iV18;
        int iV20 = v(((iV16 + r(iV19, iV18, iV17)) + this.f82947h[0]) - 373897302, 20) + iV19;
        int iV21 = v(((iV17 + r(iV20, iV19, iV18)) + this.f82947h[5]) - 701558691, 5) + iV20;
        int iV22 = v(iV18 + r(iV21, iV20, iV19) + this.f82947h[10] + 38016083, 9) + iV21;
        int iV23 = v(((iV19 + r(iV22, iV21, iV20)) + this.f82947h[15]) - 660478335, 14) + iV22;
        int iV24 = v(((iV20 + r(iV23, iV22, iV21)) + this.f82947h[4]) - 405537848, 20) + iV23;
        int iV25 = v(iV21 + r(iV24, iV23, iV22) + this.f82947h[9] + 568446438, 5) + iV24;
        int iV26 = v(((iV22 + r(iV25, iV24, iV23)) + this.f82947h[14]) - 1019803690, 9) + iV25;
        int iV27 = v(((iV23 + r(iV26, iV25, iV24)) + this.f82947h[3]) - 187363961, 14) + iV26;
        int iV28 = v(iV24 + r(iV27, iV26, iV25) + this.f82947h[8] + 1163531501, 20) + iV27;
        int iV29 = v(((iV25 + r(iV28, iV27, iV26)) + this.f82947h[13]) - 1444681467, 5) + iV28;
        int iV30 = v(((iV26 + r(iV29, iV28, iV27)) + this.f82947h[2]) - 51403784, 9) + iV29;
        int iV31 = v(iV27 + r(iV30, iV29, iV28) + this.f82947h[7] + 1735328473, 14) + iV30;
        int iV32 = v(((iV28 + r(iV31, iV30, iV29)) + this.f82947h[12]) - 1926607734, 20) + iV31;
        int iV33 = v(((iV29 + s(iV32, iV31, iV30)) + this.f82947h[5]) - 378558, 4) + iV32;
        int iV34 = v(((iV30 + s(iV33, iV32, iV31)) + this.f82947h[8]) - 2022574463, 11) + iV33;
        int iV35 = v(iV31 + s(iV34, iV33, iV32) + this.f82947h[11] + 1839030562, 16) + iV34;
        int iV36 = v(((iV32 + s(iV35, iV34, iV33)) + this.f82947h[14]) - 35309556, 23) + iV35;
        int iV37 = v(((iV33 + s(iV36, iV35, iV34)) + this.f82947h[1]) - 1530992060, 4) + iV36;
        int iV38 = v(iV34 + s(iV37, iV36, iV35) + this.f82947h[4] + 1272893353, 11) + iV37;
        int iV39 = v(((iV35 + s(iV38, iV37, iV36)) + this.f82947h[7]) - 155497632, 16) + iV38;
        int iV40 = v(((iV36 + s(iV39, iV38, iV37)) + this.f82947h[10]) - 1094730640, 23) + iV39;
        int iV41 = v(iV37 + s(iV40, iV39, iV38) + this.f82947h[13] + 681279174, 4) + iV40;
        int iV42 = v(((iV38 + s(iV41, iV40, iV39)) + this.f82947h[0]) - 358537222, 11) + iV41;
        int iV43 = v(((iV39 + s(iV42, iV41, iV40)) + this.f82947h[3]) - 722521979, 16) + iV42;
        int iV44 = v(iV40 + s(iV43, iV42, iV41) + this.f82947h[6] + 76029189, 23) + iV43;
        int iV45 = v(((iV41 + s(iV44, iV43, iV42)) + this.f82947h[9]) - 640364487, 4) + iV44;
        int iV46 = v(((iV42 + s(iV45, iV44, iV43)) + this.f82947h[12]) - 421815835, 11) + iV45;
        int iV47 = v(iV43 + s(iV46, iV45, iV44) + this.f82947h[15] + 530742520, 16) + iV46;
        int iV48 = v(((iV44 + s(iV47, iV46, iV45)) + this.f82947h[2]) - 995338651, 23) + iV47;
        int iV49 = v(((iV45 + t(iV48, iV47, iV46)) + this.f82947h[0]) - 198630844, 6) + iV48;
        int iV50 = v(iV46 + t(iV49, iV48, iV47) + this.f82947h[7] + 1126891415, 10) + iV49;
        int iV51 = v(((iV47 + t(iV50, iV49, iV48)) + this.f82947h[14]) - 1416354905, 15) + iV50;
        int iV52 = v(((iV48 + t(iV51, iV50, iV49)) + this.f82947h[5]) - 57434055, 21) + iV51;
        int iV53 = v(iV49 + t(iV52, iV51, iV50) + this.f82947h[12] + 1700485571, 6) + iV52;
        int iV54 = v(((iV50 + t(iV53, iV52, iV51)) + this.f82947h[3]) - 1894986606, 10) + iV53;
        int iV55 = v(((iV51 + t(iV54, iV53, iV52)) + this.f82947h[10]) - 1051523, 15) + iV54;
        int iV56 = v(((iV52 + t(iV55, iV54, iV53)) + this.f82947h[1]) - 2054922799, 21) + iV55;
        int iV57 = v(iV53 + t(iV56, iV55, iV54) + this.f82947h[8] + 1873313359, 6) + iV56;
        int iV58 = v(((iV54 + t(iV57, iV56, iV55)) + this.f82947h[15]) - 30611744, 10) + iV57;
        int iV59 = v(((iV55 + t(iV58, iV57, iV56)) + this.f82947h[6]) - 1560198380, 15) + iV58;
        int iV60 = v(iV56 + t(iV59, iV58, iV57) + this.f82947h[13] + 1309151649, 21) + iV59;
        int iV61 = v(((iV57 + t(iV60, iV59, iV58)) + this.f82947h[4]) - 145523070, 6) + iV60;
        int iV62 = v(((iV58 + t(iV61, iV60, iV59)) + this.f82947h[11]) - 1120210379, 10) + iV61;
        int iV63 = v(iV59 + t(iV62, iV61, iV60) + this.f82947h[2] + 718787259, 15) + iV62;
        int iV64 = v(((iV60 + t(iV63, iV62, iV61)) + this.f82947h[9]) - 343485551, 21) + iV63;
        this.f82943d += iV61;
        this.f82944e += iV64;
        this.f82945f += iV63;
        this.f82946g += iV62;
        this.f82948i = 0;
        int i15 = 0;
        while (true) {
            int[] iArr = this.f82947h;
            if (i15 == iArr.length) {
                return;
            }
            iArr[i15] = 0;
            i15++;
        }
    }

    @Override // mi0.a
    protected void o(long j11) {
        if (this.f82948i > 14) {
            n();
        }
        int[] iArr = this.f82947h;
        iArr[14] = (int) ((-1) & j11);
        iArr[15] = (int) (j11 >>> 32);
    }

    @Override // mi0.a
    protected void p(byte[] bArr, int i11) {
        int[] iArr = this.f82947h;
        int i12 = this.f82948i;
        int i13 = i12 + 1;
        this.f82948i = i13;
        iArr[i12] = ((bArr[i11 + 3] & 255) << 24) | (bArr[i11] & 255) | ((bArr[i11 + 1] & 255) << 8) | ((bArr[i11 + 2] & 255) << 16);
        if (i13 == 16) {
            n();
        }
    }

    @Override // mi0.a, org.bouncycastle.crypto.g
    public void reset() {
        super.reset();
        this.f82943d = 1732584193;
        this.f82944e = -271733879;
        this.f82945f = -1732584194;
        this.f82946g = 271733878;
        this.f82948i = 0;
        int i11 = 0;
        while (true) {
            int[] iArr = this.f82947h;
            if (i11 == iArr.length) {
                return;
            }
            iArr[i11] = 0;
            i11++;
        }
    }

    public d(d dVar) {
        super(dVar);
        this.f82947h = new int[16];
        u(dVar);
    }
}
