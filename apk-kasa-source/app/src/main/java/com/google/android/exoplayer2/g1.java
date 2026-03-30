package com.google.android.exoplayer2;

import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.k;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* JADX INFO: compiled from: PlaybackInfo.java */
/* JADX INFO: loaded from: classes.dex */
final class g1 {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final k.a f4649t = new k.a(new Object());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u1 f4650a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k.a f4651b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f4652c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f4653d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4654e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final ExoPlaybackException f4655f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f4656g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TrackGroupArray f4657h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final r3.i f4658i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List<Metadata> f4659j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final k.a f4660k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f4661l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f4662m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final h1 f4663n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f4664o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f4665p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public volatile long f4666q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public volatile long f4667r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public volatile long f4668s;

    public g1(u1 timeline, k.a periodId, long requestedContentPositionUs, long discontinuityStartPositionUs, int playbackState, @Nullable ExoPlaybackException playbackError, boolean isLoading, TrackGroupArray trackGroups, r3.i trackSelectorResult, List<Metadata> staticMetadata, k.a loadingMediaPeriodId, boolean playWhenReady, int playbackSuppressionReason, h1 playbackParameters, long bufferedPositionUs, long totalBufferedDurationUs, long positionUs, boolean offloadSchedulingEnabled, boolean sleepingForOffload) {
        this.f4650a = timeline;
        this.f4651b = periodId;
        this.f4652c = requestedContentPositionUs;
        this.f4653d = discontinuityStartPositionUs;
        this.f4654e = playbackState;
        this.f4655f = playbackError;
        this.f4656g = isLoading;
        this.f4657h = trackGroups;
        this.f4658i = trackSelectorResult;
        this.f4659j = staticMetadata;
        this.f4660k = loadingMediaPeriodId;
        this.f4661l = playWhenReady;
        this.f4662m = playbackSuppressionReason;
        this.f4663n = playbackParameters;
        this.f4666q = bufferedPositionUs;
        this.f4667r = totalBufferedDurationUs;
        this.f4668s = positionUs;
        this.f4664o = offloadSchedulingEnabled;
        this.f4665p = sleepingForOffload;
    }

    public static g1 k(r3.i emptyTrackSelectorResult) {
        u1 u1Var = u1.f5973a;
        k.a aVar = f4649t;
        return new g1(u1Var, aVar, -9223372036854775807L, 0L, 1, null, false, TrackGroupArray.f5268d, emptyTrackSelectorResult, ImmutableList.of(), aVar, false, 0, h1.f4670d, 0L, 0L, 0L, false, false);
    }

    public static k.a l() {
        return f4649t;
    }

    @CheckResult
    public g1 a(boolean isLoading) {
        return new g1(this.f4650a, this.f4651b, this.f4652c, this.f4653d, this.f4654e, this.f4655f, isLoading, this.f4657h, this.f4658i, this.f4659j, this.f4660k, this.f4661l, this.f4662m, this.f4663n, this.f4666q, this.f4667r, this.f4668s, this.f4664o, this.f4665p);
    }

    @CheckResult
    public g1 b(k.a loadingMediaPeriodId) {
        return new g1(this.f4650a, this.f4651b, this.f4652c, this.f4653d, this.f4654e, this.f4655f, this.f4656g, this.f4657h, this.f4658i, this.f4659j, loadingMediaPeriodId, this.f4661l, this.f4662m, this.f4663n, this.f4666q, this.f4667r, this.f4668s, this.f4664o, this.f4665p);
    }

    @CheckResult
    public g1 c(k.a periodId, long positionUs, long requestedContentPositionUs, long discontinuityStartPositionUs, long totalBufferedDurationUs, TrackGroupArray trackGroups, r3.i trackSelectorResult, List<Metadata> staticMetadata) {
        return new g1(this.f4650a, periodId, requestedContentPositionUs, discontinuityStartPositionUs, this.f4654e, this.f4655f, this.f4656g, trackGroups, trackSelectorResult, staticMetadata, this.f4660k, this.f4661l, this.f4662m, this.f4663n, this.f4666q, totalBufferedDurationUs, positionUs, this.f4664o, this.f4665p);
    }

    @CheckResult
    public g1 d(boolean offloadSchedulingEnabled) {
        return new g1(this.f4650a, this.f4651b, this.f4652c, this.f4653d, this.f4654e, this.f4655f, this.f4656g, this.f4657h, this.f4658i, this.f4659j, this.f4660k, this.f4661l, this.f4662m, this.f4663n, this.f4666q, this.f4667r, this.f4668s, offloadSchedulingEnabled, this.f4665p);
    }

    @CheckResult
    public g1 e(boolean playWhenReady, int playbackSuppressionReason) {
        return new g1(this.f4650a, this.f4651b, this.f4652c, this.f4653d, this.f4654e, this.f4655f, this.f4656g, this.f4657h, this.f4658i, this.f4659j, this.f4660k, playWhenReady, playbackSuppressionReason, this.f4663n, this.f4666q, this.f4667r, this.f4668s, this.f4664o, this.f4665p);
    }

    @CheckResult
    public g1 f(@Nullable ExoPlaybackException playbackError) {
        return new g1(this.f4650a, this.f4651b, this.f4652c, this.f4653d, this.f4654e, playbackError, this.f4656g, this.f4657h, this.f4658i, this.f4659j, this.f4660k, this.f4661l, this.f4662m, this.f4663n, this.f4666q, this.f4667r, this.f4668s, this.f4664o, this.f4665p);
    }

    @CheckResult
    public g1 g(h1 playbackParameters) {
        return new g1(this.f4650a, this.f4651b, this.f4652c, this.f4653d, this.f4654e, this.f4655f, this.f4656g, this.f4657h, this.f4658i, this.f4659j, this.f4660k, this.f4661l, this.f4662m, playbackParameters, this.f4666q, this.f4667r, this.f4668s, this.f4664o, this.f4665p);
    }

    @CheckResult
    public g1 h(int playbackState) {
        return new g1(this.f4650a, this.f4651b, this.f4652c, this.f4653d, playbackState, this.f4655f, this.f4656g, this.f4657h, this.f4658i, this.f4659j, this.f4660k, this.f4661l, this.f4662m, this.f4663n, this.f4666q, this.f4667r, this.f4668s, this.f4664o, this.f4665p);
    }

    @CheckResult
    public g1 i(boolean sleepingForOffload) {
        return new g1(this.f4650a, this.f4651b, this.f4652c, this.f4653d, this.f4654e, this.f4655f, this.f4656g, this.f4657h, this.f4658i, this.f4659j, this.f4660k, this.f4661l, this.f4662m, this.f4663n, this.f4666q, this.f4667r, this.f4668s, this.f4664o, sleepingForOffload);
    }

    @CheckResult
    public g1 j(u1 timeline) {
        return new g1(timeline, this.f4651b, this.f4652c, this.f4653d, this.f4654e, this.f4655f, this.f4656g, this.f4657h, this.f4658i, this.f4659j, this.f4660k, this.f4661l, this.f4662m, this.f4663n, this.f4666q, this.f4667r, this.f4668s, this.f4664o, this.f4665p);
    }
}
