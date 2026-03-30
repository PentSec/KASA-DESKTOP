package com.tplink.iot.devices.switches.viewmodel;

import android.app.Application;
import androidx.arch.core.util.Function;
import androidx.databinding.ObservableBoolean;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libtapoiotapi.repository.child.SwitchRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.params.DelayActionInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.params.DoubleClickInfoBean;
import com.tplink.libtpnetwork.enumerate.EnumSwitchAvatarType;
import fg0.j;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: SwitchSettingsViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u00106\u001a\u000205\u0012\u0006\u00108\u001a\u000207¢\u0006\u0004\b9\u0010:J\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0004\u001a\u00020\u0002J\u0012\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\u0010\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\tH\u0016J\b\u0010\f\u001a\u00020\u0002H\u0016J\b\u0010\r\u001a\u00020\u0002H\u0016J\u0010\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016R\u001b\u0010\u0014\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0016R\u001f\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\t8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001d\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001e0\t8\u0006¢\u0006\f\n\u0004\b\f\u0010\u001a\u001a\u0004\b\u001f\u0010\u001cR\u0017\u0010%\u001a\u00020!8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010+\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u00101\u001a\u00020,8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0017\u00104\u001a\u00020,8\u0006¢\u0006\f\n\u0004\b2\u0010.\u001a\u0004\b3\u00100¨\u0006;"}, d2 = {"Lcom/tplink/iot/devices/switches/viewmodel/SwitchSettingsViewModel;", "Lcom/tplink/iot/devicecommon/viewmodel/IoTSettingsBaseViewModel;", "Lpf0/j;", "u0", "w0", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", "", "L", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/iot/cloud/bean/thing/common/ThingFirmware;", "Q", "P", "O", "n0", "Lcom/tplink/libtapoiotapi/repository/child/SwitchRepository;", "I", "Lbg0/d;", "A0", "()Lcom/tplink/libtapoiotapi/repository/child/SwitchRepository;", "mSwitchRepository", "Lcom/tplink/libtapoiotapi/iotcomponent/doubleclick/a;", "Lcom/tplink/libtapoiotapi/iotcomponent/doubleclick/a;", "mDoubleClickComponentProxy", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/params/DelayActionInfoBean;", "M", "Landroidx/lifecycle/LiveData;", "v0", "()Landroidx/lifecycle/LiveData;", "delayOffInfoLiveData", "", "x0", "doubleClickOn", "Lor/c;", "Lor/c;", "z0", "()Lor/c;", "lowBatteryFeatureHelper", "Lor/a;", ExifInterface.LONGITUDE_WEST, "Lor/a;", "y0", "()Lor/a;", "firmwareErrorStatusFeatureHelper", "Landroidx/databinding/ObservableBoolean;", "X", "Landroidx/databinding/ObservableBoolean;", "B0", "()Landroidx/databinding/ObservableBoolean;", "isSupportDelayAction", "Y", "C0", "isSupportDoubleClick", "Landroid/app/Application;", "application", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "iotDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SwitchSettingsViewModel extends IoTSettingsBaseViewModel {
    static final /* synthetic */ j<Object>[] Z = {m.h(new PropertyReference1Impl(SwitchSettingsViewModel.class, "mSwitchRepository", "getMSwitchRepository()Lcom/tplink/libtapoiotapi/repository/child/SwitchRepository;", 0))};

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final bg0.d mSwitchRepository;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private final com.tplink.libtapoiotapi.iotcomponent.doubleclick.a mDoubleClickComponentProxy;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private final LiveData<DelayActionInfoBean> delayOffInfoLiveData;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private final LiveData<String> doubleClickOn;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private final or.c lowBatteryFeatureHelper;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private final or.a firmwareErrorStatusFeatureHelper;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private final ObservableBoolean isSupportDelayAction;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private final ObservableBoolean isSupportDoubleClick;

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devices/switches/viewmodel/SwitchSettingsViewModel$a", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "a", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements bg0.d<Object, SwitchRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final SwitchRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v1, types: [com.tplink.libtapoiotapi.repository.child.SwitchRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.b, java.lang.Object] */
        public a(ThingContext thingContext) {
            ?? C = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(thingContext, SwitchRepository.class);
            kotlin.jvm.internal.j.g(C, "create(this@deviceRepository, REPO::class.java)");
            this.mRepoValue = C;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SwitchRepository getValue(Object thisRef, j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwitchSettingsViewModel(Application application, ThingContext iotDeviceContext) {
        super(application, iotDeviceContext);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(iotDeviceContext, "iotDeviceContext");
        this.mSwitchRepository = new a(iotDeviceContext);
        com.tplink.libtapoiotapi.iotcomponent.doubleclick.a aVarU = W().u();
        this.mDoubleClickComponentProxy = aVarU;
        this.delayOffInfoLiveData = A0().a();
        LiveData<String> map = Transformations.map(aVarU.p(), new Function() { // from class: com.tplink.iot.devices.switches.viewmodel.h
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return SwitchSettingsViewModel.t0((DoubleClickInfoBean) obj);
            }
        });
        kotlin.jvm.internal.j.g(map, "map(mDoubleClickComponen…ff)\n        } ?: \"\"\n    }");
        this.doubleClickOn = map;
        this.lowBatteryFeatureHelper = new or.c(A0(), J());
        this.firmwareErrorStatusFeatureHelper = new or.a(A0());
        this.isSupportDelayAction = new ObservableBoolean(false);
        this.isSupportDoubleClick = new ObservableBoolean(false);
    }

    private final SwitchRepository A0() {
        return (SwitchRepository) this.mSwitchRepository.getValue(this, Z[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String t0(DoubleClickInfoBean doubleClickInfoBean) {
        if (doubleClickInfoBean != null) {
            String string = AppContext.f64084c.getString(doubleClickInfoBean.getEnable() ? R.string.status_on : R.string.status_off);
            if (string != null) {
                return string;
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: B0, reason: from getter */
    public final ObservableBoolean getIsSupportDelayAction() {
        return this.isSupportDelayAction;
    }

    /* JADX INFO: renamed from: C0, reason: from getter */
    public final ObservableBoolean getIsSupportDoubleClick() {
        return this.isSupportDoubleClick;
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel
    public int L(BaseALIoTDevice baseALIoTDevice) {
        return pr.a.e(EnumSwitchAvatarType.INSTANCE.a(baseALIoTDevice != null ? baseALIoTDevice.getDeviceIcon() : null), baseALIoTDevice != null ? baseALIoTDevice.getDeviceModel() : null);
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
        MutableLiveData<ThingFirmware> mutableLiveDataC1 = A0().C1();
        kotlin.jvm.internal.j.g(mutableLiveDataC1, "mSwitchRepository.firmwareLatestInfoData");
        return mutableLiveDataC1;
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel
    public void n0(BaseALIoTDevice baseALIoTDevice) {
        kotlin.jvm.internal.j.h(baseALIoTDevice, "baseALIoTDevice");
        this.isSupportDelayAction.set(so.b.a(baseALIoTDevice, EnumIoTComponent.DELAY_ACTION));
        this.isSupportDoubleClick.set(so.b.a(baseALIoTDevice, EnumIoTComponent.DOUBLE_CLICK));
    }

    public final void u0() {
        if (this.isSupportDelayAction.get()) {
            A0().j().L0();
        }
    }

    public final LiveData<DelayActionInfoBean> v0() {
        return this.delayOffInfoLiveData;
    }

    public final void w0() {
        if (this.isSupportDoubleClick.get()) {
            this.mDoubleClickComponentProxy.o().L0();
        }
    }

    public final LiveData<String> x0() {
        return this.doubleClickOn;
    }

    /* JADX INFO: renamed from: y0, reason: from getter */
    public final or.a getFirmwareErrorStatusFeatureHelper() {
        return this.firmwareErrorStatusFeatureHelper;
    }

    /* JADX INFO: renamed from: z0, reason: from getter */
    public final or.c getLowBatteryFeatureHelper() {
        return this.lowBatteryFeatureHelper;
    }
}
