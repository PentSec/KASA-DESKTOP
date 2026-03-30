package org.apache.commons.lang.mutable;

import eh0.a;

/* JADX INFO: loaded from: classes8.dex */
public class MutableDouble extends Number implements Comparable {
    private static final long serialVersionUID = 1587163916;
    private double value;

    public MutableDouble() {
    }

    public void add(double d11) {
        this.value += d11;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        return a.a(this.value, ((MutableDouble) obj).value);
    }

    public void decrement() {
        this.value -= 1.0d;
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return this.value;
    }

    public boolean equals(Object obj) {
        return (obj instanceof MutableDouble) && Double.doubleToLongBits(((MutableDouble) obj).value) == Double.doubleToLongBits(this.value);
    }

    @Override // java.lang.Number
    public float floatValue() {
        return (float) this.value;
    }

    public Object getValue() {
        return new Double(this.value);
    }

    public int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.value);
        return (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
    }

    public void increment() {
        this.value += 1.0d;
    }

    @Override // java.lang.Number
    public int intValue() {
        return (int) this.value;
    }

    public boolean isInfinite() {
        return Double.isInfinite(this.value);
    }

    public boolean isNaN() {
        return Double.isNaN(this.value);
    }

    @Override // java.lang.Number
    public long longValue() {
        return (long) this.value;
    }

    public void setValue(double d11) {
        this.value = d11;
    }

    public void subtract(double d11) {
        this.value -= d11;
    }

    public Double toDouble() {
        return new Double(doubleValue());
    }

    public String toString() {
        return String.valueOf(this.value);
    }

    public MutableDouble(double d11) {
        this.value = d11;
    }

    public void add(Number number) {
        this.value += number.doubleValue();
    }

    public void setValue(Object obj) {
        setValue(((Number) obj).doubleValue());
    }

    public void subtract(Number number) {
        this.value -= number.doubleValue();
    }

    public MutableDouble(Number number) {
        this.value = number.doubleValue();
    }

    public MutableDouble(String str) throws NumberFormatException {
        this.value = Double.parseDouble(str);
    }
}
