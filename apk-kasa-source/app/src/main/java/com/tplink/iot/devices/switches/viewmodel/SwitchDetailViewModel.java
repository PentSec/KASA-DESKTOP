package com.tplink.iot.devices.switches.viewmodel;

import android.app.Application;
import androidx.arch.core.util.Function;
import androidx.databinding.ObservableBoolean;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import com.tplink.iot.cloud.bean.thing.common.NextEvent;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.cloud.bean.thing.common.ThingUsage;
import com.tplink.iot.devicecommon.feature.NextEventFeature;
import com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel;
import com.tplink.iot.devices.switches.viewmodel.SwitchDetailViewModel;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotapi.repository.base.ThingBaseRepository;
import com.tplink.libtapoiotapi.repository.child.SwitchRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.PlugNextEvent;
import com.tplinkra.iot.events.EventConstants;
import fg0.j;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.m;
import yf0.l;

/* JADX INFO: compiled from: SwitchDetailViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010=\u001a\u00020<\u0012\u0006\u0010?\u001a\u00020>¢\u0006\u0004\b@\u0010AJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\u0006\u0010\u0005\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0006J\b\u0010\u000b\u001a\u00020\u0002H\u0016J\b\u0010\f\u001a\u00020\u0002H\u0016R\u001b\u0010\u0012\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001f\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00138\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001f\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00138\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018R\u0017\u0010#\u001a\u00020\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020$0\u00138\u0006¢\u0006\f\n\u0004\b%\u0010\u0016\u001a\u0004\b&\u0010\u0018R\u0017\u0010-\u001a\u00020(8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0017\u00103\u001a\u00020.8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0017\u00108\u001a\u0002048\u0006¢\u0006\f\n\u0004\b\n\u00105\u001a\u0004\b6\u00107R\u0014\u0010;\u001a\u0002098VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010:¨\u0006B"}, d2 = {"Lcom/tplink/iot/devices/switches/viewmodel/SwitchDetailViewModel;", "Lcom/tplink/iot/devicecommon/viewmodel/IoTDetailBaseViewModel;", "Lpf0/j;", "U0", "O0", "P0", "", "isOn", "Y0", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "b1", "u0", "x0", "Lcom/tplink/libtapoiotapi/repository/child/SwitchRepository;", "P", "Lbg0/d;", "T0", "()Lcom/tplink/libtapoiotapi/repository/child/SwitchRepository;", "mSwitchRepository", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/libtapoiotnetwork/bean/sub/IoTSubDevice;", "Q", "Landroidx/lifecycle/LiveData;", "N0", "()Landroidx/lifecycle/LiveData;", "deviceInfoLiveData", "Lcom/tplink/iot/cloud/bean/thing/common/ThingUsage;", ExifInterface.LONGITUDE_WEST, "Q0", "deviceUsageLiveData", "Landroidx/databinding/ObservableBoolean;", "X", "Landroidx/databinding/ObservableBoolean;", "X0", "()Landroidx/databinding/ObservableBoolean;", "isSwitchOn", "", "Y", "W0", "onOffFailCountLiveData", "Lcom/tplink/iot/devicecommon/feature/NextEventFeature$b;", "Z", "Lcom/tplink/iot/devicecommon/feature/NextEventFeature$b;", "V0", "()Lcom/tplink/iot/devicecommon/feature/NextEventFeature$b;", "nextEventFeatureHelper", "Lor/c;", "p0", "Lor/c;", "S0", "()Lor/c;", "lowBatteryFeatureHelper", "Lor/a;", "Lor/a;", "R0", "()Lor/a;", "firmwareErrorStatusFeatureHelper", "Lcom/tplink/libtapoiotapi/repository/base/ThingBaseRepository;", "()Lcom/tplink/libtapoiotapi/repository/base/ThingBaseRepository;", "mThingBaseRepository", "Landroid/app/Application;", "application", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "iotDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SwitchDetailViewModel extends IoTDetailBaseViewModel {

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    static final /* synthetic */ j<Object>[] f41195i1 = {m.h(new PropertyReference1Impl(SwitchDetailViewModel.class, "mSwitchRepository", "getMSwitchRepository()Lcom/tplink/libtapoiotapi/repository/child/SwitchRepository;", 0))};

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private final bg0.d mSwitchRepository;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private final LiveData<IoTSubDevice> deviceInfoLiveData;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private final LiveData<ThingUsage> deviceUsageLiveData;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private final ObservableBoolean isSwitchOn;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private final LiveData<Integer> onOffFailCountLiveData;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private final NextEventFeature.b nextEventFeatureHelper;

    /* JADX INFO: renamed from: b1, reason: collision with root package name and from kotlin metadata */
    private final or.a firmwareErrorStatusFeatureHelper;

    /* JADX INFO: renamed from: p0, reason: collision with root package name and from kotlin metadata */
    private final or.c lowBatteryFeatureHelper;

    /* JADX INFO: compiled from: SwitchDetailViewModel.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\n\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0010\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0007H\u0016¨\u0006\n"}, d2 = {"com/tplink/iot/devices/switches/viewmodel/SwitchDetailViewModel$a", "Lcom/tplink/iot/devicecommon/feature/NextEventFeature$b;", "", "d", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/iot/cloud/bean/thing/common/NextEvent;", "b", "Lpf0/j;", "c", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements NextEventFeature.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ThingContext f41198a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ SwitchDetailViewModel f41199b;

        a(ThingContext thingContext, SwitchDetailViewModel switchDetailViewModel) {
            this.f41198a = thingContext;
            this.f41199b = switchDetailViewModel;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final NextEvent f(NextEvent nextEvent) {
            return new PlugNextEvent(nextEvent);
        }

        @Override // com.tplink.iot.devicecommon.feature.NextEventFeature.b
        public void a() {
            this.f41199b.O0();
        }

        @Override // com.tplink.iot.devicecommon.feature.NextEventFeature.b
        public LiveData<NextEvent> b() {
            LiveData<NextEvent> map = Transformations.map(this.f41199b.T0().G1(), new Function() { // from class: com.tplink.iot.devices.switches.viewmodel.e
                @Override // androidx.arch.core.util.Function
                public final Object apply(Object obj) {
                    return SwitchDetailViewModel.a.f((NextEvent) obj);
                }
            });
            kotlin.jvm.internal.j.g(map, "map(mSwitchRepository.ne…xtEvent(it)\n            }");
            return map;
        }

        @Override // com.tplink.iot.devicecommon.feature.NextEventFeature.b
        public void c() {
            this.f41199b.U0();
        }

        @Override // com.tplink.iot.devicecommon.feature.NextEventFeature.b
        public String d() {
            LocalIoTBaseDevice localIoTDevice;
            ALIoTDevice ioTDevice = this.f41198a.getIoTDevice();
            if (ioTDevice == null || (localIoTDevice = ioTDevice.getLocalIoTDevice()) == null) {
                return null;
            }
            return localIoTDevice.getRegion();
        }
    }

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devices/switches/viewmodel/SwitchDetailViewModel$b", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "a", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements bg0.d<Object, SwitchRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final SwitchRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v1, types: [com.tplink.libtapoiotapi.repository.child.SwitchRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.b, java.lang.Object] */
        public b(ThingContext thingContext) {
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
    public SwitchDetailViewModel(Application application, ThingContext iotDeviceContext) {
        super(application, iotDeviceContext);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(iotDeviceContext, "iotDeviceContext");
        this.mSwitchRepository = new b(iotDeviceContext);
        LiveData<IoTSubDevice> map = Transformations.map(M(), new Function() { // from class: com.tplink.iot.devices.switches.viewmodel.b
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return SwitchDetailViewModel.M0((BaseALIoTDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map, "map(alIoTDeviceLiveData)…ce as? IoTSubDevice\n    }");
        this.deviceInfoLiveData = map;
        LiveData<ThingUsage> deviceUsageLiveData = T0().getDeviceUsageLiveData();
        kotlin.jvm.internal.j.g(deviceUsageLiveData, "mSwitchRepository.deviceUsageLiveData");
        this.deviceUsageLiveData = deviceUsageLiveData;
        IoTSubDevice value = map.getValue();
        this.isSwitchOn = new ObservableBoolean(value != null ? value.isDeviceOn() : false);
        this.onOffFailCountLiveData = T0().I3();
        this.nextEventFeatureHelper = new a(iotDeviceContext, this);
        this.lowBatteryFeatureHelper = new or.c(T0(), M());
        this.firmwareErrorStatusFeatureHelper = new or.a(T0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IoTSubDevice M0(BaseALIoTDevice baseALIoTDevice) {
        Object localIoTDevice = baseALIoTDevice != null ? baseALIoTDevice.getLocalIoTDevice() : null;
        if (localIoTDevice instanceof IoTSubDevice) {
            return (IoTSubDevice) localIoTDevice;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void O0() {
        T0().getDeviceRunningInfo().L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SwitchRepository T0() {
        return (SwitchRepository) this.mSwitchRepository.getValue(this, f41195i1[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void U0() {
        T0().getNextEvent().L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z0(SwitchDetailViewModel this$0, long j11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        uo.j.c(this$0.getMDeviceIdMD5(), System.currentTimeMillis() - j11, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a1(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c1(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final LiveData<IoTSubDevice> N0() {
        return this.deviceInfoLiveData;
    }

    public final void P0() {
        T0().getDeviceUsage().R0(jf0.a.c()).L0();
    }

    public final LiveData<ThingUsage> Q0() {
        return this.deviceUsageLiveData;
    }

    /* JADX INFO: renamed from: R0, reason: from getter */
    public final or.a getFirmwareErrorStatusFeatureHelper() {
        return this.firmwareErrorStatusFeatureHelper;
    }

    /* JADX INFO: renamed from: S0, reason: from getter */
    public final or.c getLowBatteryFeatureHelper() {
        return this.lowBatteryFeatureHelper;
    }

    /* JADX INFO: renamed from: V0, reason: from getter */
    public final NextEventFeature.b getNextEventFeatureHelper() {
        return this.nextEventFeatureHelper;
    }

    public final LiveData<Integer> W0() {
        return this.onOffFailCountLiveData;
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel
    public ThingBaseRepository X() {
        return T0();
    }

    /* JADX INFO: renamed from: X0, reason: from getter */
    public final ObservableBoolean getIsSwitchOn() {
        return this.isSwitchOn;
    }

    public final void Y0(boolean z11) {
        this.isSwitchOn.set(z11);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        ze0.a aVarL = T0().Q3(z11).u(bf0.a.a()).l(new df0.a() { // from class: com.tplink.iot.devices.switches.viewmodel.c
            @Override // df0.a
            public final void run() {
                SwitchDetailViewModel.Z0(this.f41214a, jCurrentTimeMillis);
            }
        });
        final l<Throwable, pf0.j> lVar = new l<Throwable, pf0.j>() { // from class: com.tplink.iot.devices.switches.viewmodel.SwitchDetailViewModel$setDeviceOnStatus$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                uo.j.c(this.this$0.getMDeviceIdMD5(), System.currentTimeMillis() - jCurrentTimeMillis, false);
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.devices.switches.viewmodel.d
            @Override // df0.g
            public final void accept(Object obj) {
                SwitchDetailViewModel.a1(lVar, obj);
            }
        }).C();
    }

    public final void b1(boolean z11) {
        T0().T3(z11);
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel
    public void u0() {
        O0();
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel
    public void x0() {
        MediatorLiveData<Boolean> mediatorLiveDataV = V();
        MutableLiveData<ThingFirmware> mutableLiveDataC1 = T0().C1();
        final l<ThingFirmware, pf0.j> lVar = new l<ThingFirmware, pf0.j>() { // from class: com.tplink.iot.devices.switches.viewmodel.SwitchDetailViewModel$setupSettingRedPointEvent$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(ThingFirmware thingFirmware) {
                invoke2(thingFirmware);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ThingFirmware thingFirmware) {
                MediatorLiveData mediatorLiveDataV2 = this.this$0.V();
                boolean z11 = false;
                if (thingFirmware != null && thingFirmware.isNeedToUpgrade()) {
                    z11 = true;
                }
                mediatorLiveDataV2.postValue(Boolean.valueOf(z11));
            }
        };
        mediatorLiveDataV.addSource(mutableLiveDataC1, new Observer() { // from class: com.tplink.iot.devices.switches.viewmodel.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SwitchDetailViewModel.c1(lVar, obj);
            }
        });
    }
}
