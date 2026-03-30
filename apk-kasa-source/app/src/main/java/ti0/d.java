package ti0;

import org.bouncycastle.util.f;

/* JADX INFO: loaded from: classes8.dex */
public abstract class d {
    public static void a(long[] jArr, byte[] bArr) {
        f.m(jArr, bArr, 0);
    }

    public static void b(byte[] bArr, long[] jArr) {
        f.c(bArr, 0, jArr);
    }

    public static long[] c(byte[] bArr) {
        long[] jArr = new long[2];
        f.c(bArr, 0, jArr);
        return jArr;
    }

    public static void d(long[] jArr, long[] jArr2) {
        long j11 = jArr[0];
        long j12 = jArr[1];
        long j13 = j11 >> 63;
        jArr2[0] = ((j11 ^ ((-2233785415175766016L) & j13)) << 1) | (j12 >>> 63);
        jArr2[1] = (j12 << 1) | (-j13);
    }

    public static void e(byte[] bArr, byte[] bArr2) {
        long[] jArrC = c(bArr);
        f(jArrC, c(bArr2));
        a(jArrC, bArr);
    }

    public static void f(long[] jArr, long[] jArr2) {
        long j11 = jArr[0];
        long j12 = jArr[1];
        long j13 = jArr2[0];
        long j14 = jArr2[1];
        long j15 = 0;
        long j16 = 0;
        long j17 = 0;
        for (int i11 = 0; i11 < 64; i11++) {
            long j18 = j11 >> 63;
            j11 <<= 1;
            j15 ^= j13 & j18;
            long j19 = j17 ^ (j14 & j18);
            long j21 = j12 >> 63;
            j12 <<= 1;
            j17 = j19 ^ (j13 & j21);
            j16 ^= j14 & j21;
            long j22 = (j14 << 63) >> 8;
            j14 = (j14 >>> 1) | (j13 << 63);
            j13 = (j13 >>> 1) ^ (j22 & (-2233785415175766016L));
        }
        jArr[0] = ((((j16 >>> 1) ^ j16) ^ (j16 >>> 2)) ^ (j16 >>> 7)) ^ j15;
        jArr[1] = (((j16 << 63) ^ (j16 << 62)) ^ (j16 << 57)) ^ j17;
    }

    public static void g(long[] jArr, long[] jArr2) {
        long j11 = jArr[0];
        long j12 = jArr[1];
        long j13 = j12 << 57;
        jArr2[0] = (j13 >>> 7) ^ ((((j11 >>> 7) ^ j13) ^ (j13 >>> 1)) ^ (j13 >>> 2));
        jArr2[1] = (j11 << 57) | (j12 >>> 7);
    }

    public static long[] h() {
        return new long[]{Long.MIN_VALUE, 0};
    }

    public static void i(long[] jArr, long[] jArr2) {
        long[] jArr3 = new long[4];
        pj0.a.d(jArr[0], jArr3, 0);
        pj0.a.d(jArr[1], jArr3, 2);
        long j11 = jArr3[0];
        long j12 = jArr3[1];
        long j13 = jArr3[2];
        long j14 = jArr3[3];
        long j15 = j13 ^ ((j14 << 57) ^ ((j14 << 63) ^ (j14 << 62)));
        jArr2[0] = j11 ^ ((((j15 >>> 1) ^ j15) ^ (j15 >>> 2)) ^ (j15 >>> 7));
        jArr2[1] = (j12 ^ ((((j14 >>> 1) ^ j14) ^ (j14 >>> 2)) ^ (j14 >>> 7))) ^ ((j15 << 57) ^ ((j15 << 63) ^ (j15 << 62)));
    }

    public static void j(byte[] bArr, int i11, byte[] bArr2, int i12, int i13) {
        while (true) {
            i13--;
            if (i13 < 0) {
                return;
            }
            int i14 = i11 + i13;
            bArr[i14] = (byte) (bArr[i14] ^ bArr2[i12 + i13]);
        }
    }

    public static void k(byte[] bArr, int i11, byte[] bArr2, int i12, byte[] bArr3, int i13) {
        int i14 = 0;
        do {
            bArr3[i13 + i14] = (byte) (bArr[i11 + i14] ^ bArr2[i12 + i14]);
            int i15 = i14 + 1;
            bArr3[i13 + i15] = (byte) (bArr[i11 + i15] ^ bArr2[i12 + i15]);
            int i16 = i15 + 1;
            bArr3[i13 + i16] = (byte) (bArr[i11 + i16] ^ bArr2[i12 + i16]);
            int i17 = i16 + 1;
            bArr3[i13 + i17] = (byte) (bArr[i11 + i17] ^ bArr2[i12 + i17]);
            i14 = i17 + 1;
        } while (i14 < 16);
    }

    public static void l(byte[] bArr, byte[] bArr2) {
        int i11 = 0;
        do {
            bArr[i11] = (byte) (bArr[i11] ^ bArr2[i11]);
            int i12 = i11 + 1;
            bArr[i12] = (byte) (bArr[i12] ^ bArr2[i12]);
            int i13 = i12 + 1;
            bArr[i13] = (byte) (bArr[i13] ^ bArr2[i13]);
            int i14 = i13 + 1;
            bArr[i14] = (byte) (bArr[i14] ^ bArr2[i14]);
            i11 = i14 + 1;
        } while (i11 < 16);
    }

    public static void m(byte[] bArr, byte[] bArr2, int i11) {
        int i12 = 0;
        do {
            bArr[i12] = (byte) (bArr[i12] ^ bArr2[i11 + i12]);
            int i13 = i12 + 1;
            bArr[i13] = (byte) (bArr[i13] ^ bArr2[i11 + i13]);
            int i14 = i13 + 1;
            bArr[i14] = (byte) (bArr[i14] ^ bArr2[i11 + i14]);
            int i15 = i14 + 1;
            bArr[i15] = (byte) (bArr[i15] ^ bArr2[i11 + i15]);
            i12 = i15 + 1;
        } while (i12 < 16);
    }

    public static void n(byte[] bArr, byte[] bArr2, int i11, int i12) {
        while (true) {
            i12--;
            if (i12 < 0) {
                return;
            } else {
                bArr[i12] = (byte) (bArr[i12] ^ bArr2[i11 + i12]);
            }
        }
    }

    public static void o(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr2[1] ^ jArr[1];
    }
}
