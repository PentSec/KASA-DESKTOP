package net.jpountz.xxhash;

import java.nio.ByteBuffer;
import net.jpountz.util.ByteBufferUtils;
import net.jpountz.util.UnsafeUtils;

/* JADX INFO: loaded from: classes8.dex */
final class XXHash64JavaUnsafe extends XXHash64 {
    public static final XXHash64 INSTANCE = new XXHash64JavaUnsafe();

    XXHash64JavaUnsafe() {
    }

    @Override // net.jpountz.xxhash.XXHash64
    public long hash(byte[] bArr, int i11, int i12, long j11) {
        int i13;
        long jRotateLeft;
        long jRotateLeft2;
        long jRotateLeft3;
        long jRotateLeft4;
        long jRotateLeft5;
        UnsafeUtils.checkRange(bArr, i11, i12);
        int i14 = i11 + i12;
        long j12 = -4417276706812531889L;
        if (i12 >= 32) {
            int i15 = i14 - 32;
            long j13 = j11 - (-7046029288634856825L);
            long j14 = j11 + 0;
            long j15 = j11 - 4417276706812531889L;
            long j16 = (j11 - 7046029288634856825L) - 4417276706812531889L;
            i13 = i11;
            while (true) {
                jRotateLeft2 = Long.rotateLeft(j16 + (UnsafeUtils.readLongLE(bArr, i13) * j12), 31) * (-7046029288634856825L);
                int i16 = i13 + 8;
                jRotateLeft3 = Long.rotateLeft(j15 + (UnsafeUtils.readLongLE(bArr, i16) * j12), 31) * (-7046029288634856825L);
                int i17 = i16 + 8;
                int i18 = i15;
                jRotateLeft4 = Long.rotateLeft(j14 + (UnsafeUtils.readLongLE(bArr, i17) * j12), 31) * (-7046029288634856825L);
                int i19 = i17 + 8;
                jRotateLeft5 = Long.rotateLeft(j13 + (UnsafeUtils.readLongLE(bArr, i19) * j12), 31) * (-7046029288634856825L);
                i13 = i19 + 8;
                if (i13 > i18) {
                    break;
                }
                j15 = jRotateLeft3;
                j13 = jRotateLeft5;
                j14 = jRotateLeft4;
                i15 = i18;
                j12 = -4417276706812531889L;
                j16 = jRotateLeft2;
            }
            jRotateLeft = ((((((((((((Long.rotateLeft(jRotateLeft2 * (-4417276706812531889L), 31) * (-7046029288634856825L)) ^ (((Long.rotateLeft(jRotateLeft2, 1) + Long.rotateLeft(jRotateLeft3, 7)) + Long.rotateLeft(jRotateLeft4, 12)) + Long.rotateLeft(jRotateLeft5, 18))) * (-7046029288634856825L)) - 8796714831421723037L) ^ (Long.rotateLeft(jRotateLeft3 * (-4417276706812531889L), 31) * (-7046029288634856825L))) * (-7046029288634856825L)) - 8796714831421723037L) ^ (Long.rotateLeft(jRotateLeft4 * (-4417276706812531889L), 31) * (-7046029288634856825L))) * (-7046029288634856825L)) - 8796714831421723037L) ^ (Long.rotateLeft(jRotateLeft5 * (-4417276706812531889L), 31) * (-7046029288634856825L))) * (-7046029288634856825L)) - 8796714831421723037L;
        } else {
            i13 = i11;
            jRotateLeft = j11 + 2870177450012600261L;
        }
        long jRotateLeft6 = jRotateLeft + ((long) i12);
        while (i13 <= i14 - 8) {
            jRotateLeft6 = (Long.rotateLeft(jRotateLeft6 ^ (Long.rotateLeft(UnsafeUtils.readLongLE(bArr, i13) * (-4417276706812531889L), 31) * (-7046029288634856825L)), 27) * (-7046029288634856825L)) - 8796714831421723037L;
            i13 += 8;
        }
        if (i13 <= i14 - 4) {
            jRotateLeft6 = (Long.rotateLeft(jRotateLeft6 ^ ((((long) UnsafeUtils.readIntLE(bArr, i13)) & 4294967295L) * (-7046029288634856825L)), 23) * (-4417276706812531889L)) + 1609587929392839161L;
            i13 += 4;
        }
        while (i13 < i14) {
            jRotateLeft6 = Long.rotateLeft(jRotateLeft6 ^ (((long) (UnsafeUtils.readByte(bArr, i13) & 255)) * 2870177450012600261L), 11) * (-7046029288634856825L);
            i13++;
        }
        long j17 = ((jRotateLeft6 >>> 33) ^ jRotateLeft6) * (-4417276706812531889L);
        long j18 = (j17 ^ (j17 >>> 29)) * 1609587929392839161L;
        return j18 ^ (j18 >>> 32);
    }

