package com.tplink.iot.viewmodel.quicksetup.subg;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.cloud.bean.thing.common.SubThingCategoryBean;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.cloud.bean.thing.common.ThingSupportCategory;
import com.tplink.iot.view.quicksetup.sub.common.SubDeviceModel;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapocameraapi.repo.FirmwareRepository;
import com.tplink.libtapocameraapi.repo.camerahub.CameraHubChildControlRepository;
import com.tplink.libtapocameraapi.repo.camerahub.CameraHubSettingRepository;
import com.tplink.libtapocameranetwork.model.LatestFirmwareInfo;
import com.tplink.libtapocameranetwork.model.camerahub.DeviceLoadInfo;
import com.tplink.libtapoiotapi.repository.parent.HubRepository;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.hub.result.LoadInfoBean;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class SubGHubListViewModel extends SubGBaseViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TPIoTClientManager f61946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SubDeviceModel f61947b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, ot.b> f61948c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final MediatorLiveData<List<ot.b>> f61949d;

    public SubGHubListViewModel(@NonNull Application application) {
        super(application);
        this.f61947b = SubDeviceModel.SENSOR_T100;
        this.f61948c = new HashMap();
        MediatorLiveData<List<ot.b>> mediatorLiveData = new MediatorLiveData<>();
        this.f61949d = mediatorLiveData;
        TPIoTClientManager tPIoTClientManager = (TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class);
        this.f61946a = tPIoTClientManager;
        mediatorLiveData.addSource(tPIoTClientManager.Q0(), new Observer() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f62020a.L((List) obj);
            }
        });
    }

    private CameraHubSettingRepository A(@NonNull BaseALIoTDevice baseALIoTDevice) {
        return (CameraHubSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(baseALIoTDevice.getDeviceIdMD5(), CameraHubSettingRepository.class);
    }

    private void D(@NonNull final BaseALIoTDevice baseALIoTDevice) {
        CameraHubSettingRepository cameraHubSettingRepositoryA = A(baseALIoTDevice);
        DeviceLoadInfo value = cameraHubSettingRepositoryA.r0().getValue();
        if (value != null) {
            U(baseALIoTDevice, value);
        }
        cameraHubSettingRepositoryA.p0().G(new df0.g() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.e
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f62065a.M(baseALIoTDevice, (DeviceLoadInfo) obj);
            }
        }).L0();
        FirmwareRepository firmwareRepositoryW = w(baseALIoTDevice);
        LatestFirmwareInfo value2 = firmwareRepositoryW.X().getValue();
        if (value2 != null) {
            T(baseALIoTDevice, value2);
        }
        firmwareRepositoryW.T().G(new df0.g() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.f
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f62071a.N(baseALIoTDevice, (LatestFirmwareInfo) obj);
            }
        }).L0();
        Q();
    }

    private void E(@NonNull final BaseALIoTDevice baseALIoTDevice) {
        HubRepository hubRepositoryF = F(baseALIoTDevice);
        LoadInfoBean value = hubRepositoryF.j2().getValue();
        if (value != null) {
            V(baseALIoTDevice, value);
        }
        hubRepositoryF.h2().G(new df0.g() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.c
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f62024a.O(baseALIoTDevice, (LoadInfoBean) obj);
            }
        }).L0();
        ThingFirmware value2 = hubRepositoryF.getFirmwareLatestInfoData().getValue();
        if (value2 != null) {
            W(baseALIoTDevice, value2);
        }
        hubRepositoryF.getFirmwareLatestInfo().G(new df0.g() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.d
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f62059a.P(baseALIoTDevice, (ThingFirmware) obj);
            }
        }).L0();
        Q();
    }

    private HubRepository F(@NonNull BaseALIoTDevice baseALIoTDevice) {
        return (HubRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(baseALIoTDevice.getDeviceIdMD5(), HubRepository.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L(List<BaseALIoTDevice> list) {
        ArrayList arrayList = new ArrayList();
        for (BaseALIoTDevice baseALIoTDevice : list) {
            if (baseALIoTDevice.isTapoProtocolHub() && t(baseALIoTDevice)) {
                if (baseALIoTDevice.isOnline() && !baseALIoTDevice.isUserRoleTypeDevice()) {
                    arrayList.add(baseALIoTDevice);
                }
                S(baseALIoTDevice);
            }
        }
        Q();
        H(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M(BaseALIoTDevice baseALIoTDevice, DeviceLoadInfo deviceLoadInfo) throws Exception {
        U(baseALIoTDevice, deviceLoadInfo);
        Q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N(BaseALIoTDevice baseALIoTDevice, LatestFirmwareInfo latestFirmwareInfo) throws Exception {
        T(baseALIoTDevice, latestFirmwareInfo);
        Q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O(BaseALIoTDevice baseALIoTDevice, LoadInfoBean loadInfoBean) throws Exception {
        V(baseALIoTDevice, loadInfoBean);
        Q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P(BaseALIoTDevice baseALIoTDevice, ThingFirmware thingFirmware) throws Exception {
        W(baseALIoTDevice, thingFirmware);
        Q();
    }

    private void Q() {
        this.f61949d.postValue(new ArrayList(this.f61948c.values()));
    }

    private void S(@NonNull BaseALIoTDevice baseALIoTDevice) {
        ot.b bVar = this.f61948c.get(baseALIoTDevice.getDeviceIdMD5());
        if (bVar != null) {
            bVar.i(baseALIoTDevice);
        } else {
            this.f61948c.put(baseALIoTDevice.getDeviceIdMD5(), new ot.b(baseALIoTDevice));
        }
    }

    private void T(@NonNull BaseALIoTDevice baseALIoTDevice, @NonNull LatestFirmwareInfo latestFirmwareInfo) {
        ot.b bVar = this.f61948c.get(baseALIoTDevice.getDeviceIdMD5());
        if (bVar != null) {
            bVar.h(latestFirmwareInfo);
        } else {
            this.f61948c.put(baseALIoTDevice.getDeviceIdMD5(), new ot.b(baseALIoTDevice, (DeviceLoadInfo) null, latestFirmwareInfo));
        }
    }

    private void U(@NonNull BaseALIoTDevice baseALIoTDevice, @NonNull DeviceLoadInfo deviceLoadInfo) {
        ot.b bVar = this.f61948c.get(baseALIoTDevice.getDeviceIdMD5());
        if (bVar != null) {
            bVar.j(deviceLoadInfo);
        } else {
            this.f61948c.put(baseALIoTDevice.getDeviceIdMD5(), new ot.b(baseALIoTDevice, deviceLoadInfo, (LatestFirmwareInfo) null));
        }
    }

    private void V(@NonNull BaseALIoTDevice baseALIoTDevice, @NonNull LoadInfoBean loadInfoBean) {
        ot.b bVar = this.f61948c.get(baseALIoTDevice.getDeviceIdMD5());
        if (bVar != null) {
            bVar.k(loadInfoBean);
        } else {
            this.f61948c.put(baseALIoTDevice.getDeviceIdMD5(), new ot.b(baseALIoTDevice, loadInfoBean, (ThingFirmware) null));
        }
    }

    private void W(@NonNull BaseALIoTDevice baseALIoTDevice, @NonNull ThingFirmware thingFirmware) {
        ot.b bVar = this.f61948c.get(baseALIoTDevice.getDeviceIdMD5());
        if (bVar != null) {
            bVar.g(thingFirmware);
        } else {
            this.f61948c.put(baseALIoTDevice.getDeviceIdMD5(), new ot.b(baseALIoTDevice, (LoadInfoBean) null, thingFirmware));
        }
    }

    private boolean t(@NonNull BaseALIoTDevice baseALIoTDevice) {
        return this.f61947b.isKasa() ? baseALIoTDevice.isTapoRemodelKasaHub() : this.f61947b.isCamera() ? baseALIoTDevice.isCameraHub() : baseALIoTDevice.isTapoHub();
    }

    private FirmwareRepository w(@NonNull BaseALIoTDevice baseALIoTDevice) {
        return (FirmwareRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(baseALIoTDevice.getDeviceIdMD5(), FirmwareRepository.class);
    }

    public ze0.q<ThingSupportCategory> B(@NonNull BaseALIoTDevice baseALIoTDevice) {
        return ((CameraHubChildControlRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(baseALIoTDevice.getDeviceIdMD5(), CameraHubChildControlRepository.class)).Q();
    }

    public MediatorLiveData<List<ot.b>> C() {
        return this.f61949d;
    }

    public ze0.q<ThingSupportCategory> G(@NonNull BaseALIoTDevice baseALIoTDevice) {
        return baseALIoTDevice.isCameraHub() ? B(baseALIoTDevice) : K(baseALIoTDevice);
    }

    public void H(@NonNull List<BaseALIoTDevice> list) {
        for (BaseALIoTDevice baseALIoTDevice : list) {
            if (baseALIoTDevice.isCameraHub()) {
                D(baseALIoTDevice);
            } else {
                E(baseALIoTDevice);
            }
        }
    }

    public ze0.q<ThingFirmware> I(@NonNull BaseALIoTDevice baseALIoTDevice) {
        return F(baseALIoTDevice).getFirmwareLatestInfo();
    }

    public ze0.q<LoadInfoBean> J(@NonNull BaseALIoTDevice baseALIoTDevice) {
        return F(baseALIoTDevice).h2();
    }

    public ze0.q<ThingSupportCategory> K(@NonNull BaseALIoTDevice baseALIoTDevice) {
        HubRepository hubRepositoryF = F(baseALIoTDevice);
        List<SubThingCategoryBean> value = hubRepositoryF.n2().getValue();
        String deviceFwVer = baseALIoTDevice.getDeviceFwVer();
        String strI2 = hubRepositoryF.i2();
        boolean z11 = (value == null || value.isEmpty() || !TextUtils.equals(deviceFwVer, strI2)) ? false : true;
        qb0.a.e("currentFwVer: [" + deviceFwVer + "] fwVerOfSupportCategories: [" + strI2 + "]");
        if (!z11) {
            qb0.a.e("SupportSubCategoryList: null or empty. Request from hub.");
            return hubRepositoryF.m2();
        }
        qb0.a.e("Use Cache SupportSubCategoryList: " + xc0.b.g(value));
        ThingSupportCategory thingSupportCategory = new ThingSupportCategory();
        thingSupportCategory.setDeviceCategoryList(value);
        return ze0.q.h0(thingSupportCategory);
    }

    public void R(SubDeviceModel subDeviceModel) {
        this.f61947b = subDeviceModel;
    }

    public boolean u(@NonNull BaseALIoTDevice baseALIoTDevice, @Nullable DeviceLoadInfo deviceLoadInfo, @NonNull DeviceLoadInfo.LoadType loadType) {
        return com.tplink.iot.devices.camerahub.utils.a.a(baseALIoTDevice, deviceLoadInfo, com.tplink.iot.Utils.o.c(this.f61946a.Q0().getValue()), loadType);
    }

    public boolean v(@NonNull BaseALIoTDevice baseALIoTDevice, @Nullable LoadInfoBean loadInfoBean) {
        return com.tplink.iot.Utils.iot.v.b(baseALIoTDevice, loadInfoBean, this.f61946a.Q0().getValue());
    }

    public ze0.q<LatestFirmwareInfo> y(@NonNull BaseALIoTDevice baseALIoTDevice) {
        return w(baseALIoTDevice).T();
    }

    public ze0.q<DeviceLoadInfo> z(@NonNull BaseALIoTDevice baseALIoTDevice) {
        return A(baseALIoTDevice).p0();
    }
}
