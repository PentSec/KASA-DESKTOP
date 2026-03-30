package com.tplink.iot.viewmodel.ipcamera.setting.detection;

import android.app.Application;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.databinding.Observable;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.Utils.iot.m;
import com.tplink.iot.view.ipcamera.setting.aidetection.AIDetectionFunctionListAdapter;
import com.tplink.iot.view.ipcamera.setting.i3;
import com.tplink.iot.viewmodel.ipcamera.setting.detection.DetectionSettingsViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameraapi.repo.AIDetectionRepository;
import com.tplink.libtapocameraapi.repo.AlarmDetectionRepository;
import com.tplink.libtapocameraapi.repo.AlarmSettingRepository;
import com.tplink.libtapocameraapi.repo.AreaIntrusionRepository;
import com.tplink.libtapocameraapi.repo.BarkDetectionRepository;
import com.tplink.libtapocameraapi.repo.BatteryCamAlarmSettingRepository;
import com.tplink.libtapocameraapi.repo.CameraSettingRepository;
import com.tplink.libtapocameraapi.repo.CommonCameraRepository;
import com.tplink.libtapocameraapi.repo.DetectionSettingRepository;
import com.tplink.libtapocameraapi.repo.ExpressionDetectionRepository;
import com.tplink.libtapocameraapi.repo.GlassDetectionRepository;
import com.tplink.libtapocameraapi.repo.HprDetectionRepository;
import com.tplink.libtapocameraapi.repo.LineCrossingDetectionRepository;
import com.tplink.libtapocameraapi.repo.MeowDetectionRepository;
import com.tplink.libtapocameraapi.repo.MotionDetectionRepository;
import com.tplink.libtapocameraapi.repo.MsgPushRepository;
import com.tplink.libtapocameraapi.repo.PackageDetectionRepository;
import com.tplink.libtapocameraapi.repo.PetDetectionRepository;
import com.tplink.libtapocameraapi.repo.PirSettingRepository;
import com.tplink.libtapocameraapi.repo.TamperDetectionRepository;
import com.tplink.libtapocameraapi.repo.TargetTrackRepository;
import com.tplink.libtapocameraapi.repo.VehicleDetectionRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.bean.CameraAvatarInfo;
import com.tplink.libtapocameranetwork.bean.DeviceModel;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.CameraInfoCache;
import com.tplink.libtapocameranetwork.model.ComponentBean;
import com.tplink.libtapocameranetwork.model.ComponentType;
import com.tplink.libtapocameranetwork.model.DetectionSetting;
import com.tplink.libtapocameranetwork.model.SettingsData;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import df0.g;
import df0.l;
import g80.i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import n20.h;
import r10.d;
import uo.e;
import ze0.q;

/* JADX INFO: loaded from: classes5.dex */
public class DetectionSettingsViewModel extends AndroidViewModel {
    private static final String O4 = "DetectionSettingsViewModel";
    public ObservableBoolean A;
    private BarkDetectionRepository A4;
    public ObservableBoolean B;
    private GlassDetectionRepository B4;
    private AlarmDetectionRepository C4;
    private PetDetectionRepository D4;
    private VehicleDetectionRepository E4;
    private HprDetectionRepository F4;
    private ExpressionDetectionRepository G4;
    public ObservableBoolean H;
    private PackageDetectionRepository H4;
    public ObservableBoolean I;
    public ObservableField<DeviceModel> I4;
    public ObservableField<Drawable> J4;
    private String K4;
    public ObservableBoolean L;
    private Observable.OnPropertyChangedCallback L4;
    public ObservableBoolean M;
    public ObservableField<String> M1;
    private vy.a M4;
    private boolean N4;
    public ObservableBoolean P;
    public ObservableBoolean Q;
    public ObservableField<String> V1;
    public ObservableBoolean V2;
    public ObservableBoolean W;
    public ObservableBoolean X;
    public ObservableBoolean Y;
    public ObservableBoolean Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f60898a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ObservableBoolean f60899b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public ObservableBoolean f60900b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    public ObservableField<String> f60901b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ObservableBoolean f60902c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ObservableBoolean f60903d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ObservableBoolean f60904e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ObservableBoolean f60905f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ObservableBoolean f60906g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ObservableBoolean f60907i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public ObservableField<String> f60908i1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    public ObservableField<String> f60909i2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ObservableBoolean f60910k;

