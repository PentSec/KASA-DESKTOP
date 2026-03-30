package com.tplink.iot.model.firmware;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import cn.k;
import com.google.gson.e;
import com.google.gson.j;
import com.tplink.iot.Utils.iot.z;
import com.tplink.iot.Utils.o;
import com.tplink.iot.cloud.bean.thing.common.FirmwareDownloadState;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.model.firmware.FirmwareUpdateManager;
import com.tplink.iot.model.firmware.kasa.KasaDeviceFirmwareAgent;
import com.tplink.iot.view.quicksetup.base.EnumCountry;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbasenetwork.enumerate.EnumIoTDeviceState;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libcloud.utils.SingleLiveEvent;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libtapocameraapi.firmware.FirmwareManager;
import com.tplink.libtapocameraapi.repo.BatterySettingRepository;
import com.tplink.libtapocameraapi.repo.CommonCameraRepository;
import com.tplink.libtapocameraapi.repo.FirmwareRepository;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.ComponentType;
import com.tplink.libtapocameranetwork.model.FirmwareUpdateStatus;
import com.tplink.libtapocameranetwork.model.LatestFirmwareInfo;
import com.tplink.libtapocameranetwork.model.StartUpdateFirmwareInfo;
import com.tplink.libtapoiotapi.repository.child.AbstractSubThingRepository;
import com.tplink.libtapoiotapi.repository.child.SwitchRepository;
import com.tplink.libtapoiotapi.repository.parent.AbstractThingRepository;
import com.tplink.libtapoiotapi.repository.parent.PowerStripRepository;
import com.tplink.libtapoiotapi.repository.parent.SwitchStripRepository;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.result.RealTimeBatteryInfoResult;
import com.tplink.libtpnetwork.robotnetwork.net.repo.RobotThingBaseRepository;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import df0.c;
import df0.g;
import df0.l;
import g20.m;
import g80.u;
import io.reactivex.disposables.b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import lt.a0;
import lt.h0;
import lt.i0;
import ze0.d;
import ze0.q;
import ze0.t;
import zy.n;

