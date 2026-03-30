package com.google.android.exoplayer2.audio;

import android.os.Handler;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.s0;

/* JADX INFO: compiled from: AudioRendererEventListener.java */
/* JADX INFO: loaded from: classes.dex */
public interface s {

    /* JADX INFO: compiled from: AudioRendererEventListener.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        private final Handler f4294a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private final s f4295b;

        public a(@Nullable Handler handler, @Nullable s listener) {
            this.f4294a = listener != null ? (Handler) com.google.android.exoplayer2.util.a.e(handler) : null;
            this.f4295b = listener;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void A(int i11, long j11, long j12) {
            ((s) s0.j(this.f4295b)).m0(i11, j11, j12);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void r(Exception exc) {
            ((s) s0.j(this.f4295b)).O(exc);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void s(Exception exc) {
            ((s) s0.j(this.f4295b)).d(exc);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void t(String str, long j11, long j12) {
            ((s) s0.j(this.f4295b)).E(str, j11, j12);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void u(String str) {
            ((s) s0.j(this.f4295b)).D(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void v(com.google.android.exoplayer2.decoder.d dVar) {
            dVar.c();
            ((s) s0.j(this.f4295b)).d0(dVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void w(com.google.android.exoplayer2.decoder.d dVar) {
            ((s) s0.j(this.f4295b)).S(dVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void x(Format format, com.google.android.exoplayer2.decoder.e eVar) {
            ((s) s0.j(this.f4295b)).j0(format);
            ((s) s0.j(this.f4295b)).L(format, eVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void y(long j11) {
            ((s) s0.j(this.f4295b)).Z(j11);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void z(boolean z11) {
            ((s) s0.j(this.f4295b)).a(z11);
        }

        public void B(final long playoutStartSystemTimeMs) {
            Handler handler = this.f4294a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.audio.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f4204a.y(playoutStartSystemTimeMs);
                    }
                });
            }
        }

        public void C(final boolean skipSilenceEnabled) {
            Handler handler = this.f4294a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.audio.q
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f4281a.z(skipSilenceEnabled);
                    }
                });
            }
        }

        public void D(final int bufferSize, final long bufferSizeMs, final long elapsedSinceLastFeedMs) {
            Handler handler = this.f4294a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.audio.r
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f4290a.A(bufferSize, bufferSizeMs, elapsedSinceLastFeedMs);
                    }
                });
            }
        }

        public void k(final Exception audioCodecError) {
            Handler handler = this.f4294a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.audio.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f4238a.r(audioCodecError);
                    }
                });
            }
        }

        public void l(final Exception audioSinkError) {
            Handler handler = this.f4294a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.audio.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f4224a.s(audioSinkError);
                    }
                });
            }
        }

        public void m(final String decoderName, final long initializedTimestampMs, final long initializationDurationMs) {
            Handler handler = this.f4294a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.audio.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f4262a.t(decoderName, initializedTimestampMs, initializationDurationMs);
                    }
                });
            }
        }

        public void n(final String decoderName) {
            Handler handler = this.f4294a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.audio.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f4188a.u(decoderName);
                    }
                });
            }
        }

        public void o(final com.google.android.exoplayer2.decoder.d counters) {
            counters.c();
            Handler handler = this.f4294a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.audio.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f4220a.v(counters);
                    }
                });
            }
        }

        public void p(final com.google.android.exoplayer2.decoder.d decoderCounters) {
            Handler handler = this.f4294a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.audio.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f4222a.w(decoderCounters);
                    }
                });
            }
        }

        public void q(final Format format, @Nullable final com.google.android.exoplayer2.decoder.e decoderReuseEvaluation) {
            Handler handler = this.f4294a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.audio.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f4191a.x(format, decoderReuseEvaluation);
                    }
                });
            }
        }
    }

    default void D(String decoderName) {
    }

    default void O(Exception audioCodecError) {
    }

    default void S(com.google.android.exoplayer2.decoder.d counters) {
    }

    default void Z(long playoutStartSystemTimeMs) {
    }

    default void a(boolean skipSilenceEnabled) {
    }

    default void d(Exception audioSinkError) {
    }

    default void d0(com.google.android.exoplayer2.decoder.d counters) {
    }

    @Deprecated
    default void j0(Format format) {
    }

    default void L(Format format, @Nullable com.google.android.exoplayer2.decoder.e decoderReuseEvaluation) {
    }

    default void E(String decoderName, long initializedTimestampMs, long initializationDurationMs) {
    }

    default void m0(int bufferSize, long bufferSizeMs, long elapsedSinceLastFeedMs) {
    }
}