    /* JADX INFO: renamed from: m4, reason: collision with root package name */
    protected MotionDetectionRepository f60911m4;

    /* JADX INFO: renamed from: n4, reason: collision with root package name */
    private AIDetectionRepository f60912n4;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ObservableBoolean f60913o;

    /* JADX INFO: renamed from: o4, reason: collision with root package name */
    private AlarmSettingRepository f60914o4;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ObservableBoolean f60915p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public ObservableBoolean f60916p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    public ObservableField<String> f60917p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    public String f60918p2;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    public MutableLiveData<Boolean> f60919p3;

    /* JADX INFO: renamed from: p4, reason: collision with root package name */
    private BatteryCamAlarmSettingRepository f60920p4;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ObservableBoolean f60921q;

    /* JADX INFO: renamed from: q4, reason: collision with root package name */
    private CameraSettingRepository f60922q4;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ObservableField<String> f60923r;

    /* JADX INFO: renamed from: r4, reason: collision with root package name */
    protected CommonCameraRepository f60924r4;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ObservableField<String> f60925s;

    /* JADX INFO: renamed from: s4, reason: collision with root package name */
    private TargetTrackRepository f60926s4;

    /* JADX INFO: renamed from: t4, reason: collision with root package name */
    private TamperDetectionRepository f60927t4;

    /* JADX INFO: renamed from: u4, reason: collision with root package name */
    private AreaIntrusionRepository f60928u4;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ObservableBoolean f60929v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    public ObservableField<String> f60930v1;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    public MutableLiveData<String> f60931v2;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    protected io.reactivex.disposables.a f60932v3;

    /* JADX INFO: renamed from: v4, reason: collision with root package name */
    private LineCrossingDetectionRepository f60933v4;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ObservableBoolean f60934w;

    /* JADX INFO: renamed from: w4, reason: collision with root package name */
    private MsgPushRepository f60935w4;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public ObservableBoolean f60936x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    public ObservableField<String> f60937x1;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    public MutableLiveData<Boolean> f60938x2;

    /* JADX INFO: renamed from: x4, reason: collision with root package name */
    private DetectionSettingRepository f60939x4;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ObservableBoolean f60940y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    public ObservableField<String> f60941y1;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    public ObservableBoolean f60942y2;

    /* JADX INFO: renamed from: y4, reason: collision with root package name */
    private PirSettingRepository f60943y4;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public ObservableBoolean f60944z;

    /* JADX INFO: renamed from: z4, reason: collision with root package name */
    private MeowDetectionRepository f60945z4;

    class a extends Observable.OnPropertyChangedCallback {
        a() {
        }

        @Override // androidx.databinding.Observable.OnPropertyChangedCallback
        public void onPropertyChanged(Observable observable, int i11) {
            DetectionSettingsViewModel detectionSettingsViewModel = DetectionSettingsViewModel.this;
            detectionSettingsViewModel.i0(detectionSettingsViewModel.Z.get());
            DetectionSettingsViewModel.this.j0();
        }
    }

    class b implements g<DetectionSetting> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CameraComponent f60947a;

