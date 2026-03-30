package com.tplink.iot.viewmodel.ipcamera.setting.aidetection;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.cloud.exception.IoTCloudException;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameraapi.repo.GlassDetectionRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.ComponentType;

/* JADX INFO: loaded from: classes5.dex */
public class GlassDetectionViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private GlassDetectionRepository f60463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f60464b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f60465c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f60466d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MutableLiveData<p20.a<Boolean>> f60467e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final MutableLiveData<p20.a<Boolean>> f60468f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MutableLiveData<p20.a<String>> f60469g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60470i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final MutableLiveData<Integer> f60471k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60472o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60473p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60474q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final MutableLiveData<Integer> f60475r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60476s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final io.reactivex.disposables.a f60477v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f60478w;

    class a implements h80.b<com.tplink.libtpmediaother.database.model.e> {
        a() {
        }

        @Override // h80.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(com.tplink.libtpmediaother.database.model.e eVar) {
            GlassDetectionViewModel.this.f60470i.postValue(Boolean.valueOf(eVar.B()));
            GlassDetectionViewModel.this.f60471k.postValue(Integer.valueOf(eVar.C()));
        }
    }

    class b implements h80.b<com.tplink.libtpmediaother.database.model.e> {
        b() {
        }

        @Override // h80.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(com.tplink.libtpmediaother.database.model.e eVar) {
            GlassDetectionViewModel.this.f60470i.postValue(Boolean.valueOf(!eVar.B()));
            eVar.M0(!eVar.B());
        }
    }

    class c implements h80.b<com.tplink.libtpmediaother.database.model.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f60481a;

        c(int i11) {
            this.f60481a = i11;
        }

        @Override // h80.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(com.tplink.libtpmediaother.database.model.e eVar) {
            eVar.N0(this.f60481a);
        }
    }

    public GlassDetectionViewModel(@NonNull Application application, TPCameraDeviceContext tPCameraDeviceContext) {
        super(application);
        this.f60465c = 10;
        this.f60466d = 1;
        this.f60467e = new MutableLiveData<>();
        this.f60468f = new MutableLiveData<>();
        this.f60469g = new MutableLiveData<>();
        Boolean bool = Boolean.FALSE;
        this.f60472o = new MutableLiveData<>(bool);
        this.f60473p = new MutableLiveData<>(bool);
        this.f60474q = new MutableLiveData<>(bool);
        this.f60475r = new MutableLiveData<>(0);
        this.f60476s = new MutableLiveData<>(bool);
        this.f60477v = new io.reactivex.disposables.a();
        String deviceIdMD5 = tPCameraDeviceContext.getDeviceIdMD5();
        this.f60464b = deviceIdMD5;
        GlassDetectionRepository glassDetectionRepository = (GlassDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(deviceIdMD5, GlassDetectionRepository.class);
        this.f60463a = glassDetectionRepository;
        this.f60470i = glassDetectionRepository.C();
        this.f60471k = this.f60463a.D();
    }

    private void E() {
        int i11 = this.f60478w;
        if (i11 != 3) {
            z70.o.H(this.f60464b, i11 == 1, new b());
        } else {
            this.f60477v.c(this.f60463a.I(!r0.B(), this.f60463a.E()).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.w1
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60699a.K((io.reactivex.disposables.b) obj);
                }
            }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.x1
                @Override // df0.a
                public final void run() throws Exception {
                    this.f60704a.L();
                }
            }).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.y1
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60709a.M((Boolean) obj);
                }
            }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.l1
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60639a.N((Throwable) obj);
                }
            }));
        }
    }

    private void F(int i11) {
        int i12 = this.f60478w;
        if (i12 == 3) {
            this.f60477v.c(this.f60463a.I(this.f60470i.getValue().booleanValue(), i11).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.m1
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60645a.Q((io.reactivex.disposables.b) obj);
                }
            }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.n1
                @Override // df0.a
                public final void run() throws Exception {
                    this.f60651a.R();
                }
            }).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.o1
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60657a.O((Boolean) obj);
                }
            }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.p1
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60663a.P((Throwable) obj);
                }
            }));
        } else {
            z70.o.H(this.f60464b, i12 == 1, new c(i11));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H(Throwable th2) {
        if (th2 instanceof IoTCloudException) {
            this.f60468f.postValue(new p20.a<>(Boolean.TRUE));
        } else {
            this.f60469g.postValue(new p20.a<>(getApplication().getResources().getString(R.string.common_operation_failed)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I(int i11) {
        if (i11 == 1) {
            this.f60467e.postValue(new p20.a<>(Boolean.TRUE));
            uo.z.j(this.f60464b);
        } else if (i11 == 2) {
            X();
        } else if (i11 != 3) {
            this.f60468f.postValue(new p20.a<>(Boolean.TRUE));
        } else {
            this.f60468f.postValue(new p20.a<>(Boolean.TRUE));
            uo.z.i(this.f60464b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K(io.reactivex.disposables.b bVar) throws Exception {
        this.f60472o.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L() throws Exception {
        this.f60472o.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            this.f60470i.postValue(Boolean.valueOf(this.f60463a.B()));
            this.f60476s.postValue(Boolean.valueOf(!this.f60463a.B()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N(Throwable th2) throws Exception {
        this.f60473p.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            return;
        }
        this.f60471k.postValue(Integer.valueOf(this.f60463a.E()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P(Throwable th2) throws Exception {
        this.f60473p.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q(io.reactivex.disposables.b bVar) throws Exception {
        this.f60472o.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R() throws Exception {
        this.f60472o.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S(Boolean bool) {
        this.f60472o.postValue(bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T(Throwable th2) throws Exception {
        this.f60473p.postValue(Boolean.TRUE);
        th2.printStackTrace();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U(io.reactivex.disposables.b bVar) throws Exception {
        this.f60472o.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V() throws Exception {
        this.f60472o.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            this.f60470i.postValue(Boolean.valueOf(this.f60463a.B()));
            this.f60476s.postValue(Boolean.valueOf(!this.f60463a.B()));
        }
    }

    public void G() {
        this.f60477v.c(com.tplink.iot.Utils.iot.m.f(this.f60464b, true, ComponentType.GLASS_DETECTION, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.t1
            @Override // h80.b
            public final void a(Object obj) {
                this.f60684a.S((Boolean) obj);
            }
        }).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.u1
            @Override // df0.g
            public final void accept(Object obj) {
                this.f60689a.I(((Integer) obj).intValue());
            }
        }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.v1
            @Override // df0.g
            public final void accept(Object obj) {
                this.f60694a.H((Throwable) obj);
            }
        }));
    }

    public void J(int i11) {
        this.f60478w = i11;
        if (i11 == 3) {
            this.f60477v.c(this.f60463a.H().E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.k1
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60633a.T((Throwable) obj);
                }
            }).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.q1
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60669a.U((io.reactivex.disposables.b) obj);
                }
            }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.r1
                @Override // df0.a
                public final void run() throws Exception {
                    this.f60674a.V();
                }
            }).M0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.s1
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60679a.W((Boolean) obj);
                }
            }));
        } else {
            z70.o.s(this.f60464b, i11 == 1, new a());
        }
    }

    public void X() {
        E();
    }

    public void Y(int i11) {
        this.f60471k.postValue(Integer.valueOf(i11));
        F(i11);
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.f60477v.dispose();
    }
}
