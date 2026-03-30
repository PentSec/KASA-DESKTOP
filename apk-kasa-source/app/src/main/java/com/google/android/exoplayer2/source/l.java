package com.google.android.exoplayer2.source;

import android.os.Handler;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.k;
import com.google.android.exoplayer2.util.s0;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: MediaSourceEventListener.java */
/* JADX INFO: loaded from: classes.dex */
public interface l {

    /* JADX INFO: compiled from: MediaSourceEventListener.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f5667a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final k.a f5668b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final CopyOnWriteArrayList<C0082a> f5669c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long f5670d;

        /* JADX INFO: renamed from: com.google.android.exoplayer2.source.l$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MediaSourceEventListener.java */
        private static final class C0082a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Handler f5671a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public l f5672b;

            public C0082a(Handler handler, l listener) {
                this.f5671a = handler;
                this.f5672b = listener;
            }
        }

        public a() {
            this(new CopyOnWriteArrayList(), 0, null, 0L);
        }

        private long h(long mediaTimeUs) {
            long jE = com.google.android.exoplayer2.i.e(mediaTimeUs);
            if (jE == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            return this.f5670d + jE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void k(l lVar, d3.i iVar) {
            lVar.I(this.f5667a, this.f5668b, iVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void l(l lVar, d3.h hVar, d3.i iVar) {
            lVar.k0(this.f5667a, this.f5668b, hVar, iVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void m(l lVar, d3.h hVar, d3.i iVar) {
            lVar.F(this.f5667a, this.f5668b, hVar, iVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void n(l lVar, d3.h hVar, d3.i iVar, IOException iOException, boolean z11) {
            lVar.H(this.f5667a, this.f5668b, hVar, iVar, iOException, z11);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void o(l lVar, d3.h hVar, d3.i iVar) {
            lVar.G(this.f5667a, this.f5668b, hVar, iVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void p(l lVar, k.a aVar, d3.i iVar) {
            lVar.f0(this.f5667a, aVar, iVar);
        }

        public void A(d3.h loadEventInfo, int dataType, int trackType, @Nullable Format trackFormat, int trackSelectionReason, @Nullable Object trackSelectionData, long mediaStartTimeUs, long mediaEndTimeUs) {
            B(loadEventInfo, new d3.i(dataType, trackType, trackFormat, trackSelectionReason, trackSelectionData, h(mediaStartTimeUs), h(mediaEndTimeUs)));
        }

        public void B(final d3.h loadEventInfo, final d3.i mediaLoadData) {
            for (C0082a c0082a : this.f5669c) {
                final l lVar = c0082a.f5672b;
                s0.B0(c0082a.f5671a, new Runnable() { // from class: d3.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f74335a.o(lVar, loadEventInfo, mediaLoadData);
                    }
                });
            }
        }

        public void C(l eventListener) {
            for (C0082a c0082a : this.f5669c) {
                if (c0082a.f5672b == eventListener) {
                    this.f5669c.remove(c0082a);
                }
            }
        }

        public void D(int trackType, long mediaStartTimeUs, long mediaEndTimeUs) {
            E(new d3.i(1, trackType, null, 3, null, h(mediaStartTimeUs), h(mediaEndTimeUs)));
        }

        public void E(final d3.i mediaLoadData) {
            final k.a aVar = (k.a) com.google.android.exoplayer2.util.a.e(this.f5668b);
            for (C0082a c0082a : this.f5669c) {
                final l lVar = c0082a.f5672b;
                s0.B0(c0082a.f5671a, new Runnable() { // from class: d3.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f74356a.p(lVar, aVar, mediaLoadData);
                    }
                });
            }
        }

        @CheckResult
        public a F(int windowIndex, @Nullable k.a mediaPeriodId, long mediaTimeOffsetMs) {
            return new a(this.f5669c, windowIndex, mediaPeriodId, mediaTimeOffsetMs);
        }

        public void g(Handler handler, l eventListener) {
            com.google.android.exoplayer2.util.a.e(handler);
            com.google.android.exoplayer2.util.a.e(eventListener);
            this.f5669c.add(new C0082a(handler, eventListener));
        }

        public void i(int trackType, @Nullable Format trackFormat, int trackSelectionReason, @Nullable Object trackSelectionData, long mediaTimeUs) {
            j(new d3.i(1, trackType, trackFormat, trackSelectionReason, trackSelectionData, h(mediaTimeUs), -9223372036854775807L));
        }

        public void j(final d3.i mediaLoadData) {
            for (C0082a c0082a : this.f5669c) {
                final l lVar = c0082a.f5672b;
                s0.B0(c0082a.f5671a, new Runnable() { // from class: d3.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f74339a.k(lVar, mediaLoadData);
                    }
                });
            }
        }

        public void q(d3.h loadEventInfo, int dataType) {
            r(loadEventInfo, dataType, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        }

        public void r(d3.h loadEventInfo, int dataType, int trackType, @Nullable Format trackFormat, int trackSelectionReason, @Nullable Object trackSelectionData, long mediaStartTimeUs, long mediaEndTimeUs) {
            s(loadEventInfo, new d3.i(dataType, trackType, trackFormat, trackSelectionReason, trackSelectionData, h(mediaStartTimeUs), h(mediaEndTimeUs)));
        }

        public void s(final d3.h loadEventInfo, final d3.i mediaLoadData) {
            for (C0082a c0082a : this.f5669c) {
                final l lVar = c0082a.f5672b;
                s0.B0(c0082a.f5671a, new Runnable() { // from class: d3.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f74352a.l(lVar, loadEventInfo, mediaLoadData);
                    }
                });
            }
        }

        public void t(d3.h loadEventInfo, int dataType) {
            u(loadEventInfo, dataType, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        }

        public void u(d3.h loadEventInfo, int dataType, int trackType, @Nullable Format trackFormat, int trackSelectionReason, @Nullable Object trackSelectionData, long mediaStartTimeUs, long mediaEndTimeUs) {
            v(loadEventInfo, new d3.i(dataType, trackType, trackFormat, trackSelectionReason, trackSelectionData, h(mediaStartTimeUs), h(mediaEndTimeUs)));
        }

        public void v(final d3.h loadEventInfo, final d3.i mediaLoadData) {
            for (C0082a c0082a : this.f5669c) {
                final l lVar = c0082a.f5672b;
                s0.B0(c0082a.f5671a, new Runnable() { // from class: d3.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f74348a.m(lVar, loadEventInfo, mediaLoadData);
                    }
                });
            }
        }

        public void w(d3.h loadEventInfo, int dataType, int trackType, @Nullable Format trackFormat, int trackSelectionReason, @Nullable Object trackSelectionData, long mediaStartTimeUs, long mediaEndTimeUs, IOException error, boolean wasCanceled) {
            y(loadEventInfo, new d3.i(dataType, trackType, trackFormat, trackSelectionReason, trackSelectionData, h(mediaStartTimeUs), h(mediaEndTimeUs)), error, wasCanceled);
        }

        public void x(d3.h loadEventInfo, int dataType, IOException error, boolean wasCanceled) {
            w(loadEventInfo, dataType, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, error, wasCanceled);
        }

        public void y(final d3.h loadEventInfo, final d3.i mediaLoadData, final IOException error, final boolean wasCanceled) {
            for (C0082a c0082a : this.f5669c) {
                final l lVar = c0082a.f5672b;
                s0.B0(c0082a.f5671a, new Runnable() { // from class: d3.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f74342a.n(lVar, loadEventInfo, mediaLoadData, error, wasCanceled);
                    }
                });
            }
        }

        public void z(d3.h loadEventInfo, int dataType) {
            A(loadEventInfo, dataType, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        }

        private a(CopyOnWriteArrayList<C0082a> listenerAndHandlers, int windowIndex, @Nullable k.a mediaPeriodId, long mediaTimeOffsetMs) {
            this.f5669c = listenerAndHandlers;
            this.f5667a = windowIndex;
            this.f5668b = mediaPeriodId;
            this.f5670d = mediaTimeOffsetMs;
        }
    }

    default void I(int windowIndex, @Nullable k.a mediaPeriodId, d3.i mediaLoadData) {
    }

    default void f0(int windowIndex, k.a mediaPeriodId, d3.i mediaLoadData) {
    }

    default void F(int windowIndex, @Nullable k.a mediaPeriodId, d3.h loadEventInfo, d3.i mediaLoadData) {
    }

    default void G(int windowIndex, @Nullable k.a mediaPeriodId, d3.h loadEventInfo, d3.i mediaLoadData) {
    }

    default void k0(int windowIndex, @Nullable k.a mediaPeriodId, d3.h loadEventInfo, d3.i mediaLoadData) {
    }

    default void H(int windowIndex, @Nullable k.a mediaPeriodId, d3.h loadEventInfo, d3.i mediaLoadData, IOException error, boolean wasCanceled) {
    }
}
