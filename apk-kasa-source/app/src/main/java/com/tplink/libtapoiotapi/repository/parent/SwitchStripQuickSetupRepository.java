package com.tplink.libtapoiotapi.repository.parent;

import androidx.annotation.NonNull;
import androidx.lifecycle.MutableLiveData;
import com.tplink.cloud.define.CloudException;
import com.tplink.libiotcloud.exception.IoTException;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.result.SwitchChildDeviceListBean;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.result.WiFiSwitchDeviceRunningInfoResult;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.params.RulePageParams;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class SwitchStripQuickSetupRepository extends AbstractThingRepository {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, IoTWiFiSwitchDevice> f67579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MutableLiveData<List<IoTWiFiSwitchDevice>> f67580b;

    class a implements df0.g<Throwable> {
        a() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            qb0.a.q("PowerStrip", "ioTPowerStripDevices Error");
        }
    }

    class b implements df0.g<List<IoTWiFiSwitchDevice>> {
        b() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(List<IoTWiFiSwitchDevice> list) throws Exception {
            for (IoTWiFiSwitchDevice ioTWiFiSwitchDevice : list) {
                SwitchStripQuickSetupRepository.this.f67579a.put(ac0.a.h(ioTWiFiSwitchDevice.getDeviceId()), ioTWiFiSwitchDevice);
            }
            SwitchStripQuickSetupRepository.this.H1();
        }
    }

    public SwitchStripQuickSetupRepository(ThingContext thingContext) {
        super(thingContext, IoTWiFiSwitchDevice.class, WiFiSwitchDeviceRunningInfoResult.class);
        this.f67579a = new ConcurrentHashMap();
        this.f67580b = new MutableLiveData<>();
        ALIoTDevice ioTDevice = thingContext.getIoTDevice();
        if (ioTDevice == null || !(ioTDevice.getLocalIoTDevice() instanceof IoTWiFiSwitchDevice)) {
            this.mDeviceInfoLiveData.postValue(new IoTWiFiSwitchDevice());
        } else {
            this.mDeviceInfoLiveData.postValue((IoTWiFiSwitchDevice) ioTDevice.getLocalIoTDevice());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List E1(List list, RulePageParams rulePageParams, SwitchChildDeviceListBean switchChildDeviceListBean) throws Exception {
        if (switchChildDeviceListBean == null) {
            throw new IoTException(-1, "ChildDeviceListBean is null");
        }
        int sum = switchChildDeviceListBean.getSum();
        if (sum == 0) {
            return switchChildDeviceListBean.getChildDeviceList() != null ? switchChildDeviceListBean.getChildDeviceList() : new ArrayList();
        }
        if (list.size() >= sum) {
            return list;
        }
        List<IoTWiFiSwitchDevice> childDeviceList = switchChildDeviceListBean.getChildDeviceList();
        if (childDeviceList != null && !childDeviceList.isEmpty()) {
            list.addAll(switchChildDeviceListBean.getChildDeviceList());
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
    public static /* synthetic */ int G1(IoTWiFiSwitchDevice ioTWiFiSwitchDevice, IoTWiFiSwitchDevice ioTWiFiSwitchDevice2) {
        return ioTWiFiSwitchDevice.getDeviceId().compareTo(ioTWiFiSwitchDevice2.getDeviceId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H1() {
        this.f67580b.postValue(new ArrayList(this.f67579a.values()));
    }

    public List<IoTWiFiSwitchDevice> B1() {
        return new ArrayList(this.f67579a.values());
    }

    public ze0.q<List<IoTWiFiSwitchDevice>> C1() {
        final RulePageParams rulePageParams = new RulePageParams(0);
        final ArrayList arrayList = new ArrayList();
        return postRequest("get_child_device_list", rulePageParams, SwitchChildDeviceListBean.class).i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.v8
            @Override // df0.l
            public final Object apply(Object obj) {
                return SwitchStripQuickSetupRepository.E1(arrayList, rulePageParams, (SwitchChildDeviceListBean) obj);
            }
        }).B0(new df0.n() { // from class: com.tplink.libtapoiotapi.repository.parent.w8
            @Override // df0.n
            public final boolean test(Object obj) {
                return SwitchStripQuickSetupRepository.F1((Throwable) obj);
            }
        }).R0(jf0.a.c()).G(new b()).E(new a());
    }

    @NonNull
    public List<IoTWiFiSwitchDevice> D1() {
        ArrayList arrayList = new ArrayList(this.f67579a.values());
        Collections.sort(arrayList, new Comparator() { // from class: com.tplink.libtapoiotapi.repository.parent.u8
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return SwitchStripQuickSetupRepository.G1((IoTWiFiSwitchDevice) obj, (IoTWiFiSwitchDevice) obj2);
            }
        });
        return arrayList;
    }
}
