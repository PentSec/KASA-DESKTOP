package com.google.android.exoplayer2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.j1;
import java.io.IOException;

/* JADX INFO: compiled from: Renderer.java */
/* JADX INFO: loaded from: classes.dex */
public interface m1 extends j1.b {

    /* JADX INFO: compiled from: Renderer.java */
    public interface a {
        void a();

        void b(long wakeupDeadlineMs);
    }

    void b();

    boolean c();

    int f();

    String getName();

    int getState();

    @Nullable
    d3.s getStream();

    boolean h();

    boolean isReady();

    boolean k();

    void m(long positionUs, long elapsedRealtimeUs) throws ExoPlaybackException;

    long n();

    void o(long positionUs) throws ExoPlaybackException;

    @Nullable
    com.google.android.exoplayer2.util.u p();

    void r(Format[] formats, d3.s stream, long startPositionUs, long offsetUs) throws ExoPlaybackException;

    void reset();

    void s();

    void setIndex(int index);

    void start() throws ExoPlaybackException;

    void stop();

    void v() throws IOException;

    void w(o1 configuration, Format[] formats, d3.s stream, long positionUs, boolean joining, boolean mayRenderStartOfStream, long startPositionUs, long offsetUs) throws ExoPlaybackException;

    n1 x();

    default void y(float currentPlaybackSpeed, float targetPlaybackSpeed) throws ExoPlaybackException {
    }
}
