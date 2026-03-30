package com.tplink.iot.viewmodel.ipcamera.setting.aidetection;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.cloud.exception.IoTCloudException;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameraapi.repo.BarkDetectionRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.ComponentType;

/* JADX INFO: loaded from: classes5.dex */
public class BarkDetectionViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f60427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BarkDetectionRepository f60428b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f60429c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f60430d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MutableLiveData<p20.a<Boolean>> f60431e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final MutableLiveData<p20.a<Boolean>> f60432f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MutableLiveData<p20.a<String>> f60433g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60434i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final MutableLiveData<Integer> f60435k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60436o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60437p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60438q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final MutableLiveData<Integer> f60439r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60440s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected final io.reactivex.disposables.a f60441v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected int f60442w;

    class a implements h80.b<com.tplink.libtpmediaother.database.model.e> {
        a() {
        }

        @Override // h80.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(com.tplink.libtpmediaother.database.model.e eVar) {
            BarkDetectionViewModel.this.f60434i.postValue(Boolean.valueOf(eVar.w()));
            BarkDetectionViewModel.this.f60435k.postValue(Integer.valueOf(eVar.x()));
        }
    }

    class b implements h80.b<com.tplink.libtpmediaother.database.model.e> {
        b() {
        }

        @Override // h80.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(com.tplink.libtpmediaother.database.model.e eVar) {
            BarkDetectionViewModel.this.f60434i.postValue(Boolean.valueOf(!eVar.w()));
            eVar.H0(!eVar.w());
        }
    }

    class c implements h80.b<com.tplink.libtpmediaother.database.model.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f60445a;

        c(int i11) {
            this.f60445a = i11;
        }

        @Override // h80.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(com.tplink.libtpmediaother.database.model.e eVar) {
            eVar.I0(this.f60445a);
        }
    }

    public BarkDetectionViewModel(@NonNull Application application, TPCameraDeviceContext tPCameraDeviceContext) {
        super(application);
        this.f60429c = 10;
        this.f60430d = 1;
        this.f60431e = new MutableLiveData<>();
        this.f60432f = new MutableLiveData<>();
        this.f60433g = new MutableLiveData<>();
        Boolean bool = Boolean.FALSE;
        this.f60436o = new MutableLiveData<>(bool);
        this.f60437p = new MutableLiveData<>(bool);
        this.f60438q = new MutableLiveData<>(bool);
        this.f60439r = new MutableLiveData<>(0);
        this.f60440s = new MutableLiveData<>(bool);
        this.f60441v = new io.reactivex.disposables.a();
        String deviceIdMD5 = tPCameraDeviceContext.getDeviceIdMD5();
        this.f60427a = deviceIdMD5;
        BarkDetectionRepository barkDetectionRepository = (BarkDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(deviceIdMD5, BarkDetectionRepository.class);
        this.f60428b = barkDetectionRepository;
        this.f60434i = barkDetectionRepository.B();
        this.f60435k = this.f60428b.C();
    }

    private void E() {
        int i11 = this.f60442w;
        if (i11 != 3) {
            z70.o.H(this.f60427a, i11 == 1, new b());
        } else {
            this.f60441v.c(this.f60428b.I(!r0.D(), this.f60428b.E()).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.t0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60683a.K((io.reactivex.disposables.b) obj);
                }
            }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.u0
                @Override // df0.a
                public final void run() throws Exception {
                    this.f60688a.L();
                }
            }).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.v0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60693a.M((Boolean) obj);
                }
            }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.w0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60698a.N((Throwable) obj);
                }
            }));
        }
    }

    private void F(int i11) {
        int i12 = this.f60442w;
        if (i12 == 3) {
            this.f60441v.c(this.f60428b.I(this.f60434i.getValue().booleanValue(), i11).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.m0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60644a.Q((io.reactivex.disposables.b) obj);
                }
            }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.n0
                @Override // df0.a
                public final void run() throws Exception {
                    this.f60650a.R();
                }
            }).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.o0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60656a.O((Boolean) obj);
                }
            }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.p0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60662a.P((Throwable) obj);
                }
            }));
        } else {
            z70.o.H(this.f60427a, i12 == 1, new c(i11));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H(Throwable th2) {
        if (th2 instanceof IoTCloudException) {
            this.f60432f.postValue(new p20.a<>(Boolean.TRUE));
        } else {
            this.f60433g.postValue(new p20.a<>(getApplication().getResources().getString(R.string.common_operation_failed)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I(int i11) {
        if (i11 == 1) {
            this.f60431e.postValue(new p20.a<>(Boolean.TRUE));
            uo.z.j(this.f60427a);
        } else if (i11 == 2) {
            X();
        } else if (i11 != 3) {
            this.f60432f.postValue(new p20.a<>(Boolean.TRUE));
        } else {
            this.f60432f.postValue(new p20.a<>(Boolean.TRUE));
            uo.z.i(this.f60427a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K(io.reactivex.disposables.b bVar) throws Exception {
        this.f60436o.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L() throws Exception {
        this.f60436o.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            this.f60434i.postValue(Boolean.valueOf(this.f60428b.D()));
            this.f60440s.postValue(Boolean.valueOf(!this.f60428b.D()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N(Throwable th2) throws Exception {
        this.f60437p.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            return;
        }
        this.f60435k.postValue(Integer.valueOf(this.f60428b.E()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P(Throwable th2) throws Exception {
        this.f60437p.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q(io.reactivex.disposables.b bVar) throws Exception {
        this.f60436o.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R() throws Exception {
        this.f60436o.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S(Boolean bool) {
        this.f60436o.postValue(bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T(Throwable th2) throws Exception {
        this.f60437p.postValue(Boolean.TRUE);
        th2.printStackTrace();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U(io.reactivex.disposables.b bVar) throws Exception {
        this.f60436o.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V() throws Exception {
        this.f60436o.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            this.f60434i.postValue(Boolean.valueOf(this.f60428b.D()));
            this.f60440s.postValue(Boolean.valueOf(!this.f60428b.D()));
        }
    }

    public void G() {
        this.f60441v.c(com.tplink.iot.Utils.iot.m.f(this.f60427a, true, ComponentType.BARK_DETECTION, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.x0
            @Override // h80.b
            public final void a(Object obj) {
                this.f60703a.S((Boolean) obj);
            }
        }).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.y0
            @Override // df0.g
            public final void accept(Object obj) {
                this.f60708a.I(((Integer) obj).intValue());
            }
        }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.l0
            @Override // df0.g
            public final void accept(Object obj) {
                this.f60638a.H((Throwable) obj);
            }
        }));
    }

    public void J(int i11) {
        this.f60442w = i11;
        if (i11 == 3) {
            this.f60441v.c(this.f60428b.H().E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.k0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60632a.T((Throwable) obj);
                }
            }).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.q0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60668a.U((io.reactivex.disposables.b) obj);
                }
            }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.r0
                @Override // df0.a
                public final void run() throws Exception {
                    this.f60673a.V();
                }
            }).M0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.s0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60678a.W((Boolean) obj);
                }
            }));
        } else {
            z70.o.s(this.f60427a, i11 == 1, new a());
        }
    }

    public void X() {
        E();
    }

    public void Y(int i11) {
        this.f60435k.postValue(Integer.valueOf(i11));
        F(i11);
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.f60441v.dispose();
    }
}
