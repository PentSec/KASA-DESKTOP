package com.tplink.iot.viewmodel.ipcamera.setting.smartlight;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.viewmodel.ipcamera.play.x0;
import com.tplink.iot.viewmodel.ipcamera.setting.smartlight.SmartNightLightViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameraapi.repo.SmartLightRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtpnetwork.IoTNetwork.repository.base.d;
import df0.g;
import io.reactivex.disposables.b;
import java.util.Objects;
import p20.a;

/* JADX INFO: loaded from: classes5.dex */
public class SmartNightLightViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ObservableBoolean f61488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ObservableBoolean f61489b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public MutableLiveData<a<String>> f61490c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private SmartLightRepository f61491d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private MediatorLiveData<Boolean> f61492e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private io.reactivex.disposables.a f61493f;

    public SmartNightLightViewModel(@NonNull Application application, TPCameraDeviceContext tPCameraDeviceContext) {
        super(application);
        this.f61488a = new ObservableBoolean(false);
        this.f61489b = new ObservableBoolean(false);
        this.f61490c = new MutableLiveData<>();
        this.f61492e = new MediatorLiveData<>();
        this.f61493f = new io.reactivex.disposables.a();
        this.f61491d = (SmartLightRepository) d.e(tPCameraDeviceContext.getDeviceIdMD5(), SmartLightRepository.class);
        D();
        C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A() throws Exception {
        this.f61489b.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B(Throwable th2) throws Exception {
        this.f61490c.postValue(new a<>(getApplication().getString(R.string.general_failed)));
    }

    private void D() {
        this.f61492e.removeSource(this.f61491d.D());
        MediatorLiveData<Boolean> mediatorLiveData = this.f61492e;
        MutableLiveData<Boolean> mutableLiveDataD = this.f61491d.D();
        MediatorLiveData<Boolean> mediatorLiveData2 = this.f61492e;
        Objects.requireNonNull(mediatorLiveData2);
        mediatorLiveData.addSource(mutableLiveDataD, new x0(mediatorLiveData2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v(b bVar) throws Exception {
        this.f61489b.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w() throws Exception {
        this.f61489b.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z(b bVar) throws Exception {
        this.f61489b.set(true);
    }

    public void C() {
        this.f61493f.c(this.f61491d.E().R0(jf0.a.c()).o0(bf0.a.a()).H(new g() { // from class: xy.a
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f92946a.v((io.reactivex.disposables.b) obj);
            }
        }).A(new df0.a() { // from class: xy.b
            @Override // df0.a
            public final void run() throws Exception {
                this.f92947a.w();
            }
        }).E(new g() { // from class: xy.c
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                SmartNightLightViewModel.y((Throwable) obj);
            }
        }).L0());
    }

    public void E() {
        this.f61493f.c(this.f61491d.J(this.f61488a.get()).R0(jf0.a.c()).o0(bf0.a.a()).H(new g() { // from class: xy.d
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f92948a.z((io.reactivex.disposables.b) obj);
            }
        }).A(new df0.a() { // from class: xy.e
            @Override // df0.a
            public final void run() throws Exception {
                this.f92949a.A();
            }
        }).E(new g() { // from class: xy.f
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f92950a.B((Throwable) obj);
            }
        }).L0());
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.f61493f.e();
    }

    public LiveData<Boolean> u() {
        return this.f61492e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void y(Throwable th2) throws Exception {
    }
}
