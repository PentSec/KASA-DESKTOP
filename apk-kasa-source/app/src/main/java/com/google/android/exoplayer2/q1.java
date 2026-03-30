package com.google.android.exoplayer2;

import androidx.annotation.Nullable;
import androidx.core.location.LocationRequestCompat;

/* JADX INFO: compiled from: SeekParameters.java */
/* JADX INFO: loaded from: classes.dex */
public final class q1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final q1 f5102c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final q1 f5103d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final q1 f5104e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final q1 f5105f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final q1 f5106g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f5107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f5108b;

    static {
        q1 q1Var = new q1(0L, 0L);
        f5102c = q1Var;
        f5103d = new q1(LocationRequestCompat.PASSIVE_INTERVAL, LocationRequestCompat.PASSIVE_INTERVAL);
        f5104e = new q1(LocationRequestCompat.PASSIVE_INTERVAL, 0L);
        f5105f = new q1(0L, LocationRequestCompat.PASSIVE_INTERVAL);
        f5106g = q1Var;
    }

    public q1(long toleranceBeforeUs, long toleranceAfterUs) {
        com.google.android.exoplayer2.util.a.a(toleranceBeforeUs >= 0);
        com.google.android.exoplayer2.util.a.a(toleranceAfterUs >= 0);
        this.f5107a = toleranceBeforeUs;
        this.f5108b = toleranceAfterUs;
    }

    public long a(long positionUs, long firstSyncUs, long secondSyncUs) {
        long j11 = this.f5107a;
        if (j11 == 0 && this.f5108b == 0) {
            return positionUs;
        }
        long jM0 = com.google.android.exoplayer2.util.s0.M0(positionUs, j11, Long.MIN_VALUE);
        long jB = com.google.android.exoplayer2.util.s0.b(positionUs, this.f5108b, LocationRequestCompat.PASSIVE_INTERVAL);
        boolean z11 = jM0 <= firstSyncUs && firstSyncUs <= jB;
        boolean z12 = jM0 <= secondSyncUs && secondSyncUs <= jB;
        return (z11 && z12) ? Math.abs(firstSyncUs - positionUs) <= Math.abs(secondSyncUs - positionUs) ? firstSyncUs : secondSyncUs : z11 ? firstSyncUs : z12 ? secondSyncUs : jM0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || q1.class != obj.getClass()) {
            return false;
        }
        q1 q1Var = (q1) obj;
        return this.f5107a == q1Var.f5107a && this.f5108b == q1Var.f5108b;
    }

    public int hashCode() {
        return (((int) this.f5107a) * 31) + ((int) this.f5108b);
    }
}
