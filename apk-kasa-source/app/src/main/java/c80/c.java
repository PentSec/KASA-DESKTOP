package c80;

import androidx.core.app.FrameMetricsAggregator;

/* JADX INFO: compiled from: PCR.java */
/* JADX INFO: loaded from: classes6.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f1752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1753b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1754c;

    public long a() {
        return this.f1752a & 8589934591L;
    }

    public int b() {
        return this.f1754c & FrameMetricsAggregator.EVERY_DURATION;
    }

    public int c() {
        return this.f1753b & 63;
    }

    public void d(long programClockReferenceBase) {
        this.f1752a = programClockReferenceBase & 8589934591L;
    }

    public void e(int programClockReferenceExtension) {
        this.f1754c = programClockReferenceExtension & FrameMetricsAggregator.EVERY_DURATION;
    }

    public void f(int reserved1) {
        this.f1753b = reserved1 & 63;
    }
}
