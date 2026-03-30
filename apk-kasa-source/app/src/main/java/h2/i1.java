package h2;

import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.i1;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.k;
import com.google.android.exoplayer2.u1;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: AnalyticsListener.java */
/* JADX INFO: loaded from: classes.dex */
public interface i1 {

    /* JADX INFO: compiled from: AnalyticsListener.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f76887a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final u1 f76888b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f76889c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public final k.a f76890d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f76891e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final u1 f76892f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f76893g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @Nullable
        public final k.a f76894h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final long f76895i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final long f76896j;

        public a(long realtimeMs, u1 timeline, int windowIndex, @Nullable k.a mediaPeriodId, long eventPlaybackPositionMs, u1 currentTimeline, int currentWindowIndex, @Nullable k.a currentMediaPeriodId, long currentPlaybackPositionMs, long totalBufferedDurationMs) {
            this.f76887a = realtimeMs;
            this.f76888b = timeline;
            this.f76889c = windowIndex;
            this.f76890d = mediaPeriodId;
            this.f76891e = eventPlaybackPositionMs;
            this.f76892f = currentTimeline;
            this.f76893g = currentWindowIndex;
            this.f76894h = currentMediaPeriodId;
            this.f76895i = currentPlaybackPositionMs;
            this.f76896j = totalBufferedDurationMs;
        }

        public boolean equals(@Nullable Object o11) {
            if (this == o11) {
                return true;
            }
            if (o11 == null || a.class != o11.getClass()) {
                return false;
            }
            a aVar = (a) o11;
            return this.f76887a == aVar.f76887a && this.f76889c == aVar.f76889c && this.f76891e == aVar.f76891e && this.f76893g == aVar.f76893g && this.f76895i == aVar.f76895i && this.f76896j == aVar.f76896j && com.google.common.base.i.a(this.f76888b, aVar.f76888b) && com.google.common.base.i.a(this.f76890d, aVar.f76890d) && com.google.common.base.i.a(this.f76892f, aVar.f76892f) && com.google.common.base.i.a(this.f76894h, aVar.f76894h);
        }

        public int hashCode() {
            return com.google.common.base.i.b(Long.valueOf(this.f76887a), this.f76888b, Integer.valueOf(this.f76889c), this.f76890d, Long.valueOf(this.f76891e), this.f76892f, Integer.valueOf(this.f76893g), this.f76894h, Long.valueOf(this.f76895i), Long.valueOf(this.f76896j));
        }
    }

    /* JADX INFO: compiled from: AnalyticsListener.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.google.android.exoplayer2.util.l f76897a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final SparseArray<a> f76898b;

        public b(com.google.android.exoplayer2.util.l flags, SparseArray<a> eventTimes) {
            this.f76897a = flags;
            SparseArray<a> sparseArray = new SparseArray<>(flags.d());
            for (int i11 = 0; i11 < flags.d(); i11++) {
                int iC = flags.c(i11);
                sparseArray.append(iC, (a) com.google.android.exoplayer2.util.a.e(eventTimes.get(iC)));
            }
            this.f76898b = sparseArray;
        }
    }

    default void B(a eventTime) {
    }

    @Deprecated
    default void J(a eventTime) {
    }

    default void N(a eventTime) {
    }

    @Deprecated
    default void P(a eventTime) {
    }

    @Deprecated
    default void U(a eventTime) {
    }

    default void Y(a eventTime) {
    }

    default void a(a eventTime) {
    }

    default void l(a eventTime) {
    }

    default void A(a eventTime, String decoderName) {
    }

    default void C(a eventTime, Metadata metadata) {
    }

    default void F(a eventTime, long playoutStartSystemTimeMs) {
    }

    default void K(a eventTime, boolean skipSilenceEnabled) {
    }

    default void L(a eventTime, d3.i mediaLoadData) {
    }

    @Deprecated
    default void M(a eventTime, List<Metadata> metadataList) {
    }

    default void O(a eventTime, com.google.android.exoplayer2.decoder.d decoderCounters) {
    }

    default void R(a eventTime, d3.i mediaLoadData) {
    }

    default void X(a eventTime, PlaybackException error) {
    }

    default void Z(a eventTime, u3.y videoSize) {
    }

    default void a0(a eventTime, int reason) {
    }

    default void b(a eventTime, com.google.android.exoplayer2.y0 mediaMetadata) {
    }

    default void d(a eventTime, boolean isPlaying) {
    }

    default void e(a eventTime, Exception audioCodecError) {
    }

    default void e0(com.google.android.exoplayer2.i1 player, b events) {
    }

    default void f0(a eventTime, int state) {
    }

    @Deprecated
    default void g0(a eventTime, boolean isLoading) {
    }

    default void i0(a eventTime, i1.b availableCommands) {
    }

    default void j(a eventTime, com.google.android.exoplayer2.decoder.d decoderCounters) {
    }

    default void j0(a eventTime, boolean shuffleModeEnabled) {
    }

    @Deprecated
    default void k(a eventTime, int reason) {
    }

    @Deprecated
    default void k0(a eventTime, Format format) {
    }

    default void l0(a eventTime, Exception audioSinkError) {
    }

    default void n(a eventTime, com.google.android.exoplayer2.decoder.d decoderCounters) {
    }

    @Deprecated
    default void o(a eventTime, Format format) {
    }

    default void p(a eventTime, com.google.android.exoplayer2.h1 playbackParameters) {
    }

    default void p0(a eventTime, int playbackSuppressionReason) {
    }

    default void q0(a eventTime, int state) {
    }

    default void r(a eventTime, int repeatMode) {
    }

    default void s(a eventTime, com.google.android.exoplayer2.decoder.d decoderCounters) {
    }

    default void u(a eventTime, boolean isLoading) {
    }

    default void v(a eventTime, Exception videoCodecError) {
    }

    default void x(a eventTime, float volume) {
    }

    default void y(a eventTime, Exception error) {
    }

    default void z(a eventTime, String decoderName) {
    }

    default void D(a eventTime, int droppedFrames, long elapsedMs) {
    }

    @Deprecated
    default void G(a eventTime, String decoderName, long initializationDurationMs) {
    }

    default void H(a eventTime, d3.h loadEventInfo, d3.i mediaLoadData) {
    }

    @Deprecated
    default void Q(a eventTime, boolean playWhenReady, int playbackState) {
    }

    default void S(a eventTime, int width, int height) {
    }

    default void V(a eventTime, @Nullable com.google.android.exoplayer2.x0 mediaItem, int reason) {
    }

    default void W(a eventTime, Format format, @Nullable com.google.android.exoplayer2.decoder.e decoderReuseEvaluation) {
    }

    @Deprecated
    default void b0(a eventTime, int trackType, com.google.android.exoplayer2.decoder.d decoderCounters) {
    }

    default void d0(a eventTime, d3.h loadEventInfo, d3.i mediaLoadData) {
    }

    default void f(a eventTime, d3.h loadEventInfo, d3.i mediaLoadData) {
    }

    default void g(a eventTime, TrackGroupArray trackGroups, r3.g trackSelections) {
    }

    @Deprecated
    default void h(a eventTime, String decoderName, long initializationDurationMs) {
    }

    default void h0(a eventTime, Object output, long renderTimeMs) {
    }

    @Deprecated
    default void i(a eventTime, int trackType, Format format) {
    }

    @Deprecated
    default void o0(a eventTime, int trackType, com.google.android.exoplayer2.decoder.d decoderCounters) {
    }

    default void q(a eventTime, boolean playWhenReady, int reason) {
    }

    default void t(a eventTime, long totalProcessingOffsetUs, int frameCount) {
    }

    default void w(a eventTime, Format format, @Nullable com.google.android.exoplayer2.decoder.e decoderReuseEvaluation) {
    }

    @Deprecated
    default void E(a eventTime, int trackType, String decoderName, long initializationDurationMs) {
    }

    default void I(a eventTime, int totalLoadTimeMs, long totalBytesLoaded, long bitrateEstimate) {
    }

    default void c(a eventTime, int bufferSize, long bufferSizeMs, long elapsedSinceLastFeedMs) {
    }

    default void c0(a eventTime, i1.f oldPosition, i1.f newPosition, int reason) {
    }

    default void m(a eventTime, String decoderName, long initializedTimestampMs, long initializationDurationMs) {
    }

    default void m0(a eventTime, String decoderName, long initializedTimestampMs, long initializationDurationMs) {
    }

    default void T(a eventTime, d3.h loadEventInfo, d3.i mediaLoadData, IOException error, boolean wasCanceled) {
    }

    @Deprecated
    default void n0(a eventTime, int width, int height, int unappliedRotationDegrees, float pixelWidthHeightRatio) {
    }
}
