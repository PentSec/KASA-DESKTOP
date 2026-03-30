package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.h1;

/* JADX INFO: compiled from: StandaloneMediaClock.java */
/* JADX INFO: loaded from: classes.dex */
public final class k0 implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f6626a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f6627b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f6628c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f6629d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private h1 f6630e = h1.f4670d;

    public k0(c clock) {
        this.f6626a = clock;
    }

    public void a(long positionUs) {
        this.f6628c = positionUs;
        if (this.f6627b) {
            this.f6629d = this.f6626a.elapsedRealtime();
        }
    }

    public void b() {
        if (this.f6627b) {
            return;
        }
        this.f6629d = this.f6626a.elapsedRealtime();
        this.f6627b = true;
    }

    public void c() {
        if (this.f6627b) {
            a(g());
            this.f6627b = false;
        }
    }

    @Override // com.google.android.exoplayer2.util.u
    public void d(h1 playbackParameters) {
        if (this.f6627b) {
            a(g());
        }
        this.f6630e = playbackParameters;
    }

    @Override // com.google.android.exoplayer2.util.u
    public h1 e() {
        return this.f6630e;
    }

    @Override // com.google.android.exoplayer2.util.u
    public long g() {
        long j11 = this.f6628c;
        if (!this.f6627b) {
            return j11;
        }
        long jElapsedRealtime = this.f6626a.elapsedRealtime() - this.f6629d;
        h1 h1Var = this.f6630e;
        return j11 + (h1Var.f4672a == 1.0f ? com.google.android.exoplayer2.i.d(jElapsedRealtime) : h1Var.a(jElapsedRealtime));
    }
}
