package com.google.android.exoplayer2;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: DefaultMediaClock.java */
/* JADX INFO: loaded from: classes.dex */
final class n implements com.google.android.exoplayer2.util.u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.k0 f5012a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f5013b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private m1 f5014c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private com.google.android.exoplayer2.util.u f5015d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f5016e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f5017f;

    /* JADX INFO: compiled from: DefaultMediaClock.java */
    public interface a {
        void c(h1 newPlaybackParameters);
    }

    public n(a listener, com.google.android.exoplayer2.util.c clock) {
        this.f5013b = listener;
        this.f5012a = new com.google.android.exoplayer2.util.k0(clock);
    }

    private boolean f(boolean isReadingAhead) {
        m1 m1Var = this.f5014c;
        return m1Var == null || m1Var.c() || (!this.f5014c.isReady() && (isReadingAhead || this.f5014c.h()));
    }

    private void k(boolean isReadingAhead) {
        if (f(isReadingAhead)) {
            this.f5016e = true;
            if (this.f5017f) {
                this.f5012a.b();
                return;
            }
            return;
        }
        com.google.android.exoplayer2.util.u uVar = (com.google.android.exoplayer2.util.u) com.google.android.exoplayer2.util.a.e(this.f5015d);
        long jG = uVar.g();
        if (this.f5016e) {
            if (jG < this.f5012a.g()) {
                this.f5012a.c();
                return;
            } else {
                this.f5016e = false;
                if (this.f5017f) {
                    this.f5012a.b();
                }
            }
        }
        this.f5012a.a(jG);
        h1 h1VarE = uVar.e();
        if (h1VarE.equals(this.f5012a.e())) {
            return;
        }
        this.f5012a.d(h1VarE);
        this.f5013b.c(h1VarE);
    }

    public void a(m1 renderer) {
        if (renderer == this.f5014c) {
            this.f5015d = null;
            this.f5014c = null;
            this.f5016e = true;
        }
    }

    public void b(m1 renderer) throws ExoPlaybackException {
        com.google.android.exoplayer2.util.u uVar;
        com.google.android.exoplayer2.util.u uVarP = renderer.p();
        if (uVarP == null || uVarP == (uVar = this.f5015d)) {
            return;
        }
        if (uVar != null) {
            throw ExoPlaybackException.createForUnexpected(new IllegalStateException("Multiple renderer media clocks enabled."));
        }
        this.f5015d = uVarP;
        this.f5014c = renderer;
        uVarP.d(this.f5012a.e());
    }

    public void c(long positionUs) {
        this.f5012a.a(positionUs);
    }

    @Override // com.google.android.exoplayer2.util.u
    public void d(h1 playbackParameters) {
        com.google.android.exoplayer2.util.u uVar = this.f5015d;
        if (uVar != null) {
            uVar.d(playbackParameters);
            playbackParameters = this.f5015d.e();
        }
        this.f5012a.d(playbackParameters);
    }

    @Override // com.google.android.exoplayer2.util.u
    public h1 e() {
        com.google.android.exoplayer2.util.u uVar = this.f5015d;
        return uVar != null ? uVar.e() : this.f5012a.e();
    }

    @Override // com.google.android.exoplayer2.util.u
    public long g() {
        return this.f5016e ? this.f5012a.g() : ((com.google.android.exoplayer2.util.u) com.google.android.exoplayer2.util.a.e(this.f5015d)).g();
    }

    public void h() {
        this.f5017f = true;
        this.f5012a.b();
    }

    public void i() {
        this.f5017f = false;
        this.f5012a.c();
    }

    public long j(boolean isReadingAhead) {
        k(isReadingAhead);
        return g();
    }
}
