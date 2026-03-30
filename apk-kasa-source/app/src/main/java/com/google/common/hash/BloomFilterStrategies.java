package com.google.common.hash;

import androidx.core.location.LocationRequestCompat;
import com.google.common.base.l;
import com.google.common.hash.BloomFilter;
import com.google.common.primitives.Ints;
import com.google.common.primitives.Longs;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicLongArray;

/* JADX INFO: loaded from: classes2.dex */
enum BloomFilterStrategies implements BloomFilter.Strategy {
    MURMUR128_MITZ_32 { // from class: com.google.common.hash.BloomFilterStrategies.1
        @Override // com.google.common.hash.BloomFilterStrategies, com.google.common.hash.BloomFilter.Strategy
        public <T> boolean mightContain(T object, Funnel<? super T> funnel, int numHashFunctions, a bits) {
            long jB = bits.b();
            long jAsLong = f.a().hashObject(object, funnel).asLong();
            int i11 = (int) jAsLong;
            int i12 = (int) (jAsLong >>> 32);
            for (int i13 = 1; i13 <= numHashFunctions; i13++) {
                int i14 = (i13 * i12) + i11;
                if (i14 < 0) {
                    i14 = ~i14;
                }
                if (!bits.d(((long) i14) % jB)) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.google.common.hash.BloomFilterStrategies, com.google.common.hash.BloomFilter.Strategy
        public <T> boolean put(T object, Funnel<? super T> funnel, int numHashFunctions, a bits) {
            long jB = bits.b();
            long jAsLong = f.a().hashObject(object, funnel).asLong();
            int i11 = (int) jAsLong;
            int i12 = (int) (jAsLong >>> 32);
            boolean zG = false;
            for (int i13 = 1; i13 <= numHashFunctions; i13++) {
                int i14 = (i13 * i12) + i11;
                if (i14 < 0) {
                    i14 = ~i14;
                }
                zG |= bits.g(((long) i14) % jB);
            }
            return zG;
        }
    },
    MURMUR128_MITZ_64 { // from class: com.google.common.hash.BloomFilterStrategies.2
        private long b(byte[] bytes) {
            return Longs.d(bytes[7], bytes[6], bytes[5], bytes[4], bytes[3], bytes[2], bytes[1], bytes[0]);
        }

        private long c(byte[] bytes) {
            return Longs.d(bytes[15], bytes[14], bytes[13], bytes[12], bytes[11], bytes[10], bytes[9], bytes[8]);
        }

        @Override // com.google.common.hash.BloomFilterStrategies, com.google.common.hash.BloomFilter.Strategy
        public <T> boolean mightContain(T object, Funnel<? super T> funnel, int numHashFunctions, a bits) {
            long jB = bits.b();
            byte[] bytesInternal = f.a().hashObject(object, funnel).getBytesInternal();
            long jB2 = b(bytesInternal);
            long jC = c(bytesInternal);
            for (int i11 = 0; i11 < numHashFunctions; i11++) {
                if (!bits.d((LocationRequestCompat.PASSIVE_INTERVAL & jB2) % jB)) {
                    return false;
                }
                jB2 += jC;
            }
            return true;
        }

        @Override // com.google.common.hash.BloomFilterStrategies, com.google.common.hash.BloomFilter.Strategy
        public <T> boolean put(T object, Funnel<? super T> funnel, int numHashFunctions, a bits) {
            long jB = bits.b();
            byte[] bytesInternal = f.a().hashObject(object, funnel).getBytesInternal();
            long jB2 = b(bytesInternal);
            long jC = c(bytesInternal);
            boolean zG = false;
            for (int i11 = 0; i11 < numHashFunctions; i11++) {
                zG |= bits.g((LocationRequestCompat.PASSIVE_INTERVAL & jB2) % jB);
                jB2 += jC;
            }
            return zG;
        }
    };

    @Override // com.google.common.hash.BloomFilter.Strategy
    public abstract /* synthetic */ <T> boolean mightContain(T object, Funnel<? super T> funnel, int numHashFunctions, a bits);

    @Override // com.google.common.hash.BloomFilter.Strategy
    public abstract /* synthetic */ <T> boolean put(T object, Funnel<? super T> funnel, int numHashFunctions, a bits);

    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicLongArray f7847a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final h f7848b;

        a(long bits) {
            l.e(bits > 0, "data length is zero!");
            this.f7847a = new AtomicLongArray(Ints.c(com.google.common.math.e.b(bits, 64L, RoundingMode.CEILING)));
            this.f7848b = LongAddables.a();
        }

        public static long[] h(AtomicLongArray atomicLongArray) {
            int length = atomicLongArray.length();
            long[] jArr = new long[length];
            for (int i11 = 0; i11 < length; i11++) {
                jArr[i11] = atomicLongArray.get(i11);
            }
            return jArr;
        }

        long a() {
            return this.f7848b.sum();
        }

        long b() {
            return ((long) this.f7847a.length()) * 64;
        }

        a c() {
            return new a(h(this.f7847a));
        }

        boolean d(long bitIndex) {
            return ((1 << ((int) bitIndex)) & this.f7847a.get((int) (bitIndex >>> 6))) != 0;
        }

        void e(a other) {
            l.g(this.f7847a.length() == other.f7847a.length(), "BitArrays must be of equal length (%s != %s)", this.f7847a.length(), other.f7847a.length());
            for (int i11 = 0; i11 < this.f7847a.length(); i11++) {
                f(i11, other.f7847a.get(i11));
            }
        }

        public boolean equals(Object o11) {
            if (o11 instanceof a) {
                return Arrays.equals(h(this.f7847a), h(((a) o11).f7847a));
            }
            return false;
        }

        void f(int i11, long longValue) {
            long j11;
            long j12;
            boolean z11;
            while (true) {
                j11 = this.f7847a.get(i11);
                j12 = j11 | longValue;
                if (j11 == j12) {
                    z11 = false;
                    break;
                } else if (this.f7847a.compareAndSet(i11, j11, j12)) {
                    z11 = true;
                    break;
                }
            }
            if (z11) {
                this.f7848b.add(Long.bitCount(j12) - Long.bitCount(j11));
            }
        }

        boolean g(long bitIndex) {
            long j11;
            long j12;
            if (d(bitIndex)) {
                return false;
            }
            int i11 = (int) (bitIndex >>> 6);
            long j13 = 1 << ((int) bitIndex);
            do {
                j11 = this.f7847a.get(i11);
                j12 = j11 | j13;
                if (j11 == j12) {
                    return false;
                }
            } while (!this.f7847a.compareAndSet(i11, j11, j12));
            this.f7848b.increment();
            return true;
        }

        public int hashCode() {
            return Arrays.hashCode(h(this.f7847a));
        }

        a(long[] data) {
            l.e(data.length > 0, "data length is zero!");
            this.f7847a = new AtomicLongArray(data);
            this.f7848b = LongAddables.a();
            long jBitCount = 0;
            for (long j11 : data) {
                jBitCount += (long) Long.bitCount(j11);
            }
            this.f7848b.add(jBitCount);
        }
    }
}
