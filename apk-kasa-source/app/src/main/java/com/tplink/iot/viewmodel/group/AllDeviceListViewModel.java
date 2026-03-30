package com.tplink.iot.viewmodel.group;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.cloud.bean.family.common.RoomInfo;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.iot.cloud.exception.IoTCloudException;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.repository.GroupRepository;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class AllDeviceListViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TPIoTClientManager f58212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private GroupRepository f58213b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MediatorLiveData<List<BaseALIoTDevice>> f58214c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MutableLiveData<Integer> f58215d;

    class a implements Observer<List<BaseALIoTDevice>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<BaseALIoTDevice> list) {
            AllDeviceListViewModel.this.f58214c.postValue(list);
        }
    }

    class b implements df0.g<Throwable> {
        b() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            if ((th2 instanceof IoTCloudException) && ((IoTCloudException) th2).getCode() == 15016) {
                AllDeviceListViewModel.this.f58215d.postValue(15016);
            } else {
                AllDeviceListViewModel.this.f58215d.postValue(1);
            }
        }
    }

    class c implements df0.a {
        c() {
        }

        @Override // df0.a
        public void run() throws Exception {
            AllDeviceListViewModel.this.f58215d.postValue(0);
        }
    }

    public AllDeviceListViewModel(@NonNull Application application) {
        super(application);
        this.f58214c = new MediatorLiveData<>();
        this.f58215d = new MutableLiveData<>();
        zp.a aVarG = u10.a.g();
        this.f58212a = (TPIoTClientManager) s7.b.a(aVarG, TPIoTClientManager.class);
        this.f58213b = (GroupRepository) s7.b.a(aVarG, GroupRepository.class);
        this.f58214c.addSource(this.f58212a.Q0(), new a());
    }

    public void q(GroupInfo groupInfo) {
        this.f58213b.y(groupInfo).l(new c()).m(new b()).C();
    }

    public MediatorLiveData<List<BaseALIoTDevice>> r() {
        return this.f58214c;
    }

    public List<GroupInfo> s() {
        return this.f58213b.E();
    }

    public BaseALIoTDevice t(String str) {
        return this.f58212a.s1(ac0.a.h(str));
    }

    public MutableLiveData<Integer> u() {
        return this.f58215d;
    }

    public String v() {
        String id2 = this.f58212a.i1() != null ? this.f58212a.i1().getId() : null;
        return id2 == null ? "default" : id2;
    }

    public List<RoomInfo> w() {
        if (this.f58212a.i1() != null) {
            return this.f58212a.i1().getRooms();
        }
        return null;
    }
}
