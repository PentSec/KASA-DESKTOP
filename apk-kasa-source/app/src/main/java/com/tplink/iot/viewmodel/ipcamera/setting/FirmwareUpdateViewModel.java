package com.tplink.iot.viewmodel.ipcamera.setting;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libtapocameraapi.firmware.FirmwareManager;
import com.tplink.libtapocameraapi.repo.BatterySettingRepository;
import com.tplink.libtapocameraapi.repo.CameraSettingRepository;
import com.tplink.libtapocameraapi.repo.CommonCameraRepository;
import com.tplink.libtapocameraapi.repo.FirmwareRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.bean.CameraAvatarInfo;
import com.tplink.libtapocameranetwork.model.AutoUpdateInfo;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.ComponentType;
import com.tplink.libtapocameranetwork.model.FirmwareUpdateStatus;
import com.tplink.libtapocameranetwork.model.FirmwareUpgradeStatus;
import com.tplink.libtapocameranetwork.model.LatestFirmwareInfo;
import com.tplink.libtapocameranetwork.model.OptionSwitch;
import com.tplink.libtapocameranetwork.model.StartUpdateFirmwareInfo;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class FirmwareUpdateViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ObservableInt f60054a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ObservableBoolean f60055b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ObservableField<String> f60056c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ObservableField<String> f60057d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ObservableField<String> f60058e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ObservableField<String> f60059f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ObservableBoolean f60060g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ObservableBoolean f60061i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ObservableField<String> f60062k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ObservableField<FirmwareUpgradeStatus> f60063o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ObservableBoolean f60064p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public MutableLiveData<p20.a<Boolean>> f60065q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public io.reactivex.disposables.a f60066r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private FirmwareRepository f60067s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private CommonCameraRepository f60068v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private FirmwareManager f60069w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private String f60070x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private ALCameraDevice f60071y;

    public FirmwareUpdateViewModel(@NonNull Application application, TPCameraDeviceContext tPCameraDeviceContext) {
        super(application);
        this.f60054a = new ObservableInt(0);
        this.f60055b = new ObservableBoolean(false);
        this.f60056c = new ObservableField<>();
        this.f60057d = new ObservableField<>();
        this.f60058e = new ObservableField<>();
        this.f60059f = new ObservableField<>();
        this.f60060g = new ObservableBoolean(false);
        this.f60061i = new ObservableBoolean(false);
        this.f60062k = new ObservableField<>();
        this.f60063o = new ObservableField<>(FirmwareUpgradeStatus.UPDATE_ENABLE);
        this.f60064p = new ObservableBoolean(false);
        this.f60065q = new MutableLiveData<>();
        this.f60066r = new io.reactivex.disposables.a();
        this.f60070x = tPCameraDeviceContext.getDeviceIdMD5();
        this.f60071y = tPCameraDeviceContext.getCameraDevice();
        this.f60067s = (FirmwareRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f60070x, FirmwareRepository.class);
        this.f60068v = (CommonCameraRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f60070x, CommonCameraRepository.class);
        FirmwareManager firmwareManager = (FirmwareManager) s7.b.a(u10.a.g(), FirmwareManager.class);
        this.f60069w = firmwareManager;
        g20.m mVarY = firmwareManager.y(this.f60070x);
        if (mVarY != null) {
            c0(mVarY);
            this.f60066r.c(this.f60068v.V1().N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.r8
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f61461a.M((CameraComponent) obj);
                }
            }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.v8
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    FirmwareUpdateViewModel.N((Throwable) obj);
                }
            }));
        } else {
            this.f60066r.c(this.f60068v.V1().G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.w8
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f61623a.O((CameraComponent) obj);
                }
            }).N(new df0.n() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.x8
                @Override // df0.n
                public final boolean test(Object obj) {
                    return FirmwareUpdateViewModel.P((CameraComponent) obj);
                }
            }).P(new df0.l() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.y8
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f61659a.R((CameraComponent) obj);
                }
            }).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.z8
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    FirmwareUpdateViewModel.S((LatestFirmwareInfo) obj);
                }
            }, new bb.d()));
        }
        G();
        ALCameraDevice cameraDevice = tPCameraDeviceContext.getCameraDevice();
        if (cameraDevice != null) {
            this.f60056c.set(cameraDevice.getDeviceAlias());
        }
    }

    private void C() {
        final io.reactivex.disposables.a aVar = new io.reactivex.disposables.a();
        aVar.c(this.f60067s.S().x0(new df0.l() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.c9
            @Override // df0.l
            public final Object apply(Object obj) {
                return FirmwareUpdateViewModel.L((ze0.q) obj);
            }
        }).D0(new t20.b(t20.b.f89862d)).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.d9
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f60892a.J(aVar, (FirmwareUpdateStatus) obj);
            }
        }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.s8
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61480a.K((Throwable) obj);
            }
        }));
    }

    private void G() {
        CameraAvatarInfo cameraAvatarInfo;
        ALCameraDevice cameraDevice = TPIoTClientManager.Y0(this.f60070x).getCameraDevice();
        if (cameraDevice == null || (cameraAvatarInfo = cameraDevice.getCameraAvatarInfo()) == null || TextUtils.isEmpty(cameraAvatarInfo.getAvatarName())) {
            this.f60057d.set(getApplication().getString(R.string.onBoarding_set_location_home));
        } else {
            this.f60057d.set(com.tplink.iot.view.ipcamera.setting.i3.c(getApplication(), cameraAvatarInfo.getAvatarName(), cameraAvatarInfo.getAvatarDefault().booleanValue()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J(io.reactivex.disposables.a aVar, FirmwareUpdateStatus firmwareUpdateStatus) throws Exception {
        this.f60069w.T(this.f60070x, firmwareUpdateStatus.getStatus(), Boolean.valueOf(firmwareUpdateStatus.getLastUpgradingSuccess()));
        if (!"normal".equals(firmwareUpdateStatus.getStatus())) {
            qb0.a.d("FirmwareUpdate", "getFirmwareUpdateStatus != NORMAL_STATUS");
            return;
        }
        aVar.dispose();
        qb0.a.d("FirmwareUpdate", "getFirmwareUpdateStatus == NORMAL_STATUS : getLastUpgradingSuccess = " + firmwareUpdateStatus.getLastUpgradingSuccess());
        if (firmwareUpdateStatus.getLastUpgradingSuccess()) {
            X();
        }
        Y(firmwareUpdateStatus.getLastUpgradingSuccess());
        this.f60068v.j2().L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K(Throwable th2) throws Exception {
        this.f60069w.T(this.f60070x, "normal", Boolean.FALSE);
        th2.printStackTrace();
        Y(false);
        qb0.a.f("FirmwareUpdate", "getFirmwareUpdateStatus error");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t L(ze0.q qVar) throws Exception {
        return qVar.q(60L, TimeUnit.SECONDS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M(CameraComponent cameraComponent) throws Exception {
        this.f60060g.set(cameraComponent.isSupportFwAutoUpdate());
        this.f60061i.set(cameraComponent.hasComponent(ComponentType.BATTERY));
        V();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O(CameraComponent cameraComponent) throws Exception {
        this.f60060g.set(cameraComponent.isSupportFwAutoUpdate());
        this.f60061i.set(cameraComponent.hasComponent(ComponentType.BATTERY));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean P(CameraComponent cameraComponent) throws Exception {
        return cameraComponent.hasComponent(ComponentType.FIRMWARE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q(LatestFirmwareInfo latestFirmwareInfo) throws Exception {
        this.f60069w.J(this.f60070x, latestFirmwareInfo);
        g20.m mVar = new g20.m();
        mVar.i(latestFirmwareInfo.getVersion());
        mVar.g(latestFirmwareInfo.getRelease_log());
        mVar.h(latestFirmwareInfo.getType());
        c0(mVar);
        V();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t R(CameraComponent cameraComponent) throws Exception {
        return this.f60067s.T().G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.u8
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61543a.Q((LatestFirmwareInfo) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T(StartUpdateFirmwareInfo startUpdateFirmwareInfo) throws Exception {
        C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U(Throwable th2) throws Exception {
        Y(false);
        this.f60069w.T(this.f60070x, "normal", Boolean.FALSE);
    }

    private void V() {
        AutoUpdateInfo value = this.f60067s.f66031c.getValue();
        if (this.f60060g.get() && value == null) {
            this.f60067s.R().B(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.t8
                @Override // df0.a
                public final void run() {
                    this.f61501a.a0();
                }
            }).L0();
        }
    }

    private void X() {
        this.f60069w.V(this.f60070x);
        uo.h.u(this.f60070x);
    }

    private void Y(boolean z11) {
        this.f60055b.set(false);
        this.f60065q.postValue(new p20.a<>(Boolean.valueOf(z11)));
    }

    private void c0(g20.m mVar) {
        this.f60058e.set(mVar.d());
        this.f60059f.set(mVar.a() != null ? mVar.a().replace("\\n", "\n") : "");
    }

    public void B(@NonNull io.reactivex.disposables.b bVar) {
        if (this.f60066r.isDisposed()) {
            this.f60066r = new io.reactivex.disposables.a();
        }
        this.f60066r.c(bVar);
    }

    public ze0.q<Boolean> D() {
        if (I()) {
            ALCameraDevice aLCameraDevice = this.f60071y;
            String parentDeviceIDMD5 = aLCameraDevice != null ? aLCameraDevice.getParentDeviceIDMD5() : null;
            if (!TextUtils.isEmpty(parentDeviceIDMD5)) {
                return ((FirmwareRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(parentDeviceIDMD5, FirmwareRepository.class)).U().i0(new com.tplink.iot.viewmodel.iothub.e());
            }
        }
        return ze0.q.h0(Boolean.FALSE);
    }

    public ze0.q<Boolean> E() {
        return this.f60061i.get() ? ((BatterySettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f60070x, BatterySettingRepository.class)).N() : ze0.q.h0(Boolean.FALSE);
    }

    @Nullable
    public ALCameraDevice F() {
        return this.f60071y;
    }

    public boolean H() {
        ALCameraDevice aLCameraDevice = this.f60071y;
        return aLCameraDevice != null && aLCameraDevice.isCameraHub();
    }

    public boolean I() {
        ALCameraDevice aLCameraDevice = this.f60071y;
        return aLCameraDevice != null && aLCameraDevice.isSubDevice();
    }

    public void W() {
        uo.h.t(this.f60070x);
    }

    public void Z() {
        g20.m mVarY = this.f60069w.y(this.f60070x);
        if (mVarY != null) {
            mVarY.j(false);
        }
        if (this.f60066r.isDisposed()) {
            this.f60066r = new io.reactivex.disposables.a();
        }
        this.f60066r.c(this.f60067s.p0().N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.a9
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f60378a.T((StartUpdateFirmwareInfo) obj);
            }
        }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.b9
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f60727a.U((Throwable) obj);
            }
        }));
    }

    public void a0() {
        AutoUpdateInfo value = this.f60067s.f66031c.getValue();
        if (value != null) {
            this.f60062k.set(AppContext.f64084c.getString(OptionSwitch.isOn(value.getEnabled()) ? R.string.common_on : R.string.common_off));
        }
    }

    public ze0.q<Boolean> b0() {
        return ((CameraSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f60070x, CameraSettingRepository.class)).getDeviceInfo();
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.f60066r.dispose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void N(Throwable th2) throws Exception {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void S(LatestFirmwareInfo latestFirmwareInfo) throws Exception {
    }
}
