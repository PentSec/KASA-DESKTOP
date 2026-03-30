package com.tplink.iot.viewmodel.ipcamera.setting;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.google.android.material.timepicker.TimeModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapocameraapi.repo.AdvanceSettingRepository;
import com.tplink.libtapocameraapi.repo.BatterySettingRepository;
import com.tplink.libtapocameraapi.repo.CameraSettingRepository;
import com.tplink.libtapocameraapi.repo.CommonCameraRepository;
import com.tplink.libtapocameraapi.repo.LiveVideoRepository;
import com.tplink.libtapocameraapi.repo.PatrolModeRepository;
import com.tplink.libtapocameraapi.repo.RecordAudioRepository;
import com.tplink.libtapocameraapi.repo.UpnpSettingRepository;
import com.tplink.libtapocameraapi.repo.VolumeRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.model.AdvanceSetting;
import com.tplink.libtapocameranetwork.model.AudioAlgoInfo;
import com.tplink.libtapocameranetwork.model.BatteryPowerSave;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.ComponentType;
import com.tplink.libtapocameranetwork.model.LightFrequencyMode;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class AdvancedSettingViewModel extends AndroidViewModel {
    public ObservableBoolean A;
    public ObservableBoolean B;
    public ObservableBoolean H;
    private boolean I;
    private io.reactivex.disposables.a L;
    private CameraSettingRepository M;
    private RecordAudioRepository P;
    private UpnpSettingRepository Q;
    private CommonCameraRepository W;
    private LiveVideoRepository X;
    private AdvanceSettingRepository Y;
    private BatterySettingRepository Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f59718a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ObservableField<String> f59719b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private VolumeRepository f59720b1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ObservableField<String> f59721c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ObservableField<String> f59722d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ObservableField<String> f59723e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ObservableField<String> f59724f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ObservableField<String> f59725g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ObservableBoolean f59726i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private MediatorLiveData<CameraComponent> f59727i1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ObservableBoolean f59728k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ObservableBoolean f59729o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ObservableBoolean f59730p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private PatrolModeRepository f59731p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private MediatorLiveData<CameraComponent> f59732p1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ObservableBoolean f59733q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ObservableBoolean f59734r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ObservableBoolean f59735s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ObservableBoolean f59736v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    public MutableLiveData<p20.a<String>> f59737v1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ObservableBoolean f59738w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public ObservableBoolean f59739x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ObservableBoolean f59740y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public ObservableBoolean f59741z;

    class a implements Observer<BatteryPowerSave> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(BatteryPowerSave batteryPowerSave) {
            if (AdvancedSettingViewModel.this.Z.e0()) {
                AdvancedSettingViewModel.this.h0();
            } else {
                AdvancedSettingViewModel.this.g0();
            }
        }
    }

    class b implements df0.l<Boolean, ze0.t<Boolean>> {
        b() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<Boolean> apply(Boolean bool) throws Exception {
            return ze0.q.h0(Boolean.valueOf(AdvancedSettingViewModel.this.f59731p0.L()));
        }
    }

    static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f59744a;

        static {
            int[] iArr = new int[LightFrequencyMode.values().length];
            f59744a = iArr;
            try {
                iArr[LightFrequencyMode.AUTO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f59744a[LightFrequencyMode.OFF.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f59744a[LightFrequencyMode.FREQUENCY_50_HZ.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f59744a[LightFrequencyMode.FREQUENCY_60_HZ.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public AdvancedSettingViewModel(@NonNull Application application, TPCameraDeviceContext tPCameraDeviceContext) {
        String deviceModel;
        super(application);
        this.f59719b = new ObservableField<>();
        this.f59721c = new ObservableField<>();
        this.f59722d = new ObservableField<>();
        this.f59723e = new ObservableField<>();
        this.f59724f = new ObservableField<>();
        this.f59725g = new ObservableField<>();
        this.f59726i = new ObservableBoolean(false);
        this.f59728k = new ObservableBoolean(true);
        this.f59729o = new ObservableBoolean(false);
        this.f59730p = new ObservableBoolean(false);
        this.f59733q = new ObservableBoolean(true);
        this.f59734r = new ObservableBoolean(false);
        this.f59735s = new ObservableBoolean(false);
        this.f59736v = new ObservableBoolean(false);
        this.f59738w = new ObservableBoolean(true);
        this.f59739x = new ObservableBoolean(false);
        this.f59740y = new ObservableBoolean(false);
        this.f59741z = new ObservableBoolean(false);
        this.A = new ObservableBoolean(false);
        this.B = new ObservableBoolean(false);
        this.H = new ObservableBoolean(false);
        this.I = false;
        this.L = new io.reactivex.disposables.a();
        this.f59727i1 = new MediatorLiveData<>();
        this.f59732p1 = new MediatorLiveData<>();
        this.f59737v1 = new MutableLiveData<>();
        this.f59718a = tPCameraDeviceContext.getDeviceIdMD5();
        this.M = (CameraSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(tPCameraDeviceContext, CameraSettingRepository.class);
        this.W = (CommonCameraRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(tPCameraDeviceContext, CommonCameraRepository.class);
        this.P = (RecordAudioRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(tPCameraDeviceContext, RecordAudioRepository.class);
        this.Q = (UpnpSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(tPCameraDeviceContext, UpnpSettingRepository.class);
        this.X = (LiveVideoRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(tPCameraDeviceContext, LiveVideoRepository.class);
        this.Y = (AdvanceSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(tPCameraDeviceContext, AdvanceSettingRepository.class);
        this.Z = (BatterySettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(tPCameraDeviceContext, BatterySettingRepository.class);
        this.f59731p0 = (PatrolModeRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(tPCameraDeviceContext, PatrolModeRepository.class);
        this.f59720b1 = (VolumeRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(tPCameraDeviceContext, VolumeRepository.class);
        this.f59732p1.addSource(this.Z.f65931d, new a());
        if (tPCameraDeviceContext.getCameraDevice() != null && (deviceModel = tPCameraDeviceContext.getCameraDevice().getDeviceModel()) != null && deviceModel.contains("C500")) {
            this.I = true;
        }
        this.H.set(com.tplink.iot.Utils.t0.a());
    }

    private void M() {
        this.f59726i.set(false);
        this.f59737v1.postValue(new p20.a<>(getApplication().getString(R.string.general_failed)));
    }

    private boolean P() {
        String deviceModel;
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(this.f59718a);
        if (!(baseALIoTDeviceW0 instanceof ALCameraDevice) || (deviceModel = ((ALCameraDevice) baseALIoTDeviceW0).getDeviceModel()) == null) {
            return false;
        }
        return deviceModel.contains("C310");
    }

    private boolean Q(CameraComponent cameraComponent) {
        if (P()) {
            return false;
        }
        return cameraComponent.hasComponent(ComponentType.LDC);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S(io.reactivex.disposables.b bVar) throws Exception {
        this.f59726i.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T(Throwable th2) throws Exception {
        M();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U() throws Exception {
        this.f59726i.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V(io.reactivex.disposables.b bVar) throws Exception {
        this.f59726i.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W() throws Exception {
        this.f59726i.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void X(Throwable th2) throws Exception {
        M();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Y(io.reactivex.disposables.b bVar) throws Exception {
        i0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z(AdvanceSetting advanceSetting) throws Exception {
        i0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a0(Throwable th2) throws Exception {
        i0();
        M();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t b0(CameraComponent cameraComponent) throws Exception {
        this.f59729o.set(cameraComponent.hasComponent(ComponentType.OSD) || cameraComponent.hasComponent(ComponentType.BAT_CAM_OSD));
        this.f59730p.set(cameraComponent.hasComponent(ComponentType.BAT_CAM_OSD));
        this.f59728k.set(cameraComponent.hasComponent(ComponentType.ACCOUNT));
        this.f59733q.set(cameraComponent.hasComponent(ComponentType.LIGHT_FREQUENCY));
        this.f59736v.set(cameraComponent.hasComponent(ComponentType.UPNPC));
        this.f59738w.set(cameraComponent.hasComponent(ComponentType.PTZ));
        this.f59739x.set(Q(cameraComponent));
        this.f59740y.set(cameraComponent.hasComponent(ComponentType.DIAGNOSE));
        this.f59741z.set(cameraComponent.getComponent(ComponentType.AUDIO) >= 2);
        if (this.I) {
            this.f59741z.set(false);
        }
        this.f59734r.set(cameraComponent.isSupportVideoUpperV2());
        this.f59735s.set(this.X.W());
        this.A.set(cameraComponent.isSupportPatrol());
        return this.Y.C(cameraComponent).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.i
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61165a.Y((io.reactivex.disposables.b) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.j
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61185a.Z((AdvanceSetting) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.k
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61210a.a0((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c0() throws Exception {
        this.f59726i.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t d0(CameraComponent cameraComponent) throws Exception {
        return cameraComponent.isSupportAudioV3() ? this.f59720b1.G() == null ? this.f59720b1.W() : ze0.q.h0(Boolean.TRUE) : ze0.q.h0(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e0(Boolean bool) throws Exception {
        if (bool == null || !bool.booleanValue()) {
            return;
        }
        ALCameraDevice cameraDevice = TPIoTClientManager.Y0(this.f59718a).getCameraDevice();
        AudioAlgoInfo audioAlgoInfoG = this.f59720b1.G();
        if (cameraDevice != null && audioAlgoInfoG != null) {
            cameraDevice.setSpeakerAlgo(audioAlgoInfoG.getSpeakerAlgo());
            cameraDevice.setMicrophoneAlgo(audioAlgoInfoG.getMicrophoneAlgo());
        }
        this.B.set((audioAlgoInfoG == null || audioAlgoInfoG.getMicrophoneAlgo() == null || !audioAlgoInfoG.getMicrophoneAlgo().isSysAecOn()) ? false : true);
        if (this.B.get()) {
            this.f59724f.set(O(this.f59718a) ? getApplication().getString(R.string.setting_audio_speaker_compatible_mode) : getApplication().getString(R.string.setting_audio_speaker_standard_mode));
        }
    }

    private void f0() {
        this.L.c(this.W.V1().P(new df0.l() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.l
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f61233a.d0((CameraComponent) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.m
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61252a.e0((Boolean) obj);
            }
        }).L0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g0() {
        int i11 = Integer.parseInt(this.X.L()) - 65536;
        this.f59723e.set(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(i11)) + getApplication().getString(R.string.unit_fps));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h0() {
        List<String> frameRates = this.X.Q().getFrameRates();
        Objects.requireNonNull(frameRates);
        Iterator<String> it = frameRates.iterator();
        int i11 = Integer.MAX_VALUE;
        while (it.hasNext()) {
            int i12 = Integer.parseInt(it.next());
            if (i12 < i11) {
                i11 = i12;
            }
        }
        this.f59723e.set(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(i11 - 65536)) + getApplication().getString(R.string.unit_fps));
    }

    public boolean G() {
        return this.M.u0().getAccountInfo() != null;
    }

    public boolean H() {
        return this.M.u0().getLightFrequencyMode() != null;
    }

    public ze0.q<Boolean> I() {
        return this.f59731p0.R().H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.a
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f60368a.S((io.reactivex.disposables.b) obj);
            }
        }).P(new b()).E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.e
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f60952a.T((Throwable) obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.f
            @Override // df0.a
            public final void run() throws Exception {
                this.f60970a.U();
            }
        });
    }

    public boolean J() {
        return this.f59736v.get();
    }

    public void K() {
        this.L.c(this.f59731p0.h0(false).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.b
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f60717a.V((io.reactivex.disposables.b) obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.c
            @Override // df0.a
            public final void run() throws Exception {
                this.f60860a.W();
            }
        }).E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.d
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f60881a.X((Throwable) obj);
            }
        }).L0());
    }

    public MutableLiveData<Boolean> L() {
        return this.Q.V1();
    }

    public void N() {
        this.f59726i.set(true);
        this.L.c(this.W.V1().P(new df0.l() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.g
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f61126a.b0((CameraComponent) obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.h
            @Override // df0.a
            public final void run() throws Exception {
                this.f61145a.c0();
            }
        }).L0());
        f0();
    }

    public boolean O(String str) {
        return r10.d.H0().c("RECORDER_USE_MIC_" + str, false);
    }

    public boolean R(String str) {
        return r10.d.H0().c("SOFTWARE_DECODE_" + str, false);
    }

    public void i0() {
        Application application;
        int i11;
        RecordAudioRepository recordAudioRepository;
        UpnpSettingRepository upnpSettingRepository;
        boolean z11 = this.f59733q.get();
        int i12 = R.string.setting_off;
        if (z11 && this.M.u0().getLightFrequencyMode() != null) {
            int i13 = c.f59744a[this.M.u0().getLightFrequencyMode().ordinal()];
            if (i13 == 1) {
                this.f59719b.set(getApplication().getString(R.string.setting_auto));
            } else if (i13 == 2) {
                this.f59719b.set(getApplication().getString(R.string.setting_off));
            } else if (i13 == 3) {
                this.f59719b.set(getApplication().getString(R.string.setting_50hz));
            } else if (i13 == 4) {
                this.f59719b.set(getApplication().getString(R.string.setting_60hz));
            }
        }
        if (this.f59736v.get() && (upnpSettingRepository = this.Q) != null) {
            this.f59721c.set(getApplication().getString(g80.i.j(upnpSettingRepository.V1()) ? R.string.setting_on : R.string.setting_off));
        }
        if (this.f59741z.get() && (recordAudioRepository = this.P) != null) {
            boolean zV1 = recordAudioRepository.V1();
            ObservableField<String> observableField = this.f59722d;
            Application application2 = getApplication();
            if (zV1) {
                i12 = R.string.setting_on;
            }
            observableField.set(application2.getString(i12));
        }
        if (this.X.W()) {
            this.f59735s.set(this.X.W());
            if (this.X.L() != null) {
                try {
                    if (this.Z.e0()) {
                        h0();
                    } else {
                        g0();
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }
        if (this.H.get()) {
            ObservableField<String> observableField2 = this.f59725g;
            if (R(this.f59718a)) {
                application = getApplication();
                i11 = R.string.status_on;
            } else {
                application = getApplication();
                i11 = R.string.status_off;
            }
            observableField2.set(application.getString(i11));
        }
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.L.e();
        this.f59732p1.removeSource(this.Z.f65931d);
    }
}
