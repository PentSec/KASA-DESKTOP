package com.tplink.iot.viewmodel.familymanager;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.cloud.bean.family.common.FamilyInfo;
import com.tplink.iot.cloud.bean.family.common.RoomInfo;
import com.tplink.iot.cloud.bean.thing.common.ThingInfo;
import com.tplink.iot.cloud.exception.IoTCloudException;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libcloud.utils.SingleLiveEvent;
import com.tplink.libiotcloud.bean.ThingDevice;
import com.tplink.libiotcloud.bean.familymanager.DeviceBean;
import com.tplink.libiotcloud.bean.familymanager.FamilyBean;
import com.tplink.libiotcloud.bean.familymanager.RoomBean;
import com.tplink.libiotcloud.repository.FamilyDataManager;
import com.tplink.libiotcloud.repository.ThingCloudRepository;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.repository.FamilyManagerRepository;
import df0.g;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import ze0.q;

/* JADX INFO: loaded from: classes5.dex */
public class FamilyViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private FamilyManagerRepository f58160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ThingCloudRepository f58161b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SingleLiveEvent<List<FamilyBean>> f58162c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private SingleLiveEvent<FamilyBean> f58163d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SingleLiveEvent<Boolean> f58164e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private SingleLiveEvent<Integer> f58165f;

    class a implements g<Throwable> {
        a() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            FamilyViewModel.this.f58162c.postValue(null);
        }
    }

    class b implements df0.c<List<FamilyInfo>, List<ThingInfo>, List<FamilyBean>> {
        b() {
        }

        @Override // df0.c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<FamilyBean> apply(List<FamilyInfo> list, List<ThingInfo> list2) throws Exception {
            List<FamilyBean> listB = FamilyViewModel.this.B(list, new ArrayList(FamilyViewModel.this.I(list2)));
            FamilyViewModel.this.f58162c.postValue(listB);
            return listB;
        }
    }

    class c implements g<Throwable> {
        c() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) {
            if ((th2 instanceof IoTCloudException) && ((IoTCloudException) th2).getCode() == 15008) {
                FamilyViewModel.this.f58165f.postValue(15008);
            } else {
                FamilyViewModel.this.f58163d.postValue(null);
            }
        }
    }

    class d implements g<FamilyBean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f58169a;

        d(boolean z11) {
            this.f58169a = z11;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(FamilyBean familyBean) throws Exception {
            if (this.f58169a) {
                FamilyDataManager familyDataManager = FamilyDataManager.INSTANCE;
                familyDataManager.addFamilyBean(familyBean);
                familyDataManager.updateCurFamilybean(familyBean);
            } else {
                FamilyDataManager familyDataManager2 = FamilyDataManager.INSTANCE;
                FamilyBean curFamily = familyDataManager2.getCurFamily();
                curFamily.setFamilyName(familyBean.getFamilyName());
                familyDataManager2.updateCurFamilybean(curFamily);
            }
            FamilyViewModel.this.f58163d.postValue(familyBean);
        }
    }

    class e implements g<Throwable> {
        e() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) {
            FamilyViewModel.this.f58164e.postValue(Boolean.FALSE);
        }
    }

    class f implements df0.a {
        f() {
        }

        @Override // df0.a
        public void run() {
            FamilyViewModel.this.f58164e.postValue(Boolean.TRUE);
        }
    }

    public FamilyViewModel(@NonNull Application application) {
        super(application);
        this.f58162c = new SingleLiveEvent<>();
        this.f58163d = new SingleLiveEvent<>();
        this.f58164e = new SingleLiveEvent<>();
        this.f58165f = new SingleLiveEvent<>();
        zp.a aVarG = u10.a.g();
        this.f58160a = (FamilyManagerRepository) s7.b.a(aVarG, FamilyManagerRepository.class);
        this.f58161b = (ThingCloudRepository) s7.b.a(aVarG, ThingCloudRepository.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<FamilyBean> B(List<FamilyInfo> list, List<DeviceBean> list2) {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        for (FamilyInfo familyInfo : list) {
            if (familyInfo.getId() != null) {
                arrayList2.add(familyInfo.getId());
            }
        }
        for (FamilyInfo familyInfo2 : list) {
            FamilyBean familyBean = new FamilyBean();
            familyBean.setFamilyId(familyInfo2.getId());
            familyBean.setFamilyName(familyInfo2.getName());
            familyBean.setIsDefault(familyInfo2.isDefault());
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            for (DeviceBean deviceBean : list2) {
                if (!deviceBean.isKasaSrOrReDevice()) {
                    if (familyInfo2.isDefault()) {
                        if (deviceBean.getFamilyId().equals(familyInfo2.getId()) || !arrayList2.contains(deviceBean.getFamilyId())) {
                            arrayList4.add(deviceBean);
                        }
                    } else if (deviceBean.getFamilyId().equals(familyInfo2.getId())) {
                        arrayList4.add(deviceBean);
                    }
                }
            }
            arrayList3.addAll(arrayList4);
            List<RoomInfo> rooms = familyInfo2.getRooms();
            ArrayList arrayList5 = new ArrayList();
            if (rooms != null) {
                for (RoomInfo roomInfo : rooms) {
                    RoomBean roomBean = new RoomBean();
                    roomBean.setRoomId(roomInfo.getId());
                    roomBean.setRoomName(roomInfo.getName());
                    roomBean.setAvatarUrl(roomInfo.getAvatarUrl());
                    ArrayList arrayList6 = new ArrayList();
                    for (DeviceBean deviceBean2 : list2) {
                        if (!deviceBean2.isKasaSrOrReDevice() && deviceBean2.getRoomId().equals(roomInfo.getId())) {
                            deviceBean2.setRoomName(roomInfo.getName());
                            arrayList6.add(deviceBean2);
                        }
                    }
                    roomBean.setDeviceList(arrayList6);
                    arrayList5.add(roomBean);
                }
            }
            familyBean.setRoomList(arrayList5);
            familyBean.setDeviceCount(arrayList3.size());
            arrayList.add(familyBean);
            map.put(familyBean, arrayList3);
        }
        FamilyDataManager familyDataManager = FamilyDataManager.INSTANCE;
        familyDataManager.setFamilyDeviceMap(map);
        familyDataManager.setFamilyList(arrayList);
        if ((arrayList.size() == 1 || familyDataManager.getCurFamily() == null) && arrayList.size() != 0) {
            familyDataManager.updateCurFamilybean((FamilyBean) arrayList.get(0));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<DeviceBean> I(List<ThingInfo> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            for (ThingInfo thingInfo : list) {
                if (thingInfo != null && thingInfo.getRole() == 0) {
                    DeviceBean deviceBean = new DeviceBean();
                    deviceBean.setDeviceId(thingInfo.getThingName());
                    deviceBean.setFamilyId(thingInfo.getFamilyId());
                    deviceBean.setRoomId(thingInfo.getRoomId());
                    deviceBean.setDeviceName(y(thingInfo));
                    deviceBean.setDeviceType(thingInfo.getDeviceType());
                    deviceBean.setDeviceModel(thingInfo.getModel());
                    deviceBean.setAvatarUrl(thingInfo.getAvatarUrl());
                    deviceBean.setSpecs(z(thingInfo));
                    arrayList.add(deviceBean);
                }
            }
        }
        return arrayList;
    }

    private List<DeviceBean> J(List<ThingDevice> list) {
        ThingInfo thingInfo;
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            for (ThingDevice thingDevice : list) {
                if (thingDevice != null && (thingInfo = thingDevice.getThingInfo()) != null && thingInfo.getRole() == 0) {
                    DeviceBean deviceBean = new DeviceBean();
                    deviceBean.setDeviceId(thingInfo.getThingName());
                    deviceBean.setFamilyId(thingInfo.getFamilyId());
                    deviceBean.setRoomId(thingInfo.getRoomId());
                    deviceBean.setDeviceName(thingInfo.getNickname());
                    deviceBean.setDeviceType(thingInfo.getDeviceType());
                    deviceBean.setDeviceModel(thingInfo.getModel());
                    deviceBean.setAvatarUrl(thingInfo.getAvatarUrl());
                    arrayList.add(deviceBean);
                }
            }
        }
        return arrayList;
    }

    private String y(ThingInfo thingInfo) {
        BaseALIoTDevice baseALIoTDeviceW0;
        return (TextUtils.isEmpty(thingInfo.getThingName()) || (baseALIoTDeviceW0 = TPIoTClientManager.W0(ac0.a.h(thingInfo.getThingName()))) == null) ? thingInfo.getNickname() : baseALIoTDeviceW0.getDeviceName();
    }

    @Nullable
    private String z(@NonNull ThingInfo thingInfo) {
        BaseALIoTDevice baseALIoTDeviceW0;
        if (TextUtils.isEmpty(thingInfo.getThingName()) || (baseALIoTDeviceW0 = TPIoTClientManager.W0(ac0.a.h(thingInfo.getThingName()))) == null) {
            return null;
        }
        return baseALIoTDeviceW0.getSpecs();
    }

    public List<FamilyBean> A(List<FamilyInfo> list) {
        return B(list, new ArrayList(J(F())));
    }

    public MutableLiveData<List<FamilyInfo>> C() {
        return this.f58160a.k0();
    }

    public void D() {
        q.m1(this.f58160a.a0(), this.f58161b.S(), new b()).E(new a()).o0(bf0.a.a()).L0();
    }

    public LiveData<List<FamilyBean>> E() {
        return this.f58162c;
    }

    public List<ThingDevice> F() {
        return this.f58161b.R();
    }

    public LiveData<Integer> G() {
        return this.f58165f;
    }

    public LiveData<FamilyBean> H() {
        return this.f58163d;
    }

    public void K(String str, String str2, boolean z11) {
        this.f58160a.s1(str, str2, z11).o0(bf0.a.a()).G(new d(z11)).E(new c()).L0();
    }

    public void u() {
        List<ThingInfo> value = this.f58161b.v0().getValue();
        List<FamilyInfo> value2 = this.f58160a.k0().getValue();
        if (value == null || value2 == null) {
            return;
        }
        B(value2, new ArrayList(I(value)));
    }

    public void v(String str) {
        this.f58160a.T(str).u(bf0.a.a()).l(new f()).m(new e()).C();
    }

    public LiveData<Boolean> w() {
        return this.f58164e;
    }
}
