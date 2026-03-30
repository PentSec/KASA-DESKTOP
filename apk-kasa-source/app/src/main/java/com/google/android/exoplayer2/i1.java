package com.google.android.exoplayer2;

import android.os.Looper;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.util.l;
import java.util.List;

/* JADX INFO: compiled from: Player.java */
/* JADX INFO: loaded from: classes.dex */
public interface i1 {

    /* JADX INFO: compiled from: Player.java */
    public static final class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f4682b = new a().e();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final h<b> f4683c = new p();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.google.android.exoplayer2.util.l f4684a;

        /* JADX INFO: compiled from: Player.java */
        public static final class a {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private static final int[] f4685b = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27};

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final l.b f4686a = new l.b();

            public a a(int command) {
                this.f4686a.a(command);
                return this;
            }

            public a b(b commands) {
                this.f4686a.b(commands.f4684a);
                return this;
            }

            public a c(int... commands) {
                this.f4686a.c(commands);
                return this;
            }

            public a d(int command, boolean condition) {
                this.f4686a.d(command, condition);
                return this;
            }

            public b e() {
                return new b(this.f4686a.e());
            }
        }

        public boolean b(int command) {
            return this.f4684a.a(command);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof b) {
                return this.f4684a.equals(((b) obj).f4684a);
            }
            return false;
        }

        public int hashCode() {
            return this.f4684a.hashCode();
        }

        private b(com.google.android.exoplayer2.util.l flags) {
            this.f4684a = flags;
        }
    }

    /* JADX INFO: compiled from: Player.java */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.google.android.exoplayer2.util.l f4687a;

        public d(com.google.android.exoplayer2.util.l flags) {
            this.f4687a = flags;
        }

        public boolean a(int event) {
            return this.f4687a.a(event);
        }

        public boolean b(int... events) {
            return this.f4687a.b(events);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof d) {
                return this.f4687a.equals(((d) obj).f4687a);
            }
            return false;
        }

        public int hashCode() {
            return this.f4687a.hashCode();
        }
    }

    /* JADX INFO: compiled from: Player.java */
    public static final class f {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final h<f> f4688i = new p();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public final Object f4689a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f4690b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final Object f4691c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f4692d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f4693e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final long f4694f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f4695g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f4696h;

        public f(@Nullable Object windowUid, int windowIndex, @Nullable Object periodUid, int periodIndex, long positionMs, long contentPositionMs, int adGroupIndex, int adIndexInAdGroup) {
            this.f4689a = windowUid;
            this.f4690b = windowIndex;
            this.f4691c = periodUid;
            this.f4692d = periodIndex;
            this.f4693e = positionMs;
            this.f4694f = contentPositionMs;
            this.f4695g = adGroupIndex;
            this.f4696h = adIndexInAdGroup;
        }

        public boolean equals(@Nullable Object o11) {
            if (this == o11) {
                return true;
            }
            if (o11 == null || f.class != o11.getClass()) {
                return false;
            }
            f fVar = (f) o11;
            return this.f4690b == fVar.f4690b && this.f4692d == fVar.f4692d && this.f4693e == fVar.f4693e && this.f4694f == fVar.f4694f && this.f4695g == fVar.f4695g && this.f4696h == fVar.f4696h && com.google.common.base.i.a(this.f4689a, fVar.f4689a) && com.google.common.base.i.a(this.f4691c, fVar.f4691c);
        }

        public int hashCode() {
            return com.google.common.base.i.b(this.f4689a, Integer.valueOf(this.f4690b), this.f4691c, Integer.valueOf(this.f4692d), Integer.valueOf(this.f4690b), Long.valueOf(this.f4693e), Long.valueOf(this.f4694f), Integer.valueOf(this.f4695g), Integer.valueOf(this.f4696h));
        }
    }

    int A();

    long C();

    long D();

    void E();

    boolean F();

    int G();

    void H();

    void I(boolean playWhenReady);

    List<h3.a> J();

    int K();

    u1 L();

    Looper M();

    void N();

    r3.g O();

    void Q(int windowIndex, long positionMs);

    b R();

    void S(x0 mediaItem);

    u3.y T();

    long U();

    void V(e listener);

    int W();

    long X();

    int Y();

    boolean Z();

    @Nullable
    PlaybackException a();

    void a0();

    void b(@Nullable SurfaceView surfaceView);

    y0 b0();

    void c(@Nullable TextureView textureView);

    long c0();

    void d(h1 playbackParameters);

    h1 e();

    void f(@Nullable TextureView textureView);

    void g(@Nullable SurfaceView surfaceView);

    long getCurrentPosition();

    long getDuration();

    int getPlaybackState();

    int getRepeatMode();

    boolean h();

    long i();

    boolean isPlaying();

    void l(e listener);

    void m(List<x0> mediaItems, boolean resetPosition);

    void n(int fromIndex, int toIndex);

    int p();

    void play();

    void prepare();

    boolean q(int command);

    TrackGroupArray r();

    void release();

    void seekTo(long positionMs);

    void setRepeatMode(int repeatMode);

    boolean v();

    void w(boolean shuffleModeEnabled);

    int y();

    int z();

    /* JADX INFO: compiled from: Player.java */
    @Deprecated
    public interface c {
        @Deprecated
        default void J() {
        }

        @Deprecated
        default void A(boolean isLoading) {
        }

        @Deprecated
        default void T(List<Metadata> metadataList) {
        }

        default void c(h1 playbackParameters) {
        }

        @Deprecated
        default void c0(int reason) {
        }

        default void g(y0 mediaMetadata) {
        }

        default void h(boolean shuffleModeEnabled) {
        }

        default void j(@Nullable PlaybackException error) {
        }

        default void k(PlaybackException error) {
        }

        default void n(boolean isPlaying) {
        }

        default void o(int playbackSuppressionReason) {
        }

        default void onRepeatModeChanged(int repeatMode) {
        }

        default void p(b availableCommands) {
        }

        default void q(int playbackState) {
        }

        default void v(boolean isLoading) {
        }

        default void f(u1 timeline, int reason) {
        }

        @Deprecated
        default void g0(boolean playWhenReady, int playbackState) {
        }

        default void m(boolean playWhenReady, int reason) {
        }

        default void x(i1 player, d events) {
        }

        default void y(@Nullable x0 mediaItem, int reason) {
        }

        default void z(TrackGroupArray trackGroups, r3.g trackSelections) {
        }

        default void e(f oldPosition, f newPosition, int reason) {
        }
    }

    /* JADX INFO: compiled from: Player.java */
    public interface e extends u3.m, com.google.android.exoplayer2.audio.h, h3.j, v2.d, j2.b, c {
        @Override // u3.m
        default void s() {
        }

        @Override // com.google.android.exoplayer2.audio.h
        default void a(boolean skipSilenceEnabled) {
        }

        @Override // u3.m
        default void b(u3.y videoSize) {
        }

        @Override // com.google.android.exoplayer2.i1.c
        default void c(h1 playbackParameters) {
        }

        @Override // com.google.android.exoplayer2.i1.c
        default void g(y0 mediaMetadata) {
        }

        @Override // com.google.android.exoplayer2.i1.c
        default void h(boolean shuffleModeEnabled) {
        }

        @Override // com.google.android.exoplayer2.i1.c
        default void j(@Nullable PlaybackException error) {
        }

        @Override // com.google.android.exoplayer2.i1.c
        default void k(PlaybackException error) {
        }

        @Override // j2.b
        default void l(j2.a deviceInfo) {
        }

        @Override // com.google.android.exoplayer2.i1.c
        default void n(boolean isPlaying) {
        }

        @Override // com.google.android.exoplayer2.i1.c
        default void o(int playbackSuppressionReason) {
        }

        @Override // com.google.android.exoplayer2.i1.c
        default void onRepeatModeChanged(int repeatMode) {
        }

        @Override // com.google.android.exoplayer2.i1.c
        default void p(b availableCommands) {
        }

        @Override // com.google.android.exoplayer2.i1.c
        default void q(int playbackState) {
        }

        @Override // v2.d
        default void r(Metadata metadata) {
        }

        @Override // h3.j
        default void t(List<h3.a> cues) {
        }

        @Override // com.google.android.exoplayer2.i1.c
        default void v(boolean isLoading) {
        }

        @Override // com.google.android.exoplayer2.audio.h
        default void w(float volume) {
        }

        @Override // com.google.android.exoplayer2.i1.c
        default void f(u1 timeline, int reason) {
        }

        @Override // j2.b
        default void i(int volume, boolean muted) {
        }

        @Override // com.google.android.exoplayer2.i1.c
        default void m(boolean playWhenReady, int reason) {
        }

        @Override // u3.m
        default void u(int width, int height) {
        }

        @Override // com.google.android.exoplayer2.i1.c
        default void x(i1 player, d events) {
        }

        @Override // com.google.android.exoplayer2.i1.c
        default void y(@Nullable x0 mediaItem, int reason) {
        }

        @Override // com.google.android.exoplayer2.i1.c
        default void z(TrackGroupArray trackGroups, r3.g trackSelections) {
        }

        @Override // com.google.android.exoplayer2.i1.c
        default void e(f oldPosition, f newPosition, int reason) {
        }
    }
}
