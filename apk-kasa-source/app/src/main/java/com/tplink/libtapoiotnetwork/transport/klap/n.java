package com.tplink.libtapoiotnetwork.transport.klap;

import androidx.annotation.Nullable;
import com.tplink.libbasenetwork.base.TPBaseDeviceContext;
import com.tplink.libbasenetwork.bean.TPDiscoverDevice;
import com.tplink.libtdp.bean.common.EnumEncryptType;
import io.netty.handler.codec.DecoderException;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: KLAPUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f67990a = kotlin.text.d.UTF_8;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final char[] f67991b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final char[] f67992c = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    public static int a(byte[] bArr) {
        return ((bArr[0] & 255) << 24) | (bArr[3] & 255) | ((bArr[2] & 255) << 8) | ((bArr[1] & 255) << 16);
    }

    public static byte[] b(String str) throws DecoderException {
        return c(str.toCharArray());
    }

    public static byte[] c(char[] cArr) throws DecoderException {
        int length = cArr.length;
        if ((length & 1) != 0) {
            throw new DecoderException("Odd number of characters.");
        }
        byte[] bArr = new byte[length >> 1];
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            int i13 = i(cArr[i11], i11) << 4;
            int i14 = i11 + 1;
            int i15 = i13 | i(cArr[i14], i14);
            i11 = i14 + 1;
            bArr[i12] = (byte) (i15 & 255);
            i12++;
        }
        return bArr;
    }

    public static char[] d(byte[] bArr) {
        return e(bArr, true);
    }

    public static char[] e(byte[] bArr, boolean z11) {
        return f(bArr, z11 ? f67991b : f67992c);
    }

    protected static char[] f(byte[] bArr, char[] cArr) {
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

    public static String g(byte[] bArr) {
        return new String(d(bArr));
    }

    public static boolean h(@Nullable TPBaseDeviceContext tPBaseDeviceContext) {
        TPDiscoverDevice tDPDevice;
        return (tPBaseDeviceContext == null || tPBaseDeviceContext.getIoTDevice() == null || (tDPDevice = tPBaseDeviceContext.getIoTDevice().getTDPDevice()) == null || tDPDevice.getTdpIoTDevice() == null || tDPDevice.getTdpIoTDevice().getEncryptType() != EnumEncryptType.KLAP) ? false : true;
    }

    protected static int i(char c11, int i11) throws DecoderException {
        int iDigit = Character.digit(c11, 16);
        if (iDigit != -1) {
            return iDigit;
        }
        throw new DecoderException("Illegal hexadecimal character " + c11 + " at index " + i11);
    }
}
