package md0;

import ab0.x;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Pair;
import android.view.ViewGroup;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableLong;
import androidx.lifecycle.MutableLiveData;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.libtpappcommonmedia.bean.renderer.AudioFrame;
import com.tplink.libtpappcommonmedia.bean.renderer.YUVBuffer;
import com.tplink.libtpappcommonmedia.bean.stream.BitStreamType;
import com.tplink.libtpappcommonmedia.bean.stream.DataFormat;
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
import java.util.List;
import s70.o;
import s70.t;

/* JADX INFO: compiled from: VodStreamDisplayClient.java */
/* JADX INFO: loaded from: classes6.dex */
public class l implements qa0.b, lc0.b, ic0.c, ic0.a, b.InterfaceC0414b, r40.b, r40.a, Runnable {
    private final String A;
    private int B;
    private long H;
    private q40.b L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ESBufferQueue<StreamMediaData> f82793b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.tplink.libtpdemux.tsdemux.b f82795d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final hc0.d f82796e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final pa0.a f82797f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final jc0.a f82798g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private BitStreamType f82800k;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private MutableLiveData<x40.f<Pair<Bitmap, String>>> f82809y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private MutableLiveData<x40.f<String>> f82810z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f82792a = "VodStreamDisplayClient";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f82794c = new Object();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Object f82799i = new Object();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f82801o = 1.0f;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f82802p = 1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f82803q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private volatile boolean f82804r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f82805s = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final ObservableBoolean f82806v = new ObservableBoolean();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final ObservableBoolean f82807w = new ObservableBoolean(false);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final ObservableLong f82808x = new ObservableLong(0);
    private final ArrayList<WeakReference<oc0.a>> I = new ArrayList<>();
    private Handler M = new a(Looper.getMainLooper());

