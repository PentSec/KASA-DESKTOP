package com.google.common.hash;

import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes2.dex */
final class Murmur3_128HashFunction extends com.google.common.hash.a implements Serializable {
    private static final long serialVersionUID = 0;
    private final int seed;
    static final d MURMUR3_128 = new Murmur3_128HashFunction(0);
    static final d GOOD_FAST_HASH_128 = new Murmur3_128HashFunction(f.f7863a);

    private static final class a extends c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f7851d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f7852e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f7853f;

        a(int seed) {
            super(16);
            long j11 = seed;
            this.f7851d = j11;
            this.f7852e = j11;
            this.f7853f = 0;
        }

        private void p(long k12, long k22) {
            long jR = r(k12) ^ this.f7851d;
            this.f7851d = jR;
            long jRotateLeft = Long.rotateLeft(jR, 27);
            long j11 = this.f7852e;
            this.f7851d = ((jRotateLeft + j11) * 5) + 1390208809;
            long jS = s(k22) ^ j11;
            this.f7852e = jS;
            this.f7852e = ((Long.rotateLeft(jS, 31) + this.f7851d) * 5) + 944331445;
        }

        private static long q(long k11) {
            long j11 = (k11 ^ (k11 >>> 33)) * (-49064778989728563L);
            long j12 = (j11 ^ (j11 >>> 33)) * (-4265267296055464877L);
            return j12 ^ (j12 >>> 33);
        }

        private static long r(long k12) {
            return Long.rotateLeft(k12 * (-8663945395140668459L), 31) * 5545529020109919103L;
        }

        private static long s(long k22) {
            return Long.rotateLeft(k22 * 5545529020109919103L, 33) * (-8663945395140668459L);
        }

        @Override // com.google.common.hash.c
        protected HashCode j() {
            long j11 = this.f7851d;
            int i11 = this.f7853f;
            long j12 = j11 ^ ((long) i11);
            long j13 = this.f7852e ^ ((long) i11);
            long j14 = j12 + j13;
            this.f7851d = j14;
            this.f7852e = j13 + j14;
            this.f7851d = q(j14);
            long jQ = q(this.f7852e);
            long j15 = this.f7851d + jQ;
            this.f7851d = j15;
            this.f7852e = jQ + j15;
            return HashCode.fromBytesNoCopy(ByteBuffer.wrap(new byte[16]).order(ByteOrder.LITTLE_ENDIAN).putLong(this.f7851d).putLong(this.f7852e).array());
        }

        @Override // com.google.common.hash.c
        protected void m(ByteBuffer bb2) {
            p(bb2.getLong(), bb2.getLong());
            this.f7853f += 16;
        }

