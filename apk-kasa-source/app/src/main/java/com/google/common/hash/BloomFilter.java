package com.google.common.hash;

import com.google.common.base.l;
import com.google.common.base.m;
import com.google.common.hash.BloomFilterStrategies;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.math.RoundingMode;

/* JADX INFO: loaded from: classes2.dex */
public final class BloomFilter<T> implements m<T>, Serializable {
    private final BloomFilterStrategies.a bits;
    private final Funnel<? super T> funnel;
    private final int numHashFunctions;
    private final Strategy strategy;

    private static class SerialForm<T> implements Serializable {
        private static final long serialVersionUID = 1;
        final long[] data;
        final Funnel<? super T> funnel;
        final int numHashFunctions;
        final Strategy strategy;

        SerialForm(BloomFilter<T> bf2) {
            this.data = BloomFilterStrategies.a.h(((BloomFilter) bf2).bits.f7847a);
            this.numHashFunctions = ((BloomFilter) bf2).numHashFunctions;
            this.funnel = ((BloomFilter) bf2).funnel;
            this.strategy = ((BloomFilter) bf2).strategy;
        }

        Object readResolve() {
            return new BloomFilter(new BloomFilterStrategies.a(this.data), this.numHashFunctions, this.funnel, this.strategy);
        }
    }

    interface Strategy extends Serializable {
        <T> boolean mightContain(T object, Funnel<? super T> funnel, int numHashFunctions, BloomFilterStrategies.a bits);

        int ordinal();

        <T> boolean put(T object, Funnel<? super T> funnel, int numHashFunctions, BloomFilterStrategies.a bits);
    }

    public static <T> BloomFilter<T> create(Funnel<? super T> funnel, int expectedInsertions, double fpp) {
        return create(funnel, expectedInsertions, fpp);
    }

    static long optimalNumOfBits(long n11, double p11) {
        if (p11 == 0.0d) {
            p11 = Double.MIN_VALUE;
        }
        return (long) (((-n11) * Math.log(p11)) / (Math.log(2.0d) * Math.log(2.0d)));
    }

    static int optimalNumOfHashFunctions(long n11, long m11) {
        return Math.max(1, (int) Math.round((m11 / n11) * Math.log(2.0d)));
    }

    public static <T> BloomFilter<T> readFrom(InputStream in2, Funnel<? super T> funnel) throws IOException {
        int i11;
        int iB;
        DataInputStream dataInputStream;
        byte b11;
        l.s(in2, "InputStream");
        l.s(funnel, "Funnel");
        int i12 = -1;
        try {
            dataInputStream = new DataInputStream(in2);
            b11 = dataInputStream.readByte();
            try {
                iB = com.google.common.primitives.h.b(dataInputStream.readByte());
            } catch (RuntimeException e11) {
                e = e11;
                iB = -1;
                i12 = b11;
                i11 = -1;
            }
        } catch (RuntimeException e12) {
            e = e12;
            i11 = -1;
            iB = -1;
        }
        try {
            i12 = dataInputStream.readInt();
            BloomFilterStrategies bloomFilterStrategies = BloomFilterStrategies.values()[b11];
            BloomFilterStrategies.a aVar = new BloomFilterStrategies.a(com.google.common.math.e.a(i12, 64L));
            for (int i13 = 0; i13 < i12; i13++) {
                aVar.f(i13, dataInputStream.readLong());
            }
            return new BloomFilter<>(aVar, iB, funnel, bloomFilterStrategies);
        } catch (RuntimeException e13) {
            e = e13;
            int i14 = i12;
            i12 = b11;
            i11 = i14;
            throw new IOException("Unable to deserialize BloomFilter from InputStream. strategyOrdinal: " + i12 + " numHashFunctions: " + iB + " dataLength: " + i11, e);
        }
    }

