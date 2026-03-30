package com.tplink.iot.viewmodel.ipcamera.setting.aidetection;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.cloud.exception.IoTCloudException;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameraapi.repo.HprDetectionRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.ComponentType;

/* JADX INFO: loaded from: classes5.dex */
public class HprDetectionViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f60483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HprDetectionRepository f60484b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final MutableLiveData<p20.a<Boolean>> f60485c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MutableLiveData<p20.a<Boolean>> f60486d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MutableLiveData<p20.a<String>> f60487e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60488f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60489g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60490i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60491k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60492o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected final io.reactivex.disposables.a f60493p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected int f60494q;

    class a implements h80.b<com.tplink.libtpmediaother.database.model.e> {
        a() {
        }

        @Override // h80.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(com.tplink.libtpmediaother.database.model.e eVar) {
            HprDetectionViewModel.this.f60488f.postValue(Boolean.valueOf(eVar.D()));
        }
    }

    class b implements h80.b<com.tplink.libtpmediaother.database.model.e> {
        b() {
        }

        @Override // h80.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(com.tplink.libtpmediaother.database.model.e eVar) {
            HprDetectionViewModel.this.f60488f.postValue(Boolean.valueOf(!eVar.D()));
            eVar.O0(!eVar.D());
        }
    }

    public HprDetectionViewModel(@NonNull Application application, TPCameraDeviceContext tPCameraDeviceContext) {
        super(application);
        this.f60485c = new MutableLiveData<>();
        this.f60486d = new MutableLiveData<>();
        this.f60487e = new MutableLiveData<>();
        Boolean bool = Boolean.FALSE;
        this.f60489g = new MutableLiveData<>(bool);
        this.f60490i = new MutableLiveData<>(bool);
        this.f60491k = new MutableLiveData<>(bool);
        this.f60492o = new MutableLiveData<>(bool);
        this.f60493p = new io.reactivex.disposables.a();
        String deviceIdMD5 = tPCameraDeviceContext.getDeviceIdMD5();
        this.f60483a = deviceIdMD5;
        HprDetectionRepository hprDetectionRepository = (HprDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(deviceIdMD5, HprDetectionRepository.class);
        this.f60484b = hprDetectionRepository;
        this.f60488f = hprDetectionRepository.C();
    }

    private void A() {
        int i11 = this.f60494q;
        if (i11 != 3) {
            z70.o.H(this.f60483a, i11 == 1, new b());
        } else {
            this.f60493p.c(this.f60484b.G(!r0.B()).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.d2
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60591a.F((io.reactivex.disposables.b) obj);
                }
            }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.e2
                @Override // df0.a
                public final void run() throws Exception {
                    this.f60597a.G();
                }
            }).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.f2
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60603a.H((Boolean) obj);
                }
            }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.g2
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60610a.I((Throwable) obj);
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C(Throwable th2) {
        if (th2 instanceof IoTCloudException) {
            this.f60486d.postValue(new p20.a<>(Boolean.TRUE));
        } else {
            this.f60487e.postValue(new p20.a<>(getApplication().getResources().getString(R.string.common_operation_failed)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D(int i11) {
        if (i11 == 1) {
            this.f60485c.postValue(new p20.a<>(Boolean.TRUE));
            uo.z.j(this.f60483a);
        } else if (i11 == 2) {
            O();
        } else if (i11 != 3) {
            this.f60486d.postValue(new p20.a<>(Boolean.TRUE));
        } else {
            this.f60486d.postValue(new p20.a<>(Boolean.TRUE));
            uo.z.i(this.f60483a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F(io.reactivex.disposables.b bVar) throws Exception {
        this.f60489g.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G() throws Exception {
        this.f60489g.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            this.f60488f.postValue(Boolean.valueOf(this.f60484b.B()));
            this.f60492o.postValue(Boolean.valueOf(!this.f60484b.B()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I(Throwable th2) throws Exception {
        this.f60490i.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J(Boolean bool) {
        this.f60489g.postValue(bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K(Throwable th2) throws Exception {
        this.f60490i.postValue(Boolean.TRUE);
        th2.printStackTrace();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L(io.reactivex.disposables.b bVar) throws Exception {
        this.f60489g.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M() throws Exception {
        this.f60489g.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            this.f60488f.postValue(Boolean.valueOf(this.f60484b.B()));
            this.f60492o.postValue(Boolean.valueOf(!this.f60484b.B()));
        }
    }

    public void B() {
        this.f60493p.c(com.tplink.iot.Utils.iot.m.f(this.f60483a, true, ComponentType.HPR_DETECTION, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.z1
            @Override // h80.b
            public final void a(Object obj) {
                this.f60714a.J((Boolean) obj);
            }
        }).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.b2
            @Override // df0.g
            public final void accept(Object obj) {
                this.f60579a.D(((Integer) obj).intValue());
            }
        }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.c2
            @Override // df0.g
            public final void accept(Object obj) {
                this.f60585a.C((Throwable) obj);
            }
        }));
    }

    public void E(int i11) {
        this.f60494q = i11;
        if (i11 == 3) {
            this.f60493p.c(this.f60484b.F().E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.h2
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60616a.K((Throwable) obj);
                }
            }).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.i2
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60622a.L((io.reactivex.disposables.b) obj);
                }
            }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.j2
                @Override // df0.a
                public final void run() throws Exception {
                    this.f60628a.M();
                }
            }).M0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.a2
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60573a.N((Boolean) obj);
                }
            }));
        } else {
            z70.o.s(this.f60483a, i11 == 1, new a());
        }
    }

    public void O() {
        A();
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.f60493p.dispose();
    }
}
