package com.google.common.util.concurrent;

import com.google.common.primitives.ImmutableLongArray;
import io.netty.util.internal.StringUtil;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicLongArray;

/* JADX INFO: loaded from: classes2.dex */
public class AtomicDoubleArray implements Serializable {
    private static final long serialVersionUID = 0;
    private transient AtomicLongArray longs;

    public AtomicDoubleArray(int length) {
        this.longs = new AtomicLongArray(length);
    }

    private void readObject(ObjectInputStream s11) throws ClassNotFoundException, IOException {
        s11.defaultReadObject();
        int i11 = s11.readInt();
        ImmutableLongArray.b bVarBuilder = ImmutableLongArray.builder();
        for (int i12 = 0; i12 < i11; i12++) {
            bVarBuilder.a(Double.doubleToRawLongBits(s11.readDouble()));
        }
        this.longs = new AtomicLongArray(bVarBuilder.d().toArray());
    }

    private void writeObject(ObjectOutputStream s11) throws IOException {
        s11.defaultWriteObject();
        int length = length();
        s11.writeInt(length);
        for (int i11 = 0; i11 < length; i11++) {
            s11.writeDouble(get(i11));
        }
    }

    public double addAndGet(int i11, double delta) {
        long j11;
        double dLongBitsToDouble;
        do {
            j11 = this.longs.get(i11);
            dLongBitsToDouble = Double.longBitsToDouble(j11) + delta;
        } while (!this.longs.compareAndSet(i11, j11, Double.doubleToRawLongBits(dLongBitsToDouble)));
        return dLongBitsToDouble;
    }

    public final boolean compareAndSet(int i11, double expect, double update) {
        return this.longs.compareAndSet(i11, Double.doubleToRawLongBits(expect), Double.doubleToRawLongBits(update));
    }

    public final double get(int i11) {
        return Double.longBitsToDouble(this.longs.get(i11));
    }

    public final double getAndAdd(int i11, double delta) {
        long j11;
        double dLongBitsToDouble;
        do {
            j11 = this.longs.get(i11);
            dLongBitsToDouble = Double.longBitsToDouble(j11);
        } while (!this.longs.compareAndSet(i11, j11, Double.doubleToRawLongBits(dLongBitsToDouble + delta)));
        return dLongBitsToDouble;
    }

    public final double getAndSet(int i11, double newValue) {
        return Double.longBitsToDouble(this.longs.getAndSet(i11, Double.doubleToRawLongBits(newValue)));
    }

    public final void lazySet(int i11, double newValue) {
        this.longs.lazySet(i11, Double.doubleToRawLongBits(newValue));
    }

    public final int length() {
        return this.longs.length();
    }

    public final void set(int i11, double newValue) {
        this.longs.set(i11, Double.doubleToRawLongBits(newValue));
    }

    public String toString() {
        int length = length() - 1;
        if (length == -1) {
            return "[]";
        }
        StringBuilder sb2 = new StringBuilder((length + 1) * 19);
        sb2.append('[');
        int i11 = 0;
        while (true) {
            sb2.append(Double.longBitsToDouble(this.longs.get(i11)));
            if (i11 == length) {
                sb2.append(']');
                return sb2.toString();
            }
            sb2.append(StringUtil.COMMA);
            sb2.append(' ');
            i11++;
        }
    }

    public final boolean weakCompareAndSet(int i11, double expect, double update) {
        return this.longs.weakCompareAndSet(i11, Double.doubleToRawLongBits(expect), Double.doubleToRawLongBits(update));
    }

    public AtomicDoubleArray(double[] array) {
        int length = array.length;
        long[] jArr = new long[length];
        for (int i11 = 0; i11 < length; i11++) {
            jArr[i11] = Double.doubleToRawLongBits(array[i11]);
        }
        this.longs = new AtomicLongArray(jArr);
    }
}
