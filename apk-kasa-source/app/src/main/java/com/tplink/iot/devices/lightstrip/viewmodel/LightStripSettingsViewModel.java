package com.tplink.iot.devices.lightstrip.viewmodel;

import android.app.Application;
import androidx.arch.core.util.Function;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotapi.repository.parent.LightStripRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.bean.lightstrip.IoTLightStripDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtpnetwork.IoTNetwork.bean.colorbulb.OnOffGraduallyBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.DeviceSegmentBean;
import com.tplink.libtpnetwork.enumerate.EnumLightStripAvatarType;
import com.tplinkra.db.android.model.lightingeffects.LocalDBAbstractLightingEffect;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;

/* JADX INFO: compiled from: LightStripSettingsViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u00100\u001a\u00020/\u0012\u0006\u00102\u001a\u000201¢\u0006\u0004\b3\u00104J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004J\u0010\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000bH\u0016J\b\u0010\u000e\u001a\u00020\u0006H\u0016J\b\u0010\u000f\u001a\u00020\u0006H\u0016J\u000e\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010J\u0006\u0010\u0013\u001a\u00020\u0006J\u000e\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014J\u0010\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\u001b\u0010\u001d\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001f\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u000b8\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010!R\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00140\u000b8\u0006¢\u0006\f\n\u0004\b#\u0010\u001f\u001a\u0004\b$\u0010!R\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00140\u000b8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001f\u001a\u0004\b&\u0010!R\u0017\u0010+\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\r\u0010(\u001a\u0004\b)\u0010*R\u001f\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u000b8\u0006¢\u0006\f\n\u0004\b,\u0010\u001f\u001a\u0004\b-\u0010!¨\u00065"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/viewmodel/LightStripSettingsViewModel;", "Lcom/tplink/iot/devicecommon/viewmodel/IoTSettingsBaseViewModel;", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", "", "L", "Lpf0/j;", "x0", LocalDBAbstractLightingEffect.SEGMENTS, "Lze0/a;", "H0", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/iot/cloud/bean/thing/common/ThingFirmware;", "Q", "P", "O", "Lcom/tplink/libtapoiotnetwork/bean/bulb/DefaultStatesBean;", "defaultStates", "G0", "A0", "", "onOffGradually", "I0", "n0", "Lcom/tplink/libtapoiotapi/repository/parent/LightStripRepository;", "I", "Lbg0/d;", "z0", "()Lcom/tplink/libtapoiotapi/repository/parent/LightStripRepository;", "mLightStripRepository", "Lcom/tplink/libtapoiotnetwork/bean/lightstrip/IoTLightStripDevice;", "Landroidx/lifecycle/LiveData;", "w0", "()Landroidx/lifecycle/LiveData;", "deviceInfoLiveData", "M", "D0", "isSupportOnOffGradually", "B0", "isOnOffGradually", "Z", "F0", "()Z", "isSupportSegment", ExifInterface.LONGITUDE_WEST, "y0", "deviceSegmentsLiveData", "Landroid/app/Application;", "application", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "iotDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LightStripSettingsViewModel extends IoTSettingsBaseViewModel {
    static final /* synthetic */ fg0.j<Object>[] X = {kotlin.jvm.internal.m.h(new PropertyReference1Impl(LightStripSettingsViewModel.class, "mLightStripRepository", "getMLightStripRepository()Lcom/tplink/libtapoiotapi/repository/parent/LightStripRepository;", 0))};

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final bg0.d mLightStripRepository;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private final LiveData<IoTLightStripDevice> deviceInfoLiveData;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private final LiveData<Boolean> isSupportOnOffGradually;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private final LiveData<Boolean> isOnOffGradually;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private final boolean isSupportSegment;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private final LiveData<Integer> deviceSegmentsLiveData;

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devices/lightstrip/viewmodel/LightStripSettingsViewModel$a", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "a", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements bg0.d<Object, LightStripRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final LightStripRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v1, types: [com.tplink.libtapoiotapi.repository.parent.LightStripRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.b, java.lang.Object] */
        public a(ThingContext thingContext) {
            ?? C = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(thingContext, LightStripRepository.class);
            kotlin.jvm.internal.j.g(C, "create(this@deviceRepository, REPO::class.java)");
            this.mRepoValue = C;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public LightStripRepository getValue(Object thisRef, fg0.j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LightStripSettingsViewModel(Application application, ThingContext iotDeviceContext) {
        super(application, iotDeviceContext);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(iotDeviceContext, "iotDeviceContext");
        this.mLightStripRepository = new a(iotDeviceContext);
        LiveData<IoTLightStripDevice> map = Transformations.map(z0().getDeviceInfoLiveData(), new Function() { // from class: com.tplink.iot.devices.lightstrip.viewmodel.q
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return LightStripSettingsViewModel.v0((LocalIoTBaseDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map, "map(mLightStripRepositor…IoTLightStripDevice\n    }");
        this.deviceInfoLiveData = map;
        LiveData<Boolean> map2 = Transformations.map(map, new Function() { // from class: com.tplink.iot.devices.lightstrip.viewmodel.r
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return LightStripSettingsViewModel.E0((IoTLightStripDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map2, "map(deviceInfoLiveData) …GRADUALLY) ?: false\n    }");
        this.isSupportOnOffGradually = map2;
        LiveData<Boolean> map3 = Transformations.map(z0().N2(), new Function() { // from class: com.tplink.iot.devices.lightstrip.viewmodel.s
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return LightStripSettingsViewModel.C0((OnOffGraduallyBean) obj);
            }
        });
        kotlin.jvm.internal.j.g(map3, "map(mLightStripRepositor…?.isEnable ?: false\n    }");
        this.isOnOffGradually = map3;
        this.isSupportSegment = so.a.h(iotDeviceContext.getDeviceIdMD5(), EnumIoTComponent.SEGMENT);
        this.deviceSegmentsLiveData = z0().D2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean C0(OnOffGraduallyBean onOffGraduallyBean) {
        return Boolean.valueOf(onOffGraduallyBean != null ? onOffGraduallyBean.isEnable() : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean E0(IoTLightStripDevice ioTLightStripDevice) {
        return Boolean.valueOf(ioTLightStripDevice != null ? ioTLightStripDevice.isSupportComponent(EnumIoTComponent.ON_OFF_GRADUALLY) : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IoTLightStripDevice v0(LocalIoTBaseDevice localIoTBaseDevice) {
        if (localIoTBaseDevice instanceof IoTLightStripDevice) {
            return (IoTLightStripDevice) localIoTBaseDevice;
        }
        return null;
    }

    private final LightStripRepository z0() {
        return (LightStripRepository) this.mLightStripRepository.getValue(this, X[0]);
    }

    public final void A0() {
        z0().L2().L0();
    }

    public final LiveData<Boolean> B0() {
        return this.isOnOffGradually;
    }

    public final LiveData<Boolean> D0() {
        return this.isSupportOnOffGradually;
    }

    /* JADX INFO: renamed from: F0, reason: from getter */
    public final boolean getIsSupportSegment() {
        return this.isSupportSegment;
    }

    public final void G0(DefaultStatesBean defaultStates) {
        kotlin.jvm.internal.j.h(defaultStates, "defaultStates");
        z0().Y2(defaultStates).C();
    }

    public final ze0.a H0(int segments) {
        return z0().j3(new DeviceSegmentBean(segments));
    }

    public final void I0(boolean z11) {
        z0().D3(new OnOffGraduallyBean(z11)).L0();
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel
    public int L(BaseALIoTDevice baseALIoTDevice) {
        return jr.b.c(EnumLightStripAvatarType.INSTANCE.a(baseALIoTDevice != null ? baseALIoTDevice.getDeviceIcon() : null));
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel
    public void O() {
        z0().getDeviceRunningInfoWithRealTimeInfo().L0();
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel
    public void P() {
        z0().getFirmwareLatestInfo().L0();
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel
    public LiveData<ThingFirmware> Q() {
        LiveData<ThingFirmware> firmwareLatestInfoData = z0().getFirmwareLatestInfoData();
        kotlin.jvm.internal.j.g(firmwareLatestInfoData, "mLightStripRepository.firmwareLatestInfoData");
        return firmwareLatestInfoData;
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel
    public void n0(BaseALIoTDevice baseALIoTDevice) {
        kotlin.jvm.internal.j.h(baseALIoTDevice, "baseALIoTDevice");
    }

    public final LiveData<IoTLightStripDevice> w0() {
        return this.deviceInfoLiveData;
    }

    public final void x0() {
        z0().A2().L0();
    }

    public final LiveData<Integer> y0() {
        return this.deviceSegmentsLiveData;
    }
}
