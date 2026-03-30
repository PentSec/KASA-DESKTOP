package org.apache.commons.lang.math;

import eh0.b;
import io.netty.util.internal.StringUtil;
import java.io.Serializable;

/* JADX INFO: loaded from: classes8.dex */
public final class NumberRange extends b implements Serializable {
    private static final long serialVersionUID = 71849363892710L;
    private final Number max;
    private final Number min;
    private transient int hashCode = 0;
    private transient String toString = null;

    public NumberRange(Number number) {
        if (number == null) {
            throw new IllegalArgumentException("The number must not be null");
        }
        if (!(number instanceof Comparable)) {
            throw new IllegalArgumentException("The number must implement Comparable");
        }
        if ((number instanceof Double) && ((Double) number).isNaN()) {
            throw new IllegalArgumentException("The number must not be NaN");
        }
        if ((number instanceof Float) && ((Float) number).isNaN()) {
            throw new IllegalArgumentException("The number must not be NaN");
        }
        this.min = number;
        this.max = number;
    }

    @Override // eh0.b
    public boolean containsNumber(Number number) {
        if (number == null) {
            return false;
        }
        if (number.getClass() == this.min.getClass()) {
            return ((Comparable) this.min).compareTo(number) <= 0 && ((Comparable) this.max).compareTo(number) >= 0;
        }
        throw new IllegalArgumentException("The number must be of the same type as the range numbers");
    }

    @Override // eh0.b
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof NumberRange)) {
            return false;
        }
        NumberRange numberRange = (NumberRange) obj;
        return this.min.equals(numberRange.min) && this.max.equals(numberRange.max);
    }

    @Override // eh0.b
    public Number getMaximumNumber() {
        return this.max;
    }

    @Override // eh0.b
    public Number getMinimumNumber() {
        return this.min;
    }

    @Override // eh0.b
    public int hashCode() {
        if (this.hashCode == 0) {
            this.hashCode = 17;
            int iHashCode = (17 * 37) + NumberRange.class.hashCode();
            this.hashCode = iHashCode;
            int iHashCode2 = (iHashCode * 37) + this.min.hashCode();
            this.hashCode = iHashCode2;
            this.hashCode = (iHashCode2 * 37) + this.max.hashCode();
        }
        return this.hashCode;
    }

    @Override // eh0.b
    public String toString() {
        if (this.toString == null) {
            fh0.b bVar = new fh0.b(32);
            bVar.j("Range[");
            bVar.h(this.min);
            bVar.d(StringUtil.COMMA);
            bVar.h(this.max);
            bVar.d(']');
            this.toString = bVar.toString();
        }
        return this.toString;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NumberRange(Number number, Number number2) {
        if (number != 0 && number2 != null) {
            if (number.getClass() == number2.getClass()) {
                if (number instanceof Comparable) {
                    if (number instanceof Double) {
                        if (((Double) number).isNaN() || ((Double) number2).isNaN()) {
                            throw new IllegalArgumentException("The number must not be NaN");
                        }
                    } else if ((number instanceof Float) && (((Float) number).isNaN() || ((Float) number2).isNaN())) {
                        throw new IllegalArgumentException("The number must not be NaN");
                    }
                    int iCompareTo = ((Comparable) number).compareTo(number2);
                    if (iCompareTo == 0) {
                        this.min = number;
                        this.max = number;
                        return;
                    } else if (iCompareTo > 0) {
                        this.min = number2;
                        this.max = number;
                        return;
                    } else {
                        this.min = number;
                        this.max = number2;
                        return;
                    }
                }
                throw new IllegalArgumentException("The numbers must implement Comparable");
            }
            throw new IllegalArgumentException("The numbers must be of the same type");
        }
        throw new IllegalArgumentException("The numbers must not be null");
    }
}
