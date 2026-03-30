package com.tplink.iot.viewmodel.ipcamera.setting.aidetection;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.cloud.exception.IoTCloudException;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameraapi.repo.MeowDetectionRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.ComponentType;

/* JADX INFO: loaded from: classes5.dex */
public class MeowDetectionViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MeowDetectionRepository f60497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f60498b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f60499c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f60500d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MutableLiveData<p20.a<Boolean>> f60501e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final MutableLiveData<p20.a<Boolean>> f60502f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MutableLiveData<p20.a<String>> f60503g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60504i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final MutableLiveData<Integer> f60505k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60506o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60507p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60508q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final MutableLiveData<Integer> f60509r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60510s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected final io.reactivex.disposables.a f60511v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected int f60512w;

    class a implements h80.b<com.tplink.libtpmediaother.database.model.e> {
        a() {
        }

        @Override // h80.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(com.tplink.libtpmediaother.database.model.e eVar) {
            MeowDetectionViewModel.this.f60504i.postValue(Boolean.valueOf(eVar.L()));
            MeowDetectionViewModel.this.f60505k.postValue(Integer.valueOf(eVar.M()));
        }
    }

    class b implements h80.b<com.tplink.libtpmediaother.database.model.e> {
        b() {
        }

        @Override // h80.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(com.tplink.libtpmediaother.database.model.e eVar) {
            MeowDetectionViewModel.this.f60504i.postValue(Boolean.valueOf(!eVar.L()));
            eVar.W0(!eVar.L());
        }
    }

    class c implements h80.b<com.tplink.libtpmediaother.database.model.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f60515a;

        c(int i11) {
            this.f60515a = i11;
        }

        @Override // h80.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(com.tplink.libtpmediaother.database.model.e eVar) {
            eVar.X0(this.f60515a);
        }
    }

    public MeowDetectionViewModel(@NonNull Application application, TPCameraDeviceContext tPCameraDeviceContext) {
        super(application);
        this.f60499c = 10;
        this.f60500d = 1;
        this.f60501e = new MutableLiveData<>();
        this.f60502f = new MutableLiveData<>();
        this.f60503g = new MutableLiveData<>();
        Boolean bool = Boolean.FALSE;
        this.f60506o = new MutableLiveData<>(bool);
        this.f60507p = new MutableLiveData<>(bool);
        this.f60508q = new MutableLiveData<>(bool);
        this.f60509r = new MutableLiveData<>(0);
        this.f60510s = new MutableLiveData<>(bool);
        this.f60511v = new io.reactivex.disposables.a();
        String deviceIdMD5 = tPCameraDeviceContext.getDeviceIdMD5();
        this.f60498b = deviceIdMD5;
        MeowDetectionRepository meowDetectionRepository = (MeowDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(deviceIdMD5, MeowDetectionRepository.class);
        this.f60497a = meowDetectionRepository;
        this.f60504i = meowDetectionRepository.C();
        this.f60505k = meowDetectionRepository.D();
    }

    private void E() {
        int i11 = this.f60512w;
        if (i11 != 3) {
            z70.o.H(this.f60498b, i11 == 1, new b());
        } else {
            this.f60511v.c(this.f60497a.I(!r0.B(), this.f60497a.E()).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.s2
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60680a.K((io.reactivex.disposables.b) obj);
                }
            }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.t2
                @Override // df0.a
                public final void run() throws Exception {
                    this.f60685a.L();
                }
            }).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.u2
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60690a.M((Boolean) obj);
                }
            }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.v2
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60695a.N((Throwable) obj);
                }
            }));
        }
    }

    private void F(int i11) {
        int i12 = this.f60512w;
        if (i12 == 3) {
            this.f60511v.c(this.f60497a.I(this.f60504i.getValue().booleanValue(), i11).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.m2
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60646a.Q((io.reactivex.disposables.b) obj);
                }
            }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.n2
                @Override // df0.a
                public final void run() throws Exception {
                    this.f60652a.R();
                }
            }).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.o2
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60658a.O((Boolean) obj);
                }
            }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.p2
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60664a.P((Throwable) obj);
                }
            }));
        } else {
            z70.o.H(this.f60498b, i12 == 1, new c(i11));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H(Throwable th2) {
        if (th2 instanceof IoTCloudException) {
            this.f60502f.postValue(new p20.a<>(Boolean.TRUE));
        } else {
            this.f60503g.postValue(new p20.a<>(getApplication().getResources().getString(R.string.common_operation_failed)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I(int i11) {
        if (i11 == 1) {
            this.f60501e.postValue(new p20.a<>(Boolean.TRUE));
            uo.z.j(this.f60498b);
        } else if (i11 == 2) {
            X();
        } else if (i11 != 3) {
            this.f60502f.postValue(new p20.a<>(Boolean.TRUE));
        } else {
            this.f60502f.postValue(new p20.a<>(Boolean.TRUE));
            uo.z.i(this.f60498b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K(io.reactivex.disposables.b bVar) throws Exception {
        this.f60506o.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L() throws Exception {
        this.f60506o.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            this.f60504i.postValue(Boolean.valueOf(this.f60497a.B()));
            this.f60510s.postValue(Boolean.valueOf(!this.f60497a.B()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N(Throwable th2) throws Exception {
        this.f60507p.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            return;
        }
        this.f60505k.postValue(Integer.valueOf(this.f60497a.E()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P(Throwable th2) throws Exception {
        this.f60507p.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q(io.reactivex.disposables.b bVar) throws Exception {
        this.f60506o.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R() throws Exception {
        this.f60506o.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S(Boolean bool) {
        this.f60506o.postValue(bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T(Throwable th2) throws Exception {
        this.f60507p.postValue(Boolean.TRUE);
        th2.printStackTrace();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U(io.reactivex.disposables.b bVar) throws Exception {
        this.f60506o.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V() throws Exception {
        this.f60506o.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            this.f60504i.postValue(Boolean.valueOf(this.f60497a.B()));
            this.f60510s.postValue(Boolean.valueOf(!this.f60497a.B()));
        }
    }

    public void G() {
        this.f60511v.c(com.tplink.iot.Utils.iot.m.f(this.f60498b, true, ComponentType.MEOW_DETECTION, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.k2
            @Override // h80.b
            public final void a(Object obj) {
                this.f60634a.S((Boolean) obj);
            }
        }).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.q2
            @Override // df0.g
            public final void accept(Object obj) {
                this.f60670a.I(((Integer) obj).intValue());
            }
        }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.r2
            @Override // df0.g
            public final void accept(Object obj) {
                this.f60675a.H((Throwable) obj);
            }
        }));
    }

    public void J(int i11) {
        this.f60512w = i11;
        if (i11 == 3) {
            this.f60511v.c(this.f60497a.H().E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.w2
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60700a.T((Throwable) obj);
                }
            }).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.x2
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60705a.U((io.reactivex.disposables.b) obj);
                }
            }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.y2
                @Override // df0.a
                public final void run() throws Exception {
                    this.f60710a.V();
                }
            }).M0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.l2
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60640a.W((Boolean) obj);
                }
            }));
        } else {
            z70.o.s(this.f60498b, i11 == 1, new a());
        }
    }

    public void X() {
        E();
    }

    public void Y(int i11) {
        this.f60505k.postValue(Integer.valueOf(i11));
        F(i11);
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.f60511v.dispose();
    }
}