    /* JADX INFO: compiled from: VodStreamDisplayClient.java */
    class a extends Handler {
        a(Looper arg0) {
            super(arg0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void r(final BitStreamType bitStreamType, final boolean success, final int errorCode, oc0.a commonCallback) {
            commonCallback.changeVideoBitStreamType(l.this.A, bitStreamType, success, errorCode);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void t(final int fps, oc0.a commonCallback) {
            commonCallback.framePerSecond(l.this.A, fps);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            super.handleMessage(msg);
            switch (msg.what) {
                case 1:
                    l.this.f82805s = true;
                    l.this.f82806v.set(false);
                    tc0.b.a(l.this.I, new s70.e());
                    break;
                case 2:
                    l.this.f82806v.set(true);
                    if (l.this.f82805s) {
                        l.this.f82805s = false;
                    }
                    tc0.b.a(l.this.I, new t());
                    break;
                case 4:
                    l.this.q0();
                    l.this.f82806v.set(false);
                    final Exception exc = (Exception) msg.getData().getSerializable("Exception");
                    tc0.b.a(l.this.I, new w70.a() { // from class: md0.d
                        @Override // w70.a
                        public final void a(Object obj) {
                            ((oc0.a) obj).playFatalException(exc);
                        }
                    });
                    break;
                case 5:
                    final String string = msg.getData().getString("snapShotUri");
                    tc0.b.a(l.this.I, new w70.a() { // from class: md0.f
                        @Override // w70.a
                        public final void a(Object obj) {
                            ((oc0.a) obj).onSnapshotComplete(string);
                        }
                    });
                    break;
                case 6:
                    long j11 = msg.getData().getLong("vodPlayProgress");
                    if (l.this.L != null) {
                        l.this.L.showDisplayProgress(j11);
                    }
                    break;
                case 7:
                    final int i11 = msg.getData().getInt("RecordDuration");
                    final String string2 = msg.getData().getString("RecordFileUri");
                    tc0.b.a(l.this.I, new w70.a() { // from class: md0.g
                        @Override // w70.a
                        public final void a(Object obj) {
                            ((oc0.a) obj).recordSuccess(i11, string2);
                        }
                    });
                    break;
                case 8:
                    l.this.q0();
                    final int i12 = msg.getData().getInt("error_code");
                    tc0.b.a(l.this.I, new w70.a() { // from class: md0.h
                        @Override // w70.a
                        public final void a(Object obj) {
                            ((oc0.a) obj).recordFailed(i12);
                        }
                    });
                    break;
                case 10:
                    if (!l.this.f82805s) {
                        final float f11 = msg.getData().getFloat("NetworkSpeed");
                        tc0.b.a(l.this.I, new w70.a() { // from class: md0.j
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
                        l.this.f82800k = BitStreamType.fromString(string3);
                    } else {
                        n40.a.e(l.this.A, l.this.f82800k);
                    }
                    final BitStreamType bitStreamTypeFromString = BitStreamType.fromString(string3);
                    tc0.b.a(l.this.I, new w70.a() { // from class: md0.k
                        @Override // w70.a
                        public final void a(Object obj) {
                            this.f82788a.r(bitStreamTypeFromString, z11, i13, (oc0.a) obj);
                        }
                    });
                    break;
                case 12:
                    if (l.this.L != null) {
                        l.this.L.vodPlayRate(msg.getData().getBoolean(FirebaseAnalytics.Param.SUCCESS), msg.getData().getFloat("rate"));
                    }
                    break;
                case 13:
                    if (l.this.L != null) {
                        l.this.L.vodSeekTime(msg.getData().getBoolean(FirebaseAnalytics.Param.SUCCESS));
                    }
                    break;
                case 14:
                    final long j12 = msg.getData().getLong("RecordTime");
                    l.this.f82808x.set(j12 / 1000);
                    tc0.b.a(l.this.I, new w70.a() { // from class: md0.i
                        @Override // w70.a
                        public final void a(Object obj) {
                            ((oc0.a) obj).recordProgress(j12);
                        }
                    });
                    break;
                case 15:
                    final int i14 = msg.getData().getInt("timeoutSeconds");
                    tc0.b.a(l.this.I, new w70.a() { // from class: md0.b
                        @Override // w70.a
                        public final void a(Object obj) {
                            ((oc0.a) obj).relayPreviewTimeLimit(i14);
                        }
                    });
                    l.this.f82806v.set(false);
                    break;
                case 16:
                    final int i15 = msg.getData().getInt("FramePerSecond");
                    tc0.b.a(l.this.I, new w70.a() { // from class: md0.c
                        @Override // w70.a
                        public final void a(Object obj) {
                            this.f82778a.t(i15, (oc0.a) obj);
                        }
                    });
                    break;
                case 17:
                    final BitStreamType bitStreamType = (BitStreamType) msg.getData().getSerializable("STREAM_TYPE");
                    tc0.b.a(l.this.I, new w70.a() { // from class: md0.e
                        @Override // w70.a
                        public final void a(Object obj) {
                            ((oc0.a) obj).retryResolutions(bitStreamType);
                        }
                    });
                    break;
                case 18:
                    tc0.b.a(l.this.I, new o());
                    break;
            }
        }
    }

    public l(String deviceIdMD5) {
        this.A = deviceIdMD5;
        n40.a.a(deviceIdMD5, new w70.a() { // from class: md0.a
            @Override // w70.a
            public final void a(Object obj) {
                this.f82776a.S((BitStreamType) obj);
            }
        });
        this.B = -1;
        this.f82793b = new ESBufferQueue<>();
        com.tplink.libtpdemux.tsdemux.b bVar = new com.tplink.libtpdemux.tsdemux.b();
        this.f82795d = bVar;
        bVar.E(this);
        hc0.d dVarA = hc0.a.a();
        this.f82796e = dVarA;
        dVarA.v(3);
        dVarA.v(1);
        dVarA.v(2);
        dVarA.o(this);
        dVarA.m(this);
        dVarA.t(this);
        dVarA.p(this);
        dVarA.i(m40.c.A(deviceIdMD5));
        dVarA.x(m40.c.z(deviceIdMD5));
        pa0.h hVar = new pa0.h(deviceIdMD5);
        this.f82797f = hVar;
        hVar.h(this);
        jc0.a aVar = new jc0.a();
        this.f82798g = aVar;
        aVar.k(this);
    }

    private void D() {
        this.f82798g.a();
    }

    private int G() {
        float f11 = this.f82801o;
        if (f11 <= 2.0f) {
            return 200;
        }
        if (f11 <= 4.0f) {
            return 400;
        }
        return f11 <= 8.0f ? 600 : 800;
    }

    private void I() {
        this.f82798g.c();
    }

    private void L(AudioFrame audioFrame) {
        this.f82798g.f(audioFrame);
    }

    private void M(StreamMediaData mediaData) {
        this.f82798g.g(mediaData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S(BitStreamType resolution) {
        this.f82800k = resolution;
    }

    private void W() {
        this.f82797f.A();
    }

    private void X() {
        this.f82798g.j();
    }

    private void a0() {
        this.f82797f.q();
    }

    private int b0(String timestamp, final String filePath) throws IOException {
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

    private void m0() {
        this.f82798g.l();
    }

    private void p0() {
        this.f82798g.m();
    }

    @Override // r40.b
    public void A(float kBs) {
        if (this.M != null) {
            Bundle bundle = new Bundle();
            bundle.putFloat("NetworkSpeed", kBs);
            Handler handler = this.M;
            if (handler != null) {
                Message messageObtainMessage = handler.obtainMessage(10);
                messageObtainMessage.setData(bundle);
                Handler handler2 = this.M;
                if (handler2 != null) {
                    handler2.sendMessage(messageObtainMessage);
                }
            }
        }
    }

    public void C(oc0.a displayCallback) {
        if (displayCallback != null) {
            for (int size = this.I.size() - 1; size >= 0; size--) {
                oc0.a aVar = this.I.get(size).get();
                if (aVar != null && aVar.equals(displayCallback)) {
                    return;
                }
            }
            this.I.add(new WeakReference<>(displayCallback));
        }
    }

    public void E() {
        this.f82793b.clear();
        this.f82795d.D();
        this.f82796e.clear();
        this.f82797f.clear();
        this.H = 0L;
    }

    public void F() {
        this.I.clear();
    }

    public void H() {
        this.f82803q = false;
        Handler handler = this.M;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.M = null;
        this.f82793b.clear();
        this.f82793b.offer(StreamMediaData.factorLastItem());
        synchronized (this.f82794c) {
            this.f82794c.notifyAll();
        }
        J();
        this.f82797f.r();
        this.f82806v.set(false);
        tc0.b.a(this.I, new s70.c());
    }

    public void J() {
        this.f82795d.D();
        this.f82795d.C();
        this.f82796e.destroy();
        this.f82797f.reset();
        q0();
        I();
        Handler handler = this.M;
        if (handler != null) {
            handler.removeMessages(15);
        }
    }

    public void K(final int timeoutSeconds) {
        if (this.M != null) {
            Message message = new Message();
            Bundle bundle = new Bundle();
            bundle.putInt("timeoutSeconds", timeoutSeconds);
            message.what = 15;
            message.setData(bundle);
            this.M.sendMessage(message);
        }
    }

    public int N() {
        return this.B;
    }

    public long O() {
        return this.H;
    }

    public boolean P() {
        return this.f82803q;
    }

    public boolean Q() {
        return this.f82797f.F();
    }

    public ObservableBoolean R() {
        return this.f82806v;
    }

    public void T(byte[] rawData) {
        if (rawData == null || rawData.length == 0) {
            return;
        }
        this.f82795d.B(rawData, rawData.length);
    }

    public void U() {
        this.f82796e.g();
        StreamMediaData streamMediaDataFactorLastItem = StreamMediaData.factorLastItem();
        streamMediaDataFactorLastItem.format = DataFormat.VOD_STREAM_FINISH;
        this.f82793b.offer(streamMediaDataFactorLastItem);
        synchronized (this.f82794c) {
            this.f82794c.notifyAll();
        }
    }

    public void V() {
        this.f82804r = true;
        W();
    }

    public void Y() {
        this.f82802p = 1;
        this.f82801o = 1.0f;
        this.f82797f.m(1);
    }

    public void Z() {
        this.f82804r = false;
        synchronized (this.f82799i) {
            this.f82799i.notifyAll();
        }
        a0();
    }

    @Override // qa0.a
    public void a(YUVBuffer yuvBuffer) {
        this.f82796e.a(yuvBuffer);
    }

    @Override // lc0.b
    public void b(String timestamp, String filePath) throws IOException {
        int iB0 = b0(timestamp, filePath);
        Bundle bundle = new Bundle();
        bundle.putInt("RecordDuration", iB0);
        bundle.putString("RecordFileUri", filePath);
        Message message = new Message();
        message.what = 7;
        message.setData(bundle);
        Handler handler = this.M;
        if (handler != null) {
            handler.sendMessage(message);
        }
    }

    @Override // ic0.a
    public void c() {
        this.f82797f.c();
    }

    public void c0(boolean active) {
        this.f82803q = active;
    }

    @Override // ic0.a
    public void d() {
        if (!Q()) {
            long j11 = (long) (this.f82801o * 30.0f);
            do {
                v70.d.e("VodStreamDisplayClient", "renderEngine.bufferSize: " + this.f82797f.b());
                this.f82796e.b();
                try {
                    Thread.sleep(j11);
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            } while (this.f82797f.b() != 0);
            v70.d.e("VodStreamDisplayClient", "drainBuffers");
            if (this.f82796e.B()) {
                l(this.f82796e.y());
            }
        }
        this.f82797f.c();
    }

    public void d0(int connectionType) {
        this.B = connectionType;
    }

    @Override // lc0.b
    public void e(int errorCode, String timestamp, String filePath) throws IOException {
        if (errorCode != -1) {
            switch (errorCode) {
                case -3200005:
                case -3200004:
                case -3200003:
                    b0(timestamp, filePath);
                    break;
                case -3200002:
                case -3200001:
                    break;
                default:
                    errorCode = -1;
                    break;
            }
        }
        if (errorCode == -3200005 || this.M == null) {
            return;
        }
        Message message = new Message();
        Bundle bundle = new Bundle();
        bundle.putInt("error_code", errorCode);
        message.what = 8;
        message.setData(bundle);
        this.M.sendMessage(message);
    }

    public void e0(boolean disable) {
        this.f82797f.C(disable);
    }

    @Override // qa0.a
    public void f(int programId, String uri) {
        MutableLiveData<x40.f<String>> mutableLiveData = this.f82810z;
        if (mutableLiveData != null) {
            mutableLiveData.postValue(new x40.f<>(this.A));
            this.f82810z = null;
        }
    }

    public void f0(boolean muteAudio) {
        this.f82797f.o(muteAudio);
    }

    @Override // qa0.a
    public void g(int programId, String uri) {
        MutableLiveData<x40.f<Pair<Bitmap, String>>> mutableLiveData = this.f82809y;
        if (mutableLiveData != null) {
            mutableLiveData.postValue(new x40.f<>(new Pair(null, uri)));
            this.f82809y = null;
            return;
        }
        Handler handler = this.M;
        if (handler != null) {
            handler.removeMessages(5);
            Message messageObtainMessage = this.M.obtainMessage(5);
            Bundle bundle = new Bundle();
            bundle.putString("snapShotUri", uri);
            messageObtainMessage.setData(bundle);
            this.M.sendMessage(messageObtainMessage);
            v70.d.c("VodStreamDisplayClient", "截图完成");
        }
    }

    public void g0(float vodPlayRate) {
        this.f82801o = vodPlayRate;
        if (vodPlayRate < 1.0f) {
            this.f82801o = 1.0f;
        } else if (vodPlayRate > 16.0f) {
            this.f82801o = 16.0f;
        }
        int i11 = (int) (1.0f / vodPlayRate);
        this.f82802p = i11;
        if (i11 <= 0) {
            this.f82802p = 1;
        } else if (i11 > 16) {
            this.f82802p = 16;
        }
        this.f82797f.m(this.f82802p);
        D();
    }

    @Override // lc0.b
    public boolean h() {
        return this.f82801o == 1.0f && this.f82802p == 1;
    }

    public void h0(ViewGroup container) {
        this.f82797f.E(container);
    }

    @Override // qa0.a
    public void i() {
        BasicConnInfo basicConnInfo;
        Handler handler = this.M;
        if (handler != null) {
            handler.removeMessages(2);
            this.M.sendEmptyMessage(2);
        }
        if (!this.f82805s || (basicConnInfo = StatInstance.getInstance().getBasicConnInfo(this.A, StatStreamType.PLAYBACK)) == null) {
            return;
        }
        basicConnInfo.setDrawFrameTime(Long.valueOf(System.currentTimeMillis()));
    }

    public void i0(q40.b vodStreamDisplayCallback) {
        this.L = vodStreamDisplayCallback;
    }

    @Override // ic0.a
    public void j() {
        this.f82797f.e();
    }

    public void j0() {
        this.f82797f.d();
    }

    @Override // ic0.c
    public void k(YUVBuffer yuvBuffer, boolean isLiveStream) {
        this.f82797f.z(yuvBuffer, isLiveStream, this.f82802p);
    }

    public void k0(MutableLiveData<x40.f<Pair<Bitmap, String>>> result) {
        this.f82809y = result;
        this.f82797f.d();
    }

    @Override // qa0.b
    public void l(long playtimeMs) {
        if (playtimeMs > 0) {
            if (this.f82804r) {
                Handler handler = this.M;
                if (handler != null) {
                    handler.removeMessages(6);
                }
            } else {
                this.H = playtimeMs;
                Handler handler2 = this.M;
                if (handler2 != null) {
                    handler2.removeMessages(6);
                    Message messageObtainMessage = this.M.obtainMessage(6);
                    Bundle bundle = new Bundle();
                    bundle.putLong("vodPlayProgress", playtimeMs);
                    messageObtainMessage.setData(bundle);
                    this.M.sendMessage(messageObtainMessage);
                }
            }
        }
        if (this.f82796e.B()) {
            v70.d.e("VodStreamDisplayClient", "buffer " + this.f82797f.b() + " vodPlayRate " + this.f82801o + " time " + (this.f82796e.y() - playtimeMs));
            if (this.f82797f.b() == 0) {
                q0();
                Handler handler3 = this.M;
                if (handler3 != null) {
                    handler3.removeMessages(18);
                    this.M.sendEmptyMessageDelayed(18, G());
                }
            }
        }
    }

    public void l0(MutableLiveData<x40.f<Pair<Bitmap, String>>> result) {
        this.f82809y = result;
        this.f82797f.D();
    }

    @Override // ic0.c
    public void m(StreamMediaData mediaData) {
        D();
        X();
        M(mediaData);
    }

    @Override // com.tplink.libtpdemux.tsdemux.b.InterfaceC0414b
    public void n(StreamMediaData esBuffer, int programID) {
        List<vc0.e> listV0;
        if (!Q() && this.f82793b.size() > 300 && (listV0 = x.P0().V0(this.A)) != null) {
            for (vc0.e eVar : listV0) {
                if (eVar != null) {
                    eVar.G();
                }
            }
        }
        this.f82793b.offer(esBuffer);
        synchronized (this.f82794c) {
            this.f82794c.notifyAll();
        }
    }

    public void n0() {
        this.f82797f.x(true);
        List<vc0.e> listV0 = x.P0().V0(this.A);
        if (listV0 != null) {
            for (vc0.e eVar : listV0) {
                if (eVar != null) {
                    eVar.H();
                }
            }
        }
    }

    @Override // ic0.c
    public void o(AudioFrame audioFrame) {
        if (h()) {
            this.f82797f.y(audioFrame);
        }
        D();
        X();
        L(audioFrame);
    }

    public void o0() {
        if (this.f82807w.get()) {
            return;
        }
        this.f82807w.set(true);
        if (this.f82806v.get()) {
            tc0.b.a(this.I, new s70.b());
            D();
            m0();
            v70.d.c("VodStreamDisplayClient", "device " + this.A + " start record");
        }
    }

    public void q0() {
        if (this.f82807w.get()) {
            this.f82807w.set(false);
            p0();
            v70.d.c("VodStreamDisplayClient", "device " + this.A + " stop record");
            tc0.b.a(this.I, new s70.d());
        }
    }

    public void r0(Exception e11) {
        v70.d.j("VodStreamDisplayClient");
        if (e11 == null) {
            e11 = new Exception("UnKnown Exception!");
        }
        if (this.M != null) {
            Bundle bundle = new Bundle();
            bundle.putSerializable("Exception", e11);
            Message message = new Message();
            message.setData(bundle);
            message.what = 4;
            this.M.sendMessage(message);
            E();
        }
    }

    @Override // lc0.b
    public void recordProgress(long recordTime) {
        Bundle bundle = new Bundle();
        bundle.putLong("RecordTime", recordTime);
        Message message = new Message();
        message.what = 14;
        message.setData(bundle);
        Handler handler = this.M;
        if (handler != null) {
            handler.sendMessage(message);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        List<vc0.e> listV0;
        this.f82803q = true;
        Handler handler = this.M;
        if (handler != null) {
            handler.sendEmptyMessage(1);
        }
        this.f82796e.h((m40.c.p() || m40.c.u(this.A)) ? false : true);
        while (this.f82803q) {
            try {
                if (this.f82804r) {
                    synchronized (this.f82799i) {
                        this.f82799i.wait();
                    }
                }
                if (!this.f82796e.B() && this.f82793b.size() < 150 && (listV0 = x.P0().V0(this.A)) != null) {
                    for (vc0.e eVar : listV0) {
                        if (eVar != null) {
                            eVar.H();
                        }
                    }
                }
                if (this.f82793b.size() == 0) {
                    synchronized (this.f82794c) {
                        this.f82794c.wait();
                    }
                }
                StreamMediaData streamMediaData = (StreamMediaData) this.f82793b.take();
                if (streamMediaData != null) {
                    this.f82796e.f(streamMediaData);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    public void s0(boolean success, float rate) {
        this.f82797f.x(false);
        g0(rate);
        if (this.M != null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean(FirebaseAnalytics.Param.SUCCESS, success);
            bundle.putFloat("rate", rate);
            Message messageObtainMessage = this.M.obtainMessage(12);
            messageObtainMessage.setData(bundle);
            this.M.sendMessage(messageObtainMessage);
            this.M.removeMessages(2);
            this.M.sendEmptyMessageDelayed(2, 3000L);
        }
    }

    public void t0() {
        this.f82797f.x(false);
    }

    public void u0(long startTime) {
        this.f82797f.x(false);
        Handler handler = this.M;
        if (handler != null) {
            handler.removeMessages(2);
            this.M.sendEmptyMessage(1);
        }
    }

    public void v0(boolean success) {
        this.f82797f.x(false);
        if (this.M != null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean(FirebaseAnalytics.Param.SUCCESS, success);
            Message messageObtainMessage = this.M.obtainMessage(13);
            messageObtainMessage.setData(bundle);
            this.M.sendMessage(messageObtainMessage);
            this.M.removeMessages(2);
            this.M.sendEmptyMessageDelayed(2, 3000L);
        }
    }

    @Override // r40.a
    public void w(int fps) {
        Bundle bundle = new Bundle();
        bundle.putInt("FramePerSecond", fps);
        Handler handler = this.M;
        if (handler != null) {
            Message messageObtainMessage = handler.obtainMessage(16);
            messageObtainMessage.setData(bundle);
            Handler handler2 = this.M;
            if (handler2 != null) {
                handler2.sendMessage(messageObtainMessage);
            }
        }
    }

    @Override // qa0.a
    public void onVisionScaleChanged(float scaleRadio) {
    }

    @Override // ic0.c
    public void p(StreamMediaData mediaData) {
    }
}