        b(CameraComponent cameraComponent) {
            this.f60947a = cameraComponent;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(DetectionSetting detectionSetting) throws Exception {
            if (detectionSetting.getMotionDetectionConfig() != null) {
                DetectionSettingsViewModel.this.f60911m4.h0(detectionSetting.getMotionDetectionConfig());
            }
            if (detectionSetting.getAlarmInfo() != null) {
                DetectionSettingsViewModel.this.f60914o4.n1(detectionSetting.getAlarmInfo());
            }
            if (this.f60947a.isSupportMsgPush() && detectionSetting.getMsgPushInfo() != null) {
                DetectionSettingsViewModel.this.f60935w4.S(detectionSetting.getMsgPushInfo());
            }
            if (this.f60947a.isSupportPersonDetection() && detectionSetting.getHumanRecognitionInfo() != null) {
                DetectionSettingsViewModel.this.f60912n4.U(detectionSetting.getHumanRecognitionInfo());
            }
            if (this.f60947a.isSupportBabyCry() && detectionSetting.getBabyCryDetectionInfo() != null) {
                DetectionSettingsViewModel.this.f60912n4.T(detectionSetting.getBabyCryDetectionInfo());
            }
            if (this.f60947a.isSupportPetDetection() && detectionSetting.getPetDetectionInfo() != null) {
                DetectionSettingsViewModel.this.D4.J(detectionSetting.getPetDetectionInfo());
            }
            if (this.f60947a.isSupportAlarmDetection() && detectionSetting.getAlarmDetectionConfig() != null) {
                DetectionSettingsViewModel.this.C4.J(detectionSetting.getAlarmDetectionConfig());
            }
            if (this.f60947a.isSupportBarkDetection() && detectionSetting.getBarkDetectionConfig() != null) {
                DetectionSettingsViewModel.this.A4.J(detectionSetting.getBarkDetectionConfig());
            }
            if (this.f60947a.isSupportMeowDetection() && detectionSetting.getMeowDetectionConfig() != null) {
                DetectionSettingsViewModel.this.f60945z4.J(detectionSetting.getMeowDetectionConfig());
            }
            if (this.f60947a.isSupportGlassDetection() && detectionSetting.getGlassDetectionConfig() != null) {
                DetectionSettingsViewModel.this.B4.J(detectionSetting.getGlassDetectionConfig());
            }
            if (this.f60947a.isSupportVehicleDetection() && detectionSetting.getVehicleDetectionInfo() != null) {
                DetectionSettingsViewModel.this.E4.J(detectionSetting.getVehicleDetectionInfo());
            }
            if (this.f60947a.isSupportHprDetection() && detectionSetting.getHprDetectionConfig() != null) {
                DetectionSettingsViewModel.this.F4.H(detectionSetting.getHprDetectionConfig());
            }
            if (this.f60947a.isSupportExpressDetection() && detectionSetting.getExpressionDetectionConfig() != null) {
                DetectionSettingsViewModel.this.G4.H(detectionSetting.getExpressionDetectionConfig());
            }
            if (this.f60947a.isSupportPackageDetection() && detectionSetting.getPackageDetectionConfig() != null) {
                DetectionSettingsViewModel.this.H4.a2(detectionSetting.getPackageDetectionConfig());
            }
            if (DetectionSettingsViewModel.this.X.get() && detectionSetting.getTargetTrackInfo() != null) {
                DetectionSettingsViewModel.this.f60926s4.N(detectionSetting.getTargetTrackInfo());
            }
            if (DetectionSettingsViewModel.this.f60906g.get() && detectionSetting.getBatCamAlarmConfig() != null) {
                DetectionSettingsViewModel.this.f60920p4.J0(detectionSetting.getBatCamAlarmConfig());
            }
            DetectionSettingsViewModel.this.X();
            DetectionSettingsViewModel.this.f60941y1.set(DetectionSettingsViewModel.this.f60927t4.getTamperSetting().c() ? DetectionSettingsViewModel.this.getApplication().getString(R.string.setting_on) : DetectionSettingsViewModel.this.getApplication().getString(R.string.setting_off));
            DetectionSettingsViewModel.this.M1.set(DetectionSettingsViewModel.this.f60928u4.getAreaIntrusionSetting().c() ? DetectionSettingsViewModel.this.getApplication().getString(R.string.setting_on) : DetectionSettingsViewModel.this.getApplication().getString(R.string.setting_off));
            DetectionSettingsViewModel.this.V1.set(DetectionSettingsViewModel.this.f60933v4.getLineCrossingSetting().c() ? DetectionSettingsViewModel.this.getApplication().getString(R.string.setting_on) : DetectionSettingsViewModel.this.getApplication().getString(R.string.setting_off));
            DetectionSettingsViewModel.this.l0();
            DetectionSettingsViewModel detectionSettingsViewModel = DetectionSettingsViewModel.this;
            detectionSettingsViewModel.f60901b2.set(detectionSettingsViewModel.f60898a.V(DetectionSettingsViewModel.this.f60918p2) ? DetectionSettingsViewModel.this.getApplication().getString(R.string.setting_on) : DetectionSettingsViewModel.this.getApplication().getString(R.string.setting_off));
            DetectionSettingsViewModel.this.Y();
            DetectionSettingsViewModel detectionSettingsViewModel2 = DetectionSettingsViewModel.this;
            detectionSettingsViewModel2.f60919p3.postValue(Boolean.valueOf(!detectionSettingsViewModel2.Y.get() && DetectionSettingsViewModel.this.Z.get()));
        }
    }

