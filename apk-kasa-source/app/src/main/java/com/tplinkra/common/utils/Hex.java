package com.tplinkra.common.utils;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.nio.charset.Charset;
import org.apache.commons.codec.DecoderException;
import xg0.a;

/* JADX INFO: loaded from: classes7.dex */
public class Hex {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Charset f72524b = a.f92751f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final char[] f72525c = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final char[] f72526d = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Charset f72527a = f72524b;

    public static byte[] a(String str) throws DecoderException {
        return b(str.toCharArray());
    }

    public static byte[] b(char[] cArr) throws DecoderException {
        int length = cArr.length;
        if ((length & 1) != 0) {
            throw new DecoderException("Odd number of characters.");
        }
        byte[] bArr = new byte[length >> 1];
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            int iG = g(cArr[i11], i11) << 4;
            int i13 = i11 + 1;
            int iG2 = iG | g(cArr[i13], i13);
            i11 = i13 + 1;
            bArr[i12] = (byte) (iG2 & 255);
            i12++;
        }
        return bArr;
    }

    public static char[] c(byte[] bArr) {
        return d(bArr, true);
    }

    public static char[] d(byte[] bArr, boolean z11) {
        return e(bArr, z11 ? f72525c : f72526d);
    }

    protected static char[] e(byte[] bArr, char[] cArr) {
        char[] cArr2 = new char[bArr.length << 1];
        int i11 = 0;
        for (byte b11 : bArr) {
            int i12 = i11 + 1;
            cArr2[i11] = cArr[(b11 & 240) >>> 4];
            i11 = i12 + 1;
            cArr2[i12] = cArr[b11 & BinaryMemcacheOpcodes.PREPEND];
        }
        return cArr2;
    }

    public static String f(byte[] bArr) {
        return new String(c(bArr));
    }

    protected static int g(char c11, int i11) throws DecoderException {
        int iDigit = Character.digit(c11, 16);
        if (iDigit != -1) {
            return iDigit;
        }
        throw new DecoderException("Illegal hexadecimal character " + c11 + " at index " + i11);
    }

    public Charset getCharset() {
        return this.f72527a;
    }

    public String getCharsetName() {
        return this.f72527a.name();
    }

    public String toString() {
        return super.toString() + "[charsetName=" + this.f72527a + "]";
    }
}
