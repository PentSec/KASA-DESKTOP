package s70;

import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableLong;
import androidx.lifecycle.MutableLiveData;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.libtpappcommonmedia.bean.renderer.AudioFrame;
import com.tplink.libtpappcommonmedia.bean.renderer.YUVBuffer;
import com.tplink.libtpappcommonmedia.bean.stream.BitStreamType;
import com.tplink.libtpappcommonmedia.bean.stream.ESBufferQueue;
import com.tplink.libtpappcommonmedia.bean.stream.StreamMediaData;
import com.tplink.libtpdemux.tsdemux.b;
import com.tplink.libtpmediastatistics.stat.BasicConnInfo;
import com.tplink.libtpmediastatistics.stat.StatInstance;
import com.tplink.libtpmediastatistics.stat.StatStreamType;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: StreamDisplayClient.java */
/* JADX INFO: loaded from: classes6.dex */
public class v implements qa0.a, lc0.b, b.InterfaceC0414b, ic0.c, ic0.a, ic0.b, r40.b, r40.a, Runnable {
    private final String A;
    private int B;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ESBufferQueue<StreamMediaData> f88782b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.tplink.libtpdemux.tsdemux.b f88784d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final hc0.d f88785e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final pa0.a f88786f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f88787g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private jc0.a f88788i;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private BitStreamType f88790o;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private MutableLiveData<x40.f<Pair<Bitmap, String>>> f88798y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private MutableLiveData<x40.f<String>> f88799z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f88781a = "StreamDisplayClient";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f88783c = new Object();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Object f88789k = new Object();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f88791p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private volatile boolean f88792q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f88793r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final ObservableBoolean f88794s = new ObservableBoolean();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f88795v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final ObservableBoolean f88796w = new ObservableBoolean(false);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final ObservableLong f88797x = new ObservableLong(0);
    private final ArrayList<WeakReference<oc0.a>> H = new ArrayList<>();
    private final ArrayList<WeakReference<oc0.b>> I = new ArrayList<>();
    private Handler L = new a(Looper.getMainLooper());

