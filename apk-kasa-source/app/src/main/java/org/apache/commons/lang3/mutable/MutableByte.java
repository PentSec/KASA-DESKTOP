package org.apache.commons.lang3.mutable;

import hh0.a;

/* JADX INFO: loaded from: classes8.dex */
public class MutableByte extends Number implements Comparable<MutableByte> {
    private static final long serialVersionUID = -1585823265;
    private byte value;

    public MutableByte() {
    }

    public void add(byte b11) {
        this.value = (byte) (this.value + b11);
    }

    public byte addAndGet(byte b11) {
        byte b12 = (byte) (this.value + b11);
        this.value = b12;
        return b12;
    }

    @Override // java.lang.Number
    public byte byteValue() {
        return this.value;
    }

    public void decrement() {
        this.value = (byte) (this.value - 1);
    }

    public byte decrementAndGet() {
        byte b11 = (byte) (this.value - 1);
        this.value = b11;
        return b11;
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return this.value;
    }

    public boolean equals(Object obj) {
        return (obj instanceof MutableByte) && this.value == ((MutableByte) obj).byteValue();
    }

    @Override // java.lang.Number
    public float floatValue() {
        return this.value;
    }

    public byte getAndAdd(byte b11) {
        byte b12 = this.value;
        this.value = (byte) (b11 + b12);
        return b12;
    }

    public byte getAndDecrement() {
        byte b11 = this.value;
        this.value = (byte) (b11 - 1);
        return b11;
    }

    public byte getAndIncrement() {
        byte b11 = this.value;
        this.value = (byte) (b11 + 1);
        return b11;
    }

    public int hashCode() {
        return this.value;
    }

    public void increment() {
        this.value = (byte) (this.value + 1);
    }

    public byte incrementAndGet() {
        byte b11 = (byte) (this.value + 1);
        this.value = b11;
        return b11;
    }

    @Override // java.lang.Number
    public int intValue() {
        return this.value;
    }

    @Override // java.lang.Number
    public long longValue() {
        return this.value;
    }

    public void subtract(byte b11) {
        this.value = (byte) (this.value - b11);
    }

    public Byte toByte() {
        return Byte.valueOf(byteValue());
    }

    public String toString() {
        return String.valueOf((int) this.value);
    }

    public MutableByte(byte b11) {
        this.value = b11;
    }

    public void add(Number number) {
        this.value = (byte) (this.value + number.byteValue());
    }

    public byte addAndGet(Number number) {
        byte bByteValue = (byte) (this.value + number.byteValue());
        this.value = bByteValue;
        return bByteValue;
    }

    @Override // java.lang.Comparable
    public int compareTo(MutableByte mutableByte) {
        return a.a(this.value, mutableByte.value);
    }

    /* JADX INFO: renamed from: getValue, reason: merged with bridge method [inline-methods] */
    public Byte m159getValue() {
        return Byte.valueOf(this.value);
    }

    public void setValue(byte b11) {
        this.value = b11;
    }

    public void subtract(Number number) {
        this.value = (byte) (this.value - number.byteValue());
    }

    public byte getAndAdd(Number number) {
        byte b11 = this.value;
        this.value = (byte) (number.byteValue() + b11);
        return b11;
    }

    public void setValue(Number number) {
        this.value = number.byteValue();
    }

    public MutableByte(Number number) {
        this.value = number.byteValue();
    }

    public MutableByte(String str) {
        this.value = Byte.parseByte(str);
    }
}
