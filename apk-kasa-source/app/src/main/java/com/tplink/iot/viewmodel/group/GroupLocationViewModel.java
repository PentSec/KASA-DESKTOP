package com.tplink.iot.viewmodel.group;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import com.tplink.iot.cloud.bean.family.common.RoomInfo;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.iot.cloud.exception.IoTCloudException;
import com.tplink.libcloud.utils.SingleLiveEvent;
import com.tplink.libiotcloud.bean.familymanager.RoomBean;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.repository.FamilyManagerRepository;
import com.tplink.libtpnetwork.IoTNetwork.repository.GroupRepository;
import java.util.List;
import zy.n;

/* JADX INFO: loaded from: classes5.dex */
public class GroupLocationViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TPIoTClientManager f58263a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private GroupRepository f58264b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private FamilyManagerRepository f58265c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private SingleLiveEvent<Boolean> f58266d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private MediatorLiveData<n<RoomBean>> f58267e;

    class a implements df0.g<Throwable> {
        a() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            if ((th2 instanceof IoTCloudException) && ((IoTCloudException) th2).getCode() == 15009) {
                GroupLocationViewModel.this.f58267e.postValue(new n(15009, null));
            } else {
                GroupLocationViewModel.this.f58267e.postValue(new n(1, null));
            }
        }
    }

    class b implements df0.g<RoomBean> {
        b() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(RoomBean roomBean) throws Exception {
            GroupLocationViewModel.this.f58267e.postValue(new n(0, roomBean));
        }
    }

    class c implements df0.g<Throwable> {
        c() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            GroupLocationViewModel.this.f58266d.postValue(Boolean.FALSE);
        }
    }

    class d implements df0.a {
        d() {
        }

        @Override // df0.a
        public void run() throws Exception {
            GroupLocationViewModel.this.f58266d.postValue(Boolean.TRUE);
        }
    }

    public GroupLocationViewModel(@NonNull Application application) {
        super(application);
        this.f58266d = new SingleLiveEvent<>();
        this.f58267e = new MediatorLiveData<>();
        zp.a aVarG = u10.a.g();
        this.f58263a = (TPIoTClientManager) s7.b.a(aVarG, TPIoTClientManager.class);
        this.f58264b = (GroupRepository) s7.b.a(aVarG, GroupRepository.class);
        this.f58265c = (FamilyManagerRepository) s7.b.a(aVarG, FamilyManagerRepository.class);
    }

    public void q(String str) {
        String id2 = this.f58263a.i1() != null ? this.f58263a.i1().getId() : null;
        if (TextUtils.isEmpty(id2) || TextUtils.isEmpty(str)) {
            this.f58267e.postValue(new n<>(1, null));
        }
        this.f58265c.z1(id2, null, str, true).G(new b()).E(new a()).L0();
    }

    public LiveData<n<RoomBean>> r() {
        return this.f58267e;
    }

    public List<RoomInfo> s() {
        if (this.f58263a.i1() != null) {
            return this.f58263a.i1().getRooms();
        }
        return null;
    }

    public String t(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        GroupInfo groupInfoH = this.f58264b.H(str);
        String roomId = groupInfoH != null ? groupInfoH.getRoomId() : null;
        return roomId == null ? "" : roomId;
    }

    public String u(String str) {
        List<RoomInfo> listS = s();
        if (listS == null || listS.isEmpty()) {
            return null;
        }
        for (RoomInfo roomInfo : listS) {
            if (TextUtils.equals(roomInfo.getName(), str)) {
                return roomInfo.getId();
            }
        }
        return null;
    }

    public LiveData<Boolean> v() {
        return this.f58266d;
    }

    public void w(String str, String str2) {
        String id2 = this.f58263a.i1() != null ? this.f58263a.i1().getId() : null;
        if (TextUtils.isEmpty(id2) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
            this.f58266d.postValue(Boolean.FALSE);
        } else {
            this.f58264b.x0(str, id2, u(str2)).l(new d()).m(new c()).C();
        }
    }
}
