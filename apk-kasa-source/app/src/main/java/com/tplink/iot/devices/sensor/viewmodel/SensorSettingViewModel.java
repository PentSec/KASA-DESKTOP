package com.tplink.iot.devices.sensor.viewmodel;

import android.app.Application;
import androidx.arch.core.util.Function;
import androidx.databinding.ObservableBoolean;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.tplink.iot.cloud.bean.thing.common.MsgPushSetting;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libtapoiotapi.repository.child.SensorRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtpnetwork.IoTNetwork.bean.hub.AlarmVolume;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.params.DoubleClickInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.result.SensorAlarmConfig;
import com.tplinkra.db.android.model.Device;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;

/* JADX INFO: compiled from: SensorSettingViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010Z\u001a\u00020Y\u0012\u0006\u0010\\\u001a\u00020[¢\u0006\u0004\b]\u0010^J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0010\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0016J\b\u0010\n\u001a\u00020\tH\u0016J\b\u0010\u000b\u001a\u00020\tH\u0016J\u0006\u0010\f\u001a\u00020\tJ\u0006\u0010\r\u001a\u00020\tJ\u0006\u0010\u000e\u001a\u00020\tJ\u0006\u0010\u000f\u001a\u00020\tJ\u0010\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\u001b\u0010\u0016\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u001b\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010!\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010&\u001a\u00020\"8\u0006¢\u0006\f\n\u0004\b\n\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010(\u001a\u00020\"8\u0006¢\u0006\f\n\u0004\b\b\u0010#\u001a\u0004\b'\u0010%R\u0017\u0010+\u001a\u00020\"8\u0006¢\u0006\f\n\u0004\b)\u0010#\u001a\u0004\b*\u0010%R\u0017\u0010.\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b,\u0010\u001e\u001a\u0004\b-\u0010 R\u0017\u00101\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b/\u0010\u001e\u001a\u0004\b0\u0010 R\u0017\u00103\u001a\u00020\"8\u0006¢\u0006\f\n\u0004\b\u001e\u0010#\u001a\u0004\b2\u0010%R%\u00109\u001a\u0010\u0012\f\u0012\n 4*\u0004\u0018\u00010\u00170\u00170\u00068\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u001d\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00170\u00068\u0006¢\u0006\f\n\u0004\b:\u00106\u001a\u0004\b;\u00108R\u001d\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00040\u00068\u0006¢\u0006\f\n\u0004\b=\u00106\u001a\u0004\b>\u00108R\u001f\u0010B\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u00068\u0006¢\u0006\f\n\u0004\b@\u00106\u001a\u0004\bA\u00108R\u0014\u0010F\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u001d\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00170\u00068\u0006¢\u0006\f\n\u0004\bG\u00106\u001a\u0004\bH\u00108R\u001d\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00170\u00068\u0006¢\u0006\f\n\u0004\bJ\u00106\u001a\u0004\bK\u00108R\u0017\u0010R\u001a\u00020M8\u0006¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010QR\u0017\u0010X\u001a\u00020S8\u0006¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W¨\u0006_"}, d2 = {"Lcom/tplink/iot/devices/sensor/viewmodel/SensorSettingViewModel;", "Lcom/tplink/iot/devicecommon/viewmodel/IoTSettingsBaseViewModel;", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", "", "L", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/iot/cloud/bean/thing/common/ThingFirmware;", "Q", "Lpf0/j;", "P", "O", "G0", "J0", "B0", "y0", "n0", "Lcom/tplink/libtapoiotapi/repository/child/SensorRepository;", "I", "Lbg0/d;", "F0", "()Lcom/tplink/libtapoiotapi/repository/child/SensorRepository;", "mSensorRepository", "", "Ljava/lang/String;", "A0", "()Ljava/lang/String;", Device.DEVICE_MODEL, "", "M", "Z", "T0", "()Z", "isWaterLeakSensor", "Landroidx/databinding/ObservableBoolean;", "Landroidx/databinding/ObservableBoolean;", "M0", "()Landroidx/databinding/ObservableBoolean;", "isSupportDoubleClick", "Q0", "isSupportSensitivity", ExifInterface.LONGITUDE_WEST, "R0", "isSupportSensorAlarm", "X", "N0", "isSupportEffectiveRangeTest", "Y", "S0", "isT110", "L0", "supportNotification", "kotlin.jvm.PlatformType", "p0", "Landroidx/lifecycle/LiveData;", "H0", "()Landroidx/lifecycle/LiveData;", "notificationOnText", "b1", "K0", "sensorSensitivity", "i1", "I0", "reportInterval", "p1", "O0", "isSupportIotCloud", "Lcom/tplink/libtapoiotapi/iotcomponent/doubleclick/a;", "v1", "Lcom/tplink/libtapoiotapi/iotcomponent/doubleclick/a;", "mDoubleClickComponentProxy", "x1", "C0", "doubleClickOnText", "y1", "z0", "alarmVolumeText", "Lmr/c;", "M1", "Lmr/c;", "E0", "()Lmr/c;", "lowBatteryFeatureHelper", "Lmr/a;", "V1", "Lmr/a;", "D0", "()Lmr/a;", "firmwareErrorStatusFeatureHelper", "Landroid/app/Application;", "application", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "iotDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SensorSettingViewModel extends IoTSettingsBaseViewModel {

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    static final /* synthetic */ fg0.j<Object>[] f41104b2 = {kotlin.jvm.internal.m.h(new PropertyReference1Impl(SensorSettingViewModel.class, "mSensorRepository", "getMSensorRepository()Lcom/tplink/libtapoiotapi/repository/child/SensorRepository;", 0))};

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final bg0.d mSensorRepository;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private final String deviceModel;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private final boolean isWaterLeakSensor;

    /* JADX INFO: renamed from: M1, reason: from kotlin metadata */
    private final mr.c lowBatteryFeatureHelper;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private final ObservableBoolean isSupportDoubleClick;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private final ObservableBoolean isSupportSensitivity;

    /* JADX INFO: renamed from: V1, reason: from kotlin metadata */
    private final mr.a firmwareErrorStatusFeatureHelper;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private final ObservableBoolean isSupportSensorAlarm;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private final boolean isSupportEffectiveRangeTest;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private final boolean isT110;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private final ObservableBoolean supportNotification;

    /* JADX INFO: renamed from: b1, reason: collision with root package name and from kotlin metadata */
    private final LiveData<String> sensorSensitivity;

    /* JADX INFO: renamed from: i1, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Integer> reportInterval;

    /* JADX INFO: renamed from: p0, reason: collision with root package name and from kotlin metadata */
    private final LiveData<String> notificationOnText;

    /* JADX INFO: renamed from: p1, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Boolean> isSupportIotCloud;

    /* JADX INFO: renamed from: v1, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.libtapoiotapi.iotcomponent.doubleclick.a mDoubleClickComponentProxy;

    /* JADX INFO: renamed from: x1, reason: collision with root package name and from kotlin metadata */
    private final LiveData<String> doubleClickOnText;

    /* JADX INFO: renamed from: y1, reason: collision with root package name and from kotlin metadata */
    private final LiveData<String> alarmVolumeText;

    /* JADX INFO: compiled from: SensorSettingViewModel.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f41112a;

        static {
            int[] iArr = new int[AlarmVolume.values().length];
            try {
                iArr[AlarmVolume.MUTE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AlarmVolume.LOW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AlarmVolume.NORMAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f41112a = iArr;
        }
    }

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devices/sensor/viewmodel/SensorSettingViewModel$b", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "a", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements bg0.d<Object, SensorRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final SensorRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v1, types: [com.tplink.libtapoiotapi.repository.child.SensorRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.b, java.lang.Object] */
        public b(ThingContext thingContext) {
            ?? C = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(thingContext, SensorRepository.class);
            kotlin.jvm.internal.j.g(C, "create(this@deviceRepository, REPO::class.java)");
            this.mRepoValue = C;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SensorRepository getValue(Object thisRef, fg0.j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SensorSettingViewModel(Application application, ThingContext iotDeviceContext) {
        super(application, iotDeviceContext);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(iotDeviceContext, "iotDeviceContext");
        this.mSensorRepository = new b(iotDeviceContext);
        ALIoTDevice ioTDevice = iotDeviceContext.getIoTDevice();
        String deviceModel = ioTDevice != null ? ioTDevice.getDeviceModel() : null;
        deviceModel = deviceModel == null ? "" : deviceModel;
        this.deviceModel = deviceModel;
        this.isWaterLeakSensor = com.tplink.iot.Utils.iot.a0.C(deviceModel);
        this.isSupportDoubleClick = new ObservableBoolean(false);
        this.isSupportSensitivity = new ObservableBoolean(false);
        this.isSupportSensorAlarm = new ObservableBoolean(false);
        this.isSupportEffectiveRangeTest = com.tplink.iot.Utils.iot.a0.C(deviceModel);
        String deviceModel2 = iotDeviceContext.getIoTDevice().getDeviceModel();
        kotlin.jvm.internal.j.g(deviceModel2, "iotDeviceContext.ioTDevice.deviceModel");
        this.isT110 = kotlin.text.t.C(deviceModel2, "T110", false, 2, null);
        this.supportNotification = new ObservableBoolean(com.tplink.iot.Utils.iot.a0.w(iotDeviceContext.getIoTDevice()) || com.tplink.iot.Utils.iot.a0.u(iotDeviceContext.getIoTDevice()) || com.tplink.iot.Utils.iot.a0.A(iotDeviceContext.getIoTDevice()));
        LiveData<String> map = Transformations.map(F0().k5(), new Function() { // from class: com.tplink.iot.devices.sensor.viewmodel.m0
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return SensorSettingViewModel.U0((MsgPushSetting) obj);
            }
        });
        kotlin.jvm.internal.j.g(map, "map(mSensorRepository.no…ff)\n        } ?: \"\"\n    }");
        this.notificationOnText = map;
        this.sensorSensitivity = F0().t5();
        this.reportInterval = F0().l5();
        LiveData<Boolean> map2 = Transformations.map(J(), new Function() { // from class: com.tplink.iot.devices.sensor.viewmodel.n0
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return SensorSettingViewModel.P0((BaseALIoTDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map2, "map(alIoTDeviceLiveData)…?.isSupportIoTCloud\n    }");
        this.isSupportIotCloud = map2;
        com.tplink.libtapoiotapi.iotcomponent.doubleclick.a aVarU = W().u();
        this.mDoubleClickComponentProxy = aVarU;
        LiveData<String> map3 = Transformations.map(aVarU.p(), new Function() { // from class: com.tplink.iot.devices.sensor.viewmodel.o0
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return SensorSettingViewModel.x0((DoubleClickInfoBean) obj);
            }
        });
        kotlin.jvm.internal.j.g(map3, "map(mDoubleClickComponen…ff)\n        } ?: \"\"\n    }");
        this.doubleClickOnText = map3;
        LiveData<String> map4 = Transformations.map(F0().x5(), new Function() { // from class: com.tplink.iot.devices.sensor.viewmodel.p0
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return SensorSettingViewModel.w0((SensorAlarmConfig) obj);
            }
        });
        kotlin.jvm.internal.j.g(map4, "map(mSensorRepository.se…        } ?: \"\"\n        }");
        this.alarmVolumeText = map4;
        this.lowBatteryFeatureHelper = new mr.c(F0(), J());
        this.firmwareErrorStatusFeatureHelper = new mr.a(F0());
    }

    private final SensorRepository F0() {
        return (SensorRepository) this.mSensorRepository.getValue(this, f41104b2[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean P0(BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice != null) {
            return Boolean.valueOf(baseALIoTDevice.isSupportIoTCloud());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String U0(MsgPushSetting msgPushSetting) {
        if (msgPushSetting != null) {
            String string = AppContext.f64084c.getString(msgPushSetting.isEnabled() ? R.string.status_on : R.string.status_off);
            if (string != null) {
                return string;
            }
        }
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String w0(SensorAlarmConfig sensorAlarmConfig) {
        if (sensorAlarmConfig != null) {
            AppContext appContext = AppContext.f64084c;
            AlarmVolume alarmVolumeFromString = AlarmVolume.INSTANCE.fromString(sensorAlarmConfig.getVolume());
            int i11 = alarmVolumeFromString == null ? -1 : a.f41112a[alarmVolumeFromString.ordinal()];
            String string = appContext.getString(i11 != 1 ? i11 != 2 ? i11 != 3 ? R.string.mode_sound_sensitive_high : R.string.mode_sound_sensitive_normal : R.string.mode_sound_sensitive_low : R.string.voice_mute);
            if (string != null) {
                return string;
            }
        }
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String x0(DoubleClickInfoBean doubleClickInfoBean) {
        if (doubleClickInfoBean != null) {
            String string = AppContext.f64084c.getString(doubleClickInfoBean.getEnable() ? R.string.status_on : R.string.status_off);
            if (string != null) {
                return string;
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: A0, reason: from getter */
    public final String getDeviceModel() {
        return this.deviceModel;
    }

    public final void B0() {
        if (this.isSupportDoubleClick.get()) {
            this.mDoubleClickComponentProxy.o().L0();
        }
    }

    public final LiveData<String> C0() {
        return this.doubleClickOnText;
    }

    /* JADX INFO: renamed from: D0, reason: from getter */
    public final mr.a getFirmwareErrorStatusFeatureHelper() {
        return this.firmwareErrorStatusFeatureHelper;
    }

    /* JADX INFO: renamed from: E0, reason: from getter */
    public final mr.c getLowBatteryFeatureHelper() {
        return this.lowBatteryFeatureHelper;
    }

    public final void G0() {
        F0().h5(com.tplink.iot.Utils.iot.a0.v(this.deviceModel) ? "open,close,keepOpen" : com.tplink.iot.Utils.iot.a0.x(this.deviceModel) ? "motion" : "waterLeak,waterDry");
    }

    public final LiveData<String> H0() {
        return this.notificationOnText;
    }

    public final LiveData<Integer> I0() {
        return this.reportInterval;
    }

    public final void J0() {
        if (this.isSupportSensitivity.get()) {
            F0().q5().L0();
        }
    }

    public final LiveData<String> K0() {
        return this.sensorSensitivity;
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel
    public int L(BaseALIoTDevice baseALIoTDevice) {
        return com.tplink.iot.Utils.iot.a0.k(baseALIoTDevice != null ? baseALIoTDevice.getDeviceIcon() : null, baseALIoTDevice != null ? baseALIoTDevice.getDeviceModel() : null, baseALIoTDevice != null ? baseALIoTDevice.getSpecs() : null);
    }

    /* JADX INFO: renamed from: L0, reason: from getter */
    public final ObservableBoolean getSupportNotification() {
        return this.supportNotification;
    }

    /* JADX INFO: renamed from: M0, reason: from getter */
    public final ObservableBoolean getIsSupportDoubleClick() {
        return this.isSupportDoubleClick;
    }

    /* JADX INFO: renamed from: N0, reason: from getter */
    public final boolean getIsSupportEffectiveRangeTest() {
        return this.isSupportEffectiveRangeTest;
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel
    public void O() {
        F0().getDeviceRunningInfoWithRealTimeInfo().L0();
    }

    public final LiveData<Boolean> O0() {
        return this.isSupportIotCloud;
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel
    public void P() {
        F0().getFirmwareLatestInfo().L0();
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel
    public LiveData<ThingFirmware> Q() {
        MutableLiveData<ThingFirmware> mutableLiveDataC1 = F0().C1();
        kotlin.jvm.internal.j.g(mutableLiveDataC1, "mSensorRepository.firmwareLatestInfoData");
        return mutableLiveDataC1;
    }

    /* JADX INFO: renamed from: Q0, reason: from getter */
    public final ObservableBoolean getIsSupportSensitivity() {
        return this.isSupportSensitivity;
    }

    /* JADX INFO: renamed from: R0, reason: from getter */
    public final ObservableBoolean getIsSupportSensorAlarm() {
        return this.isSupportSensorAlarm;
    }

    /* JADX INFO: renamed from: S0, reason: from getter */
    public final boolean getIsT110() {
        return this.isT110;
    }

    /* JADX INFO: renamed from: T0, reason: from getter */
    public final boolean getIsWaterLeakSensor() {
        return this.isWaterLeakSensor;
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel
    public void n0(BaseALIoTDevice baseALIoTDevice) {
        kotlin.jvm.internal.j.h(baseALIoTDevice, "baseALIoTDevice");
        this.isSupportDoubleClick.set(so.b.a(baseALIoTDevice, EnumIoTComponent.DOUBLE_CLICK));
        this.isSupportSensitivity.set(so.b.a(baseALIoTDevice, EnumIoTComponent.SENSITIVITY));
        this.isSupportSensorAlarm.set(so.b.a(baseALIoTDevice, EnumIoTComponent.SENSOR_ALARM));
    }

    public final void y0() {
        if (this.isSupportSensorAlarm.get()) {
            F0().u5().L0();
        }
    }

    public final LiveData<String> z0() {
        return this.alarmVolumeText;
    }
}