        @Override // com.google.common.hash.c
        protected void n(ByteBuffer bb2) {
            long jB;
            long jB2;
            long jB3;
            long jB4;
            long jB5;
            long jB6;
            long jB7;
            long jB8;
            long jB9;
            long jB10;
            long jB11;
            long jB12;
            long jB13;
            long jB14;
            this.f7853f += bb2.remaining();
            long j11 = 0;
            switch (bb2.remaining()) {
                case 1:
                    jB = 0;
                    jB7 = ((long) com.google.common.primitives.h.b(bb2.get(0))) ^ jB;
                    this.f7851d ^= r(jB7);
                    this.f7852e ^= s(j11);
                    return;
                case 2:
                    jB2 = 0;
                    jB = jB2 ^ (((long) com.google.common.primitives.h.b(bb2.get(1))) << 8);
                    jB7 = ((long) com.google.common.primitives.h.b(bb2.get(0))) ^ jB;
                    this.f7851d ^= r(jB7);
                    this.f7852e ^= s(j11);
                    return;
                case 3:
                    jB3 = 0;
                    jB2 = jB3 ^ (((long) com.google.common.primitives.h.b(bb2.get(2))) << 16);
                    jB = jB2 ^ (((long) com.google.common.primitives.h.b(bb2.get(1))) << 8);
                    jB7 = ((long) com.google.common.primitives.h.b(bb2.get(0))) ^ jB;
                    this.f7851d ^= r(jB7);
                    this.f7852e ^= s(j11);
                    return;
                case 4:
                    jB4 = 0;
                    jB3 = jB4 ^ (((long) com.google.common.primitives.h.b(bb2.get(3))) << 24);
                    jB2 = jB3 ^ (((long) com.google.common.primitives.h.b(bb2.get(2))) << 16);
                    jB = jB2 ^ (((long) com.google.common.primitives.h.b(bb2.get(1))) << 8);
                    jB7 = ((long) com.google.common.primitives.h.b(bb2.get(0))) ^ jB;
                    this.f7851d ^= r(jB7);
                    this.f7852e ^= s(j11);
                    return;
                case 5:
                    jB5 = 0;
                    jB4 = jB5 ^ (((long) com.google.common.primitives.h.b(bb2.get(4))) << 32);
                    jB3 = jB4 ^ (((long) com.google.common.primitives.h.b(bb2.get(3))) << 24);
                    jB2 = jB3 ^ (((long) com.google.common.primitives.h.b(bb2.get(2))) << 16);
                    jB = jB2 ^ (((long) com.google.common.primitives.h.b(bb2.get(1))) << 8);
                    jB7 = ((long) com.google.common.primitives.h.b(bb2.get(0))) ^ jB;
                    this.f7851d ^= r(jB7);
                    this.f7852e ^= s(j11);
                    return;
                case 6:
                    jB6 = 0;
                    jB5 = jB6 ^ (((long) com.google.common.primitives.h.b(bb2.get(5))) << 40);
                    jB4 = jB5 ^ (((long) com.google.common.primitives.h.b(bb2.get(4))) << 32);
                    jB3 = jB4 ^ (((long) com.google.common.primitives.h.b(bb2.get(3))) << 24);
                    jB2 = jB3 ^ (((long) com.google.common.primitives.h.b(bb2.get(2))) << 16);
                    jB = jB2 ^ (((long) com.google.common.primitives.h.b(bb2.get(1))) << 8);
                    jB7 = ((long) com.google.common.primitives.h.b(bb2.get(0))) ^ jB;
                    this.f7851d ^= r(jB7);
                    this.f7852e ^= s(j11);
                    return;
                case 7:
                    jB6 = (((long) com.google.common.primitives.h.b(bb2.get(6))) << 48) ^ 0;
                    jB5 = jB6 ^ (((long) com.google.common.primitives.h.b(bb2.get(5))) << 40);
                    jB4 = jB5 ^ (((long) com.google.common.primitives.h.b(bb2.get(4))) << 32);
                    jB3 = jB4 ^ (((long) com.google.common.primitives.h.b(bb2.get(3))) << 24);
                    jB2 = jB3 ^ (((long) com.google.common.primitives.h.b(bb2.get(2))) << 16);
                    jB = jB2 ^ (((long) com.google.common.primitives.h.b(bb2.get(1))) << 8);
                    jB7 = ((long) com.google.common.primitives.h.b(bb2.get(0))) ^ jB;
                    this.f7851d ^= r(jB7);
                    this.f7852e ^= s(j11);
                    return;
                case 8:
                    jB8 = 0;
                    jB7 = bb2.getLong() ^ 0;
                    j11 = jB8;
                    this.f7851d ^= r(jB7);
                    this.f7852e ^= s(j11);
                    return;
                case 9:
                    jB9 = 0;
                    jB8 = jB9 ^ ((long) com.google.common.primitives.h.b(bb2.get(8)));
                    jB7 = bb2.getLong() ^ 0;
                    j11 = jB8;
                    this.f7851d ^= r(jB7);
                    this.f7852e ^= s(j11);
                    return;
                case 10:
                    jB10 = 0;
                    jB9 = jB10 ^ (((long) com.google.common.primitives.h.b(bb2.get(9))) << 8);
                    jB8 = jB9 ^ ((long) com.google.common.primitives.h.b(bb2.get(8)));
                    jB7 = bb2.getLong() ^ 0;
                    j11 = jB8;
                    this.f7851d ^= r(jB7);
                    this.f7852e ^= s(j11);
                    return;
                case 11:
                    jB11 = 0;
                    jB10 = jB11 ^ (((long) com.google.common.primitives.h.b(bb2.get(10))) << 16);
                    jB9 = jB10 ^ (((long) com.google.common.primitives.h.b(bb2.get(9))) << 8);
                    jB8 = jB9 ^ ((long) com.google.common.primitives.h.b(bb2.get(8)));
                    jB7 = bb2.getLong() ^ 0;
                    j11 = jB8;
                    this.f7851d ^= r(jB7);
                    this.f7852e ^= s(j11);
                    return;
                case 12:
                    jB12 = 0;
                    jB11 = jB12 ^ (((long) com.google.common.primitives.h.b(bb2.get(11))) << 24);
                    jB10 = jB11 ^ (((long) com.google.common.primitives.h.b(bb2.get(10))) << 16);
                    jB9 = jB10 ^ (((long) com.google.common.primitives.h.b(bb2.get(9))) << 8);
                    jB8 = jB9 ^ ((long) com.google.common.primitives.h.b(bb2.get(8)));
                    jB7 = bb2.getLong() ^ 0;
                    j11 = jB8;
                    this.f7851d ^= r(jB7);
                    this.f7852e ^= s(j11);
                    return;
                case 13:
                    jB13 = 0;
                    jB12 = jB13 ^ (((long) com.google.common.primitives.h.b(bb2.get(12))) << 32);
                    jB11 = jB12 ^ (((long) com.google.common.primitives.h.b(bb2.get(11))) << 24);
                    jB10 = jB11 ^ (((long) com.google.common.primitives.h.b(bb2.get(10))) << 16);
                    jB9 = jB10 ^ (((long) com.google.common.primitives.h.b(bb2.get(9))) << 8);
                    jB8 = jB9 ^ ((long) com.google.common.primitives.h.b(bb2.get(8)));
                    jB7 = bb2.getLong() ^ 0;
                    j11 = jB8;
                    this.f7851d ^= r(jB7);
                    this.f7852e ^= s(j11);
                    return;
                case 14:
                    jB14 = 0;
                    jB13 = jB14 ^ (((long) com.google.common.primitives.h.b(bb2.get(13))) << 40);
                    jB12 = jB13 ^ (((long) com.google.common.primitives.h.b(bb2.get(12))) << 32);
                    jB11 = jB12 ^ (((long) com.google.common.primitives.h.b(bb2.get(11))) << 24);
                    jB10 = jB11 ^ (((long) com.google.common.primitives.h.b(bb2.get(10))) << 16);
                    jB9 = jB10 ^ (((long) com.google.common.primitives.h.b(bb2.get(9))) << 8);
                    jB8 = jB9 ^ ((long) com.google.common.primitives.h.b(bb2.get(8)));
                    jB7 = bb2.getLong() ^ 0;
                    j11 = jB8;
                    this.f7851d ^= r(jB7);
                    this.f7852e ^= s(j11);
                    return;
                case 15:
                    jB14 = (((long) com.google.common.primitives.h.b(bb2.get(14))) << 48) ^ 0;
                    jB13 = jB14 ^ (((long) com.google.common.primitives.h.b(bb2.get(13))) << 40);
                    jB12 = jB13 ^ (((long) com.google.common.primitives.h.b(bb2.get(12))) << 32);
                    jB11 = jB12 ^ (((long) com.google.common.primitives.h.b(bb2.get(11))) << 24);
                    jB10 = jB11 ^ (((long) com.google.common.primitives.h.b(bb2.get(10))) << 16);
                    jB9 = jB10 ^ (((long) com.google.common.primitives.h.b(bb2.get(9))) << 8);
                    jB8 = jB9 ^ ((long) com.google.common.primitives.h.b(bb2.get(8)));
                    jB7 = bb2.getLong() ^ 0;
                    j11 = jB8;
                    this.f7851d ^= r(jB7);
                    this.f7852e ^= s(j11);
                    return;
                default:
                    throw new AssertionError("Should never get here.");
            }
        }
    }

    Murmur3_128HashFunction(int seed) {
        this.seed = seed;
    }

    public int bits() {
        return 128;
    }

    public boolean equals(Object object) {
        return (object instanceof Murmur3_128HashFunction) && this.seed == ((Murmur3_128HashFunction) object).seed;
    }

    public int hashCode() {
        return Murmur3_128HashFunction.class.hashCode() ^ this.seed;
    }

    @Override // com.google.common.hash.d
    public e newHasher() {
        return new a(this.seed);
    }

    public String toString() {
        return "Hashing.murmur3_128(" + this.seed + ")";
    }
}
