package com.google.android.exoplayer2.source;

import android.os.Handler;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.drm.q;
import com.google.android.exoplayer2.source.k;
import com.google.android.exoplayer2.source.l;
import com.google.android.exoplayer2.u1;
import com.google.android.exoplayer2.util.s0;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: CompositeMediaSource.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class c<T> extends com.google.android.exoplayer2.source.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final HashMap<T, b<T>> f5290g = new HashMap<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    private Handler f5291h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private s3.r f5292i;

    /* JADX INFO: compiled from: CompositeMediaSource.java */
    private final class a implements l, com.google.android.exoplayer2.drm.q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final T f5293a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private l.a f5294b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private q.a f5295c;

        public a(T id2) {
            this.f5294b = c.this.t(null);
            this.f5295c = c.this.r(null);
            this.f5293a = id2;
        }

        private boolean a(int childWindowIndex, @Nullable k.a childMediaPeriodId) {
            k.a aVarD;
            if (childMediaPeriodId != null) {
                aVarD = c.this.D(this.f5293a, childMediaPeriodId);
                if (aVarD == null) {
                    return false;
                }
            } else {
                aVarD = null;
            }
            int iF = c.this.F(this.f5293a, childWindowIndex);
            l.a aVar = this.f5294b;
            if (aVar.f5667a != iF || !s0.c(aVar.f5668b, aVarD)) {
                this.f5294b = c.this.s(iF, aVarD, 0L);
            }
            q.a aVar2 = this.f5295c;
            if (aVar2.f4548a == iF && s0.c(aVar2.f4549b, aVarD)) {
                return true;
            }
            this.f5295c = c.this.q(iF, aVarD);
            return true;
        }

        private d3.i b(d3.i mediaLoadData) {
            long jE = c.this.E(this.f5293a, mediaLoadData.f74328f);
            long jE2 = c.this.E(this.f5293a, mediaLoadData.f74329g);
            return (jE == mediaLoadData.f74328f && jE2 == mediaLoadData.f74329g) ? mediaLoadData : new d3.i(mediaLoadData.f74323a, mediaLoadData.f74324b, mediaLoadData.f74325c, mediaLoadData.f74326d, mediaLoadData.f74327e, jE, jE2);
        }

        @Override // com.google.android.exoplayer2.source.l
        public void F(int windowIndex, @Nullable k.a mediaPeriodId, d3.h loadEventData, d3.i mediaLoadData) {
            if (a(windowIndex, mediaPeriodId)) {
                this.f5294b.v(loadEventData, b(mediaLoadData));
            }
        }

        @Override // com.google.android.exoplayer2.source.l
        public void G(int windowIndex, @Nullable k.a mediaPeriodId, d3.h loadEventData, d3.i mediaLoadData) {
            if (a(windowIndex, mediaPeriodId)) {
                this.f5294b.B(loadEventData, b(mediaLoadData));
            }
        }

        @Override // com.google.android.exoplayer2.source.l
        public void H(int windowIndex, @Nullable k.a mediaPeriodId, d3.h loadEventData, d3.i mediaLoadData, IOException error, boolean wasCanceled) {
            if (a(windowIndex, mediaPeriodId)) {
                this.f5294b.y(loadEventData, b(mediaLoadData), error, wasCanceled);
            }
        }

        @Override // com.google.android.exoplayer2.source.l
        public void I(int windowIndex, @Nullable k.a mediaPeriodId, d3.i mediaLoadData) {
            if (a(windowIndex, mediaPeriodId)) {
                this.f5294b.j(b(mediaLoadData));
            }
        }

        @Override // com.google.android.exoplayer2.drm.q
        public void N(int windowIndex, @Nullable k.a mediaPeriodId) {
            if (a(windowIndex, mediaPeriodId)) {
                this.f5295c.h();
            }
        }

        @Override // com.google.android.exoplayer2.drm.q
        public void P(int windowIndex, @Nullable k.a mediaPeriodId, int state) {
            if (a(windowIndex, mediaPeriodId)) {
                this.f5295c.k(state);
            }
        }

        @Override // com.google.android.exoplayer2.drm.q
        public void R(int windowIndex, @Nullable k.a mediaPeriodId) {
            if (a(windowIndex, mediaPeriodId)) {
                this.f5295c.j();
            }
        }

        @Override // com.google.android.exoplayer2.drm.q
        public void V(int windowIndex, @Nullable k.a mediaPeriodId) {
            if (a(windowIndex, mediaPeriodId)) {
                this.f5295c.i();
            }
        }

        @Override // com.google.android.exoplayer2.drm.q
        public void e0(int windowIndex, @Nullable k.a mediaPeriodId, Exception error) {
            if (a(windowIndex, mediaPeriodId)) {
                this.f5295c.l(error);
            }
        }

        @Override // com.google.android.exoplayer2.source.l
        public void f0(int windowIndex, @Nullable k.a mediaPeriodId, d3.i mediaLoadData) {
            if (a(windowIndex, mediaPeriodId)) {
                this.f5294b.E(b(mediaLoadData));
            }
        }

        @Override // com.google.android.exoplayer2.source.l
        public void k0(int windowIndex, @Nullable k.a mediaPeriodId, d3.h loadEventData, d3.i mediaLoadData) {
            if (a(windowIndex, mediaPeriodId)) {
                this.f5294b.s(loadEventData, b(mediaLoadData));
            }
        }

        @Override // com.google.android.exoplayer2.drm.q
        public void l0(int windowIndex, @Nullable k.a mediaPeriodId) {
            if (a(windowIndex, mediaPeriodId)) {
                this.f5295c.m();
            }
        }
    }

    /* JADX INFO: compiled from: CompositeMediaSource.java */
    private static final class b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final k f5297a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final k.b f5298b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final c<T>.a f5299c;

        public b(k mediaSource, k.b caller, c<T>.a eventListener) {
            this.f5297a = mediaSource;
            this.f5298b = caller;
            this.f5299c = eventListener;
        }
    }

    protected c() {
    }

    protected final void B(T id2) {
        b bVar = (b) com.google.android.exoplayer2.util.a.e(this.f5290g.get(id2));
        bVar.f5297a.k(bVar.f5298b);
    }

    protected final void C(T id2) {
        b bVar = (b) com.google.android.exoplayer2.util.a.e(this.f5290g.get(id2));
        bVar.f5297a.i(bVar.f5298b);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public abstract void G(T id2, k mediaSource, u1 timeline);

    protected final void I(final T id2, k mediaSource) {
        com.google.android.exoplayer2.util.a.a(!this.f5290g.containsKey(id2));
        k.b bVar = new k.b() { // from class: d3.b
            @Override // com.google.android.exoplayer2.source.k.b
            public final void a(com.google.android.exoplayer2.source.k kVar, u1 u1Var) {
                this.f74311a.G(id2, kVar, u1Var);
            }
        };
        a aVar = new a(id2);
        this.f5290g.put(id2, new b<>(mediaSource, bVar, aVar));
        mediaSource.g((Handler) com.google.android.exoplayer2.util.a.e(this.f5291h), aVar);
        mediaSource.m((Handler) com.google.android.exoplayer2.util.a.e(this.f5291h), aVar);
        mediaSource.p(bVar, this.f5292i);
        if (w()) {
            return;
        }
        mediaSource.k(bVar);
    }

    protected final void J(T id2) {
        b bVar = (b) com.google.android.exoplayer2.util.a.e(this.f5290g.remove(id2));
        bVar.f5297a.a(bVar.f5298b);
        bVar.f5297a.b(bVar.f5299c);
        bVar.f5297a.n(bVar.f5299c);
    }

    @Override // com.google.android.exoplayer2.source.k
    @CallSuper
    public void d() throws IOException {
        Iterator<b<T>> it = this.f5290g.values().iterator();
        while (it.hasNext()) {
            it.next().f5297a.d();
        }
    }

    @Override // com.google.android.exoplayer2.source.a
    @CallSuper
    protected void u() {
        for (b<T> bVar : this.f5290g.values()) {
            bVar.f5297a.k(bVar.f5298b);
        }
    }

    @Override // com.google.android.exoplayer2.source.a
    @CallSuper
    protected void v() {
        for (b<T> bVar : this.f5290g.values()) {
            bVar.f5297a.i(bVar.f5298b);
        }
    }

    @Override // com.google.android.exoplayer2.source.a
    @CallSuper
    protected void x(@Nullable s3.r mediaTransferListener) {
        this.f5292i = mediaTransferListener;
        this.f5291h = s0.w();
    }

    @Override // com.google.android.exoplayer2.source.a
    @CallSuper
    protected void z() {
        for (b<T> bVar : this.f5290g.values()) {
            bVar.f5297a.a(bVar.f5298b);
            bVar.f5297a.b(bVar.f5299c);
            bVar.f5297a.n(bVar.f5299c);
        }
        this.f5290g.clear();
    }

    @Nullable
    protected k.a D(T id2, k.a mediaPeriodId) {
        return mediaPeriodId;
    }

    protected long E(T id2, long mediaTimeMs) {
        return mediaTimeMs;
    }

    protected int F(T id2, int windowIndex) {
        return windowIndex;
    }
}
