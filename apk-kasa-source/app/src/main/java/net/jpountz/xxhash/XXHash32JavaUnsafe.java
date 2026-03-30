package net.jpountz.xxhash;

import java.nio.ByteBuffer;
import net.jpountz.util.ByteBufferUtils;
import net.jpountz.util.UnsafeUtils;

/* JADX INFO: loaded from: classes8.dex */
final class XXHash32JavaUnsafe extends XXHash32 {
    public static final XXHash32 INSTANCE = new XXHash32JavaUnsafe();

    XXHash32JavaUnsafe() {
    }

    @Override // net.jpountz.xxhash.XXHash32
    public int hash(byte[] bArr, int i11, int i12, int i13) {
        int iRotateLeft;
        UnsafeUtils.checkRange(bArr, i11, i12);
        int i14 = i11 + i12;
        if (i12 >= 16) {
            int i15 = i14 - 16;
            int iRotateLeft2 = (i13 - 1640531535) - 2048144777;
            int iRotateLeft3 = i13 - 2048144777;
            int iRotateLeft4 = i13 + 0;
            int iRotateLeft5 = i13 - (-1640531535);
            do {
                iRotateLeft2 = Integer.rotateLeft(iRotateLeft2 + (UnsafeUtils.readIntLE(bArr, i11) * (-2048144777)), 13) * (-1640531535);
                int i16 = i11 + 4;
                iRotateLeft3 = Integer.rotateLeft(iRotateLeft3 + (UnsafeUtils.readIntLE(bArr, i16) * (-2048144777)), 13) * (-1640531535);
                int i17 = i16 + 4;
                iRotateLeft4 = Integer.rotateLeft(iRotateLeft4 + (UnsafeUtils.readIntLE(bArr, i17) * (-2048144777)), 13) * (-1640531535);
                int i18 = i17 + 4;
                iRotateLeft5 = Integer.rotateLeft(iRotateLeft5 + (UnsafeUtils.readIntLE(bArr, i18) * (-2048144777)), 13) * (-1640531535);
                i11 = i18 + 4;
            } while (i11 <= i15);
            iRotateLeft = Integer.rotateLeft(iRotateLeft2, 1) + Integer.rotateLeft(iRotateLeft3, 7) + Integer.rotateLeft(iRotateLeft4, 12) + Integer.rotateLeft(iRotateLeft5, 18);
        } else {
            iRotateLeft = i13 + 374761393;
        }
        int iRotateLeft6 = iRotateLeft + i12;
        while (i11 <= i14 - 4) {
            iRotateLeft6 = Integer.rotateLeft(iRotateLeft6 + (UnsafeUtils.readIntLE(bArr, i11) * (-1028477379)), 17) * 668265263;
            i11 += 4;
        }
        while (i11 < i14) {
            iRotateLeft6 = Integer.rotateLeft(iRotateLeft6 + ((UnsafeUtils.readByte(bArr, i11) & 255) * 374761393), 11) * (-1640531535);
            i11++;
        }
        int i19 = ((iRotateLeft6 >>> 15) ^ iRotateLeft6) * (-2048144777);
        int i21 = (i19 ^ (i19 >>> 13)) * (-1028477379);
        return i21 ^ (i21 >>> 16);
    }

    @Override // net.jpountz.xxhash.XXHash32
    public int hash(ByteBuffer byteBuffer, int i11, int i12, int i13) {
        int iRotateLeft;
        if (byteBuffer.hasArray()) {
            return hash(byteBuffer.array(), i11 + byteBuffer.arrayOffset(), i12, i13);
        }
        ByteBufferUtils.checkRange(byteBuffer, i11, i12);
        ByteBuffer byteBufferInLittleEndianOrder = ByteBufferUtils.inLittleEndianOrder(byteBuffer);
        int i14 = i11 + i12;
        if (i12 >= 16) {
            int i15 = i14 - 16;
            int iRotateLeft2 = (i13 - 1640531535) - 2048144777;
            int iRotateLeft3 = i13 - 2048144777;
            int iRotateLeft4 = i13 + 0;
            int iRotateLeft5 = i13 - (-1640531535);
            do {
                iRotateLeft2 = Integer.rotateLeft(iRotateLeft2 + (ByteBufferUtils.readIntLE(byteBufferInLittleEndianOrder, i11) * (-2048144777)), 13) * (-1640531535);
                int i16 = i11 + 4;
                iRotateLeft3 = Integer.rotateLeft(iRotateLeft3 + (ByteBufferUtils.readIntLE(byteBufferInLittleEndianOrder, i16) * (-2048144777)), 13) * (-1640531535);
                int i17 = i16 + 4;
                iRotateLeft4 = Integer.rotateLeft(iRotateLeft4 + (ByteBufferUtils.readIntLE(byteBufferInLittleEndianOrder, i17) * (-2048144777)), 13) * (-1640531535);
                int i18 = i17 + 4;
                iRotateLeft5 = Integer.rotateLeft(iRotateLeft5 + (ByteBufferUtils.readIntLE(byteBufferInLittleEndianOrder, i18) * (-2048144777)), 13) * (-1640531535);
                i11 = i18 + 4;
            } while (i11 <= i15);
            iRotateLeft = Integer.rotateLeft(iRotateLeft2, 1) + Integer.rotateLeft(iRotateLeft3, 7) + Integer.rotateLeft(iRotateLeft4, 12) + Integer.rotateLeft(iRotateLeft5, 18);
        } else {
            iRotateLeft = i13 + 374761393;
        }
        int iRotateLeft6 = iRotateLeft + i12;
        while (i11 <= i14 - 4) {
            iRotateLeft6 = Integer.rotateLeft(iRotateLeft6 + (ByteBufferUtils.readIntLE(byteBufferInLittleEndianOrder, i11) * (-1028477379)), 17) * 668265263;
            i11 += 4;
        }
        while (i11 < i14) {
            iRotateLeft6 = Integer.rotateLeft(iRotateLeft6 + ((ByteBufferUtils.readByte(byteBufferInLittleEndianOrder, i11) & 255) * 374761393), 11) * (-1640531535);
            i11++;
        }
        int i19 = ((iRotateLeft6 >>> 15) ^ iRotateLeft6) * (-2048144777);
        int i21 = (i19 ^ (i19 >>> 13)) * (-1028477379);
        return i21 ^ (i21 >>> 16);
    }
}
