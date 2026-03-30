package com.github.mikephil.charting.highlight;

/* JADX INFO: loaded from: classes.dex */
public final class Range {
    public float from;

    /* JADX INFO: renamed from: to, reason: collision with root package name */
    public float f3848to;

    public Range(float f11, float f12) {
        this.from = f11;
        this.f3848to = f12;
    }

    public boolean contains(float f11) {
        return f11 > this.from && f11 <= this.f3848to;
    }

    public boolean isLarger(float f11) {
        return f11 > this.f3848to;
    }

    public boolean isSmaller(float f11) {
        return f11 < this.from;
    }
}
