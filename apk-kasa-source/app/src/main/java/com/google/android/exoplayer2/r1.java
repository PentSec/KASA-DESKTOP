package com.google.android.exoplayer2;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.media.AudioTrack;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.b;
import com.google.android.exoplayer2.e;
import com.google.android.exoplayer2.i1;
import com.google.android.exoplayer2.j1;
import com.google.android.exoplayer2.l;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.q;
import com.google.android.exoplayer2.s1;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.google.android.exoplayer2.util.PriorityTaskManager;
import com.google.android.exoplayer2.video.spherical.SphericalGLSurfaceView;
import io.netty.handler.traffic.AbstractTrafficShapingHandler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: SimpleExoPlayer.java */
/* JADX INFO: loaded from: classes.dex */
public class r1 extends f implements q, q.c, q.b {
    private boolean A;

    @Nullable
    private TextureView B;
    private int C;
    private int D;
    private int E;

    @Nullable
    private com.google.android.exoplayer2.decoder.d F;

    @Nullable
    private com.google.android.exoplayer2.decoder.d G;
    private int H;
    private com.google.android.exoplayer2.audio.e I;
    private float J;
    private boolean K;
    private List<h3.a> L;
    private boolean M;
    private boolean N;

    @Nullable
    private PriorityTaskManager O;
    private boolean P;
    private boolean Q;
    private j2.a R;
    private u3.y S;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final m1[] f5112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.f f5113c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Context f5114d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p0 f5115e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c f5116f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final d f5117g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final CopyOnWriteArraySet<u3.m> f5118h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final CopyOnWriteArraySet<com.google.android.exoplayer2.audio.h> f5119i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final CopyOnWriteArraySet<h3.j> f5120j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final CopyOnWriteArraySet<v2.d> f5121k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final CopyOnWriteArraySet<j2.b> f5122l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final h2.h1 f5123m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final com.google.android.exoplayer2.b f5124n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final e f5125o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final s1 f5126p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final v1 f5127q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final w1 f5128r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final long f5129s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @Nullable
    private Format f5130t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @Nullable
    private Format f5131u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private AudioTrack f5132v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private Object f5133w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private Surface f5134x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    private SurfaceHolder f5135y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    private SphericalGLSurfaceView f5136z;

    /* JADX INFO: compiled from: SimpleExoPlayer.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f5137a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final p1 f5138b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private com.google.android.exoplayer2.util.c f5139c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f5140d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private r3.h f5141e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private d3.q f5142f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private w0 f5143g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private s3.d f5144h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private h2.h1 f5145i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private Looper f5146j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @Nullable
        private PriorityTaskManager f5147k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private com.google.android.exoplayer2.audio.e f5148l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private boolean f5149m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f5150n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private boolean f5151o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private boolean f5152p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f5153q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private boolean f5154r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private q1 f5155s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private long f5156t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private long f5157u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private v0 f5158v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private long f5159w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private long f5160x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private boolean f5161y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private boolean f5162z;

        public b(Context context, p1 renderersFactory) {
            this(context, renderersFactory, new k2.f());
        }

        public r1 z() {
            com.google.android.exoplayer2.util.a.g(!this.f5162z);
            this.f5162z = true;
            return new r1(this);
        }

        public b(Context context, p1 renderersFactory, k2.m extractorsFactory) {
            this(context, renderersFactory, new DefaultTrackSelector(context), new com.google.android.exoplayer2.source.e(context, extractorsFactory), new m(), s3.l.m(context), new h2.h1(com.google.android.exoplayer2.util.c.f6583a));
        }

        public b(Context context, p1 renderersFactory, r3.h trackSelector, d3.q mediaSourceFactory, w0 loadControl, s3.d bandwidthMeter, h2.h1 analyticsCollector) {
            this.f5137a = context;
            this.f5138b = renderersFactory;
            this.f5141e = trackSelector;
            this.f5142f = mediaSourceFactory;
            this.f5143g = loadControl;
            this.f5144h = bandwidthMeter;
            this.f5145i = analyticsCollector;
            this.f5146j = com.google.android.exoplayer2.util.s0.M();
            this.f5148l = com.google.android.exoplayer2.audio.e.f4168f;
            this.f5150n = 0;
            this.f5153q = 1;
            this.f5154r = true;
            this.f5155s = q1.f5106g;
            this.f5156t = 5000L;
            this.f5157u = AbstractTrafficShapingHandler.DEFAULT_MAX_TIME;
            this.f5158v = new l.b().a();
            this.f5139c = com.google.android.exoplayer2.util.c.f6583a;
            this.f5159w = 500L;
            this.f5160x = 2000L;
        }
    }

    /* JADX INFO: compiled from: SimpleExoPlayer.java */
    private static final class d implements u3.i, v3.a, j1.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        private u3.i f5164a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private v3.a f5165b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        private u3.i f5166c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        private v3.a f5167d;

