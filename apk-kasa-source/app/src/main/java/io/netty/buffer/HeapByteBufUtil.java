package io.netty.buffer;

/* JADX INFO: loaded from: classes7.dex */
final class HeapByteBufUtil {
    private HeapByteBufUtil() {
    }

    static byte getByte(byte[] bArr, int i11) {
        return bArr[i11];
    }

    static int getInt(byte[] bArr, int i11) {
        return (bArr[i11 + 3] & 255) | ((bArr[i11] & 255) << 24) | ((bArr[i11 + 1] & 255) << 16) | ((bArr[i11 + 2] & 255) << 8);
    }

    static int getIntLE(byte[] bArr, int i11) {
        return ((bArr[i11 + 3] & 255) << 24) | (bArr[i11] & 255) | ((bArr[i11 + 1] & 255) << 8) | ((bArr[i11 + 2] & 255) << 16);
    }

    static long getLong(byte[] bArr, int i11) {
        return (((long) bArr[i11 + 7]) & 255) | ((((long) bArr[i11]) & 255) << 56) | ((((long) bArr[i11 + 1]) & 255) << 48) | ((((long) bArr[i11 + 2]) & 255) << 40) | ((((long) bArr[i11 + 3]) & 255) << 32) | ((((long) bArr[i11 + 4]) & 255) << 24) | ((((long) bArr[i11 + 5]) & 255) << 16) | ((((long) bArr[i11 + 6]) & 255) << 8);
    }

    static long getLongLE(byte[] bArr, int i11) {
        return ((((long) bArr[i11 + 7]) & 255) << 56) | (((long) bArr[i11]) & 255) | ((((long) bArr[i11 + 1]) & 255) << 8) | ((((long) bArr[i11 + 2]) & 255) << 16) | ((((long) bArr[i11 + 3]) & 255) << 24) | ((((long) bArr[i11 + 4]) & 255) << 32) | ((((long) bArr[i11 + 5]) & 255) << 40) | ((((long) bArr[i11 + 6]) & 255) << 48);
    }

    static short getShort(byte[] bArr, int i11) {
        return (short) ((bArr[i11 + 1] & 255) | (bArr[i11] << 8));
    }

    static short getShortLE(byte[] bArr, int i11) {
        return (short) ((bArr[i11 + 1] << 8) | (bArr[i11] & 255));
    }

    static int getUnsignedMedium(byte[] bArr, int i11) {
        return (bArr[i11 + 2] & 255) | ((bArr[i11] & 255) << 16) | ((bArr[i11 + 1] & 255) << 8);
    }

    static int getUnsignedMediumLE(byte[] bArr, int i11) {
        return ((bArr[i11 + 2] & 255) << 16) | (bArr[i11] & 255) | ((bArr[i11 + 1] & 255) << 8);
    }

    static void setByte(byte[] bArr, int i11, int i12) {
        bArr[i11] = (byte) i12;
    }

    static void setInt(byte[] bArr, int i11, int i12) {
        bArr[i11] = (byte) (i12 >>> 24);
        bArr[i11 + 1] = (byte) (i12 >>> 16);
        bArr[i11 + 2] = (byte) (i12 >>> 8);
        bArr[i11 + 3] = (byte) i12;
    }

    static void setIntLE(byte[] bArr, int i11, int i12) {
        bArr[i11] = (byte) i12;
        bArr[i11 + 1] = (byte) (i12 >>> 8);
        bArr[i11 + 2] = (byte) (i12 >>> 16);
        bArr[i11 + 3] = (byte) (i12 >>> 24);
    }

    static void setLong(byte[] bArr, int i11, long j11) {
        bArr[i11] = (byte) (j11 >>> 56);
        bArr[i11 + 1] = (byte) (j11 >>> 48);
        bArr[i11 + 2] = (byte) (j11 >>> 40);
        bArr[i11 + 3] = (byte) (j11 >>> 32);
        bArr[i11 + 4] = (byte) (j11 >>> 24);
        bArr[i11 + 5] = (byte) (j11 >>> 16);
        bArr[i11 + 6] = (byte) (j11 >>> 8);
        bArr[i11 + 7] = (byte) j11;
    }

    static void setLongLE(byte[] bArr, int i11, long j11) {
        bArr[i11] = (byte) j11;
        bArr[i11 + 1] = (byte) (j11 >>> 8);
        bArr[i11 + 2] = (byte) (j11 >>> 16);
        bArr[i11 + 3] = (byte) (j11 >>> 24);
        bArr[i11 + 4] = (byte) (j11 >>> 32);
        bArr[i11 + 5] = (byte) (j11 >>> 40);
        bArr[i11 + 6] = (byte) (j11 >>> 48);
        bArr[i11 + 7] = (byte) (j11 >>> 56);
    }

    static void setMedium(byte[] bArr, int i11, int i12) {
        bArr[i11] = (byte) (i12 >>> 16);
        bArr[i11 + 1] = (byte) (i12 >>> 8);
        bArr[i11 + 2] = (byte) i12;
    }

    static void setMediumLE(byte[] bArr, int i11, int i12) {
        bArr[i11] = (byte) i12;
        bArr[i11 + 1] = (byte) (i12 >>> 8);
        bArr[i11 + 2] = (byte) (i12 >>> 16);
    }

    static void setShort(byte[] bArr, int i11, int i12) {
        bArr[i11] = (byte) (i12 >>> 8);
        bArr[i11 + 1] = (byte) i12;
    }

    static void setShortLE(byte[] bArr, int i11, int i12) {
        bArr[i11] = (byte) i12;
        bArr[i11 + 1] = (byte) (i12 >>> 8);
    }
}
