package com.tplink.iot.viewmodel.ipcamera.setting;

import android.app.Application;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.AndroidViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameraapi.firmware.FirmwareManager;
import com.tplink.libtapocameraapi.repo.BatterySettingRepository;
import com.tplink.libtapocameraapi.repo.CameraSettingRepository;
import com.tplink.libtapocameraapi.repo.CommonCameraRepository;
import com.tplink.libtapocameraapi.repo.FirmwareRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.model.AutoUpdateInfo;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.CameraInfoCache;
import com.tplink.libtapocameranetwork.model.ComponentType;
import com.tplink.libtapocameranetwork.model.LatestFirmwareInfo;
import com.tplink.libtapocameranetwork.model.NetworkInfoCache;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.robotnetwork.datamodel.ResetParams;

/* JADX INFO: loaded from: classes5.dex */
public class DeviceDetailInfoViewModel extends AndroidViewModel {
    public ObservableBoolean A;
    public final ObservableBoolean B;
    public ObservableBoolean H;
    public ObservableBoolean I;
    public io.reactivex.disposables.a L;
    private io.reactivex.disposables.b M;
    private CameraSettingRepository P;
    private FirmwareRepository Q;
    private CommonCameraRepository W;
    private FirmwareManager X;

    @Nullable
    private ALCameraDevice Y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ObservableField<String> f59891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ObservableBoolean f59892b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ObservableField<Drawable> f59893c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ObservableField<String> f59894d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ObservableBoolean f59895e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f59896f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ObservableField<String> f59897g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ObservableField<String> f59898i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ObservableField<String> f59899k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ObservableField<String> f59900o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ObservableField<String> f59901p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ObservableField<String> f59902q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ObservableBoolean f59903r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f59904s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ObservableBoolean f59905v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ObservableBoolean f59906w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public ObservableBoolean f59907x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ObservableBoolean f59908y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public ObservableBoolean f59909z;

    public DeviceDetailInfoViewModel(@NonNull Application application, TPCameraDeviceContext tPCameraDeviceContext) {
        super(application);
        this.f59891a = new ObservableField<>("");
        boolean z11 = false;
        this.f59892b = new ObservableBoolean(false);
        this.f59893c = new ObservableField<>();
        this.f59894d = new ObservableField<>();
        this.f59895e = new ObservableBoolean(true);
        this.f59897g = new ObservableField<>();
        this.f59898i = new ObservableField<>();
        this.f59899k = new ObservableField<>();
        this.f59900o = new ObservableField<>();
        this.f59901p = new ObservableField<>();
        this.f59902q = new ObservableField<>();
        this.f59903r = new ObservableBoolean();
        this.f59904s = "";
        this.f59905v = new ObservableBoolean();
        this.f59906w = new ObservableBoolean(false);
        this.f59907x = new ObservableBoolean(false);
        this.f59908y = new ObservableBoolean(false);
        this.f59909z = new ObservableBoolean(false);
        this.A = new ObservableBoolean(false);
        ObservableBoolean observableBoolean = new ObservableBoolean(false);
        this.B = observableBoolean;
        this.H = new ObservableBoolean(false);
        this.I = new ObservableBoolean(false);
        this.L = new io.reactivex.disposables.a();
        this.f59896f = tPCameraDeviceContext.getDeviceIdMD5();
        this.Y = tPCameraDeviceContext.getCameraDevice();
        this.f59906w.set(tPCameraDeviceContext.getCameraDevice() != null && tPCameraDeviceContext.getCameraDevice().isFirmwareSupportIoTCloud());
        this.P = (CameraSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f59896f, CameraSettingRepository.class);
        this.Q = (FirmwareRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f59896f, FirmwareRepository.class);
        this.W = (CommonCameraRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f59896f, CommonCameraRepository.class);
        this.X = (FirmwareManager) s7.b.a(u10.a.g(), FirmwareManager.class);
        ALCameraDevice cameraDevice = TPIoTClientManager.Y0(this.f59896f).getCameraDevice();
        if (cameraDevice != null && cameraDevice.isUserRoleTypeDevice()) {
            z11 = true;
        }
        observableBoolean.set(z11);
    }

