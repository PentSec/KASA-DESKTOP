package com.tplink.iot.viewmodel.home;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MediatorLiveData;
import com.tplink.iot.cloud.bean.family.common.FamilyInfo;
import com.tplink.iot.cloud.bean.family.common.RoomInfo;
import com.tplink.libiotcloud.bean.ThingDevice;
import com.tplink.libiotcloud.repository.ThingCloudRepository;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.repository.FamilyManagerRepository;
import com.tplink.libtpnetwork.IoTNetwork.repository.GroupRepository;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class DeviceMoveViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private FamilyManagerRepository f58314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ThingCloudRepository f58315b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private GroupRepository f58316c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MediatorLiveData<Boolean> f58317d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<nt.d> f58318e;

    public DeviceMoveViewModel(@NonNull Application application) {
        super(application);
        this.f58317d = new MediatorLiveData<>();
        zp.a aVarG = u10.a.g();
        this.f58314a = (FamilyManagerRepository) s7.b.a(aVarG, FamilyManagerRepository.class);
        this.f58315b = (ThingCloudRepository) s7.b.a(aVarG, ThingCloudRepository.class);
        this.f58316c = (GroupRepository) s7.b.a(aVarG, GroupRepository.class);
        z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.e B(String str, String str2, List list, Boolean bool) throws Exception {
        return (bool == null || !bool.booleanValue()) ? ze0.a.e() : this.f58314a.o1(str, str2, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.e C(List list, String str, String str2, Boolean bool) throws Exception {
        return (bool == null || !bool.booleanValue()) ? ze0.a.e() : this.f58316c.s0(list, str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D(boolean z11, List list, String str, String str2) throws Exception {
        this.f58317d.postValue(Boolean.TRUE);
        if (z11) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str3 = (String) it.next();
                if (com.tplink.iot.Utils.iot.z.m(str3) || qs.a.f87274a.h(str3)) {
                    String originalDeviceId = TPIoTClientManager.W0(ac0.a.h(str3)).getOriginalDeviceId();
                    if (!arrayList.contains(originalDeviceId)) {
                        arrayList.add(originalDeviceId);
                    }
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            this.f58314a.r1(arrayList, str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E(Throwable th2) throws Exception {
        this.f58317d.postValue(Boolean.FALSE);
    }

    private List<nt.d> t(List<FamilyInfo> list, List<ThingDevice> list2) {
        ArrayList arrayList = new ArrayList();
        for (FamilyInfo familyInfo : list) {
            nt.d dVar = new nt.d();
            dVar.e(familyInfo.getId());
            dVar.f(familyInfo.getName());
            dVar.g(familyInfo.isDefault());
            dVar.h(v(familyInfo, list2));
            arrayList.add(dVar);
        }
        return arrayList;
    }

    private List<nt.e> v(FamilyInfo familyInfo, List<ThingDevice> list) {
        ArrayList arrayList = new ArrayList();
        for (RoomInfo roomInfo : familyInfo.getRooms()) {
            nt.e eVar = new nt.e();
            eVar.f(roomInfo.getId());
            eVar.g(roomInfo.getName());
            eVar.d(roomInfo.getAvatarUrl());
            eVar.e(w(familyInfo, roomInfo, list));
            arrayList.add(eVar);
        }
        return arrayList;
    }

    private int w(FamilyInfo familyInfo, RoomInfo roomInfo, List<ThingDevice> list) {
        int i11 = 0;
        if (list != null && !TextUtils.isEmpty(familyInfo.getId()) && !TextUtils.isEmpty(roomInfo.getId())) {
            for (ThingDevice thingDevice : list) {
                if (familyInfo.getId().equals(thingDevice.getFamilyId()) && roomInfo.getId().equals(thingDevice.getRoomId())) {
                    i11++;
                }
            }
        }
        return i11;
    }

    private void z() {
        this.f58318e = t(this.f58314a.X(), this.f58315b.R());
    }

    public boolean A() {
        return !this.f58314a.w0();
    }

    public void F(final String str, final String str2, final List<String> list, final List<String> list2) {
        final boolean z11 = (list == null || list.isEmpty()) ? false : true;
        ze0.q.h0(Boolean.valueOf(z11)).T(new df0.l() { // from class: com.tplink.iot.viewmodel.home.b
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f58461a.B(str, str2, list, (Boolean) obj);
            }
        }).c(ze0.q.h0(Boolean.valueOf((list2 == null || list2.isEmpty()) ? false : true)).T(new df0.l() { // from class: com.tplink.iot.viewmodel.home.c
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f58466a.C(list2, str, str2, (Boolean) obj);
            }
        })).G(jf0.a.c()).u(bf0.a.a()).l(new df0.a() { // from class: com.tplink.iot.viewmodel.home.d
            @Override // df0.a
            public final void run() throws Exception {
                this.f58471a.D(z11, list, str, str2);
            }
        }).m(new df0.g() { // from class: com.tplink.iot.viewmodel.home.e
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f58477a.E((Throwable) obj);
            }
        }).C();
    }

    public List<nt.d> s() {
        return this.f58318e;
    }

    public nt.d u(String str) {
        for (nt.d dVar : this.f58318e) {
            if (dVar.b().equals(str)) {
                return dVar;
            }
        }
        return new nt.d();
    }

    public MediatorLiveData<Boolean> y() {
        return this.f58317d;
    }
}
