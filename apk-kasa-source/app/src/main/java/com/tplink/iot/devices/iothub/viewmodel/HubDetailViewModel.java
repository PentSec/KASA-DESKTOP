package com.tplink.iot.devices.iothub.viewmodel;

import android.app.Application;
import androidx.arch.core.util.Function;
import androidx.databinding.ObservableBoolean;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel;
import com.tplink.iot.devices.iothub.adapter.AlarmTypeAdapter;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotapi.repository.base.ThingBaseRepository;
import com.tplink.libtapoiotapi.repository.parent.HubRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.hub.IoTHubDevice;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.bean.hub.AlarmConfigure;
import com.tplinkra.db.android.model.Device;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.m;
import ze0.q;

/* JADX INFO: compiled from: HubDetailViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u00105\u001a\u000204\u0012\u0006\u00107\u001a\u000206¢\u0006\u0004\b8\u00109J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u000e\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\u0007\u001a\u00020\u0002J\u0006\u0010\b\u001a\u00020\u0002J\b\u0010\t\u001a\u00020\u0002H\u0016J\b\u0010\n\u001a\u00020\u0002H\u0016J\b\u0010\u000b\u001a\u00020\u0002H\u0016J\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\fR\u001b\u0010\u0013\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0019\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001f\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001f\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u001a8\u0006¢\u0006\f\n\u0004\b \u0010\u001c\u001a\u0004\b!\u0010\u001eR%\u0010'\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020$\u0018\u00010#0\u001a8\u0006¢\u0006\f\n\u0004\b%\u0010\u001c\u001a\u0004\b&\u0010\u001eR\u001f\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u001a8\u0006¢\u0006\f\n\u0004\b(\u0010\u001c\u001a\u0004\b)\u0010\u001eR\u0017\u00100\u001a\u00020+8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0014\u00103\u001a\u0002018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u00102¨\u0006:"}, d2 = {"Lcom/tplink/iot/devices/iothub/viewmodel/HubDetailViewModel;", "Lcom/tplink/iot/devicecommon/viewmodel/IoTDetailBaseViewModel;", "Lpf0/j;", "U0", "", "isOn", "c1", "X0", "Q0", "u0", "x0", "R", "Lze0/q;", "O0", "Lcom/tplink/libtapoiotapi/repository/parent/HubRepository;", "P", "Lbg0/d;", "W0", "()Lcom/tplink/libtapoiotapi/repository/parent/HubRepository;", "mHubRepository", "", "Q", "Ljava/lang/String;", "T0", "()Ljava/lang/String;", Device.DEVICE_MODEL, "Landroidx/lifecycle/LiveData;", ExifInterface.LONGITUDE_WEST, "Landroidx/lifecycle/LiveData;", "V0", "()Landroidx/lifecycle/LiveData;", "inAlarmLiveData", "X", "R0", "alarmConfigureTypeLiveData", "", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "Y", "S0", "allChildDeviceListLiveData", "Z", "a1", "isSupportIoTCloud", "Landroidx/databinding/ObservableBoolean;", "p0", "Landroidx/databinding/ObservableBoolean;", "Z0", "()Landroidx/databinding/ObservableBoolean;", "isAlarmOn", "Lcom/tplink/libtapoiotapi/repository/base/ThingBaseRepository;", "()Lcom/tplink/libtapoiotapi/repository/base/ThingBaseRepository;", "mThingBaseRepository", "Landroid/app/Application;", "application", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "iotDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class HubDetailViewModel extends IoTDetailBaseViewModel {

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    static final /* synthetic */ fg0.j<Object>[] f40139b1 = {m.h(new PropertyReference1Impl(HubDetailViewModel.class, "mHubRepository", "getMHubRepository()Lcom/tplink/libtapoiotapi/repository/parent/HubRepository;", 0))};

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private final bg0.d mHubRepository;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private final String deviceModel;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private final LiveData<Boolean> inAlarmLiveData;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private final LiveData<String> alarmConfigureTypeLiveData;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private final LiveData<List<BaseALIoTDevice>> allChildDeviceListLiveData;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private final LiveData<Boolean> isSupportIoTCloud;

    /* JADX INFO: renamed from: p0, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isAlarmOn;

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devices/iothub/viewmodel/HubDetailViewModel$a", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "a", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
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
    public HubDetailViewModel(Application application, ThingContext iotDeviceContext) {
        super(application, iotDeviceContext);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(iotDeviceContext, "iotDeviceContext");
        this.mHubRepository = new a(iotDeviceContext);
        ALIoTDevice ioTDevice = iotDeviceContext.getIoTDevice();
        String deviceModel = ioTDevice != null ? ioTDevice.getDeviceModel() : null;
        this.deviceModel = deviceModel == null ? "" : deviceModel;
        LiveData<Boolean> map = Transformations.map(M(), new Function() { // from class: com.tplink.iot.devices.iothub.viewmodel.f
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return HubDetailViewModel.Y0((BaseALIoTDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map, "map(alIoTDeviceLiveData)…bDevice)?.isInAlarm\n    }");
        this.inAlarmLiveData = map;
        LiveData<String> map2 = Transformations.map(W0().d2(), new Function() { // from class: com.tplink.iot.devices.iothub.viewmodel.g
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return HubDetailViewModel.N0(this.f40159a, (AlarmConfigure) obj);
            }
        });
        kotlin.jvm.internal.j.g(map2, "map(mHubRepository.alarm…tring.hub_ringtone)\n    }");
        this.alarmConfigureTypeLiveData = map2;
        MutableLiveData<List<BaseALIoTDevice>> mutableLiveDataE2 = W0().e2();
        kotlin.jvm.internal.j.g(mutableLiveDataE2, "mHubRepository.allChildDeviceListLiveData");
        this.allChildDeviceListLiveData = mutableLiveDataE2;
        LiveData<Boolean> map3 = Transformations.map(M(), new Function() { // from class: com.tplink.iot.devices.iothub.viewmodel.h
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return HubDetailViewModel.b1((BaseALIoTDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map3, "map(alIoTDeviceLiveData)…?.isSupportIoTCloud\n    }");
        this.isSupportIoTCloud = map3;
        this.isAlarmOn = new ObservableBoolean();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String N0(HubDetailViewModel this$0, AlarmConfigure alarmConfigure) {
        String type;
        String strA;
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (alarmConfigure != null && (type = alarmConfigure.getType()) != null && (strA = AlarmTypeAdapter.INSTANCE.a(type)) != null) {
            return strA;
        }
        String string = this$0.getApplication().getString(R.string.hub_ringtone);
        kotlin.jvm.internal.j.g(string, "getApplication<Applicati…ng(R.string.hub_ringtone)");
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean P0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    private final void U0() {
        W0().getDeviceRunningInfo().L0();
    }

    private final HubRepository W0() {
        return (HubRepository) this.mHubRepository.getValue(this, f40139b1[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean Y0(BaseALIoTDevice baseALIoTDevice) {
        Object localIoTDevice = baseALIoTDevice != null ? baseALIoTDevice.getLocalIoTDevice() : null;
        IoTHubDevice ioTHubDevice = localIoTDevice instanceof IoTHubDevice ? (IoTHubDevice) localIoTDevice : null;
        if (ioTHubDevice != null) {
            return Boolean.valueOf(ioTHubDevice.isInAlarm());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean b1(BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice != null) {
            return Boolean.valueOf(baseALIoTDevice.isSupportIoTCloud());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final q<Boolean> O0() {
        q<ThingFirmware> firmwareLatestInfo = W0().getFirmwareLatestInfo();
        final HubDetailViewModel$checkNeedToUpgradeHub$1 hubDetailViewModel$checkNeedToUpgradeHub$1 = new yf0.l<ThingFirmware, Boolean>() { // from class: com.tplink.iot.devices.iothub.viewmodel.HubDetailViewModel$checkNeedToUpgradeHub$1
            @Override // yf0.l
            public final Boolean invoke(ThingFirmware it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.valueOf(it.isNeedToUpgrade());
            }
        };
        q<Boolean> qVarT0 = firmwareLatestInfo.i0(new df0.l() { // from class: com.tplink.iot.devices.iothub.viewmodel.i
            @Override // df0.l
            public final Object apply(Object obj) {
                return HubDetailViewModel.P0(hubDetailViewModel$checkNeedToUpgradeHub$1, obj);
            }
        }).t0(Boolean.FALSE);
        kotlin.jvm.internal.j.g(qVarT0, "mHubRepository.firmwareL….onErrorReturnItem(false)");
        return qVarT0;
    }

    public final void Q0() {
        W0().c2().L0();
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel
    public void R() {
        W0().getFirmwareLatestInfo().L0();
    }

    public final LiveData<String> R0() {
        return this.alarmConfigureTypeLiveData;
    }

    public final LiveData<List<BaseALIoTDevice>> S0() {
        return this.allChildDeviceListLiveData;
    }

    /* JADX INFO: renamed from: T0, reason: from getter */
    public final String getDeviceModel() {
        return this.deviceModel;
    }

    public final LiveData<Boolean> V0() {
        return this.inAlarmLiveData;
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel
    public ThingBaseRepository X() {
        return W0();
    }

    public final void X0() {
        if (W0().l2().getValue() == null) {
            W0().k2().L0();
        }
    }

    /* JADX INFO: renamed from: Z0, reason: from getter */
    public final ObservableBoolean getIsAlarmOn() {
        return this.isAlarmOn;
    }

    public final LiveData<Boolean> a1() {
        return this.isSupportIoTCloud;
    }

    public final void c1(final boolean z11) {
        final boolean z12 = this.isAlarmOn.get();
        if (z11) {
            ze0.a aVarU = W0().U2().u(bf0.a.a());
            final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.devices.iothub.viewmodel.HubDetailViewModel$setAlarmOn$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(io.reactivex.disposables.b bVar) {
                    invoke2(bVar);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(io.reactivex.disposables.b bVar) {
                    this.this$0.getIsAlarmOn().set(z11);
                }
            };
            ze0.a aVarO = aVarU.o(new df0.g() { // from class: com.tplink.iot.devices.iothub.viewmodel.b
                @Override // df0.g
                public final void accept(Object obj) {
                    HubDetailViewModel.d1(lVar, obj);
                }
            });
            final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devices.iothub.viewmodel.HubDetailViewModel$setAlarmOn$2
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
                    this.this$0.getIsAlarmOn().set(z12);
                }
            };
            aVarO.m(new df0.g() { // from class: com.tplink.iot.devices.iothub.viewmodel.c
                @Override // df0.g
                public final void accept(Object obj) {
                    HubDetailViewModel.e1(lVar2, obj);
                }
            }).C();
            return;
        }
        ze0.a aVarU2 = W0().c3().u(bf0.a.a());
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar3 = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.devices.iothub.viewmodel.HubDetailViewModel$setAlarmOn$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(io.reactivex.disposables.b bVar) {
                invoke2(bVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(io.reactivex.disposables.b bVar) {
                this.this$0.getIsAlarmOn().set(z11);
            }
        };
        ze0.a aVarO2 = aVarU2.o(new df0.g() { // from class: com.tplink.iot.devices.iothub.viewmodel.d
            @Override // df0.g
            public final void accept(Object obj) {
                HubDetailViewModel.f1(lVar3, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar4 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devices.iothub.viewmodel.HubDetailViewModel$setAlarmOn$4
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
                this.this$0.getIsAlarmOn().set(z12);
            }
        };
        aVarO2.m(new df0.g() { // from class: com.tplink.iot.devices.iothub.viewmodel.e
            @Override // df0.g
            public final void accept(Object obj) {
                HubDetailViewModel.g1(lVar4, obj);
            }
        }).C();
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel
    public void u0() {
        U0();
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel
    public void x0() {
        MediatorLiveData<Boolean> mediatorLiveDataV = V();
        LiveData firmwareLatestInfoData = W0().getFirmwareLatestInfoData();
        final yf0.l<ThingFirmware, pf0.j> lVar = new yf0.l<ThingFirmware, pf0.j>() { // from class: com.tplink.iot.devices.iothub.viewmodel.HubDetailViewModel$setupSettingRedPointEvent$1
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
        mediatorLiveDataV.addSource(firmwareLatestInfoData, new Observer() { // from class: com.tplink.iot.devices.iothub.viewmodel.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HubDetailViewModel.h1(lVar, obj);
            }
        });
    }
}
