package com.tplink.iot.devices.iothub.viewmodel;

import android.app.Application;
import androidx.arch.core.util.Function;
import androidx.databinding.ObservableBoolean;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.tplink.iot.Utils.iot.v;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel;
import com.tplink.iot.devicefeature.matter.utils.MatterUiUtilsKt;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotapi.repository.parent.HubRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtpnetwork.IoTNetwork.bean.hub.result.LoadInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.matter.MatterCommissionedStatusResult;
import com.tplink.libtpnetwork.enumerate.EnumHubAvatarType;
import com.tplink.libtpnetwork.enumerate.EnumKasaHubAvatarType;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: HubSettingsViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010.\u001a\u00020-\u0012\u0006\u00100\u001a\u00020/¢\u0006\u0004\b1\u00102J\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0004\u001a\u00020\u0002J\u0012\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\u0010\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\tH\u0016J\b\u0010\f\u001a\u00020\u0002H\u0016J\b\u0010\r\u001a\u00020\u0002H\u0016J\u0010\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016R\u001b\u0010\u0014\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0016R\u001f\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\t8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\"\u001a\u00020\u001e8\u0006¢\u0006\f\n\u0004\b\f\u0010\u001f\u001a\u0004\b \u0010!R\u001f\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b$\u0010\u001cR\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020#0\t8\u0006¢\u0006\f\n\u0004\b&\u0010\u001a\u001a\u0004\b'\u0010\u001cR\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00020)0\t8\u0006¢\u0006\f\n\u0004\b*\u0010\u001a\u001a\u0004\b+\u0010\u001c¨\u00063"}, d2 = {"Lcom/tplink/iot/devices/iothub/viewmodel/HubSettingsViewModel;", "Lcom/tplink/iot/devicecommon/viewmodel/IoTSettingsBaseViewModel;", "Lpf0/j;", "x0", "B0", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", "", "L", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/iot/cloud/bean/thing/common/ThingFirmware;", "Q", "P", "O", "n0", "Lcom/tplink/libtapoiotapi/repository/parent/HubRepository;", "I", "Lbg0/d;", "A0", "()Lcom/tplink/libtapoiotapi/repository/parent/HubRepository;", "mHubRepository", "Lcom/tplink/libtapoiotapi/iotcomponent/matter/e;", "Lcom/tplink/libtapoiotapi/iotcomponent/matter/e;", "mMatterComponentProxy", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/hub/result/LoadInfoBean;", "M", "Landroidx/lifecycle/LiveData;", "y0", "()Landroidx/lifecycle/LiveData;", "loadInfoLiveData", "Landroidx/databinding/ObservableBoolean;", "Landroidx/databinding/ObservableBoolean;", "E0", "()Landroidx/databinding/ObservableBoolean;", "isSupportBindToMatter", "", "w0", "bindToMatterStatusText", ExifInterface.LONGITUDE_WEST, "z0", "loadLevelStr", "", "X", "C0", "isHighLoad", "Landroid/app/Application;", "application", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "iotDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class HubSettingsViewModel extends IoTSettingsBaseViewModel {
    static final /* synthetic */ fg0.j<Object>[] Y = {m.h(new PropertyReference1Impl(HubSettingsViewModel.class, "mHubRepository", "getMHubRepository()Lcom/tplink/libtapoiotapi/repository/parent/HubRepository;", 0))};

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final bg0.d mHubRepository;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private final com.tplink.libtapoiotapi.iotcomponent.matter.e mMatterComponentProxy;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private final LiveData<LoadInfoBean> loadInfoLiveData;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private final ObservableBoolean isSupportBindToMatter;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private final LiveData<String> bindToMatterStatusText;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private final LiveData<String> loadLevelStr;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private final LiveData<Boolean> isHighLoad;

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devices/iothub/viewmodel/HubSettingsViewModel$a", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "a", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements bg0.d<Object, HubRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final HubRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v1, types: [com.tplink.libtapoiotapi.repository.parent.HubRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.b, java.lang.Object] */
        public a(ThingContext thingContext) {
            ?? C = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(thingContext, HubRepository.class);
            kotlin.jvm.internal.j.g(C, "create(this@deviceRepository, REPO::class.java)");
            this.mRepoValue = C;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public HubRepository getValue(Object thisRef, fg0.j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HubSettingsViewModel(Application application, ThingContext iotDeviceContext) {
        super(application, iotDeviceContext);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(iotDeviceContext, "iotDeviceContext");
        this.mHubRepository = new a(iotDeviceContext);
        String deviceIdMD5 = iotDeviceContext.getDeviceIdMD5();
        kotlin.jvm.internal.j.g(deviceIdMD5, "iotDeviceContext.deviceIdMD5");
        com.tplink.libtapoiotapi.iotcomponent.matter.e eVarF = d30.b.f(deviceIdMD5);
        this.mMatterComponentProxy = eVarF;
        LiveData<LoadInfoBean> liveDataJ2 = A0().j2();
        kotlin.jvm.internal.j.g(liveDataJ2, "mHubRepository.loadInfoLiveData");
        this.loadInfoLiveData = liveDataJ2;
        this.isSupportBindToMatter = new ObservableBoolean(false);
        LiveData<String> map = Transformations.map(eVarF.c(), new Function() { // from class: com.tplink.iot.devices.iothub.viewmodel.j
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return HubSettingsViewModel.v0(this.f40161a, (MatterCommissionedStatusResult) obj);
            }
        });
        kotlin.jvm.internal.j.g(map, "map(\n        mMatterComp…tApplication(), it)\n    }");
        this.bindToMatterStatusText = map;
        LiveData<String> map2 = Transformations.map(liveDataJ2, new Function() { // from class: com.tplink.iot.devices.iothub.viewmodel.k
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return HubSettingsViewModel.F0(this.f40162a, (LoadInfoBean) obj);
            }
        });
        kotlin.jvm.internal.j.g(map2, "map(loadInfoLiveData) {\n…l))\n        } ?: \"\"\n    }");
        this.loadLevelStr = map2;
        LiveData<Boolean> map3 = Transformations.map(liveDataJ2, new Function() { // from class: com.tplink.iot.devices.iothub.viewmodel.l
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return HubSettingsViewModel.D0((LoadInfoBean) obj);
            }
        });
        kotlin.jvm.internal.j.g(map3, "map(loadInfoLiveData) {\n…\n        } ?: false\n    }");
        this.isHighLoad = map3;
    }

    private final HubRepository A0() {
        return (HubRepository) this.mHubRepository.getValue(this, Y[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean D0(LoadInfoBean loadInfoBean) {
        return Boolean.valueOf(loadInfoBean != null ? v.k(loadInfoBean.getLoadLevel()) : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String F0(HubSettingsViewModel this$0, LoadInfoBean loadInfoBean) {
        String string;
        kotlin.jvm.internal.j.h(this$0, "this$0");
        return (loadInfoBean == null || (string = this$0.getApplication().getString(v.e(loadInfoBean.getLoadLevel()))) == null) ? "" : string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String v0(HubSettingsViewModel this$0, MatterCommissionedStatusResult matterCommissionedStatusResult) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        Application application = this$0.getApplication();
        kotlin.jvm.internal.j.g(application, "getApplication()");
        return MatterUiUtilsKt.g(application, matterCommissionedStatusResult);
    }

    public final void B0() {
        this.mMatterComponentProxy.d().L0();
    }

    public final LiveData<Boolean> C0() {
        return this.isHighLoad;
    }

    /* JADX INFO: renamed from: E0, reason: from getter */
    public final ObservableBoolean getIsSupportBindToMatter() {
        return this.isSupportBindToMatter;
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel
    public int L(BaseALIoTDevice baseALIoTDevice) {
        String deviceIcon = baseALIoTDevice != null ? baseALIoTDevice.getDeviceIcon() : null;
        if (deviceIcon == null) {
            deviceIcon = "";
        }
        boolean z11 = false;
        if (baseALIoTDevice != null && baseALIoTDevice.isTapoRemodelKasaHub()) {
            z11 = true;
        }
        if (z11) {
            return bs.a.a(EnumKasaHubAvatarType.fromString(deviceIcon), true);
        }
        return v.g(EnumHubAvatarType.fromString(deviceIcon), baseALIoTDevice != null ? baseALIoTDevice.getDeviceModel() : null);
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel
    public void O() {
        A0().getDeviceRunningInfoWithRealTimeInfo().L0();
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel
    public void P() {
        A0().getFirmwareLatestInfo().L0();
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel
    public LiveData<ThingFirmware> Q() {
        LiveData<ThingFirmware> firmwareLatestInfoData = A0().getFirmwareLatestInfoData();
        kotlin.jvm.internal.j.g(firmwareLatestInfoData, "mHubRepository.firmwareLatestInfoData");
        return firmwareLatestInfoData;
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel
    public void n0(BaseALIoTDevice baseALIoTDevice) {
        kotlin.jvm.internal.j.h(baseALIoTDevice, "baseALIoTDevice");
        ObservableBoolean observableBoolean = this.isSupportBindToMatter;
        com.tplink.libtapoiotapi.iotcomponent.matter.f fVar = com.tplink.libtapoiotapi.iotcomponent.matter.f.f66870a;
        Object localIoTDevice = baseALIoTDevice.getLocalIoTDevice();
        observableBoolean.set(fVar.b(localIoTDevice instanceof LocalIoTBaseDevice ? (LocalIoTBaseDevice) localIoTDevice : null));
    }

    public final LiveData<String> w0() {
        return this.bindToMatterStatusText;
    }

    public final void x0() {
        if (A0().isHttpTMPAvailable()) {
            A0().g2().L0();
        }
    }

    public final LiveData<LoadInfoBean> y0() {
        return this.loadInfoLiveData;
    }

    public final LiveData<String> z0() {
        return this.loadLevelStr;
    }
}
