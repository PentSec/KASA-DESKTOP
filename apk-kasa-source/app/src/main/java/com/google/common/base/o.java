package com.google.common.base;

import com.tplink.libtpmediastatistics.SSLClient;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Stopwatch.java */
/* JADX INFO: loaded from: classes2.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s f7159a = s.b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f7160b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f7161c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f7162d;

    /* JADX INFO: compiled from: Stopwatch.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f7163a;

        static {
            int[] iArr = new int[TimeUnit.values().length];
            f7163a = iArr;
            try {
                iArr[TimeUnit.NANOSECONDS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7163a[TimeUnit.MICROSECONDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7163a[TimeUnit.MILLISECONDS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f7163a[TimeUnit.SECONDS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f7163a[TimeUnit.MINUTES.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f7163a[TimeUnit.HOURS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f7163a[TimeUnit.DAYS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    o() {
    }

    private static String a(TimeUnit unit) {
        switch (a.f7163a[unit.ordinal()]) {
            case 1:
                return "ns";
            case 2:
                return "μs";
            case 3:
                return "ms";
            case 4:
                return "s";
            case 5:
                return "min";
            case 6:
                return "h";
            case 7:
                return "d";
            default:
                throw new AssertionError();
        }
    }

    private static TimeUnit b(long nanos) {
        TimeUnit timeUnit = TimeUnit.DAYS;
        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
        if (timeUnit.convert(nanos, timeUnit2) > 0) {
            return timeUnit;
        }
        TimeUnit timeUnit3 = TimeUnit.HOURS;
        if (timeUnit3.convert(nanos, timeUnit2) > 0) {
            return timeUnit3;
        }
        TimeUnit timeUnit4 = TimeUnit.MINUTES;
        if (timeUnit4.convert(nanos, timeUnit2) > 0) {
            return timeUnit4;
        }
        TimeUnit timeUnit5 = TimeUnit.SECONDS;
        if (timeUnit5.convert(nanos, timeUnit2) > 0) {
            return timeUnit5;
        }
        TimeUnit timeUnit6 = TimeUnit.MILLISECONDS;
        if (timeUnit6.convert(nanos, timeUnit2) > 0) {
            return timeUnit6;
        }
        TimeUnit timeUnit7 = TimeUnit.MICROSECONDS;
        return timeUnit7.convert(nanos, timeUnit2) > 0 ? timeUnit7 : timeUnit2;
    }

    public static o c() {
        return new o().g();
    }

    public static o d() {
        return new o();
    }

    private long f() {
        return this.f7160b ? (this.f7159a.a() - this.f7162d) + this.f7161c : this.f7161c;
    }

    public long e(TimeUnit desiredUnit) {
        return desiredUnit.convert(f(), TimeUnit.NANOSECONDS);
    }

    public o g() {
        l.x(!this.f7160b, "This stopwatch is already running.");
        this.f7160b = true;
        this.f7162d = this.f7159a.a();
        return this;
    }

    public o h() {
        long jA = this.f7159a.a();
        l.x(this.f7160b, "This stopwatch is already stopped.");
        this.f7160b = false;
        this.f7161c += jA - this.f7162d;
        return this;
    }

    public String toString() {
        long jF = f();
        TimeUnit timeUnitB = b(jF);
        return k.b(jF / TimeUnit.NANOSECONDS.convert(1L, timeUnitB)) + SSLClient.WHITE_SPACE + a(timeUnitB);
    }
}
