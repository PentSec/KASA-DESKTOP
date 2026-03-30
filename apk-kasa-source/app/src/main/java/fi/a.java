package fi;

import androidx.databinding.library.baseAdapters.BR;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import io.netty.handler.codec.memcache.binary.DefaultBinaryMemcacheRequest;

/* JADX INFO: compiled from: G711Utils.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final short[] f76036a = {255, 511, 1023, 2047, 4095, 8191, 16383, Short.MAX_VALUE};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final short[] f76037b = {63, 127, 255, 511, 1023, 2047, 4095, 8191};

    public static byte[] a(byte[] bArr, int i11) {
        byte[] bArr2 = new byte[i11 << 1];
        for (int i12 = 0; i12 < i11; i12++) {
            short sD = d(bArr[i12]);
            int i13 = i12 * 2;
            bArr2[i13] = (byte) sD;
            bArr2[i13 + 1] = (byte) (sD >> 8);
        }
        return bArr2;
    }

    public static byte[] b(byte[] bArr, int i11) {
        byte[] bArr2 = new byte[i11 << 1];
        for (int i12 = 0; i12 < i11; i12++) {
            short sG = g(bArr[i12]);
            int i13 = i12 * 2;
            bArr2[i13] = (byte) sG;
            bArr2[i13 + 1] = (byte) (sG >> 8);
        }
        return bArr2;
    }

    public static byte[] c(byte[] bArr, int i11) {
        int i12 = i11 / 2;
        byte[] bArr2 = new byte[i12];
        for (int i13 = 0; i13 < i12; i13++) {
            int i14 = i13 * 2;
            bArr2[i13] = e((short) (((bArr[i14 + 1] & 255) << 8) | (bArr[i14] & 255)));
        }
        return bArr2;
    }

    private static short d(byte b11) {
        byte b12 = (byte) (b11 ^ 85);
        short s11 = (short) ((b12 & BinaryMemcacheOpcodes.PREPEND) << 4);
        short s12 = (short) ((b12 & 112) >> 4);
        short s13 = (short) (s12 != 0 ? s12 != 1 ? ((short) (s11 + 264)) << (s12 - 1) : s11 + 264 : s11 + 8);
        return (b12 & DefaultBinaryMemcacheRequest.REQUEST_MAGIC_BYTE) != 0 ? s13 : (short) (-s13);
    }

    private static byte e(short s11) {
        char c11;
        int i11;
        short s12 = (short) (s11 >> 2);
        if (s12 < 0) {
            s12 = (short) (-s12);
            c11 = 127;
        } else {
            c11 = 255;
        }
        if (s12 > 8159) {
            s12 = 8159;
        }
        short s13 = (short) (s12 + 33);
        short sF = f(s13, f76037b, (short) 8);
        if (sF >= 8) {
            i11 = c11 ^ 127;
        } else {
            i11 = ((char) (((s13 >> (sF + 1)) & 15) | ((char) (sF << 4)))) ^ c11;
        }
        return (byte) i11;
    }

    private static short f(short s11, short[] sArr, short s12) {
        for (short s13 = 0; s13 < s12; s13 = (short) (s13 + 1)) {
            if (s11 <= sArr[s13]) {
                return s13;
            }
        }
        return s12;
    }

    private static short g(byte b11) {
        byte b12 = (byte) (~b11);
        short s11 = (short) (((short) (((b12 & BinaryMemcacheOpcodes.PREPEND) << 3) + BR.mainViewModel)) << ((b12 & 112) >> 4));
        return (b12 & DefaultBinaryMemcacheRequest.REQUEST_MAGIC_BYTE) != 0 ? (short) (132 - s11) : (short) (s11 - 132);
    }
}