        private d() {
        }

        @Override // u3.i
        public void a(long presentationTimeUs, long releaseTimeNs, Format format, @Nullable MediaFormat mediaFormat) {
            u3.i iVar = this.f5166c;
            if (iVar != null) {
                iVar.a(presentationTimeUs, releaseTimeNs, format, mediaFormat);
            }
            u3.i iVar2 = this.f5164a;
            if (iVar2 != null) {
                iVar2.a(presentationTimeUs, releaseTimeNs, format, mediaFormat);
            }
        }

        @Override // v3.a
        public void d(long timeUs, float[] rotation) {
            v3.a aVar = this.f5167d;
            if (aVar != null) {
                aVar.d(timeUs, rotation);
            }
            v3.a aVar2 = this.f5165b;
            if (aVar2 != null) {
                aVar2.d(timeUs, rotation);
            }
        }

        @Override // v3.a
        public void e() {
            v3.a aVar = this.f5167d;
            if (aVar != null) {
                aVar.e();
            }
            v3.a aVar2 = this.f5165b;
            if (aVar2 != null) {
                aVar2.e();
            }
        }

        @Override // com.google.android.exoplayer2.j1.b
        public void j(int messageType, @Nullable Object message) {
            if (messageType == 6) {
                this.f5164a = (u3.i) message;
                return;
            }
            if (messageType == 7) {
                this.f5165b = (v3.a) message;
                return;
            }
            if (messageType != 10000) {
                return;
            }
            SphericalGLSurfaceView sphericalGLSurfaceView = (SphericalGLSurfaceView) message;
            if (sphericalGLSurfaceView == null) {
                this.f5166c = null;
                this.f5167d = null;
            } else {
                this.f5166c = sphericalGLSurfaceView.getVideoFrameMetadataListener();
                this.f5167d = sphericalGLSurfaceView.getCameraMotionListener();
            }
        }
    }

    protected r1(b builder) throws Throwable {
        r1 r1Var;
        c cVar;
        d dVar;
        Handler handler;
        p0 p0Var;
        com.google.android.exoplayer2.util.f fVar = new com.google.android.exoplayer2.util.f();
        this.f5113c = fVar;
        try {
            Context applicationContext = builder.f5137a.getApplicationContext();
            this.f5114d = applicationContext;
            h2.h1 h1Var = builder.f5145i;
            this.f5123m = h1Var;
            this.O = builder.f5147k;
            this.I = builder.f5148l;
            this.C = builder.f5153q;
            this.K = builder.f5152p;
            this.f5129s = builder.f5160x;
            cVar = new c();
            this.f5116f = cVar;
            dVar = new d();
            this.f5117g = dVar;
            this.f5118h = new CopyOnWriteArraySet<>();
            this.f5119i = new CopyOnWriteArraySet<>();
            this.f5120j = new CopyOnWriteArraySet<>();
            this.f5121k = new CopyOnWriteArraySet<>();
            this.f5122l = new CopyOnWriteArraySet<>();
            handler = new Handler(builder.f5146j);
            m1[] m1VarArrA = builder.f5138b.a(handler, cVar, cVar, cVar, cVar);
            this.f5112b = m1VarArrA;
            this.J = 1.0f;
            if (com.google.android.exoplayer2.util.s0.f6669a < 21) {
                this.H = j1(0);
            } else {
                this.H = i.a(applicationContext);
            }
            this.L = Collections.emptyList();
            this.M = true;
            try {
                p0Var = new p0(m1VarArrA, builder.f5141e, builder.f5142f, builder.f5143g, builder.f5144h, h1Var, builder.f5154r, builder.f5155s, builder.f5156t, builder.f5157u, builder.f5158v, builder.f5159w, builder.f5161y, builder.f5139c, builder.f5146j, this, new i1.b.a().c(20, 21, 22, 23, 24, 25, 26, 27).e());
                r1Var = this;
            } catch (Throwable th2) {
                th = th2;
                r1Var = this;
            }
        } catch (Throwable th3) {
            th = th3;
            r1Var = this;
        }
        try {
            r1Var.f5115e = p0Var;
            p0Var.Q0(cVar);
            p0Var.P0(cVar);
            if (builder.f5140d > 0) {
                p0Var.X0(builder.f5140d);
            }
            com.google.android.exoplayer2.b bVar = new com.google.android.exoplayer2.b(builder.f5137a, handler, cVar);
            r1Var.f5124n = bVar;
            bVar.b(builder.f5151o);
            e eVar = new e(builder.f5137a, handler, cVar);
            r1Var.f5125o = eVar;
            eVar.m(builder.f5149m ? r1Var.I : null);
            s1 s1Var = new s1(builder.f5137a, handler, cVar);
            r1Var.f5126p = s1Var;
            s1Var.h(com.google.android.exoplayer2.util.s0.Z(r1Var.I.f4172c));
            v1 v1Var = new v1(builder.f5137a);
            r1Var.f5127q = v1Var;
            v1Var.a(builder.f5150n != 0);
            w1 w1Var = new w1(builder.f5137a);
            r1Var.f5128r = w1Var;
            w1Var.a(builder.f5150n == 2);
            r1Var.R = e1(s1Var);
            r1Var.S = u3.y.f90597e;
            r1Var.t1(1, 102, Integer.valueOf(r1Var.H));
            r1Var.t1(2, 102, Integer.valueOf(r1Var.H));
            r1Var.t1(1, 3, r1Var.I);
            r1Var.t1(2, 4, Integer.valueOf(r1Var.C));
            r1Var.t1(1, 101, Boolean.valueOf(r1Var.K));
            r1Var.t1(2, 6, dVar);
            r1Var.t1(6, 7, dVar);
            fVar.e();
        } catch (Throwable th4) {
            th = th4;
            r1Var.f5113c.e();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C1(boolean playWhenReady, int playerCommand, int playWhenReadyChangeReason) {
        int i11 = 0;
        boolean z11 = playWhenReady && playerCommand != -1;
        if (z11 && playerCommand != 1) {
            i11 = 1;
        }
        this.f5115e.O1(z11, i11, playWhenReadyChangeReason);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D1() {
        int playbackState = getPlaybackState();
        if (playbackState != 1) {
            if (playbackState == 2 || playbackState == 3) {
                this.f5127q.b(v() && !f1());
                this.f5128r.b(v());
                return;
            } else if (playbackState != 4) {
                throw new IllegalStateException();
            }
        }
        this.f5127q.b(false);
        this.f5128r.b(false);
    }

    private void E1() {
        this.f5113c.b();
        if (Thread.currentThread() != M().getThread()) {
            String strB = com.google.android.exoplayer2.util.s0.B("Player is accessed on the wrong thread.\nCurrent thread: '%s'\nExpected thread: '%s'\nSee https://exoplayer.dev/issues/player-accessed-on-wrong-thread", Thread.currentThread().getName(), M().getThread().getName());
            if (this.M) {
                throw new IllegalStateException(strB);
            }
            com.google.android.exoplayer2.util.s.i("SimpleExoPlayer", strB, this.N ? null : new IllegalStateException());
            this.N = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static j2.a e1(s1 streamVolumeManager) {
        return new j2.a(0, streamVolumeManager.d(), streamVolumeManager.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int h1(boolean playWhenReady, int playerCommand) {
        return (!playWhenReady || playerCommand == 1) ? 1 : 2;
    }

    private int j1(int audioSessionId) {
        AudioTrack audioTrack = this.f5132v;
        if (audioTrack != null && audioTrack.getAudioSessionId() != audioSessionId) {
            this.f5132v.release();
            this.f5132v = null;
        }
        if (this.f5132v == null) {
            this.f5132v = new AudioTrack(3, 4000, 4, 2, 2, 0, audioSessionId);
        }
        return this.f5132v.getAudioSessionId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k1(int width, int height) {
        if (width == this.D && height == this.E) {
            return;
        }
        this.D = width;
        this.E = height;
        this.f5123m.u(width, height);
        Iterator<u3.m> it = this.f5118h.iterator();
        while (it.hasNext()) {
            it.next().u(width, height);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l1() {
        this.f5123m.a(this.K);
        Iterator<com.google.android.exoplayer2.audio.h> it = this.f5119i.iterator();
        while (it.hasNext()) {
            it.next().a(this.K);
        }
    }

    private void s1() {
        if (this.f5136z != null) {
            this.f5115e.U0(this.f5117g).n(10000).m(null).l();
            this.f5136z.i(this.f5116f);
            this.f5136z = null;
        }
        TextureView textureView = this.B;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != this.f5116f) {
                com.google.android.exoplayer2.util.s.h("SimpleExoPlayer", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.B.setSurfaceTextureListener(null);
            }
            this.B = null;
        }
        SurfaceHolder surfaceHolder = this.f5135y;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(this.f5116f);
            this.f5135y = null;
        }
    }

    private void t1(int trackType, int messageType, @Nullable Object payload) {
        for (m1 m1Var : this.f5112b) {
            if (m1Var.f() == trackType) {
                this.f5115e.U0(m1Var).n(messageType).m(payload).l();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u1() {
        t1(1, 2, Float.valueOf(this.J * this.f5125o.g()));
    }

    private void w1(SurfaceHolder nonVideoOutputSurfaceHolder) {
        this.A = false;
        this.f5135y = nonVideoOutputSurfaceHolder;
        nonVideoOutputSurfaceHolder.addCallback(this.f5116f);
        Surface surface = this.f5135y.getSurface();
        if (surface == null || !surface.isValid()) {
            k1(0, 0);
        } else {
            Rect surfaceFrame = this.f5135y.getSurfaceFrame();
            k1(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y1(SurfaceTexture surfaceTexture) {
        Surface surface = new Surface(surfaceTexture);
        z1(surface);
        this.f5134x = surface;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z1(@Nullable Object videoOutput) {
        boolean z11;
        ArrayList arrayList = new ArrayList();
        m1[] m1VarArr = this.f5112b;
        int length = m1VarArr.length;
        int i11 = 0;
        while (true) {
            z11 = true;
            if (i11 >= length) {
                break;
            }
            m1 m1Var = m1VarArr[i11];
            if (m1Var.f() == 2) {
                arrayList.add(this.f5115e.U0(m1Var).n(1).m(videoOutput).l());
            }
            i11++;
        }
        Object obj = this.f5133w;
        if (obj == null || obj == videoOutput) {
            z11 = false;
        } else {
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((j1) it.next()).a(this.f5129s);
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (TimeoutException unused2) {
            }
            z11 = false;
            Object obj2 = this.f5133w;
            Surface surface = this.f5134x;
            if (obj2 == surface) {
                surface.release();
                this.f5134x = null;
            }
        }
        this.f5133w = videoOutput;
        if (z11) {
            this.f5115e.Q1(false, ExoPlaybackException.createForUnexpected(new ExoTimeoutException(3), 1003));
        }
    }

    @Override // com.google.android.exoplayer2.i1
    public int A() {
        E1();
        return this.f5115e.A();
    }

    public void A1(@Nullable SurfaceHolder surfaceHolder) {
        E1();
        if (surfaceHolder == null) {
            c1();
            return;
        }
        s1();
        this.A = true;
        this.f5135y = surfaceHolder;
        surfaceHolder.addCallback(this.f5116f);
        Surface surface = surfaceHolder.getSurface();
        if (surface == null || !surface.isValid()) {
            z1(null);
            k1(0, 0);
        } else {
            z1(surface);
            Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
            k1(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    @Override // com.google.android.exoplayer2.q.b
    @Deprecated
    public void B(h3.j listener) {
        this.f5120j.remove(listener);
    }

    public void B1(float audioVolume) {
        E1();
        float fP = com.google.android.exoplayer2.util.s0.p(audioVolume, 0.0f, 1.0f);
        if (this.J == fP) {
            return;
        }
        this.J = fP;
        u1();
        this.f5123m.w(fP);
        Iterator<com.google.android.exoplayer2.audio.h> it = this.f5119i.iterator();
        while (it.hasNext()) {
            it.next().w(fP);
        }
    }

    @Override // com.google.android.exoplayer2.i1
    public long C() {
        E1();
        return this.f5115e.C();
    }

    @Override // com.google.android.exoplayer2.i1
    public long D() {
        E1();
        return this.f5115e.D();
    }

    @Override // com.google.android.exoplayer2.i1
    public int G() {
        E1();
        return this.f5115e.G();
    }

    @Override // com.google.android.exoplayer2.i1
    public void I(boolean playWhenReady) {
        E1();
        int iP = this.f5125o.p(playWhenReady, getPlaybackState());
        C1(playWhenReady, iP, h1(playWhenReady, iP));
    }

    @Override // com.google.android.exoplayer2.i1
    public List<h3.a> J() {
        E1();
        return this.L;
    }

    @Override // com.google.android.exoplayer2.i1
    public int K() {
        E1();
        return this.f5115e.K();
    }

    @Override // com.google.android.exoplayer2.i1
    public u1 L() {
        E1();
        return this.f5115e.L();
    }

    @Override // com.google.android.exoplayer2.i1
    public Looper M() {
        return this.f5115e.M();
    }

    @Override // com.google.android.exoplayer2.i1
    public r3.g O() {
        E1();
        return this.f5115e.O();
    }

    @Override // com.google.android.exoplayer2.q
    public int P(int index) {
        E1();
        return this.f5115e.P(index);
    }

    @Override // com.google.android.exoplayer2.i1
    public void Q(int windowIndex, long positionMs) {
        E1();
        this.f5123m.J2();
        this.f5115e.Q(windowIndex, positionMs);
    }

    @Override // com.google.android.exoplayer2.i1
    public i1.b R() {
        E1();
        return this.f5115e.R();
    }

    @Override // com.google.android.exoplayer2.i1
    public u3.y T() {
        return this.S;
    }

    @Override // com.google.android.exoplayer2.i1
    public long U() {
        E1();
        return this.f5115e.U();
    }

    @Override // com.google.android.exoplayer2.i1
    public void V(i1.e listener) {
        com.google.android.exoplayer2.util.a.e(listener);
        Y0(listener);
        x(listener);
        t(listener);
        b1(listener);
        Z0(listener);
        a1(listener);
    }

    @Override // com.google.android.exoplayer2.i1
    public long X() {
        E1();
        return this.f5115e.X();
    }

    public void X0(h2.i1 listener) {
        com.google.android.exoplayer2.util.a.e(listener);
        this.f5123m.u1(listener);
    }

    @Deprecated
    public void Y0(com.google.android.exoplayer2.audio.h listener) {
        com.google.android.exoplayer2.util.a.e(listener);
        this.f5119i.add(listener);
    }

    @Override // com.google.android.exoplayer2.i1
    public boolean Z() {
        E1();
        return this.f5115e.Z();
    }

    @Deprecated
    public void Z0(j2.b listener) {
        com.google.android.exoplayer2.util.a.e(listener);
        this.f5122l.add(listener);
    }

    @Deprecated
    public void a1(i1.c listener) {
        com.google.android.exoplayer2.util.a.e(listener);
        this.f5115e.Q0(listener);
    }

    @Override // com.google.android.exoplayer2.i1
    public void b(@Nullable SurfaceView surfaceView) {
        E1();
        if (surfaceView instanceof u3.h) {
            s1();
            z1(surfaceView);
            w1(surfaceView.getHolder());
        } else {
            if (!(surfaceView instanceof SphericalGLSurfaceView)) {
                A1(surfaceView == null ? null : surfaceView.getHolder());
                return;
            }
            s1();
            this.f5136z = (SphericalGLSurfaceView) surfaceView;
            this.f5115e.U0(this.f5117g).n(10000).m(this.f5136z).l();
            this.f5136z.d(this.f5116f);
            z1(this.f5136z.getVideoSurface());
            w1(surfaceView.getHolder());
        }
    }

    @Override // com.google.android.exoplayer2.i1
    public y0 b0() {
        return this.f5115e.b0();
    }

    @Deprecated
    public void b1(v2.d output) {
        com.google.android.exoplayer2.util.a.e(output);
        this.f5121k.add(output);
    }

    @Override // com.google.android.exoplayer2.i1
    public void c(@Nullable TextureView textureView) {
        E1();
        if (textureView == null || textureView != this.B) {
            return;
        }
        c1();
    }

    @Override // com.google.android.exoplayer2.i1
    public long c0() {
        E1();
        return this.f5115e.c0();
    }

    public void c1() {
        E1();
        s1();
        z1(null);
        k1(0, 0);
    }

    @Override // com.google.android.exoplayer2.i1
    public void d(h1 playbackParameters) {
        E1();
        this.f5115e.d(playbackParameters);
    }

    public void d1(@Nullable SurfaceHolder surfaceHolder) {
        E1();
        if (surfaceHolder == null || surfaceHolder != this.f5135y) {
            return;
        }
        c1();
    }

    @Override // com.google.android.exoplayer2.i1
    public h1 e() {
        E1();
        return this.f5115e.e();
    }

    @Override // com.google.android.exoplayer2.i1
    public void f(@Nullable TextureView textureView) {
        E1();
        if (textureView == null) {
            c1();
            return;
        }
        s1();
        this.B = textureView;
        if (textureView.getSurfaceTextureListener() != null) {
            com.google.android.exoplayer2.util.s.h("SimpleExoPlayer", "Replacing existing SurfaceTextureListener.");
        }
        textureView.setSurfaceTextureListener(this.f5116f);
        SurfaceTexture surfaceTexture = textureView.isAvailable() ? textureView.getSurfaceTexture() : null;
        if (surfaceTexture == null) {
            z1(null);
            k1(0, 0);
        } else {
            y1(surfaceTexture);
            k1(textureView.getWidth(), textureView.getHeight());
        }
    }

    public boolean f1() {
        E1();
        return this.f5115e.W0();
    }

    @Override // com.google.android.exoplayer2.i1
    public void g(@Nullable SurfaceView surfaceView) {
        E1();
        d1(surfaceView == null ? null : surfaceView.getHolder());
    }

    @Nullable
    public Format g1() {
        return this.f5131u;
    }

    @Override // com.google.android.exoplayer2.i1
    public long getCurrentPosition() {
        E1();
        return this.f5115e.getCurrentPosition();
    }

    @Override // com.google.android.exoplayer2.i1
    public long getDuration() {
        E1();
        return this.f5115e.getDuration();
    }

    @Override // com.google.android.exoplayer2.i1
    public int getPlaybackState() {
        E1();
        return this.f5115e.getPlaybackState();
    }

    @Override // com.google.android.exoplayer2.i1
    public int getRepeatMode() {
        E1();
        return this.f5115e.getRepeatMode();
    }

    @Override // com.google.android.exoplayer2.i1
    public boolean h() {
        E1();
        return this.f5115e.h();
    }

    @Override // com.google.android.exoplayer2.i1
    public long i() {
        E1();
        return this.f5115e.i();
    }

    public float i1() {
        return this.J;
    }

    @Override // com.google.android.exoplayer2.q
    @Nullable
    public r3.h j() {
        E1();
        return this.f5115e.j();
    }

    @Override // com.google.android.exoplayer2.q
    public void k(com.google.android.exoplayer2.source.k mediaSource) {
        E1();
        this.f5115e.k(mediaSource);
    }

    @Override // com.google.android.exoplayer2.i1
    public void l(i1.e listener) {
        com.google.android.exoplayer2.util.a.e(listener);
        o1(listener);
        s(listener);
        B(listener);
        r1(listener);
        p1(listener);
        q1(listener);
    }

    @Override // com.google.android.exoplayer2.i1
    public void m(List<x0> mediaItems, boolean resetPosition) {
        E1();
        this.f5115e.m(mediaItems, resetPosition);
    }

    @Deprecated
    public void m1(com.google.android.exoplayer2.source.k mediaSource) {
        n1(mediaSource, true, true);
    }

    @Override // com.google.android.exoplayer2.i1
    public void n(int fromIndex, int toIndex) {
        E1();
        this.f5115e.n(fromIndex, toIndex);
    }

    @Deprecated
    public void n1(com.google.android.exoplayer2.source.k mediaSource, boolean resetPosition, boolean resetState) {
        E1();
        v1(Collections.singletonList(mediaSource), resetPosition);
        prepare();
    }

    @Deprecated
    public void o1(com.google.android.exoplayer2.audio.h listener) {
        this.f5119i.remove(listener);
    }

    @Override // com.google.android.exoplayer2.i1
    public int p() {
        E1();
        return this.f5115e.p();
    }

    @Deprecated
    public void p1(j2.b listener) {
        this.f5122l.remove(listener);
    }

    @Override // com.google.android.exoplayer2.i1
    public void prepare() {
        E1();
        boolean zV = v();
        int iP = this.f5125o.p(zV, 2);
        C1(zV, iP, h1(zV, iP));
        this.f5115e.prepare();
    }

    @Deprecated
    public void q1(i1.c listener) {
        this.f5115e.I1(listener);
    }

    @Override // com.google.android.exoplayer2.i1
    public TrackGroupArray r() {
        E1();
        return this.f5115e.r();
    }

    @Deprecated
    public void r1(v2.d output) {
        this.f5121k.remove(output);
    }

    @Override // com.google.android.exoplayer2.i1
    public void release() {
        AudioTrack audioTrack;
        E1();
        if (com.google.android.exoplayer2.util.s0.f6669a < 21 && (audioTrack = this.f5132v) != null) {
            audioTrack.release();
            this.f5132v = null;
        }
        this.f5124n.b(false);
        this.f5126p.g();
        this.f5127q.b(false);
        this.f5128r.b(false);
        this.f5125o.i();
        this.f5115e.release();
        this.f5123m.K2();
        s1();
        Surface surface = this.f5134x;
        if (surface != null) {
            surface.release();
            this.f5134x = null;
        }
        if (this.P) {
            ((PriorityTaskManager) com.google.android.exoplayer2.util.a.e(this.O)).c(0);
            this.P = false;
        }
        this.L = Collections.emptyList();
        this.Q = true;
    }

    @Override // com.google.android.exoplayer2.q.c
    @Deprecated
    public void s(u3.m listener) {
        this.f5118h.remove(listener);
    }

    @Override // com.google.android.exoplayer2.i1
    public void setRepeatMode(int repeatMode) {
        E1();
        this.f5115e.setRepeatMode(repeatMode);
    }

    @Override // com.google.android.exoplayer2.q.b
    @Deprecated
    public void t(h3.j listener) {
        com.google.android.exoplayer2.util.a.e(listener);
        this.f5120j.add(listener);
    }

    @Override // com.google.android.exoplayer2.i1
    public boolean v() {
        E1();
        return this.f5115e.v();
    }

    public void v1(List<com.google.android.exoplayer2.source.k> mediaSources, boolean resetPosition) {
        E1();
        this.f5115e.M1(mediaSources, resetPosition);
    }

    @Override // com.google.android.exoplayer2.i1
    public void w(boolean shuffleModeEnabled) {
        E1();
        this.f5115e.w(shuffleModeEnabled);
    }

    @Override // com.google.android.exoplayer2.q.c
    @Deprecated
    public void x(u3.m listener) {
        com.google.android.exoplayer2.util.a.e(listener);
        this.f5118h.add(listener);
    }

    public void x1(@Nullable q1 seekParameters) {
        E1();
        this.f5115e.P1(seekParameters);
    }

    @Override // com.google.android.exoplayer2.i1
    public int y() {
        E1();
        return this.f5115e.y();
    }

    @Override // com.google.android.exoplayer2.i1
    public int z() {
        E1();
        return this.f5115e.z();
    }

    @Override // com.google.android.exoplayer2.i1, com.google.android.exoplayer2.q
    @Nullable
    public ExoPlaybackException a() {
        E1();
        return this.f5115e.a();
    }

    @Override // com.google.android.exoplayer2.q
    @Nullable
    public q.c o() {
        return this;
    }

    @Override // com.google.android.exoplayer2.q
    @Nullable
    public q.b u() {
        return this;
    }

    /* JADX INFO: compiled from: SimpleExoPlayer.java */
    private final class c implements u3.x, com.google.android.exoplayer2.audio.s, h3.j, v2.d, SurfaceHolder.Callback, TextureView.SurfaceTextureListener, SphericalGLSurfaceView.b, e.b, b.InterfaceC0074b, s1.b, i1.c, q.a {
        private c() {
        }

        @Override // u3.x
        public void B(String decoderName) {
            r1.this.f5123m.B(decoderName);
        }

        @Override // com.google.android.exoplayer2.b.InterfaceC0074b
        public void C() {
            r1.this.C1(false, -1, 3);
        }

        @Override // com.google.android.exoplayer2.audio.s
        public void D(String decoderName) {
            r1.this.f5123m.D(decoderName);
        }

        @Override // com.google.android.exoplayer2.audio.s
        public void E(String decoderName, long initializedTimestampMs, long initializationDurationMs) {
            r1.this.f5123m.E(decoderName, initializedTimestampMs, initializationDurationMs);
        }

        @Override // com.google.android.exoplayer2.q.a
        public void F(boolean sleepingForOffload) {
            r1.this.D1();
        }

        @Override // com.google.android.exoplayer2.s1.b
        public void G(int streamType) {
            j2.a aVarE1 = r1.e1(r1.this.f5126p);
            if (aVarE1.equals(r1.this.R)) {
                return;
            }
            r1.this.R = aVarE1;
            Iterator it = r1.this.f5122l.iterator();
            while (it.hasNext()) {
                ((j2.b) it.next()).l(aVarE1);
            }
        }

        @Override // com.google.android.exoplayer2.video.spherical.SphericalGLSurfaceView.b
        public void H(Surface surface) {
            r1.this.z1(null);
        }

        @Override // com.google.android.exoplayer2.video.spherical.SphericalGLSurfaceView.b
        public void I(Surface surface) {
            r1.this.z1(surface);
        }

        @Override // u3.x
        public void K(int count, long elapsed) {
            r1.this.f5123m.K(count, elapsed);
        }

        @Override // com.google.android.exoplayer2.audio.s
        public void L(Format format, @Nullable com.google.android.exoplayer2.decoder.e decoderReuseEvaluation) {
            r1.this.f5131u = format;
            r1.this.f5123m.L(format, decoderReuseEvaluation);
        }

        @Override // com.google.android.exoplayer2.s1.b
        public void M(int streamVolume, boolean streamMuted) {
            Iterator it = r1.this.f5122l.iterator();
            while (it.hasNext()) {
                ((j2.b) it.next()).i(streamVolume, streamMuted);
            }
        }

        @Override // com.google.android.exoplayer2.e.b
        public void N(float volumeMultiplier) {
            r1.this.u1();
        }

        @Override // com.google.android.exoplayer2.audio.s
        public void O(Exception audioCodecError) {
            r1.this.f5123m.O(audioCodecError);
        }

        @Override // com.google.android.exoplayer2.e.b
        public void P(int playerCommand) {
            boolean zV = r1.this.v();
            r1.this.C1(zV, playerCommand, r1.h1(zV, playerCommand));
        }

        @Override // u3.x
        public void Q(long totalProcessingOffsetUs, int frameCount) {
            r1.this.f5123m.Q(totalProcessingOffsetUs, frameCount);
        }

        @Override // com.google.android.exoplayer2.audio.s
        public void S(com.google.android.exoplayer2.decoder.d counters) {
            r1.this.G = counters;
            r1.this.f5123m.S(counters);
        }

        @Override // u3.x
        public void U(String decoderName, long initializedTimestampMs, long initializationDurationMs) {
            r1.this.f5123m.U(decoderName, initializedTimestampMs, initializationDurationMs);
        }

        @Override // u3.x
        public void Y(Format format, @Nullable com.google.android.exoplayer2.decoder.e decoderReuseEvaluation) {
            r1.this.f5130t = format;
            r1.this.f5123m.Y(format, decoderReuseEvaluation);
        }

        @Override // com.google.android.exoplayer2.audio.s
        public void Z(long playoutStartSystemTimeMs) {
            r1.this.f5123m.Z(playoutStartSystemTimeMs);
        }

        @Override // com.google.android.exoplayer2.audio.s
        public void a(boolean skipSilenceEnabled) {
            if (r1.this.K == skipSilenceEnabled) {
                return;
            }
            r1.this.K = skipSilenceEnabled;
            r1.this.l1();
        }

        @Override // u3.x
        public void a0(Exception videoCodecError) {
            r1.this.f5123m.a0(videoCodecError);
        }

        @Override // u3.x
        public void b(u3.y videoSize) {
            r1.this.S = videoSize;
            r1.this.f5123m.b(videoSize);
            for (u3.m mVar : r1.this.f5118h) {
                mVar.b(videoSize);
                mVar.M(videoSize.f90599a, videoSize.f90600b, videoSize.f90601c, videoSize.f90602d);
            }
        }

        @Override // u3.x
        public void b0(com.google.android.exoplayer2.decoder.d counters) {
            r1.this.f5123m.b0(counters);
            r1.this.f5130t = null;
            r1.this.F = null;
        }

        @Override // com.google.android.exoplayer2.audio.s
        public void d(Exception audioSinkError) {
            r1.this.f5123m.d(audioSinkError);
        }

        @Override // com.google.android.exoplayer2.audio.s
        public void d0(com.google.android.exoplayer2.decoder.d counters) {
            r1.this.f5123m.d0(counters);
            r1.this.f5131u = null;
            r1.this.G = null;
        }

        @Override // u3.x
        public void h0(Object output, long renderTimeMs) {
            r1.this.f5123m.h0(output, renderTimeMs);
            if (r1.this.f5133w == output) {
                Iterator it = r1.this.f5118h.iterator();
                while (it.hasNext()) {
                    ((u3.m) it.next()).s();
                }
            }
        }

        @Override // u3.x
        public void i0(com.google.android.exoplayer2.decoder.d counters) {
            r1.this.F = counters;
            r1.this.f5123m.i0(counters);
        }

        @Override // com.google.android.exoplayer2.i1.c
        public void m(boolean playWhenReady, int reason) {
            r1.this.D1();
        }

        @Override // com.google.android.exoplayer2.audio.s
        public void m0(int bufferSize, long bufferSizeMs, long elapsedSinceLastFeedMs) {
            r1.this.f5123m.m0(bufferSize, bufferSizeMs, elapsedSinceLastFeedMs);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int width, int height) {
            r1.this.y1(surfaceTexture);
            r1.this.k1(width, height);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            r1.this.z1(null);
            r1.this.k1(0, 0);
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int width, int height) {
            r1.this.k1(width, height);
        }

        @Override // com.google.android.exoplayer2.i1.c
        public void q(int playbackState) {
            r1.this.D1();
        }

        @Override // v2.d
        public void r(Metadata metadata) {
            r1.this.f5123m.r(metadata);
            r1.this.f5115e.G1(metadata);
            Iterator it = r1.this.f5121k.iterator();
            while (it.hasNext()) {
                ((v2.d) it.next()).r(metadata);
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder holder, int format, int width, int height) {
            r1.this.k1(width, height);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder holder) {
            if (r1.this.A) {
                r1.this.z1(holder.getSurface());
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder holder) {
            if (r1.this.A) {
                r1.this.z1(null);
            }
            r1.this.k1(0, 0);
        }

        @Override // h3.j
        public void t(List<h3.a> cues) {
            r1.this.L = cues;
            Iterator it = r1.this.f5120j.iterator();
            while (it.hasNext()) {
                ((h3.j) it.next()).t(cues);
            }
        }

        @Override // com.google.android.exoplayer2.i1.c
        public void v(boolean isLoading) {
            if (r1.this.O != null) {
                if (isLoading && !r1.this.P) {
                    r1.this.O.a(0);
                    r1.this.P = true;
                } else {
                    if (isLoading || !r1.this.P) {
                        return;
                    }
                    r1.this.O.c(0);
                    r1.this.P = false;
                }
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }
    }
}