    public DetectionSettingsViewModel(@NonNull Application application, TPCameraDeviceContext tPCameraDeviceContext) {
        super(application);
        this.f60898a = d.H0();
        this.f60899b = new ObservableBoolean(false);
        this.f60902c = new ObservableBoolean(false);
        this.f60903d = new ObservableBoolean(false);
        this.f60904e = new ObservableBoolean(false);
        this.f60905f = new ObservableBoolean(true);
        this.f60906g = new ObservableBoolean(false);
        this.f60907i = new ObservableBoolean(true);
        this.f60910k = new ObservableBoolean(false);
        this.f60913o = new ObservableBoolean(false);
        this.f60915p = new ObservableBoolean(false);
        this.f60921q = new ObservableBoolean(true);
        this.f60923r = new ObservableField<>();
        this.f60925s = new ObservableField<>();
        this.f60929v = new ObservableBoolean(false);
        this.f60934w = new ObservableBoolean(false);
        this.f60936x = new ObservableBoolean(false);
        this.f60940y = new ObservableBoolean(false);
        this.f60944z = new ObservableBoolean(false);
        this.A = new ObservableBoolean(false);
        this.B = new ObservableBoolean(false);
        this.H = new ObservableBoolean(false);
        this.I = new ObservableBoolean(false);
        this.L = new ObservableBoolean(false);
        this.M = new ObservableBoolean(false);
        this.P = new ObservableBoolean(false);
        this.Q = new ObservableBoolean(false);
        this.W = new ObservableBoolean(false);
        this.X = new ObservableBoolean(false);
        this.Y = new ObservableBoolean(false);
        this.Z = new ObservableBoolean(false);
        this.f60916p0 = new ObservableBoolean(false);
        this.f60900b1 = new ObservableBoolean(false);
        this.f60908i1 = new ObservableField<>();
        this.f60917p1 = new ObservableField<>();
        this.f60930v1 = new ObservableField<>();
        this.f60937x1 = new ObservableField<>();
        this.f60941y1 = new ObservableField<>();
        this.M1 = new ObservableField<>();
        this.V1 = new ObservableField<>();
        this.f60901b2 = new ObservableField<>();
        this.f60909i2 = new ObservableField<>();
        this.f60931v2 = new MutableLiveData<>();
        this.f60938x2 = new MutableLiveData<>();
        this.f60942y2 = new ObservableBoolean(false);
        this.V2 = new ObservableBoolean(false);
        this.f60919p3 = new MutableLiveData<>();
        this.f60932v3 = new io.reactivex.disposables.a();
        this.I4 = new ObservableField<>();
        this.J4 = new ObservableField<>();
        this.K4 = "";
        this.L4 = new a();
        this.M4 = new vy.a();
        this.N4 = false;
        this.f60918p2 = tPCameraDeviceContext.getDeviceIdMD5();
        this.I4.set(tPCameraDeviceContext.getCameraDevice() == null ? DeviceModel.CAMERA_C200 : DeviceModel.fromValue(tPCameraDeviceContext.getCameraDevice().getModel()));
        this.f60939x4 = (DetectionSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f60918p2, DetectionSettingRepository.class);
        this.f60911m4 = (MotionDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f60918p2, MotionDetectionRepository.class);
        this.f60914o4 = (AlarmSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f60918p2, AlarmSettingRepository.class);
        this.f60920p4 = (BatteryCamAlarmSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f60918p2, BatteryCamAlarmSettingRepository.class);
        this.f60922q4 = (CameraSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f60918p2, CameraSettingRepository.class);
        this.f60924r4 = (CommonCameraRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f60918p2, CommonCameraRepository.class);
        this.f60926s4 = (TargetTrackRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f60918p2, TargetTrackRepository.class);
        this.f60942y2.set(yz.b.f(this.f60918p2));
        this.V2.set(m.g(ComponentType.TARGET_TRACK, this.f60918p2));
        this.f60927t4 = (TamperDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f60918p2, TamperDetectionRepository.class);
        this.f60928u4 = (AreaIntrusionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f60918p2, AreaIntrusionRepository.class);
        this.f60933v4 = (LineCrossingDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f60918p2, LineCrossingDetectionRepository.class);
        this.f60935w4 = (MsgPushRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f60918p2, MsgPushRepository.class);
        this.f60912n4 = (AIDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f60918p2, AIDetectionRepository.class);
        this.A4 = (BarkDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f60918p2, BarkDetectionRepository.class);
        this.f60945z4 = (MeowDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f60918p2, MeowDetectionRepository.class);
        this.D4 = (PetDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f60918p2, PetDetectionRepository.class);
        this.B4 = (GlassDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f60918p2, GlassDetectionRepository.class);
        this.C4 = (AlarmDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f60918p2, AlarmDetectionRepository.class);
        this.E4 = (VehicleDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f60918p2, VehicleDetectionRepository.class);
        this.F4 = (HprDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f60918p2, HprDetectionRepository.class);
        this.G4 = (ExpressionDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f60918p2, ExpressionDetectionRepository.class);
        this.H4 = (PackageDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f60918p2, PackageDetectionRepository.class);
        this.f60943y4 = (PirSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f60918p2, PirSettingRepository.class);
        V();
    }

