package vb0;

import java.nio.ByteOrder;

/* JADX INFO: compiled from: ByteOrderUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {
    public static int a(byte[] bArr) {
        return (bArr[3] & 255) | ((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8);
    }

    public static short b(byte[] bArr) {
        return (short) ((bArr[1] & 255) | ((bArr[0] & 255) << 8));
    }

    public static byte[] c(int i11) {
        return ByteOrder.LITTLE_ENDIAN == ByteOrder.nativeOrder() ? i(i11) : k(i11);
    }

    public static byte[] d(short s11) {
        return ByteOrder.LITTLE_ENDIAN == ByteOrder.nativeOrder() ? j(s11) : l(s11);
    }

    public static int e(byte[] bArr) {
        return ((bArr[3] & 255) << 24) | (bArr[0] & 255) | ((bArr[1] & 255) << 8) | ((bArr[2] & 255) << 16);
    }

    public static short f(byte[] bArr) {
        return (short) (((bArr[1] & 255) << 8) | (bArr[0] & 255));
    }

    public static int g(byte[] bArr) {
        return ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN ? e(bArr) : a(bArr);
    }

    public static short h(byte[] bArr) {
        return ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN ? f(bArr) : b(bArr);
    }

    public static byte[] i(int i11) {
        return new byte[]{(byte) ((i11 >> 24) & 255), (byte) ((i11 >> 16) & 255), (byte) ((i11 >> 8) & 255), (byte) (i11 & 255)};
    }

    public static byte[] j(short s11) {
        return new byte[]{(byte) ((s11 >> 8) & 255), (byte) (s11 & 255)};
    }

    public static byte[] k(int i11) {
        return new byte[]{(byte) (i11 & 255), (byte) ((i11 >> 8) & 255), (byte) ((i11 >> 16) & 255), (byte) ((i11 >> 24) & 255)};
    }

    public static byte[] l(short s11) {
        return new byte[]{(byte) (s11 & 255), (byte) ((s11 >> 8) & 255)};
    }
}
