package com.google.android.exoplayer2;

import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: PlaybackParameters.java */
/* JADX INFO: loaded from: classes.dex */
public final class h1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final h1 f4670d = new h1(1.0f);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final h<h1> f4671e = new p();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f4672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f4673b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f4674c;

    public h1(float speed) {
        this(speed, 1.0f);
    }

    public long a(long timeMs) {
        return timeMs * ((long) this.f4674c);
    }

    @CheckResult
    public h1 b(float speed) {
        return new h1(speed, this.f4673b);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || h1.class != obj.getClass()) {
            return false;
        }
        h1 h1Var = (h1) obj;
        return this.f4672a == h1Var.f4672a && this.f4673b == h1Var.f4673b;
    }

    public int hashCode() {
        return ((527 + Float.floatToRawIntBits(this.f4672a)) * 31) + Float.floatToRawIntBits(this.f4673b);
    }

    public String toString() {
        return com.google.android.exoplayer2.util.s0.B("PlaybackParameters(speed=%.2f, pitch=%.2f)", Float.valueOf(this.f4672a), Float.valueOf(this.f4673b));
    }

    public h1(float speed, float pitch) {
        com.google.android.exoplayer2.util.a.a(speed > 0.0f);
        com.google.android.exoplayer2.util.a.a(pitch > 0.0f);
        this.f4672a = speed;
        this.f4673b = pitch;
        this.f4674c = Math.round(speed * 1000.0f);
    }
}
