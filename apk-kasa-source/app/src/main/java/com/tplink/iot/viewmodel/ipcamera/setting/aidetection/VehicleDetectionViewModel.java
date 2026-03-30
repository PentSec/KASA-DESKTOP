package com.tplink.iot.viewmodel.ipcamera.setting.aidetection;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.cloud.exception.IoTCloudException;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameraapi.repo.VehicleDetectionRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.ComponentType;

/* JADX INFO: loaded from: classes5.dex */
public class VehicleDetectionViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected String f60549a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f60550b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f60551c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MutableLiveData<p20.a<Boolean>> f60552d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MutableLiveData<p20.a<Boolean>> f60553e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final MutableLiveData<p20.a<String>> f60554f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60555g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final MutableLiveData<Integer> f60556i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60557k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60558o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60559p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final MutableLiveData<Integer> f60560q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60561r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected final io.reactivex.disposables.a f60562s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final VehicleDetectionRepository f60563v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected int f60564w;

    class a implements h80.b<com.tplink.libtpmediaother.database.model.e> {
        a() {
        }

        @Override // h80.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(com.tplink.libtpmediaother.database.model.e eVar) {
            VehicleDetectionViewModel.this.f60555g.postValue(Boolean.valueOf(eVar.h0()));
            VehicleDetectionViewModel.this.f60556i.postValue(Integer.valueOf(eVar.i0()));
        }
    }

    class b implements h80.b<com.tplink.libtpmediaother.database.model.e> {
        b() {
        }

        @Override // h80.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(com.tplink.libtpmediaother.database.model.e eVar) {
            VehicleDetectionViewModel.this.f60555g.postValue(Boolean.valueOf(!eVar.h0()));
            eVar.r1(!eVar.h0());
        }
    }

    class c implements h80.b<com.tplink.libtpmediaother.database.model.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f60567a;

        c(int i11) {
            this.f60567a = i11;
        }

        @Override // h80.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(com.tplink.libtpmediaother.database.model.e eVar) {
            eVar.s1(this.f60567a);
        }
    }

    public VehicleDetectionViewModel(@NonNull Application application, TPCameraDeviceContext tPCameraDeviceContext) {
        super(application);
        this.f60550b = 10;
        this.f60551c = 1;
        this.f60552d = new MutableLiveData<>();
        this.f60553e = new MutableLiveData<>();
        this.f60554f = new MutableLiveData<>();
        Boolean bool = Boolean.FALSE;
        this.f60557k = new MutableLiveData<>(bool);
        this.f60558o = new MutableLiveData<>(bool);
        this.f60559p = new MutableLiveData<>(bool);
        this.f60560q = new MutableLiveData<>(0);
        this.f60561r = new MutableLiveData<>(bool);
        this.f60562s = new io.reactivex.disposables.a();
        String deviceIdMD5 = tPCameraDeviceContext.getDeviceIdMD5();
        this.f60549a = deviceIdMD5;
        VehicleDetectionRepository vehicleDetectionRepository = (VehicleDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(deviceIdMD5, VehicleDetectionRepository.class);
        this.f60563v = vehicleDetectionRepository;
        this.f60555g = vehicleDetectionRepository.D();
        this.f60556i = vehicleDetectionRepository.E();
    }

    private void E() {
        int i11 = this.f60564w;
        if (i11 != 3) {
            z70.o.H(this.f60549a, i11 == 1, new b());
        } else {
            this.f60562s.c(this.f60563v.I(!r0.B(), this.f60563v.C()).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.j4
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60630a.K((io.reactivex.disposables.b) obj);
                }
            }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.k4
                @Override // df0.a
                public final void run() throws Exception {
                    this.f60636a.L();
                }
            }).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.l4
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60642a.M((Boolean) obj);
                }
            }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.m4
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60648a.N((Throwable) obj);
                }
            }));
        }
    }

    private void F(int i11) {
        int i12 = this.f60564w;
        if (i12 == 3) {
            this.f60562s.c(this.f60563v.I(this.f60555g.getValue().booleanValue(), i11).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.d4
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60593a.Q((io.reactivex.disposables.b) obj);
                }
            }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.e4
                @Override // df0.a
                public final void run() throws Exception {
                    this.f60599a.R();
                }
            }).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.f4
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60605a.O((Boolean) obj);
                }
            }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.g4
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60612a.P((Throwable) obj);
                }
            }));
        } else {
            z70.o.H(this.f60549a, i12 == 1, new c(i11));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H(Throwable th2) {
        if (th2 instanceof IoTCloudException) {
            this.f60553e.postValue(new p20.a<>(Boolean.TRUE));
        } else {
            this.f60554f.postValue(new p20.a<>(getApplication().getResources().getString(R.string.common_operation_failed)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I(int i11) {
        if (i11 == 1) {
            this.f60552d.postValue(new p20.a<>(Boolean.TRUE));
            uo.z.j(this.f60549a);
        } else if (i11 == 2) {
            X();
        } else if (i11 != 3) {
            this.f60553e.postValue(new p20.a<>(Boolean.TRUE));
        } else {
            this.f60553e.postValue(new p20.a<>(Boolean.TRUE));
            uo.z.i(this.f60549a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K(io.reactivex.disposables.b bVar) throws Exception {
        this.f60557k.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L() throws Exception {
        this.f60557k.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            this.f60555g.postValue(Boolean.valueOf(this.f60563v.B()));
            this.f60561r.postValue(Boolean.valueOf(!this.f60563v.B()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N(Throwable th2) throws Exception {
        this.f60558o.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            return;
        }
        this.f60556i.postValue(Integer.valueOf(this.f60563v.C()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P(Throwable th2) throws Exception {
        this.f60558o.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q(io.reactivex.disposables.b bVar) throws Exception {
        this.f60557k.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R() throws Exception {
        this.f60557k.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S(Boolean bool) {
        this.f60557k.postValue(bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T(Throwable th2) throws Exception {
        this.f60558o.postValue(Boolean.TRUE);
        th2.printStackTrace();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U(io.reactivex.disposables.b bVar) throws Exception {
        this.f60557k.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V() throws Exception {
        this.f60557k.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            this.f60555g.postValue(Boolean.valueOf(this.f60563v.B()));
            this.f60561r.postValue(Boolean.valueOf(!this.f60563v.B()));
        }
    }

    public void G() {
        this.f60562s.c(com.tplink.iot.Utils.iot.m.f(this.f60549a, true, ComponentType.VEHICLE_DETECTION, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.b4
            @Override // h80.b
            public final void a(Object obj) {
                this.f60581a.S((Boolean) obj);
            }
        }).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.h4
            @Override // df0.g
            public final void accept(Object obj) {
                this.f60618a.I(((Integer) obj).intValue());
            }
        }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.i4
            @Override // df0.g
            public final void accept(Object obj) {
                this.f60624a.H((Throwable) obj);
            }
        }));
    }

    public void J(int i11) {
        this.f60564w = i11;
        if (i11 == 3) {
            this.f60562s.c(this.f60563v.H().E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.n4
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60654a.T((Throwable) obj);
                }
            }).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.o4
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60660a.U((io.reactivex.disposables.b) obj);
                }
            }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.p4
                @Override // df0.a
                public final void run() throws Exception {
                    this.f60666a.V();
                }
            }).M0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.c4
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60587a.W((Boolean) obj);
                }
            }));
        } else {
            z70.o.s(this.f60549a, i11 == 1, new a());
        }
    }

    public void X() {
        E();
    }

    public void Y(int i11) {
        this.f60556i.postValue(Integer.valueOf(i11));
        F(i11);
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.f60562s.dispose();
    }
}
