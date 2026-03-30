package pa0;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.tplink.libtpappcommonmedia.bean.renderer.AudioFrame;
import com.tplink.libtpappcommonmedia.bean.renderer.YUVBuffer;
import com.tplink.libtpvideorender.view.GestureSurfaceView;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import pf0.j;
import yf0.l;

/* JADX INFO: compiled from: TPRenderOutputEngineImpl.java */
/* JADX INFO: loaded from: classes6.dex */
public class h implements pa0.a, pc0.b, pc0.c, j50.a, j50.b, oc0.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private g50.a f86385f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private f50.b f86386g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private pc0.e f86387h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private qa0.a f86388i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private GestureSurfaceView f86389j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ViewGroup f86390k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private View.OnClickListener f86391l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private View.OnLongClickListener f86392m;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final String f86395p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f86380a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f86381b = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f86393n = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final AtomicBoolean f86396q = new AtomicBoolean(false);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final AtomicBoolean f86397r = new AtomicBoolean(false);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Handler f86398s = new a(Looper.getMainLooper());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f86382c = 1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f86383d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f86384e = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final h50.a f86394o = new h50.b();

    /* JADX INFO: compiled from: TPRenderOutputEngineImpl.java */
    class a extends Handler {
        a(Looper arg0) {
            super(arg0);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            super.handleMessage(msg);
            int i11 = msg.what;
            if (i11 != 3) {
                if (i11 != 4) {
                    return;
                }
                if (h.this.f86389j != null && (h.this.f86389j.getParent() instanceof ViewGroup)) {
                    ((ViewGroup) h.this.f86389j.getParent()).removeView(h.this.f86389j);
                }
                h.this.f86389j = null;
                return;
            }
            if (h.this.f86389j != null) {
                h.this.f86389j.a();
                if (h.this.f86389j.getParent() instanceof ViewGroup) {
                    ((ViewGroup) h.this.f86389j.getParent()).removeView(h.this.f86389j);
                }
                h.this.f86389j.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                h.this.f86389j.setOnClickListener(h.this.f86391l);
                h.this.f86389j.setOnLongClickListener(h.this.f86392m);
                h.this.f86389j.setDisableTouchEvent(h.this.f86393n);
                h.this.f86390k.removeAllViews();
                h.this.f86390k.addView(h.this.f86389j, 0);
            }
        }
    }

    public h(String deviceIdMD5) {
        this.f86395p = deviceIdMD5;
        pc0.e eVar = new pc0.e(1);
        this.f86387h = eVar;
        eVar.k(this);
        this.f86387h.m(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ j S(Long ptsUs) {
        g50.a aVar = this.f86385f;
        if (aVar == null) {
            return null;
        }
        aVar.j(ptsUs.longValue());
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String T() {
        return this.f86395p;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U(final boolean disable) {
        this.f86393n = disable;
        GestureSurfaceView gestureSurfaceView = this.f86389j;
        if (gestureSurfaceView != null) {
            gestureSurfaceView.setDisableTouchEvent(disable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V(final View.OnClickListener listener) {
        this.f86391l = listener;
        GestureSurfaceView gestureSurfaceView = this.f86389j;
        if (gestureSurfaceView != null) {
            gestureSurfaceView.setOnClickListener(listener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W(final View.OnLongClickListener listener) {
        this.f86392m = listener;
        GestureSurfaceView gestureSurfaceView = this.f86389j;
        if (gestureSurfaceView != null) {
            gestureSurfaceView.setOnLongClickListener(listener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void X(final ViewGroup container) {
        if (container != null) {
            this.f86390k = container;
        }
    }

    private void Y(Runnable runnable) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            runnable.run();
            return;
        }
        Handler handler = this.f86398s;
        if (handler != null) {
            handler.post(runnable);
        }
    }

    @Override // pa0.a
    public void A() {
        g50.a aVar = this.f86385f;
        if (aVar != null) {
            aVar.pause();
        }
        u(true);
    }

    @Override // pa0.a
    public void B() {
        pc0.e eVar;
        if (this.f86397r.get() || (eVar = this.f86387h) == null) {
            return;
        }
        eVar.b(this.f86395p);
    }

    @Override // pa0.a
    public void C(final boolean disable) {
        Y(new Runnable() { // from class: pa0.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f86370a.U(disable);
            }
        });
    }

    @Override // pa0.a
    public void D() {
        pc0.e eVar = this.f86387h;
        if (eVar != null) {
            eVar.o(null, true);
        }
    }

    @Override // pa0.a
    public void E(final ViewGroup container) {
        Y(new Runnable() { // from class: pa0.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f86376a.X(container);
            }
        });
    }

    @Override // pa0.a
    public boolean F() {
        return this.f86396q.get();
    }

    @Override // j50.b
    public void a(YUVBuffer yuvBuffer) {
        this.f86388i.a(yuvBuffer);
    }

    @Override // pa0.a
    public int b() {
        g50.a aVar = this.f86385f;
        if (aVar != null) {
            return aVar.b();
        }
        return 0;
    }

    @Override // pa0.a
    public void c() {
        g50.a aVar = this.f86385f;
        if (aVar != null) {
            aVar.reset();
        }
        pc0.e eVar = this.f86387h;
        if (eVar != null) {
            eVar.D();
        }
        g50.a aVar2 = this.f86385f;
        if (aVar2 != null) {
            aVar2.start();
        }
    }

    @Override // pa0.a
    public void clear() {
        g50.a aVar = this.f86385f;
        if (aVar != null) {
            aVar.reset();
        }
        this.f86397r.set(false);
    }

    @Override // pa0.a
    public void d() {
        pc0.e eVar = this.f86387h;
        if (eVar != null) {
            eVar.n(null);
        }
    }

    @Override // pa0.a
    public void e() {
        pc0.e eVar = this.f86387h;
        if (eVar != null) {
            eVar.B();
        }
    }

    @Override // pc0.b
    public void f(int programId, String uri) {
        w40.a.f(this.f86395p, uri);
        qa0.a aVar = this.f86388i;
        if (aVar != null) {
            aVar.f(programId, uri);
        }
        if (TextUtils.isEmpty(this.f86395p)) {
            return;
        }
        o40.a.i(this.f86395p, new File(uri).getName());
    }

    @Override // pc0.b
    public void g(int programId, String uri) {
        qa0.a aVar = this.f86388i;
        if (aVar != null) {
            aVar.g(programId, uri);
        }
    }

    @Override // pa0.a
    public void h(qa0.a callback) {
        this.f86388i = callback;
    }

    @Override // j50.a
    public void i(AudioFrame frame) {
        f50.b bVar = this.f86386g;
        if (bVar != null) {
            bVar.e(frame);
        }
    }

    @Override // pa0.a
    public void j(float volume) {
        f50.b bVar = this.f86386g;
        if (bVar != null) {
            bVar.i(volume);
        }
    }

    @Override // pa0.a
    public void k(final View.OnLongClickListener listener) {
        Y(new Runnable() { // from class: pa0.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f86372a.W(listener);
            }
        });
    }

    @Override // pa0.a
    public void l(boolean option) {
        pc0.e eVar = this.f86387h;
        if (eVar != null) {
            eVar.F(option);
        }
    }

    @Override // pa0.a
    public void m(int vodFatePlayRate) {
        g50.a aVar = this.f86385f;
        if (aVar != null) {
            aVar.e(vodFatePlayRate);
        }
    }

    @Override // pa0.a
    public void n(boolean isOn) {
        this.f86397r.set(isOn);
    }

    @Override // pa0.a
    public void o(boolean muteAudio) {
        this.f86384e = muteAudio;
        f50.b bVar = this.f86386g;
        if (bVar != null) {
            bVar.f(muteAudio);
        }
        u(muteAudio);
    }

    @Override // oc0.c
    public void onVisionScaleChanged(float scaleRadio) {
        qa0.a aVar = this.f86388i;
        if (aVar != null) {
            aVar.onVisionScaleChanged(scaleRadio);
        }
    }

    @Override // pc0.c
    public void p(@NonNull YUVBuffer buffer) {
        qa0.a aVar = this.f86388i;
        if (aVar != null) {
            aVar.a(buffer);
        }
    }

    @Override // pa0.a
    public void q() {
        g50.a aVar = this.f86385f;
        if (aVar != null) {
            aVar.a();
        }
        u(false);
    }

    @Override // pa0.a
    public void r() {
        pc0.e eVar = this.f86387h;
        if (eVar != null) {
            eVar.C();
        }
        Handler handler = this.f86398s;
        if (handler != null) {
            handler.removeMessages(4);
            this.f86398s.sendEmptyMessage(4);
        }
    }

    @Override // pa0.a
    public void reset() {
        g50.a aVar = this.f86385f;
        if (aVar != null) {
            aVar.reset();
            this.f86385f = null;
        }
        f50.b bVar = this.f86386g;
        if (bVar != null) {
            bVar.a();
            this.f86386g = null;
        }
        this.f86397r.set(false);
    }

    @Override // pa0.a
    public void s(boolean option) {
        pc0.e eVar = this.f86387h;
        if (eVar != null) {
            eVar.G(option);
        }
    }

    @Override // pa0.a
    public void t(YUVBuffer yuvBuffer, boolean isLiveStream) {
        z(yuvBuffer, isLiveStream, 1);
    }

    @Override // pa0.a
    public void u(boolean muteVolume) {
        if (this.f86383d == muteVolume) {
            return;
        }
        this.f86383d = muteVolume;
        if (!muteVolume) {
            j(this.f86382c);
            return;
        }
        f50.b bVar = this.f86386g;
        if (bVar != null) {
            this.f86382c = bVar.d();
        }
        j(0.0f);
    }

    @Override // j50.b
    public void v(YUVBuffer yuvBuffer) {
        if (this.f86396q.get()) {
            qa0.a aVar = this.f86388i;
            if (aVar != null) {
                aVar.a(yuvBuffer);
                return;
            }
            return;
        }
        if (this.f86389j == null) {
            this.f86380a = yuvBuffer.width;
            this.f86381b = yuvBuffer.height;
            GestureSurfaceView gestureSurfaceView = new GestureSurfaceView(t40.b.f89910a);
            this.f86389j = gestureSurfaceView;
            gestureSurfaceView.setVisionChangedCallback(this);
            this.f86389j.k(yuvBuffer.width, yuvBuffer.height);
            this.f86387h.q(this.f86380a, this.f86381b);
            this.f86389j.setGlRenderer(this.f86387h);
            Handler handler = this.f86398s;
            if (handler != null) {
                handler.removeMessages(3);
                this.f86398s.sendEmptyMessage(3);
            }
        }
        GestureSurfaceView gestureSurfaceView2 = this.f86389j;
        if (gestureSurfaceView2 != null) {
            int i11 = this.f86380a;
            int i12 = yuvBuffer.width;
            if (i11 != i12) {
                int i13 = this.f86381b;
                int i14 = yuvBuffer.height;
                if (i13 != i14) {
                    this.f86380a = i12;
                    this.f86381b = i14;
                    gestureSurfaceView2.k(i12, i14);
                    this.f86389j.i();
                }
            }
            this.f86389j.setOutputBuffer(yuvBuffer);
        }
        qa0.a aVar2 = this.f86388i;
        if (aVar2 != null) {
            aVar2.i();
        }
        qa0.a aVar3 = this.f86388i;
        if (aVar3 instanceof qa0.b) {
            ((qa0.b) aVar3).l(yuvBuffer.timestamp);
        }
    }

    @Override // pa0.a
    public void w(final View.OnClickListener listener) {
        Y(new Runnable() { // from class: pa0.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f86374a.V(listener);
            }
        });
    }

    @Override // pa0.a
    public void x(boolean flushing) {
        this.f86396q.set(flushing);
    }

    @Override // pa0.a
    public void y(AudioFrame audioFrame) {
        if (audioFrame == null) {
            return;
        }
        if (this.f86386g == null) {
            f50.b bVar = new f50.b(f50.a.b(audioFrame.getSampleFrequency()), 4, audioFrame.getSampleBit() == 16 ? 2 : 3);
            this.f86386g = bVar;
            bVar.k(new l() { // from class: pa0.f
                @Override // yf0.l
                public final Object invoke(Object obj) {
                    return this.f86378a.S((Long) obj);
                }
            });
            this.f86386g.j(new yf0.a() { // from class: pa0.g
                @Override // yf0.a
                public final Object invoke() {
                    return this.f86379a.T();
                }
            });
            this.f86386g.f(this.f86384e);
            this.f86386g.h();
        }
        g50.a aVar = this.f86385f;
        if (aVar != null) {
            aVar.f(audioFrame);
        }
    }

    @Override // pa0.a
    public void z(YUVBuffer yuvBuffer, boolean isLiveStream, int vodFatePlayRate) {
        if (this.f86385f == null) {
            i50.a aVar = new i50.a(isLiveStream);
            this.f86385f = aVar;
            aVar.h(this);
            this.f86385f.i(this);
            this.f86385f.e(vodFatePlayRate);
            this.f86385f.d(this.f86394o);
        }
        this.f86385f.g(yuvBuffer);
    }
}
