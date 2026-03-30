package org.apache.commons.lang3.mutable;

/* JADX INFO: loaded from: classes8.dex */
public class MutableFloat extends Number implements Comparable<MutableFloat> {
    private static final long serialVersionUID = 5787169186L;
    private float value;

    public MutableFloat() {
    }

    public void add(float f11) {
        this.value += f11;
    }

    public float addAndGet(float f11) {
        float f12 = this.value + f11;
        this.value = f12;
        return f12;
    }

    public void decrement() {
        this.value -= 1.0f;
    }

    public float decrementAndGet() {
        float f11 = this.value - 1.0f;
        this.value = f11;
        return f11;
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return this.value;
    }

    public boolean equals(Object obj) {
        return (obj instanceof MutableFloat) && Float.floatToIntBits(((MutableFloat) obj).value) == Float.floatToIntBits(this.value);
    }

    @Override // java.lang.Number
    public float floatValue() {
        return this.value;
    }

    public float getAndAdd(float f11) {
        float f12 = this.value;
        this.value = f11 + f12;
        return f12;
    }

    public float getAndDecrement() {
        float f11 = this.value;
        this.value = f11 - 1.0f;
        return f11;
    }

    public float getAndIncrement() {
        float f11 = this.value;
        this.value = 1.0f + f11;
        return f11;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.value);
    }

    public void increment() {
        this.value += 1.0f;
    }

    public float incrementAndGet() {
        float f11 = this.value + 1.0f;
        this.value = f11;
        return f11;
    }

    @Override // java.lang.Number
    public int intValue() {
        return (int) this.value;
    }

    public boolean isInfinite() {
        return Float.isInfinite(this.value);
    }

    public boolean isNaN() {
        return Float.isNaN(this.value);
    }

    @Override // java.lang.Number
    public long longValue() {
        return (long) this.value;
    }

    public void subtract(float f11) {
        this.value -= f11;
    }

    public Float toFloat() {
        return Float.valueOf(floatValue());
    }

    public String toString() {
        return String.valueOf(this.value);
    }

    public MutableFloat(float f11) {
        this.value = f11;
    }

    public void add(Number number) {
        this.value += number.floatValue();
    }

    public float addAndGet(Number number) {
        float fFloatValue = this.value + number.floatValue();
        this.value = fFloatValue;
        return fFloatValue;
    }

    @Override // java.lang.Comparable
    public int compareTo(MutableFloat mutableFloat) {
        return Float.compare(this.value, mutableFloat.value);
    }

    /* JADX INFO: renamed from: getValue, reason: merged with bridge method [inline-methods] */
    public Float m161getValue() {
        return Float.valueOf(this.value);
    }

    public void setValue(float f11) {
        this.value = f11;
    }

    public void subtract(Number number) {
        this.value -= number.floatValue();
    }

    public float getAndAdd(Number number) {
        float f11 = this.value;
        this.value = number.floatValue() + f11;
        return f11;
    }

    public void setValue(Number number) {
        this.value = number.floatValue();
    }

    public MutableFloat(Number number) {
        this.value = number.floatValue();
    }

    public MutableFloat(String str) {
        this.value = Float.parseFloat(str);
    }
}
