package com.tplink.iot.viewmodel.ipcamera.setting;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.cloud.bean.cloudvideo.result.TrialResult;
import com.tplink.iot.view.tapocare.TrialDialogActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libcloud.repository.TCDeviceRepository;
import com.tplink.libcommonapi.HomeRepository;
import com.tplink.libiotcloud.bean.cloudvideo.DeviceCloudProductV2;
import com.tplink.libiotcloud.repository.CloudVideoRepository;
import com.tplink.libtapocameraapi.firmware.FirmwareManager;
import com.tplink.libtapocameraapi.repo.AIDetectionRepository;
import com.tplink.libtapocameraapi.repo.AlarmSettingRepository;
import com.tplink.libtapocameraapi.repo.AntiTheftRepository;
import com.tplink.libtapocameraapi.repo.AreaIntrusionRepository;
import com.tplink.libtapocameraapi.repo.BatteryCamAlarmSettingRepository;
import com.tplink.libtapocameraapi.repo.BatterySettingRepository;
import com.tplink.libtapocameraapi.repo.CameraAPIRepository;
import com.tplink.libtapocameraapi.repo.CameraSettingRepository;
import com.tplink.libtapocameraapi.repo.CommonCameraRepository;
import com.tplink.libtapocameraapi.repo.FirmwareRepository;
import com.tplink.libtapocameraapi.repo.LineCrossingDetectionRepository;
import com.tplink.libtapocameraapi.repo.LiveVideoRepository;
import com.tplink.libtapocameraapi.repo.MotionDetectionRepository;
import com.tplink.libtapocameraapi.repo.NightVisionRepository;
import com.tplink.libtapocameraapi.repo.PatrolModeRepository;
import com.tplink.libtapocameraapi.repo.TamperDetectionRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.bean.DeviceModel;
import com.tplink.libtapocameranetwork.model.BatCamWhiteLampConfig;
import com.tplink.libtapocameranetwork.model.BatteryCapability;
import com.tplink.libtapocameranetwork.model.BatteryPowerSave;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.ComponentType;
import com.tplink.libtapocameranetwork.model.LatestFirmwareInfo;
import com.tplink.libtapocameranetwork.model.NightVisionModeType;
import com.tplink.libtapocameranetwork.model.OptionSwitch;
import com.tplink.libtapocameranetwork.model.ResolutionType;
import com.tplink.libtapocameranetwork.model.SdCardInfoCache;
import com.tplink.libtapocameranetwork.model.SdCardStatus;
import com.tplink.libtapocameranetwork.model.SettingCompositeV2;
import com.tplink.libtapocameranetwork.model.SettingsData;
import com.tplink.libtpappcommonmedia.bean.stream.BitStreamType;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class DeviceSettingNewViewModel extends AndroidViewModel {
    public ObservableBoolean A;
    public ObservableBoolean A4;
    public ObservableBoolean B;
    public ObservableBoolean B4;
    public ObservableBoolean C4;
    public ObservableBoolean D4;
    public ObservableBoolean E4;
    public ObservableBoolean F4;
    public ObservableBoolean G4;
    public ObservableBoolean H;
    public ObservableBoolean H4;
    public ObservableField<String> I;
    public ObservableBoolean I4;
    public ObservableBoolean J4;
    public ObservableBoolean K4;
    public ObservableField<String> L;
    public ObservableBoolean L4;
    public ObservableField<String> M;
    public MutableLiveData<Boolean> M1;
    public ObservableBoolean M4;
    public ObservableBoolean N4;
    public ObservableBoolean O4;
    public ObservableField<String> P;
    public ObservableBoolean P4;
    public ObservableField<String> Q;
    public ObservableBoolean Q4;
    public ObservableBoolean R4;
    public ObservableBoolean S4;
    public ObservableBoolean T4;
    public io.reactivex.disposables.b U4;
    public MutableLiveData<p20.a<String>> V1;
    public ObservableBoolean V2;
    public ObservableBoolean V4;
    public ObservableField<String> W;
    private TCDeviceRepository W4;
    public ObservableField<String> X;
    private String X4;
    public ObservableField<String> Y;

    @Nullable
    public ALCameraDevice Y4;
    public MutableLiveData<Boolean> Z;
    public boolean Z4;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f59916a;

    /* JADX INFO: renamed from: a5, reason: collision with root package name */
    private CameraSettingRepository f59917a5;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ObservableBoolean f59918b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public final ObservableBoolean f59919b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    public MutableLiveData<Boolean> f59920b2;

    /* JADX INFO: renamed from: b5, reason: collision with root package name */
    private FirmwareRepository f59921b5;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ObservableBoolean f59922c;

    /* JADX INFO: renamed from: c5, reason: collision with root package name */
    private CommonCameraRepository f59923c5;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ObservableField<String> f59924d;

    /* JADX INFO: renamed from: d5, reason: collision with root package name */
    private CloudVideoRepository f59925d5;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ObservableField<String> f59926e;

    /* JADX INFO: renamed from: e5, reason: collision with root package name */
    private LineCrossingDetectionRepository f59927e5;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ObservableField<String> f59928f;

    /* JADX INFO: renamed from: f5, reason: collision with root package name */
    private AreaIntrusionRepository f59929f5;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ObservableField<String> f59930g;

    /* JADX INFO: renamed from: g5, reason: collision with root package name */
    private TamperDetectionRepository f59931g5;

    /* JADX INFO: renamed from: h5, reason: collision with root package name */
    private MotionDetectionRepository f59932h5;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ObservableField<String> f59933i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final ObservableField<String> f59934i1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    public MutableLiveData<Boolean> f59935i2;

    /* JADX INFO: renamed from: i5, reason: collision with root package name */
    private AlarmSettingRepository f59936i5;

    /* JADX INFO: renamed from: j5, reason: collision with root package name */
    private BatterySettingRepository f59937j5;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ObservableField<String> f59938k;

    /* JADX INFO: renamed from: k5, reason: collision with root package name */
    private BatteryCamAlarmSettingRepository f59939k5;

    /* JADX INFO: renamed from: l5, reason: collision with root package name */
    private NightVisionRepository f59940l5;

    /* JADX INFO: renamed from: m4, reason: collision with root package name */
    public ObservableBoolean f59941m4;

    /* JADX INFO: renamed from: m5, reason: collision with root package name */
    private AIDetectionRepository f59942m5;

    /* JADX INFO: renamed from: n4, reason: collision with root package name */
    public ObservableBoolean f59943n4;

    /* JADX INFO: renamed from: n5, reason: collision with root package name */
    private PatrolModeRepository f59944n5;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ObservableBoolean f59945o;

    /* JADX INFO: renamed from: o4, reason: collision with root package name */
    public ObservableBoolean f59946o4;

    /* JADX INFO: renamed from: o5, reason: collision with root package name */
    private LiveVideoRepository f59947o5;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ObservableBoolean f59948p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public ObservableBoolean f59949p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private io.reactivex.disposables.a f59950p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    public MediatorLiveData<Boolean> f59951p2;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    public ObservableBoolean f59952p3;

    /* JADX INFO: renamed from: p4, reason: collision with root package name */
    public ObservableBoolean f59953p4;

    /* JADX INFO: renamed from: p5, reason: collision with root package name */
    private AntiTheftRepository f59954p5;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ObservableBoolean f59955q;

    /* JADX INFO: renamed from: q4, reason: collision with root package name */
    public ObservableBoolean f59956q4;

    /* JADX INFO: renamed from: q5, reason: collision with root package name */
    private FirmwareManager f59957q5;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ObservableBoolean f59958r;

    /* JADX INFO: renamed from: r4, reason: collision with root package name */
    public ObservableBoolean f59959r4;

    /* JADX INFO: renamed from: r5, reason: collision with root package name */
    private CameraAPIRepository f59960r5;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ObservableField<String> f59961s;

    /* JADX INFO: renamed from: s4, reason: collision with root package name */
    public ObservableBoolean f59962s4;

    /* JADX INFO: renamed from: s5, reason: collision with root package name */
    private TPIoTClientManager f59963s5;

    /* JADX INFO: renamed from: t4, reason: collision with root package name */
    public ObservableBoolean f59964t4;

    /* JADX INFO: renamed from: t5, reason: collision with root package name */
    private boolean f59965t5;

    /* JADX INFO: renamed from: u4, reason: collision with root package name */
    public ObservableBoolean f59966u4;

    /* JADX INFO: renamed from: u5, reason: collision with root package name */
    private boolean f59967u5;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ObservableBoolean f59968v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private MediatorLiveData<n20.c> f59969v1;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    public MediatorLiveData<String> f59970v2;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    public ObservableBoolean f59971v3;

    /* JADX INFO: renamed from: v4, reason: collision with root package name */
    public ObservableBoolean f59972v4;

    /* JADX INFO: renamed from: v5, reason: collision with root package name */
    private String f59973v5;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ObservableBoolean f59974w;

    /* JADX INFO: renamed from: w4, reason: collision with root package name */
    public ObservableBoolean f59975w4;

    /* JADX INFO: renamed from: w5, reason: collision with root package name */
    public String f59976w5;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public ObservableBoolean f59977x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private MediatorLiveData<n20.w> f59978x1;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    public ObservableBoolean f59979x2;

    /* JADX INFO: renamed from: x4, reason: collision with root package name */
    public ObservableBoolean f59980x4;

    /* JADX INFO: renamed from: x5, reason: collision with root package name */
    private long f59981x5;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ObservableBoolean f59982y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    public MutableLiveData<p20.a<String>> f59983y1;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    public ObservableBoolean f59984y2;

    /* JADX INFO: renamed from: y4, reason: collision with root package name */
    public ObservableBoolean f59985y4;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public ObservableBoolean f59986z;

    /* JADX INFO: renamed from: z4, reason: collision with root package name */
    public ObservableBoolean f59987z4;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f59988a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f59989b;

        static {
            int[] iArr = new int[SdCardStatus.values().length];
            f59989b = iArr;
            try {
                iArr[SdCardStatus.FULL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f59989b[SdCardStatus.INSUFFICIENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f59989b[SdCardStatus.NORMAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f59989b[SdCardStatus.OFFLINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f59989b[SdCardStatus.FORMATTING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f59989b[SdCardStatus.UNFORMATTED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f59989b[SdCardStatus.ABNORMAL.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr2 = new int[NightVisionModeType.values().length];
            f59988a = iArr2;
            try {
                iArr2[NightVisionModeType.SMART.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f59988a[NightVisionModeType.INFRARED.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f59988a[NightVisionModeType.FULL_COLOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f59988a[NightVisionModeType.DOORBELL.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    public DeviceSettingNewViewModel(@NonNull Application application, TPCameraDeviceContext tPCameraDeviceContext) {
        super(application);
        this.f59916a = DeviceSettingNewViewModel.class.getSimpleName();
        boolean z11 = false;
        this.f59918b = new ObservableBoolean(false);
        this.f59922c = new ObservableBoolean(false);
        this.f59924d = new ObservableField<>();
        this.f59926e = new ObservableField<>();
        this.f59928f = new ObservableField<>();
        this.f59930g = new ObservableField<>();
        this.f59933i = new ObservableField<>();
        this.f59938k = new ObservableField<>();
        this.f59945o = new ObservableBoolean(false);
        this.f59948p = new ObservableBoolean(false);
        this.f59955q = new ObservableBoolean(false);
        this.f59958r = new ObservableBoolean(false);
        this.f59961s = new ObservableField<>();
        this.f59968v = new ObservableBoolean(false);
        this.f59974w = new ObservableBoolean(false);
        this.f59977x = new ObservableBoolean(false);
        this.f59982y = new ObservableBoolean(false);
        this.f59986z = new ObservableBoolean(false);
        this.A = new ObservableBoolean(false);
        this.B = new ObservableBoolean(false);
        this.H = new ObservableBoolean(false);
        this.I = new ObservableField<>();
        this.L = new ObservableField<>();
        this.M = new ObservableField<>();
        this.P = new ObservableField<>();
        this.Q = new ObservableField<>();
        this.W = new ObservableField<>();
        this.X = new ObservableField<>();
        this.Y = new ObservableField<>();
        this.Z = new MutableLiveData<>();
        this.f59949p0 = new ObservableBoolean(true);
        ObservableBoolean observableBoolean = new ObservableBoolean(false);
        this.f59919b1 = observableBoolean;
        this.f59934i1 = new ObservableField<>();
        this.f59950p1 = new io.reactivex.disposables.a();
        this.f59969v1 = new MediatorLiveData<>();
        this.f59978x1 = new MediatorLiveData<>();
        this.f59983y1 = new MutableLiveData<>();
        this.M1 = new MutableLiveData<>();
        this.V1 = new MutableLiveData<>();
        this.f59920b2 = new MutableLiveData<>();
        this.f59935i2 = new MutableLiveData<>();
        this.f59951p2 = new MediatorLiveData<>();
        this.f59970v2 = new MediatorLiveData<>();
        this.f59979x2 = new ObservableBoolean(false);
        this.f59984y2 = new ObservableBoolean();
        this.V2 = new ObservableBoolean(false);
        this.f59952p3 = new ObservableBoolean(false);
        this.f59971v3 = new ObservableBoolean(false);
        this.f59941m4 = new ObservableBoolean(false);
        this.f59943n4 = new ObservableBoolean(false);
        this.f59946o4 = new ObservableBoolean(false);
        this.f59953p4 = new ObservableBoolean(false);
        this.f59956q4 = new ObservableBoolean(false);
        this.f59959r4 = new ObservableBoolean(false);
        this.f59962s4 = new ObservableBoolean(false);
        this.f59964t4 = new ObservableBoolean(false);
        this.f59966u4 = new ObservableBoolean(false);
        this.f59972v4 = new ObservableBoolean(false);
        this.f59975w4 = new ObservableBoolean(false);
        this.f59980x4 = new ObservableBoolean(false);
        this.f59985y4 = new ObservableBoolean(false);
        this.f59987z4 = new ObservableBoolean(false);
        this.A4 = new ObservableBoolean(false);
        this.B4 = new ObservableBoolean(false);
        this.C4 = new ObservableBoolean(false);
        this.D4 = new ObservableBoolean(false);
        this.E4 = new ObservableBoolean(false);
        this.F4 = new ObservableBoolean(false);
        this.G4 = new ObservableBoolean(false);
        this.H4 = new ObservableBoolean(false);
        this.I4 = new ObservableBoolean(false);
        this.J4 = new ObservableBoolean(false);
        this.K4 = new ObservableBoolean(false);
        this.L4 = new ObservableBoolean(false);
        this.M4 = new ObservableBoolean(false);
        this.N4 = new ObservableBoolean(false);
        this.O4 = new ObservableBoolean(false);
        this.P4 = new ObservableBoolean(false);
        this.Q4 = new ObservableBoolean(false);
        this.R4 = new ObservableBoolean(false);
        this.S4 = new ObservableBoolean(false);
        this.T4 = new ObservableBoolean(false);
        this.V4 = new ObservableBoolean(false);
        this.f59965t5 = true;
        this.f59967u5 = true;
        this.f59981x5 = 0L;
        String deviceIdMD5 = tPCameraDeviceContext.getDeviceIdMD5();
        this.X4 = deviceIdMD5;
        this.f59973v5 = o0(deviceIdMD5);
        ALCameraDevice cameraDevice = TPIoTClientManager.Y0(this.X4).getCameraDevice();
        this.Y4 = cameraDevice;
        this.Z4 = (cameraDevice == null || cameraDevice.isHasThingOrCloudDevice()) ? false : true;
        this.f59976w5 = tq.b.d(tPCameraDeviceContext.getCameraDevice());
        ObservableBoolean observableBoolean2 = this.f59922c;
        ALCameraDevice aLCameraDevice = this.Y4;
        observableBoolean2.set(aLCameraDevice != null && aLCameraDevice.isSupportIoTCloud());
        ObservableBoolean observableBoolean3 = this.f59918b;
        ALCameraDevice aLCameraDevice2 = this.Y4;
        observableBoolean3.set(aLCameraDevice2 != null && aLCameraDevice2.isFirmwareSupportIoTCloud());
        this.f59917a5 = (CameraSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.X4, CameraSettingRepository.class);
        this.f59921b5 = (FirmwareRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.X4, FirmwareRepository.class);
        this.f59923c5 = (CommonCameraRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.X4, CommonCameraRepository.class);
        this.f59927e5 = (LineCrossingDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.X4, LineCrossingDetectionRepository.class);
        this.f59929f5 = (AreaIntrusionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.X4, AreaIntrusionRepository.class);
        this.f59931g5 = (TamperDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.X4, TamperDetectionRepository.class);
        this.f59932h5 = (MotionDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.X4, MotionDetectionRepository.class);
        this.f59936i5 = (AlarmSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.X4, AlarmSettingRepository.class);
        this.f59937j5 = (BatterySettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.X4, BatterySettingRepository.class);
        this.f59939k5 = (BatteryCamAlarmSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.X4, BatteryCamAlarmSettingRepository.class);
        this.f59940l5 = (NightVisionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.X4, NightVisionRepository.class);
        this.f59942m5 = (AIDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.X4, AIDetectionRepository.class);
        this.f59944n5 = (PatrolModeRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.X4, PatrolModeRepository.class);
        this.f59947o5 = (LiveVideoRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.X4, LiveVideoRepository.class);
        this.f59954p5 = (AntiTheftRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.X4, AntiTheftRepository.class);
        zp.a aVarG = u10.a.g();
        this.W4 = (TCDeviceRepository) s7.b.c(aVarG).a(TCDeviceRepository.class);
        this.f59963s5 = (TPIoTClientManager) s7.b.a(aVarG, TPIoTClientManager.class);
        this.f59960r5 = (CameraAPIRepository) s7.b.a(aVarG, CameraAPIRepository.class);
        this.f59957q5 = (FirmwareManager) s7.b.a(u10.a.g(), FirmwareManager.class);
        this.C4.set(yz.b.f(this.X4));
        this.f59925d5 = (CloudVideoRepository) s7.b.c(aVarG).a(CloudVideoRepository.class);
        ALCameraDevice cameraDevice2 = TPIoTClientManager.Y0(this.X4).getCameraDevice();
        if (cameraDevice2 != null && cameraDevice2.isUserRoleTypeDevice()) {
            z11 = true;
        }
        observableBoolean.set(z11);
        if (cameraDevice2 != null && cameraDevice2.getParentDeviceIDMD5() != null) {
            if (this.f59963s5.s1(cameraDevice2.getParentDeviceIDMD5()) != null) {
                this.L4.set(true);
            }
        }
        this.M4.set(com.tplink.iot.Utils.iot.m.E(cameraDevice2));
        this.f59951p2.addSource(this.f59937j5.f65931d, new Observer() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.d5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f60888a.Y0((BatteryPowerSave) obj);
            }
        });
        this.f59970v2.addSource(this.f59940l5.Z0(), new Observer() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.o5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f61299a.Z0((String) obj);
            }
        });
    }

    private void B0(CameraComponent cameraComponent) {
        this.f59950p1.c(ze0.q.m1(this.f59917a5.B0(cameraComponent), s0(cameraComponent), new df0.c() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.t4
            @Override // df0.c
            public final Object apply(Object obj, Object obj2) {
                return DeviceSettingNewViewModel.T0((Boolean) obj, (Boolean) obj2);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.u4
            @Override // df0.a
            public final void run() throws Exception {
                this.f61539a.Q0();
            }
        }).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.v4
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61557a.R0((Boolean) obj);
            }
        }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.w4
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61620a.S0((Throwable) obj);
            }
        }));
        p0();
    }

    private void C1(boolean z11) {
        uo.h.h(this.X4, z11);
    }

    private void D1(boolean z11) {
        uo.h.k(this.X4, z11);
    }

    private void E1(boolean z11) {
        uo.h.i(this.X4, z11);
    }

    private void F1(ALCameraDevice aLCameraDevice) {
        uo.h.C(aLCameraDevice.getDeviceIdMD5());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H0(io.reactivex.disposables.b bVar) throws Exception {
        this.T4.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I0() throws Exception {
        this.T4.set(false);
    }

    private void J1() {
        g20.m mVarY = this.f59957q5.y(this.X4);
        if (mVarY != null) {
            this.B.set(mVarY.e());
        }
        this.U4 = this.f59921b5.T().D0(new t20.d(1, 5000)).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.m6
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61258a.m1((LatestFirmwareInfo) obj);
            }
        }, new bb.d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K0(Throwable th2) throws Exception {
        K1(R.string.general_failed);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L0(io.reactivex.disposables.b bVar) throws Exception {
        this.T4.set(true);
        this.f59950p1.c(bVar);
    }

    private void L1(String str) {
        this.f59983y1.postValue(new p20.a<>(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M0() throws Exception {
        this.T4.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M1, reason: merged with bridge method [inline-methods] */
    public void J0() {
        this.f59950p1.c(ze0.q.f1(3L, TimeUnit.SECONDS).R0(jf0.a.c()).o0(bf0.a.a()).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.g6
            @Override // df0.a
            public final void run() throws Exception {
                this.f61133a.n1();
            }
        }).L0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N0(CameraComponent cameraComponent, SettingCompositeV2 settingCompositeV2) throws Exception {
        if (settingCompositeV2 != null) {
            if (settingCompositeV2.getLensMaskInfo() != null) {
                this.f59982y.set("on".equals(settingCompositeV2.getLensMaskInfo().getEnabled()));
                if (cameraComponent.getComponent(ComponentType.LEN_MASK) == 2) {
                    this.f59986z.set(false);
                } else {
                    this.f59986z.set(this.f59982y.get());
                }
            }
            if (settingCompositeV2.getMotionDetectionInfo() != null) {
                this.f59932h5.f0(settingCompositeV2.getMotionDetectionInfo());
            }
            if (cameraComponent.isSupportCameraAlarm() && settingCompositeV2.getAlarmInfo() != null) {
                this.f59936i5.i1("on".equals(settingCompositeV2.getAlarmInfo().getEnabled()));
            }
            if (cameraComponent.isSupportBatCamAlarm() && settingCompositeV2.getBatCamAlarmConfig() != null) {
                this.f59939k5.A0("on".equals(settingCompositeV2.getBatCamAlarmConfig().getEnabled()));
            }
            if (cameraComponent.isSupportBatCamAlarmConnectHub() && settingCompositeV2.getHubSirenEnable() != null) {
                this.f59939k5.F0(settingCompositeV2.getHubSirenEnable());
            }
            if (cameraComponent.hasComponent(ComponentType.BATTERY)) {
                if (settingCompositeV2.getChargingPrivacyModeStatus() != null) {
                    boolean zIsOn = OptionSwitch.isOn(settingCompositeV2.getChargingPrivacyModeStatus().getEnabled());
                    this.f59937j5.y0(zIsOn);
                    this.X.set(zIsOn ? getApplication().getString(R.string.setting_on) : getApplication().getString(R.string.setting_off));
                }
                if (settingCompositeV2.getBatteryPowerSave() != null) {
                    this.f59937j5.i0(settingCompositeV2.getBatteryPowerSave());
                }
            }
            if (cameraComponent.isSupportLineCrossingDetection() && settingCompositeV2.getLineCrossingDetectionInfo() != null) {
                this.f59927e5.a0(settingCompositeV2.getLineCrossingDetectionInfo());
            }
            if (cameraComponent.isSupportIntrusionDetection() && settingCompositeV2.getIntrusionDetectionInfo() != null) {
                this.f59929f5.h0(settingCompositeV2.getIntrusionDetectionInfo());
            }
            if (cameraComponent.isSupportTamperDetection() && settingCompositeV2.getTamperDetectConfig() != null) {
                this.f59931g5.I(settingCompositeV2.getTamperDetectConfig());
            }
            if (cameraComponent.isSupportNightVision()) {
                if (settingCompositeV2.getNightVisionCapability() != null) {
                    this.f59940l5.d2(settingCompositeV2.getNightVisionCapability());
                    this.f59940l5.c2(settingCompositeV2.getNightVisionMode());
                }
                if (cameraComponent.isSupportWhiteLampConfig()) {
                    this.f59940l5.f2(settingCompositeV2.getWhiteLampConfig());
                }
            }
            if (settingCompositeV2.getRecordPlanInfo() != null) {
                this.f59917a5.O1(settingCompositeV2.getRecordPlanInfo());
            }
            if (cameraComponent.isSupportBabyCry() && settingCompositeV2.getBabyCryDetectionInfo() != null) {
                this.f59942m5.T(settingCompositeV2.getBabyCryDetectionInfo());
            }
            if (cameraComponent.isSupportPersonDetection() && settingCompositeV2.getHumanRecognitionInfo() != null) {
                this.f59942m5.U(settingCompositeV2.getHumanRecognitionInfo());
            }
            if (cameraComponent.isBatteryV1()) {
                this.N4.set(true);
                this.f59938k.set(getApplication().getString(R.string.privacy_mode_when_charging_title_short));
            }
            if (cameraComponent.isSupportBatteryV2()) {
                x0(cameraComponent, settingCompositeV2.getBatteryCapability());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean O0(SettingCompositeV2 settingCompositeV2) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P0(CameraComponent cameraComponent) throws Exception {
        ObservableBoolean observableBoolean = this.f59922c;
        ALCameraDevice aLCameraDevice = this.Y4;
        boolean z11 = false;
        observableBoolean.set(aLCameraDevice != null && aLCameraDevice.isSupportIoTCloud());
        ObservableBoolean observableBoolean2 = this.f59918b;
        ALCameraDevice aLCameraDevice2 = this.Y4;
        observableBoolean2.set(aLCameraDevice2 != null && aLCameraDevice2.isFirmwareSupportIoTCloud());
        this.f59953p4.set(cameraComponent.hasComponent(ComponentType.ALERT));
        this.f59956q4.set(cameraComponent.hasComponent(ComponentType.BAT_CAM_ALARM));
        this.f59941m4.set(cameraComponent.hasComponent(ComponentType.RECORD));
        this.f59946o4.set(cameraComponent.hasComponent(ComponentType.DETECTION));
        this.f59971v3.set(cameraComponent.hasComponent(ComponentType.SD_CARD));
        this.f59972v4.set(cameraComponent.hasComponent(ComponentType.TIME_ZONE));
        this.f59980x4.set(cameraComponent.hasComponent(ComponentType.BATTERY));
        this.f59985y4.set(cameraComponent.hasComponent(ComponentType.CLIPS));
        this.f59987z4.set(cameraComponent.hasComponent(ComponentType.VIDEO_ROTATION));
        this.V2.set(cameraComponent.isSupportSystemComponent());
        this.f59952p3.set(cameraComponent.hasComponent(ComponentType.BAT_CAM_SYSTEM));
        this.f59943n4.set(cameraComponent.hasComponent(ComponentType.LED));
        this.F4.set(cameraComponent.getComponent(ComponentType.VIDEO) >= 2 && !this.f59947o5.X());
        this.G4.set(cameraComponent.isSupportVideoUpperV3() && this.f59947o5.X());
        this.E4.set(cameraComponent.hasComponent(ComponentType.DEVICE_SHARE));
        this.A4.set(cameraComponent.hasComponent(ComponentType.BLOCK_ZONE));
        this.B4.set(cameraComponent.isSupportMsgPush());
        this.f59959r4.set(cameraComponent.isSupportNightVision());
        this.f59962s4.set(cameraComponent.isSupportDnSwitchMode());
        this.f59964t4.set(cameraComponent.isSupportWhiteLampConfig());
        this.J4.set(cameraComponent.isSupportInfLamp());
        ObservableBoolean observableBoolean3 = this.R4;
        if (cameraComponent.isSupportInfLamp() && !cameraComponent.isSupportNightVision()) {
            z11 = true;
        }
        observableBoolean3.set(z11);
        this.f59966u4.set(cameraComponent.isSupportWhitelampStatusV3());
        this.I4.set(cameraComponent.isSupportPatrol());
        this.K4.set(cameraComponent.isSupportFloodLight());
        this.O4.set(cameraComponent.isSupportAntiTheft());
        this.P4.set(cameraComponent.isSupportRing());
        this.Q4.set(cameraComponent.isSupportWakeUp());
        this.S4.set(cameraComponent.isSupportSmartLightNight());
        if (this.f59946o4.get() && (this.f59953p4.get() || this.f59956q4.get())) {
            this.Y.set(getApplication().getString(R.string.setting_detection_and_alerts));
        } else if (this.f59946o4.get()) {
            this.Y.set(getApplication().getString(R.string.setting_detection));
        }
        if (cameraComponent.hasComponent(ComponentType.FIRMWARE)) {
            this.f59975w4.set(true);
            J1();
        }
        B0(cameraComponent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q0() throws Exception {
        this.T4.set(false);
        if (this.f59965t5) {
            this.f59965t5 = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R0(Boolean bool) throws Exception {
        y0();
        SettingsData settingsDataU0 = this.f59917a5.u0();
        if (this.f59943n4.get()) {
            this.f59955q.set(settingsDataU0.isLedEnable());
        }
        if (this.f59987z4.get()) {
            this.f59948p.set(settingsDataU0.getImageFlipEnable());
        }
        this.f59961s.set(getApplication().getString(settingsDataU0.isRebootEnable() ? R.string.common_on : R.string.common_off));
        if (this.f59972v4.get()) {
            this.f59930g.set(n00.a.c(settingsDataU0.getTimezone()));
        }
        if (settingsDataU0.getCameraInfo() != null) {
            this.f59924d.set(settingsDataU0.getCameraInfo().getName());
            this.f59926e.set(com.tplink.iot.Utils.iot.m.q(settingsDataU0.getCameraInfo().getModel()));
        }
        if (this.f59943n4.get()) {
            this.f59974w.set(true);
        }
        U1();
        this.f59968v.set(true);
        this.A.set(true);
        this.f59977x.set(true);
        if (this.G4.get()) {
            S1();
        } else if (this.F4.get()) {
            V1(settingsDataU0);
        }
        this.L.set(this.f59944n5.L() ? getApplication().getString(R.string.setting_on) : getApplication().getString(R.string.setting_off));
        this.M.set(this.f59954p5.K() ? getApplication().getString(R.string.setting_on) : getApplication().getString(R.string.setting_off));
        Y1(settingsDataU0);
        X1();
        this.D4.set(com.tplink.iot.Utils.iot.m.g(ComponentType.BLOCK_ZONE, this.X4));
        if (this.f59947o5.Q() != null) {
            this.F4.set(!this.f59947o5.X());
        }
    }

    private void R1() {
        this.T4.set(true);
        this.f59950p1.c(this.f59960r5.n(this.X4).R0(jf0.a.c()).o0(bf0.a.a()).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.j5
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61191a.t1((Boolean) obj);
            }
        }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.k5
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61216a.u1((Throwable) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S0(Throwable th2) throws Exception {
        qb0.a.g(this.f59916a, th2, "Camera Settings initImpl error: " + th2.getMessage() + "\n", new Object[0]);
        th2.printStackTrace();
        if (this.f59965t5) {
            K1(R.string.general_failed);
        }
    }

    private void S1() {
        if (n40.a.c(this.X4)) {
            this.f59934i1.set(AppContext.f64084c.getString(R.string.video_play_mode_auto));
        } else {
            n40.a.a(this.X4, new w70.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.b5
                @Override // w70.a
                public final void a(Object obj) {
                    this.f60723a.v1((BitStreamType) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean T0(Boolean bool, Boolean bool2) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U0(boolean z11, DeviceCloudProductV2 deviceCloudProductV2) throws Exception {
        if (deviceCloudProductV2 != null) {
            TrialResult trial = deviceCloudProductV2.getTrial();
            if (deviceCloudProductV2.getTrialQualified() && !com.tplink.iot.Utils.iot.m.Q(this.X4)) {
                this.H4.set(true);
                this.f59945o.set(false);
                this.f59933i.set(String.format(getApplication().getString(R.string.tapo_care_trial_close_tip), "30"));
                return;
            }
            if (trial == null || !"active".equals(trial.getStatus())) {
                return;
            }
            this.H4.set(true);
            this.f59945o.set(true);
            long endTime = (trial.getEndTime() - deviceCloudProductV2.getTimestamp()) / 86400000;
            this.f59981x5 = endTime;
            if (endTime > 1) {
                this.f59933i.set(getApplication().getResources().getString(R.string.tapo_care_trial_open_tip2, this.f59981x5 + ""));
            } else {
                this.f59933i.set(getApplication().getResources().getString(R.string.tapo_care_trial_open_tip, this.f59981x5 + ""));
            }
            if (z11) {
                this.f59935i2.postValue(Boolean.TRUE);
            }
        }
    }

    private void U1() {
        if (this.f59941m4.get()) {
            this.f59958r.set(this.f59917a5.M0() && this.H.get());
        }
    }

    private void V1(SettingsData settingsData) {
        this.f59934i1.set(getApplication().getString(t0(settingsData.getResolutionType())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W0(DeviceCloudProductV2 deviceCloudProductV2) throws Exception {
        if (deviceCloudProductV2 != null) {
            TrialResult trial = deviceCloudProductV2.getTrial();
            if (deviceCloudProductV2.getTrialQualified() && !com.tplink.iot.Utils.iot.m.Q(this.X4)) {
                this.H4.set(true);
                this.f59945o.set(false);
                this.f59933i.set(String.format(getApplication().getString(R.string.tapo_care_trial_close_tip), "30"));
                return;
            }
            if (trial == null || !"active".equals(trial.getStatus())) {
                if (trial == null || trial.getRemainTime() != 0) {
                    return;
                }
                this.f59945o.set(false);
                this.H4.set(false);
                K1(R.string.cancel_trial_tip);
                return;
            }
            this.H4.set(true);
            this.f59945o.set(true);
            long endTime = (trial.getEndTime() - deviceCloudProductV2.getTimestamp()) / 86400000;
            this.f59981x5 = endTime;
            if (endTime > 1) {
                this.f59933i.set(getApplication().getResources().getString(R.string.tapo_care_trial_open_tip2, this.f59981x5 + ""));
                return;
            }
            this.f59933i.set(getApplication().getResources().getString(R.string.tapo_care_trial_open_tip, this.f59981x5 + ""));
        }
    }

    private void X1() {
        boolean zI0 = this.f59917a5.I0();
        boolean zA = this.f59936i5.A();
        boolean zA2 = this.f59939k5.A();
        this.I.set((this.f59953p4.get() || this.f59956q4.get()) ? (zI0 && (zA || zA2)) ? getApplication().getString(R.string.setting_on) : (zA || zA2 || !zI0) ? getApplication().getString(R.string.setting_off) : getApplication().getString(R.string.setting_detection_only) : zI0 ? getApplication().getString(R.string.setting_on) : getApplication().getString(R.string.setting_off));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Y0(BatteryPowerSave batteryPowerSave) {
        this.f59951p2.postValue(Boolean.valueOf(E0()));
    }

    private void Y1(SettingsData settingsData) {
        BatCamWhiteLampConfig batCamWhiteLampConfig;
        ALCameraDevice aLCameraDevice = this.Y4;
        int i11 = (aLCameraDevice == null || DeviceModel.fromValue(aLCameraDevice.getDeviceModel()) != DeviceModel.CAMERA_C420) ? R.string.camera_setting_night_vision_infrared : R.string.camera_setting_night_vision_white_black_mode;
        if (this.f59962s4.get()) {
            if (this.f59940l5.o1()) {
                this.P.set(getApplication().getString(i11));
            } else {
                this.P.set(getApplication().getString(R.string.camera_setting_night_vision_starlight));
            }
        } else if (this.f59959r4.get()) {
            this.f59940l5.e2(settingsData.getImageFlip());
            if (settingsData.getImageFlip() != null && settingsData.getImageFlip().getNightVisionModeType() != null) {
                Z1(settingsData.getImageFlip().getNightVisionModeType());
            }
            if (this.f59940l5.getNightVisionMode() != null) {
                Z1(this.f59940l5.getNightVisionMode());
            }
        }
        if (!this.f59966u4.get() || !this.f59952p3.get() || (batCamWhiteLampConfig = settingsData.getBatCamWhiteLampConfig()) == null || batCamWhiteLampConfig.getWtlIntensityLevel() == null) {
            return;
        }
        try {
            this.f59940l5.X1(batCamWhiteLampConfig);
        } catch (Exception e11) {
            qb0.a.e("updateNightVision failed: " + e11.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z0(String str) {
        this.f59970v2.postValue(str);
    }

    private void Z1(NightVisionModeType nightVisionModeType) {
        int i11;
        int i12;
        ALCameraDevice aLCameraDevice = this.Y4;
        if (aLCameraDevice == null || DeviceModel.fromValue(aLCameraDevice.getDeviceModel()) != DeviceModel.CAMERA_C420) {
            i11 = R.string.camera_setting_night_vision_infrared;
            i12 = R.string.camera_setting_night_vision_full_color;
        } else {
            i11 = R.string.camera_setting_night_vision_white_black_mode;
            i12 = R.string.camera_setting_night_vision_color_mode;
        }
        int i13 = a.f59988a[nightVisionModeType.ordinal()];
        if (i13 == 1) {
            this.P.set(getApplication().getString(R.string.camera_setting_night_vision_smart));
            return;
        }
        if (i13 == 2) {
            this.P.set(getApplication().getString(i11));
        } else if (i13 == 3) {
            this.P.set(getApplication().getString(i12));
        } else {
            if (i13 != 4) {
                return;
            }
            this.P.set(getApplication().getString(R.string.camera_setting_night_vision_doorbell));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a1(io.reactivex.disposables.b bVar) throws Exception {
        this.T4.set(true);
        this.f59968v.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b1() throws Exception {
        this.T4.set(false);
        this.f59968v.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d1(Throwable th2) throws Exception {
        this.f59948p.set(!r2.get());
        K1(R.string.general_failed);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e1(io.reactivex.disposables.b bVar) throws Exception {
        this.T4.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f1() throws Exception {
        this.T4.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h1(Throwable th2) throws Exception {
        this.f59955q.set(!r2.get());
        K1(R.string.general_failed);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i1(io.reactivex.disposables.b bVar) throws Exception {
        this.T4.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j1() throws Exception {
        this.T4.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k1(Boolean bool) throws Exception {
        E1(this.f59958r.get());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l1(Throwable th2) throws Exception {
        this.f59958r.set(!r2.get());
        K1(R.string.general_failed);
    }

    private void m0() {
        this.f59960r5.l(this.X4).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m1(LatestFirmwareInfo latestFirmwareInfo) throws Exception {
        qb0.a.f("FirmwareManager", "CameraSetting FirmwareVersion: " + latestFirmwareInfo.getVersion());
        this.f59957q5.J(this.X4, latestFirmwareInfo);
        if (latestFirmwareInfo.getVersion() != null) {
            this.B.set(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n1() throws Exception {
        this.T4.set(false);
        this.M1.postValue(Boolean.TRUE);
    }

    private String o0(String str) {
        TPCameraDeviceContext tPCameraDeviceContextY0;
        ALCameraDevice cameraDevice;
        if (str == null || (tPCameraDeviceContextY0 = TPIoTClientManager.Y0(str)) == null || (cameraDevice = tPCameraDeviceContextY0.getCameraDevice()) == null || cameraDevice.getDeviceId() == null) {
            return null;
        }
        return cameraDevice.getDeviceId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o1(io.reactivex.disposables.b bVar) throws Exception {
        this.T4.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p1(Boolean bool) throws Exception {
        m0();
        J0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q1(Throwable th2) throws Exception {
        this.T4.set(false);
        K1(R.string.general_failed);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t r1(CameraComponent cameraComponent) throws Exception {
        return this.f59917a5.y0(cameraComponent);
    }

    private ze0.q<Boolean> s0(final CameraComponent cameraComponent) {
        return this.f59917a5.C0(cameraComponent).G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.l5
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61239a.N0(cameraComponent, (SettingCompositeV2) obj);
            }
        }).i0(new df0.l() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.m5
            @Override // df0.l
            public final Object apply(Object obj) {
                return DeviceSettingNewViewModel.O0((SettingCompositeV2) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s1(SdCardStatus sdCardStatus) throws Exception {
        y0();
    }

    private int t0(ResolutionType resolutionType) {
        return (resolutionType == ResolutionType.HD_4M || resolutionType == ResolutionType.HD_5M) ? R.string.video_quality_4mp_2k_qhd : resolutionType == ResolutionType.HD_3M ? R.string.video_quality_3mp_2k : resolutionType == ResolutionType.HD_1080P ? R.string.video_quality_1080p : (resolutionType != ResolutionType.HD_720P && resolutionType == ResolutionType.VGA_360P) ? R.string.video_quality_360p : R.string.video_quality_720p;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t1(Boolean bool) throws Exception {
        if (!TextUtils.isEmpty(this.X4)) {
            uo.h.B(this.X4);
        }
        J0();
        hf.a().b(this.X4).i0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u1(Throwable th2) throws Exception {
        this.T4.set(false);
        if (th2 != null && th2.getMessage() != null) {
            qb0.a.f(AbstractSmartDevice.reset, "removeCamera--fail reason" + th2.getMessage());
        }
        K1(R.string.general_failed);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v1(BitStreamType bitStreamType) {
        if (bitStreamType == null) {
            bitStreamType = n40.a.b(this.X4);
        }
        if (BitStreamType.MAIN_HD == bitStreamType) {
            this.f59934i1.set(com.tplink.iot.Utils.iot.m.t(this.f59947o5.M()));
        } else {
            this.f59934i1.set(com.tplink.iot.Utils.iot.m.t(this.f59947o5.N()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w1(io.reactivex.disposables.b bVar) throws Exception {
        this.T4.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x1() throws Exception {
        this.T4.set(false);
    }

    private void y0() {
        SdCardInfoCache sdCardInfoCache;
        if (!this.f59971v3.get() || (sdCardInfoCache = this.f59917a5.u0().getSdCardInfoCache()) == null) {
            return;
        }
        SdCardStatus status = sdCardInfoCache.getStatus();
        this.f59949p0.set(status != SdCardStatus.OFFLINE || this.f59952p3.get());
        if (status == null) {
            return;
        }
        this.Z.postValue(Boolean.valueOf(SdCardStatus.FORMATTING.getRaw().equals(status.getRaw())));
        switch (a.f59989b[status.ordinal()]) {
            case 1:
            case 2:
                if (!sdCardInfoCache.getLoopEnable()) {
                    this.W.set(getApplication().getString(R.string.setting_storage_not_enough_storage));
                } else {
                    this.W.set(getApplication().getString(R.string.device_setting_good));
                }
                break;
            case 3:
                if (!sdCardInfoCache.getLoopEnable() && TextUtils.equals(sdCardInfoCache.getFreeSpace(), "0B")) {
                    this.W.set(getApplication().getString(R.string.setting_storage_not_enough_storage));
                } else {
                    this.W.set(getApplication().getString(R.string.device_setting_good));
                }
                break;
            case 4:
                this.W.set(getApplication().getString(R.string.setting_no_sdcard));
                break;
            case 5:
                this.W.set(getApplication().getString(R.string.device_setting_formatting));
                break;
            case 6:
                this.W.set(getApplication().getString(R.string.setting_storage_unformatted));
                break;
            case 7:
                this.W.set(getApplication().getString(R.string.setting_storage_unidentified));
                break;
        }
        this.H.set(status == SdCardStatus.NORMAL);
        if (status == SdCardStatus.FULL && sdCardInfoCache.getLoopEnable()) {
            this.W.set(getApplication().getString(R.string.device_setting_good));
            this.H.set(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z1(Throwable th2) throws Exception {
        K1(R.string.general_failed);
    }

    public void A0() {
        this.f59950p1.c(this.f59923c5.V1().N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.s4
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61476a.P0((CameraComponent) obj);
            }
        }, new bb.d()));
    }

    public void C0() {
        ALCameraDevice aLCameraDevice = this.Y4;
        if (aLCameraDevice != null) {
            this.f59924d.set(aLCameraDevice.getDeviceAlias());
            this.f59926e.set(com.tplink.iot.Utils.iot.m.q(this.Y4.getModel()));
            p0();
        }
    }

    public void D0(final boolean z11) {
        if (yz.b.f(this.X4)) {
            this.f59950p1.c(com.tplink.iot.Utils.iot.m.n(this.X4, true).G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.k6
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f61217a.U0(z11, (DeviceCloudProductV2) obj);
                }
            }).E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.l6
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    DeviceSettingNewViewModel.V0((Throwable) obj);
                }
            }).L0());
        }
    }

    public boolean E0() {
        return this.f59937j5.e0();
    }

    public boolean F0() {
        CameraSettingRepository cameraSettingRepository = this.f59917a5;
        return (cameraSettingRepository == null || cameraSettingRepository.u0() == null || this.f59917a5.u0().getTimezone() == null) ? false : true;
    }

    public void G0() {
        if (yz.b.f(this.X4)) {
            this.f59950p1.c(com.tplink.iot.Utils.iot.m.n(this.X4, true).G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.i6
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f61171a.W0((DeviceCloudProductV2) obj);
                }
            }).E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.j6
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    DeviceSettingNewViewModel.X0((Throwable) obj);
                }
            }).L0());
        }
    }

    public void G1() {
        if (this.f59968v.get()) {
            D1(this.f59948p.get());
            this.f59950p1.c(this.f59917a5.J1(this.f59948p.get()).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.c5
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60866a.a1((io.reactivex.disposables.b) obj);
                }
            }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.e5
                @Override // df0.a
                public final void run() throws Exception {
                    this.f60958a.b1();
                }
            }).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.f5
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    DeviceSettingNewViewModel.c1((Boolean) obj);
                }
            }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.g5
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f61132a.d1((Throwable) obj);
                }
            }));
        }
    }

    public void H1() {
        if (this.f59974w.get()) {
            C1(this.f59955q.get());
            this.f59950p1.c(this.f59917a5.K1(this.f59955q.get()).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.x4
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f61637a.e1((io.reactivex.disposables.b) obj);
                }
            }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.y4
                @Override // df0.a
                public final void run() throws Exception {
                    this.f61655a.f1();
                }
            }).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.z4
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    DeviceSettingNewViewModel.g1((Boolean) obj);
                }
            }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.a5
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60374a.h1((Throwable) obj);
                }
            }));
        }
    }

    public void I1() {
        if (this.f59977x.get()) {
            this.f59950p1.c(this.f59917a5.F1(this.f59958r.get()).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.n5
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f61279a.i1((io.reactivex.disposables.b) obj);
                }
            }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.p5
                @Override // df0.a
                public final void run() throws Exception {
                    this.f61319a.j1();
                }
            }).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.q5
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f61437a.k1((Boolean) obj);
                }
            }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.r5
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f61458a.l1((Throwable) obj);
                }
            }));
            if (this.f59958r.get()) {
                if (this.f59917a5.G0() && this.f59917a5.J0()) {
                    this.V1.postValue(new p20.a<>("both"));
                    return;
                }
                if (this.f59917a5.G0()) {
                    this.V1.postValue(new p20.a<>("detect"));
                } else if (this.f59917a5.J0()) {
                    this.V1.postValue(new p20.a<>("record"));
                } else {
                    this.V1.postValue(new p20.a<>("empty"));
                }
            }
        }
    }

    public void K1(@StringRes int i11) {
        L1(getApplication().getResources().getString(i11));
    }

    public void N1() {
        CameraSettingRepository cameraSettingRepository = this.f59917a5;
        if (cameraSettingRepository == null) {
            K1(R.string.general_failed);
        } else {
            this.f59950p1.c(cameraSettingRepository.D1().H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.s5
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f61477a.o1((io.reactivex.disposables.b) obj);
                }
            }).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.t5
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f61498a.p1((Boolean) obj);
                }
            }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.u5
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f61540a.q1((Throwable) obj);
                }
            }));
        }
    }

    public void O1() {
        CameraSettingRepository cameraSettingRepository;
        if (!this.f59979x2.get() || (cameraSettingRepository = this.f59917a5) == null || cameraSettingRepository.u0() == null || this.f59917a5.u0().getCameraInfo() == null) {
            return;
        }
        this.f59924d.set(this.f59917a5.u0().getCameraInfo().getName());
        if (this.f59972v4.get()) {
            this.f59930g.set(n00.a.c(this.f59917a5.u0().getTimezone()));
        }
        if (this.f59971v3.get()) {
            y0();
        }
        this.f59961s.set(getApplication().getString(this.f59917a5.u0().isRebootEnable() ? R.string.common_on : R.string.common_off));
    }

    @SuppressLint({"CheckResult"})
    public void P1() {
        this.f59923c5.V1().P(new df0.l() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.h5
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f61150a.r1((CameraComponent) obj);
            }
        }).M0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.i5
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61170a.s1((SdCardStatus) obj);
            }
        });
    }

    public void Q1() {
        ALCameraDevice aLCameraDevice = this.Y4;
        if (aLCameraDevice != null) {
            F1(aLCameraDevice);
        }
        R1();
    }

    public void T1() {
        int i11 = z0() ? 2 : 1;
        CameraSettingRepository cameraSettingRepository = this.f59917a5;
        this.f59950p1.c(cameraSettingRepository.E1(cameraSettingRepository.z0(i11)).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.c6
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f60867a.w1((io.reactivex.disposables.b) obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.d6
            @Override // df0.a
            public final void run() throws Exception {
                this.f60889a.x1();
            }
        }).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.e6
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                DeviceSettingNewViewModel.y1((Boolean) obj);
            }
        }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.f6
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f60977a.z1((Throwable) obj);
            }
        }));
    }

    public void W1(LifecycleOwner lifecycleOwner) {
        this.f59969v1.observe(lifecycleOwner, new Observer() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.v5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DeviceSettingNewViewModel.A1((n20.c) obj);
            }
        });
        this.f59978x1.observe(lifecycleOwner, new Observer() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.w5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DeviceSettingNewViewModel.B1((n20.w) obj);
            }
        });
    }

    public void k0(String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        this.f59950p1.c(((HomeRepository) s7.b.a(u10.a.g(), HomeRepository.class)).f(arrayList).o(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.x5
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61638a.H0((io.reactivex.disposables.b) obj);
            }
        }).k(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.y5
            @Override // df0.a
            public final void run() throws Exception {
                this.f61656a.I0();
            }
        }).l(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.a6
            @Override // df0.a
            public final void run() throws Exception {
                this.f60375a.J0();
            }
        }).m(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.b6
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f60724a.K0((Throwable) obj);
            }
        }).C());
    }

    public ze0.q<Boolean> l0() {
        return this.f59917a5.F1(false).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.z5
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61669a.L0((io.reactivex.disposables.b) obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.h6
            @Override // df0.a
            public final void run() throws Exception {
                this.f61151a.M0();
            }
        }).E(new bb.d());
    }

    public String n0() {
        return this.f59973v5;
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.f59951p2.removeSource(this.f59937j5.f65931d);
        this.f59970v2.removeSource(this.f59940l5.Z0());
        this.f59950p1.dispose();
        io.reactivex.disposables.b bVar = this.U4;
        if (bVar != null) {
            bVar.dispose();
        }
    }

    public void p0() {
        if (this.Y4 != null) {
            this.f59928f.set(com.tplink.iot.Utils.iot.q.e(getApplication(), this.Y4));
        } else {
            this.f59928f.set(getApplication().getString(R.string.onBoarding_set_location_home));
        }
    }

    public long q0() {
        return this.f59981x5;
    }

    public SdCardStatus r0() {
        if (this.f59917a5.u0().getSdCardInfoCache() != null) {
            return this.f59917a5.u0().getSdCardInfoCache().getStatus();
        }
        return null;
    }

    public MutableLiveData<String> u0() {
        return this.f59940l5.Z0();
    }

    public void v0(Activity activity, String str) {
        TrialDialogActivity.gh(activity, com.tplink.libbaseui.base.utils.v.q(com.tplink.iot.Utils.iot.m.o(str), com.tplink.iot.Utils.iot.m.r(str)));
    }

    public void w0(Activity activity, String str) {
        TrialDialogActivity.fh(activity, com.tplink.libbaseui.base.utils.v.r(com.tplink.iot.Utils.iot.m.o(str), com.tplink.iot.Utils.iot.m.r(str)));
    }

    public void x0(CameraComponent cameraComponent, BatteryCapability batteryCapability) {
        if (batteryCapability == null) {
            return;
        }
        this.f59937j5.z0(batteryCapability);
        cameraComponent.setSupportUseBatteryWhileCharging(TextUtils.equals("1", batteryCapability.getSupportChargingUse()));
        cameraComponent.setSupportAdapterMode(TextUtils.equals("1", batteryCapability.getSupportAdapterMode()));
        cameraComponent.setSupportBatteryUseTime(TextUtils.equals("1", batteryCapability.getSupportBatteryUseTime()));
        cameraComponent.setSupportChargingPrivacyMode(TextUtils.equals("1", batteryCapability.getSupportChargingPrivacyMode()));
        this.N4.set(cameraComponent.getSupportUseBatteryWhileCharging());
        if (cameraComponent.getSupportAdapterMode() && cameraComponent.getSupportChargingPrivacyMode()) {
            this.f59938k.set(getApplication().getString(R.string.battery_charging_use_setting));
        }
    }

    public boolean z0() {
        return this.f59917a5.I0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void A1(n20.c cVar) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void B1(n20.w wVar) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void V0(Throwable th2) throws Exception {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void X0(Throwable th2) throws Exception {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c1(Boolean bool) throws Exception {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void g1(Boolean bool) throws Exception {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void y1(Boolean bool) throws Exception {
    }
}
