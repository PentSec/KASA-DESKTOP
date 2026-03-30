package com.tplink.iot.viewmodel.ipcamera.setting;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libtapocameraapi.repo.MotionDetectionRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtpmediaother.database.model.e;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class MotionDetectionViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final MutableLiveData<List<n20.e>> f60132c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ObservableInt f60133d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public MutableLiveData<Integer> f60134e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60135f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60136g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60137i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ObservableBoolean f60138k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ObservableBoolean f60139o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ObservableBoolean f60140p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ObservableBoolean f60141q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final io.reactivex.disposables.a f60142r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f60143s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private com.tplink.libtpmediaother.database.model.e f60144v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f60145w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private MotionDetectionRepository f60146x;

    public MotionDetectionViewModel(@NonNull Application application, TPCameraDeviceContext tPCameraDeviceContext) {
        super(application);
        Boolean bool = Boolean.FALSE;
        this.f60130a = new MutableLiveData<>(bool);
        this.f60131b = new MutableLiveData<>(bool);
        this.f60132c = new MutableLiveData<>();
        this.f60133d = new ObservableInt(30);
        this.f60134e = new MutableLiveData<>();
        this.f60135f = new MutableLiveData<>(bool);
        this.f60136g = new MutableLiveData<>(bool);
        this.f60137i = new MutableLiveData<>(bool);
        this.f60138k = new ObservableBoolean(false);
        this.f60139o = new ObservableBoolean(false);
        this.f60140p = new ObservableBoolean(false);
        this.f60141q = new ObservableBoolean(false);
        this.f60142r = new io.reactivex.disposables.a();
        this.f60143s = tPCameraDeviceContext.getDeviceIdMD5();
        this.f60146x = (MotionDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(tPCameraDeviceContext, MotionDetectionRepository.class);
        if (tPCameraDeviceContext.getCameraDevice() == null || tPCameraDeviceContext.getCameraDevice().getCameraComponent() == null) {
            return;
        }
        this.f60141q.set(tPCameraDeviceContext.getCameraDevice().getCameraComponent().isSupportDetectionSensitivityRange());
    }

    private List<e.C0418e> H(List<n20.e> list) {
        ArrayList arrayList = new ArrayList();
        for (n20.e eVar : list) {
            e.C0418e c0418e = new e.C0418e();
            c0418e.g(eVar.a());
            c0418e.h(eVar.b());
            c0418e.i(eVar.c());
            c0418e.j(eVar.d());
            arrayList.add(c0418e);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L(com.tplink.libtpmediaother.database.model.e eVar) {
        this.f60144v = eVar;
        List<n20.e> listI = com.tplink.iot.view.ipcamera.preview.mode.a.i(eVar.b0());
        this.f60132c.postValue(listI);
        G(listI);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M(Throwable th2) throws Exception {
        c0();
        this.f60136g.postValue(Boolean.TRUE);
        th2.printStackTrace();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N(io.reactivex.disposables.b bVar) throws Exception {
        this.f60135f.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O() throws Exception {
        this.f60135f.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            c0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q(com.tplink.libtpmediaother.database.model.e eVar) {
        this.f60144v = eVar;
        this.f60130a.postValue(Boolean.valueOf(eVar.y()));
        this.f60132c.postValue(com.tplink.iot.view.ipcamera.preview.mode.a.i(eVar.b0()));
        this.f60133d.set(this.f60144v.d0() - 20);
        this.f60134e.postValue(Integer.valueOf(this.f60144v.d0()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R(List list, com.tplink.libtpmediaother.database.model.e eVar) {
        eVar.l1(H(list));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U(io.reactivex.disposables.b bVar) throws Exception {
        this.f60135f.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V(Throwable th2) throws Exception {
        this.f60136g.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W() throws Exception {
        this.f60137i.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void X() throws Exception {
        this.f60135f.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Y(boolean z11, Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            c0();
            this.f60131b.postValue(Boolean.valueOf(!z11));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z(Throwable th2) throws Exception {
        c0();
        this.f60136g.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a0(io.reactivex.disposables.b bVar) throws Exception {
        this.f60135f.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b0() throws Exception {
        this.f60135f.postValue(Boolean.FALSE);
    }

    private void e0(boolean z11, boolean z12) {
        uo.e.l(this.f60143s, z11, z12);
    }

    private void f0(List<n20.e> list) {
        uo.e.j(this.f60143s, list == null ? 0 : list.size(), this.f60145w != 3);
    }

    private void g0(String str) {
        uo.e.k(this.f60143s, str, this.f60145w != 3);
    }

    private void h0(final List<n20.e> list) {
        z70.o.H(this.f60143s, this.f60145w == 1, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.ua
            @Override // h80.b
            public final void a(Object obj) {
                this.f61545a.R(list, (com.tplink.libtpmediaother.database.model.e) obj);
            }
        });
    }

    private void i0(final boolean z11) {
        z70.o.H(this.f60143s, this.f60145w == 1, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.db
            @Override // h80.b
            public final void a(Object obj) {
                ((com.tplink.libtpmediaother.database.model.e) obj).J0(z11);
            }
        });
    }

    private void j0(final int i11) {
        z70.o.H(this.f60143s, this.f60145w == 1, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.na
            @Override // h80.b
            public final void a(Object obj) {
                ((com.tplink.libtpmediaother.database.model.e) obj).n1(i11);
            }
        });
    }

    private void l0(final boolean z11, int i11) {
        this.f60142r.c(this.f60146x.J(z11, i11).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.va
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61561a.a0((io.reactivex.disposables.b) obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.wa
            @Override // df0.a
            public final void run() throws Exception {
                this.f61625a.b0();
            }
        }).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.xa
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61642a.Y(z11, (Boolean) obj);
            }
        }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.ya
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61661a.Z((Throwable) obj);
            }
        }));
    }

    public void G(List<n20.e> list) {
        for (n20.e eVar : list) {
            if (eVar.c() == 0 && eVar.d() == 0 && eVar.a() == 10000 && eVar.b() == 10000) {
                this.f60140p.set(true);
                return;
            }
            this.f60140p.set(false);
        }
    }

    public void I() {
        int i11 = this.f60145w;
        if (i11 != 3) {
            z70.o.s(this.f60143s, i11 == 1, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.ta
                @Override // h80.b
                public final void a(Object obj) {
                    this.f61504a.L((com.tplink.libtpmediaother.database.model.e) obj);
                }
            });
            return;
        }
        n20.h hVarN = this.f60146x.N();
        this.f60132c.postValue(hVarN.c());
        G(hVarN.c());
    }

    public String J() {
        return this.f60143s;
    }

    public void K(int i11) {
        this.f60145w = i11;
        if (i11 != 3) {
            d0();
        } else {
            this.f60142r.c(this.f60146x.b0().E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.za
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f61673a.M((Throwable) obj);
                }
            }).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.ab
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60380a.N((io.reactivex.disposables.b) obj);
                }
            }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.bb
                @Override // df0.a
                public final void run() throws Exception {
                    this.f60840a.O();
                }
            }).M0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.cb
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60871a.P((Boolean) obj);
                }
            }));
        }
    }

    public void c0() {
        this.f60130a.postValue(Boolean.valueOf(this.f60146x.N().e()));
        this.f60132c.postValue(this.f60146x.N().c());
        this.f60133d.set(this.f60146x.N().d() - 20);
        if (this.f60141q.get()) {
            this.f60134e.postValue(Integer.valueOf(this.f60146x.N().d()));
        }
    }

    public void d0() {
        z70.o.s(this.f60143s, this.f60145w == 1, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.oa
            @Override // h80.b
            public final void a(Object obj) {
                this.f61303a.Q((com.tplink.libtpmediaother.database.model.e) obj);
            }
        });
    }

    public void k0(List<n20.e> list) {
        f0(list);
        if (this.f60145w == 3) {
            this.f60142r.c(this.f60146x.e0(list).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.pa
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f61323a.U((io.reactivex.disposables.b) obj);
                }
            }).E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.qa
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f61442a.V((Throwable) obj);
                }
            }).B(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.ra
                @Override // df0.a
                public final void run() throws Exception {
                    this.f61463a.W();
                }
            }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.sa
                @Override // df0.a
                public final void run() throws Exception {
                    this.f61482a.X();
                }
            }).L0());
        } else {
            h0(list);
            this.f60137i.postValue(Boolean.TRUE);
        }
    }

    public void m0(boolean z11) {
        if (this.f60145w == 3) {
            l0(z11, this.f60146x.N().d());
        } else {
            i0(z11);
            this.f60130a.postValue(Boolean.valueOf(z11));
        }
        e0(z11, this.f60145w != 3);
    }

    public void n0(int i11) {
        if (this.f60145w == 3) {
            l0(this.f60146x.N().e(), i11);
        } else {
            j0(i11);
        }
    }

    public void o0(int i11) {
        int i12 = this.f60133d.get();
        this.f60133d.set(i11);
        if (i11 > i12) {
            if (i11 > 38) {
                g0("High");
                i12 = 60;
            } else if (i11 > 8) {
                g0("Normal");
                i12 = 30;
            }
        } else if (i11 < i12) {
            if (i11 < 22) {
                g0("Low");
                i12 = 0;
            } else if (i11 < 52) {
                g0("Normal");
                i12 = 30;
            }
        }
        this.f60133d.set(i12);
        n0(i12 + 20);
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.f60142r.dispose();
    }

    public void p0(int i11) {
        n0(i11);
    }
}
