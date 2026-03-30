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
import com.tplink.iot.viewmodel.home.j;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.repository.GroupRepository;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class GroupListViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TPIoTClientManager f58256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private GroupRepository f58257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MediatorLiveData<List<GroupInfo>> f58258c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MediatorLiveData<Boolean> f58259d;

    class a implements Observer<List<GroupInfo>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<GroupInfo> list) {
            GroupListViewModel.this.f58258c.postValue(list);
        }
    }

    class b implements df0.a {
        b() {
        }

        @Override // df0.a
        public void run() throws Exception {
            GroupListViewModel.this.f58259d.postValue(Boolean.TRUE);
        }
    }

    class c implements df0.g<Throwable> {
        c() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            GroupListViewModel.this.f58259d.postValue(Boolean.FALSE);
        }
    }

    public GroupListViewModel(@NonNull Application application) {
        super(application);
        this.f58258c = new MediatorLiveData<>();
        this.f58259d = new MediatorLiveData<>();
        zp.a aVarG = u10.a.g();
        this.f58256a = (TPIoTClientManager) s7.b.a(aVarG, TPIoTClientManager.class);
        GroupRepository groupRepository = (GroupRepository) s7.b.a(aVarG, GroupRepository.class);
        this.f58257b = groupRepository;
        this.f58258c.addSource(groupRepository.J(), new a());
    }

    @SuppressLint({"CheckResult"})
    public void q(GroupThingsInfo groupThingsInfo, List<String> list) {
        this.f58257b.v(list, groupThingsInfo).E(new b(), new c());
    }

    public MediatorLiveData<Boolean> r() {
        return this.f58259d;
    }

    public List<GroupInfo> s(String str) {
        BaseALIoTDevice baseALIoTDeviceS1;
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(str) || (baseALIoTDeviceS1 = this.f58256a.s1(ac0.a.h(str))) == null) {
            return arrayList;
        }
        List<GroupInfo> listE = this.f58257b.E();
        if (listE != null && !listE.isEmpty()) {
            for (GroupInfo groupInfo : listE) {
                List<String> thingNames = groupInfo.getThingNames();
                if (thingNames == null || thingNames.isEmpty() || !thingNames.contains(str)) {
                    if (baseALIoTDeviceS1.isEnergy() == g80.e.D(groupInfo)) {
                        arrayList.add(groupInfo);
                    }
                }
            }
        }
        j.g(arrayList);
        return arrayList;
    }

    public MediatorLiveData<List<GroupInfo>> t() {
        return this.f58258c;
    }

    public List<GroupInfo> u(List<GroupInfo> list, String str) {
        List<String> thingNames;
        if (list == null || TextUtils.isEmpty(str)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (GroupInfo groupInfo : list) {
            if (groupInfo != null && (thingNames = groupInfo.getThingNames()) != null && thingNames.contains(str)) {
                arrayList.add(groupInfo);
            }
        }
        j.g(arrayList);
        return arrayList;
    }

    public boolean v(String str) {
        return !s(str).isEmpty();
    }
}
