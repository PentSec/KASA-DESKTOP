package com.tplink.iot.viewmodel.ipcamera.setting.aidetection;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.cloud.exception.IoTCloudException;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameraapi.repo.ExpressionDetectionRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.ComponentType;

/* JADX INFO: loaded from: classes5.dex */
public class ExpressionDetectionViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f60449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ExpressionDetectionRepository f60450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final MutableLiveData<p20.a<Boolean>> f60451c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MutableLiveData<p20.a<Boolean>> f60452d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MutableLiveData<p20.a<String>> f60453e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60454f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60455g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60456i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60457k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60458o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected final io.reactivex.disposables.a f60459p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected int f60460q;

    class a implements h80.b<com.tplink.libtpmediaother.database.model.e> {
        a() {
        }

        @Override // h80.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(com.tplink.libtpmediaother.database.model.e eVar) {
            ExpressionDetectionViewModel.this.f60454f.postValue(Boolean.valueOf(eVar.A()));
        }
    }

    class b implements h80.b<com.tplink.libtpmediaother.database.model.e> {
        b() {
        }

        @Override // h80.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(com.tplink.libtpmediaother.database.model.e eVar) {
            ExpressionDetectionViewModel.this.f60454f.postValue(Boolean.valueOf(!eVar.A()));
            eVar.L0(!eVar.A());
        }
    }

    public ExpressionDetectionViewModel(@NonNull Application application, TPCameraDeviceContext tPCameraDeviceContext) {
        super(application);
        this.f60451c = new MutableLiveData<>();
        this.f60452d = new MutableLiveData<>();
        this.f60453e = new MutableLiveData<>();
        Boolean bool = Boolean.FALSE;
        this.f60455g = new MutableLiveData<>(bool);
        this.f60456i = new MutableLiveData<>(bool);
        this.f60457k = new MutableLiveData<>(bool);
        this.f60458o = new MutableLiveData<>(bool);
        this.f60459p = new io.reactivex.disposables.a();
        String deviceIdMD5 = tPCameraDeviceContext.getDeviceIdMD5();
        this.f60449a = deviceIdMD5;
        ExpressionDetectionRepository expressionDetectionRepository = (ExpressionDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(deviceIdMD5, ExpressionDetectionRepository.class);
        this.f60450b = expressionDetectionRepository;
        this.f60454f = expressionDetectionRepository.C();
    }

    private void A() {
        int i11 = this.f60460q;
        if (i11 != 3) {
            z70.o.H(this.f60449a, i11 == 1, new b());
        } else {
            this.f60459p.c(this.f60450b.G(!r0.B()).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.e1
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60596a.F((io.reactivex.disposables.b) obj);
                }
            }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.f1
                @Override // df0.a
                public final void run() throws Exception {
                    this.f60602a.G();
                }
            }).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.g1
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60609a.H((Boolean) obj);
                }
            }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.h1
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60615a.I((Throwable) obj);
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C(Throwable th2) {
        if (th2 instanceof IoTCloudException) {
            this.f60452d.postValue(new p20.a<>(Boolean.TRUE));
        } else {
            this.f60453e.postValue(new p20.a<>(getApplication().getResources().getString(R.string.common_operation_failed)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D(int i11) {
        if (i11 == 1) {
            this.f60451c.postValue(new p20.a<>(Boolean.TRUE));
            uo.z.j(this.f60449a);
        } else if (i11 == 2) {
            O();
        } else if (i11 != 3) {
            this.f60452d.postValue(new p20.a<>(Boolean.TRUE));
        } else {
            this.f60452d.postValue(new p20.a<>(Boolean.TRUE));
            uo.z.i(this.f60449a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F(io.reactivex.disposables.b bVar) throws Exception {
        this.f60455g.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G() throws Exception {
        this.f60455g.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            this.f60454f.postValue(Boolean.valueOf(this.f60450b.B()));
            this.f60458o.postValue(Boolean.valueOf(!this.f60450b.B()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I(Throwable th2) throws Exception {
        this.f60456i.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J(Boolean bool) {
        this.f60455g.postValue(bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K(Throwable th2) throws Exception {
        this.f60456i.postValue(Boolean.TRUE);
        th2.printStackTrace();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L(io.reactivex.disposables.b bVar) throws Exception {
        this.f60455g.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M() throws Exception {
        this.f60455g.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            this.f60454f.postValue(Boolean.valueOf(this.f60450b.B()));
            this.f60458o.postValue(Boolean.valueOf(!this.f60450b.B()));
        }
    }

    public void B() {
        this.f60459p.c(com.tplink.iot.Utils.iot.m.f(this.f60449a, true, ComponentType.EXPRESSION_DETECTION, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.i1
            @Override // h80.b
            public final void a(Object obj) {
                this.f60621a.J((Boolean) obj);
            }
        }).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.j1
            @Override // df0.g
            public final void accept(Object obj) {
                this.f60627a.D(((Integer) obj).intValue());
            }
        }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.a1
            @Override // df0.g
            public final void accept(Object obj) {
                this.f60572a.C((Throwable) obj);
            }
        }));
    }

    public void E(int i11) {
        this.f60460q = i11;
        if (i11 == 3) {
            this.f60459p.c(this.f60450b.F().E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.z0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60713a.K((Throwable) obj);
                }
            }).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.b1
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60578a.L((io.reactivex.disposables.b) obj);
                }
            }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.c1
                @Override // df0.a
                public final void run() throws Exception {
                    this.f60584a.M();
                }
            }).M0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.d1
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60590a.N((Boolean) obj);
                }
            }));
        } else {
            z70.o.s(this.f60449a, i11 == 1, new a());
        }
    }

    public void O() {
        A();
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.f60459p.dispose();
    }
}
