package com.tplink.iot.viewmodel.ipcamera.setting;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libcloud.utils.SingleLiveEvent;
import com.tplink.libtapocameraapi.repo.CameraSettingRepository;
import com.tplink.libtapocameraapi.repo.CommonCameraRepository;
import com.tplink.libtapocameraapi.repo.camerahub.CameraHubSettingRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.ComponentType;
import com.tplink.libtapocameranetwork.model.OptionSwitch;
import com.tplink.libtapocameranetwork.model.RebootInfo;
import com.tplink.libtapocameranetwork.model.RebootInfoCache;
import com.tplink.libtpmediastatistics.SSLClient;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
public class AutoRebootSettingViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CameraSettingRepository f59831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CommonCameraRepository f59832b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private CameraHubSettingRepository f59833c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ObservableBoolean f59834d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private io.reactivex.disposables.a f59835e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f59836f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public RebootInfoCache f59837g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private MutableLiveData<RebootInfoCache> f59838i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private SingleLiveEvent<Integer> f59839k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f59840o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f59841p;

    class a implements df0.a {
        a() {
        }

        @Override // df0.a
        public void run() throws Exception {
            AutoRebootSettingViewModel.this.f59834d.set(false);
        }
    }

    class b implements df0.g<io.reactivex.disposables.b> {
        b() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(io.reactivex.disposables.b bVar) throws Exception {
            AutoRebootSettingViewModel.this.f59834d.set(true);
        }
    }

    class c implements df0.a {
        c() {
        }

        @Override // df0.a
        public void run() throws Exception {
            AutoRebootSettingViewModel.this.f59834d.set(false);
        }
    }

    public AutoRebootSettingViewModel(@NonNull Application application, TPCameraDeviceContext tPCameraDeviceContext) {
        super(application);
        this.f59834d = new ObservableBoolean(false);
        this.f59835e = new io.reactivex.disposables.a();
        this.f59838i = new MutableLiveData<>();
        this.f59839k = new SingleLiveEvent<>();
        this.f59840o = false;
        this.f59841p = false;
        this.f59836f = tPCameraDeviceContext.getDeviceIdMD5();
        if (tPCameraDeviceContext.getCameraDevice() != null && tPCameraDeviceContext.getCameraDevice().isCameraHub()) {
            this.f59841p = true;
        }
        this.f59832b = (CommonCameraRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(tPCameraDeviceContext, CommonCameraRepository.class);
        this.f59831a = (CameraSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(tPCameraDeviceContext, CameraSettingRepository.class);
        this.f59833c = (CameraHubSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(tPCameraDeviceContext, CameraHubSettingRepository.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A(CameraComponent cameraComponent) throws Exception {
        this.f59840o = cameraComponent.getComponent(ComponentType.SYSTEM) >= 3;
        H();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B(Boolean bool) throws Exception {
        z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D(io.reactivex.disposables.b bVar) throws Exception {
        this.f59834d.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E(Boolean bool) throws Exception {
        this.f59839k.setValue(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F(Throwable th2) throws Exception {
        this.f59839k.setValue(-1);
    }

    private void H() {
        I();
        this.f59835e.c(u().H(new b()).A(new a()).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.x2
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61635a.B((Boolean) obj);
            }
        }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.y2
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                AutoRebootSettingViewModel.C((Throwable) obj);
            }
        }));
    }

    private void I() {
        RebootInfoCache rebootConfig;
        if (this.f59841p) {
            RebootInfo rebootInfo = this.f59833c.getSettingsData().getRebootInfo();
            rebootConfig = rebootInfo != null ? new RebootInfoCache(OptionSwitch.fromString(rebootInfo.getEnabled()), rebootInfo.getTime()) : null;
        } else {
            rebootConfig = this.f59831a.u0().getRebootConfig();
            this.f59837g = rebootConfig;
        }
        if (rebootConfig != null) {
            this.f59838i.setValue(rebootConfig);
        }
    }

    private ze0.q<Boolean> K(RebootInfo rebootInfo) {
        return this.f59841p ? this.f59833c.m1(rebootInfo) : this.f59831a.N1(rebootInfo);
    }

    private String L(int i11) {
        StringBuilder sb2;
        String str;
        int i12 = (i11 / 60) % 24;
        int i13 = i11 % 60;
        if (i12 < 10) {
            sb2 = new StringBuilder();
            sb2.append("0");
        } else {
            sb2 = new StringBuilder();
            sb2.append("");
        }
        sb2.append(i12);
        String string = sb2.toString();
        if (i13 < 10) {
            str = "0" + i13;
        } else {
            str = "" + i13;
        }
        return string + SSLClient.COLON + str + ":00";
    }

    private ze0.q<Boolean> u() {
        return this.f59841p ? this.f59833c.v0() : this.f59831a.x0();
    }

    private void z() {
        if (this.f59841p) {
            RebootInfo rebootInfo = this.f59833c.getSettingsData().getRebootInfo();
            if (rebootInfo != null) {
                this.f59837g = new RebootInfoCache(OptionSwitch.fromString(rebootInfo.getEnabled()), rebootInfo.getTime());
            }
        } else {
            this.f59837g = this.f59831a.u0().getRebootConfig();
        }
        this.f59838i.setValue(this.f59837g);
    }

    public void G() {
        this.f59835e.c(this.f59832b.V1().N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.w2
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61618a.A((CameraComponent) obj);
            }
        }, new bb.d()));
    }

    public void J(boolean z11, int i11) {
        uo.h.a(this.f59836f, z11, L(i11));
        this.f59835e.c(K(new RebootInfo(null, "0", OptionSwitch.fromBoolean(z11).getRaw(), L(i11), this.f59840o ? 30 : null)).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.t2
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61496a.D((io.reactivex.disposables.b) obj);
            }
        }).A(new c()).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.u2
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61537a.E((Boolean) obj);
            }
        }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.v2
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61555a.F((Throwable) obj);
            }
        }));
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.f59835e.dispose();
    }

    public LiveData<RebootInfoCache> v() {
        return this.f59838i;
    }

    public SingleLiveEvent<Integer> w() {
        return this.f59839k;
    }

    public int y(String str) {
        if (!Pattern.compile("(\\d{2}):(\\d{2}):(\\d{2})").matcher(str).matches()) {
            return 180;
        }
        String[] strArrSplit = str.split(SSLClient.COLON);
        return (Integer.parseInt(strArrSplit[0]) * 60) + Integer.parseInt(strArrSplit[1]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void C(Throwable th2) throws Exception {
    }
}