    @Override // net.jpountz.xxhash.XXHash64
    public long hash(ByteBuffer byteBuffer, int i11, int i12, long j11) {
        int i13;
        long jRotateLeft;
        long jRotateLeft2;
        long jRotateLeft3;
        long jRotateLeft4;
        long jRotateLeft5;
        if (byteBuffer.hasArray()) {
            return hash(byteBuffer.array(), i11 + byteBuffer.arrayOffset(), i12, j11);
        }
        ByteBufferUtils.checkRange(byteBuffer, i11, i12);
        ByteBuffer byteBufferInLittleEndianOrder = ByteBufferUtils.inLittleEndianOrder(byteBuffer);
        int i14 = i11 + i12;
        long j12 = -4417276706812531889L;
        if (i12 >= 32) {
            int i15 = i14 - 32;
            long j13 = j11 - (-7046029288634856825L);
            long j14 = j11 + 0;
            long j15 = j11 - 4417276706812531889L;
            long j16 = (j11 - 7046029288634856825L) - 4417276706812531889L;
            i13 = i11;
            while (true) {
                jRotateLeft2 = Long.rotateLeft(j16 + (ByteBufferUtils.readLongLE(byteBufferInLittleEndianOrder, i13) * j12), 31) * (-7046029288634856825L);
                int i16 = i13 + 8;
                jRotateLeft3 = Long.rotateLeft(j15 + (ByteBufferUtils.readLongLE(byteBufferInLittleEndianOrder, i16) * j12), 31) * (-7046029288634856825L);
                int i17 = i16 + 8;
                jRotateLeft4 = Long.rotateLeft(j14 + (ByteBufferUtils.readLongLE(byteBufferInLittleEndianOrder, i17) * j12), 31) * (-7046029288634856825L);
                int i18 = i17 + 8;
                jRotateLeft5 = Long.rotateLeft(j13 + (ByteBufferUtils.readLongLE(byteBufferInLittleEndianOrder, i18) * j12), 31) * (-7046029288634856825L);
                i13 = i18 + 8;
                if (i13 > i15) {
                    break;
                }
                j16 = jRotateLeft2;
                j15 = jRotateLeft3;
                j14 = jRotateLeft4;
                j13 = jRotateLeft5;
                j12 = -4417276706812531889L;
            }
            jRotateLeft = ((((((((((((Long.rotateLeft(jRotateLeft2 * (-4417276706812531889L), 31) * (-7046029288634856825L)) ^ (((Long.rotateLeft(jRotateLeft2, 1) + Long.rotateLeft(jRotateLeft3, 7)) + Long.rotateLeft(jRotateLeft4, 12)) + Long.rotateLeft(jRotateLeft5, 18))) * (-7046029288634856825L)) - 8796714831421723037L) ^ (Long.rotateLeft(jRotateLeft3 * (-4417276706812531889L), 31) * (-7046029288634856825L))) * (-7046029288634856825L)) - 8796714831421723037L) ^ (Long.rotateLeft(jRotateLeft4 * (-4417276706812531889L), 31) * (-7046029288634856825L))) * (-7046029288634856825L)) - 8796714831421723037L) ^ (Long.rotateLeft(jRotateLeft5 * (-4417276706812531889L), 31) * (-7046029288634856825L))) * (-7046029288634856825L)) - 8796714831421723037L;
        } else {
            i13 = i11;
            jRotateLeft = j11 + 2870177450012600261L;
        }
        long jRotateLeft6 = jRotateLeft + ((long) i12);
        while (i13 <= i14 - 8) {
            jRotateLeft6 = (Long.rotateLeft(jRotateLeft6 ^ (Long.rotateLeft(ByteBufferUtils.readLongLE(byteBufferInLittleEndianOrder, i13) * (-4417276706812531889L), 31) * (-7046029288634856825L)), 27) * (-7046029288634856825L)) - 8796714831421723037L;
            i13 += 8;
        }
        if (i13 <= i14 - 4) {
            jRotateLeft6 = (Long.rotateLeft(jRotateLeft6 ^ ((((long) ByteBufferUtils.readIntLE(byteBufferInLittleEndianOrder, i13)) & 4294967295L) * (-7046029288634856825L)), 23) * (-4417276706812531889L)) + 1609587929392839161L;
            i13 += 4;
        }
        while (i13 < i14) {
            jRotateLeft6 = Long.rotateLeft(jRotateLeft6 ^ (((long) (ByteBufferUtils.readByte(byteBufferInLittleEndianOrder, i13) & 255)) * 2870177450012600261L), 11) * (-7046029288634856825L);
            i13++;
        }
        long j17 = ((jRotateLeft6 >>> 33) ^ jRotateLeft6) * (-4417276706812531889L);
        long j18 = (j17 ^ (j17 >>> 29)) * 1609587929392839161L;
        return j18 ^ (j18 >>> 32);
    }
}
