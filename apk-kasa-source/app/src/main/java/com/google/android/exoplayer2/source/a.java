package com.google.android.exoplayer2.source;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.drm.q;
import com.google.android.exoplayer2.source.k;
import com.google.android.exoplayer2.source.l;
import com.google.android.exoplayer2.u1;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: BaseMediaSource.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<k.b> f5272a = new ArrayList<>(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashSet<k.b> f5273b = new HashSet<>(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l.a f5274c = new l.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final q.a f5275d = new q.a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private Looper f5276e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private u1 f5277f;

    @Override // com.google.android.exoplayer2.source.k
    public final void a(k.b caller) {
        this.f5272a.remove(caller);
        if (!this.f5272a.isEmpty()) {
            k(caller);
            return;
        }
        this.f5276e = null;
        this.f5277f = null;
        this.f5273b.clear();
        z();
    }

    @Override // com.google.android.exoplayer2.source.k
    public final void b(l eventListener) {
        this.f5274c.C(eventListener);
    }

    @Override // com.google.android.exoplayer2.source.k
    public final void g(Handler handler, l eventListener) {
        com.google.android.exoplayer2.util.a.e(handler);
        com.google.android.exoplayer2.util.a.e(eventListener);
        this.f5274c.g(handler, eventListener);
    }

    @Override // com.google.android.exoplayer2.source.k
    public final void i(k.b caller) {
        com.google.android.exoplayer2.util.a.e(this.f5276e);
        boolean zIsEmpty = this.f5273b.isEmpty();
        this.f5273b.add(caller);
        if (zIsEmpty) {
            v();
        }
    }

    @Override // com.google.android.exoplayer2.source.k
    public final void k(k.b caller) {
        boolean z11 = !this.f5273b.isEmpty();
        this.f5273b.remove(caller);
        if (z11 && this.f5273b.isEmpty()) {
            u();
        }
    }

    @Override // com.google.android.exoplayer2.source.k
    public final void m(Handler handler, com.google.android.exoplayer2.drm.q eventListener) {
        com.google.android.exoplayer2.util.a.e(handler);
        com.google.android.exoplayer2.util.a.e(eventListener);
        this.f5275d.g(handler, eventListener);
    }

    @Override // com.google.android.exoplayer2.source.k
    public final void n(com.google.android.exoplayer2.drm.q eventListener) {
        this.f5275d.t(eventListener);
    }

    @Override // com.google.android.exoplayer2.source.k
    public final void p(k.b caller, @Nullable s3.r mediaTransferListener) {
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.f5276e;
        com.google.android.exoplayer2.util.a.a(looper == null || looper == looperMyLooper);
        u1 u1Var = this.f5277f;
        this.f5272a.add(caller);
        if (this.f5276e == null) {
            this.f5276e = looperMyLooper;
            this.f5273b.add(caller);
            x(mediaTransferListener);
        } else if (u1Var != null) {
            i(caller);
            caller.a(this, u1Var);
        }
    }

    protected final q.a q(int windowIndex, @Nullable k.a mediaPeriodId) {
        return this.f5275d.u(windowIndex, mediaPeriodId);
    }

    protected final q.a r(@Nullable k.a mediaPeriodId) {
        return this.f5275d.u(0, mediaPeriodId);
    }

    protected final l.a s(int windowIndex, @Nullable k.a mediaPeriodId, long mediaTimeOffsetMs) {
        return this.f5274c.F(windowIndex, mediaPeriodId, mediaTimeOffsetMs);
    }

    protected final l.a t(@Nullable k.a mediaPeriodId) {
        return this.f5274c.F(0, mediaPeriodId, 0L);
    }

    protected final boolean w() {
        return !this.f5273b.isEmpty();
    }

    protected abstract void x(@Nullable s3.r mediaTransferListener);

    protected final void y(u1 timeline) {
        this.f5277f = timeline;
        Iterator<k.b> it = this.f5272a.iterator();
        while (it.hasNext()) {
            it.next().a(this, timeline);
        }
    }

    protected abstract void z();

    protected void u() {
    }

    protected void v() {
    }
}
