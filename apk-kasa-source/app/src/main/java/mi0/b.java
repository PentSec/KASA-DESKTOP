package mi0;

import androidx.databinding.library.baseAdapters.BR;

/* JADX INFO: loaded from: classes8.dex */
public class b implements org.bouncycastle.crypto.h {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static long[] f82921g = {1, 32898, -9223372036854742902L, -9223372034707259392L, 32907, 2147483649L, -9223372034707259263L, -9223372036854743031L, 138, 136, 2147516425L, 2147483658L, 2147516555L, -9223372036854775669L, -9223372036854742903L, -9223372036854743037L, -9223372036854743038L, -9223372036854775680L, 32778, -9223372034707292150L, -9223372034707259263L, -9223372036854742912L, 2147483649L, -9223372034707259384L};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected long[] f82922a = new long[25];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected byte[] f82923b = new byte[BR.speedTagValue];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected int f82924c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected int f82925d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f82926e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected boolean f82927f;

    public b(int i11) {
        p(i11);
    }

    private void k(byte[] bArr, int i11) {
        int i12 = this.f82924c >> 6;
        for (int i13 = 0; i13 < i12; i13++) {
            long[] jArr = this.f82922a;
            jArr[i13] = jArr[i13] ^ org.bouncycastle.util.f.j(bArr, i11);
            i11 += 8;
        }
        m();
    }

    private void l() {
        org.bouncycastle.util.f.p(this.f82922a, 0, this.f82924c >> 6, this.f82923b, 0);
    }

