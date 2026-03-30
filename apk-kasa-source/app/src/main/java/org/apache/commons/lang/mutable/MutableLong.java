package org.apache.commons.lang.mutable;

/* JADX INFO: loaded from: classes8.dex */
public class MutableLong extends Number implements Comparable {
    private static final long serialVersionUID = 62986528375L;
    private long value;

    public MutableLong() {
    }

    public void add(long j11) {
        this.value += j11;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        long j11 = ((MutableLong) obj).value;
        long j12 = this.value;
        if (j12 < j11) {
            return -1;
        }
        return j12 == j11 ? 0 : 1;
    }

    public void decrement() {
        this.value--;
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

    public Object getValue() {
        return new Long(this.value);
    }

    public int hashCode() {
        long j11 = this.value;
        return (int) (j11 ^ (j11 >>> 32));
    }

    public void increment() {
        this.value++;
    }

    @Override // java.lang.Number
    public int intValue() {
        return (int) this.value;
    }

    @Override // java.lang.Number
    public long longValue() {
        return this.value;
    }

    public void setValue(long j11) {
        this.value = j11;
    }

    public void subtract(long j11) {
        this.value -= j11;
    }

    public Long toLong() {
        return new Long(longValue());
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

    public void setValue(Object obj) {
        setValue(((Number) obj).longValue());
    }

    public void subtract(Number number) {
        this.value -= number.longValue();
    }

    public MutableLong(Number number) {
        this.value = number.longValue();
    }

    public MutableLong(String str) throws NumberFormatException {
        this.value = Long.parseLong(str);
    }
}
