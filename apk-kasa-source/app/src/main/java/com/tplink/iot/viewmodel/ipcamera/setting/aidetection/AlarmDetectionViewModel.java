package com.tplink.iot.viewmodel.ipcamera.setting.aidetection;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.cloud.exception.IoTCloudException;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameraapi.repo.AlarmDetectionRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.ComponentType;

/* JADX INFO: loaded from: classes5.dex */
public class AlarmDetectionViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AlarmDetectionRepository f60407a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f60408b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f60409c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f60410d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MutableLiveData<p20.a<Boolean>> f60411e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final MutableLiveData<p20.a<Boolean>> f60412f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MutableLiveData<p20.a<String>> f60413g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60414i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final MutableLiveData<Integer> f60415k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60416o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60417p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60418q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final MutableLiveData<Integer> f60419r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60420s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected final io.reactivex.disposables.a f60421v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected int f60422w;

    class a implements h80.b<com.tplink.libtpmediaother.database.model.e> {
        a() {
        }

        @Override // h80.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(com.tplink.libtpmediaother.database.model.e eVar) {
            AlarmDetectionViewModel.this.f60414i.postValue(Boolean.valueOf(eVar.c()));
            AlarmDetectionViewModel.this.f60415k.postValue(Integer.valueOf(eVar.d()));
        }
    }

    class b implements h80.b<com.tplink.libtpmediaother.database.model.e> {
        b() {
        }

        @Override // h80.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(com.tplink.libtpmediaother.database.model.e eVar) {
            AlarmDetectionViewModel.this.f60414i.postValue(Boolean.valueOf(!eVar.c()));
            eVar.n0(!eVar.c());
        }
    }

    class c implements h80.b<com.tplink.libtpmediaother.database.model.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f60425a;

        c(int i11) {
            this.f60425a = i11;
        }

        @Override // h80.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(com.tplink.libtpmediaother.database.model.e eVar) {
            eVar.o0(this.f60425a);
        }
    }

    public AlarmDetectionViewModel(@NonNull Application application, TPCameraDeviceContext tPCameraDeviceContext) {
        super(application);
        this.f60409c = 10;
        this.f60410d = 1;
        this.f60411e = new MutableLiveData<>();
        this.f60412f = new MutableLiveData<>();
        this.f60413g = new MutableLiveData<>();
        Boolean bool = Boolean.FALSE;
        this.f60416o = new MutableLiveData<>(bool);
        this.f60417p = new MutableLiveData<>(bool);
        this.f60418q = new MutableLiveData<>(bool);
        this.f60419r = new MutableLiveData<>(0);
        this.f60420s = new MutableLiveData<>(bool);
        this.f60421v = new io.reactivex.disposables.a();
        String deviceIdMD5 = tPCameraDeviceContext.getDeviceIdMD5();
        this.f60408b = deviceIdMD5;
        AlarmDetectionRepository alarmDetectionRepository = (AlarmDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(deviceIdMD5, AlarmDetectionRepository.class);
        this.f60407a = alarmDetectionRepository;
        this.f60414i = alarmDetectionRepository.B();
        this.f60415k = alarmDetectionRepository.C();
    }

    private void E() {
        int i11 = this.f60422w;
        if (i11 != 3) {
            z70.o.H(this.f60408b, i11 == 1, new b());
        } else {
            this.f60421v.c(this.f60407a.I(!r0.D(), this.f60407a.E()).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.v
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60692a.K((io.reactivex.disposables.b) obj);
                }
            }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.b0
                @Override // df0.a
                public final void run() throws Exception {
                    this.f60577a.L();
                }
            }).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.c0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60583a.M((Boolean) obj);
                }
            }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.d0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60589a.N((Throwable) obj);
                }
            }));
        }
    }

    private void F(int i11) {
        int i12 = this.f60422w;
        if (i12 == 3) {
            this.f60421v.c(this.f60407a.I(this.f60414i.getValue().booleanValue(), i11).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.x
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60702a.Q((io.reactivex.disposables.b) obj);
                }
            }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.y
                @Override // df0.a
                public final void run() throws Exception {
                    this.f60707a.R();
                }
            }).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.z
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60712a.O((Boolean) obj);
                }
            }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.a0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60571a.P((Throwable) obj);
                }
            }));
        } else {
            z70.o.H(this.f60408b, i12 == 1, new c(i11));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H(Throwable th2) {
        if (th2 instanceof IoTCloudException) {
            this.f60412f.postValue(new p20.a<>(Boolean.TRUE));
        } else {
            this.f60413g.postValue(new p20.a<>(getApplication().getResources().getString(R.string.common_operation_failed)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I(int i11) {
        if (i11 == 1) {
            this.f60411e.postValue(new p20.a<>(Boolean.TRUE));
            uo.z.j(this.f60408b);
        } else if (i11 == 2) {
            X();
        } else if (i11 != 3) {
            this.f60412f.postValue(new p20.a<>(Boolean.TRUE));
        } else {
            this.f60412f.postValue(new p20.a<>(Boolean.TRUE));
            uo.z.i(this.f60408b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K(io.reactivex.disposables.b bVar) throws Exception {
        this.f60416o.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L() throws Exception {
        this.f60416o.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            this.f60414i.postValue(Boolean.valueOf(this.f60407a.D()));
            this.f60420s.postValue(Boolean.valueOf(!this.f60407a.D()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N(Throwable th2) throws Exception {
        this.f60417p.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            return;
        }
        this.f60415k.postValue(Integer.valueOf(this.f60407a.E()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P(Throwable th2) throws Exception {
        this.f60417p.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q(io.reactivex.disposables.b bVar) throws Exception {
        this.f60416o.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R() throws Exception {
        this.f60416o.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S(Boolean bool) {
        this.f60416o.postValue(bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T(Throwable th2) throws Exception {
        this.f60417p.postValue(Boolean.TRUE);
        th2.printStackTrace();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U(io.reactivex.disposables.b bVar) throws Exception {
        this.f60416o.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V() throws Exception {
        this.f60416o.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            this.f60414i.postValue(Boolean.valueOf(this.f60407a.D()));
            this.f60420s.postValue(Boolean.valueOf(!this.f60407a.D()));
        }
    }

    public void G() {
        this.f60421v.c(com.tplink.iot.Utils.iot.m.f(this.f60408b, true, ComponentType.ALARM_DETECTION, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.i0
            @Override // h80.b
            public final void a(Object obj) {
                this.f60620a.S((Boolean) obj);
            }
        }).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.j0
            @Override // df0.g
            public final void accept(Object obj) {
                this.f60626a.I(((Integer) obj).intValue());
            }
        }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.w
            @Override // df0.g
            public final void accept(Object obj) {
                this.f60697a.H((Throwable) obj);
            }
        }));
    }

    public void J(int i11) {
        this.f60422w = i11;
        if (i11 == 3) {
            this.f60421v.c(this.f60407a.H().E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.e0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60595a.T((Throwable) obj);
                }
            }).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.f0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60601a.U((io.reactivex.disposables.b) obj);
                }
            }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.g0
                @Override // df0.a
                public final void run() throws Exception {
                    this.f60608a.V();
                }
            }).M0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.h0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60614a.W((Boolean) obj);
                }
            }));
        } else {
            z70.o.s(this.f60408b, i11 == 1, new a());
        }
    }

    public void X() {
        E();
    }

    public void Y(int i11) {
        this.f60415k.postValue(Integer.valueOf(i11));
        F(i11);
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.f60421v.dispose();
    }
}