    /* JADX INFO: compiled from: StreamDisplayClient.java */
    class a extends Handler {
        a(Looper arg0) {
            super(arg0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void B(final int fps, oc0.a commonCallback) {
            commonCallback.framePerSecond(v.this.A, fps);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void z(final BitStreamType bitStreamType, final boolean success, final int errorCode, oc0.a commonCallback) {
            commonCallback.changeVideoBitStreamType(v.this.A, bitStreamType, success, errorCode);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            super.handleMessage(msg);
            switch (msg.what) {
                case 1:
                    v.this.f88793r = true;
                    v.this.f88794s.set(false);
                    v.this.f88795v = false;
                    tc0.b.a(v.this.H, new e());
                    break;
                case 2:
                    v.this.f88794s.set(true);
                    v.this.f88795v = true;
                    if (v.this.f88793r) {
                        v.this.f88793r = false;
                    }
                    tc0.b.a(v.this.H, new t());
                    break;
                case 4:
                    v.this.F0();
                    v.this.f88794s.set(false);
                    v.this.f88795v = false;
                    final Exception exc = (Exception) msg.getData().getSerializable("Exception");
                    tc0.b.a(v.this.H, new w70.a() { // from class: s70.u
                        @Override // w70.a
                        public final void a(Object obj) {
                            ((oc0.a) obj).playFatalException(exc);
                        }
                    });
                    break;
                case 5:
                    final String string = msg.getData().getString("snapShotUri");
                    tc0.b.a(v.this.H, new w70.a() { // from class: s70.g
                        @Override // w70.a
                        public final void a(Object obj) {
                            ((oc0.a) obj).onSnapshotComplete(string);
                        }
                    });
                    break;
                case 7:
                    final int i11 = msg.getData().getInt("RecordDuration");
                    final String string2 = msg.getData().getString("RecordFileUri");
                    tc0.b.a(v.this.H, new w70.a() { // from class: s70.h
                        @Override // w70.a
                        public final void a(Object obj) {
                            ((oc0.a) obj).recordSuccess(i11, string2);
                        }
                    });
                    break;
                case 8:
                    v.this.F0();
                    final int i12 = msg.getData().getInt("error_code");
                    tc0.b.a(v.this.H, new w70.a() { // from class: s70.i
                        @Override // w70.a
                        public final void a(Object obj) {
                            ((oc0.a) obj).recordFailed(i12);
                        }
                    });
                    break;
                case 10:
                    if (!v.this.f88793r) {
                        final float f11 = msg.getData().getFloat("NetworkSpeed");
                        tc0.b.a(v.this.H, new w70.a() { // from class: s70.k
                            @Override // w70.a
                            public final void a(Object obj) {
                                ((oc0.a) obj).displayNetworkSpeed(f11);
                            }
                        });
                    }
                    break;
                case 11:
                    final boolean z11 = msg.getData().getBoolean(FirebaseAnalytics.Param.SUCCESS);
                    final int i13 = msg.getData().getInt("errorCode");
                    String string3 = msg.getData().getString("BitStreamType");
                    if (z11) {
                        v.this.f88790o = BitStreamType.fromString(string3);
                    } else {
                        n40.a.e(v.this.A, v.this.f88790o);
                    }
                    final BitStreamType bitStreamTypeFromString = BitStreamType.fromString(string3);
                    tc0.b.a(v.this.H, new w70.a() { // from class: s70.l
                        @Override // w70.a
                        public final void a(Object obj) {
                            this.f88761a.z(bitStreamTypeFromString, z11, i13, (oc0.a) obj);
                        }
                    });
                    break;
                case 14:
                    final long j11 = msg.getData().getLong("RecordTime");
                    v.this.f88797x.set(j11 / 1000);
                    tc0.b.a(v.this.H, new w70.a() { // from class: s70.j
                        @Override // w70.a
                        public final void a(Object obj) {
                            ((oc0.a) obj).recordProgress(j11);
                        }
                    });
                    break;
                case 15:
                    final int i14 = msg.getData().getInt("timeoutSeconds");
                    tc0.b.a(v.this.H, new w70.a() { // from class: s70.m
                        @Override // w70.a
                        public final void a(Object obj) {
                            ((oc0.a) obj).relayPreviewTimeLimit(i14);
                        }
                    });
                    v.this.f88794s.set(false);
                    v.this.f88795v = false;
                    break;
                case 16:
                    final int i15 = msg.getData().getInt("FramePerSecond");
                    tc0.b.a(v.this.H, new w70.a() { // from class: s70.n
                        @Override // w70.a
                        public final void a(Object obj) {
                            this.f88766a.B(i15, (oc0.a) obj);
                        }
                    });
                    break;
                case 17:
                    final BitStreamType bitStreamType = (BitStreamType) msg.getData().getSerializable("STREAM_TYPE");
                    tc0.b.a(v.this.H, new w70.a() { // from class: s70.f
                        @Override // w70.a
                        public final void a(Object obj) {
                            ((oc0.a) obj).retryResolutions(bitStreamType);
                        }
                    });
                    break;
                case 18:
                    tc0.b.a(v.this.H, new o());
                    break;
                case 19:
                    final float f12 = msg.getData().getFloat("VisionScale");
                    tc0.b.a(v.this.H, new w70.a() { // from class: s70.p
                        @Override // w70.a
                        public final void a(Object obj) {
                            ((oc0.a) obj).onVisionScaleChanged(f12);
                        }
                    });
                    break;
                case 20:
                    final String string4 = msg.getData().getString("PanoImagePath");
                    final int i16 = msg.getData().getInt("PanoAngle");
                    final int i17 = msg.getData().getInt("PanoWidth");
                    final int i18 = msg.getData().getInt("PanoHeight");
                    final boolean z12 = msg.getData().getBoolean("PanoIsCapture");
                    tc0.b.b(v.this.I, new w70.a() { // from class: s70.q
                        @Override // w70.a
                        public final void a(Object obj) {
                            ((oc0.b) obj).onPanoSuccess(string4, i16, i17, i18, z12);
                        }
                    });
                    break;
                case 21:
                    final int i19 = msg.getData().getInt("PanoErrorCode");
                    final String string5 = msg.getData().getString("PanoErrorMsg");
                    tc0.b.b(v.this.I, new w70.a() { // from class: s70.r
                        @Override // w70.a
                        public final void a(Object obj) {
                            ((oc0.b) obj).onPanoFailed(i19, string5);
                        }
                    });
                    break;
                case 22:
                    final int i21 = msg.getData().getInt("Width");
                    final int i22 = msg.getData().getInt("Height");
                    final int i23 = msg.getData().getInt("Stride");
                    final float f13 = msg.getData().getFloat("Progress");
                    tc0.b.b(v.this.I, new w70.a() { // from class: s70.s
                        @Override // w70.a
                        public final void a(Object obj) {
                            ((oc0.b) obj).onPanoProcess(i21, i22, i23, f13);
                        }
                    });
                    break;
            }
        }
    }

    public v(String deviceIdMD5) {
        this.f88788i = null;
        this.A = deviceIdMD5;
        n40.a.a(deviceIdMD5, new w70.a() { // from class: s70.a
            @Override // w70.a
            public final void a(Object obj) {
                this.f88753a.W((BitStreamType) obj);
            }
        });
        this.f88782b = new ESBufferQueue<>();
        com.tplink.libtpdemux.tsdemux.b bVar = new com.tplink.libtpdemux.tsdemux.b();
        this.f88784d = bVar;
        bVar.E(this);
        hc0.d dVarB = hc0.a.b(true);
        this.f88785e = dVarB;
        dVarB.v(3);
        dVarB.v(1);
        dVarB.v(2);
        dVarB.o(this);
        dVarB.m(this);
        dVarB.t(this);
        dVarB.p(this);
        dVarB.q(this);
        dVarB.i(m40.c.A(deviceIdMD5));
        dVarB.x(m40.c.z(deviceIdMD5));
        dVarB.l(m40.c.q(deviceIdMD5));
        pa0.h hVar = new pa0.h(deviceIdMD5);
        this.f88786f = hVar;
        hVar.h(this);
        jc0.a aVar = new jc0.a();
        this.f88788i = aVar;
        aVar.k(this);
        this.f88787g = -1;
        this.B = -1;
    }

    private void H() {
        L();
    }

    private void L() {
        this.f88784d.D();
        this.f88784d.C();
        this.f88785e.destroy();
        this.f88786f.reset();
        F0();
        this.f88788i.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W(BitStreamType resolution) {
        this.f88790o = resolution;
    }

    public static float X(int angle, int x11, int width) {
        return hc0.a.c(angle, x11, width);
    }

    private void f0() {
        this.f88786f.A();
    }

    private void l0() {
        this.f88786f.q();
    }

    private int n0(String timestamp, final String filePath) throws IOException {
        MediaMetadataRetriever mediaMetadataRetriever;
        String strExtractMetadata = null;
        try {
            mediaMetadataRetriever = new MediaMetadataRetriever();
            try {
                mediaMetadataRetriever.setDataSource(filePath);
                strExtractMetadata = mediaMetadataRetriever.extractMetadata(9);
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            mediaMetadataRetriever = null;
        }
        if (mediaMetadataRetriever != null) {
            mediaMetadataRetriever.release();
        }
        int iRound = (strExtractMetadata == null || "0".equals(strExtractMetadata)) ? 0 : Math.round(Float.parseFloat(strExtractMetadata) / 1000.0f);
        if (iRound <= 0) {
            File file = new File(filePath);
            if (file.exists()) {
                file.delete();
            }
        } else {
            w40.a.e(this.A, timestamp, filePath, iRound);
        }
        return iRound;
    }

    @Override // r40.b
    public void A(float kBs) {
        if (this.L != null) {
            Bundle bundle = new Bundle();
            bundle.putFloat("NetworkSpeed", kBs);
            Handler handler = this.L;
            if (handler != null) {
                Message messageObtainMessage = handler.obtainMessage(10);
                messageObtainMessage.setData(bundle);
                Handler handler2 = this.L;
                if (handler2 != null) {
                    handler2.sendMessage(messageObtainMessage);
                }
            }
        }
    }

    public void A0() {
        this.f88786f.x(true);
    }

    public boolean B0(int number, int angle, float fov, double[] k11, double[] d11, boolean capturePanoramic) {
        return this.f88785e.u(number, angle, fov, k11, d11, capturePanoramic);
    }

    public void C0() {
        if (this.f88796w.get()) {
            return;
        }
        this.f88796w.set(true);
        if (this.f88794s.get()) {
            tc0.b.a(this.H, new b());
            this.f88788i.l();
            v70.d.c("StreamDisplayClient", "device " + this.A + " start record");
        }
    }

    public void D(oc0.b panoramaCallback) {
        if (panoramaCallback != null) {
            for (int size = this.I.size() - 1; size >= 0; size--) {
                oc0.b bVar = this.I.get(size).get();
                if (bVar != null && bVar.equals(panoramaCallback)) {
                    return;
                }
            }
            this.I.add(new WeakReference<>(panoramaCallback));
        }
    }

    public void D0() {
        this.f88785e.D();
    }

    public void E(int index, oc0.a displayCallback) {
        if (displayCallback != null) {
            for (int size = this.H.size() - 1; size >= 0; size--) {
                oc0.a aVar = this.H.get(size).get();
                if (aVar != null && aVar.equals(displayCallback)) {
                    return;
                }
            }
            this.H.add(index, new WeakReference<>(displayCallback));
        }
    }

    public void E0() {
        this.f88785e.k();
    }

    public void F(oc0.a displayCallback) {
        if (displayCallback != null) {
            for (int size = this.H.size() - 1; size >= 0; size--) {
                oc0.a aVar = this.H.get(size).get();
                if (aVar != null && aVar.equals(displayCallback)) {
                    return;
                }
            }
            this.H.add(new WeakReference<>(displayCallback));
        }
    }

    public void F0() {
        if (this.f88796w.get()) {
            this.f88796w.set(false);
            this.f88788i.m();
            v70.d.c("StreamDisplayClient", "device " + this.A + " stop record");
            tc0.b.a(this.H, new d());
        }
    }

    public void G(BitStreamType bitStreamType, boolean success, int errorCode) {
        this.f88786f.x(false);
        if (this.L != null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean(FirebaseAnalytics.Param.SUCCESS, success);
            bundle.putInt("errorCode", errorCode);
            if (bitStreamType != null) {
                bundle.putString("BitStreamType", bitStreamType.getValue());
            }
            Message messageObtainMessage = this.L.obtainMessage(11);
            messageObtainMessage.setData(bundle);
            this.L.sendMessage(messageObtainMessage);
        }
    }

    public void G0(Exception e11) {
        v70.d.j("StreamDisplayClient");
        if (e11 == null) {
            e11 = new Exception("UnKnown Exception!");
        }
        if (this.L != null) {
            Bundle bundle = new Bundle();
            bundle.putSerializable("Exception", e11);
            Message message = new Message();
            message.setData(bundle);
            message.what = 4;
            this.L.sendMessage(message);
            I();
        }
    }

    public void H0(float volume) {
        this.f88786f.j(volume);
    }

    public void I() {
        this.f88782b.clear();
        this.f88784d.D();
        this.f88785e.clear();
        this.f88786f.clear();
    }

    public void J() {
        this.H.clear();
        this.I.clear();
    }

    public void K() {
        this.f88791p = false;
        Handler handler = this.L;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.L = null;
        this.f88782b.clear();
        this.f88782b.offer(StreamMediaData.factorLastItem());
        synchronized (this.f88783c) {
            this.f88783c.notifyAll();
        }
        M();
        this.f88786f.r();
        this.f88794s.set(false);
        this.f88795v = false;
        tc0.b.a(this.H, new c());
    }

    public void M() {
        L();
        this.f88787g = -1;
        Handler handler = this.L;
        if (handler != null) {
            handler.removeMessages(15);
        }
    }

    public void N(final int timeoutSeconds) {
        if (this.L != null) {
            Message message = new Message();
            Bundle bundle = new Bundle();
            bundle.putInt("timeoutSeconds", timeoutSeconds);
            message.what = 15;
            message.setData(bundle);
            this.L.sendMessage(message);
        }
    }

    public void O(boolean enable) {
        this.f88785e.C(enable);
    }

    public int P() {
        return this.B;
    }

    public ObservableLong Q() {
        return this.f88797x;
    }

    public ArrayList<WeakReference<oc0.a>> R() {
        return this.H;
    }

    public boolean S() {
        return this.f88791p;
    }

    public boolean T() {
        return this.f88785e.j();
    }

    public ObservableBoolean U() {
        return this.f88794s;
    }

    public ObservableBoolean V() {
        return this.f88796w;
    }

    public void Y(boolean muteVolume) {
        this.f88786f.u(muteVolume);
    }

    public void Z(boolean useAec) {
        this.f88785e.z(useAec);
    }

    @Override // qa0.a
    public void a(YUVBuffer yuvBuffer) {
        this.f88785e.a(yuvBuffer);
    }

    public void a0(boolean isOn) {
        this.f88786f.n(isOn);
    }

    @Override // lc0.b
    public void b(String timestamp, String filePath) throws IOException {
        int iN0 = n0(timestamp, filePath);
        Bundle bundle = new Bundle();
        bundle.putInt("RecordDuration", iN0);
        bundle.putString("RecordFileUri", filePath);
        Message message = new Message();
        message.what = 7;
        message.setData(bundle);
        Handler handler = this.L;
        if (handler != null) {
            handler.sendMessage(message);
        }
    }

    public void b0(boolean isRunning) {
        this.f88785e.n(isRunning);
    }

    @Override // ic0.a
    public void c() {
        this.f88786f.c();
    }

    public void c0(byte[] rawData, int connectionType) {
        if (rawData == null || rawData.length == 0) {
            return;
        }
        int i11 = this.f88787g;
        if (i11 != -1 && i11 != connectionType) {
            v70.d.e("StreamDisplayClient", "cleanup: " + this.f88787g + " -> " + connectionType);
            H();
        }
        this.f88787g = connectionType;
        this.f88784d.B(rawData, rawData.length);
    }

    @Override // ic0.a
    public void d() {
        do {
            v70.d.e("StreamDisplayClient", "renderEngine.bufferSize: " + this.f88786f.b());
            this.f88785e.b();
            try {
                Thread.sleep(30L);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        } while (this.f88786f.b() != 0);
        v70.d.e("StreamDisplayClient", "drainBuffers");
        this.f88786f.c();
    }

    public void d0() {
        Handler handler = this.L;
        if (handler != null) {
            handler.sendEmptyMessage(1);
        }
    }

    @Override // lc0.b
    public void e(int errorCode, String timestamp, String filePath) throws IOException {
        if (errorCode != -1) {
            switch (errorCode) {
                case -3200005:
                case -3200004:
                case -3200003:
                    n0(timestamp, filePath);
                    break;
                case -3200002:
                case -3200001:
                    break;
                default:
                    errorCode = -1;
                    break;
            }
        }
        if (errorCode == -3200005 || this.L == null) {
            return;
        }
        Message message = new Message();
        Bundle bundle = new Bundle();
        bundle.putInt("error_code", errorCode);
        message.what = 8;
        message.setData(bundle);
        this.L.sendMessage(message);
    }

    public void e0() {
        this.f88792q = true;
        f0();
    }

    @Override // qa0.a
    public void f(int programId, String uri) {
        MutableLiveData<x40.f<String>> mutableLiveData = this.f88799z;
        if (mutableLiveData != null) {
            mutableLiveData.postValue(new x40.f<>(this.A));
            this.f88799z = null;
        }
    }

    @Override // qa0.a
    public void g(int programId, String uri) {
        MutableLiveData<x40.f<Pair<Bitmap, String>>> mutableLiveData = this.f88798y;
        if (mutableLiveData != null) {
            mutableLiveData.postValue(new x40.f<>(new Pair(null, uri)));
            this.f88798y = null;
            return;
        }
        Handler handler = this.L;
        if (handler != null) {
            handler.removeMessages(5);
            Message messageObtainMessage = this.L.obtainMessage(5);
            Bundle bundle = new Bundle();
            bundle.putString("snapShotUri", uri);
            messageObtainMessage.setData(bundle);
            this.L.sendMessage(messageObtainMessage);
            v70.d.c("StreamDisplayClient", "截图完成");
        }
    }

    public void g0(MutableLiveData<x40.f<String>> result) {
        this.f88799z = result;
        this.f88786f.B();
    }

    @Override // lc0.b
    public boolean h() {
        return true;
    }

    public void h0() {
        this.f88786f.B();
    }

    @Override // qa0.a
    public void i() {
        BasicConnInfo basicConnInfo;
        Handler handler = this.L;
        if (handler != null) {
            handler.removeMessages(2);
            this.L.sendEmptyMessage(2);
        }
        if (!this.f88793r || (basicConnInfo = StatInstance.getInstance().getBasicConnInfo(this.A, StatStreamType.PREVIEW)) == null) {
            return;
        }
        basicConnInfo.setDrawFrameTime(Long.valueOf(System.currentTimeMillis()));
    }

    public void i0(oc0.b panoramaCallback) {
        if (panoramaCallback != null) {
            for (int size = this.I.size() - 1; size >= 0; size--) {
                if (panoramaCallback.equals(this.I.get(size).get())) {
                    this.I.set(size, new WeakReference<>(null));
                    return;
                }
            }
        }
    }

    @Override // ic0.a
    public void j() {
        this.f88786f.e();
    }

    public void j0(oc0.a displayCommonCallback) {
        if (displayCommonCallback != null) {
            for (int size = this.H.size() - 1; size >= 0; size--) {
                if (displayCommonCallback.equals(this.H.get(size).get())) {
                    this.H.set(size, new WeakReference<>(null));
                    return;
                }
            }
        }
    }

    @Override // ic0.c
    public void k(YUVBuffer yuvBuffer, boolean isLiveStream) {
        this.f88786f.t(yuvBuffer, isLiveStream);
    }

    public void k0() {
        this.f88792q = false;
        synchronized (this.f88789k) {
            this.f88789k.notifyAll();
        }
        l0();
    }

    @Override // ic0.c
    public void m(StreamMediaData mediaData) {
        this.f88788i.h();
        this.f88788i.g(mediaData);
    }

    public void m0(BitStreamType bitStreamType) {
        this.f88786f.x(false);
        if (this.L != null) {
            Bundle bundle = new Bundle();
            bundle.putSerializable("STREAM_TYPE", bitStreamType);
            Message message = new Message();
            message.setData(bundle);
            message.what = 17;
            this.L.sendMessage(message);
        }
    }

    @Override // com.tplink.libtpdemux.tsdemux.b.InterfaceC0414b
    public void n(StreamMediaData esBuffer, int programID) {
        this.f88782b.offer(esBuffer);
        synchronized (this.f88783c) {
            this.f88783c.notifyAll();
        }
    }

    @Override // ic0.c
    public void o(AudioFrame audioFrame) {
        this.f88786f.y(audioFrame);
        this.f88788i.h();
        this.f88788i.f(audioFrame);
    }

    public void o0(boolean active) {
        this.f88791p = active;
    }

    @Override // ic0.b
    public void onPanoFailed(int errorCode, String msg) {
        Bundle bundle = new Bundle();
        bundle.putInt("PanoErrorCode", errorCode);
        bundle.putString("PanoErrorMsg", msg);
        Handler handler = this.L;
        if (handler != null) {
            Message messageObtainMessage = handler.obtainMessage(21);
            messageObtainMessage.setData(bundle);
            Handler handler2 = this.L;
            if (handler2 != null) {
                handler2.sendMessage(messageObtainMessage);
            }
        }
    }

    @Override // ic0.b
    public void onPanoProcess(int width, int height, int stride, float progress) {
        Bundle bundle = new Bundle();
        bundle.putInt("Width", width);
        bundle.putInt("Height", height);
        bundle.putInt("Stride", stride);
        bundle.putFloat("Progress", progress);
        Handler handler = this.L;
        if (handler != null) {
            Message messageObtainMessage = handler.obtainMessage(22);
            messageObtainMessage.setData(bundle);
            Handler handler2 = this.L;
            if (handler2 != null) {
                handler2.sendMessage(messageObtainMessage);
            }
        }
    }

    @Override // ic0.b
    public void onPanoSuccess(String imagePath, int angle, int width, int height, boolean isCapture) {
        Bundle bundle = new Bundle();
        bundle.putString("PanoImagePath", imagePath);
        bundle.putInt("PanoAngle", angle);
        bundle.putInt("PanoWidth", width);
        bundle.putInt("PanoHeight", height);
        bundle.putBoolean("PanoIsCapture", isCapture);
        Handler handler = this.L;
        if (handler != null) {
            Message messageObtainMessage = handler.obtainMessage(20);
            messageObtainMessage.setData(bundle);
            Handler handler2 = this.L;
            if (handler2 != null) {
                handler2.sendMessage(messageObtainMessage);
            }
        }
    }

    @Override // qa0.a
    public void onVisionScaleChanged(float scaleRadio) {
        if (this.L != null) {
            Bundle bundle = new Bundle();
            bundle.putFloat("VisionScale", scaleRadio);
            Message message = new Message();
            message.setData(bundle);
            message.what = 19;
            this.L.sendMessage(message);
        }
    }

    public void p0(int connectionType) {
        this.B = connectionType;
    }

    public void q0(boolean option) {
        this.f88786f.l(option);
    }

    public void r0(boolean disable) {
        this.f88786f.C(disable);
    }

    @Override // lc0.b
    public void recordProgress(long recordTime) {
        Bundle bundle = new Bundle();
        bundle.putLong("RecordTime", recordTime);
        Message message = new Message();
        message.what = 14;
        message.setData(bundle);
        Handler handler = this.L;
        if (handler != null) {
            handler.sendMessage(message);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f88791p = true;
        Handler handler = this.L;
        if (handler != null) {
            handler.sendEmptyMessage(1);
        }
        this.f88785e.h((m40.c.p() || m40.c.u(this.A)) ? false : true);
        while (this.f88791p) {
            try {
                if (this.f88792q) {
                    synchronized (this.f88789k) {
                        this.f88789k.wait();
                    }
                }
                if (this.f88782b.size() == 0) {
                    synchronized (this.f88783c) {
                        this.f88783c.wait();
                    }
                }
                StreamMediaData streamMediaData = (StreamMediaData) this.f88782b.take();
                if (streamMediaData != null) {
                    this.f88785e.f(streamMediaData);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    public void s0(boolean muteAudio) {
        this.f88786f.o(muteAudio);
    }

    public void t0(View.OnClickListener listener) {
        this.f88786f.w(listener);
    }

    public void u0(View.OnLongClickListener listener) {
        this.f88786f.k(listener);
    }

    public void v0(ViewGroup container) {
        this.f88786f.E(container);
    }

    @Override // r40.a
    public void w(int fps) {
        Bundle bundle = new Bundle();
        bundle.putInt("FramePerSecond", fps);
        Handler handler = this.L;
        if (handler != null) {
            Message messageObtainMessage = handler.obtainMessage(16);
            messageObtainMessage.setData(bundle);
            Handler handler2 = this.L;
            if (handler2 != null) {
                handler2.sendMessage(messageObtainMessage);
            }
        }
    }

    public void w0(boolean option) {
        this.f88786f.s(option);
    }

    public void x0() {
        this.f88786f.d();
    }

    public void y0(MutableLiveData<x40.f<Pair<Bitmap, String>>> result) {
        this.f88798y = result;
        this.f88786f.d();
    }

    public void z0(MutableLiveData<x40.f<Pair<Bitmap, String>>> result) {
        this.f88798y = result;
        this.f88786f.D();
    }

    @Override // ic0.c
    public void p(StreamMediaData mediaData) {
    }
}
