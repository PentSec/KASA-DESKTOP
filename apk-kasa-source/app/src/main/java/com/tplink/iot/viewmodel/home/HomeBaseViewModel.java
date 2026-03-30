package com.tplink.iot.viewmodel.home;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import com.tplink.iot.cloud.bean.family.common.FamilyInfo;
import com.tplink.iot.model.home.HomeGroupBean;
import com.tplink.iot.model.home.LocalDeviceBean;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libcommonapi.HomeRepository;
import com.tplink.libiotcloud.repository.ThingCloudRepository;
import com.tplink.libtapocameraapi.firmware.FirmwareManager;
import com.tplink.libtapocameraapi.repo.camerahub.CameraHubSettingRepository;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapoiotapi.repository.parent.HubRepository;
import com.tplink.libtapoiotnetwork.bean.hub.IoTHubDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPHomeLoadingManager;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.repository.FamilyManagerRepository;
import com.tplink.libtpnetwork.IoTNetwork.repository.GroupRepository;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public abstract class HomeBaseViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    TPHomeLoadingManager f58321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    TPIoTClientManager f58322b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    FamilyManagerRepository f58323c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ThingCloudRepository f58324d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    GroupRepository f58325e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    g f58326f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    FirmwareManager f58327g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    HomeRepository f58328i;

    class a implements df0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f58329a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f58330b;

        a(String str, long j11) {
            this.f58329a = str;
            this.f58330b = j11;
        }

        @Override // df0.a
        public void run() throws Exception {
            uo.j.c(this.f58329a, System.currentTimeMillis() - this.f58330b, true);
        }
    }

    class b implements df0.g<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f58332a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f58333b;

        b(String str, long j11) {
            this.f58332a = str;
            this.f58333b = j11;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            if (com.tplink.iot.Utils.n0.d(th2)) {
                com.tplink.iot.Utils.n0.f();
            }
            uo.j.c(this.f58332a, System.currentTimeMillis() - this.f58333b, false);
        }
    }

    HomeBaseViewModel(@NonNull Application application) {
        super(application);
        zp.a aVarG = u10.a.g();
        this.f58321a = (TPHomeLoadingManager) s7.b.a(aVarG, TPHomeLoadingManager.class);
        this.f58322b = (TPIoTClientManager) s7.b.a(aVarG, TPIoTClientManager.class);
        this.f58323c = (FamilyManagerRepository) s7.b.a(aVarG, FamilyManagerRepository.class);
        this.f58324d = (ThingCloudRepository) s7.b.a(aVarG, ThingCloudRepository.class);
        this.f58325e = (GroupRepository) s7.b.a(aVarG, GroupRepository.class);
        this.f58328i = (HomeRepository) s7.b.a(aVarG, HomeRepository.class);
        this.f58327g = (FirmwareManager) s7.b.a(aVarG, FirmwareManager.class);
        this.f58326f = g.g();
    }

    private void F(List<nt.g> list, boolean z11) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (nt.g gVar : list) {
            if (gVar instanceof LocalDeviceBean) {
                BaseALIoTDevice baseALIoTDeviceG = ((LocalDeviceBean) gVar).g();
                if (baseALIoTDeviceG != null) {
                    baseALIoTDeviceG.setCommonDevice(z11);
                    if (!TextUtils.isEmpty(baseALIoTDeviceG.getDeviceId())) {
                        arrayList.add(baseALIoTDeviceG.getDeviceId());
                    }
                }
            } else if (gVar instanceof HomeGroupBean) {
                HomeGroupBean homeGroupBean = (HomeGroupBean) gVar;
                if (!TextUtils.isEmpty(homeGroupBean.i())) {
                    arrayList2.add(homeGroupBean.i());
                }
            }
        }
        u();
        if (!arrayList.isEmpty()) {
            this.f58324d.m1(arrayList, z11).L0();
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        this.f58325e.o0(arrayList2, z11).C();
    }

    public void A(List<nt.g> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (nt.g gVar : list) {
            if (gVar instanceof LocalDeviceBean) {
                LocalDeviceBean localDeviceBean = (LocalDeviceBean) gVar;
                v(localDeviceBean.l());
                if (localDeviceBean.g() != null) {
                    arrayList.add(localDeviceBean.g());
                }
            } else if (gVar instanceof HomeGroupBean) {
                HomeGroupBean homeGroupBean = (HomeGroupBean) gVar;
                z(homeGroupBean.e());
                if (!TextUtils.isEmpty(homeGroupBean.i())) {
                    arrayList2.add(homeGroupBean.i());
                }
            }
        }
        I();
        if (!arrayList.isEmpty()) {
            this.f58328i.p(arrayList);
            w(arrayList);
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        this.f58325e.A(arrayList2).C();
    }

    public void B(boolean z11, String str) {
        nt.g gVarQ = q(z11, str);
        if (gVarQ == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (gVarQ instanceof LocalDeviceBean) {
            LocalDeviceBean localDeviceBean = (LocalDeviceBean) gVarQ;
            v(localDeviceBean.l());
            if (localDeviceBean.g() != null) {
                arrayList.add(localDeviceBean.g());
            }
        } else if (gVarQ instanceof HomeGroupBean) {
            HomeGroupBean homeGroupBean = (HomeGroupBean) gVarQ;
            z(homeGroupBean.e());
            if (!TextUtils.isEmpty(homeGroupBean.i())) {
                arrayList2.add(homeGroupBean.i());
            }
        }
        I();
        if (!arrayList.isEmpty()) {
            this.f58328i.p(arrayList);
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        this.f58325e.A(arrayList2).C();
    }

    public void C(boolean z11, String str) {
        this.f58326f.l(z11, str);
    }

    public void D(boolean z11, String str) {
        this.f58326f.m(z11, str);
    }

    public void E(String str, boolean z11) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        C(false, str);
        this.f58328i.A(str, z11).u(bf0.a.a()).m(new b(str, jCurrentTimeMillis)).l(new a(str, jCurrentTimeMillis)).C();
    }

    public void G(@Nullable BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice == null) {
            return;
        }
        if (!baseALIoTDevice.isHub() || !(baseALIoTDevice.getLocalIoTDevice() instanceof IoTHubDevice)) {
            if (baseALIoTDevice.isCameraHub() && (baseALIoTDevice instanceof ALCameraDevice)) {
                ((CameraHubSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(baseALIoTDevice.getDeviceIdMD5(), CameraHubSettingRepository.class)).x1(!((ALCameraDevice) baseALIoTDevice).isCameraHubSirenOn());
                return;
            }
            return;
        }
        IoTHubDevice ioTHubDevice = (IoTHubDevice) baseALIoTDevice.getLocalIoTDevice();
        HubRepository hubRepository = (HubRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(baseALIoTDevice.getDeviceIdMD5(), HubRepository.class);
        if (ioTHubDevice.isInAlarm()) {
            uo.o.b(baseALIoTDevice.getDeviceIdMD5());
            hubRepository.c3().C();
        } else {
            uo.o.a(baseALIoTDevice.getDeviceIdMD5());
            hubRepository.U2().C();
        }
    }

    public void H() {
        this.f58326f.k();
    }

    protected abstract void I();

    public void o(List<nt.g> list) {
        F(list, true);
    }

    public FamilyInfo p() {
        return this.f58323c.d0();
    }

    public abstract nt.g q(boolean z11, String str);

    boolean r(LocalDeviceBean localDeviceBean) {
        return this.f58323c.u0(localDeviceBean.u(), localDeviceBean.r(), localDeviceBean.i());
    }

    boolean s(HomeGroupBean homeGroupBean) {
        return this.f58323c.v0(homeGroupBean.g());
    }

    boolean t() {
        return wb0.b.i(getApplication()) && wb0.b.h(getApplication());
    }

    public abstract void u();

    @CallSuper
    protected void v(String str) {
        ra0.b.e(str);
    }

    protected abstract void w(List<BaseALIoTDevice> list);

    public void y(List<nt.g> list) {
        F(list, false);
    }

    protected abstract void z(String str);
}
