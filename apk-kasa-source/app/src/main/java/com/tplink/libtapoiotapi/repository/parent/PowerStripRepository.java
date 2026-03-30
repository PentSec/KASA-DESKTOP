package com.tplink.libtapoiotapi.repository.parent;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import androidx.arch.core.util.Function;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import com.tplink.cloud.define.CloudException;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libiotcloud.exception.IoTException;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.bean.common.result.DeviceRunningInfoResult;
import com.tplink.libtapoiotnetwork.bean.powerstrip.IoTPowerStripDevice;
import com.tplink.libtapoiotnetwork.bean.powerstrip.params.PowerStripDeviceInfoParams;
import com.tplink.libtapoiotnetwork.bean.powerstrip.result.PowerStripChildDeviceListBean;
import com.tplink.libtapoiotnetwork.bean.powerstrip.result.PowerStripDeviceRunningInfoResult;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumOverheatStatus;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.params.RulePageParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.hub.result.ChildComponentBean;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class PowerStripRepository extends AbstractThingRepository {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<BaseALIoTDevice> f67555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MediatorLiveData<List<BaseALIoTDevice>> f67556b;

    class a implements Function<LocalIoTBaseDevice, IoTPowerStripDevice> {
        a() {
        }

        @Override // androidx.arch.core.util.Function
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public IoTPowerStripDevice apply(LocalIoTBaseDevice localIoTBaseDevice) {
            if (localIoTBaseDevice instanceof IoTPowerStripDevice) {
                return (IoTPowerStripDevice) localIoTBaseDevice;
            }
            return null;
        }
    }

    public PowerStripRepository(ThingContext thingContext) {
        super(thingContext, IoTPowerStripDevice.class, PowerStripDeviceRunningInfoResult.class);
        this.f67555a = new ArrayList();
        MediatorLiveData<List<BaseALIoTDevice>> mediatorLiveData = new MediatorLiveData<>();
        this.f67556b = mediatorLiveData;
        ALIoTDevice ioTDevice = thingContext.getIoTDevice();
        if (ioTDevice == null || !(ioTDevice.getLocalIoTDevice() instanceof IoTPowerStripDevice)) {
            this.mDeviceInfoLiveData.postValue(new IoTPowerStripDevice());
        } else {
            this.mDeviceInfoLiveData.postValue((IoTPowerStripDevice) ioTDevice.getLocalIoTDevice());
        }
        mediatorLiveData.addSource(this.mClientManager.Q0(), new Observer() { // from class: com.tplink.libtapoiotapi.repository.parent.n8
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f67799a.E1((List) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<BaseALIoTDevice> D1(List<IoTPowerStripDevice> list, List<ChildComponentBean> list2) {
        HashMap map = new HashMap();
        if (list == null || list.isEmpty()) {
            return new ArrayList();
        }
        for (IoTPowerStripDevice ioTPowerStripDevice : list) {
            ioTPowerStripDevice.setModel(((ThingContext) this.mThingContext).getIoTDevice().getDeviceModel());
            ioTPowerStripDevice.setRegion(((ThingContext) this.mThingContext).getIoTDevice().getDeviceRegion());
            map.put(ioTPowerStripDevice.getDeviceId(), new ALIoTDevice(ioTPowerStripDevice));
        }
        if (list2 != null) {
            for (ChildComponentBean childComponentBean : list2) {
                BaseALIoTDevice baseALIoTDevice = (BaseALIoTDevice) map.get(childComponentBean.getDeviceId());
                if ((baseALIoTDevice instanceof ALIoTDevice) && baseALIoTDevice.getLocalIoTDevice() != null) {
                    ((ALIoTDevice) baseALIoTDevice).getLocalIoTDevice().setComponents(childComponentBean.getComponentList());
                }
            }
        }
        return new ArrayList(map.values());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E1(List<BaseALIoTDevice> list) {
        String deviceId;
        boolean zIsTapoPowerStripParentDevice;
        this.f67555a.clear();
        ALIoTDevice ioTDevice = ((ThingContext) this.mThingContext).getIoTDevice();
        if (ioTDevice != null) {
            zIsTapoPowerStripParentDevice = ioTDevice.isTapoPowerStripParentDevice();
            deviceId = ioTDevice.getDeviceId();
        } else {
            deviceId = null;
            zIsTapoPowerStripParentDevice = false;
        }
        if (!zIsTapoPowerStripParentDevice || TextUtils.isEmpty(deviceId)) {
            this.f67556b.postValue(new ArrayList());
            return;
        }
        for (BaseALIoTDevice baseALIoTDevice : list) {
            if ((baseALIoTDevice.getLocalIoTDevice() instanceof IoTPowerStripDevice) && TextUtils.equals(deviceId, baseALIoTDevice.getOriginalDeviceId())) {
                this.f67555a.add(baseALIoTDevice);
            }
        }
        Collections.sort(this.f67555a, new Comparator() { // from class: com.tplink.libtapoiotapi.repository.parent.o8
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return PowerStripRepository.J1((BaseALIoTDevice) obj, (BaseALIoTDevice) obj2);
            }
        });
        this.f67556b.postValue(this.f67555a);
    }

    private ze0.q<List<IoTPowerStripDevice>> F1() {
        final RulePageParams rulePageParams = new RulePageParams(0);
        final ArrayList arrayList = new ArrayList();
        return postRequest("get_child_device_list", rulePageParams, PowerStripChildDeviceListBean.class).i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.p8
            @Override // df0.l
            public final Object apply(Object obj) {
                return PowerStripRepository.K1(arrayList, rulePageParams, (PowerStripChildDeviceListBean) obj);
            }
        }).B0(new df0.n() { // from class: com.tplink.libtapoiotapi.repository.parent.q8
            @Override // df0.n
            public final boolean test(Object obj) {
                return PowerStripRepository.L1((Throwable) obj);
            }
        });
    }

    private boolean I1() {
        return ((ThingContext) this.mThingContext).getIoTDevice() != null && ((ThingContext) this.mThingContext).getIoTDevice().isUserRoleTypeDevice() && ((ThingContext) this.mThingContext).getIoTDevice().isTapoPowerStripParentDevice();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int J1(BaseALIoTDevice baseALIoTDevice, BaseALIoTDevice baseALIoTDevice2) {
        if (baseALIoTDevice == null) {
            return baseALIoTDevice2 == null ? 0 : 1;
        }
        if (baseALIoTDevice2 == null) {
            return -1;
        }
        return (baseALIoTDevice.getLocalIoTDevice() instanceof IoTPowerStripDevice ? ((IoTPowerStripDevice) baseALIoTDevice.getLocalIoTDevice()).getPosition().intValue() : -1) - (baseALIoTDevice2.getLocalIoTDevice() instanceof IoTPowerStripDevice ? ((IoTPowerStripDevice) baseALIoTDevice2.getLocalIoTDevice()).getPosition().intValue() : -1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List K1(List list, RulePageParams rulePageParams, PowerStripChildDeviceListBean powerStripChildDeviceListBean) throws Exception {
        if (powerStripChildDeviceListBean == null) {
            throw new IoTException(-1, "ChildDeviceListBean is null");
        }
        int sum = powerStripChildDeviceListBean.getSum();
        if (sum == 0) {
            return powerStripChildDeviceListBean.getChildDeviceList() != null ? powerStripChildDeviceListBean.getChildDeviceList() : new ArrayList();
        }
        if (list.size() >= sum) {
            return list;
        }
        List<IoTPowerStripDevice> childDeviceList = powerStripChildDeviceListBean.getChildDeviceList();
        if (childDeviceList != null && !childDeviceList.isEmpty()) {
            list.addAll(powerStripChildDeviceListBean.getChildDeviceList());
        }
        if (list.size() >= sum) {
            return list;
        }
        rulePageParams.setStartIndex(list.size());
        throw new CloudException(-2, "retry_get_data");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean L1(Throwable th2) throws Exception {
        if (!(th2 instanceof CloudException)) {
            return false;
        }
        CloudException cloudException = (CloudException) th2;
        return cloudException.getErrCode() == -2 && "retry_get_data".equals(cloudException.getMsg());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M1(List list) throws Exception {
        this.mClientManager.V3(((ThingContext) this.mThingContext).getDeviceIdMD5(), list, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N1(Throwable th2) throws Exception {
        this.mClientManager.V3(((ThingContext) this.mThingContext).getDeviceIdMD5(), null, false);
    }

    public MediatorLiveData<List<BaseALIoTDevice>> G1() {
        return this.f67556b;
    }

    public LiveData<IoTPowerStripDevice> H1() {
        return Transformations.map(super.getDeviceInfoLiveData(), new a());
    }

    public void O1() {
        IoTPowerStripDevice ioTPowerStripDevice = (IoTPowerStripDevice) ((ThingContext) this.mThingContext).getIoTDevice().getLocalIoTDevice();
        if (ioTPowerStripDevice == null) {
            return;
        }
        ioTPowerStripDevice.setOverheatStatus(EnumOverheatStatus.NORMAL.getValue());
        this.mDeviceInfoLiveData.postValue(ioTPowerStripDevice);
    }

    public ze0.a P1(int i11) {
        return setDeviceShadow(new PowerStripDeviceInfoParams(Integer.valueOf(i11)));
    }

    public ze0.a Q1(DefaultStatesBean defaultStatesBean) {
        return setDeviceInfo(new PowerStripDeviceInfoParams(defaultStatesBean));
    }

    public ze0.a R1(boolean z11) {
        return setDeviceShadow(new PowerStripDeviceInfoParams(Boolean.valueOf(z11)));
    }

    @Override // com.tplink.libtapoiotapi.repository.parent.AbstractThingRepository
    protected <T extends LocalIoTBaseDevice> ze0.q<T> getDeviceInfo(Class<T> cls) {
        return I1() ? ze0.q.L(new Throwable("User role type power strip parent device. Skip getDeviceInfo")) : super.getDeviceInfo(cls);
    }

    @Override // com.tplink.libtapoiotapi.repository.parent.AbstractThingRepository
    protected <T extends DeviceRunningInfoResult> ze0.q<T> getDeviceRunningInfo(Class<T> cls, boolean z11, boolean z12) {
        return I1() ? ze0.q.L(new Throwable("User role type power strip parent device. Skip getDeviceRunningInfo")) : super.getDeviceRunningInfo(cls, z11, z12);
    }

    @Override // com.tplink.libtapoiotapi.repository.parent.AbstractThingRepository, com.tplink.libtapoiotapi.repository.base.ThingBaseRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.IoTBaseRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.b
    protected void onCleared() {
        getIoTClient().l();
        super.onCleared();
    }

    @Override // com.tplink.libtapoiotapi.repository.parent.AbstractThingRepository
    public ze0.q<Boolean> refreshComponentInfoAndDeviceInfo() {
        return I1() ? ze0.q.h0(Boolean.FALSE) : super.refreshComponentInfoAndDeviceInfo();
    }

    @Override // com.tplink.libtapoiotapi.repository.parent.AbstractThingRepository
    @SuppressLint({"CheckResult"})
    protected void syncChildDeviceInfoAndComponentListByLocal() {
        if (((ThingContext) this.mThingContext).getIoTDevice() == null || !((ThingContext) this.mThingContext).getIoTDevice().isTapoPowerStripParentDevice() || !((ThingContext) this.mThingContext).getIoTDevice().isOnline() || ((ThingContext) this.mThingContext).getIoTDevice().getTDPDevice() == null) {
            return;
        }
        ze0.q.m1(F1().R0(jf0.a.c()), getAllChildComponentList().R0(jf0.a.c()), new df0.c() { // from class: com.tplink.libtapoiotapi.repository.parent.k8
            @Override // df0.c
            public final Object apply(Object obj, Object obj2) {
                return this.f67752a.D1((List) obj, (List) obj2);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.l8
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67767a.M1((List) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.m8
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67782a.N1((Throwable) obj);
            }
        }).L0();
    }

    @Override // com.tplink.libtapoiotapi.repository.parent.AbstractThingRepository
    public ze0.q<Boolean> syncComponentInfoAndDeviceInfo() {
        return I1() ? ze0.q.h0(Boolean.FALSE) : super.syncComponentInfoAndDeviceInfo();
    }
}
