package com.tplink.iot.viewmodel.ipcamera.setting;

import android.annotation.SuppressLint;
import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libtapocameraapi.repo.TamperDetectionRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.OptionSwitch;
import com.tplink.libtapocameranetwork.model.TamperDetectConfig;

/* JADX INFO: loaded from: classes5.dex */
public class VideoTamperingViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f60342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TamperDetectionRepository f60343b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f60344c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.tplink.libtpmediaother.database.model.e f60345d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final MutableLiveData<Boolean> f60346e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60347f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final MutableLiveData<String> f60348g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final MutableLiveData<Boolean> f60349i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final MutableLiveData<Boolean> f60350k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final io.reactivex.disposables.a f60351o;

    public VideoTamperingViewModel(@NonNull Application application, TPCameraDeviceContext tPCameraDeviceContext) {
        super(application);
        this.f60344c = 3;
        Boolean bool = Boolean.FALSE;
        this.f60346e = new MutableLiveData<>(bool);
        this.f60347f = new MutableLiveData<>(bool);
        this.f60348g = new MutableLiveData<>();
        this.f60349i = new MutableLiveData<>(bool);
        this.f60350k = new MutableLiveData<>(bool);
        this.f60351o = new io.reactivex.disposables.a();
        String deviceIdMD5 = tPCameraDeviceContext.getDeviceIdMD5();
        this.f60342a = deviceIdMD5;
        this.f60343b = (TamperDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(deviceIdMD5, TamperDetectionRepository.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E(com.tplink.libtpmediaother.database.model.e eVar) {
        this.f60345d = eVar;
        this.f60346e.postValue(Boolean.valueOf(eVar.l0()));
        this.f60348g.postValue(this.f60345d.f0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F(io.reactivex.disposables.b bVar) throws Exception {
        this.f60349i.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G() throws Exception {
        this.f60349i.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H(TamperDetectConfig tamperDetectConfig) throws Exception {
        O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I(boolean z11, com.tplink.libtpmediaother.database.model.e eVar) {
        eVar.o1(z11);
        this.f60346e.postValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J(String str, com.tplink.libtpmediaother.database.model.e eVar) {
        eVar.p1(str);
        this.f60348g.postValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K(io.reactivex.disposables.b bVar) throws Exception {
        this.f60349i.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L() throws Exception {
        this.f60349i.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M(TamperDetectConfig tamperDetectConfig, Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            O();
            this.f60347f.postValue(Boolean.valueOf(tamperDetectConfig.getEnabled() != null && OptionSwitch.isOff(tamperDetectConfig.getEnabled())));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N(Throwable th2) throws Exception {
        O();
        this.f60350k.postValue(Boolean.TRUE);
    }

    private void Q() {
        this.f60351o.c(this.f60343b.D().H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.gh
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61144a.F((io.reactivex.disposables.b) obj);
            }
        }).E(new bb.d()).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.hh
            @Override // df0.a
            public final void run() throws Exception {
                this.f61164a.G();
            }
        }).M0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.ih
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61184a.H((TamperDetectConfig) obj);
            }
        }));
    }

    private void R(final boolean z11) {
        z70.o.H(this.f60342a, this.f60344c == 1, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.oh
            @Override // h80.b
            public final void a(Object obj) {
                this.f61312a.I(z11, (com.tplink.libtpmediaother.database.model.e) obj);
            }
        });
    }

    private void S(final String str) {
        z70.o.H(this.f60342a, this.f60344c == 1, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.nh
            @Override // h80.b
            public final void a(Object obj) {
                this.f61291a.J(str, (com.tplink.libtpmediaother.database.model.e) obj);
            }
        });
    }

    private void T(final TamperDetectConfig tamperDetectConfig) {
        this.f60351o.c(this.f60343b.G(tamperDetectConfig).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.jh
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61209a.K((io.reactivex.disposables.b) obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.kh
            @Override // df0.a
            public final void run() throws Exception {
                this.f61232a.L();
            }
        }).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.lh
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61250a.M(tamperDetectConfig, (Boolean) obj);
            }
        }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.mh
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61271a.N((Throwable) obj);
            }
        }));
    }

    private void V(boolean z11) {
        n20.x xVarA = this.f60343b.getTamperSetting().a();
        xVarA.e(z11);
        T(xVarA.g());
    }

    private void X(String str) {
        n20.x xVarA = this.f60343b.getTamperSetting().a();
        xVarA.f(str);
        T(xVarA.g());
    }

    public MutableLiveData<Boolean> A() {
        return this.f60349i;
    }

    public MutableLiveData<String> B() {
        return this.f60348g;
    }

    public MutableLiveData<Boolean> C() {
        return this.f60346e;
    }

    @SuppressLint({"CheckResult"})
    public void D(int i11) {
        this.f60344c = i11;
        if (i11 == 3) {
            Q();
        } else {
            P();
        }
    }

    public void O() {
        n20.x xVarA = this.f60343b.getTamperSetting().a();
        this.f60346e.postValue(Boolean.valueOf(xVarA.c()));
        this.f60348g.postValue(xVarA.b());
    }

    public void P() {
        z70.o.s(this.f60342a, this.f60344c == 1, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.fh
            @Override // h80.b
            public final void a(Object obj) {
                this.f60987a.E((com.tplink.libtpmediaother.database.model.e) obj);
            }
        });
    }

    public void U(boolean z11) {
        if (this.f60344c == 3) {
            V(z11);
        } else {
            R(z11);
        }
        uo.e.p(this.f60342a, z11, this.f60344c != 3);
    }

    public void W(String str) {
        if (this.f60344c == 3) {
            X(str);
        } else {
            S(str);
        }
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.f60351o.dispose();
    }

    public MutableLiveData<Boolean> z() {
        return this.f60350k;
    }
}