    private void m() {
        long[] jArr = this.f82922a;
        int i11 = 0;
        long j11 = jArr[0];
        char c11 = 1;
        long j12 = jArr[1];
        long j13 = jArr[2];
        char c12 = 3;
        long j14 = jArr[3];
        long j15 = jArr[4];
        long j16 = jArr[5];
        long j17 = jArr[6];
        long j18 = jArr[7];
        long j19 = jArr[8];
        long j21 = jArr[9];
        long j22 = jArr[10];
        long j23 = jArr[11];
        long j24 = jArr[12];
        long j25 = jArr[13];
        long j26 = jArr[14];
        long j27 = jArr[15];
        long j28 = jArr[16];
        long j29 = jArr[17];
        long j31 = jArr[18];
        long j32 = jArr[19];
        long j33 = jArr[20];
        long j34 = jArr[21];
        long j35 = jArr[22];
        long j36 = jArr[23];
        int i12 = 24;
        long j37 = jArr[24];
        while (i11 < i12) {
            long j38 = (((j11 ^ j16) ^ j22) ^ j27) ^ j33;
            long j39 = (((j12 ^ j17) ^ j23) ^ j28) ^ j34;
            long j41 = (((j13 ^ j18) ^ j24) ^ j29) ^ j35;
            long j42 = (((j14 ^ j19) ^ j25) ^ j31) ^ j36;
            long j43 = (((j15 ^ j21) ^ j26) ^ j32) ^ j37;
            long j44 = ((j39 << c11) | (j39 >>> (-1))) ^ j43;
            long j45 = ((j41 << c11) | (j41 >>> (-1))) ^ j38;
            long j46 = ((j42 << c11) | (j42 >>> (-1))) ^ j39;
            long j47 = ((j43 << c11) | (j43 >>> (-1))) ^ j41;
            long j48 = ((j38 << c11) | (j38 >>> (-1))) ^ j42;
            long j49 = j11 ^ j44;
            long j51 = j16 ^ j44;
            long j52 = j22 ^ j44;
            long j53 = j27 ^ j44;
            long j54 = j33 ^ j44;
            long j55 = j12 ^ j45;
            long j56 = j17 ^ j45;
            long j57 = j23 ^ j45;
            long j58 = j28 ^ j45;
            long j59 = j34 ^ j45;
            long j61 = j13 ^ j46;
            long j62 = j18 ^ j46;
            long j63 = j24 ^ j46;
            long j64 = j29 ^ j46;
            long j65 = j35 ^ j46;
            long j66 = j14 ^ j47;
            long j67 = j19 ^ j47;
            long j68 = j25 ^ j47;
            long j69 = j31 ^ j47;
            long j71 = j36 ^ j47;
            long j72 = j15 ^ j48;
            long j73 = j21 ^ j48;
            long j74 = j26 ^ j48;
            long j75 = j32 ^ j48;
            long j76 = j37 ^ j48;
            long j77 = (j55 << c11) | (j55 >>> 63);
            long j78 = (j56 << 44) | (j56 >>> 20);
            long j79 = (j73 << 20) | (j73 >>> 44);
            long j81 = (j65 << 61) | (j65 >>> c12);
            long j82 = (j74 << 39) | (j74 >>> 25);
            long j83 = (j54 << 18) | (j54 >>> 46);
            long j84 = (j61 << 62) | (j61 >>> 2);
            long j85 = (j63 << 43) | (j63 >>> 21);
            long j86 = (j68 << 25) | (j68 >>> 39);
            long j87 = (j75 << 8) | (j75 >>> 56);
            long j88 = (j71 << 56) | (j71 >>> 8);
            long j89 = (j53 << 41) | (j53 >>> 23);
            long j91 = (j72 << 27) | (j72 >>> 37);
            long j92 = (j76 << 14) | (j76 >>> 50);
            long j93 = (j59 << 2) | (j59 >>> 62);
            long j94 = (j67 << 55) | (j67 >>> 9);
            long j95 = (j58 << 45) | (j58 >>> 19);
            long j96 = (j51 << 36) | (j51 >>> 28);
            long j97 = (j66 << 28) | (j66 >>> 36);
            long j98 = (j69 << 21) | (j69 >>> 43);
            long j99 = (j64 << 15) | (j64 >>> 49);
            long j100 = (j57 << 10) | (j57 >>> 54);
            long j101 = (j62 << 6) | (j62 >>> 58);
            long j102 = (j52 << 3) | (j52 >>> 61);
            long j103 = ((~j78) & j85) ^ j49;
            long j104 = ((~j85) & j98) ^ j78;
            j13 = j85 ^ ((~j98) & j92);
            j14 = j98 ^ ((~j92) & j49);
            long j105 = j92 ^ ((~j49) & j78);
            long j106 = j97 ^ ((~j79) & j102);
            long j107 = ((~j102) & j95) ^ j79;
            long j108 = ((~j95) & j81) ^ j102;
            long j109 = j95 ^ ((~j81) & j97);
            long j110 = ((~j97) & j79) ^ j81;
            j22 = j77 ^ ((~j101) & j86);
            long j111 = ((~j86) & j87) ^ j101;
            long j112 = ((~j87) & j83) ^ j86;
            long j113 = j87 ^ ((~j83) & j77);
            long j114 = ((~j77) & j101) ^ j83;
            long j115 = j91 ^ ((~j96) & j100);
            long j116 = ((~j100) & j99) ^ j96;
            long j117 = j100 ^ ((~j99) & j88);
            long j118 = ((~j88) & j91) ^ j99;
            long j119 = ((~j91) & j96) ^ j88;
            long j120 = j84 ^ ((~j94) & j82);
            long j121 = ((~j82) & j89) ^ j94;
            j33 = j120;
            long j122 = j82 ^ ((~j89) & j93);
            long j123 = ((~j93) & j84) ^ j89;
            long j124 = ((~j84) & j94) ^ j93;
            long j125 = j103 ^ f82921g[i11];
            i11++;
            j17 = j107;
            j24 = j112;
            j23 = j111;
            j25 = j113;
            j34 = j121;
            c12 = 3;
            j36 = j123;
            j35 = j122;
            j21 = j110;
            jArr = jArr;
            j32 = j119;
            j26 = j114;
            j18 = j108;
            j19 = j109;
            j29 = j117;
            j27 = j115;
            j15 = j105;
            j16 = j106;
            i12 = 24;
            j31 = j118;
            j28 = j116;
            c11 = 1;
            j12 = j104;
            j37 = j124;
            j11 = j125;
        }
        long[] jArr2 = jArr;
        jArr2[0] = j11;
        jArr2[1] = j12;
        jArr2[2] = j13;
        jArr2[3] = j14;
        jArr2[4] = j15;
        jArr2[5] = j16;
        jArr2[6] = j17;
        jArr2[7] = j18;
        jArr2[8] = j19;
        jArr2[9] = j21;
        jArr2[10] = j22;
        jArr2[11] = j23;
        jArr2[12] = j24;
        jArr2[13] = j25;
        jArr2[14] = j26;
        jArr2[15] = j27;
        jArr2[16] = j28;
        jArr2[17] = j29;
        jArr2[18] = j31;
        jArr2[19] = j32;
        jArr2[20] = j33;
        jArr2[21] = j34;
        jArr2[22] = j35;
        jArr2[23] = j36;
        jArr2[24] = j37;
    }

    private void p(int i11) {
        if (i11 != 128 && i11 != 224 && i11 != 256 && i11 != 288 && i11 != 384 && i11 != 512) {
            throw new IllegalArgumentException("bitLength must be one of 128, 224, 256, 288, 384, or 512.");
        }
        q(1600 - (i11 << 1));
    }

