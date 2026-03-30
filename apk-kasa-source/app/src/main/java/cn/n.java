package cn;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: RateLimiter.java */
/* JADX INFO: loaded from: classes3.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private double f2156a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private double f2157b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private double f2158c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f2159d = TimeUnit.MILLISECONDS.convert(System.nanoTime(), TimeUnit.NANOSECONDS);

    public n(double d11, double d12) {
        this.f2158c = this.f2156a;
        this.f2156a = d11;
        this.f2157b = d12;
        this.f2158c = d11;
    }

    private void f() {
        long jConvert = TimeUnit.MILLISECONDS.convert(System.nanoTime(), TimeUnit.NANOSECONDS);
        long j11 = jConvert - this.f2159d;
        this.f2159d = jConvert;
        double d11 = this.f2158c;
        double d12 = this.f2156a;
        double d13 = d11 + (j11 * (d12 / this.f2157b));
        this.f2158c = d13;
        if (d13 > d12) {
            this.f2158c = d12;
        }
    }

    public void a() {
        this.f2158c = 0.0d;
        this.f2159d = TimeUnit.MILLISECONDS.convert(System.nanoTime(), TimeUnit.NANOSECONDS);
    }

    public boolean b() {
        if (this.f2158c < 1.0d) {
            f();
        }
        return this.f2158c >= 1.0d;
    }

    public boolean c() {
        return d(false);
    }

    public boolean d(boolean z11) {
        f();
        if (z11) {
            return false;
        }
        double d11 = this.f2158c;
        if (d11 < 1.0d) {
            return true;
        }
        this.f2158c = d11 - 1.0d;
        return false;
    }

    public void e(double d11) {
        this.f2157b = d11;
    }
}
