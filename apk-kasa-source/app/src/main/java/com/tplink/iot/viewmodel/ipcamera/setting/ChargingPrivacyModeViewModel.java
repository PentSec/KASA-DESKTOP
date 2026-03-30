package com.tplink.iot.viewmodel.ipcamera.setting;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameraapi.repo.BatterySettingRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.BatteryCapability;
import com.tplink.libtapocameranetwork.model.BatteryStatus;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.ChargingMode;
import com.tplink.libtapocameranetwork.model.OptionSwitch;

/* JADX INFO: loaded from: classes5.dex */
public class ChargingPrivacyModeViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BatterySettingRepository f59852a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CameraComponent f59853b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ObservableBoolean f59854c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ObservableBoolean f59855d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ObservableBoolean f59856e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ObservableBoolean f59857f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ObservableField<String> f59858g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public MutableLiveData<Boolean> f59859i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public MutableLiveData<Boolean> f59860k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public MutableLiveData<Boolean> f59861o;

    class a implements df0.g<Boolean> {
        a() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            ChargingMode chargingModeQ;
            if (!org.apache.commons.lang.b.d(bool) || (chargingModeQ = ChargingPrivacyModeViewModel.this.f59852a.Q()) == null || chargingModeQ.getChargingPrivacyMode() == null || chargingModeQ.getAdapterMode() == null) {
                return;
            }
            ChargingPrivacyModeViewModel.this.f59856e.set(OptionSwitch.isOn(chargingModeQ.getChargingPrivacyMode()));
            ChargingPrivacyModeViewModel.this.f59857f.set(OptionSwitch.isOn(chargingModeQ.getAdapterMode()));
        }
    }

    public ChargingPrivacyModeViewModel(@NonNull Application application, TPCameraDeviceContext tPCameraDeviceContext) {
        BatteryCapability batteryCapabilityW;
        super(application);
        this.f59854c = new ObservableBoolean(false);
        this.f59855d = new ObservableBoolean(false);
        this.f59856e = new ObservableBoolean(false);
        this.f59857f = new ObservableBoolean(false);
        this.f59858g = new ObservableField<>();
        Boolean bool = Boolean.FALSE;
        this.f59859i = new MutableLiveData<>(bool);
        this.f59860k = new MutableLiveData<>(bool);
        this.f59861o = new MutableLiveData<>();
        this.f59852a = (BatterySettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(tPCameraDeviceContext.getDeviceIdMD5(), BatterySettingRepository.class);
        if (tPCameraDeviceContext.getCameraDevice() != null) {
            this.f59853b = tPCameraDeviceContext.getCameraDevice().getCameraComponent();
        }
        CameraComponent cameraComponent = this.f59853b;
        if (cameraComponent != null) {
            if (cameraComponent.isBatteryV1()) {
                this.f59854c.set(true);
                this.f59858g.set(getApplication().getString(R.string.privacy_mode_when_charging_title_short));
                return;
            }
            BatterySettingRepository batterySettingRepository = this.f59852a;
            if (batterySettingRepository == null || (batteryCapabilityW = batterySettingRepository.W()) == null || batteryCapabilityW.getSupportAdapterMode() == null || batteryCapabilityW.getSupportChargingPrivacyMode() == null) {
                return;
            }
            this.f59854c.set(TextUtils.equals(batteryCapabilityW.getSupportChargingPrivacyMode(), "1"));
            this.f59855d.set(TextUtils.equals(batteryCapabilityW.getSupportAdapterMode(), "1"));
            if (this.f59855d.get() && this.f59854c.get()) {
                this.f59858g.set(getApplication().getString(R.string.battery_charging_use_setting));
            }
        }
    }

    private void P() {
        this.f59852a.v0(!this.f59856e.get()).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.j3
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61190a.Y((io.reactivex.disposables.b) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.k3
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61214a.Z((Throwable) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.l3
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61237a.a0((Boolean) obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.m3
            @Override // df0.a
            public final void run() throws Exception {
                this.f61256a.b0();
            }
        }).L0();
    }

    private void Q() {
        this.f59852a.u0(new ChargingMode((this.f59856e.get() ? OptionSwitch.OFF : OptionSwitch.ON).getRaw(), null)).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.n3
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61277a.c0((io.reactivex.disposables.b) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.o3
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61297a.d0((Boolean) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.p3
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61318a.e0((Throwable) obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.q3
            @Override // df0.a
            public final void run() throws Exception {
                this.f61435a.f0();
            }
        }).L0();
    }

    private void S() {
        this.f59852a.X().H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.h3
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61148a.l0((io.reactivex.disposables.b) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.s3
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61475a.m0((Throwable) obj);
            }
        }).G(new a()).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.w3
            @Override // df0.a
            public final void run() throws Exception {
                this.f61619a.k0();
            }
        }).L0();
    }

    private void T() {
        this.f59852a.Y().H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.x3
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61636a.n0((io.reactivex.disposables.b) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.y3
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61654a.o0((Throwable) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.z3
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61668a.p0((Boolean) obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.a4
            @Override // df0.a
            public final void run() throws Exception {
                this.f60373a.q0();
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U(io.reactivex.disposables.b bVar) throws Exception {
        this.f59859i.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            this.f59857f.set(!r2.get());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W(Throwable th2) throws Exception {
        this.f59860k.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void X() throws Exception {
        this.f59859i.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Y(io.reactivex.disposables.b bVar) throws Exception {
        this.f59859i.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z(Throwable th2) throws Exception {
        this.f59860k.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a0(Boolean bool) throws Exception {
        if (org.apache.commons.lang.b.d(bool)) {
            this.f59856e.set(org.apache.commons.lang.b.d(this.f59852a.Z()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b0() throws Exception {
        this.f59859i.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c0(io.reactivex.disposables.b bVar) throws Exception {
        this.f59859i.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d0(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            this.f59856e.set(!r2.get());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e0(Throwable th2) throws Exception {
        this.f59860k.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f0() throws Exception {
        this.f59859i.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g0(io.reactivex.disposables.b bVar) throws Exception {
        this.f59859i.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h0(BatteryStatus batteryStatus) throws Exception {
        if (TextUtils.equals(batteryStatus.getBatteryCharging(), "NO")) {
            this.f59861o.postValue(Boolean.TRUE);
        } else {
            this.f59861o.postValue(Boolean.FALSE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i0(Throwable th2) throws Exception {
        this.f59860k.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j0() throws Exception {
        this.f59859i.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k0() throws Exception {
        this.f59859i.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l0(io.reactivex.disposables.b bVar) throws Exception {
        this.f59859i.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m0(Throwable th2) throws Exception {
        this.f59860k.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n0(io.reactivex.disposables.b bVar) throws Exception {
        this.f59859i.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o0(Throwable th2) throws Exception {
        this.f59860k.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p0(Boolean bool) throws Exception {
        this.f59856e.set(org.apache.commons.lang.b.d(this.f59852a.Z()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q0() throws Exception {
        this.f59859i.postValue(Boolean.FALSE);
    }

    public void N() {
        this.f59852a.u0(new ChargingMode(null, (this.f59857f.get() ? OptionSwitch.OFF : OptionSwitch.ON).getRaw())).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.b4
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f60722a.U((io.reactivex.disposables.b) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.c4
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f60865a.V((Boolean) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.d4
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f60887a.W((Throwable) obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.i3
            @Override // df0.a
            public final void run() throws Exception {
                this.f61168a.X();
            }
        }).L0();
    }

    public void O() {
        if (this.f59855d.get()) {
            Q();
        } else {
            P();
        }
    }

    public void R() {
        this.f59852a.T().H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.r3
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61456a.g0((io.reactivex.disposables.b) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.t3
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61497a.h0((BatteryStatus) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.u3
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61538a.i0((Throwable) obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.v3
            @Override // df0.a
            public final void run() throws Exception {
                this.f61556a.j0();
            }
        }).L0();
    }

    public void r0() {
        if (this.f59855d.get()) {
            S();
        } else {
            T();
        }
    }
}
