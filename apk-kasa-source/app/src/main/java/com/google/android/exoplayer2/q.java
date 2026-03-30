package com.google.android.exoplayer2;

import android.view.SurfaceView;
import android.view.TextureView;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: ExoPlayer.java */
/* JADX INFO: loaded from: classes.dex */
public interface q extends i1 {

    /* JADX INFO: compiled from: ExoPlayer.java */
    public interface b {
        @Deprecated
        void B(h3.j listener);

        @Deprecated
        void t(h3.j listener);
    }

    /* JADX INFO: compiled from: ExoPlayer.java */
    public interface c {
        void b(@Nullable SurfaceView surfaceView);

        void c(@Nullable TextureView textureView);

        void f(@Nullable TextureView textureView);

        void g(@Nullable SurfaceView surfaceView);

        @Deprecated
        void s(u3.m listener);

        @Deprecated
        void x(u3.m listener);
    }

    int P(int index);

    ExoPlaybackException a();

    @Nullable
    r3.h j();

    void k(com.google.android.exoplayer2.source.k mediaSource);

    @Nullable
    c o();

    @Nullable
    b u();

    /* JADX INFO: compiled from: ExoPlayer.java */
    public interface a {
        default void F(boolean sleepingForOffload) {
        }

        default void R(boolean offloadSchedulingEnabled) {
        }
    }
}
