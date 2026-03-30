package com.tplink.libcommonapi;

import android.text.TextUtils;
import com.tplink.iot.cloud.bean.share.params.DeviceUserRoleListParams;
import com.tplink.iot.cloud.bean.share.params.DeviceUserRoleParams;
import com.tplink.iot.cloud.repository.AbstractIoTCloudRepository;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbasenetwork.base.TPBaseDeviceContext;
import com.tplink.libcloud.repository.TCDeviceRepository;
import com.tplink.libiotcloud.repository.CloudVideoRepository;
import com.tplink.libiotcloud.repository.ThingCloudRepository;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.repository.DeviceShareRepository;
import com.tplink.libtpnetwork.IoTNetwork.repository.GroupRepository;
import com.tplink.libtpnetwork.robotnetwork.TPRobotDeviceContext;
import df0.g;
import df0.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import ze0.q;
import ze0.t;

/* JADX INFO: loaded from: classes6.dex */
public class HomeRepository extends AbstractIoTCloudRepository {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final TPIoTClientManager f65575j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final TCDeviceRepository f65576k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final ThingCloudRepository f65577l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final DeviceShareRepository f65578m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final GroupRepository f65579n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final CloudVideoRepository f65580o;

    class a implements l<String, t<?>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Map f65581a;

        a(Map map) {
            this.f65581a = map;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t<?> apply(String str) throws Exception {
            return HomeRepository.this.f65577l.H(str, (List) this.f65581a.get(str)).t0(Boolean.FALSE);
        }
    }

    class b implements df0.a {
        b() {
        }

        @Override // df0.a
        public void run() throws Exception {
            HomeRepository.this.f65575j.V2();
            HomeRepository.this.f65575j.b3();
        }
    }

    class c implements g<String> {
        c() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(String str) throws Exception {
            HomeRepository.this.f65575j.K2(ac0.a.h(str));
        }
    }

    class e implements df0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f65586a;

        e(List list) {
            this.f65586a = list;
        }

