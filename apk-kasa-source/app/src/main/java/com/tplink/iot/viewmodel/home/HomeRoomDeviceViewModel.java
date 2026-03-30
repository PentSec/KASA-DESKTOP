package com.tplink.iot.viewmodel.home;

import android.annotation.SuppressLint;
import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.iot.model.home.HomeGroupBean;
import com.tplink.iot.model.home.LocalDeviceBean;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.bean.group.GroupBean;
import com.tplink.libtpnetwork.TPCloudNetwork.bean.familymanager.FamilyRoomSortBean;
import com.tplink.libtpnetwork.enumerate.EnumHomeState;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class HomeRoomDeviceViewModel extends HomeBaseViewModel {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Map<String, LocalDeviceBean> f58421k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private List<LocalDeviceBean> f58422o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Map<String, HomeGroupBean> f58423p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private List<HomeGroupBean> f58424q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Map<String, FamilyRoomSortBean> f58425r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private io.reactivex.disposables.b f58426s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private MediatorLiveData<List<nt.g>> f58427v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private MediatorLiveData<List<nt.g>> f58428w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private MediatorLiveData<Boolean> f58429x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private com.tplink.hellotp.features.device.deviceportrait.b f58430y;

    class a implements Observer<nt.h> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable nt.h hVar) {
            HomeRoomDeviceViewModel.this.m0(hVar);
        }
    }

    class b implements Observer<List<BaseALIoTDevice>> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<BaseALIoTDevice> list) {
            HomeRoomDeviceViewModel.this.n0(list);
        }
    }

    class c implements Observer<List<GroupInfo>> {
        c() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<GroupInfo> list) {
            HomeRoomDeviceViewModel.this.o0(list);
        }
    }

    class d implements df0.g<Throwable> {
        d() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            HomeRoomDeviceViewModel.this.f58429x.postValue(Boolean.TRUE);
        }
    }

    public HomeRoomDeviceViewModel(@NonNull Application application) {
        super(application);
        this.f58421k = new HashMap();
        this.f58422o = new ArrayList();
        this.f58423p = new LinkedHashMap();
        this.f58424q = new ArrayList();
        this.f58425r = new HashMap();
        this.f58426s = null;
        this.f58427v = new MediatorLiveData<>();
        this.f58428w = new MediatorLiveData<>();
        this.f58429x = new MediatorLiveData<>();
        this.f58430y = new com.tplink.hellotp.features.device.deviceportrait.b(application);
        this.f58428w.addSource(this.f58326f.d(), new a());
        this.f58427v.addSource(this.f58322b.Q0(), new b());
        this.f58427v.addSource(this.f58325e.J(), new c());
        this.f58326f.f();
    }

    private List<nt.g> T() {
        ArrayList arrayList = new ArrayList(this.f58422o);
        j.h(arrayList);
        ArrayList arrayList2 = new ArrayList(this.f58424q);
        j.j(arrayList2);
        ArrayList arrayList3 = new ArrayList(arrayList2);
        arrayList3.addAll(arrayList);
        return arrayList3;
    }

    private void V() {
        this.f58422o.clear();
        this.f58424q.clear();
        j0();
        for (LocalDeviceBean localDeviceBean : this.f58421k.values()) {
            if (localDeviceBean != null && localDeviceBean.g() != null && r(localDeviceBean)) {
                this.f58422o.add(localDeviceBean);
            }
        }
        for (HomeGroupBean homeGroupBean : this.f58423p.values()) {
            if (homeGroupBean != null && homeGroupBean.h() != null && s(homeGroupBean)) {
                this.f58424q.add(homeGroupBean);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z() throws Exception {
        this.f58425r.clear();
        if (this.f58323c.j0() != null) {
            this.f58425r.putAll(this.f58323c.j0());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a0(Throwable th2) throws Exception {
        j0();
    }

    private void b0() {
        this.f58325e.F().L0();
    }

    private void c0() {
        h0();
        this.f58426s = this.f58322b.F2(com.tplink.libbaseui.base.core.h.b(), t()).E(new d()).L0();
    }

    private void h0() {
        io.reactivex.disposables.b bVar = this.f58426s;
        if (bVar == null || bVar.isDisposed()) {
            return;
        }
        this.f58426s.dispose();
    }

    private ze0.a i0(String str, String str2, List<String> list) {
        return this.f58323c.w1(str, str2, list).G(jf0.a.c());
    }

    private void j0() {
        this.f58425r.clear();
        if (this.f58323c.j0() != null) {
            this.f58425r.putAll(this.f58323c.j0());
        }
    }

    private void k0(@NonNull List<String> list, String str) {
        if (p() == null || p().getId() == null || list.isEmpty()) {
            return;
        }
        i0(p().getId(), str, list).l(new df0.a() { // from class: com.tplink.iot.viewmodel.home.j0
            @Override // df0.a
            public final void run() throws Exception {
                this.f58503a.Z();
            }
        }).m(new df0.g() { // from class: com.tplink.iot.viewmodel.home.k0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f58505a.a0((Throwable) obj);
            }
        }).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m0(nt.h hVar) {
        if (hVar == null) {
            return;
        }
        h.c(this.f58421k, hVar.a());
        V();
        if (hVar.b()) {
            this.f58428w.postValue(T());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n0(List<BaseALIoTDevice> list) {
        EnumHomeState value = this.f58322b.q1().getValue();
        if (this.f58421k.isEmpty()) {
            this.f58326f.h();
        }
        h.a(this.f58421k, list);
        p0();
        if (value == EnumHomeState.ONLINE) {
            this.f58326f.n(new ArrayList(this.f58421k.values()));
        }
        u();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o0(List<GroupInfo> list) {
        h.b(this.f58423p, list);
        p0();
        u();
    }

    private void p0() {
        Iterator<HomeGroupBean> it = this.f58423p.values().iterator();
        while (it.hasNext()) {
            GroupBean groupBeanH = it.next().h();
            if (groupBeanH != null) {
                groupBeanH.setGroupState(g80.e.l(groupBeanH));
            }
        }
    }

    @Override // com.tplink.iot.viewmodel.home.HomeBaseViewModel
    protected void I() {
        this.f58326f.o(new ArrayList(this.f58421k.values()), true);
    }

    public LiveData<Boolean> P() {
        return this.f58429x;
    }

    public LiveData<p20.a<BaseALIoTDevice>> Q() {
        return this.f58322b.l1();
    }

    public MediatorLiveData<List<nt.g>> R() {
        return this.f58428w;
    }

    public LiveData<List<nt.g>> S() {
        return this.f58427v;
    }

    public void U(int i11, List<nt.g> list) {
        nt.g gVar = list.get(i11);
        if (gVar instanceof LocalDeviceBean) {
            LocalDeviceBean localDeviceBean = (LocalDeviceBean) gVar;
            localDeviceBean.z(false);
            D(false, localDeviceBean.l());
        }
    }

    public boolean W() {
        return this.f58421k.size() == 0;
    }

    public boolean X(LocalDeviceBean localDeviceBean) {
        return this.f58323c.s0(localDeviceBean.u(), localDeviceBean.r(), localDeviceBean.n(), localDeviceBean.i());
    }

    public boolean Y(HomeGroupBean homeGroupBean) {
        return this.f58323c.t0(homeGroupBean.j(), homeGroupBean.g());
    }

    public void d0() {
        c0();
        b0();
        this.f58327g.R();
    }

    public void e0(List<nt.g> list) {
        this.f58326f.i(list, true);
    }

    public void f0(List<nt.g> list) {
        g0(list, FamilyRoomSortBean.ROOM_ID_FAVORITE);
    }

    public void g0(List<nt.g> list, String str) {
        if (str == null) {
            return;
        }
        FamilyRoomSortBean familyRoomSortBean = this.f58425r.get(str);
        List<String> sortList = familyRoomSortBean != null ? familyRoomSortBean.getSortList() : null;
        if (sortList == null) {
            sortList = new ArrayList<>();
        }
        j.l(list, sortList);
    }

    @SuppressLint({"CheckResult"})
    public void l0(List<nt.g> list, String str) {
        qb0.a.q("HomeSort", "updateDeviceGroupOrder");
        ArrayList arrayList = new ArrayList();
        for (nt.g gVar : list) {
            if (gVar instanceof LocalDeviceBean) {
                LocalDeviceBean localDeviceBean = (LocalDeviceBean) gVar;
                if (r(localDeviceBean)) {
                    arrayList.add("Device-" + localDeviceBean.d());
                }
            } else if (gVar instanceof HomeGroupBean) {
                HomeGroupBean homeGroupBean = (HomeGroupBean) gVar;
                if (s(homeGroupBean)) {
                    arrayList.add("Group-" + homeGroupBean.d());
                }
            }
        }
        k0(arrayList, str);
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        h0();
    }

    @Override // com.tplink.iot.viewmodel.home.HomeBaseViewModel
    @Nullable
    public nt.g q(boolean z11, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String strH = ac0.a.h(str);
        return z11 ? this.f58423p.get(strH) : this.f58421k.get(strH);
    }

    @Override // com.tplink.iot.viewmodel.home.HomeBaseViewModel
    public boolean r(LocalDeviceBean localDeviceBean) {
        return this.f58323c.u0(localDeviceBean.u(), localDeviceBean.r(), localDeviceBean.i());
    }

    @Override // com.tplink.iot.viewmodel.home.HomeBaseViewModel
    public boolean s(HomeGroupBean homeGroupBean) {
        return this.f58323c.v0(homeGroupBean.g());
    }

    @Override // com.tplink.iot.viewmodel.home.HomeBaseViewModel
    public void u() {
        V();
        this.f58427v.postValue(T());
    }

    @Override // com.tplink.iot.viewmodel.home.HomeBaseViewModel
    protected void v(String str) {
        super.v(str);
        this.f58421k.remove(str);
    }

    @Override // com.tplink.iot.viewmodel.home.HomeBaseViewModel
    protected void w(List<BaseALIoTDevice> list) {
        if (list == null) {
            return;
        }
        for (BaseALIoTDevice baseALIoTDevice : list) {
            if (baseALIoTDevice.isKasa()) {
                this.f58430y.d(baseALIoTDevice.getDeviceId());
            }
        }
    }

    @Override // com.tplink.iot.viewmodel.home.HomeBaseViewModel
    protected void z(String str) {
        this.f58423p.remove(str);
    }
}
