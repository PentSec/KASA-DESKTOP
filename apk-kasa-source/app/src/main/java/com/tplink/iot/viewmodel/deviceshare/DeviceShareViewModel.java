package com.tplink.iot.viewmodel.deviceshare;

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
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.share.params.ShareBlacklistUpdateParams;
import com.tplink.cloud.bean.share.result.ShareBlacklistItemResult;
import com.tplink.cloud.define.CloudException;
import com.tplink.iot.cloud.bean.share.EnumDeviceShareRole;
import com.tplink.iot.cloud.bean.share.EnumDeviceShareStatus;
import com.tplink.iot.cloud.bean.share.params.DeviceShareActionListParams;
import com.tplink.iot.cloud.bean.share.params.DeviceShareListParams;
import com.tplink.iot.cloud.bean.share.params.DeviceShareParams;
import com.tplink.iot.cloud.bean.share.params.DeviceUsersParams;
import com.tplink.iot.cloud.bean.share.params.UserAccountBean;
import com.tplink.iot.cloud.bean.share.result.DeviceShareActionHandleListResult;
import com.tplink.iot.cloud.bean.share.result.DeviceShareActionHandleResult;
import com.tplink.iot.cloud.bean.share.result.ShareDeviceResult;
import com.tplink.iot.model.deviceshare.DeviceShareManager;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libcloud.bean.ShareBlacklistCacheBean;
import com.tplink.libcloud.repository.TCDeviceRepository;
import com.tplink.libcommonapi.HomeRepository;
import com.tplink.libiotcloud.bean.TCDeviceUserInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.ICEDataFromCloudPCResult;
import com.tplink.libtpnetwork.IoTNetwork.repository.DeviceShareRepository;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class DeviceShareViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private n7.b f58119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DeviceShareRepository f58120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TCDeviceRepository f58121c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TPIoTClientManager f58122d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private DeviceShareManager f58123e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private HomeRepository f58124f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private MediatorLiveData<List<BaseALIoTDevice>> f58125g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private MutableLiveData<zy.n<Void>> f58126i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private MutableLiveData<List<ShareDeviceResult>> f58127k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private MutableLiveData<zy.n<String>> f58128o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private MutableLiveData<zy.n<String>> f58129p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private MutableLiveData<zy.n<CloudResult<Void>>> f58130q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private MutableLiveData<zy.n<Void>> f58131r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private MediatorLiveData<List<ShareBlacklistItemResult>> f58132s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private MutableLiveData<zy.n<Void>> f58133v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private MutableLiveData<zy.n<Void>> f58134w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private MutableLiveData<Boolean> f58135x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private MutableLiveData<zy.n<CloudResult<Void>>> f58136y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f58137z;

    class a implements df0.g<Throwable> {
        a() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            DeviceShareViewModel.this.f58135x.postValue(Boolean.TRUE);
            com.tplink.iot.viewmodel.home.g.g().p(null);
        }
    }

    class b implements df0.g<List<ShareDeviceResult>> {
        b() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(List<ShareDeviceResult> list) throws Exception {
            DeviceShareViewModel.this.l0(list);
            DeviceShareViewModel.this.f58127k.postValue(list);
            com.tplink.iot.viewmodel.home.g.g().p(list);
        }
    }

    class c implements df0.g<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f58140a;

        c(String str) {
            this.f58140a = str;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            DeviceShareViewModel.this.f58128o.postValue(new zy.n(1, this.f58140a));
        }
    }

    class d implements df0.g<Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f58142a;

        d(String str) {
            this.f58142a = str;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Integer num) throws Exception {
            if (num.intValue() == 0) {
                DeviceShareViewModel.this.f58128o.postValue(new zy.n(0, this.f58142a));
            } else {
                DeviceShareViewModel.this.f58128o.postValue(new zy.n(num.intValue(), this.f58142a));
            }
        }
    }

    class e implements df0.g<List<ShareBlacklistItemResult>> {
        e() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(List<ShareBlacklistItemResult> list) throws Exception {
            DeviceShareViewModel.this.n0(list);
        }
    }

    class f implements df0.g<Throwable> {
        f() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            DeviceShareViewModel.this.f58133v.postValue(new zy.n(th2 instanceof CloudException ? ((CloudException) th2).getErrCode() : 1, null));
        }
    }

    class g implements df0.g<Boolean> {
        g() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            DeviceShareViewModel.this.f58133v.postValue(new zy.n(0, null));
            DeviceShareViewModel.this.L();
        }
    }

    class h implements df0.g<Throwable> {
        h() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            DeviceShareViewModel.this.f58134w.postValue(new zy.n(1, null));
        }
    }

    class i implements df0.g<Boolean> {
        i() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            DeviceShareViewModel.this.f58134w.postValue(new zy.n(0, null));
        }
    }

    class j implements Observer<List<BaseALIoTDevice>> {
        j() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<BaseALIoTDevice> list) {
            DeviceShareViewModel.this.f58125g.postValue(DeviceShareViewModel.this.I(list));
        }
    }

    class k implements Observer<List<ShareBlacklistItemResult>> {
        k() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<ShareBlacklistItemResult> list) {
            DeviceShareViewModel.this.f58132s.postValue(list);
        }
    }

    class l implements df0.a {
        l() {
        }

        @Override // df0.a
        public void run() throws Exception {
            DeviceShareViewModel.this.f58131r.postValue(new zy.n(0, null));
        }
    }

    class m implements df0.g<Throwable> {
        m() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            if (th2 instanceof CloudException) {
                DeviceShareViewModel.this.f58131r.postValue(new zy.n(((CloudException) th2).getErrCode(), null));
            } else {
                DeviceShareViewModel.this.f58131r.postValue(new zy.n(1, null));
            }
        }
    }

    class n implements df0.g<Throwable> {
        n() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            if (th2 instanceof CloudException) {
                DeviceShareViewModel.this.f58136y.postValue(new zy.n(((CloudException) th2).getErrCode(), null));
            } else {
                DeviceShareViewModel.this.f58136y.postValue(new zy.n(1, null));
            }
        }
    }

    class o implements df0.a {
        o() {
        }

        @Override // df0.a
        public void run() throws Exception {
            DeviceShareViewModel.this.f58136y.postValue(new zy.n(0, null));
        }
    }

    class p implements df0.g<Throwable> {
        p() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            if (th2 instanceof CloudException) {
                DeviceShareViewModel.this.f58129p.postValue(new zy.n(((CloudException) th2).getErrCode(), null));
            } else {
                DeviceShareViewModel.this.f58129p.postValue(new zy.n(1, null));
            }
        }
    }

    class q implements df0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f58156a;

        q(String str) {
            this.f58156a = str;
        }

        @Override // df0.a
        public void run() throws Exception {
            DeviceShareViewModel.this.f58129p.postValue(new zy.n(0, this.f58156a));
        }
    }

    class r implements df0.g<Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DeviceShareListParams f58158a;

        r(DeviceShareListParams deviceShareListParams) {
            this.f58158a = deviceShareListParams;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Integer num) throws Exception {
            if (num == null || num.intValue() != 0) {
                DeviceShareViewModel.this.f58126i.postValue(new zy.n(num != null ? num.intValue() : 1, null));
                return;
            }
            List<DeviceShareParams> shareList = this.f58158a.getShareList();
            if (shareList != null && !shareList.isEmpty()) {
                DeviceShareParams deviceShareParams = shareList.get(0);
                TCDeviceUserInfoBean tCDeviceUserInfoBean = new TCDeviceUserInfoBean();
                tCDeviceUserInfoBean.setCloudUserName(deviceShareParams.getSharerUserName());
                DeviceShareViewModel.this.m0(tCDeviceUserInfoBean);
            }
            DeviceShareViewModel.this.f58126i.postValue(new zy.n(0, null));
        }
    }

    public DeviceShareViewModel(@NonNull Application application) {
        super(application);
        this.f58125g = new MediatorLiveData<>();
        this.f58126i = new MutableLiveData<>();
        this.f58127k = new MutableLiveData<>();
        this.f58128o = new MutableLiveData<>();
        this.f58129p = new MutableLiveData<>();
        this.f58130q = new MutableLiveData<>();
        this.f58131r = new MutableLiveData<>();
        this.f58132s = new MediatorLiveData<>();
        this.f58133v = new MutableLiveData<>();
        this.f58134w = new MutableLiveData<>();
        this.f58135x = new MutableLiveData<>();
        this.f58136y = new MutableLiveData<>();
        this.f58137z = 0;
        zp.a aVarG = u10.a.g();
        this.f58119a = aVarG;
        p7.b bVarC = s7.b.c(aVarG);
        this.f58122d = (TPIoTClientManager) bVarC.a(TPIoTClientManager.class);
        this.f58120b = (DeviceShareRepository) bVarC.a(DeviceShareRepository.class);
        this.f58123e = (DeviceShareManager) bVarC.a(DeviceShareManager.class);
        this.f58121c = (TCDeviceRepository) bVarC.a(TCDeviceRepository.class);
        this.f58124f = (HomeRepository) bVarC.a(HomeRepository.class);
        this.f58125g.addSource(this.f58122d.Q0(), new j());
        this.f58132s.addSource(this.f58121c.L(), new k());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<BaseALIoTDevice> I(List<BaseALIoTDevice> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            for (BaseALIoTDevice baseALIoTDevice : list) {
                if (!baseALIoTDevice.isKasa()) {
                    arrayList.add(baseALIoTDevice);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer c0(DeviceShareActionListParams deviceShareActionListParams, DeviceShareActionHandleListResult deviceShareActionHandleListResult) throws Exception {
        ICEDataFromCloudPCResult iCEDataFromCloudPCResult;
        deviceShareActionHandleListResult.getHandleList();
        List<DeviceShareActionHandleResult> failList = deviceShareActionHandleListResult.getFailList();
        int iIntValue = 0;
        String shareId = (deviceShareActionListParams.getShareList() == null || deviceShareActionListParams.getShareList().isEmpty()) ? null : deviceShareActionListParams.getShareList().get(0).getShareId();
        if (failList != null && !failList.isEmpty()) {
            DeviceShareActionHandleResult deviceShareActionHandleResult = failList.get(0);
            if (deviceShareActionHandleResult.getCode() == null) {
                iIntValue = -1;
            } else {
                iIntValue = deviceShareActionHandleResult.getCode().intValue();
                if (iIntValue == 12301 && (iCEDataFromCloudPCResult = (ICEDataFromCloudPCResult) xc0.b.a(deviceShareActionHandleResult.getData(), ICEDataFromCloudPCResult.class)) != null) {
                    iIntValue = iCEDataFromCloudPCResult.getCodeFromPC();
                }
            }
        }
        if (iIntValue == 0 || iIntValue == -27001) {
            j0(shareId);
        }
        M();
        h0();
        return Integer.valueOf(iIntValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d0() throws Exception {
        this.f58120b.q().L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e0(Long l11) throws Exception {
        g0();
    }

    private void h0() {
        ze0.q.f1(1200L, TimeUnit.MILLISECONDS).o0(jf0.a.c()).G(new df0.g() { // from class: jy.c
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f80346a.e0((Long) obj);
            }
        }).L0();
    }

    private void j0(String str) {
        List<ShareDeviceResult> value;
        if (TextUtils.isEmpty(str) || (value = this.f58127k.getValue()) == null || value.isEmpty()) {
            return;
        }
        Iterator<ShareDeviceResult> it = value.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            } else if (TextUtils.equals(it.next().getShareId(), str)) {
                it.remove();
                break;
            }
        }
        this.f58127k.postValue(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l0(List<ShareDeviceResult> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        HashMap map = new HashMap();
        for (ShareDeviceResult shareDeviceResult : list) {
            if (map.get(shareDeviceResult.getOwnerUsername()) == null) {
                ShareBlacklistCacheBean shareBlacklistCacheBean = new ShareBlacklistCacheBean();
                if (!TextUtils.isEmpty(shareDeviceResult.getShareCreatedTime())) {
                    shareBlacklistCacheBean.setTimeStamp(Long.parseLong(shareDeviceResult.getShareCreatedTime()));
                }
                shareBlacklistCacheBean.setEmail(shareDeviceResult.getOwnerUsername());
                shareBlacklistCacheBean.setNickname(shareDeviceResult.getOwnerNickname());
                map.put(shareBlacklistCacheBean.getEmail(), shareBlacklistCacheBean);
            }
        }
        List<ShareBlacklistCacheBean> listF = this.f58123e.f();
        if (listF != null && !listF.isEmpty()) {
            for (ShareBlacklistCacheBean shareBlacklistCacheBean2 : listF) {
                ShareBlacklistCacheBean shareBlacklistCacheBean3 = (ShareBlacklistCacheBean) map.get(shareBlacklistCacheBean2.getEmail());
                if (shareBlacklistCacheBean3 == null || shareBlacklistCacheBean3.getTimeStamp() < shareBlacklistCacheBean2.getTimeStamp()) {
                    map.put(shareBlacklistCacheBean2.getEmail(), shareBlacklistCacheBean2);
                }
            }
        }
        ArrayList arrayList = new ArrayList(map.values());
        Collections.sort(arrayList);
        map.clear();
        this.f58123e.j(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n0(List<ShareBlacklistItemResult> list) {
        this.f58123e.k(list);
    }

    public void H(String str) {
        ShareBlacklistUpdateParams shareBlacklistUpdateParams = new ShareBlacklistUpdateParams();
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        shareBlacklistUpdateParams.setBlackList(arrayList);
        this.f58121c.s(shareBlacklistUpdateParams).G(new g()).E(new f()).L0();
    }

    public MutableLiveData<zy.n<String>> J() {
        return this.f58129p;
    }

    public MutableLiveData<zy.n<Void>> K() {
        return this.f58133v;
    }

    public void L() {
        this.f58121c.y().G(new e()).L0();
    }

    public void M() {
        this.f58120b.r(EnumDeviceShareStatus.READY.name(), EnumDeviceShareRole.SHARER.getName(), null).G(new b()).E(new a()).L0();
    }

    public List<ShareBlacklistCacheBean> N() {
        boolean z11;
        List<ShareBlacklistCacheBean> listF = this.f58123e.f();
        List<ShareBlacklistItemResult> listK = this.f58121c.K();
        if (listF == null || listF.isEmpty() || listK == null || listK.isEmpty()) {
            return listF;
        }
        ArrayList arrayList = new ArrayList();
        for (ShareBlacklistCacheBean shareBlacklistCacheBean : listF) {
            Iterator<ShareBlacklistItemResult> it = listK.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z11 = false;
                    break;
                }
                if (TextUtils.equals(shareBlacklistCacheBean.getEmail(), it.next().getEmail())) {
                    z11 = true;
                    break;
                }
            }
            if (!z11) {
                arrayList.add(shareBlacklistCacheBean);
            }
        }
        return arrayList;
    }

    public List<TCDeviceUserInfoBean> O() {
        return this.f58123e.e();
    }

    public void P(String str, boolean z11) {
        this.f58120b.v(str, z11).L0();
    }

    public void Q() {
        List<BaseALIoTDevice> value = this.f58122d.Q0().getValue();
        ArrayList arrayList = new ArrayList();
        if (value != null && !value.isEmpty()) {
            for (BaseALIoTDevice baseALIoTDevice : value) {
                if (baseALIoTDevice.isHasThingOrCloudDevice()) {
                    arrayList.add(baseALIoTDevice);
                }
            }
        }
        this.f58120b.w(arrayList).L0();
    }

    public void R(List<BaseALIoTDevice> list) {
        this.f58120b.w(list).E(new m()).B(new l()).L0();
    }

    public MutableLiveData<zy.n<Void>> S() {
        return this.f58131r;
    }

    public MutableLiveData<zy.n<String>> T() {
        return this.f58128o;
    }

    public MediatorLiveData<List<BaseALIoTDevice>> U() {
        return this.f58125g;
    }

    public MutableLiveData<zy.n<Void>> V() {
        return this.f58126i;
    }

    public LiveData<Boolean> W() {
        return this.f58135x;
    }

    public MutableLiveData<zy.n<Void>> X() {
        return this.f58134w;
    }

    public MutableLiveData<zy.n<CloudResult<Void>>> Y() {
        return this.f58136y;
    }

    public MutableLiveData<List<ShareBlacklistItemResult>> Z() {
        return this.f58132s;
    }

    public MutableLiveData<List<ShareDeviceResult>> a0() {
        return this.f58127k;
    }

    public void b0(final DeviceShareActionListParams deviceShareActionListParams, String str, String str2) {
        this.f58120b.y(deviceShareActionListParams).i0(new df0.l() { // from class: jy.b
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f80344a.c0(deviceShareActionListParams, (DeviceShareActionHandleListResult) obj);
            }
        }).G(new d(str)).E(new c(str)).L0();
    }

    public void f0(DeviceShareListParams deviceShareListParams) {
        this.f58120b.E(deviceShareListParams).G(new r(deviceShareListParams)).L0();
    }

    @SuppressLint({"CheckResult"})
    public void g0() {
        this.f58122d.F2(com.tplink.libbaseui.base.core.h.b(), wb0.b.i(getApplication()) && wb0.b.h(getApplication())).A(new df0.a() { // from class: jy.a
            @Override // df0.a
            public final void run() throws Exception {
                this.f80343a.d0();
            }
        }).L0();
    }

    public void i0(String str, List<String> list, boolean z11) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (String str2 : list) {
                UserAccountBean userAccountBean = new UserAccountBean();
                userAccountBean.setUserAccount(str2);
                arrayList.add(userAccountBean);
            }
        }
        this.f58120b.o(str, new DeviceUsersParams(this.f58119a.e().getCloudUserName(), arrayList, z11)).l(new o()).m(new n()).C();
    }

    public void k0(String str) {
        ShareBlacklistUpdateParams shareBlacklistUpdateParams = new ShareBlacklistUpdateParams();
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        shareBlacklistUpdateParams.setBlackList(arrayList);
        this.f58121c.R(shareBlacklistUpdateParams).G(new i()).E(new h()).L0();
    }

    public void m0(TCDeviceUserInfoBean tCDeviceUserInfoBean) {
        this.f58123e.i(tCDeviceUserInfoBean);
    }

    public void o0(List<TCDeviceUserInfoBean> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (TCDeviceUserInfoBean tCDeviceUserInfoBean : list) {
            ShareBlacklistItemResult shareBlacklistItemResult = new ShareBlacklistItemResult();
            shareBlacklistItemResult.setNickname(tCDeviceUserInfoBean.getNickname());
            shareBlacklistItemResult.setAvatarUrl(tCDeviceUserInfoBean.getAvatarUrl());
            arrayList.add(shareBlacklistItemResult);
        }
        n0(arrayList);
    }

    public void p0(List<TCDeviceUserInfoBean> list) {
        this.f58123e.l(list);
    }

    public void r(String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        this.f58124f.g(arrayList).l(new q(str)).m(new p()).C();
    }
}
