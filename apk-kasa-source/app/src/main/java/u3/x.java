package u3;

import android.os.Handler;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.s0;

/* JADX INFO: compiled from: VideoRendererEventListener.java */
/* JADX INFO: loaded from: classes.dex */
public interface x {

    /* JADX INFO: compiled from: VideoRendererEventListener.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        private final Handler f90595a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private final x f90596b;

        public a(@Nullable Handler handler, @Nullable x listener) {
            this.f90595a = listener != null ? (Handler) com.google.android.exoplayer2.util.a.e(handler) : null;
            this.f90596b = listener;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void q(String str, long j11, long j12) {
            ((x) s0.j(this.f90596b)).U(str, j11, j12);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void r(String str) {
            ((x) s0.j(this.f90596b)).B(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void s(com.google.android.exoplayer2.decoder.d dVar) {
            dVar.c();
            ((x) s0.j(this.f90596b)).b0(dVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void t(int i11, long j11) {
            ((x) s0.j(this.f90596b)).K(i11, j11);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void u(com.google.android.exoplayer2.decoder.d dVar) {
            ((x) s0.j(this.f90596b)).i0(dVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void v(Format format, com.google.android.exoplayer2.decoder.e eVar) {
            ((x) s0.j(this.f90596b)).X(format);
            ((x) s0.j(this.f90596b)).Y(format, eVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void w(Object obj, long j11) {
            ((x) s0.j(this.f90596b)).h0(obj, j11);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void x(long j11, int i11) {
            ((x) s0.j(this.f90596b)).Q(j11, i11);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void y(Exception exc) {
            ((x) s0.j(this.f90596b)).a0(exc);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void z(y yVar) {
            ((x) s0.j(this.f90596b)).b(yVar);
        }

        public void A(final Object output) {
            if (this.f90595a != null) {
                final long jElapsedRealtime = SystemClock.elapsedRealtime();
                this.f90595a.post(new Runnable() { // from class: u3.u
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f90585a.w(output, jElapsedRealtime);
                    }
                });
            }
        }

        public void B(final long totalProcessingOffsetUs, final int frameCount) {
            Handler handler = this.f90595a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: u3.r
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f90577a.x(totalProcessingOffsetUs, frameCount);
                    }
                });
            }
        }

        public void C(final Exception videoCodecError) {
            Handler handler = this.f90595a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: u3.t
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f90583a.y(videoCodecError);
                    }
                });
            }
        }

        public void D(final y videoSize) {
            Handler handler = this.f90595a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: u3.q
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f90575a.z(videoSize);
                    }
                });
            }
        }

        public void k(final String decoderName, final long initializedTimestampMs, final long initializationDurationMs) {
            Handler handler = this.f90595a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: u3.w
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f90591a.q(decoderName, initializedTimestampMs, initializationDurationMs);
                    }
                });
            }
        }

        public void l(final String decoderName) {
            Handler handler = this.f90595a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: u3.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f90573a.r(decoderName);
                    }
                });
            }
        }

        public void m(final com.google.android.exoplayer2.decoder.d counters) {
            counters.c();
            Handler handler = this.f90595a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: u3.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f90569a.s(counters);
                    }
                });
            }
        }

        public void n(final int droppedFrameCount, final long elapsedMs) {
            Handler handler = this.f90595a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: u3.v
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f90588a.t(droppedFrameCount, elapsedMs);
                    }
                });
            }
        }

        public void o(final com.google.android.exoplayer2.decoder.d decoderCounters) {
            Handler handler = this.f90595a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: u3.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f90571a.u(decoderCounters);
                    }
                });
            }
        }

        public void p(final Format format, @Nullable final com.google.android.exoplayer2.decoder.e decoderReuseEvaluation) {
            Handler handler = this.f90595a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: u3.s
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f90580a.v(format, decoderReuseEvaluation);
                    }
                });
            }
        }
    }

    default void B(String decoderName) {
    }

    @Deprecated
    default void X(Format format) {
    }

    default void a0(Exception videoCodecError) {
    }

    default void b(y videoSize) {
    }

    default void b0(com.google.android.exoplayer2.decoder.d counters) {
    }

    default void i0(com.google.android.exoplayer2.decoder.d counters) {
    }

    default void K(int count, long elapsedMs) {
    }

    default void Q(long totalProcessingOffsetUs, int frameCount) {
    }

    default void Y(Format format, @Nullable com.google.android.exoplayer2.decoder.e decoderReuseEvaluation) {
    }

    default void h0(Object output, long renderTimeMs) {
    }

    default void U(String decoderName, long initializedTimestampMs, long initializationDurationMs) {
    }
}