/* JADX INFO: loaded from: classes4.dex */
public class FirmwareUpdateManager extends s7.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TPIoTClientManager f46511e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private FirmwareManager f46512f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private KasaDeviceFirmwareAgent f46513g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Map<String, IotSeriesBean> f46514h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Map<String, IotSeriesBean> f46515i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private MutableLiveData<List<IotSeriesBean>> f46516j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private SingleLiveEvent<Boolean> f46517k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private SingleLiveEvent<Boolean> f46518l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Map<String, b> f46519m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final MutableLiveData<Pair<IotSeriesBean, Integer>> f46520n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final MutableLiveData<p20.a<n<List<String>>>> f46521o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private io.reactivex.disposables.a f46522p;

    class a implements g<k> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ IotSeriesBean f46523a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f46524b;

        a(IotSeriesBean iotSeriesBean, List list) {
            this.f46523a = iotSeriesBean;
            this.f46524b = list;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(k kVar) throws Exception {
            FirmwareUpdateManager.this.V0(this.f46523a, kVar, this.f46524b);
        }
    }

    public FirmwareUpdateManager(n7.b bVar) {
        super(bVar);
        this.f46514h = new HashMap();
        this.f46515i = new HashMap();
        this.f46516j = new MutableLiveData<>();
        this.f46517k = new SingleLiveEvent<>();
        this.f46518l = new SingleLiveEvent<>();
        this.f46519m = new HashMap();
        this.f46520n = new MutableLiveData<>();
        this.f46521o = new MutableLiveData<>();
        this.f46522p = new io.reactivex.disposables.a();
        this.f46511e = (TPIoTClientManager) s7.b.a(bVar, TPIoTClientManager.class);
        this.f46512f = (FirmwareManager) s7.b.a(bVar, FirmwareManager.class);
        this.f46513g = (KasaDeviceFirmwareAgent) s7.b.a(bVar, KasaDeviceFirmwareAgent.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A0(i0 i0Var, IotSeriesBean iotSeriesBean, Throwable th2) throws Exception {
        b bVarRemove = this.f46519m.remove(i0Var.a());
        if (bVarRemove != null) {
            bVarRemove.dispose();
        }
        this.f46512f.T(i0Var.a(), "normal", Boolean.FALSE);
        U0(iotSeriesBean, i0Var, false);
        qb0.a.f("FirmwareUpdate", "getFirmwareUpdateStatus error");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C0(boolean z11, Throwable th2) throws Exception {
        B0(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D0(IotSeriesBean iotSeriesBean, Long l11) throws Exception {
        iotSeriesBean.setCurrentState(EnumIoTSeriesState.SUCCESS);
        this.f46516j.postValue(new ArrayList(this.f46515i.values()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E0(i0 i0Var, IotSeriesBean iotSeriesBean, Boolean bool) throws Exception {
        if (!bool.booleanValue()) {
            Q(iotSeriesBean, i0Var);
            return;
        }
        qb0.a.q("FirmwareUpdateManager", "FAIL-BatteryCamera Low Battery: " + i0Var.e().getDeviceId());
        i0Var.u(FirmwareDownloadState.UPGRADE_STATE_LOW_BATTERY);
        i0Var.v(EnumIoTSeriesState.SUCCESS);
        i0Var.x(100);
        P0(iotSeriesBean);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F0(i0 i0Var, IotSeriesBean iotSeriesBean, Throwable th2) throws Exception {
        qb0.a.q("FirmwareUpdateManager", "FAIL-sendCameraDownloadCmdAndGetDownloadState onError: " + i0Var.e().getDeviceId() + SSLClient.WHITE_SPACE + th2);
        i0Var.u(FirmwareDownloadState.UPGRADE_STATE_CHECK_FAIL);
        i0Var.v(EnumIoTSeriesState.SUCCESS);
        i0Var.x(100);
        P0(iotSeriesBean);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H0(i0 i0Var, IotSeriesBean iotSeriesBean, Throwable th2) throws Exception {
        qb0.a.f("FirmwareUpdateManager", "sendDownloadCmd error device: " + i0Var.f() + " Throwable: " + th2);
        i0Var.u(FirmwareDownloadState.UPGRADE_STATE_DOWNLOAD_FAIL);
        i0Var.x(100);
        c1(i0Var, iotSeriesBean);
        P0(iotSeriesBean);
        this.f46520n.postValue(new Pair<>(iotSeriesBean, Integer.valueOf(u.a(th2))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I0(i0 i0Var, IotSeriesBean iotSeriesBean, RealTimeBatteryInfoResult realTimeBatteryInfoResult) throws Exception {
        if (realTimeBatteryInfoResult.getAllowUpgrade()) {
            S0(i0Var, iotSeriesBean);
            return;
        }
        qb0.a.q("FirmwareUpdateManager", "checkSubDeviceRtBatteryAndStartDownload battery not allow: " + i0Var.f());
        i0Var.u(FirmwareDownloadState.UPGRADE_STATE_LOW_BATTERY);
        i0Var.x(100);
        qb0.a.f("FirmwareUpdateManager", "FAIL-BatteryNotAllow: " + i0Var.e().getDeviceId());
        P0(iotSeriesBean);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J0(i0 i0Var, IotSeriesBean iotSeriesBean, Throwable th2) throws Exception {
        qb0.a.q("FirmwareUpdateManager", "checkSubDeviceRtBatteryAndStartDownload battery fail: " + i0Var.f());
        i0Var.u(FirmwareDownloadState.UPGRADE_STATE_CHECK_FAIL);
        i0Var.x(100);
        qb0.a.f("FirmwareUpdateManager", "FAIL-BatteryNotAllow onError: " + i0Var.e().getDeviceId() + SSLClient.WHITE_SPACE + th2);
        P0(iotSeriesBean);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K0(boolean z11, IotSeriesBean iotSeriesBean) throws Exception {
        iotSeriesBean.setCurrentState(z11 ? EnumIoTSeriesState.INSTALLING : EnumIoTSeriesState.DOWNLOADING);
        P0(iotSeriesBean);
        Y0(iotSeriesBean);
    }

    private ze0.a L(@NonNull IotSeriesBean iotSeriesBean) {
        BaseALIoTDevice baseALIoTDeviceS1;
        List<i0> ioTDeviceStateList = iotSeriesBean.getIoTDeviceStateList();
        if (ioTDeviceStateList.isEmpty()) {
            return ze0.a.e();
        }
        HashMap map = new HashMap();
        Iterator<i0> it = ioTDeviceStateList.iterator();
        while (it.hasNext()) {
            String parentDeviceIDMD5 = it.next().e().getParentDeviceIDMD5();
            if (!TextUtils.isEmpty(parentDeviceIDMD5) && !map.containsKey(parentDeviceIDMD5) && (baseALIoTDeviceS1 = this.f46511e.s1(parentDeviceIDMD5)) != null) {
                map.put(parentDeviceIDMD5, baseALIoTDeviceS1);
            }
        }
        final ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (BaseALIoTDevice baseALIoTDevice : map.values()) {
            final String deviceIdMD5 = baseALIoTDevice.getDeviceIdMD5();
            arrayList2.add(X(baseALIoTDevice).G(new g() { // from class: lt.l
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    FirmwareUpdateManager.i0(arrayList, deviceIdMD5, (ThingFirmware) obj);
                }
            }));
        }
        return q.l0(arrayList2).E(new g() { // from class: lt.n
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f82113a.j0((Throwable) obj);
            }
        }).Y0(new df0.n() { // from class: lt.o
            @Override // df0.n
            public final boolean test(Object obj) {
                return FirmwareUpdateManager.k0((ThingFirmware) obj);
            }
        }).b0().c(ze0.a.g(new d() { // from class: lt.p
            @Override // ze0.d
            public final void a(ze0.b bVar) throws Exception {
                this.f82114a.h0(arrayList, bVar);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L0(IotSeriesBean iotSeriesBean, Throwable th2) throws Exception {
        iotSeriesBean.setCurrentState(EnumIoTSeriesState.IDLE);
        P0(iotSeriesBean);
    }

    private void M(IotSeriesBean iotSeriesBean) {
        StringBuilder sb2 = new StringBuilder();
        int i11 = 0;
        int iG = 0;
        for (i0 i0Var : iotSeriesBean.getIoTDeviceStateList()) {
            if (i0Var.b() == 2) {
                i11++;
                iG += i0Var.g();
            }
            sb2.append("[");
            sb2.append(i0Var.b());
            sb2.append(", ");
            sb2.append(i0Var.g());
            sb2.append("] ");
        }
        qb0.a.f("FirmwareUpdateManager", "checkSeriesIsDownloadingAndDeal " + iotSeriesBean.getId() + " state list: " + ((Object) sb2));
        if (i11 == iotSeriesBean.getIoTDeviceStateList().size()) {
            iotSeriesBean.setCurrentState(EnumIoTSeriesState.DOWNLOADING);
            iotSeriesBean.setProgress(iG / iotSeriesBean.getIoTDeviceStateList().size());
            Iterator<i0> it = iotSeriesBean.getIoTDeviceStateList().iterator();
            while (it.hasNext()) {
                G0(it.next());
            }
        }
    }

    private void M0(List<i0> list) {
        if (list == null) {
            return;
        }
        String strM = u10.a.m();
        e eVar = new e();
        j jVar = new j();
        for (i0 i0Var : list) {
            j jVar2 = new j();
            jVar2.r("type", "SMART.IPCAMERA");
            jVar2.r("model", i0Var.e().getDeviceModel());
            jVar2.r("device_id", i0Var.a());
            eVar.o(jVar2);
        }
        jVar.o("success_upgrade_device_list", eVar);
        jVar.r("user_email", strM);
        f00.e.a().e("firmware_update", "firmware_update_complete", xc0.b.g(jVar));
    }

    private void N(IotSeriesBean iotSeriesBean) {
        StringBuilder sb2 = new StringBuilder();
        int i11 = 0;
        int iG = 0;
        for (i0 i0Var : iotSeriesBean.getIoTDeviceStateList()) {
            int iB = i0Var.b();
            if (iB == 2 || iB == 3 || iB == 1) {
                i11++;
                iG += iB == 3 ? 100 : i0Var.g();
            }
            sb2.append("[");
            sb2.append(i0Var.b());
            sb2.append(", ");
            sb2.append(i0Var.g());
            sb2.append("] ");
        }
        qb0.a.f("FirmwareUpdateManager", "checkSeriesIsDownloadingAndDealForSubDevice " + iotSeriesBean.getId() + " state list: " + ((Object) sb2));
        if (i11 == iotSeriesBean.getIoTDeviceStateList().size()) {
            iotSeriesBean.setCurrentState(EnumIoTSeriesState.DOWNLOADING);
            iotSeriesBean.setProgress(iG / iotSeriesBean.getIoTDeviceStateList().size());
            Iterator<i0> it = iotSeriesBean.getIoTDeviceStateList().iterator();
            while (it.hasNext()) {
                G0(it.next());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N0, reason: merged with bridge method [inline-methods] */
    public void B0(boolean z11) {
        if (this.f46514h.size() == 0) {
            this.f46515i.clear();
        } else {
            Iterator<Map.Entry<String, IotSeriesBean>> it = this.f46515i.entrySet().iterator();
            while (it.hasNext()) {
                if (this.f46514h.get(it.next().getKey()) == null) {
                    it.remove();
                }
            }
            qb0.a.f("FirmwareUpdateManager", "publishRefreshSeriesList SeriesMap.values() size: " + this.f46514h.values().size());
            for (IotSeriesBean iotSeriesBean : this.f46514h.values()) {
                IotSeriesBean iotSeriesBean2 = this.f46515i.get(iotSeriesBean.getId());
                if (iotSeriesBean2 != null) {
                    qb0.a.f("FirmwareUpdateManager", iotSeriesBean2.toString());
                }
                if (iotSeriesBean2 == null || iotSeriesBean2.getCurrentState() != EnumIoTSeriesState.DOWNLOADING) {
                    this.f46515i.put(iotSeriesBean2 != null ? iotSeriesBean2.getId() : iotSeriesBean.getId(), iotSeriesBean);
                    i0 i0Var = iotSeriesBean.getIoTDeviceStateList() != null ? iotSeriesBean.getIoTDeviceStateList().get(0) : null;
                    if (i0Var != null && i0Var.o()) {
                        O(iotSeriesBean);
                    } else if (i0Var == null || i0Var.j() || i0Var.k()) {
                        if (i0Var != null && (i0Var.j() || i0Var.k())) {
                            P(iotSeriesBean);
                            qb0.a.d("FirmwareUpdateManager", "publishRefreshSeriesList: checkSeriesIsInstallingAndDeal");
                        }
                    } else if (!i0Var.p() || z.l(i0Var.e()) || qs.a.f87274a.g(i0Var.e())) {
                        M(iotSeriesBean);
                    } else {
                        N(iotSeriesBean);
                    }
                } else {
                    iotSeriesBean2.replaceAllDevices(iotSeriesBean.getIoTDeviceStateList());
                    X0(iotSeriesBean.getId(), false, false);
                    qb0.a.d("FirmwareUpdateManager", "start(tempIotSeriesBean.getId(), false, false): " + iotSeriesBean.getId());
                }
            }
        }
        this.f46516j.postValue(new ArrayList(this.f46515i.values()));
        if (z11) {
            this.f46517k.postValue(Boolean.FALSE);
        } else {
            this.f46518l.postValue(Boolean.FALSE);
        }
    }

    private void O(IotSeriesBean iotSeriesBean) {
        int i11 = 0;
        int iG = 0;
        for (i0 i0Var : iotSeriesBean.getIoTDeviceStateList()) {
            if (i0Var.b() == 2) {
                i11++;
                iG += i0Var.g();
            }
        }
        if (i11 == iotSeriesBean.getIoTDeviceStateList().size()) {
            iotSeriesBean.setCurrentState(EnumIoTSeriesState.DOWNLOADING);
            iotSeriesBean.setProgress(iG / iotSeriesBean.getIoTDeviceStateList().size());
            Map<DeviceContext, List<i0>> mapC = h0.c(iotSeriesBean.getIoTDeviceStateList());
            for (DeviceContext deviceContext : mapC.keySet()) {
                U(deviceContext, mapC.get(deviceContext));
            }
        }
    }

    private void P(IotSeriesBean iotSeriesBean) {
        if (iotSeriesBean == null || iotSeriesBean.getIoTDeviceStateList() == null) {
            return;
        }
        for (i0 i0Var : iotSeriesBean.getIoTDeviceStateList()) {
            m mVarY = this.f46512f.y(((ALCameraDevice) i0Var.e()).getDeviceIdMD5());
            if (mVarY != null && !mVarY.f()) {
                iotSeriesBean.setCurrentState(EnumIoTSeriesState.INSTALLING);
                iotSeriesBean.setProgress(100);
                qb0.a.d("FirmwareUpdate", "checkSeriesIsInstallingAndDeal: --- camera installing");
                Y(iotSeriesBean, i0Var);
            }
        }
    }

    private void P0(final IotSeriesBean iotSeriesBean) {
        if (iotSeriesBean == null || this.f46515i.size() == 0) {
            this.f46516j.postValue(new ArrayList(this.f46515i.values()));
            return;
        }
        i0 i0Var = iotSeriesBean.getIoTDeviceStateList().get(0);
        boolean z11 = i0Var.j() || i0Var.k();
        boolean z12 = (!i0Var.p() || i0Var.r() || i0Var.s()) ? false : true;
        int i11 = 0;
        int i12 = 0;
        int iG = 0;
        for (i0 i0Var2 : iotSeriesBean.getIoTDeviceStateList()) {
            iG += i0Var2.g();
            if (i0Var2.m()) {
                i11++;
            }
            if (z11 && i0Var2.c() != EnumIoTSeriesState.IDLE) {
                i12++;
            }
        }
        iotSeriesBean.setSuccessCount(i11);
        qb0.a.d("FirmwareUpdate", "refreshSeriesBean  device model/id: " + iotSeriesBean.getModel() + SSLClient.WHITE_SPACE + iotSeriesBean.getId() + " allDevicesCount = " + iotSeriesBean.getIoTDeviceStateList().size() + " downloadSuccessCount = " + i11 + " cameraCompleteCount = " + i12 + " totalProgress = " + iG);
        iotSeriesBean.setProgress(iG / iotSeriesBean.getIoTDeviceStateList().size());
        if (z11) {
            if (i12 == iotSeriesBean.getIoTDeviceStateList().size()) {
                iotSeriesBean.setCurrentState(EnumIoTSeriesState.SUCCESS);
                qb0.a.d("FirmwareUpdate", "refreshSeriesBean setCurrentState EnumIoTSeriesState.SUCCESS");
            } else if (!z12 && iotSeriesBean.getProgress() == 100) {
                iotSeriesBean.setCurrentState(EnumIoTSeriesState.INSTALLING);
                qb0.a.d("FirmwareUpdate", "refreshSeriesBean setCurrentState EnumIoTSeriesState.INSTALLING");
            }
        } else if (iotSeriesBean.getProgress() < 100) {
            if (!z12) {
                iotSeriesBean.setCurrentState(EnumIoTSeriesState.DOWNLOADING);
            }
            qb0.a.d("FirmwareUpdate", "refreshSeriesBean setCurrentState EnumIoTSeriesState.DOWNLOADING");
        } else if (iotSeriesBean.getProgress() == 100) {
            iotSeriesBean.setCurrentState(EnumIoTSeriesState.INSTALLING);
            qb0.a.d("FirmwareUpdate", "refreshSeriesBean setCurrentState EnumIoTSeriesState.INSTALLING");
            if (iotSeriesBean.getDownloadedButNotTransferredList().size() == i11) {
                iotSeriesBean.setCurrentState(EnumIoTSeriesState.SUCCESS);
                this.f46516j.postValue(new ArrayList(this.f46515i.values()));
            } else {
                q.f1(iotSeriesBean.getInstallTime(), TimeUnit.SECONDS).G(new g() { // from class: lt.x
                    @Override // df0.g
                    public final void accept(Object obj) throws Exception {
                        this.f82135a.D0(iotSeriesBean, (Long) obj);
                    }
                }).L0();
            }
        }
        this.f46516j.postValue(new ArrayList(this.f46515i.values()));
    }

    @SuppressLint({"CheckResult"})
    private void Q(final IotSeriesBean iotSeriesBean, final i0 i0Var) {
        m mVarY = this.f46512f.y(i0Var.a());
        if (mVarY != null) {
            mVarY.j(false);
        }
        qb0.a.d("FirmwareUpdate", "doCameraFirmware");
        ((FirmwareRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(i0Var.a(), FirmwareRepository.class)).p0().N0(new g() { // from class: lt.v
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f82129a.l0(iotSeriesBean, i0Var, (StartUpdateFirmwareInfo) obj);
            }
        }, new g() { // from class: lt.w
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f82132a.m0(i0Var, iotSeriesBean, (Throwable) obj);
            }
        });
    }

    private void Q0(final IotSeriesBean iotSeriesBean, final i0 i0Var) {
        CameraComponent cameraComponent = ((ALCameraDevice) i0Var.e()).getCameraComponent();
        if (cameraComponent != null && cameraComponent.hasComponent(ComponentType.BATTERY)) {
            ((BatterySettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(i0Var.a(), BatterySettingRepository.class)).N().G(new g() { // from class: lt.j
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f82103a.E0(i0Var, iotSeriesBean, (Boolean) obj);
                }
            }).E(new g() { // from class: lt.k
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f82106a.F0(i0Var, iotSeriesBean, (Throwable) obj);
                }
            }).L0();
        } else {
            Q(iotSeriesBean, i0Var);
        }
    }

    private FirmwareDownloadState R() {
        FirmwareDownloadState firmwareDownloadState = new FirmwareDownloadState();
        firmwareDownloadState.setDownloadProgress(100);
        firmwareDownloadState.setStatus(3);
        return firmwareDownloadState;
    }

    private ze0.a R0(@NonNull BaseALIoTDevice baseALIoTDevice) {
        return baseALIoTDevice.isSubDevice() ? (baseALIoTDevice.isTapoPowerStrip() || baseALIoTDevice.isTapoSwitchStrip()) ? g0(baseALIoTDevice).upgradeThingFirmware() : f0(baseALIoTDevice).upgradeThingFirmware() : baseALIoTDevice.isRobot() ? ((RobotThingBaseRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.g(baseALIoTDevice.getDeviceIdMD5(), RobotThingBaseRepository.class)).upgradeThingFirmware() : g0(baseALIoTDevice).upgradeThingFirmware();
    }

    private q<Boolean> S(final BaseALIoTDevice baseALIoTDevice, final Map<String, IotSeriesBean> map) {
        return q.m1(X(baseALIoTDevice), W(baseALIoTDevice, true), new c() { // from class: lt.d
            @Override // df0.c
            public final Object apply(Object obj, Object obj2) {
                return FirmwareUpdateManager.o0(baseALIoTDevice, map, (ThingFirmware) obj, (FirmwareDownloadState) obj2);
            }
        });
    }

    @SuppressLint({"CheckResult"})
    private void S0(final i0 i0Var, final IotSeriesBean iotSeriesBean) {
        R0(i0Var.e()).E(new df0.a() { // from class: lt.g0
            @Override // df0.a
            public final void run() throws Exception {
                this.f82088a.G0(i0Var);
            }
        }, new g() { // from class: lt.c
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f82064a.H0(i0Var, iotSeriesBean, (Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public void G0(final i0 i0Var) {
        final IotSeriesBean iotSeriesBean = this.f46515i.get(i0Var.h());
        if (!z.l(i0Var.e()) && !qs.a.f87274a.g(i0Var.e())) {
            if (this.f46515i.size() == 0 || iotSeriesBean == null || !iotSeriesBean.isInSeries(i0Var)) {
                return;
            }
            W(i0Var.e(), false).G(new g() { // from class: lt.h
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f82090a.t0(i0Var, iotSeriesBean, (FirmwareDownloadState) obj);
                }
            }).E(new g() { // from class: lt.i
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f82094a.u0(i0Var, iotSeriesBean, (Throwable) obj);
                }
            }).L0();
            return;
        }
        if (this.f46515i.size() == 0 || iotSeriesBean == null) {
            return;
        }
        final ArrayList arrayList = new ArrayList();
        arrayList.add(i0Var);
        for (i0 i0Var2 : iotSeriesBean.getIoTDeviceStateList()) {
            if (TextUtils.equals(i0Var2.e().getOriginalDeviceIdMD5(), i0Var.a())) {
                arrayList.add(i0Var2);
            }
        }
        W(i0Var.e(), false).G(new g() { // from class: lt.f
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f82077a.q0(arrayList, i0Var, iotSeriesBean, (FirmwareDownloadState) obj);
            }
        }).E(new g() { // from class: lt.g
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f82084a.r0(i0Var, arrayList, iotSeriesBean, (Throwable) obj);
            }
        }).L0();
    }

    private void T0(final i0 i0Var, final IotSeriesBean iotSeriesBean) {
        if (i0Var.n() || i0Var.t()) {
            qb0.a.f("FirmwareUpdateManager", "SKIP-TransferRelated: " + i0Var.e().getDeviceId());
            return;
        }
        if (i0Var.q()) {
            f0(i0Var.e()).H1().G(new g() { // from class: lt.q
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f82116a.I0(i0Var, iotSeriesBean, (RealTimeBatteryInfoResult) obj);
                }
            }).E(new g() { // from class: lt.r
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f82119a.J0(i0Var, iotSeriesBean, (Throwable) obj);
                }
            }).L0();
        } else {
            S0(i0Var, iotSeriesBean);
        }
    }

    private void U(DeviceContext deviceContext, final List<i0> list) {
        if (deviceContext == null || o.b(list)) {
            return;
        }
        i0 i0Var = list.get(0);
        final IotSeriesBean iotSeriesBean = this.f46515i.get(i0Var.h());
        if (this.f46515i.size() == 0 || iotSeriesBean == null || !iotSeriesBean.isInSeries(i0Var)) {
            return;
        }
        this.f46513g.m(i0Var.d(), deviceContext, list, iotSeriesBean.getNewVersion(), i0Var.b() == 2).G(new a(iotSeriesBean, list)).E(new g() { // from class: lt.e
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f82071a.v0(iotSeriesBean, list, (Throwable) obj);
            }
        }).L0();
    }

    private void U0(IotSeriesBean iotSeriesBean, i0 i0Var, boolean z11) {
        i0Var.x(100);
        i0Var.u(z11 ? 3 : FirmwareDownloadState.UPGRADE_STATE_DOWNLOAD_FAIL);
        i0Var.v(z11 ? EnumIoTSeriesState.SUCCESS : EnumIoTSeriesState.INSTALLING);
        if (z11) {
            M0(iotSeriesBean.getIoTDeviceStateList());
        }
        qb0.a.d("FirmwareUpdate", "setCameraFirmwareResult ");
        P0(iotSeriesBean);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V0(IotSeriesBean iotSeriesBean, k kVar, List<i0> list) {
        if (iotSeriesBean == null || o.b(list)) {
            return;
        }
        for (i0 i0Var : list) {
            if (kVar.f()) {
                i0Var.x(kVar.b());
                i0Var.u(e0(2));
            } else if (kVar.h()) {
                i0Var.x(100);
                i0Var.u(e0(3));
            } else {
                i0Var.u(FirmwareDownloadState.UPGRADE_STATE_DOWNLOAD_FAIL);
                i0Var.x(100);
            }
            if (kVar.c() != 0 && kVar.d() != 0) {
                iotSeriesBean.setInstallTime(kVar.c() + kVar.d());
            }
            P0(iotSeriesBean);
            b1(i0Var);
        }
    }

    private q<FirmwareDownloadState> W(BaseALIoTDevice baseALIoTDevice, boolean z11) {
        if (baseALIoTDevice == null || baseALIoTDevice.getDeviceIdMD5() == null) {
            return q.L(new Exception("device is null"));
        }
        final String deviceIdMD5 = baseALIoTDevice.getDeviceIdMD5();
        if (!baseALIoTDevice.isKasa()) {
            return (baseALIoTDevice.isTapoCamera() || baseALIoTDevice.isCameraHub()) ? ((FirmwareRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(deviceIdMD5, FirmwareRepository.class)).V().i0(new l() { // from class: lt.y
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f82137a.w0(deviceIdMD5, (FirmwareUpdateStatus) obj);
                }
            }) : baseALIoTDevice.isTapoSubDevice() ? baseALIoTDevice.isTapoPowerStripChildDevice() ? ((PowerStripRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(baseALIoTDevice.getOriginalDeviceIdMD5(), PowerStripRepository.class)).getFirmwareDownloadState() : baseALIoTDevice.isTapoSwitchChildDevice() ? ((SwitchStripRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(baseALIoTDevice.getOriginalDeviceIdMD5(), SwitchStripRepository.class)).getFirmwareDownloadState() : z11 ? f0(baseALIoTDevice).checkFirmwareDownloadState() : f0(baseALIoTDevice).getFirmwareDownloadState() : baseALIoTDevice.isRobot() ? ((RobotThingBaseRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.g(deviceIdMD5, RobotThingBaseRepository.class)).getFirmwareDownloadState() : g0(baseALIoTDevice).getFirmwareDownloadState();
        }
        return q.h0(R());
    }

    private q<ThingFirmware> X(final BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice == null || baseALIoTDevice.getDeviceIdMD5() == null) {
            return q.h0(new ThingFirmware());
        }
        final String deviceIdMD5 = baseALIoTDevice.getDeviceIdMD5();
        if (baseALIoTDevice.isKasa() && (baseALIoTDevice instanceof ALKasaDevice)) {
            return this.f46513g.i((ALKasaDevice) baseALIoTDevice, false);
        }
        return (baseALIoTDevice.isTapoCamera() || baseALIoTDevice.isCameraHub()) ? ((FirmwareRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(deviceIdMD5, FirmwareRepository.class)).T().P(new l() { // from class: lt.t
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f82124a.x0(deviceIdMD5, baseALIoTDevice, (LatestFirmwareInfo) obj);
            }
        }) : baseALIoTDevice.isRobot() ? ((RobotThingBaseRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.g(deviceIdMD5, RobotThingBaseRepository.class)).getFirmwareLatestInfo() : baseALIoTDevice.isTapoSubDevice() ? baseALIoTDevice.isTapoPowerStripChildDevice() ? ((PowerStripRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(baseALIoTDevice.getOriginalDeviceIdMD5(), PowerStripRepository.class)).getFirmwareLatestInfo() : baseALIoTDevice.isTapoSwitchChildDevice() ? ((SwitchRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(baseALIoTDevice.getOriginalDeviceIdMD5(), SwitchRepository.class)).getFirmwareLatestInfo() : f0(baseALIoTDevice).getFirmwareLatestInfo() : g0(baseALIoTDevice).getFirmwareLatestInfo();
    }

    private void Y(final IotSeriesBean iotSeriesBean, final i0 i0Var) {
        FirmwareRepository firmwareRepository = (FirmwareRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(i0Var.a(), FirmwareRepository.class);
        b bVar = this.f46519m.get(i0Var.a());
        if (bVar != null) {
            bVar.dispose();
        }
        this.f46519m.put(i0Var.a(), firmwareRepository.S().x0(new l() { // from class: lt.d0
            @Override // df0.l
            public final Object apply(Object obj) {
                return FirmwareUpdateManager.y0((ze0.q) obj);
            }
        }).D0(new t20.b(t20.b.f89862d)).N0(new g() { // from class: lt.e0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f82074a.z0(i0Var, iotSeriesBean, (FirmwareUpdateStatus) obj);
            }
        }, new g() { // from class: lt.f0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f82081a.A0(i0Var, iotSeriesBean, (Throwable) obj);
            }
        }));
    }

    @SuppressLint({"CheckResult"})
    private void Y0(@NonNull IotSeriesBean iotSeriesBean) {
        List<i0> ioTDeviceStateList = iotSeriesBean.getIoTDeviceStateList();
        if (!o.b(ioTDeviceStateList) && ioTDeviceStateList.get(0).o()) {
            Map<DeviceContext, List<i0>> mapC = h0.c(ioTDeviceStateList);
            for (DeviceContext deviceContext : mapC.keySet()) {
                U(deviceContext, mapC.get(deviceContext));
            }
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (i0 i0Var : iotSeriesBean.getIoTDeviceStateList()) {
            if (i0Var.j() || i0Var.k()) {
                Q0(iotSeriesBean, i0Var);
            } else if (i0Var.r() || i0Var.s()) {
                String originalDeviceIdMD5 = i0Var.e().getOriginalDeviceIdMD5();
                if (!TextUtils.isEmpty(originalDeviceIdMD5) && !arrayList.contains(originalDeviceIdMD5)) {
                    arrayList.add(originalDeviceIdMD5);
                    i0 i0Var2 = new i0(TPIoTClientManager.W0(originalDeviceIdMD5));
                    i0Var2.u(0);
                    i0Var2.v(EnumIoTSeriesState.IDLE);
                    i0Var2.y(i0Var.h());
                    S0(i0Var2, iotSeriesBean);
                }
            } else if (i0Var.p()) {
                T0(i0Var, iotSeriesBean);
            } else {
                S0(i0Var, iotSeriesBean);
            }
        }
    }

    @SuppressLint({"CheckResult"})
    private void Z0(String str) {
        final IotSeriesBean iotSeriesBean = this.f46515i.get(str);
        if (iotSeriesBean == null || iotSeriesBean.getIoTDeviceStateList().isEmpty()) {
            return;
        }
        i0 i0Var = iotSeriesBean.getIoTDeviceStateList().get(0);
        final boolean zJ = i0Var.j();
        boolean zR = i0Var.r();
        boolean zS = i0Var.s();
        boolean zP = i0Var.p();
        if (zR || zS || !zP) {
            Y0(iotSeriesBean);
        } else {
            L(iotSeriesBean).l(new df0.a() { // from class: lt.b
                @Override // df0.a
                public final void run() throws Exception {
                    this.f82059a.K0(zJ, iotSeriesBean);
                }
            }).m(new g() { // from class: lt.m
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f82111a.L0(iotSeriesBean, (Throwable) obj);
                }
            }).C();
        }
    }

    private void b1(i0 i0Var) {
        BaseALIoTDevice baseALIoTDeviceE;
        if (i0Var.b() != 3 || (baseALIoTDeviceE = i0Var.e()) == null || baseALIoTDeviceE.getDeviceIdMD5() == null || baseALIoTDeviceE.isCamera() || baseALIoTDeviceE.isCameraHub()) {
            return;
        }
        if (baseALIoTDeviceE.isSubDevice()) {
            if (baseALIoTDeviceE.isTapoPowerStrip()) {
                g0(baseALIoTDeviceE).modifyFirmwareLatestInfo(false);
                return;
            } else {
                f0(baseALIoTDeviceE).modifyFirmwareLatestInfo(false);
                return;
            }
        }
        if (baseALIoTDeviceE.isRobot()) {
            ((RobotThingBaseRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.g(baseALIoTDeviceE.getDeviceIdMD5(), RobotThingBaseRepository.class)).modifyFirmwareLatestInfo(false);
        } else {
            g0(baseALIoTDeviceE).modifyFirmwareLatestInfo(false);
        }
    }

    private void c1(i0 i0Var, IotSeriesBean iotSeriesBean) {
        if (z.l(i0Var.e()) || qs.a.f87274a.g(i0Var.e())) {
            Iterator<i0> it = iotSeriesBean.getIoTDeviceStateList().iterator();
            while (it.hasNext()) {
                if (TextUtils.equals(it.next().e().getOriginalDeviceIdMD5(), i0Var.a())) {
                    i0Var.u(FirmwareDownloadState.UPGRADE_STATE_DOWNLOAD_FAIL);
                    i0Var.x(100);
                }
            }
        }
    }

    private int e0(int i11) {
        if (i11 == -1004) {
            return FirmwareDownloadState.UPGRADE_STATE_LOW_BATTERY;
        }
        if (i11 == 1 || i11 == 2) {
            return 2;
        }
        int i12 = 3;
        if (i11 != 3) {
            i12 = 4;
            if (i11 != 4) {
                return FirmwareDownloadState.UPGRADE_STATE_DOWNLOAD_FAIL;
            }
        }
        return i12;
    }

    private AbstractSubThingRepository f0(BaseALIoTDevice baseALIoTDevice) {
        return c30.b.b(baseALIoTDevice.getDeviceIdMD5());
    }

    private AbstractThingRepository g0(BaseALIoTDevice baseALIoTDevice) {
        return c30.b.c(baseALIoTDevice.getDeviceIdMD5());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h0(List list, ze0.b bVar) throws Exception {
        qb0.a.q("FirmwareUpdateManager", "checkHubFirmwareForSubDevice complete needToUpgradeHubList: " + list);
        if (list.isEmpty()) {
            this.f46521o.postValue(new p20.a<>(new n(0, null)));
            bVar.onComplete();
        } else {
            this.f46521o.postValue(new p20.a<>(new n(1, list)));
            bVar.onError(new Throwable("Need to update some hub's firmware."));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void i0(List list, String str, ThingFirmware thingFirmware) throws Exception {
        qb0.a.q("FirmwareUpdateManager", "checkHubFirmwareForSubDevice needToUpgrade: " + thingFirmware.isNeedToUpgrade());
        if (thingFirmware.isNeedToUpgrade()) {
            list.add(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j0(Throwable th2) throws Exception {
        qb0.a.q("FirmwareUpdateManager", "checkHubFirmwareForSubDevice mergeError: " + th2);
        this.f46521o.postValue(new p20.a<>(new n(2, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean k0(ThingFirmware thingFirmware) throws Exception {
        qb0.a.q("FirmwareUpdateManager", "checkHubFirmwareForSubDevice takeUntil 是否需要升级：" + thingFirmware.isNeedToUpgrade());
        return thingFirmware.isNeedToUpgrade();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l0(IotSeriesBean iotSeriesBean, i0 i0Var, StartUpdateFirmwareInfo startUpdateFirmwareInfo) throws Exception {
        Y(iotSeriesBean, i0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m0(i0 i0Var, IotSeriesBean iotSeriesBean, Throwable th2) throws Exception {
        this.f46512f.T(i0Var.a(), "normal", Boolean.FALSE);
        U0(iotSeriesBean, i0Var, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String n0(i0 i0Var) {
        return i0Var.e().getDeviceId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean o0(BaseALIoTDevice baseALIoTDevice, Map map, ThingFirmware thingFirmware, FirmwareDownloadState firmwareDownloadState) throws Exception {
        DeviceContextImpl localIoTDevice;
        if (!thingFirmware.isNeedToUpgrade()) {
            return Boolean.FALSE;
        }
        i0 i0Var = new i0(baseALIoTDevice);
        if (baseALIoTDevice.isKasa()) {
            i0Var.y(baseALIoTDevice.getDeviceModel() + thingFirmware.getFwVer());
            i0Var.w(thingFirmware.getFwUrl());
        } else if (baseALIoTDevice.isTapoCamera() || baseALIoTDevice.isCameraHub()) {
            i0Var.y(baseALIoTDevice.getDeviceModel() + thingFirmware.getFwVer() + thingFirmware.getOemId());
        } else {
            i0Var.y(thingFirmware.getHwId() + thingFirmware.getOemId());
        }
        i0Var.u(firmwareDownloadState.getStatus());
        i0Var.x(firmwareDownloadState.getDownloadProgress());
        qb0.a.f("FirmwareUpdateManager", "getCheckAndDownloadState new IotDeviceStateBean deviceId: " + baseALIoTDevice.getDeviceId());
        IotSeriesBean iotSeriesBean = (IotSeriesBean) map.get(i0Var.h());
        if (iotSeriesBean == null) {
            iotSeriesBean = new IotSeriesBean();
            iotSeriesBean.setId(i0Var.h());
            String deviceModel = baseALIoTDevice.getDeviceModel();
            if ((baseALIoTDevice instanceof ALKasaDevice) && (localIoTDevice = ((ALKasaDevice) baseALIoTDevice).getLocalIoTDevice()) != null && !ac0.b.d(localIoTDevice.getModel())) {
                deviceModel = localIoTDevice.getModel();
            }
            iotSeriesBean.setDeviceType(baseALIoTDevice.getDeviceType());
            iotSeriesBean.setModel(deviceModel);
            iotSeriesBean.setNewVersion(thingFirmware.getFwVer());
            String releaseNote = ac0.b.d(thingFirmware.getReleaseNote()) ? "" : thingFirmware.getReleaseNote();
            if (baseALIoTDevice.isTapoCamera() || baseALIoTDevice.isCameraHub()) {
                releaseNote = releaseNote.replace("\\n", "\n");
            }
            iotSeriesBean.setReleaseNote(releaseNote);
            iotSeriesBean.setCountrySpecs(EnumCountry.fromString(baseALIoTDevice.getSpecs()));
            map.put(i0Var.h(), iotSeriesBean);
        }
        iotSeriesBean.putIotDevice(i0Var);
        qb0.a.f("FirmwareUpdateManager", "getCheckAndDownloadState iotSeriesBean after putIotDevice: " + iotSeriesBean + " allDeviceStateBeans: " + g80.l.l(iotSeriesBean.getIoTDeviceStateList(), new yf0.l() { // from class: lt.z
            @Override // yf0.l
            public final Object invoke(Object obj) {
                return FirmwareUpdateManager.n0((i0) obj);
            }
        }));
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p0(i0 i0Var, Long l11) throws Exception {
        G0(i0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q0(List list, final i0 i0Var, IotSeriesBean iotSeriesBean, FirmwareDownloadState firmwareDownloadState) throws Exception {
        int iE0 = e0(firmwareDownloadState.getStatus());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            i0 i0Var2 = (i0) it.next();
            i0Var2.x(firmwareDownloadState.getDownloadProgress());
            i0Var2.u(iE0);
        }
        if (iE0 == 2) {
            q.f1(2L, TimeUnit.SECONDS).G(new g() { // from class: lt.s
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f82122a.p0(i0Var, (Long) obj);
                }
            }).L0();
        } else if (iE0 == -1001) {
            qb0.a.f("FirmwareUpdateManager", "FAIL-getFirmwareDownloadState downloadState = -1001: " + i0Var.e().getDeviceId());
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                ((i0) it2.next()).x(100);
            }
        } else if (iE0 == 3) {
            qb0.a.f("FirmwareUpdateManager", "SUCCESS-getFirmwareDownloadState: " + i0Var.e().getDeviceId());
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                ((i0) it3.next()).x(100);
            }
        }
        iotSeriesBean.setInstallTime(firmwareDownloadState.getRebootTime() + firmwareDownloadState.getRebootTime());
        P0(iotSeriesBean);
        Iterator it4 = list.iterator();
        while (it4.hasNext()) {
            b1((i0) it4.next());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r0(i0 i0Var, List list, IotSeriesBean iotSeriesBean, Throwable th2) throws Exception {
        qb0.a.q("FirmwareUpdateManager", "getFirmwareDownloadState device: " + i0Var.f() + " Throwable: " + th2);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            i0 i0Var2 = (i0) it.next();
            i0Var2.u(FirmwareDownloadState.UPGRADE_STATE_DOWNLOAD_FAIL);
            i0Var2.x(100);
        }
        qb0.a.f("FirmwareUpdateManager", "FAIL-getFirmwareDownloadState onError: " + i0Var.e().getDeviceId());
        P0(iotSeriesBean);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s0(i0 i0Var, Long l11) throws Exception {
        G0(i0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t0(final i0 i0Var, IotSeriesBean iotSeriesBean, FirmwareDownloadState firmwareDownloadState) throws Exception {
        i0Var.x(firmwareDownloadState.getDownloadProgress());
        int iE0 = e0(firmwareDownloadState.getStatus());
        i0Var.u(iE0);
        if (iE0 == 2) {
            q.f1(2L, TimeUnit.SECONDS).G(new g() { // from class: lt.u
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f82127a.s0(i0Var, (Long) obj);
                }
            }).L0();
        } else if (iE0 == -1001) {
            qb0.a.f("FirmwareUpdateManager", "FAIL-getFirmwareDownloadState downloadState = -1001: " + i0Var.e().getDeviceId());
            i0Var.x(100);
        } else if (iE0 == 3 || iE0 == 4) {
            qb0.a.f("FirmwareUpdateManager", "SUCCESS-getFirmwareDownloadState: " + i0Var.e().getDeviceId());
            i0Var.x(100);
        } else if (iE0 == -1004) {
            qb0.a.f("FirmwareUpdateManager", "FAIL-getFirmwareDownloadState downloadState = -1004: " + i0Var.e().getDeviceId());
            i0Var.x(100);
        }
        iotSeriesBean.setInstallTime(firmwareDownloadState.getRebootTime() + firmwareDownloadState.getRebootTime());
        P0(iotSeriesBean);
        b1(i0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u0(i0 i0Var, IotSeriesBean iotSeriesBean, Throwable th2) throws Exception {
        qb0.a.q("FirmwareUpdateManager", "getFirmwareDownloadState device: " + i0Var.f() + " Throwable: " + th2);
        i0Var.u(FirmwareDownloadState.UPGRADE_STATE_DOWNLOAD_FAIL);
        i0Var.x(100);
        qb0.a.f("FirmwareUpdateManager", "FAIL-getFirmwareDownloadState onError: " + i0Var.e().getDeviceId());
        P0(iotSeriesBean);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v0(IotSeriesBean iotSeriesBean, List list, Throwable th2) throws Exception {
        k kVar = new k();
        kVar.o(false);
        kVar.n(true);
        kVar.p(false);
        V0(iotSeriesBean, kVar, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ FirmwareDownloadState w0(String str, FirmwareUpdateStatus firmwareUpdateStatus) throws Exception {
        this.f46512f.T(str, firmwareUpdateStatus.getStatus(), Boolean.valueOf(firmwareUpdateStatus.getLastUpgradingSuccess()));
        return R();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t x0(String str, BaseALIoTDevice baseALIoTDevice, LatestFirmwareInfo latestFirmwareInfo) throws Exception {
        this.f46512f.J(str, latestFirmwareInfo);
        return q.h0(g20.a.a(baseALIoTDevice, latestFirmwareInfo));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ t y0(q qVar) throws Exception {
        return qVar.q(60L, TimeUnit.SECONDS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z0(i0 i0Var, IotSeriesBean iotSeriesBean, FirmwareUpdateStatus firmwareUpdateStatus) throws Exception {
        this.f46512f.T(i0Var.a(), firmwareUpdateStatus.getStatus(), Boolean.valueOf(firmwareUpdateStatus.getLastUpgradingSuccess()));
        if (!"normal".equals(firmwareUpdateStatus.getStatus())) {
            qb0.a.d("FirmwareUpdate", "getFirmwareUpdateStatus != NORMAL_STATUS");
            return;
        }
        b bVarRemove = this.f46519m.remove(i0Var.a());
        if (bVarRemove != null) {
            bVarRemove.dispose();
        }
        qb0.a.d("FirmwareUpdate", "getFirmwareUpdateStatus == NORMAL_STATUS : getLastUpgradingSuccess = " + firmwareUpdateStatus.getLastUpgradingSuccess());
        U0(iotSeriesBean, i0Var, firmwareUpdateStatus.getLastUpgradingSuccess());
        if (firmwareUpdateStatus.getLastUpgradingSuccess()) {
            this.f46512f.V(i0Var.a());
            ((CommonCameraRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(i0Var.a(), CommonCameraRepository.class)).j2().L0();
        }
    }

    public void K() {
        qb0.a.f("FirmwareUpdateManager", "cancelFirmwareUpdateRequest");
        this.f46515i.clear();
        this.f46516j.postValue(new ArrayList(this.f46515i.values()));
        this.f46522p.dispose();
    }

    public void O0(final boolean z11) {
        this.f46522p = new io.reactivex.disposables.a();
        this.f46514h.clear();
        if (z11) {
            this.f46515i.clear();
            this.f46517k.postValue(Boolean.TRUE);
        } else {
            this.f46518l.postValue(Boolean.TRUE);
        }
        List<BaseALIoTDevice> value = this.f46511e.Q0().getValue();
        if (value == null || value.size() == 0) {
            B0(z11);
            return;
        }
        qb0.a.f("FirmwareUpdateManager", "AllIoTDevicesList size: " + value.size());
        ArrayList arrayList = new ArrayList();
        for (BaseALIoTDevice baseALIoTDevice : value) {
            if (baseALIoTDevice.getDeviceState() == EnumIoTDeviceState.ONLINE && !baseALIoTDevice.isUserRoleTypeDevice()) {
                arrayList.add(baseALIoTDevice);
            }
        }
        qb0.a.f("FirmwareUpdateManager", "OnlineDevices size: " + arrayList.size() + SSLClient.WHITE_SPACE + g80.l.l(arrayList, new a0()));
        if (arrayList.size() == 0) {
            B0(z11);
            return;
        }
        t[] tVarArr = new t[arrayList.size()];
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            tVarArr[i11] = S((BaseALIoTDevice) arrayList.get(i11), this.f46514h);
        }
        this.f46522p.c(q.k0(tVarArr).c1(30L, TimeUnit.SECONDS).R0(jf0.a.c()).B(new df0.a() { // from class: lt.b0
            @Override // df0.a
            public final void run() throws Exception {
                this.f82062a.B0(z11);
            }
        }).E(new g() { // from class: lt.c0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f82067a.C0(z11, (Throwable) obj);
            }
        }).L0());
    }

    public LiveData<Pair<IotSeriesBean, Integer>> V() {
        return this.f46520n;
    }

    public void W0(String str) {
        X0(str, false, true);
    }

    public void X0(String str, boolean z11, boolean z12) {
        IotSeriesBean iotSeriesBean = this.f46515i.get(str);
        if (iotSeriesBean == null || iotSeriesBean.getIoTDeviceStateList().isEmpty()) {
            P0(iotSeriesBean);
            return;
        }
        i0 i0Var = iotSeriesBean.getIoTDeviceStateList().get(0);
        boolean zJ = i0Var.j();
        boolean zP = i0Var.p();
        boolean zL = z.l(i0Var.e());
        boolean zG = qs.a.f87274a.g(i0Var.e());
        if (z11) {
            iotSeriesBean.removeUpdateSuccessDevices();
            if (zJ) {
                Iterator<i0> it = iotSeriesBean.getIoTDeviceStateList().iterator();
                while (it.hasNext()) {
                    it.next().v(EnumIoTSeriesState.IDLE);
                }
            }
        }
        if (z12 && !zJ) {
            for (i0 i0Var2 : iotSeriesBean.getIoTDeviceStateList()) {
                if (i0Var2.n() || i0Var2.t()) {
                    i0Var2.x(100);
                } else {
                    i0Var2.x(0);
                    i0Var2.u(0);
                }
            }
        }
        iotSeriesBean.setCurrentState(zJ ? zP ? EnumIoTSeriesState.CHECKING : EnumIoTSeriesState.INSTALLING : (!zP || zL || zG) ? EnumIoTSeriesState.DOWNLOADING : EnumIoTSeriesState.CHECKING);
        P0(iotSeriesBean);
        Z0(str);
    }

    public LiveData<p20.a<n<List<String>>>> Z() {
        return this.f46521o;
    }

    public IotSeriesBean a0(String str) {
        return this.f46515i.get(str);
    }

    @NonNull
    public List<String> a1(@Nullable List<String> list) {
        if (list == null || list.isEmpty()) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            BaseALIoTDevice baseALIoTDeviceS1 = this.f46511e.s1(it.next());
            if (baseALIoTDeviceS1 != null) {
                arrayList.add(com.tplink.iot.Utils.iot.q.f(AppContext.f64084c, baseALIoTDeviceS1));
            }
        }
        return arrayList;
    }

    public MutableLiveData<List<IotSeriesBean>> b0() {
        return this.f46516j;
    }

    public SingleLiveEvent<Boolean> c0() {
        return this.f46518l;
    }

    public SingleLiveEvent<Boolean> d0() {
        return this.f46517k;
    }
}
