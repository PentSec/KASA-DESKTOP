package com.tplink.libtapoiotapi.repository.parent;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import androidx.arch.core.util.Function;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import com.tplink.cloud.define.CloudException;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libiotcloud.exception.IoTException;
import com.tplink.libtapocameranetwork.util.JsonUtils;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.bean.common.result.DeviceRunningInfoResult;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.result.SwitchChildDeviceListBean;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.result.WiFiSwitchDeviceRunningInfoResult;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.params.RulePageParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.hub.result.ChildComponentBean;
import com.tplinkra.iot.device.AbstractDevice;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: SwitchStripRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b.\u0010/J.\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00022\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002H\u0002J\u0016\u0010\u000b\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002H\u0016J\b\u0010\f\u001a\u00020\nH\u0014J\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\rJ\u0012\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00020\u000fJ\b\u0010\u0012\u001a\u00020\u0011H\u0016J\u0010\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0013H\u0016J\u0010\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0013H\u0016J,\u0010\u001a\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0013\"\n\b\u0000\u0010\u0017*\u0004\u0018\u00010\u00162\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0018H\u0014J<\u0010\u001e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0013\"\n\b\u0000\u0010\u0017*\u0004\u0018\u00010\u001b2\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00182\u0006\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u0011H\u0014J\b\u0010\u001f\u001a\u00020\nH\u0015J\u0012\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0013R\u001d\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00070!8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R#\u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00020\u000f8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*¨\u00060"}, d2 = {"Lcom/tplink/libtapoiotapi/repository/parent/SwitchStripRepository;", "Lcom/tplink/libtapoiotapi/repository/parent/AbstractThingRepository;", "", "Lcom/tplink/libtapoiotnetwork/bean/wifiswitch/IoTWiFiSwitchDevice;", "childDeviceList", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/hub/result/ChildComponentBean;", "childComponentBeanList", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "I1", "allBaseALIoTDevices", "Lpf0/j;", "J1", "onCleared", "Landroidx/lifecycle/LiveData;", "P1", "Landroidx/lifecycle/MediatorLiveData;", "O1", "", "R1", "Lze0/q;", "syncComponentInfoAndDeviceInfo", "refreshComponentInfoAndDeviceInfo", "Lcom/tplink/libtapoiotnetwork/bean/common/LocalIoTBaseDevice;", ExifInterface.GPS_DIRECTION_TRUE, "Ljava/lang/Class;", "tClass", AbstractDevice.getDeviceInfo, "Lcom/tplink/libtapoiotnetwork/bean/common/result/DeviceRunningInfoResult;", "isGetRealTimeInfo", "isLoadSubDevice", "getDeviceRunningInfo", "syncChildDeviceInfoAndComponentListByLocal", "L1", "", "a", "Ljava/util/List;", "getMChildDeviceList", "()Ljava/util/List;", "mChildDeviceList", "b", "Landroidx/lifecycle/MediatorLiveData;", "getMChildDeviceListLiveData", "()Landroidx/lifecycle/MediatorLiveData;", "mChildDeviceListLiveData", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "thingContext", "<init>", "(Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "libtapoiotapi_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SwitchStripRepository extends AbstractThingRepository {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final List<BaseALIoTDevice> mChildDeviceList;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final MediatorLiveData<List<BaseALIoTDevice>> mChildDeviceListLiveData;

    /* JADX INFO: renamed from: com.tplink.libtapoiotapi.repository.parent.SwitchStripRepository$syncChildDeviceInfoAndComponentListByLocal$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SwitchStripRepository.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* synthetic */ class C09161 extends FunctionReferenceImpl implements yf0.p<List<? extends IoTWiFiSwitchDevice>, List<? extends ChildComponentBean>, List<? extends BaseALIoTDevice>> {
        C09161(Object obj) {
            super(2, obj, SwitchStripRepository.class, "combinePowerStripChildDeviceList", "combinePowerStripChildDeviceList(Ljava/util/List;Ljava/util/List;)Ljava/util/List;", 0);
        }

        @Override // yf0.p
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final List<BaseALIoTDevice> mo6invoke(List<? extends IoTWiFiSwitchDevice> list, List<? extends ChildComponentBean> list2) {
            return ((SwitchStripRepository) this.receiver).I1(list, list2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwitchStripRepository(ThingContext thingContext) {
        super(thingContext, IoTWiFiSwitchDevice.class, WiFiSwitchDeviceRunningInfoResult.class);
        kotlin.jvm.internal.j.h(thingContext, "thingContext");
        this.mChildDeviceList = new ArrayList();
        MediatorLiveData<List<BaseALIoTDevice>> mediatorLiveData = new MediatorLiveData<>();
        this.mChildDeviceListLiveData = mediatorLiveData;
        ALIoTDevice ioTDevice = thingContext.getIoTDevice();
        if (ioTDevice == null || !(ioTDevice.getLocalIoTDevice() instanceof IoTWiFiSwitchDevice)) {
            this.mDeviceInfoLiveData.postValue(new IoTWiFiSwitchDevice());
        } else {
            this.mDeviceInfoLiveData.postValue((IoTWiFiSwitchDevice) ioTDevice.getLocalIoTDevice());
        }
        MutableLiveData<List<BaseALIoTDevice>> mutableLiveDataQ0 = this.mClientManager.Q0();
        final yf0.l<List<? extends BaseALIoTDevice>, pf0.j> lVar = new yf0.l<List<? extends BaseALIoTDevice>, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.parent.SwitchStripRepository.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends BaseALIoTDevice> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<? extends BaseALIoTDevice> allBaseALIoTDevices) {
                kotlin.jvm.internal.j.h(allBaseALIoTDevices, "allBaseALIoTDevices");
                SwitchStripRepository.this.J1(allBaseALIoTDevices);
            }
        };
        mediatorLiveData.addSource(mutableLiveDataQ0, new Observer() { // from class: com.tplink.libtapoiotapi.repository.parent.a9
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SwitchStripRepository.E1(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<BaseALIoTDevice> I1(List<? extends IoTWiFiSwitchDevice> childDeviceList, List<? extends ChildComponentBean> childComponentBeanList) {
        HashMap map = new HashMap();
        if (childDeviceList == null || childDeviceList.isEmpty()) {
            return new ArrayList();
        }
        for (IoTWiFiSwitchDevice ioTWiFiSwitchDevice : childDeviceList) {
            ioTWiFiSwitchDevice.setModel(((ThingContext) this.mThingContext).getIoTDevice().getDeviceModel());
            ioTWiFiSwitchDevice.setRegion(((ThingContext) this.mThingContext).getIoTDevice().getDeviceRegion());
            String deviceId = ioTWiFiSwitchDevice.getDeviceId();
            kotlin.jvm.internal.j.g(deviceId, "powerStripDevice.deviceId");
            map.put(deviceId, new ALIoTDevice(ioTWiFiSwitchDevice));
        }
        if (childComponentBeanList != null) {
            for (ChildComponentBean childComponentBean : childComponentBeanList) {
                BaseALIoTDevice baseALIoTDevice = (BaseALIoTDevice) map.get(childComponentBean.getDeviceId());
                if (baseALIoTDevice instanceof ALIoTDevice) {
                    ALIoTDevice aLIoTDevice = (ALIoTDevice) baseALIoTDevice;
                    if (aLIoTDevice.getLocalIoTDevice() != null) {
                        LocalIoTBaseDevice localIoTDevice = aLIoTDevice.getLocalIoTDevice();
                        kotlin.jvm.internal.j.e(localIoTDevice);
                        localIoTDevice.setComponents(childComponentBean.getComponentList());
                    }
                }
            }
        }
        return new ArrayList(map.values());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int K1(BaseALIoTDevice baseALIoTDevice, BaseALIoTDevice baseALIoTDevice2) {
        String deviceId;
        if (baseALIoTDevice == null) {
            return baseALIoTDevice2 == null ? 0 : 1;
        }
        if (baseALIoTDevice2 == null) {
            return -1;
        }
        String deviceId2 = "";
        if (baseALIoTDevice.getLocalIoTDevice() instanceof IoTWiFiSwitchDevice) {
            Object localIoTDevice = baseALIoTDevice.getLocalIoTDevice();
            kotlin.jvm.internal.j.f(localIoTDevice, "null cannot be cast to non-null type com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice");
            deviceId = ((IoTWiFiSwitchDevice) localIoTDevice).getDeviceId();
        } else {
            deviceId = "";
        }
        if (baseALIoTDevice2.getLocalIoTDevice() instanceof IoTWiFiSwitchDevice) {
            Object localIoTDevice2 = baseALIoTDevice2.getLocalIoTDevice();
            kotlin.jvm.internal.j.f(localIoTDevice2, "null cannot be cast to non-null type com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice");
            deviceId2 = ((IoTWiFiSwitchDevice) localIoTDevice2).getDeviceId();
        }
        kotlin.jvm.internal.j.g(deviceId2, "deviceId2");
        return deviceId.compareTo(deviceId2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List M1(List subDeviceList, RulePageParams pageParams, SwitchChildDeviceListBean switchChildDeviceListBean) throws CloudException, IoTException {
        kotlin.jvm.internal.j.h(subDeviceList, "$subDeviceList");
        kotlin.jvm.internal.j.h(pageParams, "$pageParams");
        if (switchChildDeviceListBean == null) {
            throw new IoTException(-1, "ChildDeviceListBean is null");
        }
        int sum = switchChildDeviceListBean.getSum();
        if (sum == 0) {
            return switchChildDeviceListBean.getChildDeviceList() != null ? switchChildDeviceListBean.getChildDeviceList() : new ArrayList();
        }
        if (subDeviceList.size() >= sum) {
            return subDeviceList;
        }
        List<IoTWiFiSwitchDevice> childDeviceList = switchChildDeviceListBean.getChildDeviceList();
        if (childDeviceList != null && !childDeviceList.isEmpty()) {
            List<IoTWiFiSwitchDevice> childDeviceList2 = switchChildDeviceListBean.getChildDeviceList();
            kotlin.jvm.internal.j.g(childDeviceList2, "result.childDeviceList");
            subDeviceList.addAll(childDeviceList2);
        }
        if (subDeviceList.size() >= sum) {
            return subDeviceList;
        }
        pageParams.setStartIndex(subDeviceList.size());
        throw new CloudException(-2, "retry_get_data");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean N1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return ((Boolean) tmp0.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IoTWiFiSwitchDevice Q1(LocalIoTBaseDevice localIoTBaseDevice) {
        if (localIoTBaseDevice instanceof IoTWiFiSwitchDevice) {
            return (IoTWiFiSwitchDevice) localIoTBaseDevice;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List S1(yf0.p tmp0, Object obj, Object obj2) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (List) tmp0.mo6invoke(obj, obj2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public void J1(List<? extends BaseALIoTDevice> allBaseALIoTDevices) {
        String deviceId;
        boolean zIsTapoSwitchParentDevice;
        kotlin.jvm.internal.j.h(allBaseALIoTDevices, "allBaseALIoTDevices");
        this.mChildDeviceList.clear();
        ALIoTDevice ioTDevice = ((ThingContext) this.mThingContext).getIoTDevice();
        if (ioTDevice != null) {
            zIsTapoSwitchParentDevice = ioTDevice.isTapoSwitchParentDevice();
            deviceId = ioTDevice.getDeviceId();
        } else {
            deviceId = null;
            zIsTapoSwitchParentDevice = false;
        }
        if (!zIsTapoSwitchParentDevice || TextUtils.isEmpty(deviceId)) {
            this.mChildDeviceListLiveData.postValue(new ArrayList());
            return;
        }
        for (BaseALIoTDevice baseALIoTDevice : allBaseALIoTDevices) {
            if ((baseALIoTDevice.getLocalIoTDevice() instanceof IoTWiFiSwitchDevice) && TextUtils.equals(deviceId, baseALIoTDevice.getOriginalDeviceId())) {
                this.mChildDeviceList.add(baseALIoTDevice);
            }
        }
        kotlin.collections.v.w(this.mChildDeviceList, new Comparator() { // from class: com.tplink.libtapoiotapi.repository.parent.c9
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return SwitchStripRepository.K1((BaseALIoTDevice) obj, (BaseALIoTDevice) obj2);
            }
        });
        this.mChildDeviceListLiveData.postValue(this.mChildDeviceList);
    }

    public final ze0.q<List<IoTWiFiSwitchDevice>> L1() {
        final RulePageParams rulePageParams = new RulePageParams(0);
        final ArrayList arrayList = new ArrayList();
        ze0.q qVarI0 = postRequest("get_child_device_list", rulePageParams, SwitchChildDeviceListBean.class).i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.d9
            @Override // df0.l
            public final Object apply(Object obj) {
                return SwitchStripRepository.M1(arrayList, rulePageParams, (SwitchChildDeviceListBean) obj);
            }
        });
        final SwitchStripRepository$getChildDeviceList$2 switchStripRepository$getChildDeviceList$2 = new yf0.l<Throwable, Boolean>() { // from class: com.tplink.libtapoiotapi.repository.parent.SwitchStripRepository$getChildDeviceList$2
            @Override // yf0.l
            public final Boolean invoke(Throwable th2) {
                if (!(th2 instanceof CloudException)) {
                    return Boolean.FALSE;
                }
                CloudException cloudException = (CloudException) th2;
                return Boolean.valueOf(cloudException.getErrCode() == -2 && kotlin.jvm.internal.j.c("retry_get_data", cloudException.getMsg()));
            }
        };
        ze0.q<List<IoTWiFiSwitchDevice>> qVarB0 = qVarI0.B0(new df0.n() { // from class: com.tplink.libtapoiotapi.repository.parent.e9
            @Override // df0.n
            public final boolean test(Object obj) {
                return SwitchStripRepository.N1(switchStripRepository$getChildDeviceList$2, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarB0, "postRequest(IoTNetworkDe…  false\n                }");
        return qVarB0;
    }

    public final MediatorLiveData<List<BaseALIoTDevice>> O1() {
        return this.mChildDeviceListLiveData;
    }

    public final LiveData<IoTWiFiSwitchDevice> P1() {
        LiveData<IoTWiFiSwitchDevice> map = Transformations.map(super.getDeviceInfoLiveData(), new Function() { // from class: com.tplink.libtapoiotapi.repository.parent.b9
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return SwitchStripRepository.Q1((LocalIoTBaseDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map, "map<LocalIoTBaseDevice, …    } else null\n        }");
        return map;
    }

    public boolean R1() {
        return ((ThingContext) this.mThingContext).getIoTDevice() != null && ((ThingContext) this.mThingContext).getIoTDevice().isUserRoleTypeDevice() && ((ThingContext) this.mThingContext).getIoTDevice().isTapoSwitchParentDevice();
    }

    @Override // com.tplink.libtapoiotapi.repository.parent.AbstractThingRepository
    protected <T extends LocalIoTBaseDevice> ze0.q<T> getDeviceInfo(Class<T> tClass) {
        return R1() ? ze0.q.L(new Throwable("User role type switch strip parent device. Skip getDeviceInfo")) : super.getDeviceInfo(tClass);
    }

    @Override // com.tplink.libtapoiotapi.repository.parent.AbstractThingRepository
    protected <T extends DeviceRunningInfoResult> ze0.q<T> getDeviceRunningInfo(Class<T> tClass, boolean isGetRealTimeInfo, boolean isLoadSubDevice) {
        return R1() ? ze0.q.L(new Throwable("User role type switch strip parent device. Skip getDeviceRunningInfo")) : super.getDeviceRunningInfo(tClass, isGetRealTimeInfo, isLoadSubDevice);
    }

    @Override // com.tplink.libtapoiotapi.repository.parent.AbstractThingRepository, com.tplink.libtapoiotapi.repository.base.ThingBaseRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.IoTBaseRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.b
    protected void onCleared() {
        getIoTClient().l();
        super.onCleared();
    }

    @Override // com.tplink.libtapoiotapi.repository.parent.AbstractThingRepository
    public ze0.q<Boolean> refreshComponentInfoAndDeviceInfo() {
        return R1() ? ze0.q.h0(Boolean.FALSE) : super.refreshComponentInfoAndDeviceInfo();
    }

    @Override // com.tplink.libtapoiotapi.repository.parent.AbstractThingRepository
    @SuppressLint({"CheckResult"})
    protected void syncChildDeviceInfoAndComponentListByLocal() {
        if (((ThingContext) this.mThingContext).getIoTDevice() == null || !((ThingContext) this.mThingContext).getIoTDevice().isTapoSwitchParentDevice() || !((ThingContext) this.mThingContext).getIoTDevice().isOnline() || ((ThingContext) this.mThingContext).getIoTDevice().getTDPDevice() == null) {
            return;
        }
        ze0.q<List<IoTWiFiSwitchDevice>> qVarR0 = L1().R0(jf0.a.c());
        ze0.q<List<ChildComponentBean>> qVarR02 = getAllChildComponentList().R0(jf0.a.c());
        final C09161 c09161 = new C09161(this);
        ze0.q qVarM1 = ze0.q.m1(qVarR0, qVarR02, new df0.c() { // from class: com.tplink.libtapoiotapi.repository.parent.x8
            @Override // df0.c
            public final Object apply(Object obj, Object obj2) {
                return SwitchStripRepository.S1(c09161, obj, obj2);
            }
        });
        final yf0.l<List<? extends BaseALIoTDevice>, pf0.j> lVar = new yf0.l<List<? extends BaseALIoTDevice>, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.parent.SwitchStripRepository.syncChildDeviceInfoAndComponentListByLocal.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends BaseALIoTDevice> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<? extends BaseALIoTDevice> list) {
                qb0.a.d("SwitchStripRepository", JsonUtils.h(list));
                ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) SwitchStripRepository.this).mClientManager.V3(((ThingContext) ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) SwitchStripRepository.this).mThingContext).getDeviceIdMD5(), list, true);
            }
        };
        ze0.q qVarG = qVarM1.G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.y8
            @Override // df0.g
            public final void accept(Object obj) {
                SwitchStripRepository.T1(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapoiotapi.repository.parent.SwitchStripRepository.syncChildDeviceInfoAndComponentListByLocal.3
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
                ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) SwitchStripRepository.this).mClientManager.V3(((ThingContext) ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) SwitchStripRepository.this).mThingContext).getDeviceIdMD5(), null, false);
            }
        };
        qVarG.E(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.z8
            @Override // df0.g
            public final void accept(Object obj) {
                SwitchStripRepository.U1(lVar2, obj);
            }
        }).L0();
    }

    @Override // com.tplink.libtapoiotapi.repository.parent.AbstractThingRepository
    public ze0.q<Boolean> syncComponentInfoAndDeviceInfo() {
        return R1() ? ze0.q.h0(Boolean.FALSE) : super.syncComponentInfoAndDeviceInfo();
    }
}
