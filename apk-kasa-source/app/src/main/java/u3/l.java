package u3;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Choreographer;
import android.view.Display;
import android.view.Surface;
import android.view.WindowManager;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.util.s0;
import com.google.android.exoplayer2.video.DummySurface;
import com.google.firebase.messaging.Constants;

/* JADX INFO: compiled from: VideoFrameReleaseHelper.java */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u3.d f90544a = new u3.d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final a f90545b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final d f90546c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f90547d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private Surface f90548e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f90549f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f90550g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f90551h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f90552i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f90553j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f90554k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f90555l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f90556m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f90557n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f90558o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f90559p;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: VideoFrameReleaseHelper.java */
    interface a {

        /* JADX INFO: renamed from: u3.l$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: VideoFrameReleaseHelper.java */
        public interface InterfaceC0747a {
            void a(@Nullable Display defaultDisplay);
        }

        void a(InterfaceC0747a listener);

        void unregister();
    }

    /* JADX INFO: compiled from: VideoFrameReleaseHelper.java */
    private static final class d implements Choreographer.FrameCallback, Handler.Callback {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final d f90563f = new d();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public volatile long f90564a = -9223372036854775807L;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Handler f90565b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final HandlerThread f90566c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Choreographer f90567d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f90568e;

        private d() {
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:FrameReleaseChoreographer");
            this.f90566c = handlerThread;
            handlerThread.start();
            Handler handlerV = s0.v(handlerThread.getLooper(), this);
            this.f90565b = handlerV;
            handlerV.sendEmptyMessage(0);
        }

        private void b() {
            int i11 = this.f90568e + 1;
            this.f90568e = i11;
            if (i11 == 1) {
                ((Choreographer) com.google.android.exoplayer2.util.a.e(this.f90567d)).postFrameCallback(this);
            }
        }

        private void c() {
            this.f90567d = Choreographer.getInstance();
        }

        public static d d() {
            return f90563f;
        }

        private void f() {
            int i11 = this.f90568e - 1;
            this.f90568e = i11;
            if (i11 == 0) {
                ((Choreographer) com.google.android.exoplayer2.util.a.e(this.f90567d)).removeFrameCallback(this);
                this.f90564a = -9223372036854775807L;
            }
        }

        public void a() {
            this.f90565b.sendEmptyMessage(1);
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long vsyncTimeNs) {
            this.f90564a = vsyncTimeNs;
            ((Choreographer) com.google.android.exoplayer2.util.a.e(this.f90567d)).postFrameCallbackDelayed(this, 500L);
        }

        public void e() {
            this.f90565b.sendEmptyMessage(2);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i11 = message.what;
            if (i11 == 0) {
                c();
                return true;
            }
            if (i11 == 1) {
                b();
                return true;
            }
            if (i11 != 2) {
                return false;
            }
            f();
            return true;
        }
    }

    public l(@Nullable Context context) {
        a aVarF = f(context);
        this.f90545b = aVarF;
        this.f90546c = aVarF != null ? d.d() : null;
        this.f90553j = -9223372036854775807L;
        this.f90554k = -9223372036854775807L;
        this.f90549f = -1.0f;
        this.f90552i = 1.0f;
    }

    private static boolean c(long unadjustedReleaseTimeNs, long adjustedReleaseTimeNs) {
        return Math.abs(unadjustedReleaseTimeNs - adjustedReleaseTimeNs) <= 20000000;
    }

    private void d() {
        Surface surface;
        if (s0.f6669a < 30 || (surface = this.f90548e) == null || this.f90551h == 0.0f) {
            return;
        }
        this.f90551h = 0.0f;
        q(surface, 0.0f);
    }

    private static long e(long releaseTime, long sampledVsyncTime, long vsyncDuration) {
        long j11;
        long j12 = sampledVsyncTime + (((releaseTime - sampledVsyncTime) / vsyncDuration) * vsyncDuration);
        if (releaseTime <= j12) {
            j11 = j12 - vsyncDuration;
        } else {
            j12 = vsyncDuration + j12;
            j11 = j12;
        }
        return j12 - releaseTime < releaseTime - j11 ? j12 : j11;
    }

    @Nullable
    private static a f(@Nullable Context context) {
        if (context == null) {
            return null;
        }
        Context applicationContext = context.getApplicationContext();
        a aVarC = s0.f6669a >= 17 ? c.c(applicationContext) : null;
        return aVarC == null ? b.b(applicationContext) : aVarC;
    }

    private void p() {
        this.f90555l = 0L;
        this.f90558o = -1L;
        this.f90556m = -1L;
    }

    @RequiresApi(30)
    private static void q(Surface surface, float frameRate) {
        try {
            surface.setFrameRate(frameRate, frameRate == 0.0f ? 0 : 1);
        } catch (IllegalStateException e11) {
            com.google.android.exoplayer2.util.s.d("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r(@Nullable Display defaultDisplay) {
        if (defaultDisplay != null) {
            long refreshRate = (long) (1.0E9d / ((double) defaultDisplay.getRefreshRate()));
            this.f90553j = refreshRate;
            this.f90554k = (refreshRate * 80) / 100;
        } else {
            com.google.android.exoplayer2.util.s.h("VideoFrameReleaseHelper", "Unable to query display refresh rate");
            this.f90553j = -9223372036854775807L;
            this.f90554k = -9223372036854775807L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void s() {
        /*
            r7 = this;
            int r0 = com.google.android.exoplayer2.util.s0.f6669a
            r1 = 30
            if (r0 < r1) goto L73
            android.view.Surface r0 = r7.f90548e
            if (r0 != 0) goto Lc
            goto L73
        Lc:
            u3.d r0 = r7.f90544a
            boolean r0 = r0.e()
            if (r0 == 0) goto L1b
            u3.d r0 = r7.f90544a
            float r0 = r0.b()
            goto L1d
        L1b:
            float r0 = r7.f90549f
        L1d:
            float r2 = r7.f90550g
            int r3 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r3 != 0) goto L24
            return
        L24:
            r3 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r4 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            r5 = 0
            r6 = 1
            if (r4 == 0) goto L61
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 == 0) goto L61
            u3.d r1 = r7.f90544a
            boolean r1 = r1.e()
            if (r1 == 0) goto L49
            u3.d r1 = r7.f90544a
            long r1 = r1.d()
            r3 = 5000000000(0x12a05f200, double:2.470328229E-314)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 < 0) goto L49
            r1 = r6
            goto L4a
        L49:
            r1 = r5
        L4a:
            if (r1 == 0) goto L50
            r1 = 1017370378(0x3ca3d70a, float:0.02)
            goto L52
        L50:
            r1 = 1065353216(0x3f800000, float:1.0)
        L52:
            float r2 = r7.f90550g
            float r2 = r0 - r2
            float r2 = java.lang.Math.abs(r2)
            int r1 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r1 < 0) goto L5f
            goto L6c
        L5f:
            r6 = r5
            goto L6c
        L61:
            if (r4 == 0) goto L64
            goto L6c
        L64:
            u3.d r2 = r7.f90544a
            int r2 = r2.c()
            if (r2 < r1) goto L5f
        L6c:
            if (r6 == 0) goto L73
            r7.f90550g = r0
            r7.t(r5)
        L73:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: u3.l.s():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void t(boolean r4) {
        /*
            r3 = this;
            int r0 = com.google.android.exoplayer2.util.s0.f6669a
            r1 = 30
            if (r0 < r1) goto L2a
            android.view.Surface r0 = r3.f90548e
            if (r0 != 0) goto Lb
            goto L2a
        Lb:
            boolean r1 = r3.f90547d
            if (r1 == 0) goto L1b
            float r1 = r3.f90550g
            r2 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 == 0) goto L1b
            float r2 = r3.f90552i
            float r1 = r1 * r2
            goto L1c
        L1b:
            r1 = 0
        L1c:
            if (r4 != 0) goto L25
            float r4 = r3.f90551h
            int r4 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r4 != 0) goto L25
            return
        L25:
            r3.f90551h = r1
            q(r0, r1)
        L2a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: u3.l.t(boolean):void");
    }

    public long b(long releaseTimeNs) {
        long j11;
        if (this.f90558o == -1 || !this.f90544a.e()) {
            j11 = releaseTimeNs;
        } else {
            long jA = this.f90559p + ((long) ((this.f90544a.a() * (this.f90555l - this.f90558o)) / this.f90552i));
            if (c(releaseTimeNs, jA)) {
                j11 = jA;
            } else {
                p();
                j11 = releaseTimeNs;
            }
        }
        this.f90556m = this.f90555l;
        this.f90557n = j11;
        d dVar = this.f90546c;
        if (dVar == null || this.f90553j == -9223372036854775807L) {
            return j11;
        }
        long j12 = dVar.f90564a;
        return j12 == -9223372036854775807L ? j11 : e(j11, j12, this.f90553j) - this.f90554k;
    }

    public void g() {
        a aVar = this.f90545b;
        if (aVar != null) {
            aVar.unregister();
            ((d) com.google.android.exoplayer2.util.a.e(this.f90546c)).e();
        }
    }

    public void h() {
        if (this.f90545b != null) {
            ((d) com.google.android.exoplayer2.util.a.e(this.f90546c)).a();
            this.f90545b.a(new a.InterfaceC0747a() { // from class: u3.k
                @Override // u3.l.a.InterfaceC0747a
                public final void a(Display display) {
                    this.f90543a.r(display);
                }
            });
        }
    }

    public void i(float formatFrameRate) {
        this.f90549f = formatFrameRate;
        this.f90544a.g();
        s();
    }

    public void j(long framePresentationTimeUs) {
        long j11 = this.f90556m;
        if (j11 != -1) {
            this.f90558o = j11;
            this.f90559p = this.f90557n;
        }
        this.f90555l++;
        this.f90544a.f(framePresentationTimeUs * 1000);
        s();
    }

    public void k(float playbackSpeed) {
        this.f90552i = playbackSpeed;
        p();
        t(false);
    }

    public void l() {
        p();
    }

    public void m() {
        this.f90547d = true;
        p();
        t(false);
    }

    public void n() {
        this.f90547d = false;
        d();
    }

    public void o(@Nullable Surface surface) {
        if (surface instanceof DummySurface) {
            surface = null;
        }
        if (this.f90548e == surface) {
            return;
        }
        d();
        this.f90548e = surface;
        t(true);
    }

    /* JADX INFO: compiled from: VideoFrameReleaseHelper.java */
    private static final class b implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WindowManager f90560a;

        private b(WindowManager windowManager) {
            this.f90560a = windowManager;
        }

        @Nullable
        public static a b(Context context) {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            if (windowManager != null) {
                return new b(windowManager);
            }
            return null;
        }

        @Override // u3.l.a
        public void a(a.InterfaceC0747a listener) {
            listener.a(this.f90560a.getDefaultDisplay());
        }

        @Override // u3.l.a
        public void unregister() {
        }
    }

    /* JADX INFO: compiled from: VideoFrameReleaseHelper.java */
    @RequiresApi(17)
    private static final class c implements a, DisplayManager.DisplayListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final DisplayManager f90561a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private a.InterfaceC0747a f90562b;

        private c(DisplayManager displayManager) {
            this.f90561a = displayManager;
        }

        private Display b() {
            return this.f90561a.getDisplay(0);
        }

        @Nullable
        public static a c(Context context) {
            DisplayManager displayManager = (DisplayManager) context.getSystemService(Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION);
            if (displayManager != null) {
                return new c(displayManager);
            }
            return null;
        }

        @Override // u3.l.a
        public void a(a.InterfaceC0747a listener) {
            this.f90562b = listener;
            this.f90561a.registerDisplayListener(this, s0.w());
            listener.a(b());
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int displayId) {
            a.InterfaceC0747a interfaceC0747a = this.f90562b;
            if (interfaceC0747a == null || displayId != 0) {
                return;
            }
            interfaceC0747a.a(b());
        }

        @Override // u3.l.a
        public void unregister() {
            this.f90561a.unregisterDisplayListener(this);
            this.f90562b = null;
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int displayId) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int displayId) {
        }
    }
}
