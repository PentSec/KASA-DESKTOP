package net.jpountz.lz4;

import java.nio.ByteBuffer;
import net.jpountz.util.ByteBufferUtils;
import net.jpountz.util.UnsafeUtils;

/* JADX INFO: loaded from: classes8.dex */
final class LZ4JavaUnsafeFastDecompressor extends LZ4FastDecompressor {
    public static final LZ4FastDecompressor INSTANCE = new LZ4JavaUnsafeFastDecompressor();

    LZ4JavaUnsafeFastDecompressor() {
    }

    @Override // net.jpountz.lz4.LZ4FastDecompressor, net.jpountz.lz4.LZ4Decompressor
    public int decompress(byte[] bArr, int i11, byte[] bArr2, int i12, int i13) {
        int i14;
        byte b11;
        int i15;
        byte b12;
        UnsafeUtils.checkRange(bArr, i11);
        UnsafeUtils.checkRange(bArr2, i12, i13);
        if (i13 == 0) {
            if (UnsafeUtils.readByte(bArr, i11) == 0) {
                return 1;
            }
            throw new LZ4Exception("Malformed input at " + i11);
        }
        int i16 = i13 + i12;
        int i17 = i11;
        int i18 = i12;
        while (true) {
            int i19 = UnsafeUtils.readByte(bArr, i17) & 255;
            int i21 = i17 + 1;
            int i22 = i19 >>> 4;
            if (i22 == 15) {
                while (true) {
                    i15 = i21 + 1;
                    b12 = UnsafeUtils.readByte(bArr, i21);
                    if (b12 != -1) {
                        break;
                    }
                    i22 += 255;
                    i21 = i15;
                }
                i22 += b12 & 255;
                i21 = i15;
            }
            int i23 = i18 + i22;
            int i24 = i16 - 8;
            if (i23 > i24) {
                if (i23 == i16) {
                    LZ4UnsafeUtils.safeArraycopy(bArr, i21, bArr2, i18, i22);
                    return (i21 + i22) - i11;
                }
                throw new LZ4Exception("Malformed input at " + i21);
            }
            LZ4UnsafeUtils.wildArraycopy(bArr, i21, bArr2, i18, i22);
            int i25 = i21 + i22;
            int shortLE = UnsafeUtils.readShortLE(bArr, i25);
            i17 = i25 + 2;
            int i26 = i23 - shortLE;
            if (i26 < i12) {
                throw new LZ4Exception("Malformed input at " + i17);
            }
            int i27 = i19 & 15;
            if (i27 == 15) {
                while (true) {
                    i14 = i17 + 1;
                    b11 = UnsafeUtils.readByte(bArr, i17);
                    if (b11 != -1) {
                        break;
                    }
                    i27 += 255;
                    i17 = i14;
                }
                i27 += b11 & 255;
                i17 = i14;
            }
            int i28 = i27 + 4;
            int i29 = i23 + i28;
            if (i29 <= i24) {
                LZ4UnsafeUtils.wildIncrementalCopy(bArr2, i26, i23, i29);
            } else {
                if (i29 > i16) {
                    throw new LZ4Exception("Malformed input at " + i17);
                }
                LZ4UnsafeUtils.safeIncrementalCopy(bArr2, i26, i23, i28);
            }
            i18 = i29;
        }
    }

    @Override // net.jpountz.lz4.LZ4FastDecompressor
    public int decompress(ByteBuffer byteBuffer, int i11, ByteBuffer byteBuffer2, int i12, int i13) {
        int i14;
        byte b11;
        int i15;
        byte b12;
        if (byteBuffer.hasArray() && byteBuffer2.hasArray()) {
            return decompress(byteBuffer.array(), i11 + byteBuffer.arrayOffset(), byteBuffer2.array(), i12 + byteBuffer2.arrayOffset(), i13);
        }
        ByteBuffer byteBufferInNativeByteOrder = ByteBufferUtils.inNativeByteOrder(byteBuffer);
        ByteBuffer byteBufferInNativeByteOrder2 = ByteBufferUtils.inNativeByteOrder(byteBuffer2);
        ByteBufferUtils.checkRange(byteBufferInNativeByteOrder, i11);
        ByteBufferUtils.checkRange(byteBufferInNativeByteOrder2, i12, i13);
        if (i13 == 0) {
            if (ByteBufferUtils.readByte(byteBufferInNativeByteOrder, i11) == 0) {
                return 1;
            }
            throw new LZ4Exception("Malformed input at " + i11);
        }
        int i16 = i13 + i12;
        int i17 = i11;
        int i18 = i12;
        while (true) {
            int i19 = ByteBufferUtils.readByte(byteBufferInNativeByteOrder, i17) & 255;
            int i21 = i17 + 1;
            int i22 = i19 >>> 4;
            if (i22 == 15) {
                while (true) {
                    i15 = i21 + 1;
                    b12 = ByteBufferUtils.readByte(byteBufferInNativeByteOrder, i21);
                    if (b12 != -1) {
                        break;
                    }
                    i22 += 255;
                    i21 = i15;
                }
                i22 += b12 & 255;
                i21 = i15;
            }
            int i23 = i18 + i22;
            int i24 = i16 - 8;
            if (i23 > i24) {
                if (i23 == i16) {
                    LZ4ByteBufferUtils.safeArraycopy(byteBufferInNativeByteOrder, i21, byteBufferInNativeByteOrder2, i18, i22);
                    return (i21 + i22) - i11;
                }
                throw new LZ4Exception("Malformed input at " + i21);
            }
            LZ4ByteBufferUtils.wildArraycopy(byteBufferInNativeByteOrder, i21, byteBufferInNativeByteOrder2, i18, i22);
            int i25 = i21 + i22;
            int shortLE = ByteBufferUtils.readShortLE(byteBufferInNativeByteOrder, i25);
            i17 = i25 + 2;
            int i26 = i23 - shortLE;
            if (i26 < i12) {
                throw new LZ4Exception("Malformed input at " + i17);
            }
            int i27 = i19 & 15;
            if (i27 == 15) {
                while (true) {
                    i14 = i17 + 1;
                    b11 = ByteBufferUtils.readByte(byteBufferInNativeByteOrder, i17);
                    if (b11 != -1) {
                        break;
                    }
                    i27 += 255;
                    i17 = i14;
                }
                i27 += b11 & 255;
                i17 = i14;
            }
            int i28 = i27 + 4;
            int i29 = i23 + i28;
            if (i29 <= i24) {
                LZ4ByteBufferUtils.wildIncrementalCopy(byteBufferInNativeByteOrder2, i26, i23, i29);
            } else if (i29 <= i16) {
                LZ4ByteBufferUtils.safeIncrementalCopy(byteBufferInNativeByteOrder2, i26, i23, i28);
            } else {
                throw new LZ4Exception("Malformed input at " + i17);
            }
            i18 = i29;
        }
    }
}
