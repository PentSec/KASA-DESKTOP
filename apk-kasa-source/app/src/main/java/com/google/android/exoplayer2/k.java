package com.google.android.exoplayer2;

/* JADX INFO: compiled from: DefaultControlDispatcher.java */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class k implements j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f4713b = -9223372036854775807L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f4712a = -9223372036854775807L;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f4714c = false;

    private static void o(i1 player, long offsetMs) {
        long currentPosition = player.getCurrentPosition() + offsetMs;
        long duration = player.getDuration();
        if (duration != -9223372036854775807L) {
            currentPosition = Math.min(currentPosition, duration);
        }
        player.seekTo(Math.max(currentPosition, 0L));
    }

    @Override // com.google.android.exoplayer2.j
    public boolean a(i1 player, h1 playbackParameters) {
        player.d(playbackParameters);
        return true;
    }

    @Override // com.google.android.exoplayer2.j
    public boolean b(i1 player, int windowIndex, long positionMs) {
        player.Q(windowIndex, positionMs);
        return true;
    }

    @Override // com.google.android.exoplayer2.j
    public boolean c(i1 player, boolean shuffleModeEnabled) {
        player.w(shuffleModeEnabled);
        return true;
    }

    @Override // com.google.android.exoplayer2.j
    public boolean d(i1 player, int repeatMode) {
        player.setRepeatMode(repeatMode);
        return true;
    }

    @Override // com.google.android.exoplayer2.j
    public boolean e(i1 player) {
        if (!this.f4714c) {
            player.E();
            return true;
        }
        if (!l() || !player.F()) {
            return true;
        }
        o(player, this.f4713b);
        return true;
    }

    @Override // com.google.android.exoplayer2.j
    public boolean f() {
        return !this.f4714c || this.f4712a > 0;
    }

    @Override // com.google.android.exoplayer2.j
    public boolean g(i1 player) {
        player.prepare();
        return true;
    }

    @Override // com.google.android.exoplayer2.j
    public boolean h(i1 player) {
        player.H();
        return true;
    }

    @Override // com.google.android.exoplayer2.j
    public boolean i(i1 player) {
        player.N();
        return true;
    }

    @Override // com.google.android.exoplayer2.j
    public boolean j(i1 player, boolean playWhenReady) {
        player.I(playWhenReady);
        return true;
    }

    @Override // com.google.android.exoplayer2.j
    public boolean k(i1 player) {
        if (!this.f4714c) {
            player.a0();
            return true;
        }
        if (!f() || !player.F()) {
            return true;
        }
        o(player, -this.f4712a);
        return true;
    }

    @Override // com.google.android.exoplayer2.j
    public boolean l() {
        return !this.f4714c || this.f4713b > 0;
    }

    public long m(i1 player) {
        return this.f4714c ? this.f4713b : player.C();
    }

    public long n(i1 player) {
        return this.f4714c ? this.f4712a : player.c0();
    }
}
