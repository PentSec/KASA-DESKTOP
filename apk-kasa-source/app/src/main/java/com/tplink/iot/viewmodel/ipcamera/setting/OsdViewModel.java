package com.tplink.iot.viewmodel.ipcamera.setting;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libtapocameraapi.repo.CommonCameraRepository;
import com.tplink.libtapocameraapi.repo.OsdRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.ComponentType;
import com.tplink.libtapocameranetwork.model.OptionSwitch;
import com.tplink.libtapocameranetwork.model.OsdInfoCache;
import com.tplink.libtpmediastatistics.SSLClient;

/* JADX INFO: loaded from: classes5.dex */
public class OsdViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ObservableBoolean f60240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ObservableBoolean f60241b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ObservableBoolean f60242c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ObservableBoolean f60243d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ObservableField<String> f60244e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ObservableBoolean f60245f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ObservableBoolean f60246g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private OsdInfoCache f60247i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private OsdRepository f60248k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private CommonCameraRepository f60249o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f60250p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private io.reactivex.disposables.a f60251q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60252r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60253s;

    public OsdViewModel(@NonNull Application application, TPCameraDeviceContext tPCameraDeviceContext) {
        super(application);
        this.f60240a = new ObservableBoolean(false);
        this.f60241b = new ObservableBoolean(false);
        this.f60242c = new ObservableBoolean(false);
        this.f60243d = new ObservableBoolean(false);
        this.f60244e = new ObservableField<>();
        this.f60245f = new ObservableBoolean(false);
        this.f60246g = new ObservableBoolean(false);
        this.f60251q = new io.reactivex.disposables.a();
        this.f60252r = new MutableLiveData<>();
        this.f60253s = new MutableLiveData<>();
        String deviceIdMD5 = tPCameraDeviceContext.getDeviceIdMD5();
        this.f60250p = deviceIdMD5;
        this.f60249o = (CommonCameraRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(deviceIdMD5, CommonCameraRepository.class);
        this.f60248k = (OsdRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f60250p, OsdRepository.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A(io.reactivex.disposables.b bVar) throws Exception {
        this.f60240a.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B() throws Exception {
        this.f60240a.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C(Boolean bool) throws Exception {
        K();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F(String str, Boolean bool) throws Exception {
        this.f60240a.set(false);
        OsdInfoCache osdInfoCache = this.f60247i;
        if (osdInfoCache != null) {
            osdInfoCache.setName(str);
            this.f60247i.setEnable(this.f60242c.get() ? OptionSwitch.ON : OptionSwitch.OFF);
            this.f60247i.setTextEnable(this.f60243d.get() ? OptionSwitch.ON : OptionSwitch.OFF);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G(boolean z11, boolean z12, Throwable th2) throws Exception {
        if (z11) {
            this.f60243d.set(!r1.get());
        } else {
            if (!this.f60245f.get() && z12) {
                this.f60243d.set(!r1.get());
            }
            this.f60242c.set(!r1.get());
        }
        this.f60240a.set(false);
        this.f60253s.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H(Boolean bool) throws Exception {
        this.f60240a.set(false);
        OsdInfoCache osdInfoCache = this.f60247i;
        if (osdInfoCache != null) {
            osdInfoCache.setLogoEnable(this.f60246g.get() ? OptionSwitch.ON : OptionSwitch.OFF);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I(Throwable th2) throws Exception {
        this.f60246g.set(!r2.get());
        this.f60240a.set(false);
        this.f60253s.postValue(Boolean.TRUE);
    }

    private void K() {
        OsdInfoCache osdInfoCache = this.f60248k.getOsdInfoCache();
        this.f60247i = osdInfoCache;
        ObservableBoolean observableBoolean = this.f60242c;
        OptionSwitch enable = osdInfoCache.getEnable();
        OptionSwitch optionSwitch = OptionSwitch.ON;
        observableBoolean.set(enable == optionSwitch);
        this.f60243d.set(this.f60247i.getTextEnable() == optionSwitch);
        N();
        if (this.f60245f.get()) {
            this.f60246g.set(this.f60247i.getLogoEnable() == optionSwitch);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z(CameraComponent cameraComponent) {
        this.f60241b.set(cameraComponent.hasComponent(ComponentType.BAT_CAM_OSD));
        this.f60245f.set(cameraComponent.isSupportOsdLogo());
        if (this.f60241b.get()) {
            this.f60245f.set(true);
        }
        this.f60251q.c(this.f60248k.L(this.f60241b.get(), this.f60245f.get()).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.pe
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61377a.A((io.reactivex.disposables.b) obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.qe
            @Override // df0.a
            public final void run() throws Exception {
                this.f61446a.B();
            }
        }).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.re
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61467a.C((Boolean) obj);
            }
        }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.se
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                OsdViewModel.D((Throwable) obj);
            }
        }));
    }

    public void J() {
        this.f60251q.c(this.f60249o.V1().N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.le
            @Override // df0.g
            public final void accept(Object obj) {
                this.f61247a.z((CameraComponent) obj);
            }
        }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.me
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                OsdViewModel.E((Throwable) obj);
            }
        }));
    }

    public void L(final boolean z11) {
        final boolean z12 = true;
        this.f60240a.set(true);
        String str = this.f60244e.get();
        final String str2 = SSLClient.WHITE_SPACE;
        if (str != null && this.f60244e.get().length() != 0) {
            str2 = this.f60244e.get();
        }
        if (this.f60245f.get() || this.f60242c.get() || !this.f60243d.get()) {
            z12 = false;
        } else {
            this.f60243d.set(false);
        }
        this.f60251q.c(this.f60248k.T(this.f60241b.get(), this.f60242c.get(), this.f60243d.get(), str2, this.f60245f.get()).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.je
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61203a.F(str2, (Boolean) obj);
            }
        }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.ke
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61227a.G(z11, z12, (Throwable) obj);
            }
        }));
    }

    public void M() {
        this.f60240a.set(true);
        this.f60251q.c(this.f60248k.U(this.f60241b.get(), this.f60246g.get()).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.ne
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61288a.H((Boolean) obj);
            }
        }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.oe
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61307a.I((Throwable) obj);
            }
        }));
    }

    public void N() {
        OsdInfoCache osdInfoCache = this.f60247i;
        if (osdInfoCache != null) {
            this.f60244e.set(SSLClient.WHITE_SPACE.equals(osdInfoCache.getName()) ? "" : this.f60247i.getName());
        }
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.f60251q.dispose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void D(Throwable th2) throws Exception {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void E(Throwable th2) throws Exception {
    }
}
