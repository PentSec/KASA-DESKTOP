package org.apache.commons.lang.math;

import eh0.b;
import io.netty.util.internal.StringUtil;
import java.io.Serializable;

/* JADX INFO: loaded from: classes8.dex */
public final class IntRange extends b implements Serializable {
    private static final long serialVersionUID = 71849363892730L;
    private transient int hashCode;
    private final int max;
    private transient Integer maxObject;
    private final int min;
    private transient Integer minObject;
    private transient String toString;

    public IntRange(int i11) {
        this.minObject = null;
        this.maxObject = null;
        this.hashCode = 0;
        this.toString = null;
        this.min = i11;
        this.max = i11;
    }

    @Override // eh0.b
    public boolean containsInteger(int i11) {
        return i11 >= this.min && i11 <= this.max;
    }

    @Override // eh0.b
    public boolean containsNumber(Number number) {
        if (number == null) {
            return false;
        }
        return containsInteger(number.intValue());
    }

    @Override // eh0.b
    public boolean containsRange(b bVar) {
        return bVar != null && containsInteger(bVar.getMinimumInteger()) && containsInteger(bVar.getMaximumInteger());
    }

    @Override // eh0.b
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof IntRange)) {
            return false;
        }
        IntRange intRange = (IntRange) obj;
        return this.min == intRange.min && this.max == intRange.max;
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
        return this.max;
    }

    @Override // eh0.b
    public long getMaximumLong() {
        return this.max;
    }

    @Override // eh0.b
    public Number getMaximumNumber() {
        if (this.maxObject == null) {
            this.maxObject = new Integer(this.max);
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
        return this.min;
    }

    @Override // eh0.b
    public long getMinimumLong() {
        return this.min;
    }

    @Override // eh0.b
    public Number getMinimumNumber() {
        if (this.minObject == null) {
            this.minObject = new Integer(this.min);
        }
        return this.minObject;
    }

    @Override // eh0.b
    public int hashCode() {
        if (this.hashCode == 0) {
            this.hashCode = 17;
            this.hashCode = (((((17 * 37) + IntRange.class.hashCode()) * 37) + this.min) * 37) + this.max;
        }
        return this.hashCode;
    }

    @Override // eh0.b
    public boolean overlapsRange(b bVar) {
        if (bVar == null) {
            return false;
        }
        return bVar.containsInteger(this.min) || bVar.containsInteger(this.max) || containsInteger(bVar.getMinimumInteger());
    }

    public int[] toArray() {
        int i11 = (this.max - this.min) + 1;
        int[] iArr = new int[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            iArr[i12] = this.min + i12;
        }
        return iArr;
    }

    @Override // eh0.b
    public String toString() {
        if (this.toString == null) {
            fh0.b bVar = new fh0.b(32);
            bVar.j("Range[");
            bVar.f(this.min);
            bVar.d(StringUtil.COMMA);
            bVar.f(this.max);
            bVar.d(']');
            this.toString = bVar.toString();
        }
        return this.toString;
    }

    public IntRange(Number number) {
        this.minObject = null;
        this.maxObject = null;
        this.hashCode = 0;
        this.toString = null;
        if (number != null) {
            this.min = number.intValue();
            this.max = number.intValue();
            if (number instanceof Integer) {
                Integer num = (Integer) number;
                this.minObject = num;
                this.maxObject = num;
                return;
            }
            return;
        }
        throw new IllegalArgumentException("The number must not be null");
    }

    public IntRange(int i11, int i12) {
        this.minObject = null;
        this.maxObject = null;
        this.hashCode = 0;
        this.toString = null;
        if (i12 < i11) {
            this.min = i12;
            this.max = i11;
        } else {
            this.min = i11;
            this.max = i12;
        }
    }

    public IntRange(Number number, Number number2) {
        this.minObject = null;
        this.maxObject = null;
        this.hashCode = 0;
        this.toString = null;
        if (number != null && number2 != null) {
            int iIntValue = number.intValue();
            int iIntValue2 = number2.intValue();
            if (iIntValue2 < iIntValue) {
                this.min = iIntValue2;
                this.max = iIntValue;
                if (number2 instanceof Integer) {
                    this.minObject = (Integer) number2;
                }
                if (number instanceof Integer) {
                    this.maxObject = (Integer) number;
                    return;
                }
                return;
            }
            this.min = iIntValue;
            this.max = iIntValue2;
            if (number instanceof Integer) {
                this.minObject = (Integer) number;
            }
            if (number2 instanceof Integer) {
                this.maxObject = (Integer) number2;
                return;
            }
            return;
        }
        throw new IllegalArgumentException("The numbers must not be null");
    }
}