        @Override // df0.a
        public void run() throws Exception {
            HomeRepository.this.f65579n.C(this.f65586a);
        }
    }

    class f implements df0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f65588a;

        f(List list) {
            this.f65588a = list;
        }

        @Override // df0.a
        public void run() throws Exception {
            HomeRepository.this.v(this.f65588a);
            HomeRepository.this.f65579n.C(this.f65588a);
        }
    }

    public HomeRepository(zp.a aVar) {
        super(aVar);
        this.f65575j = (TPIoTClientManager) s7.b.a(aVar, TPIoTClientManager.class);
        this.f65576k = (TCDeviceRepository) s7.b.a(aVar, TCDeviceRepository.class);
        this.f65577l = (ThingCloudRepository) s7.b.a(aVar, ThingCloudRepository.class);
        this.f65578m = (DeviceShareRepository) s7.b.a(aVar, DeviceShareRepository.class);
        this.f65579n = (GroupRepository) s7.b.a(aVar, GroupRepository.class);
        this.f65580o = (CloudVideoRepository) s7.b.a(aVar, CloudVideoRepository.class);
    }

    private q<Boolean> k(List<String> list) {
        Map<String, List<String>> mapT = t(list);
        z(list);
        if (!mapT.isEmpty()) {
            q.a0(mapT.keySet()).P(new a(mapT)).L0();
        }
        o(list);
        return q.h0(Boolean.TRUE);
    }

    private q<Boolean> l(List<String> list) {
        z(list);
        o(list);
        return this.f65576k.T(list).t0(Boolean.FALSE);
    }

    private q<Boolean> m(List<String> list) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            BaseALIoTDevice baseALIoTDeviceS1 = this.f65575j.s1(it.next());
            if (baseALIoTDeviceS1 != null && baseALIoTDeviceS1.isTapoProtocolSwitch()) {
                hashSet.add(baseALIoTDeviceS1.getDeviceId());
                if (!TextUtils.isEmpty(baseALIoTDeviceS1.getOriginalDeviceId())) {
                    hashSet2.add(baseALIoTDeviceS1.getOriginalDeviceId());
                }
            }
        }
        for (BaseALIoTDevice baseALIoTDevice : this.f65575j.v1()) {
            if (baseALIoTDevice.isTapoProtocolSwitch() && !TextUtils.isEmpty(baseALIoTDevice.getOriginalDeviceId()) && hashSet2.contains(baseALIoTDevice.getOriginalDeviceId())) {
                hashSet.add(baseALIoTDevice.getDeviceId());
            }
        }
        qb0.a.q("deleteSwitch", "switchIdSet: " + xc0.b.k(hashSet));
        qb0.a.q("deleteSwitch", "originDeviceIdSet: " + xc0.b.k(hashSet2));
        return k(new ArrayList(hashSet));
    }

    private ze0.a n(List<DeviceUserRoleParams> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<DeviceUserRoleParams> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getThingName());
        }
        v(arrayList);
        return this.f65578m.k(list).G(jf0.a.c()).l(new e(arrayList));
    }

    private void o(List<String> list) {
        this.f65580o.e0(list).C();
    }

    private q<Boolean> r(String str) {
        TPBaseDeviceContext tPBaseDeviceContextK1 = this.f65575j.k1(ac0.a.h(str));
        String thingUrl = tPBaseDeviceContextK1 instanceof ThingContext ? ((ThingContext) tPBaseDeviceContextK1).getThingUrl() : tPBaseDeviceContextK1 instanceof TPRobotDeviceContext ? ((TPRobotDeviceContext) tPBaseDeviceContextK1).getThingUrl() : null;
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        z(arrayList);
        o(arrayList);
        return !TextUtils.isEmpty(thingUrl) ? this.f65577l.H(thingUrl, arrayList).t0(Boolean.FALSE) : q.h0(Boolean.TRUE);
    }

    private q<Boolean> s(String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        return l(arrayList);
    }

    private Map<String, List<String>> t(List<String> list) {
        HashMap map = new HashMap();
        for (String str : list) {
            TPBaseDeviceContext tPBaseDeviceContextK1 = this.f65575j.k1(ac0.a.h(str));
            if (tPBaseDeviceContextK1 == null || !(tPBaseDeviceContextK1.getIoTDevice() instanceof ALKasaDevice)) {
                String thingUrl = tPBaseDeviceContextK1 != null ? tPBaseDeviceContextK1.getThingUrl() : null;
                if (!TextUtils.isEmpty(thingUrl)) {
                    List list2 = (List) map.get(thingUrl);
                    if (list2 != null) {
                        list2.add(str);
                    } else {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(str);
                        map.put(thingUrl, arrayList);
                    }
                }
            }
        }
        return map;
    }

    private void w(List<String> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        List<BaseALIoTDevice> listV1 = this.f65575j.v1();
        ArrayList<String> arrayList = new ArrayList();
        for (BaseALIoTDevice baseALIoTDevice : listV1) {
            String strB = e20.a.b(baseALIoTDevice);
            if (strB != null && list.contains(strB)) {
                arrayList.add(baseALIoTDevice.getDeviceId());
            }
        }
        for (String str : arrayList) {
            this.f65575j.O2(ac0.a.h(str));
            this.f65575j.R2(str);
        }
        this.f65575j.b3();
    }

    private void x(List<String> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        List<BaseALIoTDevice> listV1 = this.f65575j.v1();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (BaseALIoTDevice baseALIoTDevice : listV1) {
            if (baseALIoTDevice.isTapoSubDevice() && list.contains(baseALIoTDevice.getParentDeviceIDMD5())) {
                arrayList.add(baseALIoTDevice.getDeviceIdMD5());
                arrayList2.add(baseALIoTDevice.getDeviceId());
            }
        }
        qb0.a.f("TPIoTClientManager", "removeOwnerAllChildDevicesOfHubsFromMemory SubDevices: \n" + xc0.b.k(arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.f65575j.O2((String) it.next());
        }
        this.f65577l.c1(arrayList2);
        this.f65575j.b3();
    }

    private void y(String str) {
        List<BaseALIoTDevice> listV1 = this.f65575j.v1();
        ArrayList arrayList = new ArrayList();
        for (BaseALIoTDevice baseALIoTDevice : listV1) {
            if (baseALIoTDevice.isTapoPowerStripChildDevice() || baseALIoTDevice.isTapoSwitchChildDevice()) {
                if (TextUtils.equals(baseALIoTDevice.getOriginalDeviceIdMD5(), str)) {
                    arrayList.add(baseALIoTDevice.getDeviceIdMD5());
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.f65575j.O2((String) it.next());
        }
        this.f65575j.b3();
    }

    private void z(List<String> list) {
        q.h0(list).V(new d()).G(new c()).B(new b()).L0();
    }

    public ze0.a A(String str, boolean z11) {
        return this.f65575j.n1(str).P(TPIoTClientManager.W0(str), z11);
    }

    public ze0.a f(List<String> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            BaseALIoTDevice baseALIoTDeviceS1 = this.f65575j.s1(it.next());
            if (baseALIoTDeviceS1 != null && !TextUtils.isEmpty(baseALIoTDeviceS1.getDeviceId())) {
                arrayList.add(baseALIoTDeviceS1.getDeviceId());
            }
        }
        return arrayList.isEmpty() ? ze0.a.e() : g(arrayList);
    }

    public ze0.a g(List<String> list) {
        DeviceUserRoleListParams deviceUserRoleListParams = new DeviceUserRoleListParams();
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            BaseALIoTDevice baseALIoTDeviceS1 = this.f65575j.s1(ac0.a.h(str));
            if (baseALIoTDeviceS1 != null && !TextUtils.isEmpty(baseALIoTDeviceS1.getDeviceId())) {
                arrayList.add(new DeviceUserRoleParams(str, baseALIoTDeviceS1.isTapoSubDevice()));
            }
        }
        deviceUserRoleListParams.setThings(arrayList);
        deviceUserRoleListParams.setUserAccount(this.f88749b.e().getEmail());
        qb0.a.f("delete", xc0.b.i(deviceUserRoleListParams));
        return this.f65578m.p(deviceUserRoleListParams).G(jf0.a.c()).l(new f(list));
    }

    public void p(List<BaseALIoTDevice> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        for (BaseALIoTDevice baseALIoTDevice : list) {
            if (baseALIoTDevice.isUserRoleTypeDevice()) {
                arrayList3.add(new DeviceUserRoleParams(baseALIoTDevice.getDeviceId(), baseALIoTDevice.isTapoSubDevice()));
            } else {
                if (!baseALIoTDevice.isSupportIoTCloud()) {
                    arrayList.add(baseALIoTDevice.getDeviceId());
                } else if (baseALIoTDevice.isTapoProtocolSwitch()) {
                    arrayList5.add(baseALIoTDevice.getDeviceIdMD5());
                } else {
                    arrayList2.add(baseALIoTDevice.getDeviceId());
                }
                if (baseALIoTDevice.isTapoProtocolHub()) {
                    arrayList4.add(baseALIoTDevice.getDeviceIdMD5());
                }
                if (e20.a.d(baseALIoTDevice)) {
                    String strB = e20.a.b(baseALIoTDevice);
                    if (!arrayList6.contains(strB)) {
                        arrayList6.add(strB);
                    }
                }
            }
        }
        if (!arrayList.isEmpty()) {
            l(arrayList).L0();
        }
        if (!arrayList2.isEmpty()) {
            k(arrayList2).L0();
        }
        if (!arrayList3.isEmpty()) {
            n(arrayList3).C();
        }
        if (!arrayList4.isEmpty()) {
            x(arrayList4);
        }
        if (!arrayList6.isEmpty()) {
            w(arrayList6);
        }
        if (arrayList5.isEmpty()) {
            return;
        }
        m(arrayList5);
    }

    public q<Boolean> q(String str) {
        BaseALIoTDevice baseALIoTDeviceS1 = this.f65575j.s1(str);
        if (baseALIoTDeviceS1 == null || TextUtils.isEmpty(baseALIoTDeviceS1.getDeviceId())) {
            return q.h0(Boolean.FALSE);
        }
        String deviceId = baseALIoTDeviceS1.getDeviceId();
        if (baseALIoTDeviceS1.isTapoProtocolHub()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(baseALIoTDeviceS1.getDeviceIdMD5());
            x(arrayList);
        }
        if (baseALIoTDeviceS1.isTapoProtocolSwitch() && !TextUtils.isEmpty(baseALIoTDeviceS1.getOriginalDeviceId())) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(baseALIoTDeviceS1.getDeviceIdMD5());
            return m(arrayList2);
        }
        if (baseALIoTDeviceS1.isTapoPowerStripParentDevice() || baseALIoTDeviceS1.isTapoSwitchParentDevice()) {
            y(str);
        }
        return baseALIoTDeviceS1.isSupportIoTCloud() ? r(deviceId) : s(deviceId);
    }

    public void u() {
        this.f65575j.N2();
    }

    public void v(List<String> list) {
        for (String str : list) {
            this.f65575j.O2(ac0.a.h(str));
            this.f65575j.R2(str);
        }
        this.f65575j.V2();
        this.f65575j.b3();
    }

    class d implements l<List<String>, List<String>> {
        d() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<String> apply(List<String> list) throws Exception {
            return list;
        }
    }
}
