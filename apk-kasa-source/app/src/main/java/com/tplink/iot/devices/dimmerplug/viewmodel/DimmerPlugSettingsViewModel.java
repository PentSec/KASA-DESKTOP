package com.tplink.iot.devices.dimmerplug.viewmodel;

import android.app.Application;
import androidx.arch.core.util.Function;
import androidx.databinding.ObservableBoolean;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.tplink.iot.Utils.iot.y;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotapi.repository.parent.DimmerPlugRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.bean.plug.IoTPlugDevice;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.params.CalibrateBrightnessParams;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.params.TestDimmerCalibrationParams;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.result.OnOffGraduallyInfoResult;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.params.DelayActionInfoBean;
import com.tplink.libtpnetwork.enumerate.EnumIoTAvatarType;
import fg0.j;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: DimmerPlugSettingsViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010N\u001a\u00020M\u0012\u0006\u0010P\u001a\u00020O¢\u0006\u0004\bQ\u0010RJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0006\u0010\u0006\u001a\u00020\u0004J\u0012\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0010\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\tH\u0016J\b\u0010\f\u001a\u00020\u0004H\u0016J\b\u0010\r\u001a\u00020\u0004H\u0016J\u000e\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eJ\u000e\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0012J\u0006\u0010\u0014\u001a\u00020\u0010J\u000e\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0015J\u0006\u0010\u0017\u001a\u00020\u0010J\u0012\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00180\tJ\u0014\u0010\u001b\u001a\u00020\u00042\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00070\u0018R\u001b\u0010!\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001f\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"0\t8\u0006¢\u0006\f\n\u0004\b\b\u0010#\u001a\u0004\b$\u0010%R\u001f\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010'0\t8\u0006¢\u0006\f\n\u0004\b(\u0010#\u001a\u0004\b)\u0010%R\u001f\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\t8\u0006¢\u0006\f\n\u0004\b\f\u0010#\u001a\u0004\b+\u0010%R\u001f\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010#\u001a\u0004\b-\u0010%R\u0017\u00104\u001a\u00020/8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0017\u0010:\u001a\u0002058\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0017\u0010=\u001a\u0002058\u0006¢\u0006\f\n\u0004\b;\u00107\u001a\u0004\b<\u00109R\u0017\u0010@\u001a\u0002058\u0006¢\u0006\f\n\u0004\b>\u00107\u001a\u0004\b?\u00109R\u0017\u0010C\u001a\u0002058\u0006¢\u0006\f\n\u0004\bA\u00107\u001a\u0004\bB\u00109R\u0017\u0010F\u001a\u0002058\u0006¢\u0006\f\n\u0004\bD\u00107\u001a\u0004\bE\u00109R\u0017\u0010I\u001a\u0002058\u0006¢\u0006\f\n\u0004\bG\u00107\u001a\u0004\bH\u00109R\u0017\u0010L\u001a\u0002058\u0006¢\u0006\f\n\u0004\bJ\u00107\u001a\u0004\bK\u00109¨\u0006S"}, d2 = {"Lcom/tplink/iot/devices/dimmerplug/viewmodel/DimmerPlugSettingsViewModel;", "Lcom/tplink/iot/devicecommon/viewmodel/IoTSettingsBaseViewModel;", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", "Lpf0/j;", "n0", "y0", "", "L", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/iot/cloud/bean/thing/common/ThingFirmware;", "Q", "P", "O", "Lcom/tplink/libtapoiotnetwork/bean/wifiswitch/params/TestDimmerCalibrationParams;", "params", "Lze0/a;", "O0", "Lcom/tplink/libtapoiotnetwork/bean/wifiswitch/params/CalibrateBrightnessParams;", "M0", "v0", "Lcom/tplink/libtapoiotnetwork/bean/wifiswitch/result/OnOffGraduallyInfoResult;", "N0", "C0", "", "u0", "brightnessList", "L0", "Lcom/tplink/libtapoiotapi/repository/parent/DimmerPlugRepository;", "I", "Lbg0/d;", "B0", "()Lcom/tplink/libtapoiotapi/repository/parent/DimmerPlugRepository;", "dimmerPlugRepository", "Lcom/tplink/libtapoiotnetwork/bean/plug/IoTPlugDevice;", "Landroidx/lifecycle/LiveData;", "A0", "()Landroidx/lifecycle/LiveData;", "deviceInfoLiveData", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/params/DelayActionInfoBean;", "M", "z0", "delayOffInfoLiveData", "w0", "calibrateBrightnessParamsLiveData", "D0", "onOffGraduallyInfoResult", "Lcom/tplink/iot/devicefeature/defaultstates/a;", ExifInterface.LONGITUDE_WEST, "Lcom/tplink/iot/devicefeature/defaultstates/a;", "x0", "()Lcom/tplink/iot/devicefeature/defaultstates/a;", "defaultStatesTextHelper", "Landroidx/databinding/ObservableBoolean;", "X", "Landroidx/databinding/ObservableBoolean;", "E0", "()Landroidx/databinding/ObservableBoolean;", "isSupportBrightness", "Y", "K0", "isSupportPreset", "Z", "F0", "isSupportDefaultState", "p0", "J0", "isSupportOnOffGradually", "b1", "I0", "isSupportLedControl", "i1", "H0", "isSupportDimmerCalibration", "p1", "G0", "isSupportDelayAction", "Landroid/app/Application;", "application", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "iotDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DimmerPlugSettingsViewModel extends IoTSettingsBaseViewModel {

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    static final /* synthetic */ j<Object>[] f39903v1 = {m.h(new PropertyReference1Impl(DimmerPlugSettingsViewModel.class, "dimmerPlugRepository", "getDimmerPlugRepository()Lcom/tplink/libtapoiotapi/repository/parent/DimmerPlugRepository;", 0))};

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final bg0.d dimmerPlugRepository;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private final LiveData<IoTPlugDevice> deviceInfoLiveData;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private final LiveData<DelayActionInfoBean> delayOffInfoLiveData;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private final LiveData<CalibrateBrightnessParams> calibrateBrightnessParamsLiveData;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private final LiveData<OnOffGraduallyInfoResult> onOffGraduallyInfoResult;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private final com.tplink.iot.devicefeature.defaultstates.a defaultStatesTextHelper;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private final ObservableBoolean isSupportBrightness;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private final ObservableBoolean isSupportPreset;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private final ObservableBoolean isSupportDefaultState;

    /* JADX INFO: renamed from: b1, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isSupportLedControl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isSupportDimmerCalibration;

    /* JADX INFO: renamed from: p0, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isSupportOnOffGradually;

    /* JADX INFO: renamed from: p1, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isSupportDelayAction;

    /* JADX INFO: compiled from: DimmerPlugSettingsViewModel.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/tplink/iot/devices/dimmerplug/viewmodel/DimmerPlugSettingsViewModel$a", "Lcom/tplink/iot/devicefeature/defaultstates/a;", "", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements com.tplink.iot.devicefeature.defaultstates.a {
        a() {
        }

        @Override // com.tplink.iot.devicefeature.defaultstates.a
        public boolean a() {
            return DimmerPlugSettingsViewModel.this.getIsSupportBrightness().get();
        }
    }

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devices/dimmerplug/viewmodel/DimmerPlugSettingsViewModel$b", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "a", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements bg0.d<Object, DimmerPlugRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final DimmerPlugRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v1, types: [com.tplink.libtapoiotapi.repository.parent.DimmerPlugRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.b, java.lang.Object] */
        public b(ThingContext thingContext) {
            ?? C = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(thingContext, DimmerPlugRepository.class);
            kotlin.jvm.internal.j.g(C, "create(this@deviceRepository, REPO::class.java)");
            this.mRepoValue = C;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public DimmerPlugRepository getValue(Object thisRef, j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DimmerPlugSettingsViewModel(Application application, ThingContext iotDeviceContext) {
        super(application, iotDeviceContext);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(iotDeviceContext, "iotDeviceContext");
        this.dimmerPlugRepository = new b(iotDeviceContext);
        LiveData<IoTPlugDevice> map = Transformations.map(B0().getDeviceInfoLiveData(), new Function() { // from class: com.tplink.iot.devices.dimmerplug.viewmodel.f
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return DimmerPlugSettingsViewModel.t0((LocalIoTBaseDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map, "map(dimmerPlugRepository…? IoTPlugDevice\n        }");
        this.deviceInfoLiveData = map;
        this.delayOffInfoLiveData = B0().a();
        this.calibrateBrightnessParamsLiveData = B0().j2();
        this.onOffGraduallyInfoResult = B0().p2();
        this.defaultStatesTextHelper = new a();
        this.isSupportBrightness = new ObservableBoolean(false);
        this.isSupportPreset = new ObservableBoolean(false);
        this.isSupportDefaultState = new ObservableBoolean(false);
        this.isSupportOnOffGradually = new ObservableBoolean(false);
        this.isSupportLedControl = new ObservableBoolean(false);
        this.isSupportDimmerCalibration = new ObservableBoolean(false);
        this.isSupportDelayAction = new ObservableBoolean(false);
    }

    private final DimmerPlugRepository B0() {
        return (DimmerPlugRepository) this.dimmerPlugRepository.getValue(this, f39903v1[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IoTPlugDevice t0(LocalIoTBaseDevice localIoTBaseDevice) {
        if (localIoTBaseDevice instanceof IoTPlugDevice) {
            return (IoTPlugDevice) localIoTBaseDevice;
        }
        return null;
    }

    public final LiveData<IoTPlugDevice> A0() {
        return this.deviceInfoLiveData;
    }

    public final ze0.a C0() {
        return B0().m2();
    }

    public final LiveData<OnOffGraduallyInfoResult> D0() {
        return this.onOffGraduallyInfoResult;
    }

    /* JADX INFO: renamed from: E0, reason: from getter */
    public final ObservableBoolean getIsSupportBrightness() {
        return this.isSupportBrightness;
    }

    /* JADX INFO: renamed from: F0, reason: from getter */
    public final ObservableBoolean getIsSupportDefaultState() {
        return this.isSupportDefaultState;
    }

    /* JADX INFO: renamed from: G0, reason: from getter */
    public final ObservableBoolean getIsSupportDelayAction() {
        return this.isSupportDelayAction;
    }

    /* JADX INFO: renamed from: H0, reason: from getter */
    public final ObservableBoolean getIsSupportDimmerCalibration() {
        return this.isSupportDimmerCalibration;
    }

    /* JADX INFO: renamed from: I0, reason: from getter */
    public final ObservableBoolean getIsSupportLedControl() {
        return this.isSupportLedControl;
    }

    /* JADX INFO: renamed from: J0, reason: from getter */
    public final ObservableBoolean getIsSupportOnOffGradually() {
        return this.isSupportOnOffGradually;
    }

    /* JADX INFO: renamed from: K0, reason: from getter */
    public final ObservableBoolean getIsSupportPreset() {
        return this.isSupportPreset;
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel
    public int L(BaseALIoTDevice baseALIoTDevice) {
        return y.o(EnumIoTAvatarType.fromString(baseALIoTDevice != null ? baseALIoTDevice.getDeviceIcon() : null), baseALIoTDevice != null ? baseALIoTDevice.getDeviceModel() : null, baseALIoTDevice != null ? baseALIoTDevice.getSpecs() : null);
    }

    public final void L0(List<Integer> brightnessList) {
        kotlin.jvm.internal.j.h(brightnessList, "brightnessList");
        B0().t2(brightnessList);
    }

    public final ze0.a M0(CalibrateBrightnessParams params) {
        kotlin.jvm.internal.j.h(params, "params");
        return B0().w2(params);
    }

    public final ze0.a N0(OnOffGraduallyInfoResult params) {
        kotlin.jvm.internal.j.h(params, "params");
        return B0().E2(params);
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel
    public void O() {
        B0().getDeviceRunningInfoWithRealTimeInfo().L0();
    }

    public final ze0.a O0(TestDimmerCalibrationParams params) {
        kotlin.jvm.internal.j.h(params, "params");
        return B0().I2(params);
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel
    public void P() {
        B0().getFirmwareLatestInfo().L0();
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel
    public LiveData<ThingFirmware> Q() {
        LiveData<ThingFirmware> firmwareLatestInfoData = B0().getFirmwareLatestInfoData();
        kotlin.jvm.internal.j.g(firmwareLatestInfoData, "dimmerPlugRepository.firmwareLatestInfoData");
        return firmwareLatestInfoData;
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel
    public void n0(BaseALIoTDevice baseALIoTDevice) {
        kotlin.jvm.internal.j.h(baseALIoTDevice, "baseALIoTDevice");
        ObservableBoolean observableBoolean = this.isSupportBrightness;
        EnumIoTComponent enumIoTComponent = EnumIoTComponent.BRIGHTNESS;
        observableBoolean.set(so.b.a(baseALIoTDevice, enumIoTComponent));
        this.isSupportPreset.set(so.b.a(baseALIoTDevice, EnumIoTComponent.PRESET));
        this.isSupportDefaultState.set(so.b.a(baseALIoTDevice, EnumIoTComponent.DEFAULT_STATES));
        this.isSupportOnOffGradually.set(so.b.a(baseALIoTDevice, enumIoTComponent));
        this.isSupportLedControl.set(so.b.a(baseALIoTDevice, EnumIoTComponent.LED));
        this.isSupportDimmerCalibration.set(so.b.a(baseALIoTDevice, EnumIoTComponent.DIMMER_CALIBRATION));
        this.isSupportDelayAction.set(so.b.a(baseALIoTDevice, EnumIoTComponent.DELAY_ACTION));
    }

    public final LiveData<List<Integer>> u0() {
        return B0().c2();
    }

    public final ze0.a v0() {
        return B0().g2();
    }

    public final LiveData<CalibrateBrightnessParams> w0() {
        return this.calibrateBrightnessParamsLiveData;
    }

    /* JADX INFO: renamed from: x0, reason: from getter */
    public final com.tplink.iot.devicefeature.defaultstates.a getDefaultStatesTextHelper() {
        return this.defaultStatesTextHelper;
    }

    public final void y0() {
        if (this.isSupportDelayAction.get()) {
            B0().j().L0();
        }
    }

    public final LiveData<DelayActionInfoBean> z0() {
        return this.delayOffInfoLiveData;
    }
}
