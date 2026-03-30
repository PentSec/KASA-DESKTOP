package com.tplink.iot.viewmodel.ipcamera.setting;

import android.annotation.SuppressLint;
import android.app.Application;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libtapocameraapi.repo.AreaIntrusionRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.DetectionInfo;
import com.tplink.libtapocameranetwork.model.OptionSwitch;
import com.tplink.libtpmediaother.database.model.e;
import java.util.ArrayList;
import java.util.List;
import n20.d;

/* JADX INFO: loaded from: classes5.dex */
public class AreaIntrusionViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f59817a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AreaIntrusionRepository f59818b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f59819c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.tplink.libtpmediaother.database.model.e f59820d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final MutableLiveData<Boolean> f59821e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final MutableLiveData<Boolean> f59822f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final MutableLiveData<Boolean> f59823g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final MutableLiveData<Boolean> f59824i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final MutableLiveData<List<d.a>> f59825k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ObservableBoolean f59826o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ObservableBoolean f59827p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final ObservableBoolean f59828q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final io.reactivex.disposables.a f59829r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final MutableLiveData<Boolean> f59830s;

    public AreaIntrusionViewModel(@NonNull Application application, TPCameraDeviceContext tPCameraDeviceContext) {
        super(application);
        this.f59819c = 3;
        Boolean bool = Boolean.FALSE;
        this.f59821e = new MutableLiveData<>(bool);
        this.f59822f = new MutableLiveData<>(bool);
        this.f59823g = new MutableLiveData<>(bool);
        this.f59824i = new MutableLiveData<>(bool);
        this.f59825k = new MutableLiveData<>();
        this.f59826o = new ObservableBoolean(false);
        this.f59827p = new ObservableBoolean(false);
        this.f59828q = new ObservableBoolean(false);
        this.f59829r = new io.reactivex.disposables.a();
        this.f59830s = new MutableLiveData<>(bool);
        String deviceIdMD5 = tPCameraDeviceContext.getDeviceIdMD5();
        this.f59817a = deviceIdMD5;
        this.f59818b = (AreaIntrusionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(deviceIdMD5, AreaIntrusionRepository.class);
    }

    private List<e.C0418e> G(List<d.a> list) {
        ArrayList arrayList = new ArrayList();
        for (d.a aVar : list) {
            e.C0418e c0418e = new e.C0418e();
            c0418e.g(aVar.a());
            c0418e.h(aVar.b());
            c0418e.i(aVar.c());
            c0418e.j(aVar.d());
            arrayList.add(c0418e);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P(com.tplink.libtpmediaother.database.model.e eVar) {
        this.f59820d = eVar;
        List<d.a> listC = com.tplink.iot.view.ipcamera.preview.mode.a.c(eVar.t());
        this.f59825k.postValue(listC);
        F(listC);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q(Throwable th2) throws Exception {
        f0();
        this.f59824i.postValue(Boolean.TRUE);
        th2.printStackTrace();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R(io.reactivex.disposables.b bVar) throws Exception {
        this.f59823g.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S() throws Exception {
        this.f59823g.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            f0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U(com.tplink.libtpmediaother.database.model.e eVar) {
        this.f59820d = eVar;
        this.f59821e.postValue(Boolean.valueOf(eVar.j0()));
        this.f59825k.postValue(com.tplink.iot.view.ipcamera.preview.mode.a.c(this.f59820d.t()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W(List list, com.tplink.libtpmediaother.database.model.e eVar) {
        eVar.E0(G(list));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void X(io.reactivex.disposables.b bVar) throws Exception {
        this.f59823g.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Y() throws Exception {
        this.f59823g.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z(DetectionInfo detectionInfo, Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            f0();
            this.f59822f.postValue(Boolean.valueOf(detectionInfo.getEnabled() != null && OptionSwitch.isOff(detectionInfo.getEnabled())));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a0(Throwable th2) throws Exception {
        f0();
        this.f59824i.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b0(io.reactivex.disposables.b bVar) throws Exception {
        this.f59823g.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c0() throws Exception {
        this.f59823g.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d0(Throwable th2) throws Exception {
        th2.printStackTrace();
        this.f59824i.postValue(Boolean.TRUE);
        f0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e0(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            f0();
            this.f59830s.postValue(Boolean.TRUE);
        }
    }

    private void h0(final boolean z11) {
        z70.o.H(this.f59817a, this.f59819c == 1, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.r2
            @Override // h80.b
            public final void a(Object obj) {
                ((com.tplink.libtpmediaother.database.model.e) obj).D0(z11);
            }
        });
    }

    private void i0(final List<d.a> list) {
        z70.o.H(this.f59817a, this.f59819c == 1, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.j2
            @Override // h80.b
            public final void a(Object obj) {
                this.f61188a.W(list, (com.tplink.libtpmediaother.database.model.e) obj);
            }
        });
    }

    private void j0(final DetectionInfo detectionInfo) {
        this.f59829r.c(this.f59818b.d0(detectionInfo).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.s2
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61474a.X((io.reactivex.disposables.b) obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.e2
            @Override // df0.a
            public final void run() throws Exception {
                this.f60955a.Y();
            }
        }).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.f2
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f60973a.Z(detectionInfo, (Boolean) obj);
            }
        }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.g2
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61130a.a0((Throwable) obj);
            }
        }));
    }

    public void F(List<d.a> list) {
        for (d.a aVar : list) {
            if (aVar.c() == 0 && aVar.d() == 0 && aVar.a() == 10000 && aVar.b() == 10000) {
                this.f59828q.set(true);
                return;
            }
            this.f59828q.set(false);
        }
    }

    public void H() {
        int i11 = this.f59819c;
        if (i11 != 3) {
            z70.o.s(this.f59817a, i11 == 1, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.i2
                @Override // h80.b
                public final void a(Object obj) {
                    this.f61167a.P((com.tplink.libtpmediaother.database.model.e) obj);
                }
            });
            return;
        }
        n20.d areaIntrusionSetting = this.f59818b.getAreaIntrusionSetting();
        this.f59825k.postValue(areaIntrusionSetting.a());
        F(areaIntrusionSetting.a());
    }

    public String I() {
        return this.f59817a;
    }

    public MutableLiveData<Boolean> J() {
        return this.f59824i;
    }

    public MutableLiveData<Boolean> K() {
        return this.f59830s;
    }

    public MutableLiveData<Boolean> L() {
        return this.f59821e;
    }

    public MutableLiveData<Boolean> M() {
        return this.f59823g;
    }

    public MutableLiveData<List<d.a>> N() {
        return this.f59825k;
    }

    @SuppressLint({"CheckResult"})
    public void O(int i11) {
        this.f59819c = i11;
        if (i11 != 3) {
            g0();
        } else {
            this.f59829r.c(this.f59818b.X().E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.d2
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60885a.Q((Throwable) obj);
                }
            }).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.k2
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f61213a.R((io.reactivex.disposables.b) obj);
                }
            }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.l2
                @Override // df0.a
                public final void run() throws Exception {
                    this.f61236a.S();
                }
            }).M0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.m2
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f61255a.T((Boolean) obj);
                }
            }));
        }
    }

    public void f0() {
        this.f59821e.postValue(Boolean.valueOf(this.f59818b.getAreaIntrusionSetting().c()));
        this.f59825k.postValue(this.f59818b.getAreaIntrusionSetting().a());
    }

    public void g0() {
        z70.o.s(this.f59817a, this.f59819c == 1, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.h2
            @Override // h80.b
            public final void a(Object obj) {
                this.f61147a.U((com.tplink.libtpmediaother.database.model.e) obj);
            }
        });
    }

    public void k0(boolean z11) {
        if (this.f59819c == 3) {
            j0(new DetectionInfo(z11 ? "on" : "off"));
        } else {
            h0(z11);
            this.f59821e.postValue(Boolean.valueOf(z11));
        }
        uo.e.c(this.f59817a, z11, this.f59819c != 3);
    }

    public void l0(List<d.a> list) {
        if (this.f59819c == 3) {
            this.f59829r.c(this.f59818b.N(list).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.n2
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f61276a.b0((io.reactivex.disposables.b) obj);
                }
            }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.o2
                @Override // df0.a
                public final void run() throws Exception {
                    this.f61296a.c0();
                }
            }).E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.p2
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f61317a.d0((Throwable) obj);
                }
            }).M0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.q2
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f61434a.e0((Boolean) obj);
                }
            }));
        } else {
            i0(list);
            this.f59830s.postValue(Boolean.TRUE);
        }
        uo.e.b(this.f59817a, list.size(), this.f59819c != 3);
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.f59829r.dispose();
    }
}
