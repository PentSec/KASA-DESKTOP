package com.google.android.exoplayer2.audio;

import android.os.Handler;
import android.os.SystemClock;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.audio.AudioSink;
import com.google.android.exoplayer2.audio.s;
import com.google.android.exoplayer2.decoder.DecoderException;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.decoder.c;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.h1;
import com.google.android.exoplayer2.n1;
import com.google.android.exoplayer2.u0;
import com.google.android.exoplayer2.util.s0;

/* JADX INFO: compiled from: DecoderAudioRenderer.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class y<T extends com.google.android.exoplayer2.decoder.c<DecoderInputBuffer, ? extends com.google.android.exoplayer2.decoder.h, ? extends DecoderException>> extends com.google.android.exoplayer2.g implements com.google.android.exoplayer2.util.u {
    private boolean A;

    @Nullable
    private T B;

    @Nullable
    private DecoderInputBuffer H;

    @Nullable
    private com.google.android.exoplayer2.decoder.h I;

    @Nullable
    private DrmSession L;

    @Nullable
    private DrmSession M;
    private int P;
    private boolean Q;
    private boolean W;
    private long X;
    private boolean Y;
    private boolean Z;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private boolean f4344b1;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private boolean f4345p0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final s.a f4346r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final AudioSink f4347s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final DecoderInputBuffer f4348v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private com.google.android.exoplayer2.decoder.d f4349w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Format f4350x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f4351y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f4352z;

    /* JADX INFO: compiled from: DecoderAudioRenderer.java */
    private final class b implements AudioSink.a {
        private b() {
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.a
        public void a(boolean skipSilenceEnabled) {
            y.this.f4346r.C(skipSilenceEnabled);
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.a
        public void b(long playoutStartSystemTimeMs) {
            y.this.f4346r.B(playoutStartSystemTimeMs);
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.a
        public void c(int bufferSize, long bufferSizeMs, long elapsedSinceLastFeedMs) {
            y.this.f4346r.D(bufferSize, bufferSizeMs, elapsedSinceLastFeedMs);
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.a
        public void d(Exception audioSinkError) {
            com.google.android.exoplayer2.util.s.d("DecoderAudioRenderer", "Audio sink error", audioSinkError);
            y.this.f4346r.l(audioSinkError);
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.a
        public void f() {
            y.this.Z();
        }
    }

    public y(@Nullable Handler eventHandler, @Nullable s eventListener, AudioSink audioSink) {
        super(1);
        this.f4346r = new s.a(eventHandler, eventListener);
        this.f4347s = audioSink;
        audioSink.l(new b());
        this.f4348v = DecoderInputBuffer.k();
        this.P = 0;
        this.W = true;
    }

    private boolean T() throws ExoPlaybackException, AudioSink.WriteException, AudioSink.InitializationException, AudioSink.ConfigurationException, DecoderException {
        if (this.I == null) {
            com.google.android.exoplayer2.decoder.h hVar = (com.google.android.exoplayer2.decoder.h) this.B.c();
            this.I = hVar;
            if (hVar == null) {
                return false;
            }
            int i11 = hVar.skippedOutputBufferCount;
            if (i11 > 0) {
                this.f4349w.f4406f += i11;
                this.f4347s.q();
            }
        }
        if (this.I.isEndOfStream()) {
            if (this.P == 2) {
                c0();
                X();
                this.W = true;
            } else {
                this.I.release();
                this.I = null;
                try {
                    b0();
                } catch (AudioSink.WriteException e11) {
                    throw B(e11, e11.format, e11.isRecoverable, PlaybackException.ERROR_CODE_AUDIO_TRACK_WRITE_FAILED);
                }
            }
            return false;
        }
        if (this.W) {
            this.f4347s.s(W(this.B).a().M(this.f4351y).N(this.f4352z).E(), 0, null);
            this.W = false;
        }
        AudioSink audioSink = this.f4347s;
        com.google.android.exoplayer2.decoder.h hVar2 = this.I;
        if (!audioSink.k(hVar2.f4432b, hVar2.timeUs, 1)) {
            return false;
        }
        this.f4349w.f4405e++;
        this.I.release();
        this.I = null;
        return true;
    }

    private boolean U() throws ExoPlaybackException, DecoderException {
        T t11 = this.B;
        if (t11 == null || this.P == 2 || this.f4345p0) {
            return false;
        }
        if (this.H == null) {
            DecoderInputBuffer decoderInputBuffer = (DecoderInputBuffer) t11.a();
            this.H = decoderInputBuffer;
            if (decoderInputBuffer == null) {
                return false;
            }
        }
        if (this.P == 1) {
            this.H.setFlags(4);
            this.B.d(this.H);
            this.H = null;
            this.P = 2;
            return false;
        }
        u0 u0VarD = D();
        int iO = O(u0VarD, this.H, 0);
        if (iO == -5) {
            Y(u0VarD);
            return true;
        }
        if (iO != -4) {
            if (iO == -3) {
                return false;
            }
            throw new IllegalStateException();
        }
        if (this.H.isEndOfStream()) {
            this.f4345p0 = true;
            this.B.d(this.H);
            this.H = null;
            return false;
        }
        this.H.h();
        a0(this.H);
        this.B.d(this.H);
        this.Q = true;
        this.f4349w.f4403c++;
        this.H = null;
        return true;
    }

    private void V() throws ExoPlaybackException {
        if (this.P != 0) {
            c0();
            X();
            return;
        }
        this.H = null;
        com.google.android.exoplayer2.decoder.h hVar = this.I;
        if (hVar != null) {
            hVar.release();
            this.I = null;
        }
        this.B.flush();
        this.Q = false;
    }

    private void X() throws ExoPlaybackException {
        com.google.android.exoplayer2.drm.x xVarH;
        if (this.B != null) {
            return;
        }
        d0(this.M);
        DrmSession drmSession = this.L;
        if (drmSession != null) {
            xVarH = drmSession.h();
            if (xVarH == null && this.L.a() == null) {
                return;
            }
        } else {
            xVarH = null;
        }
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            com.google.android.exoplayer2.util.p0.a("createAudioDecoder");
            this.B = (T) S(this.f4350x, xVarH);
            com.google.android.exoplayer2.util.p0.c();
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            this.f4346r.m(this.B.getName(), jElapsedRealtime2, jElapsedRealtime2 - jElapsedRealtime);
            this.f4349w.f4401a++;
        } catch (DecoderException e11) {
            com.google.android.exoplayer2.util.s.d("DecoderAudioRenderer", "Audio codec error", e11);
            this.f4346r.k(e11);
            throw A(e11, this.f4350x, PlaybackException.ERROR_CODE_DECODER_INIT_FAILED);
        } catch (OutOfMemoryError e12) {
            throw A(e12, this.f4350x, PlaybackException.ERROR_CODE_DECODER_INIT_FAILED);
        }
    }

    private void Y(u0 formatHolder) throws ExoPlaybackException {
        Format format = (Format) com.google.android.exoplayer2.util.a.e(formatHolder.f5972b);
        e0(formatHolder.f5971a);
        Format format2 = this.f4350x;
        this.f4350x = format;
        this.f4351y = format.W;
        this.f4352z = format.X;
        T t11 = this.B;
        if (t11 == null) {
            X();
            this.f4346r.q(this.f4350x, null);
            return;
        }
        com.google.android.exoplayer2.decoder.e eVar = this.M != this.L ? new com.google.android.exoplayer2.decoder.e(t11.getName(), format2, format, 0, 128) : R(t11.getName(), format2, format);
        if (eVar.f4415d == 0) {
            if (this.Q) {
                this.P = 1;
            } else {
                c0();
                X();
                this.W = true;
            }
        }
        this.f4346r.q(this.f4350x, eVar);
    }

    private void b0() throws AudioSink.WriteException {
        this.f4344b1 = true;
        this.f4347s.o();
    }

    private void c0() {
        this.H = null;
        this.I = null;
        this.P = 0;
        this.Q = false;
        T t11 = this.B;
        if (t11 != null) {
            this.f4349w.f4402b++;
            t11.release();
            this.f4346r.n(this.B.getName());
            this.B = null;
        }
        d0(null);
    }

    private void d0(@Nullable DrmSession session) {
        DrmSession.d(this.L, session);
        this.L = session;
    }

    private void e0(@Nullable DrmSession session) {
        DrmSession.d(this.M, session);
        this.M = session;
    }

    private void g0() {
        long jP = this.f4347s.p(c());
        if (jP != Long.MIN_VALUE) {
            if (!this.Z) {
                jP = Math.max(this.X, jP);
            }
            this.X = jP;
            this.Z = false;
        }
    }

    @Override // com.google.android.exoplayer2.g
    protected void H() {
        this.f4350x = null;
        this.W = true;
        try {
            e0(null);
            c0();
            this.f4347s.reset();
        } finally {
            this.f4346r.o(this.f4349w);
        }
    }

    @Override // com.google.android.exoplayer2.g
    protected void I(boolean joining, boolean mayRenderStartOfStream) throws ExoPlaybackException {
        com.google.android.exoplayer2.decoder.d dVar = new com.google.android.exoplayer2.decoder.d();
        this.f4349w = dVar;
        this.f4346r.p(dVar);
        if (C().f5035a) {
            this.f4347s.h();
        } else {
            this.f4347s.b();
        }
    }

    @Override // com.google.android.exoplayer2.g
    protected void J(long positionUs, boolean joining) throws ExoPlaybackException {
        if (this.A) {
            this.f4347s.g();
        } else {
            this.f4347s.flush();
        }
        this.X = positionUs;
        this.Y = true;
        this.Z = true;
        this.f4345p0 = false;
        this.f4344b1 = false;
        if (this.B != null) {
            V();
        }
    }

    @Override // com.google.android.exoplayer2.g
    protected void L() {
        this.f4347s.play();
    }

    @Override // com.google.android.exoplayer2.g
    protected void M() {
        g0();
        this.f4347s.pause();
    }

    protected com.google.android.exoplayer2.decoder.e R(String decoderName, Format oldFormat, Format newFormat) {
        return new com.google.android.exoplayer2.decoder.e(decoderName, oldFormat, newFormat, 0, 1);
    }

    protected abstract T S(Format format, @Nullable com.google.android.exoplayer2.drm.x mediaCrypto) throws DecoderException;

    protected abstract Format W(T decoder);

    @CallSuper
    protected void Z() {
        this.Z = true;
    }

    @Override // com.google.android.exoplayer2.n1
    public final int a(Format format) {
        if (!com.google.android.exoplayer2.util.w.o(format.f4038q)) {
            return n1.u(0);
        }
        int iF0 = f0(format);
        if (iF0 <= 2) {
            return n1.u(iF0);
        }
        return n1.l(iF0, 8, s0.f6669a >= 21 ? 32 : 0);
    }

    protected void a0(DecoderInputBuffer buffer) {
        if (!this.Y || buffer.isDecodeOnly()) {
            return;
        }
        if (Math.abs(buffer.f4385d - this.X) > 500000) {
            this.X = buffer.f4385d;
        }
        this.Y = false;
    }

    @Override // com.google.android.exoplayer2.m1
    public boolean c() {
        return this.f4344b1 && this.f4347s.c();
    }

    @Override // com.google.android.exoplayer2.util.u
    public void d(h1 playbackParameters) {
        this.f4347s.d(playbackParameters);
    }

    @Override // com.google.android.exoplayer2.util.u
    public h1 e() {
        return this.f4347s.e();
    }

    protected abstract int f0(Format format);

    @Override // com.google.android.exoplayer2.util.u
    public long g() {
        if (getState() == 2) {
            g0();
        }
        return this.X;
    }

    @Override // com.google.android.exoplayer2.m1
    public boolean isReady() {
        return this.f4347s.i() || (this.f4350x != null && (G() || this.I != null));
    }

    @Override // com.google.android.exoplayer2.g, com.google.android.exoplayer2.j1.b
    public void j(int messageType, @Nullable Object message) throws ExoPlaybackException {
        if (messageType == 2) {
            this.f4347s.r(((Float) message).floatValue());
            return;
        }
        if (messageType == 3) {
            this.f4347s.f((e) message);
            return;
        }
        if (messageType == 5) {
            this.f4347s.n((v) message);
        } else if (messageType == 101) {
            this.f4347s.t(((Boolean) message).booleanValue());
        } else if (messageType != 102) {
            super.j(messageType, message);
        } else {
            this.f4347s.j(((Integer) message).intValue());
        }
    }

    @Override // com.google.android.exoplayer2.m1
    public void m(long positionUs, long elapsedRealtimeUs) throws ExoPlaybackException {
        if (this.f4344b1) {
            try {
                this.f4347s.o();
                return;
            } catch (AudioSink.WriteException e11) {
                throw B(e11, e11.format, e11.isRecoverable, PlaybackException.ERROR_CODE_AUDIO_TRACK_WRITE_FAILED);
            }
        }
        if (this.f4350x == null) {
            u0 u0VarD = D();
            this.f4348v.clear();
            int iO = O(u0VarD, this.f4348v, 2);
            if (iO != -5) {
                if (iO == -4) {
                    com.google.android.exoplayer2.util.a.g(this.f4348v.isEndOfStream());
                    this.f4345p0 = true;
                    try {
                        b0();
                        return;
                    } catch (AudioSink.WriteException e12) {
                        throw A(e12, null, PlaybackException.ERROR_CODE_AUDIO_TRACK_WRITE_FAILED);
                    }
                }
                return;
            }
            Y(u0VarD);
        }
        X();
        if (this.B != null) {
            try {
                com.google.android.exoplayer2.util.p0.a("drainAndFeed");
                while (T()) {
                }
                while (U()) {
                }
                com.google.android.exoplayer2.util.p0.c();
                this.f4349w.c();
            } catch (AudioSink.ConfigurationException e13) {
                throw A(e13, e13.format, PlaybackException.ERROR_CODE_AUDIO_TRACK_INIT_FAILED);
            } catch (AudioSink.InitializationException e14) {
                throw B(e14, e14.format, e14.isRecoverable, PlaybackException.ERROR_CODE_AUDIO_TRACK_INIT_FAILED);
            } catch (AudioSink.WriteException e15) {
                throw B(e15, e15.format, e15.isRecoverable, PlaybackException.ERROR_CODE_AUDIO_TRACK_WRITE_FAILED);
            } catch (DecoderException e16) {
                com.google.android.exoplayer2.util.s.d("DecoderAudioRenderer", "Audio codec error", e16);
                this.f4346r.k(e16);
                throw A(e16, this.f4350x, PlaybackException.ERROR_CODE_DECODING_FAILED);
            }
        }
    }

    @Override // com.google.android.exoplayer2.g, com.google.android.exoplayer2.m1
    @Nullable
    public com.google.android.exoplayer2.util.u p() {
        return this;
    }
}
