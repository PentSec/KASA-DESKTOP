package org.apache.commons.lang3.mutable;

import hh0.a;

/* JADX INFO: loaded from: classes8.dex */
public class MutableLong extends Number implements Comparable<MutableLong> {
    private static final long serialVersionUID = 62986528375L;
    private long value;

    public MutableLong() {
    }

    public void add(long j11) {
        this.value += j11;
    }

    public long addAndGet(long j11) {
        long j12 = this.value + j11;
        this.value = j12;
        return j12;
    }

    public void decrement() {
        this.value--;
    }

    public long decrementAndGet() {
        long j11 = this.value - 1;
        this.value = j11;
        return j11;
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return this.value;
    }

    public boolean equals(Object obj) {
        return (obj instanceof MutableLong) && this.value == ((MutableLong) obj).longValue();
    }

    @Override // java.lang.Number
    public float floatValue() {
        return this.value;
    }

    public long getAndAdd(long j11) {
        long j12 = this.value;
        this.value = j11 + j12;
        return j12;
    }

    public long getAndDecrement() {
        long j11 = this.value;
        this.value = j11 - 1;
        return j11;
    }

    public long getAndIncrement() {
        long j11 = this.value;
        this.value = 1 + j11;
        return j11;
    }

    public int hashCode() {
        long j11 = this.value;
        return (int) (j11 ^ (j11 >>> 32));
    }

    public void increment() {
        this.value++;
    }

    public long incrementAndGet() {
        long j11 = this.value + 1;
        this.value = j11;
        return j11;
    }

    @Override // java.lang.Number
    public int intValue() {
        return (int) this.value;
    }

    @Override // java.lang.Number
    public long longValue() {
        return this.value;
    }

    public void subtract(long j11) {
        this.value -= j11;
    }

    public Long toLong() {
        return Long.valueOf(longValue());
    }

    public String toString() {
        return String.valueOf(this.value);
    }

    public MutableLong(long j11) {
        this.value = j11;
    }

    public void add(Number number) {
        this.value += number.longValue();
    }

    public long addAndGet(Number number) {
        long jLongValue = this.value + number.longValue();
        this.value = jLongValue;
        return jLongValue;
    }

    @Override // java.lang.Comparable
    public int compareTo(MutableLong mutableLong) {
        return a.c(this.value, mutableLong.value);
    }

    /* JADX INFO: renamed from: getValue, reason: merged with bridge method [inline-methods] */
    public Long m163getValue() {
        return Long.valueOf(this.value);
    }

    public void setValue(long j11) {
        this.value = j11;
    }

    public void subtract(Number number) {
        this.value -= number.longValue();
    }

    public long getAndAdd(Number number) {
        long j11 = this.value;
        this.value = number.longValue() + j11;
        return j11;
    }

    public void setValue(Number number) {
        this.value = number.longValue();
    }

    public MutableLong(Number number) {
        this.value = number.longValue();
    }

    public MutableLong(String str) {
        this.value = Long.parseLong(str);
    }
}
