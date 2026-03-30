package com.tplink.iot.devices.ths.viewmodel;

import android.app.Application;
import androidx.arch.core.util.Function;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.tplink.iot.Utils.iot.a0;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotapi.repository.child.SensorRepository;
import com.tplink.libtapoiotapi.repository.child.TRVRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.params.ComfortHumidityConfigParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.params.ComfortTempConfigParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.params.THSReportMode;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.TempHumidityAlertMainSwitchBean;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.text.t;
import uo.x;

/* JADX INFO: compiled from: THSSettingsViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010g\u001a\u00020f\u0012\u0006\u0010i\u001a\u00020h¢\u0006\u0004\bj\u0010kJ\u0016\u0010\u0005\u001a\u00020\u0004*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0016\u0010\u0007\u001a\u00020\u0004*\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006H\u0002J\u0012\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\u0010\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\fH\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0016J\b\u0010\u0011\u001a\u00020\u000fH\u0016J\u0006\u0010\u0012\u001a\u00020\u000fJ\u000e\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0002J\u000e\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0006J\u0006\u0010\u0017\u001a\u00020\u000fJ\u0010\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\bH\u0016J\u000e\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0002J\u0006\u0010\u001b\u001a\u00020\u0004J\u0006\u0010\u001c\u001a\u00020\u000fJ\u000e\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u0004R\u0017\u0010$\u001a\u00020\u001f8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001b\u0010)\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010/\u001a\u00020*8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0017\u00104\u001a\u0002008\u0006¢\u0006\f\n\u0004\b\u0010\u00101\u001a\u0004\b2\u00103R%\u0010:\u001a\u0010\u0012\f\u0012\n 6*\u0004\u0018\u000105050\f8\u0006¢\u0006\f\n\u0004\b\u000e\u00107\u001a\u0004\b8\u00109R\u001d\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00040\f8\u0006¢\u0006\f\n\u0004\b;\u00107\u001a\u0004\b<\u00109R\u001d\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00020\f8\u0006¢\u0006\f\n\u0004\b>\u00107\u001a\u0004\b?\u00109R\u001d\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00060\f8\u0006¢\u0006\f\n\u0004\bA\u00107\u001a\u0004\bB\u00109R\u001d\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00040D8\u0006¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u001f\u0010M\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010J0D8\u0006¢\u0006\f\n\u0004\bK\u0010F\u001a\u0004\bL\u0010HR\u001d\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00040\f8\u0006¢\u0006\f\n\u0004\bN\u00107\u001a\u0004\bO\u00109R$\u0010W\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR$\u0010^\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\u0017\u0010b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b_\u0010E\u001a\u0004\b`\u0010aR\u0017\u0010e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bc\u0010E\u001a\u0004\bd\u0010a¨\u0006l"}, d2 = {"Lcom/tplink/iot/devices/ths/viewmodel/THSSettingsViewModel;", "Lcom/tplink/iot/devicecommon/viewmodel/IoTSettingsBaseViewModel;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/params/ComfortTempConfigParams;", "other", "", "M0", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/params/ComfortHumidityConfigParams;", "L0", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", "", "L", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/iot/cloud/bean/thing/common/ThingFirmware;", "Q", "Lpf0/j;", "P", "O", "x0", "params", "Lze0/a;", "Y0", "W0", "F0", "n0", "config", "K0", "J0", "H0", "isOpen", "T0", "Lcom/tplink/libtapoiotapi/repository/child/SensorRepository;", "I", "Lcom/tplink/libtapoiotapi/repository/child/SensorRepository;", "getMTHSRepository", "()Lcom/tplink/libtapoiotapi/repository/child/SensorRepository;", "mTHSRepository", "Lcom/tplink/libtapoiotapi/repository/child/TRVRepository;", "Lbg0/d;", "D0", "()Lcom/tplink/libtapoiotapi/repository/child/TRVRepository;", "mTRVRepository", "Lqr/c;", "M", "Lqr/c;", "A0", "()Lqr/c;", "lowBatteryFeatureHelper", "Lqr/a;", "Lqr/a;", "y0", "()Lqr/a;", "firmwareErrorStatusFeatureHelper", "", "kotlin.jvm.PlatformType", "Landroidx/lifecycle/LiveData;", "E0", "()Landroidx/lifecycle/LiveData;", "mTemperatureUnitCharLiveData", ExifInterface.LONGITUDE_WEST, "P0", "isUserRoleType", "X", "C0", "mComfortTempConfigLiveData", "Y", "B0", "mComfortHumidityConfigLiveData", "Landroidx/lifecycle/MutableLiveData;", "Z", "Landroidx/lifecycle/MutableLiveData;", "z0", "()Landroidx/lifecycle/MutableLiveData;", "hasEditLiveData", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/params/THSReportMode;", "p0", "G0", "reportModeLiveData", "b1", "I0", "tempHumidityAlertMainSwitchLiveData", "i1", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/params/ComfortTempConfigParams;", "getTemperatureConfig", "()Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/params/ComfortTempConfigParams;", "U0", "(Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/params/ComfortTempConfigParams;)V", "temperatureConfig", "p1", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/params/ComfortHumidityConfigParams;", "getHumidityConfig", "()Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/params/ComfortHumidityConfigParams;", "S0", "(Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/params/ComfortHumidityConfigParams;)V", "humidityConfig", "v1", "O0", "()Z", "isT310", "x1", "N0", "isKE110", "Landroid/app/Application;", "application", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "iotDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class THSSettingsViewModel extends IoTSettingsBaseViewModel {

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    static final /* synthetic */ fg0.j<Object>[] f41570y1 = {kotlin.jvm.internal.m.h(new PropertyReference1Impl(THSSettingsViewModel.class, "mTRVRepository", "getMTRVRepository()Lcom/tplink/libtapoiotapi/repository/child/TRVRepository;", 0))};

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final SensorRepository mTHSRepository;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private final bg0.d mTRVRepository;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private final qr.c lowBatteryFeatureHelper;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private final qr.a firmwareErrorStatusFeatureHelper;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private final LiveData<String> mTemperatureUnitCharLiveData;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private final LiveData<Boolean> isUserRoleType;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private final LiveData<ComfortTempConfigParams> mComfortTempConfigLiveData;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private final LiveData<ComfortHumidityConfigParams> mComfortHumidityConfigLiveData;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private final MutableLiveData<Boolean> hasEditLiveData;

    /* JADX INFO: renamed from: b1, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Boolean> tempHumidityAlertMainSwitchLiveData;

    /* JADX INFO: renamed from: i1, reason: collision with root package name and from kotlin metadata */
    private ComfortTempConfigParams temperatureConfig;

    /* JADX INFO: renamed from: p0, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<THSReportMode> reportModeLiveData;

    /* JADX INFO: renamed from: p1, reason: collision with root package name and from kotlin metadata */
    private ComfortHumidityConfigParams humidityConfig;

    /* JADX INFO: renamed from: v1, reason: collision with root package name and from kotlin metadata */
    private final boolean isT310;

    /* JADX INFO: renamed from: x1, reason: collision with root package name and from kotlin metadata */
    private final boolean isKE110;

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devices/ths/viewmodel/THSSettingsViewModel$a", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "a", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements bg0.d<Object, TRVRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final TRVRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v1, types: [com.tplink.libtapoiotapi.repository.child.TRVRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.b, java.lang.Object] */
        public a(ThingContext thingContext) {
            ?? C = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(thingContext, TRVRepository.class);
            kotlin.jvm.internal.j.g(C, "create(this@deviceRepository, REPO::class.java)");
            this.mRepoValue = C;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public TRVRepository getValue(Object thisRef, fg0.j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public THSSettingsViewModel(Application application, ThingContext iotDeviceContext) {
        super(application, iotDeviceContext);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(iotDeviceContext, "iotDeviceContext");
        com.tplink.libtpnetwork.IoTNetwork.repository.base.b bVarC = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(iotDeviceContext, SensorRepository.class);
        kotlin.jvm.internal.j.g(bVarC, "create(iotDeviceContext,…orRepository::class.java)");
        SensorRepository sensorRepository = (SensorRepository) bVarC;
        this.mTHSRepository = sensorRepository;
        this.mTRVRepository = new a(iotDeviceContext);
        this.lowBatteryFeatureHelper = new qr.c(sensorRepository, J());
        this.firmwareErrorStatusFeatureHelper = new qr.a(sensorRepository);
        LiveData<String> map = Transformations.map(J(), new Function() { // from class: com.tplink.iot.devices.ths.viewmodel.n
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return THSSettingsViewModel.R0((BaseALIoTDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map, "map(alIoTDeviceLiveData)…Unit).getUnitText()\n    }");
        this.mTemperatureUnitCharLiveData = map;
        LiveData<Boolean> map2 = Transformations.map(J(), new Function() { // from class: com.tplink.iot.devices.ths.viewmodel.o
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return THSSettingsViewModel.Q0((BaseALIoTDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map2, "map(alIoTDeviceLiveData)…eTypeDevice ?: true\n    }");
        this.isUserRoleType = map2;
        this.mComfortTempConfigLiveData = sensorRepository.S4();
        this.mComfortHumidityConfigLiveData = sensorRepository.N4();
        this.hasEditLiveData = new MutableLiveData<>(null);
        this.reportModeLiveData = sensorRepository.p5();
        LiveData<Boolean> map3 = Transformations.map(D0().S1(), new Function() { // from class: com.tplink.iot.devices.ths.viewmodel.p
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return THSSettingsViewModel.V0((TempHumidityAlertMainSwitchBean) obj);
            }
        });
        kotlin.jvm.internal.j.g(map3, "map(mTRVRepository.tempH…    bean.enable\n        }");
        this.tempHumidityAlertMainSwitchLiveData = map3;
        String deviceModel = iotDeviceContext.getIoTDevice().getDeviceModel();
        kotlin.jvm.internal.j.g(deviceModel, "iotDeviceContext.ioTDevice.deviceModel");
        this.isT310 = t.C(deviceModel, "T310", false, 2, null);
        this.isKE110 = es.g.f75388a.d(iotDeviceContext.getIoTDevice().getDeviceModel());
    }

    private final TRVRepository D0() {
        return (TRVRepository) this.mTRVRepository.getValue(this, f41570y1[0]);
    }

    private final boolean L0(ComfortHumidityConfigParams comfortHumidityConfigParams, ComfortHumidityConfigParams comfortHumidityConfigParams2) {
        return comfortHumidityConfigParams2 != null && comfortHumidityConfigParams.getNotification() == comfortHumidityConfigParams2.getNotification() && comfortHumidityConfigParams.getMinHumidity() == comfortHumidityConfigParams2.getMinHumidity() && comfortHumidityConfigParams.getMaxHumidity() == comfortHumidityConfigParams2.getMaxHumidity();
    }

    private final boolean M0(ComfortTempConfigParams comfortTempConfigParams, ComfortTempConfigParams comfortTempConfigParams2) {
        if (comfortTempConfigParams2 == null || comfortTempConfigParams.getNotification() != comfortTempConfigParams2.getNotification()) {
            return false;
        }
        if (comfortTempConfigParams.getMinTemp() == comfortTempConfigParams2.getMinTemp()) {
            return (comfortTempConfigParams.getMaxTemp() > comfortTempConfigParams2.getMaxTemp() ? 1 : (comfortTempConfigParams.getMaxTemp() == comfortTempConfigParams2.getMaxTemp() ? 0 : -1)) == 0;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean Q0(BaseALIoTDevice baseALIoTDevice) {
        return Boolean.valueOf(baseALIoTDevice != null ? baseALIoTDevice.isUserRoleTypeDevice() : true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String R0(BaseALIoTDevice baseALIoTDevice) {
        EnumTemperatureUnit.Companion companion = EnumTemperatureUnit.INSTANCE;
        Object localIoTDevice = baseALIoTDevice != null ? baseALIoTDevice.getLocalIoTDevice() : null;
        kotlin.jvm.internal.j.f(localIoTDevice, "null cannot be cast to non-null type com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice");
        return companion.a(((IoTSubDevice) localIoTDevice).getTempUnit()).getUnitText();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean V0(TempHumidityAlertMainSwitchBean tempHumidityAlertMainSwitchBean) {
        return Boolean.valueOf(tempHumidityAlertMainSwitchBean.getEnable());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X0(ComfortHumidityConfigParams comfortHumidityConfigParams, ComfortHumidityConfigParams params, THSSettingsViewModel this$0) {
        kotlin.jvm.internal.j.h(params, "$params");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (!(comfortHumidityConfigParams != null && comfortHumidityConfigParams.getMaxHumidity() == params.getMaxHumidity()) || comfortHumidityConfigParams.getMinHumidity() != params.getMinHumidity()) {
            x.c(this$0.getMDeviceIdMD5(), Integer.valueOf(params.getMinHumidity()), Integer.valueOf(params.getMaxHumidity()));
        }
        if (comfortHumidityConfigParams != null && comfortHumidityConfigParams.getNotification() == params.getNotification()) {
            return;
        }
        if (params.getNotification()) {
            x.y(this$0.getMDeviceIdMD5());
        } else {
            x.m(this$0.getMDeviceIdMD5());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void Z0(com.tplink.libtpnetwork.IoTNetwork.bean.sub.params.ComfortTempConfigParams r7, com.tplink.libtpnetwork.IoTNetwork.bean.sub.params.ComfortTempConfigParams r8, com.tplink.iot.devices.ths.viewmodel.THSSettingsViewModel r9) {
        /*
            java.lang.String r0 = "$params"
            kotlin.jvm.internal.j.h(r8, r0)
            java.lang.String r0 = "this$0"
            kotlin.jvm.internal.j.h(r9, r0)
            r0 = 0
            if (r7 == 0) goto L16
            float r1 = r7.getMaxTemp()
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            goto L17
        L16:
            r1 = r0
        L17:
            float r2 = r8.getMaxTemp()
            boolean r1 = kotlin.jvm.internal.j.b(r1, r2)
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L34
            float r1 = r7.getMinTemp()
            float r4 = r8.getMinTemp()
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 != 0) goto L31
            r1 = r2
            goto L32
        L31:
            r1 = r3
        L32:
            if (r1 != 0) goto L5d
        L34:
            java.lang.String r1 = r9.getMDeviceIdMD5()
            float r4 = r8.getMinTemp()
            java.lang.Float r4 = java.lang.Float.valueOf(r4)
            float r5 = r8.getMaxTemp()
            java.lang.Float r5 = java.lang.Float.valueOf(r5)
            com.tplink.libtapoiotapi.repository.child.SensorRepository r6 = r9.mTHSRepository
            androidx.lifecycle.LiveData r6 = r6.b5()
            java.lang.Object r6 = r6.getValue()
            com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice r6 = (com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice) r6
            if (r6 == 0) goto L5a
            java.lang.String r0 = r6.getTempUnit()
        L5a:
            uo.x.d(r1, r4, r5, r0)
        L5d:
            if (r7 == 0) goto L6a
            boolean r7 = r7.getNotification()
            boolean r0 = r8.getNotification()
            if (r7 != r0) goto L6a
            goto L6b
        L6a:
            r2 = r3
        L6b:
            if (r2 != 0) goto L82
            boolean r7 = r8.getNotification()
            if (r7 == 0) goto L7b
            java.lang.String r7 = r9.getMDeviceIdMD5()
            uo.x.z(r7)
            goto L82
        L7b:
            java.lang.String r7 = r9.getMDeviceIdMD5()
            uo.x.n(r7)
        L82:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.devices.ths.viewmodel.THSSettingsViewModel.Z0(com.tplink.libtpnetwork.IoTNetwork.bean.sub.params.ComfortTempConfigParams, com.tplink.libtpnetwork.IoTNetwork.bean.sub.params.ComfortTempConfigParams, com.tplink.iot.devices.ths.viewmodel.THSSettingsViewModel):void");
    }

    /* JADX INFO: renamed from: A0, reason: from getter */
    public final qr.c getLowBatteryFeatureHelper() {
        return this.lowBatteryFeatureHelper;
    }

    public final LiveData<ComfortHumidityConfigParams> B0() {
        return this.mComfortHumidityConfigLiveData;
    }

    public final LiveData<ComfortTempConfigParams> C0() {
        return this.mComfortTempConfigLiveData;
    }

    public final LiveData<String> E0() {
        return this.mTemperatureUnitCharLiveData;
    }

    public final void F0() {
        this.mTHSRepository.m5().C();
    }

    public final MutableLiveData<THSReportMode> G0() {
        return this.reportModeLiveData;
    }

    public final void H0() {
        D0().Q1().L0();
    }

    public final LiveData<Boolean> I0() {
        return this.tempHumidityAlertMainSwitchLiveData;
    }

    public final boolean J0() {
        ComfortTempConfigParams comfortTempConfigParams = this.temperatureConfig;
        if (comfortTempConfigParams == null || this.humidityConfig == null) {
            return false;
        }
        kotlin.jvm.internal.j.e(comfortTempConfigParams);
        if (M0(comfortTempConfigParams, this.mComfortTempConfigLiveData.getValue())) {
            ComfortHumidityConfigParams comfortHumidityConfigParams = this.humidityConfig;
            kotlin.jvm.internal.j.e(comfortHumidityConfigParams);
            if (L0(comfortHumidityConfigParams, this.mComfortHumidityConfigLiveData.getValue())) {
                return false;
            }
        }
        return true;
    }

    public final void K0(ComfortTempConfigParams config) {
        kotlin.jvm.internal.j.h(config, "config");
        this.mTHSRepository.z5(config);
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel
    public int L(BaseALIoTDevice baseALIoTDevice) {
        return a0.k(baseALIoTDevice != null ? baseALIoTDevice.getDeviceIcon() : null, baseALIoTDevice != null ? baseALIoTDevice.getDeviceModel() : null, baseALIoTDevice != null ? baseALIoTDevice.getSpecs() : null);
    }

    /* JADX INFO: renamed from: N0, reason: from getter */
    public final boolean getIsKE110() {
        return this.isKE110;
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel
    public void O() {
        this.mTHSRepository.getDeviceRunningInfoWithRealTimeInfo().L0();
    }

    /* JADX INFO: renamed from: O0, reason: from getter */
    public final boolean getIsT310() {
        return this.isT310;
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel
    public void P() {
        this.mTHSRepository.getFirmwareLatestInfo().L0();
    }

    public final LiveData<Boolean> P0() {
        return this.isUserRoleType;
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel
    public LiveData<ThingFirmware> Q() {
        MutableLiveData<ThingFirmware> mutableLiveDataC1 = this.mTHSRepository.C1();
        kotlin.jvm.internal.j.g(mutableLiveDataC1, "mTHSRepository.firmwareLatestInfoData");
        return mutableLiveDataC1;
    }

    public final void S0(ComfortHumidityConfigParams comfortHumidityConfigParams) {
        this.humidityConfig = comfortHumidityConfigParams;
    }

    public final ze0.a T0(boolean isOpen) {
        return D0().da(isOpen);
    }

    public final void U0(ComfortTempConfigParams comfortTempConfigParams) {
        this.temperatureConfig = comfortTempConfigParams;
    }

    public final ze0.a W0(final ComfortHumidityConfigParams params) {
        kotlin.jvm.internal.j.h(params, "params");
        ComfortHumidityConfigParams value = this.mTHSRepository.N4().getValue();
        final ComfortHumidityConfigParams comfortHumidityConfigParamsCopy$default = value != null ? ComfortHumidityConfigParams.copy$default(value, 0, 0, false, 7, null) : null;
        ze0.a aVarL = this.mTHSRepository.d6(params).l(new df0.a() { // from class: com.tplink.iot.devices.ths.viewmodel.q
            @Override // df0.a
            public final void run() {
                THSSettingsViewModel.X0(comfortHumidityConfigParamsCopy$default, params, this);
            }
        });
        kotlin.jvm.internal.j.g(aVarL, "mTHSRepository.updateCom…          }\n            }");
        return aVarL;
    }

    public final ze0.a Y0(final ComfortTempConfigParams params) {
        kotlin.jvm.internal.j.h(params, "params");
        ComfortTempConfigParams value = this.mTHSRepository.S4().getValue();
        final ComfortTempConfigParams comfortTempConfigParamsCopy$default = value != null ? ComfortTempConfigParams.copy$default(value, null, 0.0f, 0.0f, false, 15, null) : null;
        ze0.a aVarL = this.mTHSRepository.g6(params).l(new df0.a() { // from class: com.tplink.iot.devices.ths.viewmodel.r
            @Override // df0.a
            public final void run() {
                THSSettingsViewModel.Z0(comfortTempConfigParamsCopy$default, params, this);
            }
        });
        kotlin.jvm.internal.j.g(aVarL, "mTHSRepository.updateCom…          }\n            }");
        return aVarL;
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel
    public void n0(BaseALIoTDevice baseALIoTDevice) {
        kotlin.jvm.internal.j.h(baseALIoTDevice, "baseALIoTDevice");
    }

    public final void x0() {
        this.mTHSRepository.J4().L0();
        this.mTHSRepository.O4().L0();
    }

    /* JADX INFO: renamed from: y0, reason: from getter */
    public final qr.a getFirmwareErrorStatusFeatureHelper() {
        return this.firmwareErrorStatusFeatureHelper;
    }

    public final MutableLiveData<Boolean> z0() {
        return this.hasEditLiveData;
    }
}
