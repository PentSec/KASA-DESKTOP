package com.tplink.iot.viewmodel.ipcamera.play;

import android.annotation.SuppressLint;
import android.app.Application;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libtapocameraapi.repo.AlarmSettingRepository;
import com.tplink.libtapocameraapi.repo.BaseAlarmSettingRepository;
import com.tplink.libtapocameraapi.repo.BatteryCamAlarmSettingRepository;
import com.tplink.libtapocameraapi.repo.CommonCameraRepository;
import com.tplink.libtapocameraapi.repo.LiveVideoRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.ComponentType;
import com.tplink.libtapocameranetwork.model.ResolutionType;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;

/* JADX INFO: loaded from: classes5.dex */
public class VideoControlPanelViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f59408a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MutableLiveData<Boolean> f59409b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private io.reactivex.disposables.b f59410c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ObservableBoolean f59411d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private VideoPlayViewModel f59412e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private io.reactivex.disposables.a f59413f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private BaseAlarmSettingRepository f59414g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final MutableLiveData<p20.a<String>> f59415i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final MutableLiveData<p20.a<Boolean>> f59416k;

    public VideoControlPanelViewModel(@NonNull Application application) {
        super(application);
        this.f59409b = new MutableLiveData<>(Boolean.FALSE);
        this.f59411d = new ObservableBoolean(false);
        this.f59413f = new io.reactivex.disposables.a();
        this.f59415i = new MutableLiveData<>();
        this.f59416k = new MutableLiveData<>();
    }

    @SuppressLint({"CheckResult"})
    private void A(String str, final CameraComponent cameraComponent) {
        if (cameraComponent.isSupportVideoUpperV2()) {
            final LiveVideoRepository liveVideoRepository = (LiveVideoRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(str, LiveVideoRepository.class);
            (liveVideoRepository.Q() != null ? ze0.q.h0(Boolean.TRUE) : liveVideoRepository.P(null)).M0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.y5
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f59707a.F(liveVideoRepository, cameraComponent, (Boolean) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D(LiveVideoRepository liveVideoRepository, String str, CameraComponent cameraComponent) throws Exception {
        this.f59412e.f59441q4.set(cameraComponent.hasComponent(ComponentType.AUDIO));
        this.f59412e.f59443r4.set(cameraComponent.hasComponent(ComponentType.PTZ));
        this.f59412e.f59445s4.set(cameraComponent.hasComponent(ComponentType.LEN_MASK));
        this.f59412e.f59446t4.set(cameraComponent.hasComponent(ComponentType.DETECTION));
        this.f59412e.f59447u4.set(cameraComponent.hasComponent(ComponentType.ALERT));
        ObservableBoolean observableBoolean = this.f59412e.f59452v4;
        ComponentType componentType = ComponentType.BAT_CAM_ALARM;
        observableBoolean.set(cameraComponent.hasComponent(componentType));
        this.f59412e.f59454w4.set(cameraComponent.hasComponent(ComponentType.PLAYBACK));
        this.f59412e.f59464z4.set(cameraComponent.isSupportVideoUpperV2());
        this.f59412e.f59458x4.set(cameraComponent.isSupportVideoQualityChange() || liveVideoRepository.X());
        boolean z11 = cameraComponent.isSupportVideoUpperV3() && liveVideoRepository.X();
        R(z11, liveVideoRepository.M(), liveVideoRepository.N());
        this.f59412e.f59462y4.set(z11);
        this.f59412e.f59462y4.notifyChange();
        this.f59412e.A4.set(cameraComponent.isSupportForceWhitelampStatus() || cameraComponent.isSupportWhitelampStatusV3());
        this.f59412e.A4.notifyPropertyChanged(-1);
        this.f59412e.B4.set(cameraComponent.isSupportWhitelampStatusV3());
        this.f59412e.f59459y.postValue(cameraComponent.hasComponent(ComponentType.BATTERY) ? str : "");
        this.f59412e.C4.set(cameraComponent.isSupportFloodLight());
        this.f59412e.f59463z.postValue(cameraComponent.isSupportAntiTheft() ? str : "");
        this.f59412e.A.postValue(Boolean.valueOf(cameraComponent.hasComponent(componentType)));
        this.f59412e.D4.set(cameraComponent.isSupportMarkerBox());
        this.f59412e.E4.set(cameraComponent.hasComponent(ComponentType.QUICK_RESPONSE));
        this.f59412e.P.postValue(str);
        this.f59412e.I4.set(cameraComponent.isSupportPanoramic());
        this.f59416k.postValue(new p20.a<>(Boolean.TRUE));
        A(str, cameraComponent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E(Throwable th2) throws Exception {
        th2.printStackTrace();
        this.f59416k.postValue(new p20.a<>(Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F(LiveVideoRepository liveVideoRepository, CameraComponent cameraComponent, Boolean bool) throws Exception {
        this.f59412e.f59458x4.set(liveVideoRepository.X());
        boolean z11 = cameraComponent.isSupportVideoUpperV3() && liveVideoRepository.X();
        R(z11, liveVideoRepository.M(), liveVideoRepository.N());
        this.f59412e.f59462y4.set(z11);
        this.f59412e.f59462y4.notifyChange();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G(Boolean bool) throws Exception {
        this.f59412e.f59448v.set(bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void H(Throwable th2) throws Exception {
        qb0.a.e(Log.getStackTraceString(th2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I(TPCameraDeviceContext tPCameraDeviceContext, CameraComponent cameraComponent) throws Exception {
        if (cameraComponent.hasComponent(ComponentType.BAT_CAM_ALARM)) {
            this.f59414g = (BaseAlarmSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(tPCameraDeviceContext, BatteryCamAlarmSettingRepository.class);
        } else {
            this.f59414g = (BaseAlarmSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(tPCameraDeviceContext, AlarmSettingRepository.class);
        }
        this.f59412e.f59448v.set(this.f59414g.A());
        io.reactivex.disposables.b bVarN0 = this.f59414g.K().R0(jf0.a.c()).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.u5
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f59679a.G((Boolean) obj);
            }
        }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.v5
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                VideoControlPanelViewModel.H((Throwable) obj);
            }
        });
        this.f59410c = bVarN0;
        this.f59413f.c(bVarN0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J() {
        this.f59415i.setValue(new p20.a<>(getApplication().getString(R.string.general_failed)));
        this.f59409b.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K(io.reactivex.disposables.b bVar) throws Exception {
        this.f59409b.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L(boolean z11, Boolean bool) throws Exception {
        this.f59412e.f59448v.set(z11);
        this.f59409b.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M(Throwable th2) throws Exception {
        this.f59415i.setValue(new p20.a<>(getApplication().getString(R.string.general_failed)));
        this.f59409b.postValue(Boolean.FALSE);
    }

    private void R(boolean z11, ResolutionType resolutionType, ResolutionType resolutionType2) {
        if (z11) {
            this.f59412e.G4.set(com.tplink.iot.Utils.iot.m.t(resolutionType));
            this.f59412e.H4.set(com.tplink.iot.Utils.iot.m.t(resolutionType2));
        } else {
            this.f59412e.G4.set(AppContext.f64084c.getString(R.string.video_play_mode_hq));
            this.f59412e.H4.set(AppContext.f64084c.getString(R.string.video_play_mode_lq));
        }
    }

    public VideoPlayViewModel B() {
        return this.f59412e;
    }

    public void C() {
        this.f59411d.set(yz.b.f((String) g80.i.f(this.f59412e.f59444s, "")));
    }

    public void N() {
        io.reactivex.disposables.b bVar = this.f59410c;
        if (bVar != null && !bVar.isDisposed()) {
            this.f59410c.dispose();
        }
        String str = (String) g80.i.f(this.f59412e.f59444s, "");
        if (!TextUtils.isEmpty(str) && g80.d.g(str)) {
            final TPCameraDeviceContext tPCameraDeviceContextY0 = TPIoTClientManager.Y0(str);
            this.f59413f.c(((CommonCameraRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(str, CommonCameraRepository.class)).V1().R0(jf0.a.c()).o0(bf0.a.a()).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.t5
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f59668a.I(tPCameraDeviceContextY0, (CameraComponent) obj);
                }
            }, new bb.d()));
        }
    }

    public void O(final boolean z11) {
        BaseAlarmSettingRepository baseAlarmSettingRepository = this.f59414g;
        if (baseAlarmSettingRepository == null) {
            this.f59409b.postValue(Boolean.TRUE);
            new Handler().postDelayed(new Runnable() { // from class: com.tplink.iot.viewmodel.ipcamera.play.z5
                @Override // java.lang.Runnable
                public final void run() {
                    this.f59717a.J();
                }
            }, 1000L);
        } else {
            this.f59413f.c(baseAlarmSettingRepository.z(z11).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.a6
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f59478a.K((io.reactivex.disposables.b) obj);
                }
            }).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.b6
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f59487a.L(z11, (Boolean) obj);
                }
            }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.c6
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f59498a.M((Throwable) obj);
                }
            }));
        }
    }

    public void P(String str) {
        this.f59408a = str;
    }

    public void Q(VideoPlayViewModel videoPlayViewModel) {
        this.f59412e = videoPlayViewModel;
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.f59413f.e();
    }

    public void z() {
        final String str = (String) g80.i.f(this.f59412e.f59444s, "");
        if (!TextUtils.isEmpty(str) && g80.d.g(str)) {
            CommonCameraRepository commonCameraRepository = (CommonCameraRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(str, CommonCameraRepository.class);
            final LiveVideoRepository liveVideoRepository = (LiveVideoRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(str, LiveVideoRepository.class);
            this.f59413f.c(commonCameraRepository.V1().R0(jf0.a.c()).o0(bf0.a.a()).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.w5
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f59691a.D(liveVideoRepository, str, (CameraComponent) obj);
                }
            }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.x5
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f59700a.E((Throwable) obj);
                }
            }));
        }
    }
}
