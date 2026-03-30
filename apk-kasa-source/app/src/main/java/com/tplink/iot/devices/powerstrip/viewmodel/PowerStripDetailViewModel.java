package com.tplink.iot.devices.powerstrip.viewmodel;

import android.app.Application;
import android.text.TextUtils;
import androidx.arch.core.util.Function;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import com.google.android.material.timepicker.TimeModel;
import com.tplink.iot.Utils.iot.z;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.cloud.bean.thing.common.ThingUsage;
import com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libiotcloud.bean.DeviceManagerInfoBean;
import com.tplink.libiotcloud.bean.TCDeviceUserInfoBean;
import com.tplink.libtapoiotapi.repository.base.ThingBaseRepository;
import com.tplink.libtapoiotapi.repository.parent.PowerStripRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import java.util.Formatter;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.PropertyReference1Impl;
import lr.DetailBgOnStatus;

/* JADX INFO: compiled from: PowerStripDetailViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010A\u001a\u00020@\u0012\u0006\u0010C\u001a\u00020B¢\u0006\u0004\bD\u0010EJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0002H\u0016J\u0016\u0010\n\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bJ\b\u0010\u000b\u001a\u00020\u0002H\u0016R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u000f\u001a\u0004\b\u0014\u0010\u0011R\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\f8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u000f\u001a\u0004\b\u0017\u0010\u0011R\"\u0010 \u001a\u00020\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001b\u0010&\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R#\u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0(0'8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001f\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010)0\f8\u0006¢\u0006\f\n\u0004\b/\u0010\u000f\u001a\u0004\b0\u0010\u0011R\u001d\u00104\u001a\b\u0012\u0004\u0012\u0002020\f8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u000f\u001a\u0004\b3\u0010\u0011R\u0014\u00107\u001a\u0002058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u00106R\u001a\u00109\u001a\b\u0012\u0004\u0012\u00020\b0'8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b8\u0010-R\u001a\u0010;\u001a\b\u0012\u0004\u0012\u00020\b0'8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b:\u0010-R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00060'8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010-R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00060'8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010-R\u001a\u0010?\u001a\b\u0012\u0004\u0012\u00020\b0'8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b>\u0010-¨\u0006F"}, d2 = {"Lcom/tplink/iot/devices/powerstrip/viewmodel/PowerStripDetailViewModel;", "Lcom/tplink/iot/devicecommon/viewmodel/IoTDetailBaseViewModel;", "Lpf0/j;", "U0", "u0", "x0", "", "childDeviceIdMD5", "", "isFavorite", "R0", "R", "Landroidx/lifecycle/MutableLiveData;", "Llr/a;", "P", "Landroidx/lifecycle/MutableLiveData;", "a1", "()Landroidx/lifecycle/MutableLiveData;", "isPlugTurnOn", "Q", "Z0", "isBulbTurnOn", ExifInterface.LONGITUDE_WEST, "X0", "showLocation", "", "X", "I", "Y0", "()I", "b1", "(I)V", "startPosition", "Lcom/tplink/libtapoiotapi/repository/parent/PowerStripRepository;", "Y", "Lbg0/d;", "W0", "()Lcom/tplink/libtapoiotapi/repository/parent/PowerStripRepository;", "mParentPowerStripRepository", "Landroidx/lifecycle/LiveData;", "", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "Z", "Landroidx/lifecycle/LiveData;", "S0", "()Landroidx/lifecycle/LiveData;", "childDeviceListLiveData", "p0", "T0", "currentChildDevice", "Lcom/tplink/iot/cloud/bean/thing/common/ThingUsage;", "V0", "deviceUsageLiveData", "Lcom/tplink/libtapoiotapi/repository/base/ThingBaseRepository;", "()Lcom/tplink/libtapoiotapi/repository/base/ThingBaseRepository;", "mThingBaseRepository", "h0", "isLocationVisible", "d0", "isCommonDevice", "deviceShareCountStr", "nickname", "q0", "isSupportIoTCloudComponent", "Landroid/app/Application;", "application", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "iotDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PowerStripDetailViewModel extends IoTDetailBaseViewModel {

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    static final /* synthetic */ fg0.j<Object>[] f40790i1 = {kotlin.jvm.internal.m.h(new PropertyReference1Impl(PowerStripDetailViewModel.class, "mParentPowerStripRepository", "getMParentPowerStripRepository()Lcom/tplink/libtapoiotapi/repository/parent/PowerStripRepository;", 0))};

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private final MutableLiveData<DetailBgOnStatus> isPlugTurnOn;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private final MutableLiveData<DetailBgOnStatus> isBulbTurnOn;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private final MutableLiveData<Boolean> showLocation;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private int startPosition;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private final bg0.d mParentPowerStripRepository;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private final LiveData<List<BaseALIoTDevice>> childDeviceListLiveData;

    /* JADX INFO: renamed from: b1, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<ThingUsage> deviceUsageLiveData;

    /* JADX INFO: renamed from: p0, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<BaseALIoTDevice> currentChildDevice;

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devices/powerstrip/viewmodel/PowerStripDetailViewModel$a", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "a", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements bg0.d<Object, PowerStripRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final PowerStripRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v1, types: [com.tplink.libtapoiotapi.repository.parent.PowerStripRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.b, java.lang.Object] */
        public a(ThingContext thingContext) {
            ?? C = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(thingContext, PowerStripRepository.class);
            kotlin.jvm.internal.j.g(C, "create(this@deviceRepository, REPO::class.java)");
            this.mRepoValue = C;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public PowerStripRepository getValue(Object thisRef, fg0.j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PowerStripDetailViewModel(Application application, ThingContext iotDeviceContext) {
        super(application, iotDeviceContext);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(iotDeviceContext, "iotDeviceContext");
        this.isPlugTurnOn = new MutableLiveData<>();
        this.isBulbTurnOn = new MutableLiveData<>();
        this.showLocation = new MutableLiveData<>();
        this.startPosition = -1;
        this.mParentPowerStripRepository = new a(iotDeviceContext);
        MediatorLiveData<List<BaseALIoTDevice>> mediatorLiveDataG1 = W0().G1();
        kotlin.jvm.internal.j.g(mediatorLiveDataG1, "mParentPowerStripReposit…y.childDeviceListLiveData");
        this.childDeviceListLiveData = mediatorLiveDataG1;
        this.currentChildDevice = new MutableLiveData<>();
        this.deviceUsageLiveData = new MutableLiveData<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String K0(BaseALIoTDevice baseALIoTDevice) {
        DeviceManagerInfoBean deviceManagerInfo;
        List<TCDeviceUserInfoBean> userInfo;
        Formatter formatter = new Formatter();
        Object[] objArr = new Object[1];
        objArr[0] = Integer.valueOf(Math.max(((baseALIoTDevice == null || (deviceManagerInfo = baseALIoTDevice.getDeviceManagerInfo()) == null || (userInfo = deviceManagerInfo.getUserInfo()) == null) ? 1 : userInfo.size()) - 1, 0));
        Formatter formatter2 = formatter.format(TimeModel.NUMBER_FORMAT, objArr);
        String string = formatter2.toString();
        kotlin.jvm.internal.j.g(string, "fmt.toString()");
        formatter2.close();
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean L0(BaseALIoTDevice baseALIoTDevice) {
        return Boolean.valueOf(baseALIoTDevice != null ? baseALIoTDevice.isCommonDevice() : true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean M0(PowerStripDetailViewModel this$0, String str) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        boolean z11 = false;
        if (kotlin.jvm.internal.j.c(this$0.showLocation.getValue(), Boolean.TRUE) && !TextUtils.isEmpty(str)) {
            z11 = true;
        }
        return Boolean.valueOf(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean N0(List list) {
        BaseALIoTDevice baseALIoTDevice = list != null ? (BaseALIoTDevice) CollectionsKt___CollectionsKt.N(list) : null;
        ALIoTDevice aLIoTDevice = baseALIoTDevice instanceof ALIoTDevice ? (ALIoTDevice) baseALIoTDevice : null;
        return Boolean.valueOf(aLIoTDevice != null ? aLIoTDevice.isSupportIoTComponent(EnumIoTComponent.IOT_CLOUD) : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String O0(PowerStripDetailViewModel this$0, List list) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        List list2 = list;
        if (!(list2 == null || list2.isEmpty())) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                BaseALIoTDevice baseALIoTDevice = (BaseALIoTDevice) it.next();
                if (z.k(baseALIoTDevice, this$0.startPosition)) {
                    String strF = com.tplink.iot.Utils.iot.q.f(this$0.getApplication(), baseALIoTDevice);
                    kotlin.jvm.internal.j.g(strF, "getDeviceName(getApplication(), device)");
                    return strF;
                }
            }
        }
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String P0(PowerStripDetailViewModel this$0, BaseALIoTDevice baseALIoTDevice) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        return com.tplink.iot.Utils.iot.q.f(this$0.getApplication(), baseALIoTDevice);
    }

    private final void U0() {
        if (!getIsUserRoleTypeDevice()) {
            W0().getDeviceRunningInfoMultiplexing().L0();
            return;
        }
        BaseALIoTDevice value = this.currentChildDevice.getValue();
        String deviceIdMD5 = value != null ? value.getDeviceIdMD5() : null;
        if (deviceIdMD5 != null) {
            ((PowerStripRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, PowerStripRepository.class)).getDeviceRunningInfo().L0();
        }
    }

    private final PowerStripRepository W0() {
        return (PowerStripRepository) this.mParentPowerStripRepository.getValue(this, f40790i1[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel
    public LiveData<String> Q() {
        LiveData<String> map = Transformations.map(this.currentChildDevice, new Function() { // from class: com.tplink.iot.devices.powerstrip.viewmodel.i
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return PowerStripDetailViewModel.K0((BaseALIoTDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map, "map(currentChildDevice) …   personNumStr\n        }");
        return map;
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel
    public void R() {
        super.R();
        W0().getFirmwareLatestInfo().L0();
    }

    public final void R0(String childDeviceIdMD5, boolean z11) {
        kotlin.jvm.internal.j.h(childDeviceIdMD5, "childDeviceIdMD5");
        com.tplink.libtpnetwork.IoTNetwork.repository.base.b bVarH = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(childDeviceIdMD5, PowerStripRepository.class);
        kotlin.jvm.internal.j.g(bVarH, "createThing(childDeviceI…ipRepository::class.java)");
        ((PowerStripRepository) bVarH).updateDeviceCommonDeviceSubscribe(z11).C();
    }

    public final LiveData<List<BaseALIoTDevice>> S0() {
        return this.childDeviceListLiveData;
    }

    public final MutableLiveData<BaseALIoTDevice> T0() {
        return this.currentChildDevice;
    }

    public final MutableLiveData<ThingUsage> V0() {
        return this.deviceUsageLiveData;
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel
    public ThingBaseRepository X() {
        return W0();
    }

    public final MutableLiveData<Boolean> X0() {
        return this.showLocation;
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel
    public LiveData<String> Y() {
        if (this.startPosition != -1) {
            LiveData<String> map = Transformations.map(this.childDeviceListLiveData, new Function() { // from class: com.tplink.iot.devices.powerstrip.viewmodel.g
                @Override // androidx.arch.core.util.Function
                public final Object apply(Object obj) {
                    return PowerStripDetailViewModel.O0(this.f40822a, (List) obj);
                }
            });
            kotlin.jvm.internal.j.g(map, "map(childDeviceListLiveD…   nickname\n            }");
            return map;
        }
        LiveData<String> map2 = Transformations.map(this.currentChildDevice, new Function() { // from class: com.tplink.iot.devices.powerstrip.viewmodel.h
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return PowerStripDetailViewModel.P0(this.f40823a, (BaseALIoTDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map2, "{\n            Transforma…)\n            }\n        }");
        return map2;
    }

    /* JADX INFO: renamed from: Y0, reason: from getter */
    public final int getStartPosition() {
        return this.startPosition;
    }

    public final MutableLiveData<DetailBgOnStatus> Z0() {
        return this.isBulbTurnOn;
    }

    public final MutableLiveData<DetailBgOnStatus> a1() {
        return this.isPlugTurnOn;
    }

    public final void b1(int i11) {
        this.startPosition = i11;
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel
    public LiveData<Boolean> d0() {
        LiveData<Boolean> map = Transformations.map(this.currentChildDevice, new Function() { // from class: com.tplink.iot.devices.powerstrip.viewmodel.e
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return PowerStripDetailViewModel.L0((BaseALIoTDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map, "map(currentChildDevice) ….isCommonDevice ?: true }");
        return map;
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel
    public LiveData<Boolean> h0() {
        LiveData<Boolean> map = Transformations.map(Z(), new Function() { // from class: com.tplink.iot.devices.powerstrip.viewmodel.d
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return PowerStripDetailViewModel.M0(this.f40820a, (String) obj);
            }
        });
        kotlin.jvm.internal.j.g(map, "map(roomLocation) {\n    …e\n            }\n        }");
        return map;
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel
    public LiveData<Boolean> q0() {
        LiveData<Boolean> map = Transformations.map(this.childDeviceListLiveData, new Function() { // from class: com.tplink.iot.devices.powerstrip.viewmodel.c
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return PowerStripDetailViewModel.N0((List) obj);
            }
        });
        kotlin.jvm.internal.j.g(map, "map(childDeviceListLiveD…CLOUD) ?: false\n        }");
        return map;
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel
    public void u0() {
        U0();
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel
    public void x0() {
        MediatorLiveData<Boolean> mediatorLiveDataV = V();
        LiveData firmwareLatestInfoData = W0().getFirmwareLatestInfoData();
        final yf0.l<ThingFirmware, pf0.j> lVar = new yf0.l<ThingFirmware, pf0.j>() { // from class: com.tplink.iot.devices.powerstrip.viewmodel.PowerStripDetailViewModel$setupSettingRedPointEvent$1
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
        mediatorLiveDataV.addSource(firmwareLatestInfoData, new Observer() { // from class: com.tplink.iot.devices.powerstrip.viewmodel.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PowerStripDetailViewModel.c1(lVar, obj);
            }
        });
    }
}
