package com.google.common.math;

import com.google.common.primitives.Doubles;
import java.util.Iterator;

/* JADX INFO: compiled from: StatsAccumulator.java */
/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f7889a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private double f7890b = 0.0d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private double f7891c = 0.0d;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private double f7892d = Double.NaN;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private double f7893e = Double.NaN;

    static double g(double previousMean, double value) {
        if (Doubles.f(previousMean)) {
            return value;
        }
        if (Doubles.f(value) || previousMean == value) {
            return previousMean;
        }
        return Double.NaN;
    }

    public void a(double value) {
        long j11 = this.f7889a;
        if (j11 == 0) {
            this.f7889a = 1L;
            this.f7890b = value;
            this.f7892d = value;
            this.f7893e = value;
            if (Doubles.f(value)) {
                return;
            }
            this.f7891c = Double.NaN;
            return;
        }
        this.f7889a = j11 + 1;
        if (Doubles.f(value) && Doubles.f(this.f7890b)) {
            double d11 = this.f7890b;
            double d12 = value - d11;
            double d13 = d11 + (d12 / this.f7889a);
            this.f7890b = d13;
            this.f7891c += d12 * (value - d13);
        } else {
            this.f7890b = g(this.f7890b, value);
            this.f7891c = Double.NaN;
        }
        this.f7892d = Math.min(this.f7892d, value);
        this.f7893e = Math.max(this.f7893e, value);
    }

    public void b(Iterable<? extends Number> values) {
        Iterator<? extends Number> it = values.iterator();
        while (it.hasNext()) {
            a(it.next().doubleValue());
        }
    }

    public void c(Iterator<? extends Number> values) {
        while (values.hasNext()) {
            a(values.next().doubleValue());
        }
    }

    public void d(double... values) {
        for (double d11 : values) {
            a(d11);
        }
    }

    public void e(int... values) {
        for (int i11 : values) {
            a(i11);
        }
    }

    public void f(long... values) {
        for (long j11 : values) {
            a(j11);
        }
    }

    public Stats h() {
        return new Stats(this.f7889a, this.f7890b, this.f7891c, this.f7892d, this.f7893e);
    }
}
