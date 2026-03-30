package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.u1;

/* JADX INFO: compiled from: ForwardingTimeline.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class f extends u1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final u1 f5340c;

    public f(u1 timeline) {
        this.f5340c = timeline;
    }

    @Override // com.google.android.exoplayer2.u1
    public int a(boolean shuffleModeEnabled) {
        return this.f5340c.a(shuffleModeEnabled);
    }

    @Override // com.google.android.exoplayer2.u1
    public int b(Object uid) {
        return this.f5340c.b(uid);
    }

    @Override // com.google.android.exoplayer2.u1
    public int c(boolean shuffleModeEnabled) {
        return this.f5340c.c(shuffleModeEnabled);
    }

    @Override // com.google.android.exoplayer2.u1
    public int e(int windowIndex, int repeatMode, boolean shuffleModeEnabled) {
        return this.f5340c.e(windowIndex, repeatMode, shuffleModeEnabled);
    }

    @Override // com.google.android.exoplayer2.u1
    public u1.b g(int periodIndex, u1.b period, boolean setIds) {
        return this.f5340c.g(periodIndex, period, setIds);
    }

    @Override // com.google.android.exoplayer2.u1
    public int i() {
        return this.f5340c.i();
    }

    @Override // com.google.android.exoplayer2.u1
    public int l(int windowIndex, int repeatMode, boolean shuffleModeEnabled) {
        return this.f5340c.l(windowIndex, repeatMode, shuffleModeEnabled);
    }

    @Override // com.google.android.exoplayer2.u1
    public Object m(int periodIndex) {
        return this.f5340c.m(periodIndex);
    }

    @Override // com.google.android.exoplayer2.u1
    public u1.c o(int windowIndex, u1.c window, long defaultPositionProjectionUs) {
        return this.f5340c.o(windowIndex, window, defaultPositionProjectionUs);
    }

    @Override // com.google.android.exoplayer2.u1
    public int p() {
        return this.f5340c.p();
    }
}
