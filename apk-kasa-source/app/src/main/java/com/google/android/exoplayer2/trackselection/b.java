package com.google.android.exoplayer2.trackselection;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.k;
import com.google.android.exoplayer2.u1;
import f3.e;
import java.util.List;
import r3.f;

/* JADX INFO: compiled from: ExoTrackSelection.java */
/* JADX INFO: loaded from: classes.dex */
public interface b extends f {

    /* JADX INFO: compiled from: ExoTrackSelection.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final TrackGroup f5958a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f5959b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f5960c;

        public a(TrackGroup group, int... tracks) {
            this(group, tracks, 0);
        }

        public a(TrackGroup group, int[] tracks, int type) {
            this.f5958a = group;
            this.f5959b = tracks;
            this.f5960c = type;
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.trackselection.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ExoTrackSelection.java */
    public interface InterfaceC0084b {
        b[] a(a[] definitions, s3.d bandwidthMeter, k.a mediaPeriodId, u1 timeline);
    }

    void b();

    void c();

    int d();

    boolean e(int index, long nowMs);

    void i(long playbackPositionUs, long bufferedDurationUs, long availableDurationUs, List<? extends f3.d> queue, e[] mediaChunkIterators);

    int j(long playbackPositionUs, List<? extends f3.d> queue);

    int k();

    Format l();

    boolean n(int index, long exclusionDurationMs);

    void p(float playbackSpeed);

    @Nullable
    Object q();

    int t();

    default boolean u(long playbackPositionUs, f3.b loadingChunk, List<? extends f3.d> queue) {
        return false;
    }

    default void f() {
    }

    default void m() {
    }

    default void r(boolean playWhenReady) {
    }
}
