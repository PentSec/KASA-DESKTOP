package com.tplink.iot.devices.switchstrip.viewmodel;

import android.app.Application;
import androidx.arch.core.util.Function;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import com.google.android.material.timepicker.TimeModel;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.cloud.bean.thing.common.ThingUsage;
import com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libiotcloud.bean.DeviceManagerInfoBean;
import com.tplink.libiotcloud.bean.TCDeviceUserInfoBean;
import com.tplink.libtapoiotapi.repository.base.ThingBaseRepository;
import com.tplink.libtapoiotapi.repository.parent.SwitchStripRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import java.util.Formatter;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.PropertyReference1Impl;
import lr.DetailBgOnStatus;

/* JADX INFO: compiled from: SwitchStripDetailViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u00107\u001a\u000206\u0012\u0006\u00109\u001a\u000208¢\u0006\u0004\b:\u0010;J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0002H\u0016R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\u000bR\"\u0010\u0015\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR#\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d0\u001c8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001f\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u00068\u0006¢\u0006\f\n\u0004\b$\u0010\t\u001a\u0004\b%\u0010\u000bR\u001d\u0010*\u001a\b\u0012\u0004\u0012\u00020'0\u00068\u0006¢\u0006\f\n\u0004\b(\u0010\t\u001a\u0004\b)\u0010\u000bR\u0014\u0010-\u001a\u00020+8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010,R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020.0\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u0010\"R\u001a\u00102\u001a\b\u0012\u0004\u0012\u0002010\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\"R\u001a\u00103\u001a\b\u0012\u0004\u0012\u0002010\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\"R\u001a\u00105\u001a\b\u0012\u0004\u0012\u00020.0\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u0010\"¨\u0006<"}, d2 = {"Lcom/tplink/iot/devices/switchstrip/viewmodel/SwitchStripDetailViewModel;", "Lcom/tplink/iot/devicecommon/viewmodel/IoTDetailBaseViewModel;", "Lpf0/j;", "R0", "u0", "x0", "Landroidx/lifecycle/MutableLiveData;", "Llr/a;", "P", "Landroidx/lifecycle/MutableLiveData;", "isFan", "()Landroidx/lifecycle/MutableLiveData;", "Q", "isDimmer", "", ExifInterface.LONGITUDE_WEST, "I", "T0", "()I", "setStartPosition", "(I)V", "startPosition", "Lcom/tplink/libtapoiotapi/repository/parent/SwitchStripRepository;", "X", "Lbg0/d;", "S0", "()Lcom/tplink/libtapoiotapi/repository/parent/SwitchStripRepository;", "mParentSwitchStripRepository", "Landroidx/lifecycle/LiveData;", "", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "Y", "Landroidx/lifecycle/LiveData;", "P0", "()Landroidx/lifecycle/LiveData;", "childDeviceListLiveData", "Z", "Q0", "currentChildDevice", "Lcom/tplink/iot/cloud/bean/thing/common/ThingUsage;", "p0", "getDeviceUsageLiveData", "deviceUsageLiveData", "Lcom/tplink/libtapoiotapi/repository/base/ThingBaseRepository;", "()Lcom/tplink/libtapoiotapi/repository/base/ThingBaseRepository;", "mThingBaseRepository", "", "d0", "isCommonDevice", "", "deviceShareCountStr", "nickname", "q0", "isSupportIoTCloudComponent", "Landroid/app/Application;", "application", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "iotDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SwitchStripDetailViewModel extends IoTDetailBaseViewModel {

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    static final /* synthetic */ fg0.j<Object>[] f41244b1 = {kotlin.jvm.internal.m.h(new PropertyReference1Impl(SwitchStripDetailViewModel.class, "mParentSwitchStripRepository", "getMParentSwitchStripRepository()Lcom/tplink/libtapoiotapi/repository/parent/SwitchStripRepository;", 0))};

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private final MutableLiveData<DetailBgOnStatus> isFan;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private final MutableLiveData<DetailBgOnStatus> isDimmer;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private int startPosition;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private final bg0.d mParentSwitchStripRepository;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private final LiveData<List<BaseALIoTDevice>> childDeviceListLiveData;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private final MutableLiveData<BaseALIoTDevice> currentChildDevice;

    /* JADX INFO: renamed from: p0, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<ThingUsage> deviceUsageLiveData;

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devices/switchstrip/viewmodel/SwitchStripDetailViewModel$a", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "a", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements bg0.d<Object, SwitchStripRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final SwitchStripRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v1, types: [com.tplink.libtapoiotapi.repository.parent.SwitchStripRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.b, java.lang.Object] */
        public a(ThingContext thingContext) {
            ?? C = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(thingContext, SwitchStripRepository.class);
            kotlin.jvm.internal.j.g(C, "create(this@deviceRepository, REPO::class.java)");
            this.mRepoValue = C;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SwitchStripRepository getValue(Object thisRef, fg0.j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwitchStripDetailViewModel(Application application, ThingContext iotDeviceContext) {
        super(application, iotDeviceContext);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(iotDeviceContext, "iotDeviceContext");
        this.isFan = new MutableLiveData<>();
        this.isDimmer = new MutableLiveData<>();
        this.startPosition = -1;
        this.mParentSwitchStripRepository = new a(iotDeviceContext);
        this.childDeviceListLiveData = S0().O1();
        this.currentChildDevice = new MutableLiveData<>();
        this.deviceUsageLiveData = new MutableLiveData<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String J0(BaseALIoTDevice baseALIoTDevice) {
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
    public static final Boolean K0(BaseALIoTDevice baseALIoTDevice) {
        return Boolean.valueOf(baseALIoTDevice != null ? baseALIoTDevice.isCommonDevice() : true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean L0(List list) {
        BaseALIoTDevice baseALIoTDevice = list != null ? (BaseALIoTDevice) CollectionsKt___CollectionsKt.N(list) : null;
        ALIoTDevice aLIoTDevice = baseALIoTDevice instanceof ALIoTDevice ? (ALIoTDevice) baseALIoTDevice : null;
        return Boolean.valueOf(aLIoTDevice != null ? aLIoTDevice.isSupportIoTComponent(EnumIoTComponent.IOT_CLOUD) : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String M0(SwitchStripDetailViewModel this$0, List list) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        List list2 = list;
        if (!(list2 == null || list2.isEmpty())) {
            int size = list.size();
            int i11 = 0;
            while (i11 < size) {
                if (i11 == this$0.startPosition) {
                    String strF = com.tplink.iot.Utils.iot.q.f(this$0.getApplication(), (BaseALIoTDevice) list.get(this$0.startPosition));
                    kotlin.jvm.internal.j.g(strF, "getDeviceName(getApplica…ldDevices[startPosition])");
                    return strF;
                }
                i11++;
            }
        }
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String N0(SwitchStripDetailViewModel this$0, BaseALIoTDevice baseALIoTDevice) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        return com.tplink.iot.Utils.iot.q.f(this$0.getApplication(), baseALIoTDevice);
    }

    private final void R0() {
        if (!getIsUserRoleTypeDevice()) {
            S0().getDeviceRunningInfoMultiplexing().L0();
            return;
        }
        BaseALIoTDevice value = this.currentChildDevice.getValue();
        String deviceIdMD5 = value != null ? value.getDeviceIdMD5() : null;
        if (deviceIdMD5 != null) {
            ((SwitchStripRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, SwitchStripRepository.class)).getDeviceRunningInfo().L0();
        }
    }

    private final SwitchStripRepository S0() {
        return (SwitchStripRepository) this.mParentSwitchStripRepository.getValue(this, f41244b1[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final LiveData<List<BaseALIoTDevice>> P0() {
        return this.childDeviceListLiveData;
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel
    public LiveData<String> Q() {
        LiveData<String> map = Transformations.map(this.currentChildDevice, new Function() { // from class: com.tplink.iot.devices.switchstrip.viewmodel.a
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return SwitchStripDetailViewModel.J0((BaseALIoTDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map, "map(currentChildDevice) …   personNumStr\n        }");
        return map;
    }

    public final MutableLiveData<BaseALIoTDevice> Q0() {
        return this.currentChildDevice;
    }

    /* JADX INFO: renamed from: T0, reason: from getter */
    public final int getStartPosition() {
        return this.startPosition;
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel
    public ThingBaseRepository X() {
        return S0();
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel
    public LiveData<String> Y() {
        if (this.startPosition != -1) {
            LiveData<String> map = Transformations.map(this.childDeviceListLiveData, new Function() { // from class: com.tplink.iot.devices.switchstrip.viewmodel.e
                @Override // androidx.arch.core.util.Function
                public final Object apply(Object obj) {
                    return SwitchStripDetailViewModel.M0(this.f41264a, (List) obj);
                }
            });
            kotlin.jvm.internal.j.g(map, "map(childDeviceListLiveD…   nickname\n            }");
            return map;
        }
        LiveData<String> map2 = Transformations.map(this.currentChildDevice, new Function() { // from class: com.tplink.iot.devices.switchstrip.viewmodel.f
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return SwitchStripDetailViewModel.N0(this.f41265a, (BaseALIoTDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map2, "{\n            Transforma…)\n            }\n        }");
        return map2;
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel
    public LiveData<Boolean> d0() {
        LiveData<Boolean> map = Transformations.map(this.currentChildDevice, new Function() { // from class: com.tplink.iot.devices.switchstrip.viewmodel.c
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return SwitchStripDetailViewModel.K0((BaseALIoTDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map, "map(currentChildDevice) ….isCommonDevice ?: true }");
        return map;
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel
    public LiveData<Boolean> q0() {
        LiveData<Boolean> map = Transformations.map(this.childDeviceListLiveData, new Function() { // from class: com.tplink.iot.devices.switchstrip.viewmodel.b
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return SwitchStripDetailViewModel.L0((List) obj);
            }
        });
        kotlin.jvm.internal.j.g(map, "map(childDeviceListLiveD…CLOUD) ?: false\n        }");
        return map;
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel
    public void u0() {
        R0();
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel
    public void x0() {
        MediatorLiveData<Boolean> mediatorLiveDataV = V();
        LiveData firmwareLatestInfoData = S0().getFirmwareLatestInfoData();
        final yf0.l<ThingFirmware, pf0.j> lVar = new yf0.l<ThingFirmware, pf0.j>() { // from class: com.tplink.iot.devices.switchstrip.viewmodel.SwitchStripDetailViewModel$setupSettingRedPointEvent$1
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
        mediatorLiveDataV.addSource(firmwareLatestInfoData, new Observer() { // from class: com.tplink.iot.devices.switchstrip.viewmodel.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SwitchStripDetailViewModel.U0(lVar, obj);
            }
        });
    }
}
