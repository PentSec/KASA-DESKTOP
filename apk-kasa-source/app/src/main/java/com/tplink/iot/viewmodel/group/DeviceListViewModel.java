package com.tplink.iot.viewmodel.group;

import android.annotation.SuppressLint;
import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.iot.cloud.bean.group.common.GroupThingsInfo;
import com.tplink.iot.cloud.exception.IoTCloudException;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.repository.GroupRepository;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class DeviceListViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TPIoTClientManager f58219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private GroupRepository f58220b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MediatorLiveData<List<GroupInfo>> f58221c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MediatorLiveData<Boolean> f58222d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private MediatorLiveData<Integer> f58223e;

    class a implements Observer<List<GroupInfo>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<GroupInfo> list) {
            DeviceListViewModel.this.f58221c.postValue(list);
        }
    }

    class b implements df0.a {
        b() {
        }

        @Override // df0.a
        public void run() throws Exception {
            DeviceListViewModel.this.f58222d.postValue(Boolean.TRUE);
        }
    }

    class c implements df0.g<Throwable> {
        c() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            DeviceListViewModel.this.f58222d.postValue(Boolean.FALSE);
        }
    }

    class d implements df0.a {
        d() {
        }

        @Override // df0.a
        public void run() throws Exception {
            DeviceListViewModel.this.f58223e.postValue(0);
        }
    }

    class e implements df0.g<Throwable> {
        e() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            if ((th2 instanceof IoTCloudException) && ((IoTCloudException) th2).getCode() == 15017) {
                DeviceListViewModel.this.f58223e.postValue(15017);
            } else {
                DeviceListViewModel.this.f58223e.postValue(1);
            }
        }
    }

    public DeviceListViewModel(@NonNull Application application) {
        super(application);
        this.f58221c = new MediatorLiveData<>();
        this.f58222d = new MediatorLiveData<>();
        this.f58223e = new MediatorLiveData<>();
        zp.a aVarG = u10.a.g();
        this.f58219a = (TPIoTClientManager) s7.b.a(aVarG, TPIoTClientManager.class);
        GroupRepository groupRepository = (GroupRepository) s7.b.a(aVarG, GroupRepository.class);
        this.f58220b = groupRepository;
        this.f58221c.addSource(groupRepository.J(), new a());
    }

    private BaseALIoTDevice u(String str) {
        return this.f58219a.s1(ac0.a.h(str));
    }

    @SuppressLint({"CheckResult"})
    public void A(String str, List<String> list) {
        this.f58220b.B(str, list).E(new b(), new c());
    }

    @SuppressLint({"CheckResult"})
    public void r(String str, List<GroupThingsInfo> list) {
        this.f58220b.u(str, list).E(new d(), new e());
    }

    public MediatorLiveData<Integer> s() {
        return this.f58223e;
    }

    public List<BaseALIoTDevice> t() {
        return this.f58219a.Q0().getValue();
    }

    public MediatorLiveData<Boolean> v() {
        return this.f58222d;
    }

    public int w(GroupInfo groupInfo) {
        BaseALIoTDevice baseALIoTDeviceS1;
        if (groupInfo == null) {
            return 0;
        }
        ArrayList arrayList = new ArrayList();
        List<String> thingNames = groupInfo.getThingNames();
        if (thingNames != null) {
            for (String str : thingNames) {
                if (!TextUtils.isEmpty(str) && (baseALIoTDeviceS1 = this.f58219a.s1(ac0.a.h(str))) != null) {
                    arrayList.add(baseALIoTDeviceS1);
                }
            }
        }
        return arrayList.size();
    }

    public MediatorLiveData<List<GroupInfo>> y() {
        return this.f58221c;
    }

    public List<BaseALIoTDevice> z(List<String> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                BaseALIoTDevice baseALIoTDeviceU = u(it.next());
                if (baseALIoTDeviceU != null) {
                    arrayList.add(baseALIoTDeviceU);
                }
            }
        }
        return arrayList;
    }
}
