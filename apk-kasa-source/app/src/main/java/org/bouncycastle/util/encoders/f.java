package org.bouncycastle.util.encoders;

import androidx.databinding.library.baseAdapters.BR;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;

/* JADX INFO: loaded from: classes8.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final short[] f85489a = new short[128];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte[] f85490b;

    static {
        byte[] bArr = new byte[112];
        f85490b = bArr;
        byte[] bArr2 = new byte[128];
        a(bArr2, 0, 15, (byte) 1);
        a(bArr2, 16, 31, (byte) 2);
        a(bArr2, 32, 63, (byte) 3);
        a(bArr2, 64, 65, (byte) 0);
        a(bArr2, 66, 95, (byte) 4);
        a(bArr2, 96, 96, (byte) 5);
        a(bArr2, 97, 108, (byte) 6);
        a(bArr2, 109, 109, (byte) 7);
        a(bArr2, 110, 111, (byte) 6);
        a(bArr2, 112, 112, (byte) 8);
        a(bArr2, 113, 115, (byte) 9);
        a(bArr2, 116, 116, (byte) 10);
        a(bArr2, 117, BR.liveTagVisible, (byte) 0);
        a(bArr, 0, bArr.length - 1, (byte) -2);
        a(bArr, 8, 11, (byte) -1);
        a(bArr, 24, 27, (byte) 0);
        a(bArr, 40, 43, (byte) 16);
        a(bArr, 58, 59, (byte) 0);
        a(bArr, 72, 73, (byte) 0);
        a(bArr, 89, 91, (byte) 16);
        a(bArr, 104, 104, (byte) 16);
        byte[] bArr3 = {0, 0, 0, 0, 31, BinaryMemcacheOpcodes.PREPEND, BinaryMemcacheOpcodes.PREPEND, BinaryMemcacheOpcodes.PREPEND, 7, 7, 7};
        byte[] bArr4 = {-2, -2, -2, -2, 0, 48, 16, 64, 80, 32, 96};
        for (int i11 = 0; i11 < 128; i11++) {
            byte b11 = bArr2[i11];
            f85489a[i11] = (short) (bArr4[b11] | ((bArr3[b11] & i11) << 8));
        }
    }

    private static void a(byte[] bArr, int i11, int i12, byte b11) {
        while (i11 <= i12) {
            bArr[i11] = b11;
            i11++;
        }
    }

    public static int b(byte[] bArr, char[] cArr) {
        int i11 = 0;
        int i12 = 0;
        while (i11 < bArr.length) {
            int i13 = i11 + 1;
            byte b11 = bArr[i11];
            if (b11 < 0) {
                short s11 = f85489a[b11 & 127];
                int i14 = s11 >>> 8;
                byte b12 = (byte) s11;
                while (b12 >= 0) {
                    if (i13 >= bArr.length) {
                        return -1;
                    }
                    int i15 = i13 + 1;
                    byte b13 = bArr[i13];
                    i14 = (i14 << 6) | (b13 & 63);
                    b12 = f85490b[b12 + ((b13 & 255) >>> 4)];
                    i13 = i15;
                }
                if (b12 == -2) {
                    return -1;
                }
                if (i14 <= 65535) {
                    if (i12 >= cArr.length) {
                        return -1;
                    }
                    cArr[i12] = (char) i14;
                    i12++;
                } else {
                    if (i12 >= cArr.length - 1) {
                        return -1;
                    }
                    int i16 = i12 + 1;
                    cArr[i12] = (char) ((i14 >>> 10) + 55232);
                    i12 = i16 + 1;
                    cArr[i16] = (char) ((i14 & 1023) | 56320);
                }
                i11 = i13;
            } else {
                if (i12 >= cArr.length) {
                    return -1;
                }
                cArr[i12] = (char) b11;
                i11 = i13;
                i12++;
            }
        }
        return i12;
    }
}
