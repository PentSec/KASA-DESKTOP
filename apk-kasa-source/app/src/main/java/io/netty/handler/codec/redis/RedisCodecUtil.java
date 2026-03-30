package io.netty.handler.codec.redis;

import io.netty.util.CharsetUtil;
import io.netty.util.internal.PlatformDependent;

/* JADX INFO: loaded from: classes7.dex */
final class RedisCodecUtil {
    private RedisCodecUtil() {
    }

    static byte[] longToAsciiBytes(long j11) {
        return Long.toString(j11).getBytes(CharsetUtil.US_ASCII);
    }

    static short makeShort(char c11, char c12) {
        return (short) (PlatformDependent.BIG_ENDIAN_NATIVE_ORDER ? c11 | (c12 << '\b') : (c11 << '\b') | c12);
    }

    static byte[] shortToBytes(short s11) {
        byte[] bArr = new byte[2];
        if (PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
            bArr[1] = (byte) ((s11 >> 8) & 255);
            bArr[0] = (byte) (s11 & 255);
        } else {
            bArr[0] = (byte) ((s11 >> 8) & 255);
            bArr[1] = (byte) (s11 & 255);
        }
        return bArr;
    }
}
