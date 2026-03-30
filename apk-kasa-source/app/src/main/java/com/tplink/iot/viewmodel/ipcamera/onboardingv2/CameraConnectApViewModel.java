package com.tplink.iot.viewmodel.ipcamera.onboardingv2;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libtapocameraapi.repo.OnBoardingRepository;
import com.tplink.libtapocameranetwork.model.ConnectStatus;
import com.tplink.libtapocameranetwork.model.Wifi;
import df0.g;
import java.net.SocketException;
import java.util.Objects;
import p20.a;

/* JADX INFO: loaded from: classes5.dex */
public class CameraConnectApViewModel extends OnBoardingFragmentViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MutableLiveData<a<Integer>> f58944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MutableLiveData<a<Boolean>> f58945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableBoolean f58946c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private io.reactivex.disposables.a f58947d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CameraOnBoardingViewModel f58948e;

    public CameraConnectApViewModel(@NonNull Application application) {
        super(application);
        this.f58944a = new MutableLiveData<>();
        this.f58945b = new MutableLiveData<>();
        this.f58946c = new ObservableBoolean(false);
        this.f58947d = new io.reactivex.disposables.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A(Throwable th2) throws Exception {
        this.f58945b.postValue(new a<>(Boolean.FALSE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w(ConnectStatus connectStatus) throws Exception {
        this.f58944a.postValue(new a<>(Integer.valueOf(connectStatus.getStatus())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y(Throwable th2) throws Exception {
        if (th2 instanceof SocketException) {
            this.f58946c.set(true);
        }
        this.f58944a.postValue(new a<>(1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z(String str) throws Exception {
        this.f58945b.postValue(new a<>(Boolean.TRUE));
        s();
    }

    public void B(CameraOnBoardingViewModel cameraOnBoardingViewModel) {
        this.f58948e = cameraOnBoardingViewModel;
    }

    public void s() {
        this.f58947d.c(this.f58948e.i1().I().N0(new g() { // from class: qy.c
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f87320a.w((ConnectStatus) obj);
            }
        }, new g() { // from class: qy.d
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f87322a.y((Throwable) obj);
            }
        }));
    }

    public void t() {
        Wifi wifiP0 = this.f58948e.P0();
        if (wifiP0 == null) {
            String str = this.f58948e.f58954a.get();
            Objects.requireNonNull(str);
            String str2 = this.f58948e.f58955b.get() != null ? this.f58948e.f58955b.get() : "";
            Objects.requireNonNull(str2);
            wifiP0 = new Wifi(str, "", 4, 3, 0, str2);
        }
        OnBoardingRepository onBoardingRepositoryI1 = this.f58948e.i1();
        if (onBoardingRepositoryI1 == null) {
            this.f58945b.postValue(new a<>(Boolean.FALSE));
            return;
        }
        String str3 = this.f58948e.f58955b.get() != null ? this.f58948e.f58955b.get() : "";
        Objects.requireNonNull(str3);
        this.f58947d.c(onBoardingRepositoryI1.G(wifiP0, a30.g.d(str3)).N0(new g() { // from class: qy.a
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f87315a.z((String) obj);
            }
        }, new g() { // from class: qy.b
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f87317a.A((Throwable) obj);
            }
        }));
    }

    public LiveData<a<Boolean>> u() {
        return this.f58945b;
    }

    public LiveData<a<Integer>> v() {
        return this.f58944a;
    }
}