    private void readObject(ObjectInputStream stream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    private Object writeReplace() {
        return new SerialForm(this);
    }

    @Override // com.google.common.base.m
    @Deprecated
    public boolean apply(T input) {
        return mightContain(input);
    }

    public long approximateElementCount() {
        double dB = this.bits.b();
        return com.google.common.math.a.c(((-Math.log1p(-(this.bits.a() / dB))) * dB) / ((double) this.numHashFunctions), RoundingMode.HALF_UP);
    }

    long bitSize() {
        return this.bits.b();
    }

    public BloomFilter<T> copy() {
        return new BloomFilter<>(this.bits.c(), this.numHashFunctions, this.funnel, this.strategy);
    }

    @Override // com.google.common.base.m
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof BloomFilter)) {
            return false;
        }
        BloomFilter bloomFilter = (BloomFilter) object;
        return this.numHashFunctions == bloomFilter.numHashFunctions && this.funnel.equals(bloomFilter.funnel) && this.bits.equals(bloomFilter.bits) && this.strategy.equals(bloomFilter.strategy);
    }

    public double expectedFpp() {
        return Math.pow(this.bits.a() / bitSize(), this.numHashFunctions);
    }

    public int hashCode() {
        return com.google.common.base.i.b(Integer.valueOf(this.numHashFunctions), this.funnel, this.strategy, this.bits);
    }

    public boolean isCompatible(BloomFilter<T> that) {
        l.r(that);
        return this != that && this.numHashFunctions == that.numHashFunctions && bitSize() == that.bitSize() && this.strategy.equals(that.strategy) && this.funnel.equals(that.funnel);
    }

    public boolean mightContain(T object) {
        return this.strategy.mightContain(object, this.funnel, this.numHashFunctions, this.bits);
    }

    public boolean put(T object) {
        return this.strategy.put(object, this.funnel, this.numHashFunctions, this.bits);
    }

    public void putAll(BloomFilter<T> that) {
        l.r(that);
        l.e(this != that, "Cannot combine a BloomFilter with itself.");
        int i11 = this.numHashFunctions;
        int i12 = that.numHashFunctions;
        l.g(i11 == i12, "BloomFilters must have the same number of hash functions (%s != %s)", i11, i12);
        l.i(bitSize() == that.bitSize(), "BloomFilters must have the same size underlying bit arrays (%s != %s)", bitSize(), that.bitSize());
        l.m(this.strategy.equals(that.strategy), "BloomFilters must have equal strategies (%s != %s)", this.strategy, that.strategy);
        l.m(this.funnel.equals(that.funnel), "BloomFilters must have equal funnels (%s != %s)", this.funnel, that.funnel);
        this.bits.e(that.bits);
    }

    public void writeTo(OutputStream out) throws IOException {
        DataOutputStream dataOutputStream = new DataOutputStream(out);
        dataOutputStream.writeByte(com.google.common.primitives.g.a(this.strategy.ordinal()));
        dataOutputStream.writeByte(com.google.common.primitives.h.a(this.numHashFunctions));
        dataOutputStream.writeInt(this.bits.f7847a.length());
        for (int i11 = 0; i11 < this.bits.f7847a.length(); i11++) {
            dataOutputStream.writeLong(this.bits.f7847a.get(i11));
        }
    }

    private BloomFilter(BloomFilterStrategies.a bits, int numHashFunctions, Funnel<? super T> funnel, Strategy strategy) {
        l.f(numHashFunctions > 0, "numHashFunctions (%s) must be > 0", numHashFunctions);
        l.f(numHashFunctions <= 255, "numHashFunctions (%s) must be <= 255", numHashFunctions);
        this.bits = (BloomFilterStrategies.a) l.r(bits);
        this.numHashFunctions = numHashFunctions;
        this.funnel = (Funnel) l.r(funnel);
        this.strategy = (Strategy) l.r(strategy);
    }

    public static <T> BloomFilter<T> create(Funnel<? super T> funnel, long expectedInsertions, double fpp) {
        return create(funnel, expectedInsertions, fpp, BloomFilterStrategies.MURMUR128_MITZ_64);
    }

    static <T> BloomFilter<T> create(Funnel<? super T> funnel, long expectedInsertions, double fpp, Strategy strategy) {
        l.r(funnel);
        l.h(expectedInsertions >= 0, "Expected insertions (%s) must be >= 0", expectedInsertions);
        l.k(fpp > 0.0d, "False positive probability (%s) must be > 0.0", Double.valueOf(fpp));
        l.k(fpp < 1.0d, "False positive probability (%s) must be < 1.0", Double.valueOf(fpp));
        l.r(strategy);
        if (expectedInsertions == 0) {
            expectedInsertions = 1;
        }
        long jOptimalNumOfBits = optimalNumOfBits(expectedInsertions, fpp);
        try {
            return new BloomFilter<>(new BloomFilterStrategies.a(jOptimalNumOfBits), optimalNumOfHashFunctions(expectedInsertions, jOptimalNumOfBits), funnel, strategy);
        } catch (IllegalArgumentException e11) {
            throw new IllegalArgumentException("Could not create BloomFilter of " + jOptimalNumOfBits + " bits", e11);
        }
    }

    public static <T> BloomFilter<T> create(Funnel<? super T> funnel, int expectedInsertions) {
        return create(funnel, expectedInsertions);
    }

    public static <T> BloomFilter<T> create(Funnel<? super T> funnel, long expectedInsertions) {
        return create(funnel, expectedInsertions, 0.03d);
    }
}
