package org.apache.commons.lang3.mutable;

import hh0.a;

/* JADX INFO: loaded from: classes8.dex */
public class MutableInt extends Number implements Comparable<MutableInt> {
    private static final long serialVersionUID = 512176391864L;
    private int value;

    public MutableInt() {
    }

    public void add(int i11) {
        this.value += i11;
    }

    public int addAndGet(int i11) {
        int i12 = this.value + i11;
        this.value = i12;
        return i12;
    }

    public void decrement() {
        this.value--;
    }

    public int decrementAndGet() {
        int i11 = this.value - 1;
        this.value = i11;
        return i11;
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return this.value;
    }

    public boolean equals(Object obj) {
        return (obj instanceof MutableInt) && this.value == ((MutableInt) obj).intValue();
    }

    @Override // java.lang.Number
    public float floatValue() {
        return this.value;
    }

    public int getAndAdd(int i11) {
        int i12 = this.value;
        this.value = i11 + i12;
        return i12;
    }

    public int getAndDecrement() {
        int i11 = this.value;
        this.value = i11 - 1;
        return i11;
    }

    public int getAndIncrement() {
        int i11 = this.value;
        this.value = i11 + 1;
        return i11;
    }

    public int hashCode() {
        return this.value;
    }

    public void increment() {
        this.value++;
    }

    public int incrementAndGet() {
        int i11 = this.value + 1;
        this.value = i11;
        return i11;
    }

    @Override // java.lang.Number
    public int intValue() {
        return this.value;
    }

    @Override // java.lang.Number
    public long longValue() {
        return this.value;
    }

    public void subtract(int i11) {
        this.value -= i11;
    }

    public Integer toInteger() {
        return Integer.valueOf(intValue());
    }

    public String toString() {
        return String.valueOf(this.value);
    }

    public MutableInt(int i11) {
        this.value = i11;
    }

    public void add(Number number) {
        this.value += number.intValue();
    }

    public int addAndGet(Number number) {
        int iIntValue = this.value + number.intValue();
        this.value = iIntValue;
        return iIntValue;
    }

    @Override // java.lang.Comparable
    public int compareTo(MutableInt mutableInt) {
        return a.b(this.value, mutableInt.value);
    }

    /* JADX INFO: renamed from: getValue, reason: merged with bridge method [inline-methods] */
    public Integer m162getValue() {
        return Integer.valueOf(this.value);
    }

    public void setValue(int i11) {
        this.value = i11;
    }

    public void subtract(Number number) {
        this.value -= number.intValue();
    }

    public int getAndAdd(Number number) {
        int i11 = this.value;
        this.value = number.intValue() + i11;
        return i11;
    }

    public void setValue(Number number) {
        this.value = number.intValue();
    }

    public MutableInt(Number number) {
        this.value = number.intValue();
    }

    public MutableInt(String str) {
        this.value = Integer.parseInt(str);
    }
}
