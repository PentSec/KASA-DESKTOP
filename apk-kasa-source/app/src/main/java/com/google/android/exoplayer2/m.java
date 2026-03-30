package com.google.android.exoplayer2;

import com.google.android.exoplayer2.source.TrackGroupArray;

/* JADX INFO: compiled from: DefaultLoadControl.java */
/* JADX INFO: loaded from: classes.dex */
public class m implements w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s3.j f4750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f4751b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f4752c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f4753d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f4754e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f4755f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f4756g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f4757h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f4758i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f4759j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f4760k;

    public m() {
        this(new s3.j(true, 65536), 50000, 50000, 2500, 5000, -1, false, 0, false);
    }

    private static void a(int value1, int value2, String name1, String name2) {
        boolean z11 = value1 >= value2;
        StringBuilder sb2 = new StringBuilder(String.valueOf(name1).length() + 21 + String.valueOf(name2).length());
        sb2.append(name1);
        sb2.append(" cannot be less than ");
        sb2.append(name2);
        com.google.android.exoplayer2.util.a.b(z11, sb2.toString());
    }

    private static int k(int trackType) {
        if (trackType == 0) {
            return 144310272;
        }
        if (trackType == 1) {
            return 13107200;
        }
        if (trackType == 2) {
            return 131072000;
        }
        if (trackType == 3 || trackType == 5 || trackType == 6) {
            return 131072;
        }
        if (trackType == 7) {
            return 0;
        }
        throw new IllegalArgumentException();
    }

    private void l(boolean resetAllocator) {
        int i11 = this.f4755f;
        if (i11 == -1) {
            i11 = 13107200;
        }
        this.f4759j = i11;
        this.f4760k = false;
        if (resetAllocator) {
            this.f4750a.g();
        }
    }

    @Override // com.google.android.exoplayer2.w0
    public void b() {
        l(false);
    }

    @Override // com.google.android.exoplayer2.w0
    public boolean c() {
        return this.f4758i;
    }

    @Override // com.google.android.exoplayer2.w0
    public void d(m1[] renderers, TrackGroupArray trackGroups, com.google.android.exoplayer2.trackselection.b[] trackSelections) {
        int iJ = this.f4755f;
        if (iJ == -1) {
            iJ = j(renderers, trackSelections);
        }
        this.f4759j = iJ;
        this.f4750a.h(iJ);
    }

    @Override // com.google.android.exoplayer2.w0
    public void e() {
        l(true);
    }

    @Override // com.google.android.exoplayer2.w0
    public boolean f(long playbackPositionUs, long bufferedDurationUs, float playbackSpeed) {
        boolean z11 = true;
        boolean z12 = this.f4750a.f() >= this.f4759j;
        long jMin = this.f4751b;
        if (playbackSpeed > 1.0f) {
            jMin = Math.min(com.google.android.exoplayer2.util.s0.T(jMin, playbackSpeed), this.f4752c);
        }
        if (bufferedDurationUs < Math.max(jMin, 500000L)) {
            if (!this.f4756g && z12) {
                z11 = false;
            }
            this.f4760k = z11;
            if (!z11 && bufferedDurationUs < 500000) {
                com.google.android.exoplayer2.util.s.h("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (bufferedDurationUs >= this.f4752c || z12) {
            this.f4760k = false;
        }
        return this.f4760k;
    }

    @Override // com.google.android.exoplayer2.w0
    public long g() {
        return this.f4757h;
    }

    @Override // com.google.android.exoplayer2.w0
    public s3.b getAllocator() {
        return this.f4750a;
    }

    @Override // com.google.android.exoplayer2.w0
    public boolean h(long bufferedDurationUs, float playbackSpeed, boolean rebuffering, long targetLiveOffsetUs) {
        long jY = com.google.android.exoplayer2.util.s0.Y(bufferedDurationUs, playbackSpeed);
        long jMin = rebuffering ? this.f4754e : this.f4753d;
        if (targetLiveOffsetUs != -9223372036854775807L) {
            jMin = Math.min(targetLiveOffsetUs / 2, jMin);
        }
        return jMin <= 0 || jY >= jMin || (!this.f4756g && this.f4750a.f() >= this.f4759j);
    }

    @Override // com.google.android.exoplayer2.w0
    public void i() {
        l(true);
    }

    protected int j(m1[] renderers, com.google.android.exoplayer2.trackselection.b[] trackSelectionArray) {
        int iK = 0;
        for (int i11 = 0; i11 < renderers.length; i11++) {
            if (trackSelectionArray[i11] != null) {
                iK += k(renderers[i11].f());
            }
        }
        return Math.max(13107200, iK);
    }

    protected m(s3.j allocator, int minBufferMs, int maxBufferMs, int bufferForPlaybackMs, int bufferForPlaybackAfterRebufferMs, int targetBufferBytes, boolean prioritizeTimeOverSizeThresholds, int backBufferDurationMs, boolean retainBackBufferFromKeyframe) {
        a(bufferForPlaybackMs, 0, "bufferForPlaybackMs", "0");
        a(bufferForPlaybackAfterRebufferMs, 0, "bufferForPlaybackAfterRebufferMs", "0");
        a(minBufferMs, bufferForPlaybackMs, "minBufferMs", "bufferForPlaybackMs");
        a(minBufferMs, bufferForPlaybackAfterRebufferMs, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        a(maxBufferMs, minBufferMs, "maxBufferMs", "minBufferMs");
        a(backBufferDurationMs, 0, "backBufferDurationMs", "0");
        this.f4750a = allocator;
        this.f4751b = i.d(minBufferMs);
        this.f4752c = i.d(maxBufferMs);
        this.f4753d = i.d(bufferForPlaybackMs);
        this.f4754e = i.d(bufferForPlaybackAfterRebufferMs);
        this.f4755f = targetBufferBytes;
        this.f4759j = targetBufferBytes == -1 ? 13107200 : targetBufferBytes;
        this.f4756g = prioritizeTimeOverSizeThresholds;
        this.f4757h = i.d(backBufferDurationMs);
        this.f4758i = retainBackBufferFromKeyframe;
    }
}