    private ze0.q<Boolean> D() {
        ALCameraDevice aLCameraDevice = this.Y;
        return (aLCameraDevice == null || !aLCameraDevice.isUserRoleTypeDevice()) ? this.f59907x.get() ? this.Q.R().i0(new df0.l() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.p4
            @Override // df0.l
            public final Object apply(Object obj) {
                return DeviceDetailInfoViewModel.N((AutoUpdateInfo) obj);
            }
        }) : ze0.q.h0(Boolean.TRUE) : ze0.q.h0(Boolean.TRUE);
    }

    private void H() {
        g20.m mVarY = this.X.y(this.f59896f);
        if (mVarY != null) {
            this.f59892b.set(mVarY.e());
        }
        this.I.set(false);
        (this.f59909z.get() ? D() : ze0.q.m1(this.P.w0(), D(), new df0.c() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.j4
            @Override // df0.c
            public final Object apply(Object obj, Object obj2) {
                return DeviceDetailInfoViewModel.P((Boolean) obj, (Boolean) obj2);
            }
        })).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.k4
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61215a.Q((io.reactivex.disposables.b) obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.l4
            @Override // df0.a
            public final void run() throws Exception {
                this.f61238a.R();
            }
        }).E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.m4
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61257a.S((Throwable) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.n4
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61278a.T((Boolean) obj);
            }
        }).L0();
        CameraInfoCache cameraInfo = this.P.u0().getCameraInfo();
        if (cameraInfo == null) {
            this.L.c(this.W.V1().P(new df0.l() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.o4
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f61298a.V((CameraComponent) obj);
                }
            }).L0());
        } else {
            this.f59891a.set(cameraInfo.getName());
            this.f59897g.set(com.tplink.iot.Utils.iot.m.q(cameraInfo.getModel()));
            this.f59900o.set(cameraInfo.getMac());
            this.f59901p.set(cameraInfo.getHardwareVer());
            if (cameraInfo.getSoftwareVer() != null) {
                this.f59904s = cameraInfo.getSoftwareVer();
                this.f59902q.set(cameraInfo.getSoftwareVer().split(SSLClient.WHITE_SPACE)[0]);
            }
        }
        if (this.f59908y.get()) {
            X();
        }
    }

    private Drawable I(String str) {
        if (str == null) {
            return null;
        }
        int i11 = Integer.parseInt(str);
        if (i11 == 1) {
            return getApplication().getResources().getDrawable(R.mipmap.wifi_1);
        }
        if (i11 == 2 || i11 == 3) {
            return getApplication().getResources().getDrawable(R.mipmap.wifi_2);
        }
        if (i11 != 4) {
            return null;
        }
        return getApplication().getResources().getDrawable(R.mipmap.wifi_3);
    }

    private String J(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return str + "(RSSI)";
    }

    private void K() {
        ALCameraDevice aLCameraDevice = this.Y;
        if (aLCameraDevice == null) {
            return;
        }
        this.f59891a.set(aLCameraDevice.getDeviceAlias());
        this.f59897g.set(com.tplink.iot.Utils.iot.m.q(this.Y.getModel()));
        this.f59900o.set(this.Y.getMacAddress());
        this.f59902q.set(this.Y.getSoftwareVersion().split(SSLClient.WHITE_SPACE)[0]);
        this.f59901p.set(this.Y.getHardwareVersion());
    }

    private boolean M(String str) {
        return ResetParams.WIFI.equals(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean N(AutoUpdateInfo autoUpdateInfo) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O(CameraComponent cameraComponent) throws Exception {
        ObservableBoolean observableBoolean = this.f59906w;
        ALCameraDevice aLCameraDevice = this.Y;
        observableBoolean.set(aLCameraDevice != null && aLCameraDevice.isFirmwareSupportIoTCloud());
        this.f59908y.set(cameraComponent.hasComponent(ComponentType.FIRMWARE));
        this.f59907x.set(cameraComponent.isSupportFwAutoUpdate());
        this.f59909z.set(cameraComponent.isBatCamera());
        this.A.set(cameraComponent.hasComponent(ComponentType.BATTERY));
        if (this.f59905v.get()) {
            H();
        } else {
            K();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean P(Boolean bool, Boolean bool2) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q(io.reactivex.disposables.b bVar) throws Exception {
        this.I.set(true);
        this.L.c(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R() throws Exception {
        this.I.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S(Throwable th2) throws Exception {
        this.I.set(false);
        th2.printStackTrace();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T(Boolean bool) throws Exception {
        NetworkInfoCache networkInfo = this.P.u0().getNetworkInfo();
        if (networkInfo != null) {
            this.H.set(M(networkInfo.getLinkType()));
            this.f59898i.set(networkInfo.getSsid());
            this.f59893c.set(I(networkInfo.getRssi()));
            this.f59894d.set(J(networkInfo.getRssiValue()));
        }
        this.f59899k.set(this.P.u0().getIpAddress());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U(Boolean bool) throws Exception {
        CameraInfoCache cameraInfo = this.P.u0().getCameraInfo();
        if (cameraInfo != null) {
            this.f59891a.set(cameraInfo.getName());
            this.f59897g.set(com.tplink.iot.Utils.iot.m.q(cameraInfo.getModel()));
            this.f59900o.set(cameraInfo.getMac());
            this.f59901p.set(cameraInfo.getHardwareVer());
            if (cameraInfo.getSoftwareVer() != null) {
                this.f59904s = cameraInfo.getSoftwareVer();
                this.f59902q.set(cameraInfo.getSoftwareVer().split(SSLClient.WHITE_SPACE)[0]);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t V(CameraComponent cameraComponent) throws Exception {
        return this.P.B0(cameraComponent).G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.r4
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61457a.U((Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W(LatestFirmwareInfo latestFirmwareInfo) throws Exception {
        qb0.a.f("FirmwareManager", "CameraSetting FirmwareVersion: " + latestFirmwareInfo.getVersion());
        this.X.J(this.f59896f, latestFirmwareInfo);
        if (latestFirmwareInfo.getVersion() != null) {
            this.f59892b.set(true);
        }
    }

    private void X() {
        g20.m mVarY = this.X.y(this.f59896f);
        if (mVarY != null) {
            this.f59892b.set(mVarY.e());
        }
        this.M = this.Q.U().D0(new t20.d(1, 5000)).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.q4
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61436a.W((LatestFirmwareInfo) obj);
            }
        }, new bb.d());
    }

    public ze0.q<Boolean> A() {
        return this.A.get() ? ((BatterySettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f59896f, BatterySettingRepository.class)).N() : ze0.q.h0(Boolean.FALSE);
    }

    public void B() {
        if (!this.f59895e.get() || TextUtils.isEmpty(this.f59894d.get())) {
            this.f59895e.set(true);
        } else {
            this.f59895e.set(false);
        }
    }

    public void C() {
        this.L.dispose();
    }

    @Nullable
    public ALCameraDevice E() {
        return this.Y;
    }

    public void F() {
        this.L.c(this.W.V1().M0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.i4
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61169a.O((CameraComponent) obj);
            }
        }));
    }

    public String G() {
        return this.f59896f;
    }

    public boolean L() {
        ALCameraDevice aLCameraDevice = this.Y;
        return aLCameraDevice != null && aLCameraDevice.isSubDevice();
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        io.reactivex.disposables.b bVar = this.M;
        if (bVar != null && !bVar.isDisposed()) {
            this.M.dispose();
        }
        io.reactivex.disposables.a aVar = this.L;
        if (aVar == null || aVar.isDisposed()) {
            return;
        }
        this.L.dispose();
    }

    public ze0.q<Boolean> z() {
        if (L()) {
            ALCameraDevice aLCameraDevice = this.Y;
            String parentDeviceIDMD5 = aLCameraDevice != null ? aLCameraDevice.getParentDeviceIDMD5() : null;
            if (!TextUtils.isEmpty(parentDeviceIDMD5)) {
                return ((FirmwareRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(parentDeviceIDMD5, FirmwareRepository.class)).T().i0(new com.tplink.iot.viewmodel.iothub.e());
            }
        }
        return ze0.q.h0(Boolean.FALSE);
    }
}
