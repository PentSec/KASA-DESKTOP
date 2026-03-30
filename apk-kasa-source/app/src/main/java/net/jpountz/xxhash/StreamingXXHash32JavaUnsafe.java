package net.jpountz.xxhash;

import net.jpountz.util.SafeUtils;
import net.jpountz.util.UnsafeUtils;
import net.jpountz.xxhash.StreamingXXHash32;

/* JADX INFO: loaded from: classes8.dex */
final class StreamingXXHash32JavaUnsafe extends AbstractStreamingXXHash32Java {

    static class Factory implements StreamingXXHash32.Factory {
        public static final StreamingXXHash32.Factory INSTANCE = new Factory();

        Factory() {
        }

        @Override // net.jpountz.xxhash.StreamingXXHash32.Factory
        public StreamingXXHash32 newStreamingHash(int i11) {
            return new StreamingXXHash32JavaUnsafe(i11);
        }
    }

    StreamingXXHash32JavaUnsafe(int i11) {
        super(i11);
    }

    @Override // net.jpountz.xxhash.StreamingXXHash32
    public int getValue() {
        int iRotateLeft = (int) (((long) (this.totalLen >= 16 ? Integer.rotateLeft(this.f83325v1, 1) + Integer.rotateLeft(this.f83326v2, 7) + Integer.rotateLeft(this.f83327v3, 12) + Integer.rotateLeft(this.f83328v4, 18) : this.seed + 374761393)) + this.totalLen);
        int i11 = 0;
        while (i11 <= this.memSize - 4) {
            iRotateLeft = Integer.rotateLeft(iRotateLeft + (UnsafeUtils.readIntLE(this.memory, i11) * (-1028477379)), 17) * 668265263;
            i11 += 4;
        }
        while (i11 < this.memSize) {
            iRotateLeft = Integer.rotateLeft(iRotateLeft + ((UnsafeUtils.readByte(this.memory, i11) & 255) * 374761393), 11) * (-1640531535);
            i11++;
        }
        int i12 = (iRotateLeft ^ (iRotateLeft >>> 15)) * (-2048144777);
        int i13 = (i12 ^ (i12 >>> 13)) * (-1028477379);
        return i13 ^ (i13 >>> 16);
    }

    @Override // net.jpountz.xxhash.StreamingXXHash32
    public void update(byte[] bArr, int i11, int i12) {
        SafeUtils.checkRange(bArr, i11, i12);
        this.totalLen += (long) i12;
        int i13 = this.memSize;
        if (i13 + i12 < 16) {
            System.arraycopy(bArr, i11, this.memory, i13, i12);
            this.memSize += i12;
            return;
        }
        int i14 = i12 + i11;
        if (i13 > 0) {
            System.arraycopy(bArr, i11, this.memory, i13, 16 - i13);
            int intLE = this.f83325v1 + (UnsafeUtils.readIntLE(this.memory, 0) * (-2048144777));
            this.f83325v1 = intLE;
            this.f83325v1 = Integer.rotateLeft(intLE, 13) * (-1640531535);
            int intLE2 = this.f83326v2 + (UnsafeUtils.readIntLE(this.memory, 4) * (-2048144777));
            this.f83326v2 = intLE2;
            this.f83326v2 = Integer.rotateLeft(intLE2, 13) * (-1640531535);
            int intLE3 = this.f83327v3 + (UnsafeUtils.readIntLE(this.memory, 8) * (-2048144777));
            this.f83327v3 = intLE3;
            this.f83327v3 = Integer.rotateLeft(intLE3, 13) * (-1640531535);
            int intLE4 = this.f83328v4 + (UnsafeUtils.readIntLE(this.memory, 12) * (-2048144777));
            this.f83328v4 = intLE4;
            this.f83328v4 = Integer.rotateLeft(intLE4, 13) * (-1640531535);
            i11 += 16 - this.memSize;
            this.memSize = 0;
        }
        int i15 = i14 - 16;
        int iRotateLeft = this.f83325v1;
        int iRotateLeft2 = this.f83326v2;
        int iRotateLeft3 = this.f83327v3;
        int iRotateLeft4 = this.f83328v4;
        while (i11 <= i15) {
            iRotateLeft = Integer.rotateLeft(iRotateLeft + (UnsafeUtils.readIntLE(bArr, i11) * (-2048144777)), 13) * (-1640531535);
            int i16 = i11 + 4;
            iRotateLeft2 = Integer.rotateLeft(iRotateLeft2 + (UnsafeUtils.readIntLE(bArr, i16) * (-2048144777)), 13) * (-1640531535);
            int i17 = i16 + 4;
            iRotateLeft3 = Integer.rotateLeft(iRotateLeft3 + (UnsafeUtils.readIntLE(bArr, i17) * (-2048144777)), 13) * (-1640531535);
            int i18 = i17 + 4;
            iRotateLeft4 = Integer.rotateLeft(iRotateLeft4 + (UnsafeUtils.readIntLE(bArr, i18) * (-2048144777)), 13) * (-1640531535);
            i11 = i18 + 4;
        }
        this.f83325v1 = iRotateLeft;
        this.f83326v2 = iRotateLeft2;
        this.f83327v3 = iRotateLeft3;
        this.f83328v4 = iRotateLeft4;
        if (i11 < i14) {
            int i19 = i14 - i11;
            System.arraycopy(bArr, i11, this.memory, 0, i19);
            this.memSize = i19;
        }
    }
}
