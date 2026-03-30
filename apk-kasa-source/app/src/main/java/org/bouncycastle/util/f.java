package org.bouncycastle.util;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;

/* JADX INFO: loaded from: classes8.dex */
public abstract class f {
    public static int a(byte[] bArr, int i11) {
        int i12 = bArr[i11] << BinaryMemcacheOpcodes.FLUSHQ;
        int i13 = i11 + 1;
        int i14 = i12 | ((bArr[i13] & 255) << 16);
        int i15 = i13 + 1;
        return (bArr[i15 + 1] & 255) | i14 | ((bArr[i15] & 255) << 8);
    }

    public static long b(byte[] bArr, int i11) {
        int iA = a(bArr, i11);
        return (((long) a(bArr, i11 + 4)) & 4294967295L) | ((((long) iA) & 4294967295L) << 32);
    }

    public static void c(byte[] bArr, int i11, long[] jArr) {
        for (int i12 = 0; i12 < jArr.length; i12++) {
            jArr[i12] = b(bArr, i11);
            i11 += 8;
        }
    }

    public static void d(int i11, byte[] bArr, int i12) {
        bArr[i12] = (byte) (i11 >>> 24);
        int i13 = i12 + 1;
        bArr[i13] = (byte) (i11 >>> 16);
        int i14 = i13 + 1;
        bArr[i14] = (byte) (i11 >>> 8);
        bArr[i14 + 1] = (byte) i11;
    }

    public static void e(int i11, byte[] bArr, int i12) {
        bArr[i12] = (byte) i11;
        int i13 = i12 + 1;
        bArr[i13] = (byte) (i11 >>> 8);
        int i14 = i13 + 1;
        bArr[i14] = (byte) (i11 >>> 16);
        bArr[i14 + 1] = (byte) (i11 >>> 24);
    }

    public static void f(int[] iArr, byte[] bArr, int i11) {
        for (int i12 : iArr) {
            e(i12, bArr, i11);
            i11 += 4;
        }
    }

    public static int g(byte[] bArr, int i11) {
        int i12 = bArr[i11] & 255;
        int i13 = i11 + 1;
        int i14 = i12 | ((bArr[i13] & 255) << 8);
        int i15 = i13 + 1;
        return (bArr[i15 + 1] << BinaryMemcacheOpcodes.FLUSHQ) | i14 | ((bArr[i15] & 255) << 16);
    }

    public static void h(byte[] bArr, int i11, int[] iArr, int i12, int i13) {
        for (int i14 = 0; i14 < i13; i14++) {
            iArr[i12 + i14] = g(bArr, i11);
            i11 += 4;
        }
    }

    public static int[] i(byte[] bArr, int i11, int i12) {
        int[] iArr = new int[i12];
        for (int i13 = 0; i13 < i12; i13++) {
            iArr[i13] = g(bArr, i11);
            i11 += 4;
        }
        return iArr;
    }

    public static long j(byte[] bArr, int i11) {
        return ((((long) g(bArr, i11 + 4)) & 4294967295L) << 32) | (((long) g(bArr, i11)) & 4294967295L);
    }

    public static short k(byte[] bArr, int i11) {
        return (short) (((bArr[i11 + 1] & 255) << 8) | (bArr[i11] & 255));
    }

    public static void l(long j11, byte[] bArr, int i11) {
        d((int) (j11 >>> 32), bArr, i11);
        d((int) (j11 & 4294967295L), bArr, i11 + 4);
    }

    public static void m(long[] jArr, byte[] bArr, int i11) {
        for (long j11 : jArr) {
            l(j11, bArr, i11);
            i11 += 8;
        }
    }

    public static byte[] n(long j11) {
        byte[] bArr = new byte[8];
        l(j11, bArr, 0);
        return bArr;
    }

    public static void o(long j11, byte[] bArr, int i11) {
        e((int) (4294967295L & j11), bArr, i11);
        e((int) (j11 >>> 32), bArr, i11 + 4);
    }

    public static void p(long[] jArr, int i11, int i12, byte[] bArr, int i13) {
        for (int i14 = 0; i14 < i12; i14++) {
            o(jArr[i11 + i14], bArr, i13);
            i13 += 8;
        }
    }

    public static byte[] q(long j11) {
        byte[] bArr = new byte[8];
        o(j11, bArr, 0);
        return bArr;
    }

    public static void r(short s11, byte[] bArr, int i11) {
        bArr[i11] = (byte) s11;
        bArr[i11 + 1] = (byte) (s11 >>> 8);
    }
}
