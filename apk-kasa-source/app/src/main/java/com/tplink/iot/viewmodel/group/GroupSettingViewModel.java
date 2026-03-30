package com.tplink.iot.viewmodel.group;

import android.annotation.SuppressLint;
import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.libcloud.utils.SingleLiveEvent;
import com.tplink.libcommonapi.HomeRepository;
import com.tplink.libiotcloud.bean.familymanager.RoomBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.group.GroupPresetBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.ChildProtectionBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.FrostProtectionBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.NightModeInfo;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.ScreenSettingBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.ShutdownInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.repository.GroupRepository;
import com.tplink.libtpnetwork.IoTNetwork.repository.SingleGroupRepository;
import java.util.List;
import zy.n;

/* JADX INFO: loaded from: classes5.dex */
public class GroupSettingViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HomeRepository f58272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private GroupRepository f58273b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SingleGroupRepository f58274c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MediatorLiveData<List<GroupInfo>> f58275d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private MutableLiveData<n<Void>> f58276e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private SingleLiveEvent<Boolean> f58277f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private MediatorLiveData<n<RoomBean>> f58278g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private MutableLiveData<Boolean> f58279i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private MutableLiveData<Boolean> f58280k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private MutableLiveData<Boolean> f58281o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private MediatorLiveData<ChildProtectionBean> f58282p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private MediatorLiveData<FrostProtectionBean> f58283q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private MediatorLiveData<NightModeInfo> f58284r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private MediatorLiveData<NightModeInfo> f58285s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private MediatorLiveData<ScreenSettingBean> f58286v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private MediatorLiveData<ShutdownInfoBean> f58287w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private MediatorLiveData<List<String>> f58288x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private MediatorLiveData<r10.b<Boolean>> f58289y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private io.reactivex.disposables.b f58290z;

    class a implements df0.a {
        a() {
        }

        @Override // df0.a
        public void run() throws Exception {
            GroupSettingViewModel.this.f58280k.postValue(Boolean.TRUE);
        }
    }

    class b implements df0.g<Throwable> {
        b() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            GroupSettingViewModel.this.f58280k.postValue(Boolean.FALSE);
        }
    }

    class c implements df0.a {
        c() {
        }

        @Override // df0.a
        public void run() throws Exception {
            GroupSettingViewModel.this.f58279i.postValue(Boolean.TRUE);
        }
    }

    class d implements df0.g<Throwable> {
        d() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            GroupSettingViewModel.this.f58279i.postValue(Boolean.FALSE);
        }
    }

    class e implements Observer<List<GroupInfo>> {
        e() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<GroupInfo> list) {
            GroupSettingViewModel.this.f58275d.postValue(list);
        }
    }

    class f implements Observer<ChildProtectionBean> {
        f() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(ChildProtectionBean childProtectionBean) {
            GroupSettingViewModel.this.f58282p.postValue(childProtectionBean);
        }
    }

    class g implements Observer<FrostProtectionBean> {
        g() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(FrostProtectionBean frostProtectionBean) {
            GroupSettingViewModel.this.f58283q.postValue(frostProtectionBean);
        }
    }

    class h implements Observer<NightModeInfo> {
        h() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(NightModeInfo nightModeInfo) {
            GroupSettingViewModel.this.f58284r.postValue(nightModeInfo);
        }
    }

    class i implements Observer<NightModeInfo> {
        i() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(NightModeInfo nightModeInfo) {
            GroupSettingViewModel.this.f58285s.postValue(nightModeInfo);
        }
    }

    class j implements Observer<ScreenSettingBean> {
        j() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(ScreenSettingBean screenSettingBean) {
            GroupSettingViewModel.this.f58286v.postValue(screenSettingBean);
        }
    }

    class k implements Observer<ShutdownInfoBean> {
        k() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(ShutdownInfoBean shutdownInfoBean) {
            GroupSettingViewModel.this.f58287w.postValue(shutdownInfoBean);
        }
    }

    class l implements Observer<p20.a<List<String>>> {
        l() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(p20.a<List<String>> aVar) {
            if (aVar.b()) {
                return;
            }
            GroupSettingViewModel.this.f58288x.postValue(aVar.a());
        }
    }

    class m implements Observer<Boolean> {
        m() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            if (bool != null) {
                GroupSettingViewModel.this.f58289y.postValue(new r10.b(bool));
            }
        }
    }

    public GroupSettingViewModel(@NonNull Application application) {
        super(application);
        this.f58275d = new MediatorLiveData<>();
        this.f58276e = new MutableLiveData<>();
        this.f58277f = new SingleLiveEvent<>();
        this.f58278g = new MediatorLiveData<>();
        this.f58279i = new MutableLiveData<>();
        this.f58280k = new MutableLiveData<>();
        this.f58281o = new MutableLiveData<>();
        this.f58282p = new MediatorLiveData<>();
        this.f58283q = new MediatorLiveData<>();
        this.f58284r = new MediatorLiveData<>();
        this.f58285s = new MediatorLiveData<>();
        this.f58286v = new MediatorLiveData<>();
        this.f58287w = new MediatorLiveData<>();
        this.f58288x = new MediatorLiveData<>();
        this.f58289y = new MediatorLiveData<>();
        zp.a aVarG = u10.a.g();
        this.f58272a = (HomeRepository) s7.b.a(aVarG, HomeRepository.class);
        GroupRepository groupRepository = (GroupRepository) s7.b.a(aVarG, GroupRepository.class);
        this.f58273b = groupRepository;
        this.f58275d.addSource(groupRepository.J(), new e());
    }

    public void A() {
        io.reactivex.disposables.b bVar = this.f58290z;
        if (bVar == null || bVar.isDisposed()) {
            return;
        }
        this.f58290z.dispose();
    }

    @SuppressLint({"CheckResult"})
    public void B(String str) {
        this.f58273b.z(str).E(new c(), new d());
    }

    public MediatorLiveData<ChildProtectionBean> C() {
        return this.f58282p;
    }

    public MutableLiveData<Boolean> D() {
        return this.f58279i;
    }

    public MediatorLiveData<NightModeInfo> E() {
        return this.f58285s;
    }

    public MediatorLiveData<FrostProtectionBean> F() {
        return this.f58283q;
    }

    public void G(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f58273b.I(str).L0();
    }

    public GroupInfo H(List<GroupInfo> list, String str) {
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

    public MediatorLiveData<List<GroupInfo>> I() {
        return this.f58275d;
    }

    public MediatorLiveData<NightModeInfo> J() {
        return this.f58284r;
    }

    public String K(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        GroupInfo groupInfoH = this.f58273b.H(str);
        String name = groupInfoH != null ? groupInfoH.getName() : null;
        return name == null ? "" : name;
    }

    public MediatorLiveData<ScreenSettingBean> L() {
        return this.f58286v;
    }

    public MediatorLiveData<ShutdownInfoBean> M() {
        return this.f58287w;
    }

    public MediatorLiveData<List<String>> N() {
        return this.f58288x;
    }

    public void O(String str) {
        this.f58274c.M(str).C();
    }

    public void P(String str) {
        this.f58274c.P(str).C();
    }

    public void Q(String str) {
        this.f58274c.Q(str).C();
    }

    public void R(String str) {
        this.f58274c.R(str).C();
    }

    public void S(String str) {
        this.f58274c.F(str).C();
    }

    public LiveData<n<Void>> T() {
        return this.f58276e;
    }

    public MutableLiveData<Boolean> U() {
        return this.f58280k;
    }

    @SuppressLint({"CheckResult"})
    public void V(String str, String str2) {
        this.f58273b.u0(str, str2).E(new a(), new b());
    }

    public void W(String str, List<Integer> list) {
        GroupPresetBean groupPresetBean = new GroupPresetBean();
        groupPresetBean.setBrightness(list);
        this.f58273b.v0(str, xc0.b.j(groupPresetBean)).C();
    }

    public void X(NightModeInfo nightModeInfo) {
        this.f58285s.postValue(nightModeInfo);
    }

    public void Y(String str) {
        SingleGroupRepository singleGroupRepositoryO = this.f58273b.O(str);
        this.f58274c = singleGroupRepositoryO;
        this.f58282p.removeSource(singleGroupRepositoryO.z());
        this.f58282p.addSource(this.f58274c.z(), new f());
        this.f58283q.removeSource(this.f58274c.C());
        this.f58283q.addSource(this.f58274c.C(), new g());
        this.f58284r.removeSource(this.f58274c.D());
        this.f58284r.addSource(this.f58274c.D(), new h());
        this.f58285s.removeSource(this.f58274c.B());
        this.f58285s.addSource(this.f58274c.B(), new i());
        this.f58286v.removeSource(this.f58274c.E());
        this.f58286v.addSource(this.f58274c.E(), new j());
        this.f58287w.removeSource(this.f58274c.G());
        this.f58287w.addSource(this.f58274c.G(), new k());
        this.f58288x.removeSource(this.f58274c.J());
        this.f58288x.addSource(this.f58274c.J(), new l());
        this.f58289y.removeSource(this.f58274c.y());
        this.f58289y.addSource(this.f58274c.y(), new m());
    }

    public void Z(String str, boolean z11) {
        this.f58274c.Z(str, z11).C();
    }

    public void a0(List<String> list, boolean z11) {
        this.f58274c.a0(list, z11).C();
    }

    public void b0(String str, int i11, String str2) {
        this.f58274c.b0(str, i11, str2).C();
    }

    public void c0(List<String> list, int i11, String str) {
        this.f58274c.c0(list, i11, str).C();
    }

    public void d0(String str, NightModeInfo nightModeInfo) {
        this.f58274c.d0(str, nightModeInfo).C();
    }

    public void e0(List<String> list, NightModeInfo nightModeInfo) {
        this.f58274c.e0(list, nightModeInfo).C();
    }

    public void f0(String str, ScreenSettingBean screenSettingBean) {
        this.f58274c.f0(str, screenSettingBean).C();
    }

    public void g0(List<String> list, ScreenSettingBean screenSettingBean) {
        this.f58274c.g0(list, screenSettingBean).C();
    }

    public void h0(String str, ShutdownInfoBean shutdownInfoBean) {
        this.f58274c.X(str, shutdownInfoBean).C();
    }

    public void i0(List<String> list, ShutdownInfoBean shutdownInfoBean) {
        this.f58274c.Y(list, shutdownInfoBean).C();
    }

    public void j0(String str) {
        this.f58290z = this.f58274c.h0(str).C();
    }

    public void k0(List<String> list) {
        this.f58290z = this.f58274c.i0(list).C();
    }
}
