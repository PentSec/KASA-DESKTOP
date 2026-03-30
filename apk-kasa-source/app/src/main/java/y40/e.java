package y40;

import androidx.databinding.library.baseAdapters.BR;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import io.netty.handler.codec.memcache.binary.DefaultBinaryMemcacheRequest;

/* JADX INFO: compiled from: G711DecoderUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final short[] f93080a = {255, 511, 1023, 2047, 4095, 8191, 16383, Short.MAX_VALUE};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final short[] f93081b = {63, 127, 255, 511, 1023, 2047, 4095, 8191};

    public static byte[] a(byte[] code, int size) {
        byte[] bArr = new byte[size << 1];
        for (int i11 = 0; i11 < size; i11++) {
            short sC = c(code[i11]);
            int i12 = i11 * 2;
            bArr[i12] = (byte) sC;
            bArr[i12 + 1] = (byte) (sC >> 8);
        }
        return bArr;
    }

    public static byte[] b(byte[] code, int size) {
        byte[] bArr = new byte[size << 1];
        for (int i11 = 0; i11 < size; i11++) {
            short sD = d(code[i11]);
            int i12 = i11 * 2;
            bArr[i12] = (byte) sD;
            bArr[i12 + 1] = (byte) (sD >> 8);
        }
        return bArr;
    }

    private static short c(byte a_val) {
        byte b11 = (byte) (a_val ^ 85);
        short s11 = (short) ((b11 & BinaryMemcacheOpcodes.PREPEND) << 4);
        short s12 = (short) ((b11 & 112) >> 4);
        short s13 = (short) (s12 != 0 ? s12 != 1 ? ((short) (s11 + 264)) << (s12 - 1) : s11 + 264 : s11 + 8);
        return (b11 & DefaultBinaryMemcacheRequest.REQUEST_MAGIC_BYTE) != 0 ? s13 : (short) (-s13);
    }

    private static short d(byte u_val) {
        byte b11 = (byte) (~u_val);
        short s11 = (short) (((short) (((b11 & BinaryMemcacheOpcodes.PREPEND) << 3) + BR.mainViewModel)) << ((b11 & 112) >> 4));
        return (b11 & DefaultBinaryMemcacheRequest.REQUEST_MAGIC_BYTE) != 0 ? (short) (132 - s11) : (short) (s11 - 132);
    }
}
