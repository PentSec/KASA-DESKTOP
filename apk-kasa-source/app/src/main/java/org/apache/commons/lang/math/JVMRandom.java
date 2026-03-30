package org.apache.commons.lang.math;

import androidx.core.location.LocationRequestCompat;
import java.util.Random;

/* JADX INFO: loaded from: classes8.dex */
public final class JVMRandom extends Random {
    private static final Random SHARED_RANDOM = new Random();
    private static final long serialVersionUID = 1;
    private boolean constructed = true;

    private static int bitsRequired(long j11) {
        int i11 = 0;
        long j12 = j11;
        while (j11 >= 0) {
            if (j12 == 0) {
                return i11;
            }
            i11++;
            j11 <<= 1;
            j12 >>= 1;
        }
        return 64 - i11;
    }

    private static long next63bits() {
        return SHARED_RANDOM.nextLong() & LocationRequestCompat.PASSIVE_INTERVAL;
    }

    @Override // java.util.Random
    public boolean nextBoolean() {
        return SHARED_RANDOM.nextBoolean();
    }

    @Override // java.util.Random
    public void nextBytes(byte[] bArr) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Random
    public double nextDouble() {
        return SHARED_RANDOM.nextDouble();
    }

    @Override // java.util.Random
    public float nextFloat() {
        return SHARED_RANDOM.nextFloat();
    }

    @Override // java.util.Random
    public synchronized double nextGaussian() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Random
    public int nextInt() {
        return nextInt(Integer.MAX_VALUE);
    }

    @Override // java.util.Random
    public long nextLong() {
        return nextLong(LocationRequestCompat.PASSIVE_INTERVAL);
    }

    @Override // java.util.Random
    public synchronized void setSeed(long j11) {
        if (this.constructed) {
            throw new UnsupportedOperationException();
        }
    }

    public static long nextLong(long j11) {
        long jNext63bits;
        long j12;
        if (j11 <= 0) {
            throw new IllegalArgumentException("Upper bound for nextInt must be positive");
        }
        if (((-j11) & j11) == j11) {
            return next63bits() >> (63 - bitsRequired(j11 - 1));
        }
        do {
            jNext63bits = next63bits();
            j12 = jNext63bits % j11;
        } while ((jNext63bits - j12) + (j11 - 1) < 0);
        return j12;
    }

    @Override // java.util.Random
    public int nextInt(int i11) {
        return SHARED_RANDOM.nextInt(i11);
    }
}
