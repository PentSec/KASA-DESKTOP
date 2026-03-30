package com.tplink.iot.devices.dimmerplug.viewmodel;

import android.app.Application;
import androidx.arch.core.util.Function;
import androidx.databinding.ObservableBoolean;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import com.tplink.iot.cloud.bean.thing.common.NextEvent;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.cloud.bean.thing.common.ThingUsage;
import com.tplink.iot.devicecommon.feature.NextEventFeature;
import com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel;
import com.tplink.iot.devices.dimmerplug.viewmodel.DimmerPlugDetailViewModel;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotapi.repository.base.ThingBaseRepository;
import com.tplink.libtapoiotapi.repository.parent.DimmerPlugRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.bean.plug.IoTPlugDevice;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtpnetwork.IoTNetwork.bean.bulb.BrightnessPresetsBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.bulb.result.BulbNextEvent;
import df0.g;
import fg0.j;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.m;
import yf0.l;
import ze0.q;

/* JADX INFO: compiled from: DimmerPlugDetailViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u00109\u001a\u000208\u0012\u0006\u0010;\u001a\u00020:¢\u0006\u0004\b<\u0010=J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\u0006\u0010\u0005\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006J\b\u0010\t\u001a\u00020\u0002H\u0016J\b\u0010\n\u001a\u00020\u0002H\u0016J\u000e\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bJ\u0006\u0010\u000e\u001a\u00020\u0002J\u0012\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00100\u000fR\u001b\u0010\u0017\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001f\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u000f8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001d\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001e0\u000f8\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010\u001cR\u001f\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"0\u000f8\u0006¢\u0006\f\n\u0004\b#\u0010\u001a\u001a\u0004\b$\u0010\u001cR\u0017\u0010+\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u00101\u001a\u00020,8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0017\u00104\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b2\u0010(\u001a\u0004\b3\u0010*R\u0014\u00107\u001a\u0002058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u00106¨\u0006>"}, d2 = {"Lcom/tplink/iot/devices/dimmerplug/viewmodel/DimmerPlugDetailViewModel;", "Lcom/tplink/iot/devicecommon/viewmodel/IoTDetailBaseViewModel;", "Lpf0/j;", "Q0", "U0", "R0", "", "on", "Z0", "u0", "x0", "", DefaultStatesBean.KEY_BRIGHTNESS, "Y0", "N0", "Landroidx/lifecycle/LiveData;", "", "O0", "Lcom/tplink/libtapoiotapi/repository/parent/DimmerPlugRepository;", "P", "Lbg0/d;", "T0", "()Lcom/tplink/libtapoiotapi/repository/parent/DimmerPlugRepository;", "dimmerPlugRepository", "Lcom/tplink/libtapoiotnetwork/bean/plug/IoTPlugDevice;", "Q", "Landroidx/lifecycle/LiveData;", "P0", "()Landroidx/lifecycle/LiveData;", "deviceInfoLiveData", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/bulb/BrightnessPresetsBean;", ExifInterface.LONGITUDE_WEST, "getPresetsLiveData", "presetsLiveData", "Lcom/tplink/iot/cloud/bean/thing/common/ThingUsage;", "X", "S0", "deviceUsageLiveData", "Landroidx/databinding/ObservableBoolean;", "Y", "Landroidx/databinding/ObservableBoolean;", "X0", "()Landroidx/databinding/ObservableBoolean;", "isSwitchOn", "Lcom/tplink/iot/devicecommon/feature/NextEventFeature$b;", "Z", "Lcom/tplink/iot/devicecommon/feature/NextEventFeature$b;", "V0", "()Lcom/tplink/iot/devicecommon/feature/NextEventFeature$b;", "nextEventFeatureHelper", "p0", "W0", "isSupportBrightness", "Lcom/tplink/libtapoiotapi/repository/base/ThingBaseRepository;", "()Lcom/tplink/libtapoiotapi/repository/base/ThingBaseRepository;", "mThingBaseRepository", "Landroid/app/Application;", "application", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "iotDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DimmerPlugDetailViewModel extends IoTDetailBaseViewModel {

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    static final /* synthetic */ j<Object>[] f39898b1 = {m.h(new PropertyReference1Impl(DimmerPlugDetailViewModel.class, "dimmerPlugRepository", "getDimmerPlugRepository()Lcom/tplink/libtapoiotapi/repository/parent/DimmerPlugRepository;", 0))};

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private final bg0.d dimmerPlugRepository;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private final LiveData<IoTPlugDevice> deviceInfoLiveData;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private final LiveData<BrightnessPresetsBean> presetsLiveData;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private final LiveData<ThingUsage> deviceUsageLiveData;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private final ObservableBoolean isSwitchOn;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private final NextEventFeature.b nextEventFeatureHelper;

    /* JADX INFO: renamed from: p0, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isSupportBrightness;

    /* JADX INFO: compiled from: DimmerPlugDetailViewModel.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\n\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0010\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0007H\u0016¨\u0006\n"}, d2 = {"com/tplink/iot/devices/dimmerplug/viewmodel/DimmerPlugDetailViewModel$a", "Lcom/tplink/iot/devicecommon/feature/NextEventFeature$b;", "", "d", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/iot/cloud/bean/thing/common/NextEvent;", "b", "Lpf0/j;", "c", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements NextEventFeature.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ThingContext f39900a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ DimmerPlugDetailViewModel f39901b;

        a(ThingContext thingContext, DimmerPlugDetailViewModel dimmerPlugDetailViewModel) {
            this.f39900a = thingContext;
            this.f39901b = dimmerPlugDetailViewModel;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final NextEvent f(NextEvent nextEvent) {
            return new BulbNextEvent(nextEvent);
        }

        @Override // com.tplink.iot.devicecommon.feature.NextEventFeature.b
        public void a() {
            this.f39901b.Q0();
        }

        @Override // com.tplink.iot.devicecommon.feature.NextEventFeature.b
        public LiveData<NextEvent> b() {
            LiveData<NextEvent> map = Transformations.map(this.f39901b.T0().getNextEventLiveData(), new Function() { // from class: com.tplink.iot.devices.dimmerplug.viewmodel.e
                @Override // androidx.arch.core.util.Function
                public final Object apply(Object obj) {
                    return DimmerPlugDetailViewModel.a.f((NextEvent) obj);
                }
            });
            kotlin.jvm.internal.j.g(map, "map(dimmerPlugRepository…xtEvent(it)\n            }");
            return map;
        }

        @Override // com.tplink.iot.devicecommon.feature.NextEventFeature.b
        public void c() {
            this.f39901b.U0();
        }

        @Override // com.tplink.iot.devicecommon.feature.NextEventFeature.b
        public String d() {
            LocalIoTBaseDevice localIoTDevice;
            ALIoTDevice ioTDevice = this.f39900a.getIoTDevice();
            if (ioTDevice == null || (localIoTDevice = ioTDevice.getLocalIoTDevice()) == null) {
                return null;
            }
            return localIoTDevice.getRegion();
        }
    }

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devices/dimmerplug/viewmodel/DimmerPlugDetailViewModel$b", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "a", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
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
    public DimmerPlugDetailViewModel(Application application, ThingContext iotDeviceContext) {
        super(application, iotDeviceContext);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(iotDeviceContext, "iotDeviceContext");
        this.dimmerPlugRepository = new b(iotDeviceContext);
        LiveData<IoTPlugDevice> map = Transformations.map(T0().getDeviceInfoLiveData(), new Function() { // from class: com.tplink.iot.devices.dimmerplug.viewmodel.c
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return DimmerPlugDetailViewModel.M0((LocalIoTBaseDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map, "map(dimmerPlugRepository…? IoTPlugDevice\n        }");
        this.deviceInfoLiveData = map;
        this.presetsLiveData = T0().q2();
        LiveData<ThingUsage> deviceUsageLiveData = T0().getDeviceUsageLiveData();
        kotlin.jvm.internal.j.g(deviceUsageLiveData, "dimmerPlugRepository.deviceUsageLiveData");
        this.deviceUsageLiveData = deviceUsageLiveData;
        BaseALIoTDevice value = M().getValue();
        this.isSwitchOn = new ObservableBoolean(value != null ? value.isDeviceOn() : false);
        this.nextEventFeatureHelper = new a(iotDeviceContext, this);
        ObservableBoolean observableBoolean = new ObservableBoolean(false);
        this.isSupportBrightness = observableBoolean;
        observableBoolean.set(so.b.a(iotDeviceContext.getIoTDevice(), EnumIoTComponent.BRIGHTNESS));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IoTPlugDevice M0(LocalIoTBaseDevice localIoTBaseDevice) {
        if (localIoTBaseDevice instanceof IoTPlugDevice) {
            return (IoTPlugDevice) localIoTBaseDevice;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Q0() {
        T0().getDeviceRunningInfo().L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DimmerPlugRepository T0() {
        return (DimmerPlugRepository) this.dimmerPlugRepository.getValue(this, f39898b1[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void U0() {
        T0().getNextEvent().L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a1(DimmerPlugDetailViewModel this$0, long j11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        uo.j.c(this$0.getMDeviceIdMD5(), System.currentTimeMillis() - j11, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b1(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c1(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void N0() {
        q<BrightnessPresetsBean> qVarD2 = T0().d2();
        if (qVarD2 != null) {
            qVarD2.L0();
        }
    }

    public final LiveData<List<Integer>> O0() {
        return T0().c2();
    }

    public final LiveData<IoTPlugDevice> P0() {
        return this.deviceInfoLiveData;
    }

    public final void R0() {
        T0().getDeviceUsage().R0(jf0.a.c()).L0();
    }

    public final LiveData<ThingUsage> S0() {
        return this.deviceUsageLiveData;
    }

    /* JADX INFO: renamed from: V0, reason: from getter */
    public final NextEventFeature.b getNextEventFeatureHelper() {
        return this.nextEventFeatureHelper;
    }

    /* JADX INFO: renamed from: W0, reason: from getter */
    public final ObservableBoolean getIsSupportBrightness() {
        return this.isSupportBrightness;
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel
    /* JADX INFO: renamed from: X */
    public ThingBaseRepository getMThingBaseRepository() {
        return T0();
    }

    /* JADX INFO: renamed from: X0, reason: from getter */
    public final ObservableBoolean getIsSwitchOn() {
        return this.isSwitchOn;
    }

    public final void Y0(int i11) {
        ze0.a aVarS2 = T0().s2(i11);
        if (aVarS2 != null) {
            aVarS2.C();
        }
    }

    public final void Z0(boolean z11) {
        this.isSwitchOn.set(z11);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        ze0.a aVarL = T0().B2(z11).l(new df0.a() { // from class: com.tplink.iot.devices.dimmerplug.viewmodel.a
            @Override // df0.a
            public final void run() {
                DimmerPlugDetailViewModel.a1(this.f39910a, jCurrentTimeMillis);
            }
        });
        final l<Throwable, pf0.j> lVar = new l<Throwable, pf0.j>() { // from class: com.tplink.iot.devices.dimmerplug.viewmodel.DimmerPlugDetailViewModel$setDeviceOn$2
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
        aVarL.m(new g() { // from class: com.tplink.iot.devices.dimmerplug.viewmodel.b
            @Override // df0.g
            public final void accept(Object obj) {
                DimmerPlugDetailViewModel.b1(lVar, obj);
            }
        }).C();
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel
    public void u0() {
        Q0();
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel
    public void x0() {
        MediatorLiveData<Boolean> mediatorLiveDataV = V();
        LiveData firmwareLatestInfoData = T0().getFirmwareLatestInfoData();
        final l<ThingFirmware, pf0.j> lVar = new l<ThingFirmware, pf0.j>() { // from class: com.tplink.iot.devices.dimmerplug.viewmodel.DimmerPlugDetailViewModel$setupSettingRedPointEvent$1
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
        mediatorLiveDataV.addSource(firmwareLatestInfoData, new Observer() { // from class: com.tplink.iot.devices.dimmerplug.viewmodel.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DimmerPlugDetailViewModel.c1(lVar, obj);
            }
        });
    }
}