    private void S() {
        this.Z.addOnPropertyChangedCallback(this.L4);
    }

    private boolean T(CameraComponent cameraComponent, List<ComponentType> list) {
        if (cameraComponent.isSupportPersonDetection()) {
            if (yz.b.f(this.f60918p2) || m.g(ComponentType.PERSON_DETECTION, this.f60918p2)) {
                return true;
            }
        } else if (cameraComponent.isSupportPersonEnhanced() && (yz.b.f(this.f60918p2) || m.g(ComponentType.DETECTION, this.f60918p2))) {
            return true;
        }
        for (ComponentType componentType : list) {
            if (cameraComponent.hasComponent(componentType) && (yz.b.f(this.f60918p2) || m.g(componentType, this.f60918p2))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W(CameraComponent cameraComponent) {
        this.X.set(cameraComponent.hasComponent(ComponentType.TARGET_TRACK));
        this.f60929v.set(cameraComponent.isSupportPersonDetection());
        this.f60934w.set(cameraComponent.isSupportPersonEnhanced());
        this.Q.set(cameraComponent.hasComponent(ComponentType.BABY_CRYING_DETECTION));
        this.f60936x.set(cameraComponent.hasComponent(ComponentType.PET_DETECTION));
        this.f60940y.set(cameraComponent.hasComponent(ComponentType.MEOW_DETECTION));
        this.f60944z.set(cameraComponent.hasComponent(ComponentType.BARK_DETECTION));
        this.A.set(cameraComponent.hasComponent(ComponentType.GLASS_DETECTION));
        this.H.set(cameraComponent.hasComponent(ComponentType.VEHICLE_DETECTION));
        this.B.set(cameraComponent.hasComponent(ComponentType.ALARM_DETECTION));
        this.I.set(cameraComponent.hasComponent(ComponentType.EXPRESSION_DETECTION));
        this.L.set(cameraComponent.hasComponent(ComponentType.HPR_DETECTION));
        this.M.set(cameraComponent.hasComponent(ComponentType.PACKAGE_DETECTION));
        this.f60913o.set(cameraComponent.hasComponent(ComponentType.MARKER_BOX));
        this.P.set(cameraComponent.hasComponent(ComponentType.WAKE_UP));
        this.f60915p.set(cameraComponent.hasComponent(ComponentType.PIR));
        this.f60921q.set(T(cameraComponent, AIDetectionFunctionListAdapter.s()));
        this.Y.set(cameraComponent.isSupportMsgPush());
        this.f60902c.set(cameraComponent.isSupportTamperDetection());
        this.f60903d.set(cameraComponent.isSupportIntrusionDetection());
        this.f60904e.set(cameraComponent.isSupportLineCrossingDetection());
        this.f60905f.set(cameraComponent.isSupportCameraAlarm());
        this.f60906g.set(cameraComponent.isSupportBatCamAlarm());
        if (this.f60905f.get() || this.f60906g.get()) {
            this.f60925s.set(getApplication().getString(R.string.setting_detection_and_alerts));
        } else {
            this.f60925s.set(getApplication().getString(R.string.setting_detection));
        }
        if (this.f60906g.get()) {
            this.f60907i.set(cameraComponent.isSupportWhitelampStatusV3());
        }
        this.f60932v3.c(this.f60939x4.b2(cameraComponent).H(new g() { // from class: vy.d
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f91863a.c0((io.reactivex.disposables.b) obj);
            }
        }).A(new df0.a() { // from class: vy.e
            @Override // df0.a
            public final void run() throws Exception {
                this.f91864a.d0();
            }
        }).N0(new b(cameraComponent), new g() { // from class: vy.f
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f91865a.e0((Throwable) obj);
            }
        }));
        S();
        U();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y() {
        vy.a aVar = this.M4;
        aVar.f91842a = true;
        aVar.f91844c = Boolean.valueOf(this.Y.get() ? this.f60935w4.I().c() : this.N4);
        this.M4.f91845d = Boolean.valueOf(this.Y.get() ? this.f60935w4.I().d() : this.N4);
        this.M4.f91846e = Boolean.valueOf(this.f60911m4.N().e());
        this.M4.f91847f = Boolean.valueOf(this.f60928u4.getAreaIntrusionSetting().c());
        this.M4.f91848g = Boolean.valueOf(this.f60933v4.getLineCrossingSetting().c());
        this.M4.f91849h = Boolean.valueOf(this.f60927t4.getTamperSetting().c());
        this.M4.f91850i = this.f60911m4.N().b();
        this.M4.f91851j = Boolean.valueOf(i.j(this.f60912n4.I()));
        this.M4.f91852k = Boolean.valueOf(i.j(this.f60912n4.G()));
        this.M4.f91853l = Boolean.valueOf(i.j(this.D4.C()));
        this.M4.f91854m = Boolean.valueOf(i.j(this.E4.D()));
        this.M4.f91855n = Boolean.valueOf(i.j(this.f60945z4.C()));
        this.M4.f91856o = Boolean.valueOf(i.j(this.A4.B()));
        this.M4.f91857p = Boolean.valueOf(i.j(this.B4.C()));
        this.M4.f91858q = Boolean.valueOf(i.j(this.C4.B()));
        this.M4.f91859r = Boolean.valueOf(i.j(this.G4.C()));
        this.M4.f91860s = Boolean.valueOf(i.j(this.F4.C()));
        this.M4.f91861t = Boolean.valueOf(i.j(this.H4.V1()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ q a0(CameraComponent cameraComponent) throws Exception {
        ArrayList arrayList = new ArrayList();
        Iterator<ComponentBean> it = cameraComponent.getComponentList().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ComponentBean next = it.next();
            if (ComponentType.SYSTEM.getComponentName().equals(next.getName())) {
                arrayList.add(next);
                break;
            }
        }
        return this.f60922q4.B0(new CameraComponent(arrayList));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b0(q qVar) throws Exception {
        CameraInfoCache cameraInfo;
        SettingsData settingsDataU0 = this.f60922q4.u0();
        if (settingsDataU0 != null && (cameraInfo = settingsDataU0.getCameraInfo()) != null) {
            this.K4 = cameraInfo.getName();
        }
        qb0.a.f("DetectionViewModel", "remoteName" + this.K4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c0(io.reactivex.disposables.b bVar) throws Exception {
        this.f60899b.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d0() throws Exception {
        this.f60899b.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e0(Throwable th2) throws Exception {
        this.f60931v2.postValue(getApplication().getString(R.string.general_failed));
        th2.printStackTrace();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void f0(Throwable th2) throws Exception {
        qb0.a.f(O4, Log.getStackTraceString(th2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g0(Boolean bool) {
        Application application;
        int i11;
        this.W.set(bool != null ? bool.booleanValue() : false);
        ObservableField<String> observableField = this.f60909i2;
        if (this.W.get()) {
            application = getApplication();
            i11 = R.string.setting_on;
        } else {
            application = getApplication();
            i11 = R.string.setting_off;
        }
        observableField.set(application.getString(i11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i0(boolean z11) {
        e.f(this.f60918p2, z11, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l0() {
        Application application;
        int i11;
        Boolean value = Boolean.FALSE;
        Boolean value2 = this.f60929v.get() ? this.f60912n4.I().getValue() : this.f60934w.get() ? this.f60911m4.N().b() : value;
        boolean zB = this.f60936x.get() ? this.D4.B() : false;
        boolean zB2 = this.H.get() ? this.E4.B() : false;
        if (this.Q.get()) {
            value = this.f60912n4.G().getValue();
        }
        boolean zD = this.f60944z.get() ? this.A4.D() : false;
        boolean zB3 = this.A.get() ? this.B4.B() : false;
        boolean zD2 = this.B.get() ? this.C4.D() : false;
        boolean zB4 = this.f60940y.get() ? this.f60945z4.B() : false;
        boolean zB5 = this.I.get() ? this.G4.B() : false;
        boolean zB6 = this.L.get() ? this.F4.B() : false;
        boolean zU1 = this.M.get() ? this.H4.U1() : false;
        ObservableField<String> observableField = this.f60923r;
        if (org.apache.commons.lang.b.d(value) || org.apache.commons.lang.b.d(value2) || zB || zB2 || zB4 || zD || zB3 || zD2 || zB5 || zB6 || zU1) {
            application = getApplication();
            i11 = R.string.setting_on;
        } else {
            application = getApplication();
            i11 = R.string.setting_off;
        }
        observableField.set(application.getString(i11));
    }

    public void U() {
        CameraInfoCache cameraInfo;
        SettingsData settingsDataU0 = this.f60922q4.u0();
        if (settingsDataU0 == null || (cameraInfo = settingsDataU0.getCameraInfo()) == null) {
            this.f60932v3.c(this.f60924r4.V1().i0(new l() { // from class: vy.h
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f91867a.a0((CameraComponent) obj);
                }
            }).M0(new g() { // from class: vy.i
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f91868a.b0((q) obj);
                }
            }));
            return;
        }
        this.K4 = cameraInfo.getName();
        qb0.a.f("DetectionViewModel", "localName" + this.K4);
    }

    public void V() {
        ALCameraDevice cameraDevice = TPIoTClientManager.Y0(this.f60918p2).getCameraDevice();
        CameraAvatarInfo cameraAvatarInfo = cameraDevice != null ? cameraDevice.getCameraAvatarInfo() : null;
        if (cameraAvatarInfo == null || TextUtils.isEmpty(cameraAvatarInfo.getAvatarName())) {
            this.f60937x1.set(getApplication().getString(R.string.onBoarding_set_location_home));
        } else {
            this.f60937x1.set(i3.c(getApplication(), cameraAvatarInfo.getAvatarName(), cameraAvatarInfo.getAvatarDefault().booleanValue()));
        }
    }

    protected void X() {
        h hVarN = this.f60911m4.N();
        if (hVarN != null) {
            this.f60910k.set(hVarN.e());
            this.f60908i1.set(hVarN.e() ? getApplication().getString(R.string.setting_on) : getApplication().getString(R.string.setting_off));
            if (this.f60905f.get()) {
                this.f60917p1.set(this.f60914o4.A() ? getApplication().getString(R.string.setting_on) : getApplication().getString(R.string.setting_off));
            }
            if (this.f60906g.get()) {
                this.f60930v1.set(this.f60920p4.A() ? getApplication().getString(R.string.setting_on) : getApplication().getString(R.string.setting_off));
            }
        }
    }

    public boolean Z() {
        if (!this.M4.f91842a || !this.f60916p0.get()) {
            return false;
        }
        if (this.Y.get() ? this.f60935w4.I().c() || this.f60935w4.I().d() : this.Z.get()) {
            return false;
        }
        vy.a aVar = new vy.a();
        Boolean bool = Boolean.FALSE;
        aVar.f91844c = bool;
        aVar.f91845d = bool;
        aVar.f91846e = Boolean.valueOf(this.f60911m4.N().e());
        aVar.f91847f = Boolean.valueOf(this.f60928u4.getAreaIntrusionSetting().c());
        aVar.f91848g = Boolean.valueOf(this.f60933v4.getLineCrossingSetting().c());
        aVar.f91849h = Boolean.valueOf(this.f60927t4.getTamperSetting().c());
        aVar.f91850i = Boolean.valueOf(org.apache.commons.lang.b.d(this.f60911m4.N().b()));
        aVar.f91851j = Boolean.valueOf(i.j(this.f60912n4.I()));
        aVar.f91852k = Boolean.valueOf(i.j(this.f60912n4.G()));
        aVar.f91853l = Boolean.valueOf(i.j(this.D4.C()));
        aVar.f91854m = Boolean.valueOf(i.j(this.E4.D()));
        aVar.f91855n = Boolean.valueOf(i.j(this.f60945z4.C()));
        aVar.f91856o = Boolean.valueOf(i.j(this.A4.B()));
        aVar.f91857p = Boolean.valueOf(i.j(this.B4.C()));
        aVar.f91858q = Boolean.valueOf(i.j(this.C4.B()));
        aVar.f91859r = Boolean.valueOf(i.j(this.G4.C()));
        aVar.f91860s = Boolean.valueOf(i.j(this.F4.C()));
        aVar.f91861t = Boolean.valueOf(i.j(this.H4.V1()));
        return this.M4.d(aVar) && aVar.a();
    }

    public void h0() {
        this.f60900b1.set(this.f60911m4.P());
        this.f60916p0.set(this.f60911m4.O());
        boolean zQ = this.f60911m4.Q();
        this.N4 = zQ;
        this.Z.set(zQ);
        this.f60932v3.c(this.f60924r4.V1().N0(new g() { // from class: vy.b
            @Override // df0.g
            public final void accept(Object obj) {
                this.f91862a.W((CameraComponent) obj);
            }
        }, new g() { // from class: vy.c
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                DetectionSettingsViewModel.f0((Throwable) obj);
            }
        }));
    }

    public void j0() {
        this.f60932v3.c(this.f60911m4.g0(this.Z.get()).R0(jf0.a.c()).o0(bf0.a.a()).L0());
    }

    public void k0(LifecycleOwner lifecycleOwner) {
        this.f60926s4.f66181b.observe(lifecycleOwner, new Observer() { // from class: vy.g
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f91866a.g0((Boolean) obj);
            }
        });
    }

    public void m0() {
        this.f60908i1.set(this.f60911m4.N().e() ? getApplication().getString(R.string.setting_on) : getApplication().getString(R.string.setting_off));
        this.f60917p1.set(this.f60914o4.A() ? getApplication().getString(R.string.setting_on) : getApplication().getString(R.string.setting_off));
        this.f60930v1.set(this.f60920p4.A() ? getApplication().getString(R.string.setting_on) : getApplication().getString(R.string.setting_off));
        l0();
        if (this.f60902c.get()) {
            this.f60941y1.set(this.f60927t4.getTamperSetting().c() ? getApplication().getString(R.string.setting_on) : getApplication().getString(R.string.setting_off));
        }
        if (this.f60904e.get()) {
            this.V1.set(this.f60933v4.getLineCrossingSetting().c() ? getApplication().getString(R.string.setting_on) : getApplication().getString(R.string.setting_off));
        }
        if (this.f60903d.get()) {
            this.M1.set(this.f60928u4.getAreaIntrusionSetting().c() ? getApplication().getString(R.string.setting_on) : getApplication().getString(R.string.setting_off));
        }
        if (this.f60913o.get()) {
            this.f60901b2.set(this.f60898a.V(this.f60918p2) ? getApplication().getString(R.string.setting_on) : getApplication().getString(R.string.setting_off));
        }
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.f60932v3.dispose();
    }
}
