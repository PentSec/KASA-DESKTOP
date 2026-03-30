package com.tplink.libtapoiotapi.repository.parent;

import androidx.annotation.NonNull;
import androidx.lifecycle.MutableLiveData;
import com.tplink.cloud.define.CloudException;
import com.tplink.libbasenetwork.bean.sub.common.ChildRequestData;
import com.tplink.libbasenetwork.bean.sub.common.ChildResponseData;
import com.tplink.libbasenetwork.bean.sub.common.ControlChildListParams;
import com.tplink.libbasenetwork.bean.sub.common.IoTSubRequest;
import com.tplink.libbasenetwork.bean.sub.common.IoTSubResponse;
import com.tplink.libiotcloud.exception.IoTException;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.powerstrip.IoTPowerStripDevice;
import com.tplink.libtapoiotnetwork.bean.powerstrip.result.PowerStripChildDeviceListBean;
import com.tplink.libtapoiotnetwork.bean.powerstrip.result.PowerStripDeviceRunningInfoResult;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.params.RulePageParams;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class PowerStripQuickSetupRepository extends AbstractThingRepository {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, IoTPowerStripDevice> f67551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MutableLiveData<List<IoTPowerStripDevice>> f67552b;

    class a implements df0.g<Throwable> {
        a() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            qb0.a.q("PowerStrip", "ioTPowerStripDevices Error");
        }
    }

    class b implements df0.g<List<IoTPowerStripDevice>> {
        b() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(List<IoTPowerStripDevice> list) throws Exception {
            for (IoTPowerStripDevice ioTPowerStripDevice : list) {
                PowerStripQuickSetupRepository.this.f67551a.put(ac0.a.h(ioTPowerStripDevice.getDeviceId()), ioTPowerStripDevice);
            }
            PowerStripQuickSetupRepository.this.H1();
        }
    }

    public PowerStripQuickSetupRepository(ThingContext thingContext) {
        super(thingContext, IoTPowerStripDevice.class, PowerStripDeviceRunningInfoResult.class);
        this.f67551a = new ConcurrentHashMap();
        this.f67552b = new MutableLiveData<>();
        ALIoTDevice ioTDevice = thingContext.getIoTDevice();
        if (ioTDevice == null || !(ioTDevice.getLocalIoTDevice() instanceof IoTPowerStripDevice)) {
            this.mDeviceInfoLiveData.postValue(new IoTPowerStripDevice());
        } else {
            this.mDeviceInfoLiveData.postValue((IoTPowerStripDevice) ioTDevice.getLocalIoTDevice());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List E1(List list, RulePageParams rulePageParams, PowerStripChildDeviceListBean powerStripChildDeviceListBean) throws Exception {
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
    public static /* synthetic */ boolean F1(Throwable th2) throws Exception {
        if (!(th2 instanceof CloudException)) {
            return false;
        }
        CloudException cloudException = (CloudException) th2;
        return cloudException.getErrCode() == -2 && "retry_get_data".equals(cloudException.getMsg());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int G1(IoTPowerStripDevice ioTPowerStripDevice, IoTPowerStripDevice ioTPowerStripDevice2) {
        return ioTPowerStripDevice.getPosition().intValue() - ioTPowerStripDevice2.getPosition().intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H1() {
        this.f67552b.postValue(D1());
    }

    public <T, R> ze0.q<List<ChildResponseData<IoTSubResponse<R>>>> B1(String str, Class<R> cls, Map<String, T> map) {
        ControlChildListParams controlChildListParams = new ControlChildListParams(new ArrayList());
        for (String str2 : map.keySet()) {
            controlChildListParams.getRequests().add(new ChildRequestData<>(new IoTSubRequest(str, map.get(str2)), str2));
        }
        return postRequest("control_child_list", controlChildListParams, com.google.gson.h.class, null).k(q30.b.b(str, cls));
    }

    public ze0.q<List<IoTPowerStripDevice>> C1() {
        final RulePageParams rulePageParams = new RulePageParams(0);
        final ArrayList arrayList = new ArrayList();
        return postRequest("get_child_device_list", rulePageParams, PowerStripChildDeviceListBean.class).i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.i8
            @Override // df0.l
            public final Object apply(Object obj) {
                return PowerStripQuickSetupRepository.E1(arrayList, rulePageParams, (PowerStripChildDeviceListBean) obj);
            }
        }).B0(new df0.n() { // from class: com.tplink.libtapoiotapi.repository.parent.j8
            @Override // df0.n
            public final boolean test(Object obj) {
                return PowerStripQuickSetupRepository.F1((Throwable) obj);
            }
        }).R0(jf0.a.c()).G(new b()).E(new a());
    }

    @NonNull
    public List<IoTPowerStripDevice> D1() {
        ArrayList arrayList = new ArrayList(this.f67551a.values());
        Collections.sort(arrayList, new Comparator() { // from class: com.tplink.libtapoiotapi.repository.parent.h8
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return PowerStripQuickSetupRepository.G1((IoTPowerStripDevice) obj, (IoTPowerStripDevice) obj2);
            }
        });
        return arrayList;
    }
}
