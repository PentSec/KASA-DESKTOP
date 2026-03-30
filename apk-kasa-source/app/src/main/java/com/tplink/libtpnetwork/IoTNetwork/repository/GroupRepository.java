package com.tplink.libtpnetwork.IoTNetwork.repository;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.lifecycle.MutableLiveData;
import com.tplink.cloud.define.CloudException;
import com.tplink.iot.cloud.bean.common.PageListResult;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.iot.cloud.bean.group.common.GroupThingsInfo;
import com.tplink.iot.cloud.bean.group.common.SyncSmartControl;
import com.tplink.iot.cloud.bean.group.params.GroupThingGroupListParams;
import com.tplink.iot.cloud.bean.group.params.GroupThingListParams;
import com.tplink.iot.cloud.repository.AbstractIoTCloudRepository;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libiotcloud.bean.familymanager.FamilyBean;
import com.tplink.libiotcloud.exception.IoTException;
import com.tplink.libiotcloud.repository.FamilyDataManager;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtapoiotnetwork.bean.colorbulb.AutoLightBean;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.params.ListParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.group.GroupLightingEffectBean;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.devices.smartplug.impl.model.CurrentSmartMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class GroupRepository extends AbstractIoTCloudRepository {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private yp.i f70383j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Map<String, GroupInfo> f70384k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Map<String, SingleGroupRepository> f70385l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private MutableLiveData<List<GroupInfo>> f70386m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private MutableLiveData<p20.a<Boolean>> f70387n;

    class a implements df0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f70388a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.gson.h f70389b;

        a(String str, com.google.gson.h hVar) {
            this.f70388a = str;
            this.f70389b = hVar;
        }

        @Override // df0.a
        public void run() throws Exception {
            GroupInfo groupInfo = (GroupInfo) GroupRepository.this.f70384k.get(this.f70388a);
            if (groupInfo != null) {
                groupInfo.setPresets(this.f70389b);
            }
            GroupRepository.this.q0();
        }
    }

    class b implements df0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f70391a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f70392b;

        b(String str, String str2) {
            this.f70391a = str;
            this.f70392b = str2;
        }

        @Override // df0.a
        public void run() throws Exception {
            GroupInfo groupInfo = (GroupInfo) GroupRepository.this.f70384k.get(this.f70391a);
            if (groupInfo != null) {
                groupInfo.setName(this.f70392b);
            }
            GroupRepository.this.q0();
        }
    }

    class c implements df0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f70394a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f70395b;

        c(List list, boolean z11) {
            this.f70394a = list;
            this.f70395b = z11;
        }

        @Override // df0.a
        public void run() throws Exception {
            Iterator it = this.f70394a.iterator();
            while (it.hasNext()) {
                GroupInfo groupInfo = (GroupInfo) GroupRepository.this.f70384k.get((String) it.next());
                if (groupInfo != null) {
                    groupInfo.setCommon(Boolean.valueOf(this.f70395b));
                }
            }
            GroupRepository.this.q0();
        }
    }

    class d implements df0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f70397a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f70398b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f70399c;

        d(List list, String str, String str2) {
            this.f70397a = list;
            this.f70398b = str;
            this.f70399c = str2;
        }

        @Override // df0.a
        public void run() throws Exception {
            Iterator it = this.f70397a.iterator();
            while (it.hasNext()) {
                GroupInfo groupInfo = (GroupInfo) GroupRepository.this.f70384k.get((String) it.next());
                if (groupInfo != null) {
                    groupInfo.setFamilyId(this.f70398b);
                    groupInfo.setRoomId(this.f70399c);
                }
            }
            GroupRepository.this.q0();
        }
    }

    class e implements df0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f70401a;

        e(String str) {
            this.f70401a = str;
        }

        @Override // df0.a
        public void run() throws Exception {
            GroupRepository.this.f70384k.remove(this.f70401a);
            GroupRepository.this.X(Collections.singletonList(this.f70401a));
            GroupRepository.this.q0();
        }
    }

    class f implements df0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f70403a;

        f(List list) {
            this.f70403a = list;
        }

        @Override // df0.a
        public void run() throws Exception {
            Iterator it = this.f70403a.iterator();
            while (it.hasNext()) {
                GroupRepository.this.f70384k.remove((String) it.next());
            }
            GroupRepository.this.X(this.f70403a);
            GroupRepository.this.q0();
        }
    }

    class g implements df0.a {
        g() {
        }

        @Override // df0.a
        public void run() throws Exception {
            GroupRepository.this.F().L0();
        }
    }

    class h implements df0.a {
        h() {
        }

        @Override // df0.a
        public void run() throws Exception {
            GroupRepository.this.F().L0();
        }
    }

    class i implements df0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f70407a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ SyncSmartControl f70408b;

        i(String str, SyncSmartControl syncSmartControl) {
            this.f70407a = str;
            this.f70408b = syncSmartControl;
        }

        @Override // df0.a
        public void run() throws Exception {
            GroupInfo groupInfo = (GroupInfo) GroupRepository.this.f70384k.get(this.f70407a);
            if (groupInfo != null) {
                groupInfo.setSyncSmartControl(this.f70408b);
            }
            GroupRepository.this.q0();
        }
    }

    class j implements df0.n<Throwable> {
        j() {
        }

        @Override // df0.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean test(Throwable th2) throws Exception {
            if (th2 instanceof CloudException) {
                CloudException cloudException = (CloudException) th2;
                if (-2 == cloudException.getErrCode() && "DATA_RETRY".equals(cloudException.getMsg())) {
                    return true;
                }
            }
            return false;
        }
    }

    class k implements df0.l<List<GroupInfo>, List<GroupInfo>> {
        k() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<GroupInfo> apply(List<GroupInfo> list) throws Exception {
            GroupRepository.this.f70384k.clear();
            if (list != null && !list.isEmpty()) {
                for (GroupInfo groupInfo : list) {
                    GroupRepository.this.f70384k.put(groupInfo.getId(), groupInfo);
                }
            }
            GroupRepository.this.q0();
            return list;
        }
    }

    class l implements df0.l<PageListResult<GroupInfo>, List<GroupInfo>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f70412a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ListParams f70413b;

        l(List list, ListParams listParams) {
            this.f70412a = list;
            this.f70413b = listParams;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<GroupInfo> apply(PageListResult<GroupInfo> pageListResult) throws Exception {
            if (pageListResult == null) {
                throw new IoTException(-1, "");
            }
            long total = pageListResult.getTotal();
            if (total == 0) {
                return new ArrayList();
            }
            if (this.f70412a.size() >= total) {
                return this.f70412a;
            }
            List<GroupInfo> data = pageListResult.getData();
            if (data != null && !data.isEmpty()) {
                this.f70412a.addAll(data);
            }
            if (this.f70412a.size() >= total) {
                return this.f70412a;
            }
            this.f70413b.setPage(pageListResult.getPage() + 1);
            throw new CloudException(-2, "DATA_RETRY");
        }
    }

    class m implements df0.l<String, ze0.t<PageListResult<GroupInfo>>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ListParams f70415a;

        class a implements df0.l<ListParams, ze0.t<PageListResult<GroupInfo>>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f70417a;

            a(String str) {
                this.f70417a = str;
            }

            @Override // df0.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public ze0.t<PageListResult<GroupInfo>> apply(ListParams listParams) throws Exception {
                return GroupRepository.this.f70383j.s1(this.f70417a, m.this.f70415a.getPage(), 20, new String[0]);
            }
        }

        m(ListParams listParams) {
            this.f70415a = listParams;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<PageListResult<GroupInfo>> apply(String str) throws Exception {
            return ze0.q.h0(this.f70415a).P(new a(str)).R0(jf0.a.c());
        }
    }

    class n implements df0.l<String, ze0.t<GroupInfo>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f70419a;

        class a implements df0.g<GroupInfo> {
            a() {
            }

            @Override // df0.g
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void accept(GroupInfo groupInfo) throws Exception {
                GroupRepository.this.p0(groupInfo);
            }
        }

        class b implements df0.l<PageListResult<GroupInfo>, ze0.t<GroupInfo>> {
            b() {
            }

            @Override // df0.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public ze0.t<GroupInfo> apply(PageListResult<GroupInfo> pageListResult) throws Exception {
                if (pageListResult == null) {
                    return ze0.q.L(new Exception("pageListResult is null"));
                }
                List<GroupInfo> data = pageListResult.getData();
                return (data == null || data.isEmpty()) ? ze0.q.L(new Exception("groupInfoList is null")) : ze0.q.h0(data.get(0));
            }
        }

        n(String str) {
            this.f70419a = str;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<GroupInfo> apply(String str) throws Exception {
            return GroupRepository.this.f70383j.s1(str, 0, 1, this.f70419a).R0(jf0.a.c()).P(new b()).G(new a());
        }
    }

    class o implements df0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ GroupInfo f70423a;

        o(GroupInfo groupInfo) {
            this.f70423a = groupInfo;
        }

        @Override // df0.a
        public void run() throws Exception {
            GroupRepository.this.s(this.f70423a.getId());
            GroupRepository.this.F().L0();
        }
    }

    class p implements df0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f70425a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f70426b;

        p(String str, String str2) {
            this.f70425a = str;
            this.f70426b = str2;
        }

        @Override // df0.a
        public void run() throws Exception {
            GroupInfo groupInfo = (GroupInfo) GroupRepository.this.f70384k.get(this.f70425a);
            if (groupInfo != null) {
                groupInfo.setRoomId(this.f70426b);
            }
            GroupRepository.this.q0();
        }
    }

    class q implements df0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f70428a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f70429b;

        q(String str, String str2) {
            this.f70428a = str;
            this.f70429b = str2;
        }

        @Override // df0.a
        public void run() throws Exception {
            GroupInfo groupInfo = (GroupInfo) GroupRepository.this.f70384k.get(this.f70428a);
            if (groupInfo != null) {
                groupInfo.setRoomId(this.f70429b);
            }
            GroupRepository.this.q0();
        }
    }

    class r implements df0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f70431a;

        r(boolean z11) {
            this.f70431a = z11;
        }

        @Override // df0.a
        public void run() throws Exception {
            GroupRepository.this.f70387n.postValue(new p20.a(Boolean.valueOf(this.f70431a)));
        }
    }

    class s implements df0.g<Throwable> {
        s() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            GroupRepository.this.q0();
        }
    }

    class t implements df0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f70434a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Map f70435b;

        t(String str, Map map) {
            this.f70434a = str;
            this.f70435b = map;
        }

        @Override // df0.a
        public void run() throws Exception {
            GroupInfo groupInfo = (GroupInfo) GroupRepository.this.f70384k.get(this.f70434a);
            if (groupInfo != null) {
                groupInfo.setStateDesired(this.f70435b);
            }
            GroupRepository.this.q0();
        }
    }

    public GroupRepository(zp.a aVar) {
        super(aVar);
        this.f70384k = new LinkedHashMap();
        this.f70385l = new LinkedHashMap();
        this.f70386m = new MutableLiveData<>();
        this.f70387n = new MutableLiveData<>();
        this.f70383j = (yp.i) aVar.p().w1(yp.i.class);
    }

    private String D() {
        return w10.b.a(8);
    }

    private ze0.q<List<GroupInfo>> G(ListParams listParams) {
        return L(listParams).i0(new l(new ArrayList(), listParams)).B0(new j());
    }

    private ze0.q<PageListResult<GroupInfo>> L(ListParams listParams) {
        return e().P(new m(listParams));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.e Q(GroupThingGroupListParams groupThingGroupListParams, String str) throws Exception {
        return this.f70383j.B(str, groupThingGroupListParams).G(jf0.a.c()).l(new g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.e R(GroupInfo groupInfo, String str) throws Exception {
        return this.f70383j.h0(str, groupInfo).G(jf0.a.c()).l(new o(groupInfo));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.e S(String str, String str2) throws Exception {
        return this.f70383j.T(str2, str).G(jf0.a.c()).l(new e(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.e T(List list, String str) throws Exception {
        return this.f70383j.T(str, (String[]) list.toArray(new String[0])).G(jf0.a.c()).l(new f(list));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.e U(String str, List list, String str2) throws Exception {
        return this.f70383j.y(str2, str, new GroupThingListParams(list)).G(jf0.a.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.e V(List list, GroupInfo groupInfo, String str) throws Exception {
        return this.f70383j.d0(str, list, groupInfo).G(jf0.a.c());
    }

    private ze0.a W(final String str, final List<String> list) {
        return e().T(new df0.l() { // from class: f80.z0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f75895a.U(str, list, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X(@Nullable List<String> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ((FamilyManagerRepository) s7.b.a(u10.a.g(), FamilyManagerRepository.class)).S0();
    }

    private void Z() throws Throwable {
        w10.d.m(ac0.a.h(this.f88749b.e().getCloudUserName()), new ArrayList(this.f70384k.values()), "all_group_list_key", "all_group_list_key");
    }

    private void a0() {
        this.f70386m.postValue(new ArrayList(this.f70384k.values()));
    }

    private void f0(GroupInfo groupInfo, AutoLightBean autoLightBean) {
        List<String> thingNames = groupInfo.getThingNames();
        if (thingNames == null || thingNames.isEmpty()) {
            return;
        }
        Iterator<String> it = thingNames.iterator();
        while (it.hasNext()) {
            BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(ac0.a.h(it.next()));
            if (baseALIoTDeviceW0 != null && baseALIoTDeviceW0.isOnline()) {
                k80.a.f80697f.n(baseALIoTDeviceW0, autoLightBean).C();
            }
        }
    }

    private void g0(GroupInfo groupInfo, int i11) {
        List<String> thingNames = groupInfo.getThingNames();
        if (thingNames == null || thingNames.isEmpty()) {
            return;
        }
        Iterator<String> it = thingNames.iterator();
        while (it.hasNext()) {
            BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(ac0.a.h(it.next()));
            if (baseALIoTDeviceW0 != null && baseALIoTDeviceW0.isOnline()) {
                if (baseALIoTDeviceW0 instanceof ALKasaDevice) {
                    k80.a.f80692a.a(baseALIoTDeviceW0, i11).C();
                } else if (baseALIoTDeviceW0.isTapoRemodelKasaDimmer()) {
                    k80.a.f80700i.a(baseALIoTDeviceW0, i11).C();
                } else {
                    k80.a.f80697f.a(baseALIoTDeviceW0, i11).C();
                }
            }
        }
    }

    private void h0(GroupInfo groupInfo, LightStateBean lightStateBean) {
        List<String> thingNames = groupInfo.getThingNames();
        if (thingNames == null || thingNames.isEmpty()) {
            return;
        }
        Iterator<String> it = thingNames.iterator();
        while (it.hasNext()) {
            BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(ac0.a.h(it.next()));
            if (baseALIoTDeviceW0 != null && baseALIoTDeviceW0.isOnline()) {
                if (baseALIoTDeviceW0 instanceof ALKasaDevice) {
                    k80.a.f80692a.H(baseALIoTDeviceW0, lightStateBean).C();
                } else {
                    k80.a.f80697f.s(baseALIoTDeviceW0, lightStateBean).C();
                }
            }
        }
    }

    private void i0(GroupInfo groupInfo, GroupLightingEffectBean groupLightingEffectBean) {
        List<String> thingNames = groupInfo.getThingNames();
        if (thingNames == null || thingNames.isEmpty()) {
            return;
        }
        Iterator<String> it = thingNames.iterator();
        while (it.hasNext()) {
            BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(ac0.a.h(it.next()));
            if (baseALIoTDeviceW0 != null && baseALIoTDeviceW0.isOnline()) {
                if (baseALIoTDeviceW0 instanceof ALKasaDevice) {
                    k80.a.f80692a.F(baseALIoTDeviceW0, groupLightingEffectBean.getKasaDeviceLightingEffect()).C();
                } else {
                    k80.a.f80697f.q(baseALIoTDeviceW0, groupLightingEffectBean.getLightingEffectData()).C();
                }
            }
        }
    }

    private void j0(GroupInfo groupInfo, boolean z11) {
        List<String> thingNames = groupInfo.getThingNames();
        if (thingNames == null || thingNames.isEmpty()) {
            return;
        }
        Iterator<String> it = thingNames.iterator();
        while (it.hasNext()) {
            String strH = ac0.a.h(it.next());
            BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(strH);
            if (baseALIoTDeviceW0 != null && baseALIoTDeviceW0.isOnline()) {
                if (!(baseALIoTDeviceW0 instanceof ALKasaDevice)) {
                    if (baseALIoTDeviceW0.getDeviceModel() != null && baseALIoTDeviceW0.getDeviceModel().startsWith(DeviceRegistry.Energy.KE110)) {
                        qb0.a.b("ke110 debug: setGroupDeviceListOn: cacheTempControlTime");
                        r10.d.H0().q(strH);
                    }
                    k80.a.f80693b.P(baseALIoTDeviceW0, z11).C();
                } else if (!g80.e.y(((ALKasaDevice) baseALIoTDeviceW0).getDeviceContext())) {
                    k80.a.f80692a.P(baseALIoTDeviceW0, z11).C();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p0(GroupInfo groupInfo) throws Throwable {
        this.f70384k.put(groupInfo.getId(), groupInfo);
        q0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q0() throws Throwable {
        Z();
        a0();
    }

    private ze0.a r0(final List<String> list, final GroupInfo groupInfo) {
        return e().T(new df0.l() { // from class: f80.a1
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f75750a.V(list, groupInfo, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ((FamilyManagerRepository) s7.b.a(u10.a.g(), FamilyManagerRepository.class)).T0(Collections.singletonList(str));
    }

    private ze0.a t(final GroupThingGroupListParams groupThingGroupListParams) {
        return e().T(new df0.l() { // from class: f80.y0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f75892a.Q(groupThingGroupListParams, (String) obj);
            }
        });
    }

    private boolean w(GroupInfo groupInfo) {
        return (groupInfo == null || TextUtils.isEmpty(groupInfo.getId())) ? false : true;
    }

    private boolean x(String str) {
        return !TextUtils.isEmpty(str);
    }

    private ze0.a y0(String str, Map<String, Object> map) {
        GroupInfo groupInfo = new GroupInfo();
        groupInfo.setStateDesired(map);
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        return r0(arrayList, groupInfo).l(new t(str, map)).m(new s());
    }

    public ze0.a A(final List<String> list) {
        return e().T(new df0.l() { // from class: f80.b1
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f75757a.T(list, (String) obj);
            }
        });
    }

    public ze0.a B(String str, List<String> list) {
        return W(str, list).l(new h());
    }

    public void C(List<String> list) {
        List<String> thingNames;
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (!TextUtils.isEmpty(str)) {
                for (GroupInfo groupInfo : this.f70384k.values()) {
                    if (groupInfo != null && !TextUtils.isEmpty(groupInfo.getId()) && (thingNames = groupInfo.getThingNames()) != null && thingNames.contains(str)) {
                        arrayList.add(groupInfo.getId());
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            W((String) it.next(), list).C();
        }
        F().L0();
    }

    public List<GroupInfo> E() {
        return this.f70384k == null ? new ArrayList() : new ArrayList(this.f70384k.values());
    }

    public ze0.q<List<GroupInfo>> F() {
        return G(new ListParams(0)).i0(new k());
    }

    public GroupInfo H(String str) {
        Map<String, GroupInfo> map = this.f70384k;
        if (map == null || str == null) {
            return null;
        }
        return map.get(str);
    }

    public ze0.q<GroupInfo> I(String str) {
        return e().P(new n(str));
    }

    public MutableLiveData<List<GroupInfo>> J() {
        return this.f70386m;
    }

    public List<GroupInfo> K(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(str)) {
            return arrayList;
        }
        for (GroupInfo groupInfo : this.f70384k.values()) {
            if (str.equals(groupInfo.getFamilyId())) {
                if (groupInfo.getRoomId() == null || !groupInfo.getRoomId().equals(str2)) {
                    arrayList.add(groupInfo);
                }
            } else if (!FamilyDataManager.INSTANCE.isExistFamily(groupInfo.getFamilyId()) && TextUtils.equals("default", str)) {
                arrayList.add(groupInfo);
            }
        }
        return arrayList;
    }

    public List<GroupInfo> M(String str) {
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(str)) {
            return arrayList;
        }
        for (GroupInfo groupInfo : this.f70384k.values()) {
            if (str.equals(groupInfo.getRoomId())) {
                arrayList.add(groupInfo);
            }
        }
        return arrayList;
    }

    public MutableLiveData<p20.a<Boolean>> N() {
        return this.f70387n;
    }

    public SingleGroupRepository O(String str) {
        SingleGroupRepository singleGroupRepository = this.f70385l.get(str);
        if (singleGroupRepository != null) {
            return singleGroupRepository;
        }
        SingleGroupRepository singleGroupRepository2 = new SingleGroupRepository(this.f24888e, str);
        this.f70385l.put(str, singleGroupRepository2);
        return singleGroupRepository2;
    }

    public boolean P(FamilyBean familyBean) {
        if (familyBean != null) {
            String familyId = familyBean.getFamilyId();
            Iterator<GroupInfo> it = this.f70384k.values().iterator();
            while (it.hasNext()) {
                if (TextUtils.equals(familyId, it.next().getFamilyId())) {
                    return true;
                }
            }
        }
        return false;
    }

    public void Y() {
        List<GroupInfo> arrayList;
        try {
            arrayList = w10.d.e(ac0.a.h(this.f88749b.e().getCloudUserName()), "all_group_list_key", "all_group_list_key", GroupInfo.class);
        } catch (Exception unused) {
            arrayList = new ArrayList();
        }
        this.f70384k.clear();
        if (arrayList != null && !arrayList.isEmpty()) {
            for (GroupInfo groupInfo : arrayList) {
                this.f70384k.put(groupInfo.getId(), groupInfo);
            }
        }
        a0();
    }

    public void b0(String str, AutoLightBean autoLightBean) {
        if (!x(str) || autoLightBean == null) {
            return;
        }
        GroupInfo groupInfo = this.f70384k.get(str);
        if (w(groupInfo)) {
            Map<String, Object> stateDesired = groupInfo.getStateDesired();
            if (stateDesired == null) {
                stateDesired = new HashMap<>();
            }
            stateDesired.put("auto_mode", autoLightBean.getMode());
            stateDesired.put(CurrentSmartMode.AUTO_MODE, Boolean.valueOf(autoLightBean.isEnable()));
            groupInfo.setStateDesired(stateDesired);
            y0(groupInfo.getId(), stateDesired).C();
            f0(groupInfo, autoLightBean);
        }
    }

    public void c0(String str, int i11) {
        if (x(str)) {
            GroupInfo groupInfo = this.f70384k.get(str);
            if (w(groupInfo)) {
                Map<String, Object> stateDesired = groupInfo.getStateDesired();
                if (stateDesired == null) {
                    stateDesired = new HashMap<>();
                }
                stateDesired.put("on", Boolean.TRUE);
                stateDesired.put(DefaultStatesBean.KEY_BRIGHTNESS, Integer.valueOf(i11));
                groupInfo.setStateDesired(stateDesired);
                y0(groupInfo.getId(), stateDesired).C();
                g0(groupInfo, i11);
            }
        }
    }

    public void d0(String str, LightStateBean lightStateBean) {
        if (!x(str) || lightStateBean == null) {
            return;
        }
        GroupInfo groupInfo = this.f70384k.get(str);
        if (w(groupInfo)) {
            Map<String, Object> stateDesired = groupInfo.getStateDesired();
            if (stateDesired == null) {
                stateDesired = new HashMap<>();
            }
            stateDesired.put(DefaultStatesBean.KEY_BRIGHTNESS, Integer.valueOf(lightStateBean.getBrightness()));
            stateDesired.put("hue", Integer.valueOf(lightStateBean.getHue()));
            stateDesired.put("saturation", Integer.valueOf(lightStateBean.getSaturation()));
            groupInfo.setStateDesired(stateDesired);
            y0(groupInfo.getId(), stateDesired).C();
            h0(groupInfo, lightStateBean);
        }
    }

    public void e0(String str, int i11) {
        if (!x(str) || i11 == 0) {
            return;
        }
        GroupInfo groupInfo = this.f70384k.get(str);
        if (w(groupInfo)) {
            Map<String, Object> stateDesired = groupInfo.getStateDesired();
            if (stateDesired == null) {
                stateDesired = new HashMap<>();
            }
            stateDesired.put("color_temp", Integer.valueOf(i11));
            groupInfo.setStateDesired(stateDesired);
            y0(groupInfo.getId(), stateDesired).C();
            h0(groupInfo, new LightStateBean(0, 0, i11, g80.e.b(groupInfo)));
        }
    }

    public void k0(String str, boolean z11) {
        if (x(str)) {
            GroupInfo groupInfo = this.f70384k.get(str);
            if (w(groupInfo)) {
                Map<String, Object> stateDesired = groupInfo.getStateDesired();
                if (stateDesired == null) {
                    stateDesired = new HashMap<>();
                }
                stateDesired.put("on", Boolean.valueOf(z11));
                groupInfo.setStateDesired(stateDesired);
                y0(groupInfo.getId(), stateDesired).C();
                j0(groupInfo, z11);
            }
        }
    }

    public void l0(String str, boolean z11, boolean z12) {
        if (x(str)) {
            GroupInfo groupInfo = this.f70384k.get(str);
            if (w(groupInfo)) {
                Map<String, Object> stateDesired = groupInfo.getStateDesired();
                if (stateDesired == null) {
                    stateDesired = new HashMap<>();
                }
                stateDesired.put("on", Boolean.valueOf(z11));
                groupInfo.setStateDesired(stateDesired);
                y0(groupInfo.getId(), stateDesired).l(new r(z11)).C();
                j0(groupInfo, z11);
            }
        }
    }

    public void m0(String str, LightStateBean lightStateBean) {
        if (!x(str) || lightStateBean == null) {
            return;
        }
        GroupInfo groupInfo = this.f70384k.get(str);
        if (w(groupInfo)) {
            Map<String, Object> stateDesired = groupInfo.getStateDesired();
            if (stateDesired == null) {
                stateDesired = new HashMap<>();
            }
            stateDesired.put(DefaultStatesBean.KEY_BRIGHTNESS, Integer.valueOf(lightStateBean.getBrightness()));
            stateDesired.put("hue", Integer.valueOf(lightStateBean.getHue()));
            stateDesired.put("saturation", Integer.valueOf(lightStateBean.getSaturation()));
            stateDesired.put("color_temp", Integer.valueOf(lightStateBean.getColorTemp()));
            groupInfo.setStateDesired(stateDesired);
            y0(groupInfo.getId(), stateDesired).C();
            h0(groupInfo, lightStateBean);
        }
    }

    public ze0.a n0(String str, GroupLightingEffectBean groupLightingEffectBean) {
        if (x(str) && groupLightingEffectBean != null) {
            GroupInfo groupInfo = this.f70384k.get(str);
            if (w(groupInfo)) {
                Map<String, Object> stateDesired = groupInfo.getStateDesired();
                if (stateDesired == null) {
                    stateDesired = new HashMap<>();
                }
                stateDesired.put("lighting_effect", groupLightingEffectBean.getLightingEffectData());
                groupInfo.setStateDesired(stateDesired);
                i0(groupInfo, groupLightingEffectBean);
                return y0(groupInfo.getId(), stateDesired);
            }
        }
        return ze0.a.p(new Throwable("Null groupId or null lightingEffectData"));
    }

    public ze0.a o0(List<String> list, boolean z11) {
        GroupInfo groupInfo = new GroupInfo();
        groupInfo.setCommon(Boolean.valueOf(z11));
        return r0(list, groupInfo).l(new c(list, z11));
    }

    public ze0.a s0(List<String> list, String str, String str2) {
        GroupInfo groupInfo = new GroupInfo();
        groupInfo.setFamilyId(str);
        groupInfo.setRoomId(str2);
        return r0(list, groupInfo).l(new d(list, str, str2));
    }

    public ze0.a t0(String str, String str2) {
        GroupInfo groupInfo = new GroupInfo();
        SyncSmartControl syncSmartControl = new SyncSmartControl();
        syncSmartControl.setLastSyncThingName(str2);
        syncSmartControl.setLastSyncTimestamp(Long.valueOf(System.currentTimeMillis()));
        groupInfo.setSyncSmartControl(syncSmartControl);
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        return r0(arrayList, groupInfo).l(new i(str, syncSmartControl));
    }

    public ze0.a u(String str, List<GroupThingsInfo> list) {
        GroupThingGroupListParams groupThingGroupListParams = new GroupThingGroupListParams();
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        groupThingGroupListParams.setGroupIds(arrayList);
        groupThingGroupListParams.setThings(list);
        return t(groupThingGroupListParams);
    }

    public ze0.a u0(String str, String str2) {
        GroupInfo groupInfo = new GroupInfo();
        groupInfo.setName(str2);
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        return r0(arrayList, groupInfo).l(new b(str, str2));
    }

    public ze0.a v(List<String> list, GroupThingsInfo groupThingsInfo) {
        GroupThingGroupListParams groupThingGroupListParams = new GroupThingGroupListParams();
        groupThingGroupListParams.setGroupIds(list);
        ArrayList arrayList = new ArrayList();
        arrayList.add(groupThingsInfo);
        groupThingGroupListParams.setThings(arrayList);
        return t(groupThingGroupListParams);
    }

    public ze0.a v0(String str, com.google.gson.h hVar) {
        GroupInfo groupInfo = new GroupInfo();
        groupInfo.setPresets(hVar);
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        return r0(arrayList, groupInfo).l(new a(str, hVar));
    }

    public ze0.a w0(String str, String str2) {
        GroupInfo groupInfo = new GroupInfo();
        groupInfo.setRoomId(str2);
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        return r0(arrayList, groupInfo).l(new p(str, str2));
    }

    public ze0.a x0(String str, String str2, String str3) {
        GroupInfo groupInfo = new GroupInfo();
        groupInfo.setRoomId(str3);
        groupInfo.setFamilyId(str2);
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        return r0(arrayList, groupInfo).l(new q(str, str3));
    }

    public ze0.a y(final GroupInfo groupInfo) {
        if (groupInfo.getId() == null) {
            groupInfo.setId(D());
        }
        return e().T(new df0.l() { // from class: f80.c1
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f75763a.R(groupInfo, (String) obj);
            }
        });
    }

    public ze0.a z(final String str) {
        return e().T(new df0.l() { // from class: f80.d1
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f75769a.S(str, (String) obj);
            }
        });
    }
}
