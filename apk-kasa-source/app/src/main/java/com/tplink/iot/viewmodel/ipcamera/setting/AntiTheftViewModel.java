package com.tplink.iot.viewmodel.ipcamera.setting;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.tplink.libtapocameraapi.repo.AntiTheftRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.AntiTheftStatus;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class AntiTheftViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f59795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AntiTheftRepository f59796b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final io.reactivex.disposables.a f59797c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final MediatorLiveData<Boolean> f59798d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final MediatorLiveData<Boolean> f59799e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final MutableLiveData<Boolean> f59800f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final MutableLiveData<Boolean> f59801g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableBoolean f59802i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableBoolean f59803k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ObservableBoolean f59804o;

    public AntiTheftViewModel(@NonNull Application application, TPCameraDeviceContext tPCameraDeviceContext) {
        super(application);
        MediatorLiveData<Boolean> mediatorLiveData = new MediatorLiveData<>();
        this.f59798d = mediatorLiveData;
        MediatorLiveData<Boolean> mediatorLiveData2 = new MediatorLiveData<>();
        this.f59799e = mediatorLiveData2;
        this.f59800f = new MutableLiveData<>();
        this.f59801g = new MutableLiveData<>();
        this.f59802i = new ObservableBoolean(false);
        this.f59803k = new ObservableBoolean(false);
        this.f59804o = new ObservableBoolean(false);
        String deviceIdMD5 = tPCameraDeviceContext.getDeviceIdMD5();
        this.f59795a = deviceIdMD5;
        AntiTheftRepository antiTheftRepository = (AntiTheftRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(deviceIdMD5, AntiTheftRepository.class);
        this.f59796b = antiTheftRepository;
        this.f59797c = new io.reactivex.disposables.a();
        MutableLiveData<Boolean> mutableLiveDataH = antiTheftRepository.H();
        Objects.requireNonNull(mediatorLiveData);
        mediatorLiveData.addSource(mutableLiveDataH, new com.tplink.iot.viewmodel.ipcamera.play.n6(mediatorLiveData));
        mediatorLiveData2.addSource(antiTheftRepository.J(), new Observer() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.o1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f61295a.S((AntiTheftStatus) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J(io.reactivex.disposables.b bVar) throws Exception {
        this.f59800f.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K(Throwable th2) throws Exception {
        th2.printStackTrace();
        this.f59801g.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L() throws Exception {
        this.f59800f.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M(io.reactivex.disposables.b bVar) throws Exception {
        this.f59800f.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N(Throwable th2) throws Exception {
        th2.printStackTrace();
        this.f59801g.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O() throws Exception {
        this.f59800f.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P(io.reactivex.disposables.b bVar) throws Exception {
        this.f59800f.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q(Throwable th2) throws Exception {
        this.f59801g.postValue(Boolean.TRUE);
        th2.printStackTrace();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R() throws Exception {
        this.f59800f.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S(AntiTheftStatus antiTheftStatus) {
        if (antiTheftStatus.getStatus() == null || antiTheftStatus.getStatus().intValue() != 1) {
            this.f59799e.postValue(Boolean.FALSE);
        } else {
            this.f59799e.postValue(Boolean.TRUE);
        }
    }

    public void A() {
        this.f59802i.set(!r0.get());
    }

    public void B() {
        this.f59803k.set(!r0.get());
    }

    public void C() {
        this.f59804o.set(!r0.get());
    }

    public MutableLiveData<Boolean> D() {
        return this.f59798d;
    }

    public void E() {
        this.f59797c.c(this.f59796b.I().H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.v1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61554a.M((io.reactivex.disposables.b) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.w1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61617a.N((Throwable) obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.x1
            @Override // df0.a
            public final void run() throws Exception {
                this.f61634a.O();
            }
        }).L0());
    }

    public MediatorLiveData<Boolean> F() {
        return this.f59799e;
    }

    public MutableLiveData<Boolean> G() {
        return this.f59800f;
    }

    public MutableLiveData<Boolean> H() {
        return this.f59801g;
    }

    public void I() {
        this.f59797c.c(this.f59796b.G().H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.s1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61473a.P((io.reactivex.disposables.b) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.t1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61495a.Q((Throwable) obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.u1
            @Override // df0.a
            public final void run() throws Exception {
                this.f61536a.R();
            }
        }).L0());
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.f59797c.dispose();
    }

    public void z() {
        this.f59797c.c(this.f59796b.F().H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.p1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61316a.J((io.reactivex.disposables.b) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.q1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61433a.K((Throwable) obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.r1
            @Override // df0.a
            public final void run() throws Exception {
                this.f61454a.L();
            }
        }).L0());
    }
}
