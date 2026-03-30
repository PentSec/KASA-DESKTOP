package com.tplink.iot.viewmodel.group;

import android.annotation.SuppressLint;
import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.Utils.iot.t;
import com.tplink.iot.Utils.n0;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.iot.view.quicksetup.base.j;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.utils.quicksetup.DeviceLocationInfo;
import com.tplink.libcommonapi.HomeRepository;
import com.tplink.libtapoiotapi.repository.parent.BulbRepository;
import com.tplink.libtapoiotnetwork.bean.colorbulb.AutoLightBean;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.colorbulb.EditPresetRule;
import com.tplink.libtpnetwork.IoTNetwork.bean.group.GroupPresetBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.group.GroupSyncResult;
import com.tplink.libtpnetwork.IoTNetwork.repository.GroupRepository;
import com.tplink.libtpnetwork.IoTNetwork.repository.SingleGroupRepository;
import io.netty.handler.traffic.AbstractTrafficShapingHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class GroupDetailViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f58229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private GroupRepository f58230b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SingleGroupRepository f58231c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TPIoTClientManager f58232d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private HomeRepository f58233e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private MediatorLiveData<List<GroupInfo>> f58234f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private MediatorLiveData<List<BaseALIoTDevice>> f58235g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private MediatorLiveData<Integer> f58236i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private MediatorLiveData<List<String>> f58237k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private MediatorLiveData<Boolean> f58238o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private MediatorLiveData<GroupSyncResult> f58239p;

    class a implements Observer<List<GroupInfo>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<GroupInfo> list) {
            GroupDetailViewModel.this.f58234f.postValue(list);
        }
    }

    class b implements Observer<List<BaseALIoTDevice>> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<BaseALIoTDevice> list) {
            GroupDetailViewModel.this.f58235g.postValue(list);
        }
    }

    class c implements Observer<p20.a<GroupSyncResult>> {
        c() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(p20.a<GroupSyncResult> aVar) {
            GroupSyncResult groupSyncResultA = aVar.a();
            if (groupSyncResultA != null) {
                GroupDetailViewModel.this.f58239p.postValue(groupSyncResultA);
            }
        }
    }

    class d implements Observer<p20.a<List<String>>> {
        d() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(p20.a<List<String>> aVar) {
            List<String> listA = aVar.a();
            if (listA != null) {
                GroupDetailViewModel.this.f58237k.postValue(listA);
            }
        }
    }

    class e implements Observer<p20.a<Boolean>> {
        e() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(p20.a<Boolean> aVar) {
            if (aVar == null) {
                GroupDetailViewModel.this.f58238o.postValue(null);
                return;
            }
            Boolean boolA = aVar.a();
            if (boolA != null) {
                GroupDetailViewModel.this.f58238o.postValue(boolA);
            }
        }
    }

    class f implements df0.g<Throwable> {
        f() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            if (n0.d(th2)) {
                n0.f();
            }
        }
    }

    class g implements df0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ BulbRepository f58246a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AutoLightBean f58247b;

        g(BulbRepository bulbRepository, AutoLightBean autoLightBean) {
            this.f58246a = bulbRepository;
            this.f58247b = autoLightBean;
        }

        @Override // df0.a
        public void run() throws Exception {
            this.f58246a.w2(this.f58247b).C();
        }
    }

    public GroupDetailViewModel(@NonNull Application application) {
        super(application);
        this.f58229a = GroupDetailViewModel.class.getSimpleName();
        this.f58234f = new MediatorLiveData<>();
        this.f58235g = new MediatorLiveData<>();
        this.f58236i = new MediatorLiveData<>();
        this.f58237k = new MediatorLiveData<>();
        this.f58238o = new MediatorLiveData<>();
        this.f58239p = new MediatorLiveData<>();
        zp.a aVarG = u10.a.g();
        this.f58232d = (TPIoTClientManager) s7.b.a(aVarG, TPIoTClientManager.class);
        this.f58230b = (GroupRepository) s7.b.a(aVarG, GroupRepository.class);
        this.f58233e = (HomeRepository) s7.b.a(aVarG, HomeRepository.class);
        this.f58234f.addSource(this.f58230b.J(), new a());
        this.f58235g.addSource(this.f58232d.Q0(), new b());
    }

    private LocalIoTBaseDevice A(String str) {
        return ((BulbRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(str, BulbRepository.class)).getDeviceInfoLiveData().getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N(List list, AutoLightBean autoLightBean, DeviceLocationInfo deviceLocationInfo) throws Exception {
        if (deviceLocationInfo == null || deviceLocationInfo.getLatitude() == null || deviceLocationInfo.getLongitude() == null) {
            this.f58236i.postValue(30);
            return;
        }
        int iIntValue = deviceLocationInfo.getLatitude().intValue();
        int iIntValue2 = deviceLocationInfo.getLongitude().intValue();
        if (!j.V(Integer.valueOf(iIntValue2), Integer.valueOf(iIntValue))) {
            this.f58236i.postValue(30);
        } else {
            U(list, autoLightBean, iIntValue2, iIntValue);
            this.f58236i.postValue(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O(Throwable th2) throws Exception {
        this.f58236i.postValue(30);
    }

    private void U(List<String> list, AutoLightBean autoLightBean, int i11, int i12) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            V(ac0.a.h(it.next()), autoLightBean, i11, i12);
        }
    }

    @SuppressLint({"CheckResult"})
    private void V(String str, AutoLightBean autoLightBean, int i11, int i12) {
        BulbRepository bulbRepository = (BulbRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(str, BulbRepository.class);
        bulbRepository.setGeographicLocation(i11, i12).u(bf0.a.a()).D(new g(bulbRepository, autoLightBean));
    }

    private boolean w(GroupInfo groupInfo) {
        return (groupInfo == null || TextUtils.isEmpty(groupInfo.getId())) ? false : true;
    }

    private boolean y(String str) {
        return !TextUtils.isEmpty(str);
    }

    public int B(GroupInfo groupInfo) {
        if (groupInfo != null) {
            return I(groupInfo).size();
        }
        return 0;
    }

    public MediatorLiveData<List<BaseALIoTDevice>> C() {
        return this.f58235g;
    }

    public MediatorLiveData<List<String>> D() {
        return this.f58237k;
    }

    public void E(String str) {
        if (y(str)) {
            this.f58230b.I(str).L0();
        }
    }

    public GroupInfo F(String str) {
        if (y(str)) {
            return this.f58230b.H(str);
        }
        return null;
    }

    public GroupInfo G(List<GroupInfo> list, String str) {
        if (list.isEmpty()) {
            return null;
        }
        for (GroupInfo groupInfo : list) {
            if (str != null && str.equals(groupInfo.getId())) {
                return groupInfo;
            }
        }
        return null;
    }

    public MediatorLiveData<List<GroupInfo>> H() {
        return this.f58234f;
    }

    public List<nt.g> I(GroupInfo groupInfo) {
        return t.e(groupInfo);
    }

    public List<String> J(GroupInfo groupInfo) {
        String strH;
        BaseALIoTDevice baseALIoTDeviceS1;
        LocalIoTBaseDevice localIoTBaseDeviceA;
        ArrayList arrayList = new ArrayList();
        List<String> thingNames = groupInfo.getThingNames();
        if (thingNames != null) {
            for (String str : thingNames) {
                if (!TextUtils.isEmpty(str) && (baseALIoTDeviceS1 = this.f58232d.s1((strH = ac0.a.h(str)))) != null && baseALIoTDeviceS1.isOnline() && (localIoTBaseDeviceA = A(strH)) != null && !localIoTBaseDeviceA.isHasSetLocationInfo()) {
                    arrayList.add(str);
                }
            }
        }
        return arrayList;
    }

    public LiveData<Integer> K() {
        return this.f58236i;
    }

    public MediatorLiveData<Boolean> L() {
        return this.f58238o;
    }

    public MediatorLiveData<GroupSyncResult> M() {
        return this.f58239p;
    }

    public void P() {
        SingleGroupRepository singleGroupRepository = this.f58231c;
        if (singleGroupRepository != null) {
            singleGroupRepository.w();
        }
    }

    public void Q(String str, AutoLightBean autoLightBean) {
        if (y(str)) {
            this.f58230b.b0(str, autoLightBean);
        }
    }

    public void R(String str, int i11) {
        if (y(str)) {
            this.f58230b.c0(str, i11);
        }
    }

    public void S(String str, LightStateBean lightStateBean) {
        if (y(str)) {
            this.f58230b.d0(str, lightStateBean);
        }
    }

    public void T(String str, int i11) {
        if (y(str)) {
            this.f58230b.e0(str, i11);
        }
    }

    public void W(final List<String> list, final AutoLightBean autoLightBean) {
        m00.c.h().g(AbstractTrafficShapingHandler.DEFAULT_MAX_TIME).G(new df0.g() { // from class: com.tplink.iot.viewmodel.group.a
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f58304a.N(list, autoLightBean, (DeviceLocationInfo) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.iot.viewmodel.group.b
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f58307a.O((Throwable) obj);
            }
        }).L0();
    }

    public void X(boolean z11, String str) {
        com.tplink.iot.viewmodel.home.g.g().l(z11, str);
    }

    public void Y(String str, boolean z11) {
        if (y(str)) {
            this.f58230b.k0(str, z11);
        }
    }

    public void Z(String str, boolean z11) {
        X(false, str);
        this.f58233e.A(str, z11).u(bf0.a.a()).m(new f()).C();
    }

    public void a0(String str) {
        SingleGroupRepository singleGroupRepositoryO = this.f58230b.O(str);
        this.f58231c = singleGroupRepositoryO;
        this.f58239p.removeSource(singleGroupRepositoryO.L());
        this.f58239p.addSource(this.f58231c.L(), new c());
        this.f58237k.removeSource(this.f58231c.K());
        this.f58237k.addSource(this.f58231c.K(), new d());
        this.f58238o.removeSource(this.f58231c.H());
        this.f58238o.addSource(this.f58231c.H(), new e());
    }

    public void b0(String str, int i11, int i12) {
        if (y(str)) {
            this.f58231c.V(str, i11, i12);
        }
    }

    public void c0(List<String> list, int i11, int i12) {
        this.f58231c.W(list, i11, i12);
    }

    public void d0(String str, LightStateBean lightStateBean) {
        if (y(str)) {
            this.f58230b.m0(str, lightStateBean);
        }
    }

    public void e0(String str, String str2) {
        if (y(str)) {
            this.f58230b.t0(str, str2).C();
            this.f58231c.m0(str, str2);
        }
    }

    public void f0(String str, List<String> list, String str2) {
        if (y(str)) {
            this.f58230b.t0(str, str2).C();
            this.f58231c.n0(list, str2);
        }
    }

    public void v(String str, boolean z11) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        this.f58230b.o0(arrayList, z11).C();
    }

    public void z(GroupInfo groupInfo, EditPresetRule editPresetRule) {
        if (w(groupInfo)) {
            List<LightStateBean> listF = g80.e.f(groupInfo);
            if (editPresetRule.getIndex() < listF.size()) {
                listF.set(editPresetRule.getIndex(), editPresetRule.getState());
            }
            GroupPresetBean groupPresetBean = new GroupPresetBean();
            groupPresetBean.setStates(listF);
            com.google.gson.h hVarJ = xc0.b.j(groupPresetBean);
            groupInfo.setPresets(hVarJ);
            this.f58230b.v0(groupInfo.getId(), hVarJ).C();
        }
    }
}
