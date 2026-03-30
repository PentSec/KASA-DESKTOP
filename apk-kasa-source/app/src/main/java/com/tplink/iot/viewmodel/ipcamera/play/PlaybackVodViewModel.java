package com.tplink.iot.viewmodel.ipcamera.play;

import android.app.Application;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.tplink.kasa_android.R;
import com.tplink.libmediaapi.common.apicallback.SimpleStreamNotificationCallback;
import com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback;
import com.tplink.libmediaapi.vod.VodMediaAPI;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.model.SdCardStatus;
import com.tplink.libtpappcommonmedia.bean.stream.BitStreamType;
import com.tplink.libtpappcommonmedia.exception.MediaException;
import com.tplink.libtpcommonstream.stream.control.notification.StreamStatus;
import java.util.Formatter;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class PlaybackVodViewModel extends AndroidViewModel implements StreamDisplayCommonCallback {
    private long A;
    private long B;
    public final ObservableBoolean H;
    public final ObservableBoolean I;
    public final ObservableField<VodPlayRate> L;
    public final ObservableField<String> M;
    private boolean P;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private PlaybackMainViewModel f59326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private PlayBackControlViewModel f59327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f59328c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ObservableBoolean f59329d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ObservableBoolean f59330e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ObservableBoolean f59331f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ObservableBoolean f59332g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ObservableBoolean f59333i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ObservableBoolean f59334k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ObservableBoolean f59335o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ObservableField<Drawable> f59336p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ObservableField<Drawable> f59337q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ObservableField<String> f59338r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ObservableBoolean f59339s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ObservableBoolean f59340v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ObservableBoolean f59341w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private io.reactivex.disposables.a f59342x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ObservableBoolean f59343y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public ObservableField<String> f59344z;

    class a extends SimpleStreamNotificationCallback {
        a() {
        }

        @Override // com.tplink.libmediaapi.common.apicallback.SimpleStreamNotificationCallback, com.tplink.libmediaapi.common.apicallback.StreamNotificationCallback
        public void onReceiveStreamFinish(String str, String str2) {
            VodMediaAPI.releaseStream(str);
            VodMediaAPI.disableRelayTimer();
        }

        @Override // com.tplink.libmediaapi.common.apicallback.SimpleStreamNotificationCallback, com.tplink.libmediaapi.common.apicallback.StreamNotificationCallback
        public void onReceiveStreamStatus(String str, StreamStatus streamStatus) {
            if ("finished".equalsIgnoreCase(streamStatus.getStatus())) {
                VodMediaAPI.releaseStream(str);
                VodMediaAPI.disableRelayTimer();
            }
        }
    }

    public PlaybackVodViewModel(@NonNull Application application, TPCameraDeviceContext tPCameraDeviceContext) {
        super(application);
        this.f59341w = new ObservableBoolean(false);
        this.f59342x = new io.reactivex.disposables.a();
        this.A = 0L;
        this.B = 0L;
        this.H = new ObservableBoolean(true);
        this.I = new ObservableBoolean(false);
        VodPlayRate vodPlayRate = VodPlayRate.RATE_1_1;
        this.L = new ObservableField<>(vodPlayRate);
        this.M = new ObservableField<>(vodPlayRate.getDisplayValue());
        this.P = false;
        u();
    }

    private void A(@Nullable ALCameraDevice aLCameraDevice, String str, String str2) {
        a80.d.D(aLCameraDevice, str, str2, -1);
    }

    private void F() {
        VodMediaAPI.startRecord(this.f59328c);
    }

    private void G() {
        VodMediaAPI.stopRecord(this.f59328c);
    }

    private String t(long j11) {
        Formatter formatter = new Formatter();
        formatter.format("%02d:%02d:%02d", Integer.valueOf((int) (j11 / 3600)), Integer.valueOf((int) ((j11 / 60) % 60)), Integer.valueOf((int) (j11 % 60)));
        return formatter.toString();
    }

    private void u() {
        this.f59329d = new ObservableBoolean(true);
        this.f59330e = new ObservableBoolean(false);
        this.f59331f = new ObservableBoolean(false);
        this.f59332g = new ObservableBoolean(false);
        this.f59333i = new ObservableBoolean(false);
        this.f59334k = new ObservableBoolean(false);
        this.f59335o = new ObservableBoolean(false);
        this.f59336p = new ObservableField<>();
        this.f59337q = new ObservableField<>();
        this.f59338r = new ObservableField<>();
        this.f59339s = new ObservableBoolean(false);
        this.f59340v = new ObservableBoolean(false);
        this.f59343y = new ObservableBoolean(false);
        this.f59344z = new ObservableField<>();
        this.A = 0L;
        this.B = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t v(Drawable drawable) throws Exception {
        this.f59337q.set(drawable);
        this.f59339s.set(true);
        this.f59340v.set(true);
        return ze0.q.f1(3L, TimeUnit.SECONDS).R0(jf0.a.c()).o0(bf0.a.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w(Long l11) throws Exception {
        this.f59339s.set(false);
        this.f59340v.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t y(int i11, Drawable drawable) throws Exception {
        this.f59326a.L(getApplication().getString(R.string.video_recording_saved));
        this.f59338r.set(t(i11));
        this.f59337q.set(drawable);
        this.f59339s.set(true);
        this.f59340v.set(true);
        return ze0.q.f1(3L, TimeUnit.SECONDS).o0(jf0.a.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z(Long l11) throws Exception {
        this.f59339s.set(false);
        this.f59340v.set(false);
    }

    public void B() {
        VodMediaAPI.snapshot(this.f59328c);
    }

    public void C() {
        VodMediaAPI.addSteamDisplayCommonCallback(this.f59328c, this);
        VodMediaAPI.setStreamControlNotificationCallback(this.f59328c, new a());
    }

    public void D(PlaybackMainViewModel playbackMainViewModel, PlayBackControlViewModel playBackControlViewModel) {
        this.f59326a = playbackMainViewModel;
        playbackMainViewModel.f59315r.set(false);
        this.f59328c = this.f59326a.f59306d;
        this.f59327b = playBackControlViewModel;
    }

    public void E(MutableLiveData<x40.f<Pair<Bitmap, String>>> mutableLiveData) {
        VodMediaAPI.snapshotTmp(this.f59328c, mutableLiveData);
    }

    public void H() {
        VodMediaAPI.releaseStream(this.f59328c);
        VodMediaAPI.clearPlayerCache(this.f59328c);
        this.H.set(false);
        this.I.set(false);
        this.f59326a.f59320y.set(true);
    }

    public void I() {
        if (this.f59343y.get()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.A = jCurrentTimeMillis;
            if (jCurrentTimeMillis - this.B < 1500) {
                return;
            }
            G();
            return;
        }
        if (!a80.d.y()) {
            this.f59326a.L(getApplication().getString(R.string.live_video_record_insufficient_space));
            return;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        this.B = jCurrentTimeMillis2;
        if (jCurrentTimeMillis2 - this.A < 1500) {
            return;
        }
        F();
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void hideLoadingView() {
        this.f59326a.u();
        this.f59326a.f59315r.set(false);
        this.f59326a.f59314q.set(false);
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.f59342x.dispose();
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void onSnapshotComplete(String str) {
        if (a80.d.g(str)) {
            this.f59326a.L(getApplication().getString(R.string.video_capture_saved));
            this.f59338r.set("");
            A(this.f59326a.f59305c, String.valueOf(System.currentTimeMillis()), str);
            this.f59342x.c(vo.d.d(getApplication(), str).P(new df0.l() { // from class: com.tplink.iot.viewmodel.ipcamera.play.f4
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f59519a.v((Drawable) obj);
                }
            }).M0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.g4
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f59526a.w((Long) obj);
                }
            }));
        }
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void onStreamFinish() {
        VodMediaAPI.clearPlayerCache(this.f59328c);
        this.H.set(false);
        this.I.set(false);
        this.f59326a.L(getApplication().getString(R.string.video_live_no_record));
        this.f59326a.f59320y.set(true);
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void playFatalException(Exception exc) {
        this.f59326a.f59316s.set(false);
        this.f59326a.f59317v.set(getApplication().getString(R.string.onboarding_new_ipc_network_unstable));
        if (exc instanceof MediaException) {
            MediaException mediaException = (MediaException) exc;
            if (mediaException.getErrorCode() == -52409) {
                this.f59326a.B(SdCardStatus.OFFLINE);
            } else if (mediaException.getErrorCode() == -52407) {
                this.f59327b.r0();
                this.f59326a.f59316s.set(true);
                this.f59326a.f59317v.set(getApplication().getString(R.string.camera_playback_too_many_viewer));
                if (!this.P) {
                    uo.f.F(this.f59328c);
                    this.P = true;
                }
            } else if (mediaException.getErrorCode() == -52417) {
                this.f59327b.r0();
                this.f59326a.f59316s.set(true);
                this.f59326a.f59317v.set(getApplication().getString(R.string.playback_download_expire_hint));
            } else if (mediaException.getErrorCode() == -52402) {
                return;
            }
        }
        hideLoadingView();
        VodMediaAPI.stopRecord(this.f59328c);
        this.f59326a.f59315r.set(true);
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void recordFailed(int i11) {
        if (i11 == -1) {
            this.f59326a.L(getApplication().getString(R.string.record_error_video_damaged));
        }
        switch (i11) {
            case -3200004:
                this.f59326a.L(getApplication().getString(R.string.live_video_record_insufficient_space_saved));
                break;
            case -3200003:
                this.f59326a.L(getApplication().getString(R.string.live_video_record_insufficient_space_saved));
                break;
            case -3200002:
                this.f59326a.L(getApplication().getString(R.string.live_video_record_insufficient_space));
                break;
            case -3200001:
                this.f59326a.L(getApplication().getString(R.string.live_video_record_too_short));
                break;
            default:
                this.f59326a.L(getApplication().getString(R.string.record_error_video_damaged));
                break;
        }
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void recordProgress(long j11) {
        this.f59344z.set(t(j11 / 1000));
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void recordStart() {
        this.f59343y.set(true);
        this.f59326a.L(getApplication().getString(R.string.video_play_recording));
        this.f59344z.set(t(0L));
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void recordStop() {
        this.f59343y.set(false);
        this.f59344z.set(null);
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void recordSuccess(final int i11, String str) {
        if (this.f59341w.get()) {
            this.f59341w.set(false);
        } else if (i11 <= 0 || !a80.d.g(str)) {
            this.f59326a.L(getApplication().getString(R.string.record_error_video_damaged));
        } else {
            this.f59342x.c(vo.d.d(getApplication(), str).o0(bf0.a.a()).P(new df0.l() { // from class: com.tplink.iot.viewmodel.ipcamera.play.d4
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f59504a.y(i11, (Drawable) obj);
                }
            }).o0(bf0.a.a()).M0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.e4
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f59512a.z((Long) obj);
                }
            }));
        }
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void relayPreviewTimeLimit(int i11) {
        this.f59326a.L.postValue(new p20.a<>(getApplication().getString(R.string.playback_page_relay_timeout_without_operation, Integer.valueOf(VodMediaAPI.getSingleDeviceTimeoutSeconds() / 60))));
        VodMediaAPI.releaseStream(this.f59328c);
        VodMediaAPI.clearPlayerCache(this.f59328c);
        this.H.set(false);
    }

    public void s() {
        if (this.f59343y.get()) {
            this.f59341w.set(true);
            G();
        }
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void showLoadingView() {
        if (this.f59326a.f59320y.get()) {
            return;
        }
        this.f59326a.f59314q.set(true);
        this.f59326a.f59315r.set(false);
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void startHoldToTalk() {
        this.f59326a.f59309g.set(true);
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void stopHoldToTalk() {
        this.f59326a.C();
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void displayNetworkSpeed(float f11) {
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void onVisionScaleChanged(float f11) {
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void retryResolutions(BitStreamType bitStreamType) {
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void displayDestroy() {
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void framePerSecond(String str, int i11) {
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void changeVideoBitStreamType(String str, BitStreamType bitStreamType, boolean z11, int i11) {
    }
}
