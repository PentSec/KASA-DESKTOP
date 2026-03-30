package org.apache.commons.lang.math;

import eh0.b;
import io.netty.util.internal.StringUtil;
import java.io.Serializable;

/* JADX INFO: loaded from: classes8.dex */
public final class DoubleRange extends b implements Serializable {
    private static final long serialVersionUID = 71849363892740L;
    private transient int hashCode;
    private final double max;
    private transient Double maxObject;
    private final double min;
    private transient Double minObject;
    private transient String toString;

    public DoubleRange(double d11) {
        this.minObject = null;
        this.maxObject = null;
        this.hashCode = 0;
        this.toString = null;
        if (Double.isNaN(d11)) {
            throw new IllegalArgumentException("The number must not be NaN");
        }
        this.min = d11;
        this.max = d11;
    }

    @Override // eh0.b
    public boolean containsDouble(double d11) {
        return d11 >= this.min && d11 <= this.max;
    }

    @Override // eh0.b
    public boolean containsNumber(Number number) {
        if (number == null) {
            return false;
        }
        return containsDouble(number.doubleValue());
    }

    @Override // eh0.b
    public boolean containsRange(b bVar) {
        return bVar != null && containsDouble(bVar.getMinimumDouble()) && containsDouble(bVar.getMaximumDouble());
    }

    @Override // eh0.b
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DoubleRange)) {
            return false;
        }
        DoubleRange doubleRange = (DoubleRange) obj;
        return Double.doubleToLongBits(this.min) == Double.doubleToLongBits(doubleRange.min) && Double.doubleToLongBits(this.max) == Double.doubleToLongBits(doubleRange.max);
    }

    @Override // eh0.b
    public double getMaximumDouble() {
        return this.max;
    }

    @Override // eh0.b
    public float getMaximumFloat() {
        return (float) this.max;
    }

    @Override // eh0.b
    public int getMaximumInteger() {
        return (int) this.max;
    }

    @Override // eh0.b
    public long getMaximumLong() {
        return (long) this.max;
    }

    @Override // eh0.b
    public Number getMaximumNumber() {
        if (this.maxObject == null) {
            this.maxObject = new Double(this.max);
        }
        return this.maxObject;
    }

    @Override // eh0.b
    public double getMinimumDouble() {
        return this.min;
    }

    @Override // eh0.b
    public float getMinimumFloat() {
        return (float) this.min;
    }

    @Override // eh0.b
    public int getMinimumInteger() {
        return (int) this.min;
    }

    @Override // eh0.b
    public long getMinimumLong() {
        return (long) this.min;
    }

    @Override // eh0.b
    public Number getMinimumNumber() {
        if (this.minObject == null) {
            this.minObject = new Double(this.min);
        }
        return this.minObject;
    }

    @Override // eh0.b
    public int hashCode() {
        if (this.hashCode == 0) {
            this.hashCode = 17;
            this.hashCode = (17 * 37) + DoubleRange.class.hashCode();
            long jDoubleToLongBits = Double.doubleToLongBits(this.min);
            this.hashCode = (this.hashCode * 37) + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >> 32)));
            long jDoubleToLongBits2 = Double.doubleToLongBits(this.max);
            this.hashCode = (this.hashCode * 37) + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >> 32)));
        }
        return this.hashCode;
    }

    @Override // eh0.b
    public boolean overlapsRange(b bVar) {
        if (bVar == null) {
            return false;
        }
        return bVar.containsDouble(this.min) || bVar.containsDouble(this.max) || containsDouble(bVar.getMinimumDouble());
    }

    @Override // eh0.b
    public String toString() {
        if (this.toString == null) {
            fh0.b bVar = new fh0.b(32);
            bVar.j("Range[");
            bVar.e(this.min);
            bVar.d(StringUtil.COMMA);
            bVar.e(this.max);
            bVar.d(']');
            this.toString = bVar.toString();
        }
        return this.toString;
    }

    public DoubleRange(Number number) {
        this.minObject = null;
        this.maxObject = null;
        this.hashCode = 0;
        this.toString = null;
        if (number != null) {
            double dDoubleValue = number.doubleValue();
            this.min = dDoubleValue;
            double dDoubleValue2 = number.doubleValue();
            this.max = dDoubleValue2;
            if (!Double.isNaN(dDoubleValue) && !Double.isNaN(dDoubleValue2)) {
                if (number instanceof Double) {
                    Double d11 = (Double) number;
                    this.minObject = d11;
                    this.maxObject = d11;
                    return;
                }
                return;
            }
            throw new IllegalArgumentException("The number must not be NaN");
        }
        throw new IllegalArgumentException("The number must not be null");
    }

    public DoubleRange(double d11, double d12) {
        this.minObject = null;
        this.maxObject = null;
        this.hashCode = 0;
        this.toString = null;
        if (Double.isNaN(d11) || Double.isNaN(d12)) {
            throw new IllegalArgumentException("The numbers must not be NaN");
        }
        if (d12 < d11) {
            this.min = d12;
            this.max = d11;
        } else {
            this.min = d11;
            this.max = d12;
        }
    }

    public DoubleRange(Number number, Number number2) {
        this.minObject = null;
        this.maxObject = null;
        this.hashCode = 0;
        this.toString = null;
        if (number != null && number2 != null) {
            double dDoubleValue = number.doubleValue();
            double dDoubleValue2 = number2.doubleValue();
            if (Double.isNaN(dDoubleValue) || Double.isNaN(dDoubleValue2)) {
                throw new IllegalArgumentException("The numbers must not be NaN");
            }
            if (dDoubleValue2 < dDoubleValue) {
                this.min = dDoubleValue2;
                this.max = dDoubleValue;
                if (number2 instanceof Double) {
                    this.minObject = (Double) number2;
                }
                if (number instanceof Double) {
                    this.maxObject = (Double) number;
                    return;
                }
                return;
            }
            this.min = dDoubleValue;
            this.max = dDoubleValue2;
            if (number instanceof Double) {
                this.minObject = (Double) number;
            }
            if (number2 instanceof Double) {
                this.maxObject = (Double) number2;
                return;
            }
            return;
        }
        throw new IllegalArgumentException("The numbers must not be null");
    }
}
