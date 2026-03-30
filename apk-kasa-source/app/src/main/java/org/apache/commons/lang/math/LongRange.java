package org.apache.commons.lang.math;

import eh0.b;
import io.netty.util.internal.StringUtil;
import java.io.Serializable;

/* JADX INFO: loaded from: classes8.dex */
public final class LongRange extends b implements Serializable {
    private static final long serialVersionUID = 71849363892720L;
    private transient int hashCode;
    private final long max;
    private transient Long maxObject;
    private final long min;
    private transient Long minObject;
    private transient String toString;

    public LongRange(long j11) {
        this.minObject = null;
        this.maxObject = null;
        this.hashCode = 0;
        this.toString = null;
        this.min = j11;
        this.max = j11;
    }

    @Override // eh0.b
    public boolean containsLong(long j11) {
        return j11 >= this.min && j11 <= this.max;
    }

    @Override // eh0.b
    public boolean containsNumber(Number number) {
        if (number == null) {
            return false;
        }
        return containsLong(number.longValue());
    }

    @Override // eh0.b
    public boolean containsRange(b bVar) {
        return bVar != null && containsLong(bVar.getMinimumLong()) && containsLong(bVar.getMaximumLong());
    }

    @Override // eh0.b
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LongRange)) {
            return false;
        }
        LongRange longRange = (LongRange) obj;
        return this.min == longRange.min && this.max == longRange.max;
    }

    @Override // eh0.b
    public double getMaximumDouble() {
        return this.max;
    }

    @Override // eh0.b
    public float getMaximumFloat() {
        return this.max;
    }

    @Override // eh0.b
    public int getMaximumInteger() {
        return (int) this.max;
    }

    @Override // eh0.b
    public long getMaximumLong() {
        return this.max;
    }

    @Override // eh0.b
    public Number getMaximumNumber() {
        if (this.maxObject == null) {
            this.maxObject = new Long(this.max);
        }
        return this.maxObject;
    }

    @Override // eh0.b
    public double getMinimumDouble() {
        return this.min;
    }

    @Override // eh0.b
    public float getMinimumFloat() {
        return this.min;
    }

    @Override // eh0.b
    public int getMinimumInteger() {
        return (int) this.min;
    }

    @Override // eh0.b
    public long getMinimumLong() {
        return this.min;
    }

    @Override // eh0.b
    public Number getMinimumNumber() {
        if (this.minObject == null) {
            this.minObject = new Long(this.min);
        }
        return this.minObject;
    }

    @Override // eh0.b
    public int hashCode() {
        if (this.hashCode == 0) {
            this.hashCode = 17;
            int iHashCode = ((17 * 37) + LongRange.class.hashCode()) * 37;
            long j11 = this.min;
            int i11 = (iHashCode + ((int) (j11 ^ (j11 >> 32)))) * 37;
            long j12 = this.max;
            this.hashCode = i11 + ((int) (j12 ^ (j12 >> 32)));
        }
        return this.hashCode;
    }

    @Override // eh0.b
    public boolean overlapsRange(b bVar) {
        if (bVar == null) {
            return false;
        }
        return bVar.containsLong(this.min) || bVar.containsLong(this.max) || containsLong(bVar.getMinimumLong());
    }

    public long[] toArray() {
        int i11 = (int) ((this.max - this.min) + 1);
        long[] jArr = new long[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            jArr[i12] = this.min + ((long) i12);
        }
        return jArr;
    }

    @Override // eh0.b
    public String toString() {
        if (this.toString == null) {
            fh0.b bVar = new fh0.b(32);
            bVar.j("Range[");
            bVar.g(this.min);
            bVar.d(StringUtil.COMMA);
            bVar.g(this.max);
            bVar.d(']');
            this.toString = bVar.toString();
        }
        return this.toString;
    }

    public LongRange(Number number) {
        this.minObject = null;
        this.maxObject = null;
        this.hashCode = 0;
        this.toString = null;
        if (number != null) {
            this.min = number.longValue();
            this.max = number.longValue();
            if (number instanceof Long) {
                Long l11 = (Long) number;
                this.minObject = l11;
                this.maxObject = l11;
                return;
            }
            return;
        }
        throw new IllegalArgumentException("The number must not be null");
    }

    public LongRange(long j11, long j12) {
        this.minObject = null;
        this.maxObject = null;
        this.hashCode = 0;
        this.toString = null;
        if (j12 < j11) {
            this.min = j12;
            this.max = j11;
        } else {
            this.min = j11;
            this.max = j12;
        }
    }

    public LongRange(Number number, Number number2) {
        this.minObject = null;
        this.maxObject = null;
        this.hashCode = 0;
        this.toString = null;
        if (number != null && number2 != null) {
            long jLongValue = number.longValue();
            long jLongValue2 = number2.longValue();
            if (jLongValue2 < jLongValue) {
                this.min = jLongValue2;
                this.max = jLongValue;
                if (number2 instanceof Long) {
                    this.minObject = (Long) number2;
                }
                if (number instanceof Long) {
                    this.maxObject = (Long) number;
                    return;
                }
                return;
            }
            this.min = jLongValue;
            this.max = jLongValue2;
            if (number instanceof Long) {
                this.minObject = (Long) number;
            }
            if (number2 instanceof Long) {
                this.maxObject = (Long) number2;
                return;
            }
            return;
        }
        throw new IllegalArgumentException("The numbers must not be null");
    }
}
