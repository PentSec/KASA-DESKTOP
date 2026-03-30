package com.google.common.math;

import com.google.common.base.i;
import com.google.common.base.l;
import com.google.common.primitives.Doubles;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class Stats implements Serializable {
    static final int BYTES = 40;
    private static final long serialVersionUID = 0;
    private final long count;
    private final double max;
    private final double mean;
    private final double min;
    private final double sumOfSquaresOfDeltas;

    Stats(long count, double mean, double sumOfSquaresOfDeltas, double min, double max) {
        this.count = count;
        this.mean = mean;
        this.sumOfSquaresOfDeltas = sumOfSquaresOfDeltas;
        this.min = min;
        this.max = max;
    }

    public static Stats fromByteArray(byte[] byteArray) {
        l.r(byteArray);
        l.g(byteArray.length == 40, "Expected Stats.BYTES = %s remaining , got %s", 40, byteArray.length);
        return readFrom(ByteBuffer.wrap(byteArray).order(ByteOrder.LITTLE_ENDIAN));
    }

    public static double meanOf(Iterable<? extends Number> values) {
        return meanOf(values.iterator());
    }

    public static Stats of(Iterable<? extends Number> values) {
        g gVar = new g();
        gVar.b(values);
        return gVar.h();
    }

    static Stats readFrom(ByteBuffer buffer) {
        l.r(buffer);
        l.g(buffer.remaining() >= 40, "Expected at least Stats.BYTES = %s remaining , got %s", 40, buffer.remaining());
        return new Stats(buffer.getLong(), buffer.getDouble(), buffer.getDouble(), buffer.getDouble(), buffer.getDouble());
    }

    public long count() {
        return this.count;
    }

    public boolean equals(Object obj) {
        if (obj == null || Stats.class != obj.getClass()) {
            return false;
        }
        Stats stats = (Stats) obj;
        return this.count == stats.count && Double.doubleToLongBits(this.mean) == Double.doubleToLongBits(stats.mean) && Double.doubleToLongBits(this.sumOfSquaresOfDeltas) == Double.doubleToLongBits(stats.sumOfSquaresOfDeltas) && Double.doubleToLongBits(this.min) == Double.doubleToLongBits(stats.min) && Double.doubleToLongBits(this.max) == Double.doubleToLongBits(stats.max);
    }

    public int hashCode() {
        return i.b(Long.valueOf(this.count), Double.valueOf(this.mean), Double.valueOf(this.sumOfSquaresOfDeltas), Double.valueOf(this.min), Double.valueOf(this.max));
    }

    public double max() {
        l.w(this.count != 0);
        return this.max;
    }

    public double mean() {
        l.w(this.count != 0);
        return this.mean;
    }

    public double min() {
        l.w(this.count != 0);
        return this.min;
    }

    public double populationStandardDeviation() {
        return Math.sqrt(populationVariance());
    }

    public double populationVariance() {
        l.w(this.count > 0);
        if (Double.isNaN(this.sumOfSquaresOfDeltas)) {
            return Double.NaN;
        }
        if (this.count == 1) {
            return 0.0d;
        }
        return b.a(this.sumOfSquaresOfDeltas) / count();
    }

    public double sampleStandardDeviation() {
        return Math.sqrt(sampleVariance());
    }

    public double sampleVariance() {
        l.w(this.count > 1);
        if (Double.isNaN(this.sumOfSquaresOfDeltas)) {
            return Double.NaN;
        }
        return b.a(this.sumOfSquaresOfDeltas) / (this.count - 1);
    }

    public double sum() {
        return this.mean * this.count;
    }

    double sumOfSquaresOfDeltas() {
        return this.sumOfSquaresOfDeltas;
    }

    public byte[] toByteArray() {
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(40).order(ByteOrder.LITTLE_ENDIAN);
        writeTo(byteBufferOrder);
        return byteBufferOrder.array();
    }

    public String toString() {
        return count() > 0 ? com.google.common.base.g.b(this).c("count", this.count).a("mean", this.mean).a("populationStandardDeviation", populationStandardDeviation()).a("min", this.min).a("max", this.max).toString() : com.google.common.base.g.b(this).c("count", this.count).toString();
    }

    void writeTo(ByteBuffer buffer) {
        l.r(buffer);
        l.g(buffer.remaining() >= 40, "Expected at least Stats.BYTES = %s remaining , got %s", 40, buffer.remaining());
        buffer.putLong(this.count).putDouble(this.mean).putDouble(this.sumOfSquaresOfDeltas).putDouble(this.min).putDouble(this.max);
    }

    public static double meanOf(Iterator<? extends Number> values) {
        l.d(values.hasNext());
        double dDoubleValue = values.next().doubleValue();
        long j11 = 1;
        while (values.hasNext()) {
            double dDoubleValue2 = values.next().doubleValue();
            j11++;
            dDoubleValue = (Doubles.f(dDoubleValue2) && Doubles.f(dDoubleValue)) ? dDoubleValue + ((dDoubleValue2 - dDoubleValue) / j11) : g.g(dDoubleValue, dDoubleValue2);
        }
        return dDoubleValue;
    }

    public static Stats of(Iterator<? extends Number> values) {
        g gVar = new g();
        gVar.c(values);
        return gVar.h();
    }

    public static Stats of(double... values) {
        g gVar = new g();
        gVar.d(values);
        return gVar.h();
    }

    public static double meanOf(double... values) {
        l.d(values.length > 0);
        double dG = values[0];
        for (int i11 = 1; i11 < values.length; i11++) {
            double d11 = values[i11];
            dG = (Doubles.f(d11) && Doubles.f(dG)) ? dG + ((d11 - dG) / ((double) (i11 + 1))) : g.g(dG, d11);
        }
        return dG;
    }

    public static Stats of(int... values) {
        g gVar = new g();
        gVar.e(values);
        return gVar.h();
    }

    public static Stats of(long... values) {
        g gVar = new g();
        gVar.f(values);
        return gVar.h();
    }

    public static double meanOf(int... values) {
        l.d(values.length > 0);
        double dG = values[0];
        for (int i11 = 1; i11 < values.length; i11++) {
            double d11 = values[i11];
            dG = (Doubles.f(d11) && Doubles.f(dG)) ? dG + ((d11 - dG) / ((double) (i11 + 1))) : g.g(dG, d11);
        }
        return dG;
    }

    public static double meanOf(long... values) {
        l.d(values.length > 0);
        double dG = values[0];
        for (int i11 = 1; i11 < values.length; i11++) {
            double d11 = values[i11];
            dG = (Doubles.f(d11) && Doubles.f(dG)) ? dG + ((d11 - dG) / ((double) (i11 + 1))) : g.g(dG, d11);
        }
        return dG;
    }
}
