package com.tplink.iot.viewmodel.ipcamera.setting.aidetection;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.cloud.exception.IoTCloudException;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameraapi.repo.PackageDetectionRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.ComponentType;

/* JADX INFO: loaded from: classes5.dex */
public class PackageDetectionViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PackageDetectionRepository f60517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f60518b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final MutableLiveData<p20.a<Boolean>> f60519c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MutableLiveData<p20.a<Boolean>> f60520d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MutableLiveData<p20.a<String>> f60521e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60522f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60523g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60524i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60525k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60526o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected final io.reactivex.disposables.a f60527p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected int f60528q;

    public PackageDetectionViewModel(@NonNull Application application, TPCameraDeviceContext tPCameraDeviceContext) {
        super(application);
        this.f60519c = new MutableLiveData<>();
        this.f60520d = new MutableLiveData<>();
        this.f60521e = new MutableLiveData<>();
        Boolean bool = Boolean.FALSE;
        this.f60523g = new MutableLiveData<>(bool);
        this.f60524i = new MutableLiveData<>(bool);
        this.f60525k = new MutableLiveData<>(bool);
        this.f60526o = new MutableLiveData<>(bool);
        this.f60527p = new io.reactivex.disposables.a();
        String deviceIdMD5 = tPCameraDeviceContext.getDeviceIdMD5();
        this.f60518b = deviceIdMD5;
        PackageDetectionRepository packageDetectionRepository = (PackageDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(deviceIdMD5, PackageDetectionRepository.class);
        this.f60517a = packageDetectionRepository;
        this.f60522f = packageDetectionRepository.V1();
    }

    private void C() {
        int i11 = this.f60528q;
        if (i11 != 3) {
            z70.o.H(this.f60518b, i11 == 1, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.c3
                @Override // h80.b
                public final void a(Object obj) {
                    this.f60586a.L((com.tplink.libtpmediaother.database.model.e) obj);
                }
            });
        } else {
            this.f60527p.c(this.f60517a.Z1(!r0.U1()).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.k3
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60635a.H((io.reactivex.disposables.b) obj);
                }
            }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.l3
                @Override // df0.a
                public final void run() throws Exception {
                    this.f60641a.I();
                }
            }).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.a3
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60574a.J((Boolean) obj);
                }
            }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.b3
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60580a.K((Throwable) obj);
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E(Throwable th2) {
        if (th2 instanceof IoTCloudException) {
            this.f60520d.postValue(new p20.a<>(Boolean.TRUE));
        } else {
            this.f60521e.postValue(new p20.a<>(getApplication().getResources().getString(R.string.common_operation_failed)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F(int i11) {
        if (i11 == 1) {
            this.f60519c.postValue(new p20.a<>(Boolean.TRUE));
            uo.z.j(this.f60518b);
        } else if (i11 == 2) {
            S();
        } else if (i11 != 3) {
            this.f60520d.postValue(new p20.a<>(Boolean.TRUE));
        } else {
            this.f60520d.postValue(new p20.a<>(Boolean.TRUE));
            uo.z.i(this.f60518b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H(io.reactivex.disposables.b bVar) throws Exception {
        this.f60523g.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I() throws Exception {
        this.f60523g.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            this.f60522f.postValue(Boolean.valueOf(this.f60517a.U1()));
            this.f60526o.postValue(Boolean.valueOf(!this.f60517a.U1()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K(Throwable th2) throws Exception {
        this.f60524i.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L(com.tplink.libtpmediaother.database.model.e eVar) {
        this.f60522f.postValue(Boolean.valueOf(!eVar.X()));
        eVar.h1(!eVar.X());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M(Boolean bool) {
        this.f60523g.postValue(bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N(Throwable th2) throws Exception {
        this.f60524i.postValue(Boolean.TRUE);
        th2.printStackTrace();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O(io.reactivex.disposables.b bVar) throws Exception {
        this.f60523g.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P() throws Exception {
        this.f60523g.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            this.f60522f.postValue(Boolean.valueOf(this.f60517a.U1()));
            this.f60526o.postValue(Boolean.valueOf(!this.f60517a.U1()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R(com.tplink.libtpmediaother.database.model.e eVar) {
        this.f60522f.postValue(Boolean.valueOf(eVar.X()));
    }

    public void D() {
        this.f60527p.c(com.tplink.iot.Utils.iot.m.f(this.f60518b, true, ComponentType.PACKAGE_DETECTION, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.z2
            @Override // h80.b
            public final void a(Object obj) {
                this.f60715a.M((Boolean) obj);
            }
        }).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.d3
            @Override // df0.g
            public final void accept(Object obj) {
                this.f60592a.F(((Integer) obj).intValue());
            }
        }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.e3
            @Override // df0.g
            public final void accept(Object obj) {
                this.f60598a.E((Throwable) obj);
            }
        }));
    }

    public void G(int i11) {
        this.f60528q = i11;
        if (i11 == 3) {
            this.f60527p.c(this.f60517a.Y1().E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.f3
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60604a.N((Throwable) obj);
                }
            }).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.g3
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60611a.O((io.reactivex.disposables.b) obj);
                }
            }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.h3
                @Override // df0.a
                public final void run() throws Exception {
                    this.f60617a.P();
                }
            }).M0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.i3
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60623a.Q((Boolean) obj);
                }
            }));
        } else {
            z70.o.s(this.f60518b, i11 == 1, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.j3
                @Override // h80.b
                public final void a(Object obj) {
                    this.f60629a.R((com.tplink.libtpmediaother.database.model.e) obj);
                }
            });
        }
    }

    public void S() {
        C();
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.f60527p.dispose();
    }
}
