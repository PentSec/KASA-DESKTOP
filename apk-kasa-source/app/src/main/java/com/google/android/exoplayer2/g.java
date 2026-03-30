package com.google.android.exoplayer2;

import androidx.annotation.Nullable;
import androidx.core.location.LocationRequestCompat;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import java.io.IOException;

/* JADX INFO: compiled from: BaseRenderer.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class g implements m1, n1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f4636a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private o1 f4638c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f4639d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f4640e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private d3.s f4641f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private Format[] f4642g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f4643i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f4644k;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f4646p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f4647q;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final u0 f4637b = new u0();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f4645o = Long.MIN_VALUE;

    public g(int trackType) {
        this.f4636a = trackType;
    }

    protected final ExoPlaybackException A(Throwable cause, @Nullable Format format, int errorCode) {
        return B(cause, format, false, errorCode);
    }

    protected final ExoPlaybackException B(Throwable cause, @Nullable Format format, boolean isRecoverable, int errorCode) {
        int iQ;
        if (format == null || this.f4647q) {
            iQ = 4;
        } else {
            this.f4647q = true;
            try {
                iQ = n1.q(a(format));
            } catch (ExoPlaybackException unused) {
                iQ = 4;
            } finally {
                this.f4647q = false;
            }
        }
        return ExoPlaybackException.createForRenderer(cause, getName(), E(), format, iQ, isRecoverable, errorCode);
    }

    protected final o1 C() {
        return (o1) com.google.android.exoplayer2.util.a.e(this.f4638c);
    }

    protected final u0 D() {
        this.f4637b.a();
        return this.f4637b;
    }

    protected final int E() {
        return this.f4639d;
    }

    protected final Format[] F() {
        return (Format[]) com.google.android.exoplayer2.util.a.e(this.f4642g);
    }

    protected final boolean G() {
        return h() ? this.f4646p : ((d3.s) com.google.android.exoplayer2.util.a.e(this.f4641f)).isReady();
    }

    protected abstract void H();

    protected abstract void J(long positionUs, boolean joining) throws ExoPlaybackException;

    protected final int O(u0 formatHolder, DecoderInputBuffer buffer, int readFlags) {
        int iA = ((d3.s) com.google.android.exoplayer2.util.a.e(this.f4641f)).a(formatHolder, buffer, readFlags);
        if (iA == -4) {
            if (buffer.isEndOfStream()) {
                this.f4645o = Long.MIN_VALUE;
                return this.f4646p ? -4 : -3;
            }
            long j11 = buffer.f4385d + this.f4643i;
            buffer.f4385d = j11;
            this.f4645o = Math.max(this.f4645o, j11);
        } else if (iA == -5) {
            Format format = (Format) com.google.android.exoplayer2.util.a.e(formatHolder.f5972b);
            if (format.f4042w != LocationRequestCompat.PASSIVE_INTERVAL) {
                formatHolder.f5972b = format.a().i0(format.f4042w + this.f4643i).E();
            }
        }
        return iA;
    }

    protected int P(long positionUs) {
        return ((d3.s) com.google.android.exoplayer2.util.a.e(this.f4641f)).c(positionUs - this.f4643i);
    }

    @Override // com.google.android.exoplayer2.m1
    public final void b() {
        com.google.android.exoplayer2.util.a.g(this.f4640e == 1);
        this.f4637b.a();
        this.f4640e = 0;
        this.f4641f = null;
        this.f4642g = null;
        this.f4646p = false;
        H();
    }

    @Override // com.google.android.exoplayer2.m1, com.google.android.exoplayer2.n1
    public final int f() {
        return this.f4636a;
    }

    @Override // com.google.android.exoplayer2.m1
    public final int getState() {
        return this.f4640e;
    }

    @Override // com.google.android.exoplayer2.m1
    @Nullable
    public final d3.s getStream() {
        return this.f4641f;
    }

    @Override // com.google.android.exoplayer2.m1
    public final boolean h() {
        return this.f4645o == Long.MIN_VALUE;
    }

    @Override // com.google.android.exoplayer2.m1
    public final boolean k() {
        return this.f4646p;
    }

    @Override // com.google.android.exoplayer2.m1
    public final long n() {
        return this.f4645o;
    }

    @Override // com.google.android.exoplayer2.m1
    public final void o(long positionUs) throws ExoPlaybackException {
        this.f4646p = false;
        this.f4644k = positionUs;
        this.f4645o = positionUs;
        J(positionUs, false);
    }

    @Override // com.google.android.exoplayer2.m1
    @Nullable
    public com.google.android.exoplayer2.util.u p() {
        return null;
    }

    @Override // com.google.android.exoplayer2.m1
    public final void r(Format[] formats, d3.s stream, long startPositionUs, long offsetUs) throws ExoPlaybackException {
        com.google.android.exoplayer2.util.a.g(!this.f4646p);
        this.f4641f = stream;
        if (this.f4645o == Long.MIN_VALUE) {
            this.f4645o = startPositionUs;
        }
        this.f4642g = formats;
        this.f4643i = offsetUs;
        N(formats, startPositionUs, offsetUs);
    }

    @Override // com.google.android.exoplayer2.m1
    public final void reset() {
        com.google.android.exoplayer2.util.a.g(this.f4640e == 0);
        this.f4637b.a();
        K();
    }

    @Override // com.google.android.exoplayer2.m1
    public final void s() {
        this.f4646p = true;
    }

    @Override // com.google.android.exoplayer2.m1
    public final void setIndex(int index) {
        this.f4639d = index;
    }

    @Override // com.google.android.exoplayer2.m1
    public final void start() throws ExoPlaybackException {
        com.google.android.exoplayer2.util.a.g(this.f4640e == 1);
        this.f4640e = 2;
        L();
    }

    @Override // com.google.android.exoplayer2.m1
    public final void stop() {
        com.google.android.exoplayer2.util.a.g(this.f4640e == 2);
        this.f4640e = 1;
        M();
    }

    @Override // com.google.android.exoplayer2.m1
    public final void v() throws IOException {
        ((d3.s) com.google.android.exoplayer2.util.a.e(this.f4641f)).b();
    }

    @Override // com.google.android.exoplayer2.m1
    public final void w(o1 configuration, Format[] formats, d3.s stream, long positionUs, boolean joining, boolean mayRenderStartOfStream, long startPositionUs, long offsetUs) throws ExoPlaybackException {
        com.google.android.exoplayer2.util.a.g(this.f4640e == 0);
        this.f4638c = configuration;
        this.f4640e = 1;
        this.f4644k = positionUs;
        I(joining, mayRenderStartOfStream);
        r(formats, stream, startPositionUs, offsetUs);
        J(positionUs, joining);
    }

    @Override // com.google.android.exoplayer2.n1
    public int z() throws ExoPlaybackException {
        return 0;
    }

    protected void K() {
    }

    protected void L() throws ExoPlaybackException {
    }

    protected void M() {
    }

    @Override // com.google.android.exoplayer2.m1
    public final n1 x() {
        return this;
    }

    protected void I(boolean joining, boolean mayRenderStartOfStream) throws ExoPlaybackException {
    }

    @Override // com.google.android.exoplayer2.j1.b
    public void j(int messageType, @Nullable Object message) throws ExoPlaybackException {
    }

    protected void N(Format[] formats, long startPositionUs, long offsetUs) throws ExoPlaybackException {
    }
}
