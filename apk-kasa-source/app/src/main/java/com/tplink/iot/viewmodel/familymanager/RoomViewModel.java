package com.tplink.iot.viewmodel.familymanager;

import android.annotation.SuppressLint;
import android.app.Application;
import android.text.TextUtils;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.Utils.o;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.iot.cloud.exception.IoTCloudException;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libcloud.utils.SingleLiveEvent;
import com.tplink.libiotcloud.bean.familymanager.DeviceBean;
import com.tplink.libiotcloud.bean.familymanager.FamilyBean;
import com.tplink.libiotcloud.bean.familymanager.RoomBean;
import com.tplink.libiotcloud.repository.FamilyDataManager;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.repository.FamilyManagerRepository;
import com.tplink.libtpnetwork.IoTNetwork.repository.GroupRepository;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class RoomViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private FamilyManagerRepository f58173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private GroupRepository f58174b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SingleLiveEvent<Boolean> f58175c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private SingleLiveEvent<Boolean> f58176d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SingleLiveEvent<Boolean> f58177e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private SingleLiveEvent<RoomBean> f58178f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private SingleLiveEvent<Integer> f58179g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private MediatorLiveData<List<BaseALIoTDevice>> f58180i;

    class a implements df0.g<Throwable> {
        a() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            RoomViewModel.this.f58176d.postValue(Boolean.FALSE);
        }
    }

    class b implements df0.g<Throwable> {
        b() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) {
            if ((th2 instanceof IoTCloudException) && ((IoTCloudException) th2).getCode() == 15009) {
                RoomViewModel.this.f58179g.postValue(15009);
            } else {
                RoomViewModel.this.f58178f.postValue(null);
            }
        }
    }

    class c implements df0.g<RoomBean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f58183a;

        c(boolean z11) {
            this.f58183a = z11;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(RoomBean roomBean) throws Exception {
            if (this.f58183a) {
                FamilyDataManager familyDataManager = FamilyDataManager.INSTANCE;
                familyDataManager.addRoom(roomBean);
                familyDataManager.updateCurRoomBean(roomBean);
            } else {
                FamilyDataManager familyDataManager2 = FamilyDataManager.INSTANCE;
                RoomBean curRoombean = familyDataManager2.getCurRoombean();
                curRoombean.setRoomName(roomBean.getRoomName());
                familyDataManager2.updateCurRoomBean(curRoombean);
            }
            RoomViewModel.this.f58178f.postValue(roomBean);
        }
    }

    class d implements df0.g<Throwable> {
        d() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) {
            RoomViewModel.this.f58175c.postValue(Boolean.FALSE);
        }
    }

    class e implements df0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f58186a;

        e(String str) {
            this.f58186a = str;
        }

        @Override // df0.a
        public void run() {
            FamilyDataManager.INSTANCE.deleteRoomById(this.f58186a);
            RoomViewModel.this.f58175c.postValue(Boolean.TRUE);
        }
    }

    class f implements df0.g<Throwable> {
        f() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) {
            RoomViewModel.this.f58176d.postValue(Boolean.FALSE);
        }
    }

    class g implements df0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f58189a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f58190b;

        g(String str, List list) {
            this.f58189a = str;
            this.f58190b = list;
        }

        @Override // df0.a
        public void run() {
            if (this.f58189a.isEmpty()) {
                FamilyDataManager.INSTANCE.deleteCurRoomBeanDevice(this.f58190b);
            } else {
                FamilyDataManager.INSTANCE.moveDevicesToTargetRoom(this.f58190b);
            }
            RoomViewModel.this.f58176d.postValue(Boolean.TRUE);
        }
    }

    class h implements df0.a {
        h() {
        }

        @Override // df0.a
        public void run() throws Exception {
            RoomViewModel.this.f58177e.postValue(Boolean.TRUE);
        }
    }

    class i implements df0.g<Throwable> {
        i() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            RoomViewModel.this.f58177e.postValue(Boolean.FALSE);
        }
    }

    class j implements df0.a {
        j() {
        }

        @Override // df0.a
        public void run() throws Exception {
            RoomViewModel.this.f58176d.postValue(Boolean.TRUE);
        }
    }

    public RoomViewModel(Application application) {
        super(application);
        this.f58175c = new SingleLiveEvent<>();
        this.f58176d = new SingleLiveEvent<>();
        this.f58177e = new SingleLiveEvent<>();
        this.f58178f = new SingleLiveEvent<>();
        this.f58179g = new SingleLiveEvent<>();
        this.f58180i = new MediatorLiveData<>();
        zp.a aVarG = u10.a.g();
        this.f58173a = (FamilyManagerRepository) s7.b.a(aVarG, FamilyManagerRepository.class);
        this.f58174b = (GroupRepository) s7.b.a(aVarG, GroupRepository.class);
        this.f58180i.addSource(((TPIoTClientManager) s7.b.a(aVarG, TPIoTClientManager.class)).Q0(), new Observer() { // from class: ky.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f81646a.H((List) obj);
            }
        });
    }

    private Map<String, List<BaseALIoTDevice>> A(List<BaseALIoTDevice> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (FamilyBean familyBean : FamilyDataManager.INSTANCE.getFamilyList()) {
            if (familyBean != null && familyBean.getFamilyId() != null) {
                arrayList.add(familyBean.getFamilyId());
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (BaseALIoTDevice baseALIoTDevice : list) {
            if (baseALIoTDevice != null && !baseALIoTDevice.isUserRoleTypeDevice() && !baseALIoTDevice.isSupportIoTCloud()) {
                arrayList2.add(baseALIoTDevice);
            }
        }
        if (arrayList2.isEmpty()) {
            return null;
        }
        HashMap map = new HashMap();
        map.put(getApplication().getString(R.string.smart_action_add_tasks_not_iot_device_coming_soon), arrayList2);
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H(List list) {
        this.f58180i.postValue(list);
    }

    private Map<String, mt.a> z(String str) {
        String roomId;
        Map<FamilyBean, List<DeviceBean>> familyDeviceMap;
        HashMap map = new HashMap();
        FamilyDataManager familyDataManager = FamilyDataManager.INSTANCE;
        RoomBean curRoombean = familyDataManager.getCurRoombean();
        if (curRoombean == null || (roomId = curRoombean.getRoomId()) == null || (familyDeviceMap = familyDataManager.getFamilyDeviceMap()) == null) {
            return null;
        }
        for (FamilyBean familyBean : familyDeviceMap.keySet()) {
            List<DeviceBean> list = familyDeviceMap.get(familyBean);
            if (list != null) {
                ArrayList arrayList = new ArrayList(list);
                for (DeviceBean deviceBean : list) {
                    if (roomId.equals(deviceBean.getRoomId())) {
                        arrayList.remove(deviceBean);
                    }
                }
                String familyName = (familyBean.getDefault() && TextUtils.isEmpty(familyBean.getFamilyName())) ? str : familyBean.getFamilyName();
                List<GroupInfo> listK = this.f58174b.K(familyBean.getFamilyId(), roomId);
                if (!arrayList.isEmpty() || !o.b(listK)) {
                    map.put(familyName, new mt.a(arrayList, listK));
                }
            }
        }
        return map;
    }

    public List<GroupInfo> B(String str) {
        return this.f58174b.M(str);
    }

    public LiveData<Boolean> C() {
        return this.f58176d;
    }

    public LiveData<Integer> D() {
        return this.f58179g;
    }

    public SingleLiveEvent<Boolean> E() {
        return this.f58177e;
    }

    public LiveData<RoomBean> F() {
        return this.f58178f;
    }

    public boolean G(FamilyBean familyBean) {
        return this.f58174b.P(familyBean);
    }

    public void I(String str, String str2, List<DeviceBean> list) {
        this.f58173a.n1(str, str2, list).u(bf0.a.a()).l(new g(str2, list)).m(new f()).C();
    }

    @SuppressLint({"CheckResult"})
    public void J(String str, String str2, List<String> list) {
        this.f58174b.s0(list, str, str2).u(bf0.a.a()).E(new j(), new a());
    }

    @SuppressLint({"CheckResult"})
    public void K(String str, String str2, List<String> list) {
        this.f58174b.s0(list, str, str2).u(bf0.a.a()).C();
    }

    @SuppressLint({"CheckResult"})
    public void L(String str, String str2) {
        this.f58174b.w0(str, str2).E(new h(), new i());
    }

    public void M(String str, String str2, String str3, boolean z11) {
        if (str == null || str3 == null) {
            this.f58178f.postValue(null);
        }
        this.f58173a.z1(str, str2, str3, z11).o0(bf0.a.a()).G(new c(z11)).E(new b()).L0();
    }

    public void u(List<BaseALIoTDevice> list, Map<String, mt.a> map, Map<String, List<BaseALIoTDevice>> map2) {
        Map<String, List<BaseALIoTDevice>> mapA;
        if (map != null) {
            map.clear();
        } else {
            map = new HashMap<>();
        }
        if (map2 != null) {
            map2.clear();
        } else {
            map2 = new HashMap<>();
        }
        Map<String, mt.a> mapZ = z(getApplication().getResources().getString(R.string.home_default_family));
        if (mapZ != null) {
            map.putAll(mapZ);
        }
        if (m.i() || (mapA = A(list)) == null) {
            return;
        }
        map2.putAll(mapA);
    }

    public void v(String str, String str2) {
        if (str == null || str2 == null) {
            this.f58175c.postValue(Boolean.FALSE);
        } else {
            this.f58173a.V(str, str2).u(bf0.a.a()).l(new e(str2)).m(new d()).C();
        }
    }

    public MutableLiveData<List<BaseALIoTDevice>> w() {
        return this.f58180i;
    }

    public LiveData<Boolean> y() {
        return this.f58175c;
    }
}
