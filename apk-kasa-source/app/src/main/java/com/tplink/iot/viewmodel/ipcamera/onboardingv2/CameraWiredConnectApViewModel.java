package com.tplink.iot.viewmodel.ipcamera.onboardingv2;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libtapocameraapi.repo.OnBoardingRepository;
import com.tplink.libtapocameranetwork.model.ConnectStatus;
import com.tplink.libtapocameranetwork.model.Wifi;
import df0.g;
import java.util.Objects;
import p20.a;

/* JADX INFO: loaded from: classes5.dex */
public class CameraWiredConnectApViewModel extends OnBoardingFragmentViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MutableLiveData<a<Integer>> f59032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MutableLiveData<a<Boolean>> f59033b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private io.reactivex.disposables.a f59034c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CameraOnBoardingViewModel f59035d;

    public CameraWiredConnectApViewModel(@NonNull Application application) {
        super(application);
        this.f59032a = new MutableLiveData<>();
        this.f59033b = new MutableLiveData<>();
        this.f59034c = new io.reactivex.disposables.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A(Throwable th2) throws Exception {
        this.f59033b.postValue(new a<>(Boolean.FALSE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w(ConnectStatus connectStatus) throws Exception {
        this.f59032a.postValue(new a<>(Integer.valueOf(connectStatus.getStatus())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y(Throwable th2) throws Exception {
        this.f59032a.postValue(new a<>(1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z(String str) throws Exception {
        this.f59033b.postValue(new a<>(Boolean.TRUE));
        s();
    }

    public void B(CameraOnBoardingViewModel cameraOnBoardingViewModel) {
        this.f59035d = cameraOnBoardingViewModel;
    }

    public void s() {
        this.f59034c.c(this.f59035d.i1().I().N0(new g() { // from class: qy.o1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f87360a.w((ConnectStatus) obj);
            }
        }, new g() { // from class: qy.p1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f87364a.y((Throwable) obj);
            }
        }));
    }

    public void t() {
        Wifi wifiP0 = this.f59035d.P0();
        if (wifiP0 == null) {
            String str = this.f59035d.f58954a.get();
            Objects.requireNonNull(str);
            String str2 = this.f59035d.f58955b.get() != null ? this.f59035d.f58955b.get() : "";
            Objects.requireNonNull(str2);
            wifiP0 = new Wifi(str, "", 4, 3, 0, str2);
        }
        OnBoardingRepository onBoardingRepositoryI1 = this.f59035d.i1();
        if (onBoardingRepositoryI1 == null) {
            this.f59033b.postValue(new a<>(Boolean.FALSE));
            return;
        }
        String str3 = this.f59035d.f58955b.get() != null ? this.f59035d.f58955b.get() : "";
        Objects.requireNonNull(str3);
        this.f59034c.c(onBoardingRepositoryI1.G(wifiP0, a30.g.d(str3)).N0(new g() { // from class: qy.m1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f87353a.z((String) obj);
            }
        }, new g() { // from class: qy.n1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f87357a.A((Throwable) obj);
            }
        }));
    }

    public LiveData<a<Boolean>> u() {
        return this.f59033b;
    }

    public LiveData<a<Integer>> v() {
        return this.f59032a;
    }
}
