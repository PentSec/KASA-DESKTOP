package com.tplink.iot.viewmodel.ipcamera.setting;

import android.annotation.SuppressLint;
import android.app.Application;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.AndroidViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libtapocameraapi.firmware.FirmwareManager;
import com.tplink.libtapocameraapi.repo.CameraSettingRepository;
import com.tplink.libtapocameraapi.repo.CommonCameraRepository;
import com.tplink.libtapocameraapi.repo.FirmwareRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.AutoUpdateInfo;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.LatestFirmwareInfo;
import com.tplink.libtapocameranetwork.model.OptionSwitch;

/* JADX INFO: loaded from: classes5.dex */
public class FirmwareCheckViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ObservableField<String> f60042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ObservableField<String> f60043b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ObservableField<String> f60044c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ObservableInt f60045d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ObservableBoolean f60046e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ObservableField<String> f60047f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f60048g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private CameraSettingRepository f60049i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private FirmwareRepository f60050k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private CommonCameraRepository f60051o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private FirmwareManager f60052p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private io.reactivex.disposables.a f60053q;

    public FirmwareCheckViewModel(@NonNull Application application, TPCameraDeviceContext tPCameraDeviceContext) {
        super(application);
        this.f60042a = new ObservableField<>();
        this.f60043b = new ObservableField<>();
        this.f60044c = new ObservableField<>();
        this.f60045d = new ObservableInt(0);
        this.f60046e = new ObservableBoolean(false);
        this.f60047f = new ObservableField<>();
        this.f60053q = new io.reactivex.disposables.a();
        String deviceIdMD5 = tPCameraDeviceContext.getDeviceIdMD5();
        this.f60048g = deviceIdMD5;
        this.f60049i = (CameraSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(deviceIdMD5, CameraSettingRepository.class);
        this.f60050k = (FirmwareRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f60048g, FirmwareRepository.class);
        this.f60051o = (CommonCameraRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f60048g, CommonCameraRepository.class);
        this.f60052p = (FirmwareManager) s7.b.a(tPCameraDeviceContext.getAccountContext(), FirmwareManager.class);
        String string = getApplication().getString(R.string.firmware_version);
        if (this.f60049i.u0().getCameraInfo() != null) {
            this.f60042a.set(string + this.f60049i.u0().getCameraInfo().getSoftwareVer());
        }
        this.f60051o.V1().N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.l8
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61242a.z((CameraComponent) obj);
            }
        }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.m8
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                FirmwareCheckViewModel.A((Throwable) obj);
            }
        });
    }

    private void B() {
        AutoUpdateInfo value = this.f60050k.f66031c.getValue();
        if (this.f60046e.get() && value == null) {
            this.f60050k.R().B(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.q8
                @Override // df0.a
                public final void run() {
                    this.f61440a.C();
                }
            }).L0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v(LatestFirmwareInfo latestFirmwareInfo) throws Exception {
        this.f60052p.J(this.f60048g, latestFirmwareInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w(CameraComponent cameraComponent) throws Exception {
        this.f60046e.set(cameraComponent.isSupportFwAutoUpdate());
        B();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z(CameraComponent cameraComponent) throws Exception {
        this.f60046e.set(cameraComponent.isSupportFwAutoUpdate());
    }

    public void C() {
        AutoUpdateInfo value = this.f60050k.f66031c.getValue();
        if (value != null) {
            this.f60047f.set(AppContext.f64084c.getString(OptionSwitch.isOn(value.getEnabled()) ? R.string.common_on : R.string.common_off));
        }
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.f60053q.dispose();
    }

    public ze0.q<LatestFirmwareInfo> t() {
        return this.f60050k.T().G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.n8
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61282a.v((LatestFirmwareInfo) obj);
            }
        });
    }

    @SuppressLint({"CheckResult"})
    public void u() {
        this.f60051o.V1().N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.o8
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61302a.w((CameraComponent) obj);
            }
        }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.p8
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                FirmwareCheckViewModel.y((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void A(Throwable th2) throws Exception {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void y(Throwable th2) throws Exception {
    }
}
