package com.google.android.exoplayer2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.k;

/* JADX INFO: compiled from: MediaPeriodInfo.java */
/* JADX INFO: loaded from: classes.dex */
final class a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k.a f4076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f4077b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f4078c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f4079d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f4080e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f4081f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f4082g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f4083h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f4084i;

    a1(k.a id2, long startPositionUs, long requestedContentPositionUs, long endPositionUs, long durationUs, boolean isFollowedByTransitionToSameStream, boolean isLastInTimelinePeriod, boolean isLastInTimelineWindow, boolean isFinal) {
        boolean z11 = false;
        com.google.android.exoplayer2.util.a.a(!isFinal || isLastInTimelinePeriod);
        com.google.android.exoplayer2.util.a.a(!isLastInTimelineWindow || isLastInTimelinePeriod);
        if (!isFollowedByTransitionToSameStream || (!isLastInTimelinePeriod && !isLastInTimelineWindow && !isFinal)) {
            z11 = true;
        }
        com.google.android.exoplayer2.util.a.a(z11);
        this.f4076a = id2;
        this.f4077b = startPositionUs;
        this.f4078c = requestedContentPositionUs;
        this.f4079d = endPositionUs;
        this.f4080e = durationUs;
        this.f4081f = isFollowedByTransitionToSameStream;
        this.f4082g = isLastInTimelinePeriod;
        this.f4083h = isLastInTimelineWindow;
        this.f4084i = isFinal;
    }

    public a1 a(long requestedContentPositionUs) {
        return requestedContentPositionUs == this.f4078c ? this : new a1(this.f4076a, this.f4077b, requestedContentPositionUs, this.f4079d, this.f4080e, this.f4081f, this.f4082g, this.f4083h, this.f4084i);
    }

    public a1 b(long startPositionUs) {
        return startPositionUs == this.f4077b ? this : new a1(this.f4076a, startPositionUs, this.f4078c, this.f4079d, this.f4080e, this.f4081f, this.f4082g, this.f4083h, this.f4084i);
    }

    public boolean equals(@Nullable Object o11) {
        if (this == o11) {
            return true;
        }
        if (o11 == null || a1.class != o11.getClass()) {
            return false;
        }
        a1 a1Var = (a1) o11;
        return this.f4077b == a1Var.f4077b && this.f4078c == a1Var.f4078c && this.f4079d == a1Var.f4079d && this.f4080e == a1Var.f4080e && this.f4081f == a1Var.f4081f && this.f4082g == a1Var.f4082g && this.f4083h == a1Var.f4083h && this.f4084i == a1Var.f4084i && com.google.android.exoplayer2.util.s0.c(this.f4076a, a1Var.f4076a);
    }

    public int hashCode() {
        return ((((((((((((((((527 + this.f4076a.hashCode()) * 31) + ((int) this.f4077b)) * 31) + ((int) this.f4078c)) * 31) + ((int) this.f4079d)) * 31) + ((int) this.f4080e)) * 31) + (this.f4081f ? 1 : 0)) * 31) + (this.f4082g ? 1 : 0)) * 31) + (this.f4083h ? 1 : 0)) * 31) + (this.f4084i ? 1 : 0);
    }
}
