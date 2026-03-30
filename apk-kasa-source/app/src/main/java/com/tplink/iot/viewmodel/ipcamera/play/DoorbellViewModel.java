package com.tplink.iot.viewmodel.ipcamera.play;

import android.app.Application;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.kasa_android.R;
import com.tplink.libmediaapi.common.apicallback.DoubleTalkStreamCallback;
import com.tplink.libmediaapi.live.DummyMediaAPI;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtpappcommonmedia.bean.stream.BitStreamType;
import com.tplink.libtpappcommonmedia.exception.MediaException;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpstreampreconnect.bean.TalkMode;
import java.util.Locale;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class DoorbellViewModel extends AndroidViewModel {
    public ObservableField<String> A;
    public ObservableBoolean B;
    public ObservableBoolean H;
    public ObservableBoolean I;
    public ObservableField<Drawable> L;
    public ObservableField<String> M;
    private io.reactivex.disposables.a M1;
    public final ObservableBoolean P;
    public final ObservableBoolean Q;
    private j5 V1;
    private io.reactivex.disposables.b W;
    private Timer X;
    private long Y;
    public final MutableLiveData<p20.a<String>> Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f59079a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ALCameraDevice f59080b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public ObservableBoolean f59081b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private DoubleTalkStreamCallback f59082b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ObservableField<String> f59083c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ObservableField<String> f59084d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ObservableField<String> f59085e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ObservableBoolean f59086f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f59087g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f59088i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public ObservableBoolean f59089i1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ObservableField<String> f59090k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ObservableBoolean f59091o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ObservableField<Drawable> f59092p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final MutableLiveData<p20.a<Boolean>> f59093p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private boolean f59094p1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ObservableBoolean f59095q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ObservableBoolean f59096r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ObservableBoolean f59097s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ObservableBoolean f59098v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private boolean f59099v1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ObservableBoolean f59100w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public ObservableBoolean f59101x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    public final MutableLiveData<Boolean> f59102x1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ObservableBoolean f59103y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    public final MutableLiveData<p20.a<Boolean>> f59104y1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public ObservableBoolean f59105z;

    class a extends TimerTask {
        a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            long jCurrentTimeMillis = (System.currentTimeMillis() - DoorbellViewModel.this.Y) / 1000;
            DoorbellViewModel.this.f59085e.set(String.format(Locale.US, "%02d:%02d", Long.valueOf((jCurrentTimeMillis / 60) % 60), Long.valueOf(jCurrentTimeMillis % 60)));
        }
    }

    class b extends j5 {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ ze0.t e(Drawable drawable) throws Exception {
            DoorbellViewModel.this.f59092p.set(drawable);
            DoorbellViewModel.this.f59095q.set(true);
            DoorbellViewModel.this.f59096r.set(true);
            return ze0.q.f1(3L, TimeUnit.SECONDS).R0(jf0.a.c()).o0(bf0.a.a());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void f(Long l11) throws Exception {
            DoorbellViewModel.this.f59095q.set(false);
            DoorbellViewModel.this.f59096r.set(false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ ze0.t g(Drawable drawable) throws Exception {
            DoorbellViewModel doorbellViewModel = DoorbellViewModel.this;
            doorbellViewModel.X(doorbellViewModel.getApplication().getString(R.string.video_recording_saved));
            DoorbellViewModel.this.f59092p.set(drawable);
            DoorbellViewModel.this.f59095q.set(true);
            DoorbellViewModel.this.f59096r.set(true);
            return ze0.q.f1(3L, TimeUnit.SECONDS).o0(jf0.a.c());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void h(Long l11) throws Exception {
            DoorbellViewModel.this.f59095q.set(false);
            DoorbellViewModel.this.f59096r.set(false);
        }

        @Override // com.tplink.iot.viewmodel.ipcamera.play.j5, com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
        public void hideLoadingView() {
            super.hideLoadingView();
            DoorbellViewModel.this.B.set(true);
            DoorbellViewModel.this.f59101x.set(false);
            if (DoorbellViewModel.this.f59100w.get()) {
                return;
            }
            DoorbellViewModel.this.b0();
            DoorbellViewModel.this.f59103y.set(true);
            DoorbellViewModel.this.f59100w.set(true);
            if (DoorbellViewModel.this.f59094p1) {
                DoorbellViewModel.this.f59102x1.postValue(Boolean.TRUE);
            } else {
                DoorbellViewModel.this.f59102x1.postValue(Boolean.FALSE);
            }
            DoorbellViewModel.this.G();
        }

        @Override // com.tplink.iot.viewmodel.ipcamera.play.j5, com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
        public void onSnapshotComplete(String str) {
            super.onSnapshotComplete(str);
            if (!DoorbellViewModel.this.f59099v1) {
                DoorbellViewModel.this.Y(str);
                return;
            }
            if (a80.d.g(str)) {
                DoorbellViewModel doorbellViewModel = DoorbellViewModel.this;
                doorbellViewModel.X(doorbellViewModel.getApplication().getString(R.string.video_capture_saved));
                String strValueOf = String.valueOf(System.currentTimeMillis());
                DoorbellViewModel doorbellViewModel2 = DoorbellViewModel.this;
                doorbellViewModel2.Z(doorbellViewModel2.f59080b, strValueOf, str);
                DoorbellViewModel.this.M1.c(vo.d.d(DoorbellViewModel.this.getApplication(), str).P(new df0.l() { // from class: com.tplink.iot.viewmodel.ipcamera.play.v0
                    @Override // df0.l
                    public final Object apply(Object obj) {
                        return this.f59681a.e((Drawable) obj);
                    }
                }).M0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.w0
                    @Override // df0.g
                    public final void accept(Object obj) throws Exception {
                        this.f59687a.f((Long) obj);
                    }
                }));
            }
        }

        @Override // com.tplink.iot.viewmodel.ipcamera.play.j5, com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
        public void playFatalException(Exception exc) {
            super.playFatalException(exc);
            if ((exc instanceof MediaException) && ((MediaException) exc).getErrorCode() == -52405) {
                DoorbellViewModel doorbellViewModel = DoorbellViewModel.this;
                doorbellViewModel.A.set(doorbellViewModel.getApplication().getString(R.string.camera_too_many_user_tip));
            } else {
                DoorbellViewModel doorbellViewModel2 = DoorbellViewModel.this;
                doorbellViewModel2.A.set(doorbellViewModel2.getApplication().getString(R.string.live_display_error_hint));
            }
            DoorbellViewModel.this.B.set(false);
            DoorbellViewModel.this.H.set(false);
            DoorbellViewModel.this.n0(true);
        }

        @Override // com.tplink.iot.viewmodel.ipcamera.play.j5, com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
        public void recordFailed(int i11) {
            super.recordFailed(i11);
            if (i11 == -1) {
                DoorbellViewModel doorbellViewModel = DoorbellViewModel.this;
                doorbellViewModel.X(doorbellViewModel.getApplication().getString(R.string.record_error_video_damaged));
            }
            switch (i11) {
                case -3200004:
                    DoorbellViewModel doorbellViewModel2 = DoorbellViewModel.this;
                    doorbellViewModel2.X(doorbellViewModel2.getApplication().getString(R.string.live_video_record_insufficient_space_saved));
                    break;
                case -3200003:
                    DoorbellViewModel doorbellViewModel3 = DoorbellViewModel.this;
                    doorbellViewModel3.X(doorbellViewModel3.getApplication().getString(R.string.live_video_record_insufficient_space_saved));
                    break;
                case -3200002:
                    DoorbellViewModel doorbellViewModel4 = DoorbellViewModel.this;
                    doorbellViewModel4.X(doorbellViewModel4.getApplication().getString(R.string.live_video_record_insufficient_space));
                    break;
                case -3200001:
                    DoorbellViewModel doorbellViewModel5 = DoorbellViewModel.this;
                    doorbellViewModel5.X(doorbellViewModel5.getApplication().getString(R.string.live_video_record_too_short));
                    break;
                default:
                    DoorbellViewModel doorbellViewModel6 = DoorbellViewModel.this;
                    doorbellViewModel6.X(doorbellViewModel6.getApplication().getString(R.string.record_error_video_damaged));
                    break;
            }
        }

        @Override // com.tplink.iot.viewmodel.ipcamera.play.j5, com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
        public void recordProgress(long j11) {
            super.recordProgress(j11);
            DoorbellViewModel doorbellViewModel = DoorbellViewModel.this;
            doorbellViewModel.f59090k.set(doorbellViewModel.M(j11 / 1000));
        }

        @Override // com.tplink.iot.viewmodel.ipcamera.play.j5, com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
        public void recordStart() {
            super.recordStart();
            DoorbellViewModel.this.f59086f.set(true);
            DoorbellViewModel doorbellViewModel = DoorbellViewModel.this;
            doorbellViewModel.X(doorbellViewModel.getApplication().getString(R.string.video_play_recording));
            DoorbellViewModel doorbellViewModel2 = DoorbellViewModel.this;
            doorbellViewModel2.f59090k.set(doorbellViewModel2.M(0L));
        }

        @Override // com.tplink.iot.viewmodel.ipcamera.play.j5, com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
        public void recordStop() {
            super.recordStop();
            DoorbellViewModel.this.f59086f.set(false);
            DoorbellViewModel.this.f59090k.set(null);
        }

        @Override // com.tplink.iot.viewmodel.ipcamera.play.j5, com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
        public void recordSuccess(int i11, String str) {
            super.recordSuccess(i11, str);
            if (DoorbellViewModel.this.f59091o.get()) {
                DoorbellViewModel.this.f59091o.set(false);
                return;
            }
            if (i11 <= 0 || !a80.d.g(str)) {
                DoorbellViewModel doorbellViewModel = DoorbellViewModel.this;
                doorbellViewModel.X(doorbellViewModel.getApplication().getString(R.string.record_error_video_damaged));
            } else {
                DoorbellViewModel.this.M1.c(vo.d.d(DoorbellViewModel.this.getApplication(), str).o0(bf0.a.a()).P(new df0.l() { // from class: com.tplink.iot.viewmodel.ipcamera.play.t0
                    @Override // df0.l
                    public final Object apply(Object obj) {
                        return this.f59664a.g((Drawable) obj);
                    }
                }).o0(bf0.a.a()).M0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.u0
                    @Override // df0.g
                    public final void accept(Object obj) throws Exception {
                        this.f59672a.h((Long) obj);
                    }
                }));
            }
        }

        @Override // com.tplink.iot.viewmodel.ipcamera.play.j5, com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
        public void relayPreviewTimeLimit(int i11) {
            super.relayPreviewTimeLimit(i11);
        }

        @Override // com.tplink.iot.viewmodel.ipcamera.play.j5, com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
        public void showLoadingView() {
            super.showLoadingView();
            DoorbellViewModel.this.B.set(false);
            DoorbellViewModel.this.f59101x.set(true);
        }
    }

    class c implements DoubleTalkStreamCallback {
        c() {
        }

        @Override // com.tplink.libmediaapi.common.apicallback.DoubleTalkStreamCallback
        public void onDoubleTalkClose(String str) {
            DoorbellViewModel.this.H.set(false);
            DoorbellViewModel.this.I.set(false);
            DoorbellViewModel doorbellViewModel = DoorbellViewModel.this;
            doorbellViewModel.M.set(doorbellViewModel.getApplication().getString(R.string.voice_call_unable_to_connect));
            DummyMediaAPI.notifyAudioProcess(str, false);
        }

        @Override // com.tplink.libmediaapi.common.apicallback.DoubleTalkStreamCallback
        public void onDoubleTalkCreateFailure(String str, int i11) {
            DoorbellViewModel.this.H.set(false);
            DoorbellViewModel.this.I.set(false);
            DoorbellViewModel doorbellViewModel = DoorbellViewModel.this;
            doorbellViewModel.M.set(1 == i11 ? doorbellViewModel.getApplication().getString(R.string.voice_line_is_busy) : doorbellViewModel.getApplication().getString(R.string.voice_call_unable_to_connect));
            DummyMediaAPI.notifyAudioProcess(str, false);
        }

        @Override // com.tplink.libmediaapi.common.apicallback.DoubleTalkStreamCallback
        public void onDoubleTalkCreateSuccess(String str) {
            DoorbellViewModel.this.H.set(true);
            DoorbellViewModel.this.I.set(false);
            DoorbellViewModel.this.M.set("");
            DoorbellViewModel.this.f0(System.currentTimeMillis());
            DoorbellViewModel.this.j0();
            DummyMediaAPI.notifyAudioProcess(str, true);
        }

        @Override // com.tplink.libmediaapi.common.apicallback.DoubleTalkStreamCallback
        public void onDoubleTalkSendDataFailure(String str, int i11, Exception exc) {
            DoorbellViewModel.this.H.set(false);
            DoorbellViewModel.this.I.set(false);
            DoorbellViewModel doorbellViewModel = DoorbellViewModel.this;
            doorbellViewModel.M.set(doorbellViewModel.getApplication().getString(R.string.voice_call_unable_to_connect));
            DummyMediaAPI.notifyAudioProcess(str, false);
        }
    }

    public DoorbellViewModel(@NonNull Application application) {
        super(application);
        this.f59083c = new ObservableField<>("");
        this.f59084d = new ObservableField<>("");
        this.f59085e = new ObservableField<>("");
        this.f59086f = new ObservableBoolean(false);
        this.f59087g = 0L;
        this.f59088i = 0L;
        this.f59090k = new ObservableField<>();
        this.f59091o = new ObservableBoolean(false);
        this.f59092p = new ObservableField<>();
        this.f59095q = new ObservableBoolean(false);
        this.f59096r = new ObservableBoolean(false);
        this.f59097s = new ObservableBoolean(false);
        this.f59098v = new ObservableBoolean(false);
        this.f59100w = new ObservableBoolean(false);
        this.f59101x = new ObservableBoolean(true);
        this.f59103y = new ObservableBoolean(false);
        this.f59105z = new ObservableBoolean(false);
        this.A = new ObservableField<>("");
        this.B = new ObservableBoolean(false);
        this.H = new ObservableBoolean(false);
        this.I = new ObservableBoolean(false);
        this.L = new ObservableField<>();
        this.M = new ObservableField<>("");
        this.P = new ObservableBoolean(false);
        this.Q = new ObservableBoolean(false);
        this.Z = new MutableLiveData<>();
        this.f59093p0 = new MutableLiveData<>();
        this.f59081b1 = new ObservableBoolean(false);
        this.f59089i1 = new ObservableBoolean(false);
        this.f59094p1 = false;
        this.f59099v1 = false;
        this.f59102x1 = new MutableLiveData<>(Boolean.FALSE);
        this.f59104y1 = new MediatorLiveData();
        this.M1 = new io.reactivex.disposables.a();
        this.V1 = new b();
        this.f59082b2 = new c();
    }

    private void H(boolean z11) {
        this.P.set(z11);
        io.reactivex.disposables.b bVar = this.W;
        if (bVar != null && !bVar.isDisposed()) {
            this.W.dispose();
        }
        if (z11) {
            L();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String M(long j11) {
        String strValueOf;
        String strValueOf2;
        String strValueOf3;
        int i11 = (int) (j11 % 60);
        if (i11 < 10) {
            strValueOf = "0" + i11;
        } else {
            strValueOf = String.valueOf(i11);
        }
        int i12 = (int) ((j11 / 60) % 60);
        if (i12 < 10) {
            strValueOf2 = "0" + i12;
        } else {
            strValueOf2 = String.valueOf(i12);
        }
        int i13 = (int) (j11 / 3600);
        if (i13 < 10) {
            strValueOf3 = "0" + i13;
        } else {
            strValueOf3 = String.valueOf(i13);
        }
        return strValueOf3 + SSLClient.COLON + strValueOf2 + SSLClient.COLON + strValueOf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O(Boolean bool) throws Exception {
        qb0.a.d("DoorbellViewModel", "Trigger latent func timeout");
        this.P.set(false);
        this.f59104y1.postValue(new p20.a<>(Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P(Integer num) throws Exception {
        DummyMediaAPI.snapshot(this.f59079a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q(ViewGroup viewGroup, BitStreamType bitStreamType) {
        DummyMediaAPI.startLiveStreamDisplay(this.f59079a, viewGroup, bitStreamType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R(View view) {
        G();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean S(View view) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T(Long l11) throws Exception {
        this.f59101x.set(false);
        this.f59105z.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X(String str) {
        this.Z.postValue(new p20.a<>(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z(@Nullable ALCameraDevice aLCameraDevice, String str, String str2) {
        a80.d.D(aLCameraDevice, str, str2, -1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f0(long j11) {
        this.Y = j11;
    }

    private void i0() {
        DummyMediaAPI.startRecord(this.f59079a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j0() {
        if (this.X == null) {
            this.X = new Timer();
        }
        this.X.schedule(new a(), 0L, 1000L);
    }

    private void l0() {
        DummyMediaAPI.stopRecord(this.f59079a);
    }

    private void m0() {
        Timer timer = this.X;
        if (timer != null) {
            timer.cancel();
            this.X = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n0(boolean z11) {
        if (z11) {
            this.M1.c(ze0.q.f1(this.f59101x.get() ? 1L : 0L, TimeUnit.SECONDS).M0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.s0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f59656a.T((Long) obj);
                }
            }));
        } else {
            this.f59101x.set(true);
            this.f59105z.set(false);
        }
    }

    public void G() {
        H(!this.P.get());
    }

    public void I(String str) {
        this.f59098v.set(false);
        this.I.set(true);
        this.M.set(getApplication().getString(R.string.state_connection_mark));
        DummyMediaAPI.addDoubleTalkStreamCallback(this.f59079a, this.f59082b2);
        DummyMediaAPI.openDoubleTalkClient(this.f59079a, str);
    }

    public void J() {
        this.H.set(false);
        this.I.set(false);
        DummyMediaAPI.destroyDoubleTalkClient(this.f59079a);
        m0();
    }

    public void K() {
        io.reactivex.disposables.b bVar = this.W;
        if (bVar == null || bVar.isDisposed()) {
            return;
        }
        this.W.dispose();
        qb0.a.d("DoorbellViewModel", "Disable latent func timer");
    }

    public void L() {
        if (this.P.get()) {
            io.reactivex.disposables.b bVar = this.W;
            if (bVar == null || bVar.isDisposed()) {
                qb0.a.d("DoorbellViewModel", "Enable latent func timer");
                io.reactivex.disposables.b bVarM0 = ze0.q.h0(Boolean.FALSE).q(3L, TimeUnit.SECONDS).R0(jf0.a.c()).o0(bf0.a.a()).M0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.q0
                    @Override // df0.g
                    public final void accept(Object obj) throws Exception {
                        this.f59642a.O((Boolean) obj);
                    }
                });
                this.W = bVarM0;
                this.M1.c(bVarM0);
            }
        }
    }

    public boolean N() {
        return this.I.get() || this.H.get();
    }

    public void U() {
        this.f59097s.set(!r0.get());
        DummyMediaAPI.muteAudio(this.f59079a, this.f59097s.get());
    }

    public void V() {
        this.f59098v.set(!r0.get());
        DummyMediaAPI.muteRecordAudio(this.f59079a, this.f59098v.get());
    }

    public void W() {
        I(TalkMode.AEC);
    }

    public void Y(String str) {
        String strJ = w10.e.j(this.f59079a);
        if (!TextUtils.isEmpty(strJ)) {
            a80.d.s(strJ);
            w10.e.x(this.f59079a, "");
        }
        w10.e.x(this.f59079a, str);
    }

    public void a0() {
        this.f59099v1 = true;
        DummyMediaAPI.snapshot(this.f59079a);
    }

    public void b0() {
        this.f59099v1 = false;
        ze0.q.h0(1).q(1L, TimeUnit.SECONDS).G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.r0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f59649a.P((Integer) obj);
            }
        }).L0();
    }

    public void c0(boolean z11) {
        this.f59094p1 = z11;
    }

    public void d0(Drawable drawable) {
        this.L.set(drawable);
    }

    public void e0(String str) {
        this.f59079a = str;
        ALCameraDevice cameraDevice = TPIoTClientManager.Y0(str).getCameraDevice();
        this.f59080b = cameraDevice;
        if (cameraDevice != null) {
            this.f59084d.set(cameraDevice.getDeviceAlias());
        }
    }

    public void g0(int i11, int i12) {
        DummyMediaAPI.setMaxVolume(this.f59079a, i11);
        DummyMediaAPI.setVolume(this.f59079a, i12);
    }

    public void h0(final ViewGroup viewGroup) {
        n0(false);
        n40.a.a(this.f59079a, new w70.a() { // from class: com.tplink.iot.viewmodel.ipcamera.play.n0
            @Override // w70.a
            public final void a(Object obj) {
                this.f59618a.Q(viewGroup, (BitStreamType) obj);
            }
        });
        DummyMediaAPI.setOnSurfaceClickListener(this.f59079a, new View.OnClickListener() { // from class: com.tplink.iot.viewmodel.ipcamera.play.o0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f59627a.R(view);
            }
        });
        DummyMediaAPI.setOnSurfaceLongClickListener(this.f59079a, new View.OnLongClickListener() { // from class: com.tplink.iot.viewmodel.ipcamera.play.p0
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return DoorbellViewModel.S(view);
            }
        });
        DummyMediaAPI.addSteamDisplayCommonCallback(this.f59079a, this.V1);
    }

    public void k0() {
        DummyMediaAPI.stopDisplay(this.f59079a);
        DummyMediaAPI.removeSteamDisplayCommonCallback(this.f59079a, this.V1);
    }

    public void o0() {
        if (this.f59086f.get()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f59087g = jCurrentTimeMillis;
            if (jCurrentTimeMillis - this.f59088i < 1500) {
                return;
            }
            l0();
            return;
        }
        if (!a80.d.y()) {
            X(getApplication().getString(R.string.live_video_record_insufficient_space));
            return;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        this.f59088i = jCurrentTimeMillis2;
        if (jCurrentTimeMillis2 - this.f59087g < 1500) {
            return;
        }
        i0();
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.M1.e();
    }
}
