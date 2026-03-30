package com.tplink.iot.viewmodel.home;

import android.annotation.SuppressLint;
import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.cloud.bean.family.common.FamilyInfo;
import com.tplink.iot.cloud.bean.family.common.RoomInfo;
import com.tplink.libiotcloud.bean.ThingDevice;
import com.tplink.libiotcloud.repository.ThingCloudRepository;
import com.tplink.libtpnetwork.IoTNetwork.repository.FamilyManagerRepository;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class RoomNavigationViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private FamilyManagerRepository f58452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<ThingDevice> f58453b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private FamilyInfo f58454c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MediatorLiveData<Boolean> f58455d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private MediatorLiveData<List<nt.a>> f58456e;

    class a implements Observer<List<ThingDevice>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<ThingDevice> list) {
            RoomNavigationViewModel.this.f58453b.clear();
            if (list != null && !list.isEmpty()) {
                RoomNavigationViewModel.this.f58453b.addAll(list);
            }
            RoomNavigationViewModel.this.t();
        }
    }

    class b implements df0.a {
        b() {
        }

        @Override // df0.a
        public void run() throws Exception {
            RoomNavigationViewModel.this.f58455d.postValue(Boolean.TRUE);
        }
    }

    class c implements df0.g<Throwable> {
        c() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            RoomNavigationViewModel.this.f58455d.postValue(Boolean.FALSE);
        }
    }

    public RoomNavigationViewModel(@NonNull Application application) {
        super(application);
        this.f58453b = new ArrayList();
        this.f58455d = new MediatorLiveData<>();
        this.f58456e = new MediatorLiveData<>();
        p7.b bVarC = s7.b.c(u10.a.g());
        this.f58452a = (FamilyManagerRepository) bVarC.a(FamilyManagerRepository.class);
        ThingCloudRepository thingCloudRepository = (ThingCloudRepository) bVarC.a(ThingCloudRepository.class);
        this.f58454c = this.f58452a.d0();
        this.f58456e.addSource(thingCloudRepository.r0(), new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t() {
        FamilyInfo familyInfo = this.f58454c;
        if (familyInfo == null || familyInfo.getId() == null || this.f58454c.getRooms() == null || this.f58454c.getRooms().isEmpty()) {
            this.f58456e.postValue(new ArrayList());
            return;
        }
        String id2 = this.f58454c.getId();
        ArrayList<ThingDevice> arrayList = new ArrayList();
        for (ThingDevice thingDevice : this.f58453b) {
            if (id2.equals(thingDevice.getFamilyId())) {
                arrayList.add(thingDevice);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (RoomInfo roomInfo : this.f58454c.getRooms()) {
            String id3 = roomInfo.getId();
            int i11 = 0;
            for (ThingDevice thingDevice2 : arrayList) {
                if (id3 != null && id3.equals(thingDevice2.getRoomId())) {
                    i11++;
                }
            }
            arrayList2.add(new nt.a(roomInfo.getId(), roomInfo.getName(), i11));
        }
        this.f58456e.postValue(arrayList2);
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
    }

    public MediatorLiveData<List<nt.a>> r() {
        return this.f58456e;
    }

    public MediatorLiveData<Boolean> s() {
        return this.f58455d;
    }

    @SuppressLint({"CheckResult"})
    public void u(List<String> list) {
        FamilyInfo familyInfo = this.f58454c;
        if (familyInfo == null || TextUtils.isEmpty(familyInfo.getId())) {
            this.f58455d.postValue(Boolean.FALSE);
        } else {
            this.f58452a.B1(this.f58454c.getId(), list).E(new b(), new c());
        }
    }
}
