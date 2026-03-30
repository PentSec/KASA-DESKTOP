package net.jpountz.xxhash;

import net.jpountz.util.SafeUtils;
import net.jpountz.util.UnsafeUtils;
import net.jpountz.xxhash.StreamingXXHash64;

/* JADX INFO: loaded from: classes8.dex */
final class StreamingXXHash64JavaUnsafe extends AbstractStreamingXXHash64Java {

    static class Factory implements StreamingXXHash64.Factory {
        public static final StreamingXXHash64.Factory INSTANCE = new Factory();

        Factory() {
        }

        @Override // net.jpountz.xxhash.StreamingXXHash64.Factory
        public StreamingXXHash64 newStreamingHash(long j11) {
            return new StreamingXXHash64JavaUnsafe(j11);
        }
    }

    StreamingXXHash64JavaUnsafe(long j11) {
        super(j11);
    }

    @Override // net.jpountz.xxhash.StreamingXXHash64
    public long getValue() {
        long jRotateLeft;
        int i11;
        if (this.totalLen >= 32) {
            long j11 = this.f83329v1;
            long j12 = this.f83330v2;
            long j13 = this.f83331v3;
            jRotateLeft = ((((((Long.rotateLeft(j13 * (-4417276706812531889L), 31) * (-7046029288634856825L)) ^ (((((((((Long.rotateLeft(j11, 1) + Long.rotateLeft(j12, 7)) + Long.rotateLeft(j13, 12)) + Long.rotateLeft(r4, 18)) ^ (Long.rotateLeft(j11 * (-4417276706812531889L), 31) * (-7046029288634856825L))) * (-7046029288634856825L)) - 8796714831421723037L) ^ (Long.rotateLeft(j12 * (-4417276706812531889L), 31) * (-7046029288634856825L))) * (-7046029288634856825L)) - 8796714831421723037L)) * (-7046029288634856825L)) - 8796714831421723037L) ^ (Long.rotateLeft(this.f83332v4 * (-4417276706812531889L), 31) * (-7046029288634856825L))) * (-7046029288634856825L)) - 8796714831421723037L;
        } else {
            jRotateLeft = this.seed + 2870177450012600261L;
        }
        long jRotateLeft2 = jRotateLeft + this.totalLen;
        int i12 = 0;
        while (true) {
            i11 = this.memSize;
            if (i12 > i11 - 8) {
                break;
            }
            jRotateLeft2 = (Long.rotateLeft(jRotateLeft2 ^ (Long.rotateLeft(UnsafeUtils.readLongLE(this.memory, i12) * (-4417276706812531889L), 31) * (-7046029288634856825L)), 27) * (-7046029288634856825L)) - 8796714831421723037L;
            i12 += 8;
        }
        if (i12 <= i11 - 4) {
            jRotateLeft2 = (Long.rotateLeft(jRotateLeft2 ^ ((((long) UnsafeUtils.readIntLE(this.memory, i12)) & 4294967295L) * (-7046029288634856825L)), 23) * (-4417276706812531889L)) + 1609587929392839161L;
            i12 += 4;
        }
        while (i12 < this.memSize) {
            jRotateLeft2 = Long.rotateLeft(jRotateLeft2 ^ (((long) (this.memory[i12] & 255)) * 2870177450012600261L), 11) * (-7046029288634856825L);
            i12++;
        }
        long j14 = (jRotateLeft2 ^ (jRotateLeft2 >>> 33)) * (-4417276706812531889L);
        long j15 = (j14 ^ (j14 >>> 29)) * 1609587929392839161L;
        return j15 ^ (j15 >>> 32);
    }

    @Override // net.jpountz.xxhash.StreamingXXHash64
    public void update(byte[] bArr, int i11, int i12) {
        int i13 = i11;
        SafeUtils.checkRange(bArr, i11, i12);
        this.totalLen += (long) i12;
        int i14 = this.memSize;
        if (i14 + i12 < 32) {
            System.arraycopy(bArr, i13, this.memory, i14, i12);
            this.memSize += i12;
            return;
        }
        int i15 = i12 + i13;
        if (i14 > 0) {
            System.arraycopy(bArr, i13, this.memory, i14, 32 - i14);
            long longLE = this.f83329v1 + (UnsafeUtils.readLongLE(this.memory, 0) * (-4417276706812531889L));
            this.f83329v1 = longLE;
            this.f83329v1 = Long.rotateLeft(longLE, 31) * (-7046029288634856825L);
            long longLE2 = this.f83330v2 + (UnsafeUtils.readLongLE(this.memory, 8) * (-4417276706812531889L));
            this.f83330v2 = longLE2;
            this.f83330v2 = Long.rotateLeft(longLE2, 31) * (-7046029288634856825L);
            long longLE3 = this.f83331v3 + (UnsafeUtils.readLongLE(this.memory, 16) * (-4417276706812531889L));
            this.f83331v3 = longLE3;
            this.f83331v3 = Long.rotateLeft(longLE3, 31) * (-7046029288634856825L);
            long longLE4 = this.f83332v4 + (UnsafeUtils.readLongLE(this.memory, 24) * (-4417276706812531889L));
            this.f83332v4 = longLE4;
            this.f83332v4 = Long.rotateLeft(longLE4, 31) * (-7046029288634856825L);
            i13 += 32 - this.memSize;
            this.memSize = 0;
        }
        int i16 = i15 - 32;
        long jRotateLeft = this.f83329v1;
        long jRotateLeft2 = this.f83330v2;
        long jRotateLeft3 = this.f83331v3;
        long jRotateLeft4 = this.f83332v4;
        while (i13 <= i16) {
            jRotateLeft = Long.rotateLeft(jRotateLeft + (UnsafeUtils.readLongLE(bArr, i13) * (-4417276706812531889L)), 31) * (-7046029288634856825L);
            int i17 = i13 + 8;
            jRotateLeft2 = Long.rotateLeft(jRotateLeft2 + (UnsafeUtils.readLongLE(bArr, i17) * (-4417276706812531889L)), 31) * (-7046029288634856825L);
            int i18 = i17 + 8;
            jRotateLeft3 = Long.rotateLeft(jRotateLeft3 + (UnsafeUtils.readLongLE(bArr, i18) * (-4417276706812531889L)), 31) * (-7046029288634856825L);
            int i19 = i18 + 8;
            jRotateLeft4 = Long.rotateLeft(jRotateLeft4 + (UnsafeUtils.readLongLE(bArr, i19) * (-4417276706812531889L)), 31) * (-7046029288634856825L);
            i13 = i19 + 8;
        }
        this.f83329v1 = jRotateLeft;
        this.f83330v2 = jRotateLeft2;
        this.f83331v3 = jRotateLeft3;
        this.f83332v4 = jRotateLeft4;
        if (i13 < i15) {
            int i21 = i15 - i13;
            System.arraycopy(bArr, i13, this.memory, 0, i21);
            this.memSize = i21;
        }
    }
}
