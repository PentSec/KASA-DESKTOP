package u3;

import android.os.Handler;
import android.os.SystemClock;
import android.view.Surface;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import androidx.work.WorkRequest;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.decoder.DecoderException;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.u0;
import com.google.android.exoplayer2.util.n0;
import com.google.android.exoplayer2.util.p0;
import com.google.android.exoplayer2.video.VideoDecoderOutputBuffer;
import u3.x;

/* JADX INFO: compiled from: DecoderVideoRenderer.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class b extends com.google.android.exoplayer2.g {

    @Nullable
    private com.google.android.exoplayer2.decoder.c<g, ? extends VideoDecoderOutputBuffer, ? extends DecoderException> A;
    private g B;
    private VideoDecoderOutputBuffer H;
    private int I;

    @Nullable
    private Object L;

    @Nullable
    private Surface M;
    private boolean M1;

    @Nullable
    private h P;

    @Nullable
    private i Q;

    @Nullable
    private y V1;
    protected com.google.android.exoplayer2.decoder.d V2;

    @Nullable
    private DrmSession W;

    @Nullable
    private DrmSession X;
    private int Y;
    private boolean Z;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private boolean f90471b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private long f90472b2;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private boolean f90473i1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    private int f90474i2;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private boolean f90475p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private long f90476p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private int f90477p2;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final long f90478r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f90479s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final x.a f90480v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private long f90481v1;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    private int f90482v2;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final n0<Format> f90483w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final DecoderInputBuffer f90484x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private boolean f90485x1;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private long f90486x2;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Format f90487y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private boolean f90488y1;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private long f90489y2;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Format f90490z;

    protected b(long allowedJoiningTimeMs, @Nullable Handler eventHandler, @Nullable x eventListener, int maxDroppedFramesToNotify) {
        super(2);
        this.f90478r = allowedJoiningTimeMs;
        this.f90479s = maxDroppedFramesToNotify;
        this.f90481v1 = -9223372036854775807L;
        S();
        this.f90483w = new n0<>();
        this.f90484x = DecoderInputBuffer.k();
        this.f90480v = new x.a(eventHandler, eventListener);
        this.Y = 0;
        this.I = -1;
    }

    private void R() {
        this.f90475p0 = false;
    }

    private void S() {
        this.V1 = null;
    }

    private boolean U(long positionUs, long elapsedRealtimeUs) throws ExoPlaybackException, DecoderException {
        if (this.H == null) {
            VideoDecoderOutputBuffer videoDecoderOutputBufferC = this.A.c();
            this.H = videoDecoderOutputBufferC;
            if (videoDecoderOutputBufferC == null) {
                return false;
            }
            com.google.android.exoplayer2.decoder.d dVar = this.V2;
            int i11 = dVar.f4406f;
            int i12 = videoDecoderOutputBufferC.skippedOutputBufferCount;
            dVar.f4406f = i11 + i12;
            this.f90482v2 -= i12;
        }
        if (!this.H.isEndOfStream()) {
            boolean zO0 = o0(positionUs, elapsedRealtimeUs);
            if (zO0) {
                m0(this.H.timeUs);
                this.H = null;
            }
            return zO0;
        }
        if (this.Y == 2) {
            p0();
            c0();
        } else {
            this.H.release();
            this.H = null;
            this.M1 = true;
        }
        return false;
    }

    private boolean W() throws ExoPlaybackException, DecoderException {
        com.google.android.exoplayer2.decoder.c<g, ? extends VideoDecoderOutputBuffer, ? extends DecoderException> cVar = this.A;
        if (cVar == null || this.Y == 2 || this.f90488y1) {
            return false;
        }
        if (this.B == null) {
            g gVarA = cVar.a();
            this.B = gVarA;
            if (gVarA == null) {
                return false;
            }
        }
        if (this.Y == 1) {
            this.B.setFlags(4);
            this.A.d(this.B);
            this.B = null;
            this.Y = 2;
            return false;
        }
        u0 u0VarD = D();
        int iO = O(u0VarD, this.B, 0);
        if (iO == -5) {
            i0(u0VarD);
            return true;
        }
        if (iO != -4) {
            if (iO == -3) {
                return false;
            }
            throw new IllegalStateException();
        }
        if (this.B.isEndOfStream()) {
            this.f90488y1 = true;
            this.A.d(this.B);
            this.B = null;
            return false;
        }
        if (this.f90485x1) {
            this.f90483w.a(this.B.f4385d, this.f90487y);
            this.f90485x1 = false;
        }
        this.B.h();
        g gVar = this.B;
        gVar.f90542i = this.f90487y;
        n0(gVar);
        this.A.d(this.B);
        this.f90482v2++;
        this.Z = true;
        this.V2.f4403c++;
        this.B = null;
        return true;
    }

    private boolean Y() {
        return this.I != -1;
    }

    private static boolean Z(long earlyUs) {
        return earlyUs < -30000;
    }

    private static boolean a0(long earlyUs) {
        return earlyUs < -500000;
    }

    private void c0() throws ExoPlaybackException {
        com.google.android.exoplayer2.drm.x xVarH;
        if (this.A != null) {
            return;
        }
        s0(this.X);
        DrmSession drmSession = this.W;
        if (drmSession != null) {
            xVarH = drmSession.h();
            if (xVarH == null && this.W.a() == null) {
                return;
            }
        } else {
            xVarH = null;
        }
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.A = T(this.f90487y, xVarH);
            t0(this.I);
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            this.f90480v.k(this.A.getName(), jElapsedRealtime2, jElapsedRealtime2 - jElapsedRealtime);
            this.V2.f4401a++;
        } catch (DecoderException e11) {
            com.google.android.exoplayer2.util.s.d("DecoderVideoRenderer", "Video codec error", e11);
            this.f90480v.C(e11);
            throw A(e11, this.f90487y, PlaybackException.ERROR_CODE_DECODER_INIT_FAILED);
        } catch (OutOfMemoryError e12) {
            throw A(e12, this.f90487y, PlaybackException.ERROR_CODE_DECODER_INIT_FAILED);
        }
    }

    private void d0() {
        if (this.f90474i2 > 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.f90480v.n(this.f90474i2, jElapsedRealtime - this.f90472b2);
            this.f90474i2 = 0;
            this.f90472b2 = jElapsedRealtime;
        }
    }

    private void e0() {
        this.f90473i1 = true;
        if (this.f90475p0) {
            return;
        }
        this.f90475p0 = true;
        this.f90480v.A(this.L);
    }

    private void f0(int width, int height) {
        y yVar = this.V1;
        if (yVar != null && yVar.f90599a == width && yVar.f90600b == height) {
            return;
        }
        y yVar2 = new y(width, height);
        this.V1 = yVar2;
        this.f90480v.D(yVar2);
    }

    private void g0() {
        if (this.f90475p0) {
            this.f90480v.A(this.L);
        }
    }

    private void h0() {
        y yVar = this.V1;
        if (yVar != null) {
            this.f90480v.D(yVar);
        }
    }

    private void j0() {
        h0();
        R();
        if (getState() == 2) {
            u0();
        }
    }

    private void k0() {
        S();
        R();
    }

    private void l0() {
        h0();
        g0();
    }

    private boolean o0(long positionUs, long elapsedRealtimeUs) throws ExoPlaybackException, DecoderException {
        if (this.f90476p1 == -9223372036854775807L) {
            this.f90476p1 = positionUs;
        }
        long j11 = this.H.timeUs - positionUs;
        if (!Y()) {
            if (!Z(j11)) {
                return false;
            }
            A0(this.H);
            return true;
        }
        long j12 = this.H.timeUs - this.f90489y2;
        Format formatJ = this.f90483w.j(j12);
        if (formatJ != null) {
            this.f90490z = formatJ;
        }
        long jElapsedRealtime = (SystemClock.elapsedRealtime() * 1000) - this.f90486x2;
        boolean z11 = getState() == 2;
        if ((this.f90473i1 ? !this.f90475p0 : z11 || this.f90471b1) || (z11 && z0(j11, jElapsedRealtime))) {
            q0(this.H, j12, this.f90490z);
            return true;
        }
        if (!z11 || positionUs == this.f90476p1 || (x0(j11, elapsedRealtimeUs) && b0(positionUs))) {
            return false;
        }
        if (y0(j11, elapsedRealtimeUs)) {
            V(this.H);
            return true;
        }
        if (j11 < WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS) {
            q0(this.H, j12, this.f90490z);
            return true;
        }
        return false;
    }

    private void s0(@Nullable DrmSession session) {
        DrmSession.d(this.W, session);
        this.W = session;
    }

    private void u0() {
        this.f90481v1 = this.f90478r > 0 ? SystemClock.elapsedRealtime() + this.f90478r : -9223372036854775807L;
    }

    private void w0(@Nullable DrmSession session) {
        DrmSession.d(this.X, session);
        this.X = session;
    }

    protected void A0(VideoDecoderOutputBuffer outputBuffer) {
        this.V2.f4406f++;
        outputBuffer.release();
    }

    protected void B0(int droppedBufferCount) {
        com.google.android.exoplayer2.decoder.d dVar = this.V2;
        dVar.f4407g += droppedBufferCount;
        this.f90474i2 += droppedBufferCount;
        int i11 = this.f90477p2 + droppedBufferCount;
        this.f90477p2 = i11;
        dVar.f4408h = Math.max(i11, dVar.f4408h);
        int i12 = this.f90479s;
        if (i12 <= 0 || this.f90474i2 < i12) {
            return;
        }
        d0();
    }

    @Override // com.google.android.exoplayer2.g
    protected void H() {
        this.f90487y = null;
        S();
        R();
        try {
            w0(null);
            p0();
        } finally {
            this.f90480v.m(this.V2);
        }
    }

    @Override // com.google.android.exoplayer2.g
    protected void I(boolean joining, boolean mayRenderStartOfStream) throws ExoPlaybackException {
        com.google.android.exoplayer2.decoder.d dVar = new com.google.android.exoplayer2.decoder.d();
        this.V2 = dVar;
        this.f90480v.o(dVar);
        this.f90471b1 = mayRenderStartOfStream;
        this.f90473i1 = false;
    }

    @Override // com.google.android.exoplayer2.g
    protected void J(long positionUs, boolean joining) throws ExoPlaybackException {
        this.f90488y1 = false;
        this.M1 = false;
        R();
        this.f90476p1 = -9223372036854775807L;
        this.f90477p2 = 0;
        if (this.A != null) {
            X();
        }
        if (joining) {
            u0();
        } else {
            this.f90481v1 = -9223372036854775807L;
        }
        this.f90483w.c();
    }

    @Override // com.google.android.exoplayer2.g
    protected void L() {
        this.f90474i2 = 0;
        this.f90472b2 = SystemClock.elapsedRealtime();
        this.f90486x2 = SystemClock.elapsedRealtime() * 1000;
    }

    @Override // com.google.android.exoplayer2.g
    protected void M() {
        this.f90481v1 = -9223372036854775807L;
        d0();
    }

    @Override // com.google.android.exoplayer2.g
    protected void N(Format[] formats, long startPositionUs, long offsetUs) throws ExoPlaybackException {
        this.f90489y2 = offsetUs;
        super.N(formats, startPositionUs, offsetUs);
    }

    protected com.google.android.exoplayer2.decoder.e Q(String decoderName, Format oldFormat, Format newFormat) {
        return new com.google.android.exoplayer2.decoder.e(decoderName, oldFormat, newFormat, 0, 1);
    }

    protected abstract com.google.android.exoplayer2.decoder.c<g, ? extends VideoDecoderOutputBuffer, ? extends DecoderException> T(Format format, @Nullable com.google.android.exoplayer2.drm.x mediaCrypto) throws DecoderException;

    protected void V(VideoDecoderOutputBuffer outputBuffer) {
        B0(1);
        outputBuffer.release();
    }

    @CallSuper
    protected void X() throws ExoPlaybackException {
        this.f90482v2 = 0;
        if (this.Y != 0) {
            p0();
            c0();
            return;
        }
        this.B = null;
        VideoDecoderOutputBuffer videoDecoderOutputBuffer = this.H;
        if (videoDecoderOutputBuffer != null) {
            videoDecoderOutputBuffer.release();
            this.H = null;
        }
        this.A.flush();
        this.Z = false;
    }

    protected boolean b0(long positionUs) throws ExoPlaybackException {
        int iP = P(positionUs);
        if (iP == 0) {
            return false;
        }
        this.V2.f4409i++;
        B0(this.f90482v2 + iP);
        X();
        return true;
    }

    @Override // com.google.android.exoplayer2.m1
    public boolean c() {
        return this.M1;
    }

    @CallSuper
    protected void i0(u0 formatHolder) throws ExoPlaybackException {
        this.f90485x1 = true;
        Format format = (Format) com.google.android.exoplayer2.util.a.e(formatHolder.f5972b);
        w0(formatHolder.f5971a);
        Format format2 = this.f90487y;
        this.f90487y = format;
        com.google.android.exoplayer2.decoder.c<g, ? extends VideoDecoderOutputBuffer, ? extends DecoderException> cVar = this.A;
        if (cVar == null) {
            c0();
            this.f90480v.p(this.f90487y, null);
            return;
        }
        com.google.android.exoplayer2.decoder.e eVar = this.X != this.W ? new com.google.android.exoplayer2.decoder.e(cVar.getName(), format2, format, 0, 128) : Q(cVar.getName(), format2, format);
        if (eVar.f4415d == 0) {
            if (this.Z) {
                this.Y = 1;
            } else {
                p0();
                c0();
            }
        }
        this.f90480v.p(this.f90487y, eVar);
    }

    @Override // com.google.android.exoplayer2.m1
    public boolean isReady() {
        if (this.f90487y != null && ((G() || this.H != null) && (this.f90475p0 || !Y()))) {
            this.f90481v1 = -9223372036854775807L;
            return true;
        }
        if (this.f90481v1 == -9223372036854775807L) {
            return false;
        }
        if (SystemClock.elapsedRealtime() < this.f90481v1) {
            return true;
        }
        this.f90481v1 = -9223372036854775807L;
        return false;
    }

    @Override // com.google.android.exoplayer2.g, com.google.android.exoplayer2.j1.b
    public void j(int messageType, @Nullable Object message) throws ExoPlaybackException {
        if (messageType == 1) {
            v0(message);
        } else if (messageType == 6) {
            this.Q = (i) message;
        } else {
            super.j(messageType, message);
        }
    }

    @Override // com.google.android.exoplayer2.m1
    public void m(long positionUs, long elapsedRealtimeUs) throws ExoPlaybackException {
        if (this.M1) {
            return;
        }
        if (this.f90487y == null) {
            u0 u0VarD = D();
            this.f90484x.clear();
            int iO = O(u0VarD, this.f90484x, 2);
            if (iO != -5) {
                if (iO == -4) {
                    com.google.android.exoplayer2.util.a.g(this.f90484x.isEndOfStream());
                    this.f90488y1 = true;
                    this.M1 = true;
                    return;
                }
                return;
            }
            i0(u0VarD);
        }
        c0();
        if (this.A != null) {
            try {
                p0.a("drainAndFeed");
                while (U(positionUs, elapsedRealtimeUs)) {
                }
                while (W()) {
                }
                p0.c();
                this.V2.c();
            } catch (DecoderException e11) {
                com.google.android.exoplayer2.util.s.d("DecoderVideoRenderer", "Video codec error", e11);
                this.f90480v.C(e11);
                throw A(e11, this.f90487y, PlaybackException.ERROR_CODE_DECODING_FAILED);
            }
        }
    }

    @CallSuper
    protected void m0(long presentationTimeUs) {
        this.f90482v2--;
    }

    @CallSuper
    protected void p0() {
        this.B = null;
        this.H = null;
        this.Y = 0;
        this.Z = false;
        this.f90482v2 = 0;
        com.google.android.exoplayer2.decoder.c<g, ? extends VideoDecoderOutputBuffer, ? extends DecoderException> cVar = this.A;
        if (cVar != null) {
            this.V2.f4402b++;
            cVar.release();
            this.f90480v.l(this.A.getName());
            this.A = null;
        }
        s0(null);
    }

    protected void q0(VideoDecoderOutputBuffer outputBuffer, long presentationTimeUs, Format outputFormat) throws DecoderException {
        i iVar = this.Q;
        if (iVar != null) {
            iVar.a(presentationTimeUs, System.nanoTime(), outputFormat, null);
        }
        this.f90486x2 = com.google.android.exoplayer2.i.d(SystemClock.elapsedRealtime() * 1000);
        int i11 = outputBuffer.mode;
        boolean z11 = i11 == 1 && this.M != null;
        boolean z12 = i11 == 0 && this.P != null;
        if (!z12 && !z11) {
            V(outputBuffer);
            return;
        }
        f0(outputBuffer.width, outputBuffer.height);
        if (z12) {
            this.P.setOutputBuffer(outputBuffer);
        } else {
            r0(outputBuffer, this.M);
        }
        this.f90477p2 = 0;
        this.V2.f4405e++;
        e0();
    }

    protected abstract void r0(VideoDecoderOutputBuffer outputBuffer, Surface surface) throws DecoderException;

    protected abstract void t0(int outputMode);

    protected final void v0(@Nullable Object output) {
        if (output instanceof Surface) {
            this.M = (Surface) output;
            this.P = null;
            this.I = 1;
        } else if (output instanceof h) {
            this.M = null;
            this.P = (h) output;
            this.I = 0;
        } else {
            this.M = null;
            this.P = null;
            this.I = -1;
            output = null;
        }
        if (this.L == output) {
            if (output != null) {
                l0();
                return;
            }
            return;
        }
        this.L = output;
        if (output == null) {
            k0();
            return;
        }
        if (this.A != null) {
            t0(this.I);
        }
        j0();
    }

    protected boolean x0(long earlyUs, long elapsedRealtimeUs) {
        return a0(earlyUs);
    }

    protected boolean y0(long earlyUs, long elapsedRealtimeUs) {
        return Z(earlyUs);
    }

    protected boolean z0(long earlyUs, long elapsedSinceLastRenderUs) {
        return Z(earlyUs) && elapsedSinceLastRenderUs > 100000;
    }

    protected void n0(g buffer) {
    }
}
