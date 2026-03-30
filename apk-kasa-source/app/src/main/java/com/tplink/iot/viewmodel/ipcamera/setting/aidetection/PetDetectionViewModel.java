package com.tplink.iot.viewmodel.ipcamera.setting.aidetection;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.cloud.exception.IoTCloudException;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameraapi.repo.PetDetectionRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.ComponentType;

/* JADX INFO: loaded from: classes5.dex */
public class PetDetectionViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PetDetectionRepository f60529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f60530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f60531c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f60532d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MutableLiveData<p20.a<Boolean>> f60533e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final MutableLiveData<p20.a<Boolean>> f60534f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MutableLiveData<p20.a<String>> f60535g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60536i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final MutableLiveData<Integer> f60537k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60538o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60539p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60540q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final MutableLiveData<Integer> f60541r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60542s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected final io.reactivex.disposables.a f60543v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected int f60544w;

    class a implements h80.b<com.tplink.libtpmediaother.database.model.e> {
        a() {
        }

        @Override // h80.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(com.tplink.libtpmediaother.database.model.e eVar) {
            PetDetectionViewModel.this.f60536i.postValue(Boolean.valueOf(eVar.Y()));
            PetDetectionViewModel.this.f60537k.postValue(Integer.valueOf(eVar.Z()));
        }
    }

    class b implements h80.b<com.tplink.libtpmediaother.database.model.e> {
        b() {
        }

        @Override // h80.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(com.tplink.libtpmediaother.database.model.e eVar) {
            PetDetectionViewModel.this.f60536i.postValue(Boolean.valueOf(!eVar.Y()));
            eVar.i1(!eVar.Y());
        }
    }

    class c implements h80.b<com.tplink.libtpmediaother.database.model.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f60547a;

        c(int i11) {
            this.f60547a = i11;
        }

        @Override // h80.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(com.tplink.libtpmediaother.database.model.e eVar) {
            eVar.j1(this.f60547a);
        }
    }

    public PetDetectionViewModel(@NonNull Application application, TPCameraDeviceContext tPCameraDeviceContext) {
        super(application);
        this.f60531c = 10;
        this.f60532d = 1;
        this.f60533e = new MutableLiveData<>();
        this.f60534f = new MutableLiveData<>();
        this.f60535g = new MutableLiveData<>();
        Boolean bool = Boolean.FALSE;
        this.f60538o = new MutableLiveData<>(bool);
        this.f60539p = new MutableLiveData<>(bool);
        this.f60540q = new MutableLiveData<>(bool);
        this.f60541r = new MutableLiveData<>(0);
        this.f60542s = new MutableLiveData<>(bool);
        this.f60543v = new io.reactivex.disposables.a();
        String deviceIdMD5 = tPCameraDeviceContext.getDeviceIdMD5();
        this.f60530b = deviceIdMD5;
        PetDetectionRepository petDetectionRepository = (PetDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(deviceIdMD5, PetDetectionRepository.class);
        this.f60529a = petDetectionRepository;
        this.f60536i = petDetectionRepository.C();
        this.f60537k = petDetectionRepository.D();
    }

    private void E() {
        int i11 = this.f60544w;
        if (i11 != 3) {
            z70.o.H(this.f60530b, i11 == 1, new b());
        } else {
            this.f60543v.c(this.f60529a.I(!r0.B(), this.f60529a.E()).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.y3
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60711a.K((io.reactivex.disposables.b) obj);
                }
            }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.z3
                @Override // df0.a
                public final void run() throws Exception {
                    this.f60716a.L();
                }
            }).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.a4
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60575a.M((Boolean) obj);
                }
            }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.n3
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60653a.N((Throwable) obj);
                }
            }));
        }
    }

    private void F(int i11) {
        int i12 = this.f60544w;
        if (i12 == 3) {
            this.f60543v.c(this.f60529a.I(this.f60536i.getValue().booleanValue(), i11).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.o3
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60659a.Q((io.reactivex.disposables.b) obj);
                }
            }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.p3
                @Override // df0.a
                public final void run() throws Exception {
                    this.f60665a.R();
                }
            }).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.q3
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60671a.O((Boolean) obj);
                }
            }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.r3
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60676a.P((Throwable) obj);
                }
            }));
        } else {
            z70.o.H(this.f60530b, i12 == 1, new c(i11));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H(Throwable th2) {
        if (th2 instanceof IoTCloudException) {
            this.f60534f.postValue(new p20.a<>(Boolean.TRUE));
        } else {
            this.f60535g.postValue(new p20.a<>(getApplication().getResources().getString(R.string.common_operation_failed)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I(int i11) {
        if (i11 == 1) {
            this.f60533e.postValue(new p20.a<>(Boolean.TRUE));
            uo.z.j(this.f60530b);
        } else if (i11 == 2) {
            X();
        } else if (i11 != 3) {
            this.f60534f.postValue(new p20.a<>(Boolean.TRUE));
        } else {
            this.f60534f.postValue(new p20.a<>(Boolean.TRUE));
            uo.z.i(this.f60530b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K(io.reactivex.disposables.b bVar) throws Exception {
        this.f60538o.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L() throws Exception {
        this.f60538o.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            this.f60536i.postValue(Boolean.valueOf(this.f60529a.B()));
            this.f60542s.postValue(Boolean.valueOf(!this.f60529a.B()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N(Throwable th2) throws Exception {
        this.f60539p.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            return;
        }
        this.f60537k.postValue(Integer.valueOf(this.f60529a.E()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P(Throwable th2) throws Exception {
        this.f60539p.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q(io.reactivex.disposables.b bVar) throws Exception {
        this.f60538o.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R() throws Exception {
        this.f60538o.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S(Boolean bool) {
        this.f60538o.postValue(bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T(Throwable th2) throws Exception {
        this.f60539p.postValue(Boolean.TRUE);
        th2.printStackTrace();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U(io.reactivex.disposables.b bVar) throws Exception {
        this.f60538o.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V() throws Exception {
        this.f60538o.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            this.f60536i.postValue(Boolean.valueOf(this.f60529a.B()));
            this.f60542s.postValue(Boolean.valueOf(!this.f60529a.B()));
        }
    }

    public void G() {
        this.f60543v.c(com.tplink.iot.Utils.iot.m.f(this.f60530b, true, ComponentType.PET_DETECTION, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.v3
            @Override // h80.b
            public final void a(Object obj) {
                this.f60696a.S((Boolean) obj);
            }
        }).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.w3
            @Override // df0.g
            public final void accept(Object obj) {
                this.f60701a.I(((Integer) obj).intValue());
            }
        }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.x3
            @Override // df0.g
            public final void accept(Object obj) {
                this.f60706a.H((Throwable) obj);
            }
        }));
    }

    public void J(int i11) {
        this.f60544w = i11;
        if (i11 == 3) {
            this.f60543v.c(this.f60529a.H().E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.m3
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60647a.T((Throwable) obj);
                }
            }).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.s3
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60681a.U((io.reactivex.disposables.b) obj);
                }
            }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.t3
                @Override // df0.a
                public final void run() throws Exception {
                    this.f60686a.V();
                }
            }).M0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.u3
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60691a.W((Boolean) obj);
                }
            }));
        } else {
            z70.o.s(this.f60530b, i11 == 1, new a());
        }
    }

    public void X() {
        E();
    }

    public void Y(int i11) {
        this.f60537k.postValue(Integer.valueOf(i11));
        F(i11);
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.f60543v.dispose();
    }
}
