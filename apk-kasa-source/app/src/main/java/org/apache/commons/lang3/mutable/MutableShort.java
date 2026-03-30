package org.apache.commons.lang3.mutable;

import hh0.a;

/* JADX INFO: loaded from: classes8.dex */
public class MutableShort extends Number implements Comparable<MutableShort> {
    private static final long serialVersionUID = -2135791679;
    private short value;

    public MutableShort() {
    }

    public void add(short s11) {
        this.value = (short) (this.value + s11);
    }

    public short addAndGet(short s11) {
        short s12 = (short) (this.value + s11);
        this.value = s12;
        return s12;
    }

    public void decrement() {
        this.value = (short) (this.value - 1);
    }

    public short decrementAndGet() {
        short s11 = (short) (this.value - 1);
        this.value = s11;
        return s11;
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return this.value;
    }

    public boolean equals(Object obj) {
        return (obj instanceof MutableShort) && this.value == ((MutableShort) obj).shortValue();
    }

    @Override // java.lang.Number
    public float floatValue() {
        return this.value;
    }

    public short getAndAdd(short s11) {
        short s12 = this.value;
        this.value = (short) (s11 + s12);
        return s12;
    }

    public short getAndDecrement() {
        short s11 = this.value;
        this.value = (short) (s11 - 1);
        return s11;
    }

    public short getAndIncrement() {
        short s11 = this.value;
        this.value = (short) (s11 + 1);
        return s11;
    }

    public int hashCode() {
        return this.value;
    }

    public void increment() {
        this.value = (short) (this.value + 1);
    }

    public short incrementAndGet() {
        short s11 = (short) (this.value + 1);
        this.value = s11;
        return s11;
    }

    @Override // java.lang.Number
    public int intValue() {
        return this.value;
    }

    @Override // java.lang.Number
    public long longValue() {
        return this.value;
    }

    @Override // java.lang.Number
    public short shortValue() {
        return this.value;
    }

    public void subtract(short s11) {
        this.value = (short) (this.value - s11);
    }

    public Short toShort() {
        return Short.valueOf(shortValue());
    }

    public String toString() {
        return String.valueOf((int) this.value);
    }

    public MutableShort(short s11) {
        this.value = s11;
    }

    public void add(Number number) {
        this.value = (short) (this.value + number.shortValue());
    }

    public short addAndGet(Number number) {
        short sShortValue = (short) (this.value + number.shortValue());
        this.value = sShortValue;
        return sShortValue;
    }

    @Override // java.lang.Comparable
    public int compareTo(MutableShort mutableShort) {
        return a.d(this.value, mutableShort.value);
    }

    public Short getValue() {
        return Short.valueOf(this.value);
    }

    public void setValue(short s11) {
        this.value = s11;
    }

    public void subtract(Number number) {
        this.value = (short) (this.value - number.shortValue());
    }

    public short getAndAdd(Number number) {
        short s11 = this.value;
        this.value = (short) (number.shortValue() + s11);
        return s11;
    }

    public void setValue(Number number) {
        this.value = number.shortValue();
    }

    public MutableShort(Number number) {
        this.value = number.shortValue();
    }

    public MutableShort(String str) {
        this.value = Short.parseShort(str);
    }
}
