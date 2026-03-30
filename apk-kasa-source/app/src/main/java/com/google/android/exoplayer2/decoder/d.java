package com.google.android.exoplayer2.decoder;

/* JADX INFO: compiled from: DecoderCounters.java */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4402b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4403c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4404d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4405e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4406f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4407g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4408h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4409i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f4410j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f4411k;

    private void b(long totalProcessingOffsetUs, int count) {
        this.f4410j += totalProcessingOffsetUs;
        this.f4411k += count;
    }

    public void a(long processingOffsetUs) {
        b(processingOffsetUs, 1);
    }

    public synchronized void c() {
    }
}