    private void q(int i11) {
        if (i11 <= 0 || i11 >= 1600 || i11 % 64 != 0) {
            throw new IllegalStateException("invalid rate value");
        }
        this.f82924c = i11;
        int i12 = 0;
        while (true) {
            long[] jArr = this.f82922a;
            if (i12 >= jArr.length) {
                org.bouncycastle.util.a.u(this.f82923b, (byte) 0);
                this.f82925d = 0;
                this.f82927f = false;
                this.f82926e = (1600 - i11) / 2;
                return;
            }
            jArr[i12] = 0;
            i12++;
        }
    }

    private void r() {
        byte[] bArr = this.f82923b;
        int i11 = this.f82925d;
        int i12 = i11 >> 3;
        bArr[i12] = (byte) (bArr[i12] | ((byte) (1 << (i11 & 7))));
        int i13 = i11 + 1;
        this.f82925d = i13;
        if (i13 == this.f82924c) {
            k(bArr, 0);
            this.f82925d = 0;
        }
        int i14 = this.f82925d;
        int i15 = i14 >> 6;
        int i16 = i14 & 63;
        int i17 = 0;
        for (int i18 = 0; i18 < i15; i18++) {
            long[] jArr = this.f82922a;
            jArr[i18] = jArr[i18] ^ org.bouncycastle.util.f.j(this.f82923b, i17);
            i17 += 8;
        }
        if (i16 > 0) {
            long j11 = (1 << i16) - 1;
            long[] jArr2 = this.f82922a;
            jArr2[i15] = jArr2[i15] ^ (org.bouncycastle.util.f.j(this.f82923b, i17) & j11);
        }
        long[] jArr3 = this.f82922a;
        int i19 = (this.f82924c - 1) >> 6;
        jArr3[i19] = jArr3[i19] ^ Long.MIN_VALUE;
        m();
        l();
        this.f82925d = this.f82924c;
        this.f82927f = true;
    }

    @Override // org.bouncycastle.crypto.g
    public void c(byte b11) {
        n(new byte[]{b11}, 0, 1);
    }

    @Override // org.bouncycastle.crypto.g
    public int g() {
        return this.f82926e / 8;
    }

    @Override // org.bouncycastle.crypto.h
    public int i() {
        return this.f82924c / 8;
    }

    protected void n(byte[] bArr, int i11, int i12) {
        int i13;
        int i14 = this.f82925d;
        if (i14 % 8 != 0) {
            throw new IllegalStateException("attempt to absorb with odd length queue");
        }
        if (this.f82927f) {
            throw new IllegalStateException("attempt to absorb while squeezing");
        }
        int i15 = i14 >> 3;
        int i16 = this.f82924c >> 3;
        int i17 = 0;
        while (i17 < i12) {
            if (i15 != 0 || i17 > (i13 = i12 - i16)) {
                int iMin = Math.min(i16 - i15, i12 - i17);
                System.arraycopy(bArr, i11 + i17, this.f82923b, i15, iMin);
                i15 += iMin;
                i17 += iMin;
                if (i15 == i16) {
                    k(this.f82923b, 0);
                    i15 = 0;
                }
            } else {
                do {
                    k(bArr, i11 + i17);
                    i17 += i16;
                } while (i17 <= i13);
            }
        }
        this.f82925d = i15 << 3;
    }

    protected void o(int i11, int i12) {
        if (i12 < 1 || i12 > 7) {
            throw new IllegalArgumentException("'bits' must be in the range 1 to 7");
        }
        int i13 = this.f82925d;
        if (i13 % 8 != 0) {
            throw new IllegalStateException("attempt to absorb with odd length queue");
        }
        if (this.f82927f) {
            throw new IllegalStateException("attempt to absorb while squeezing");
        }
        this.f82923b[i13 >> 3] = (byte) (i11 & ((1 << i12) - 1));
        this.f82925d = i13 + i12;
    }

    @Override // org.bouncycastle.crypto.g
    public void reset() {
        p(this.f82926e);
    }

    protected void s(byte[] bArr, int i11, long j11) {
        if (!this.f82927f) {
            r();
        }
        long j12 = 0;
        if (j11 % 8 != 0) {
            throw new IllegalStateException("outputLength not a multiple of 8");
        }
        while (j12 < j11) {
            if (this.f82925d == 0) {
                m();
                l();
                this.f82925d = this.f82924c;
            }
            int iMin = (int) Math.min(this.f82925d, j11 - j12);
            System.arraycopy(this.f82923b, (this.f82924c - this.f82925d) / 8, bArr, ((int) (j12 / 8)) + i11, iMin / 8);
            this.f82925d -= iMin;
            j12 += (long) iMin;
        }
    }

    @Override // org.bouncycastle.crypto.g
    public void update(byte[] bArr, int i11, int i12) {
        n(bArr, i11, i12);
    }
}
