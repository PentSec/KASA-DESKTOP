package com.google.android.exoplayer2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.i1;
import com.google.android.exoplayer2.u1;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: BasePlayer.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class f implements i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final u1.c f4610a = new u1.c();

    protected f() {
    }

    private int h0() {
        int repeatMode = getRepeatMode();
        if (repeatMode == 1) {
            return 0;
        }
        return repeatMode;
    }

    private void p0(long offsetMs) {
        long currentPosition = getCurrentPosition() + offsetMs;
        long duration = getDuration();
        if (duration != -9223372036854775807L) {
            currentPosition = Math.min(currentPosition, duration);
        }
        seekTo(Math.max(currentPosition, 0L));
    }

    @Override // com.google.android.exoplayer2.i1
    public final void E() {
        p0(C());
    }

    @Override // com.google.android.exoplayer2.i1
    public final boolean F() {
        u1 u1VarL = L();
        return !u1VarL.q() && u1VarL.n(G(), this.f4610a).f5994h;
    }

    @Override // com.google.android.exoplayer2.i1
    public final void H() {
        if (L().q() || h()) {
            return;
        }
        boolean zJ0 = j0();
        if (l0() && !F()) {
            if (zJ0) {
                q0();
            }
        } else if (!zJ0 || getCurrentPosition() > y()) {
            seekTo(0L);
        } else {
            q0();
        }
    }

    @Override // com.google.android.exoplayer2.i1
    public final void N() {
        if (L().q() || h()) {
            return;
        }
        if (i0()) {
            o0();
        } else if (l0() && k0()) {
            m0();
        }
    }

    @Override // com.google.android.exoplayer2.i1
    public final void S(x0 mediaItem) {
        r0(Collections.singletonList(mediaItem));
    }

    @Override // com.google.android.exoplayer2.i1
    public final int W() {
        u1 u1VarL = L();
        if (u1VarL.q()) {
            return -1;
        }
        return u1VarL.l(G(), h0(), Z());
    }

    @Override // com.google.android.exoplayer2.i1
    public final int Y() {
        u1 u1VarL = L();
        if (u1VarL.q()) {
            return -1;
        }
        return u1VarL.e(G(), h0(), Z());
    }

    @Override // com.google.android.exoplayer2.i1
    public final void a0() {
        p0(-c0());
    }

    public final void d0() {
        n(0, Integer.MAX_VALUE);
    }

    protected i1.b e0(i1.b permanentAvailableCommands) {
        return new i1.b.a().b(permanentAvailableCommands).d(3, !h()).d(4, F() && !h()).d(5, j0() && !h()).d(6, !L().q() && (j0() || !l0() || F()) && !h()).d(7, i0() && !h()).d(8, !L().q() && (i0() || (l0() && k0())) && !h()).d(9, !h()).d(10, F() && !h()).d(11, F() && !h()).e();
    }

    public final long f0() {
        u1 u1VarL = L();
        if (u1VarL.q()) {
            return -9223372036854775807L;
        }
        return u1VarL.n(G(), this.f4610a).d();
    }

    @Nullable
    public final x0 g0() {
        u1 u1VarL = L();
        if (u1VarL.q()) {
            return null;
        }
        return u1VarL.n(G(), this.f4610a).f5989c;
    }

    public final boolean i0() {
        return Y() != -1;
    }

    @Override // com.google.android.exoplayer2.i1
    public final boolean isPlaying() {
        return getPlaybackState() == 3 && v() && K() == 0;
    }

    public final boolean j0() {
        return W() != -1;
    }

    public final boolean k0() {
        u1 u1VarL = L();
        return !u1VarL.q() && u1VarL.n(G(), this.f4610a).f5995i;
    }

    public final boolean l0() {
        u1 u1VarL = L();
        return !u1VarL.q() && u1VarL.n(G(), this.f4610a).f();
    }

    public final void m0() {
        n0(G());
    }

    public final void n0(int windowIndex) {
        Q(windowIndex, -9223372036854775807L);
    }

    public final void o0() {
        int iY = Y();
        if (iY != -1) {
            n0(iY);
        }
    }

    @Override // com.google.android.exoplayer2.i1
    public final void play() {
        I(true);
    }

    @Override // com.google.android.exoplayer2.i1
    public final boolean q(int command) {
        return R().b(command);
    }

    public final void q0() {
        int iW = W();
        if (iW != -1) {
            n0(iW);
        }
    }

    public final void r0(List<x0> mediaItems) {
        m(mediaItems, true);
    }

    @Override // com.google.android.exoplayer2.i1
    public final void seekTo(long positionMs) {
        Q(G(), positionMs);
    }
}
