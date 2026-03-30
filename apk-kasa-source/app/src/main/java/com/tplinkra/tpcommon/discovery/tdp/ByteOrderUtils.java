package com.tplinkra.tpcommon.discovery.tdp;

import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public class ByteOrderUtils {
    private ByteOrderUtils() {
    }

    public static float hBytesToFloat(byte[] bArr) {
        return Float.intBitsToFloat((bArr[3] & 255) | ((((((bArr[0] & 255) << 8) | (bArr[1] & 255)) << 8) | (bArr[2] & 255)) << 8));
    }

    public static int hBytesToInt(byte[] bArr) {
        return (bArr[3] & 255) | ((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8);
    }

    public static short hBytesToShort(byte[] bArr) {
        return (short) ((bArr[1] & 255) | ((bArr[0] & 255) << 8));
    }

    public static byte[] htonf(float f11) {
        return ByteOrder.LITTLE_ENDIAN == ByteOrder.nativeOrder() ? toHH(f11) : toLH(f11);
    }

    public static byte[] htonl(int i11) {
        return ByteOrder.LITTLE_ENDIAN == ByteOrder.nativeOrder() ? toHH(i11) : toLH(i11);
    }

    public static byte[] htons(short s11) {
        return ByteOrder.LITTLE_ENDIAN == ByteOrder.nativeOrder() ? toHH(s11) : toLH(s11);
    }

    public static float lBytesToFloat(byte[] bArr) {
        return Float.intBitsToFloat((bArr[0] & 255) | ((((((bArr[3] & 255) << 8) | (bArr[2] & 255)) << 8) | (bArr[1] & 255)) << 8));
    }

    public static int lBytesToInt(byte[] bArr) {
        return ((bArr[3] & 255) << 24) | (bArr[0] & 255) | ((bArr[1] & 255) << 8) | ((bArr[2] & 255) << 16);
    }

    public static short lBytesToShort(byte[] bArr) {
        return (short) (((bArr[1] & 255) << 8) | (bArr[0] & 255));
    }

    public static int ntohl(byte[] bArr) {
        return ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN ? lBytesToInt(bArr) : hBytesToInt(bArr);
    }

    public static short ntohs(byte[] bArr) {
        return ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN ? lBytesToShort(bArr) : hBytesToShort(bArr);
    }

    public static float reverseFloat(float f11) {
        return hBytesToFloat(toLH(f11));
    }

    public static int reverseInt(int i11) {
        return hBytesToInt(toLH(i11));
    }

    public static short reverseShort(short s11) {
        return hBytesToShort(toLH(s11));
    }

    public static byte[] toHH(int i11) {
        return new byte[]{(byte) ((i11 >> 24) & 255), (byte) ((i11 >> 16) & 255), (byte) ((i11 >> 8) & 255), (byte) (i11 & 255)};
    }

    public static byte[] toLH(int i11) {
        return new byte[]{(byte) (i11 & 255), (byte) ((i11 >> 8) & 255), (byte) ((i11 >> 16) & 255), (byte) ((i11 >> 24) & 255)};
    }

    public static byte[] toHH(short s11) {
        return new byte[]{(byte) ((s11 >> 8) & 255), (byte) (s11 & 255)};
    }

    public static byte[] toLH(short s11) {
        return new byte[]{(byte) (s11 & 255), (byte) ((s11 >> 8) & 255)};
    }

    public static byte[] toHH(float f11) {
        return toHH(Float.floatToRawIntBits(f11));
    }

    public static byte[] toLH(float f11) {
        return toLH(Float.floatToRawIntBits(f11));
    }
}
