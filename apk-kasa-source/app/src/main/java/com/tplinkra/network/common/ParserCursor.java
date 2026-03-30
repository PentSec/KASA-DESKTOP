package com.tplinkra.network.common;

/* JADX INFO: loaded from: classes7.dex */
public class ParserCursor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f73327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f73328b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f73329c;

    public ParserCursor(int i11, int i12) {
        if (i11 < 0) {
            throw new IndexOutOfBoundsException("Lower bound cannot be negative");
        }
        if (i11 > i12) {
            throw new IndexOutOfBoundsException("Lower bound cannot be greater then upper bound");
        }
        this.f73327a = i11;
        this.f73328b = i12;
        this.f73329c = i11;
    }

    public boolean a() {
        return this.f73329c >= this.f73328b;
    }

    public void b(int i11) {
        if (i11 < this.f73327a) {
            throw new IndexOutOfBoundsException("pos: " + i11 + " < lowerBound: " + this.f73327a);
        }
        if (i11 <= this.f73328b) {
            this.f73329c = i11;
            return;
        }
        throw new IndexOutOfBoundsException("pos: " + i11 + " > upperBound: " + this.f73328b);
    }

    public int getLowerBound() {
        return this.f73327a;
    }

    public int getPos() {
        return this.f73329c;
    }

    public int getUpperBound() {
        return this.f73328b;
    }

    public String toString() {
        return '[' + Integer.toString(this.f73327a) + '>' + Integer.toString(this.f73329c) + '>' + Integer.toString(this.f73328b) + ']';
    }
}
