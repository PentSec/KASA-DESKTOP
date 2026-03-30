package com.tplink.iot.viewmodel.ipcamera.setting;

import android.annotation.SuppressLint;
import android.app.Application;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libtapocameraapi.repo.LineCrossingDetectionRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.DetectionInfo;
import com.tplink.libtapocameranetwork.model.LineCrossingDetectionRegion;
import com.tplink.libtapocameranetwork.model.OptionSwitch;
import com.tplink.libtpmediaother.database.model.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class LineCrossingViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f60108a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LineCrossingDetectionRepository f60109b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f60110c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.tplink.libtpmediaother.database.model.e f60111d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final MutableLiveData<Boolean> f60112e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60113f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final MutableLiveData<Boolean> f60114g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final MutableLiveData<Boolean> f60115i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final MutableLiveData<List<LineCrossingDetectionRegion>> f60116k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ObservableBoolean f60117o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ObservableBoolean f60118p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final io.reactivex.disposables.a f60119q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final MutableLiveData<Boolean> f60120r;

    public LineCrossingViewModel(@NonNull Application application, TPCameraDeviceContext tPCameraDeviceContext) {
        super(application);
        this.f60110c = 3;
        Boolean bool = Boolean.FALSE;
        this.f60112e = new MutableLiveData<>(bool);
        this.f60113f = new MutableLiveData<>(bool);
        this.f60114g = new MutableLiveData<>(bool);
        this.f60115i = new MutableLiveData<>(bool);
        this.f60116k = new MutableLiveData<>();
        this.f60117o = new ObservableBoolean(false);
        this.f60118p = new ObservableBoolean(false);
        this.f60119q = new io.reactivex.disposables.a();
        this.f60120r = new MutableLiveData<>(bool);
        String deviceIdMD5 = tPCameraDeviceContext.getDeviceIdMD5();
        this.f60108a = deviceIdMD5;
        this.f60109b = (LineCrossingDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(deviceIdMD5, LineCrossingDetectionRepository.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N(Throwable th2) throws Exception {
        d0();
        this.f60115i.postValue(Boolean.TRUE);
        th2.printStackTrace();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O(io.reactivex.disposables.b bVar) throws Exception {
        this.f60114g.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P() throws Exception {
        this.f60114g.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            d0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R(com.tplink.libtpmediaother.database.model.e eVar) {
        this.f60111d = eVar;
        this.f60112e.postValue(Boolean.valueOf(eVar.k0()));
        this.f60116k.postValue(com.tplink.iot.view.ipcamera.preview.mode.a.e(this.f60111d.K()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U(io.reactivex.disposables.b bVar) throws Exception {
        this.f60114g.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V() throws Exception {
        this.f60114g.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W(DetectionInfo detectionInfo, Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            d0();
            this.f60113f.postValue(Boolean.valueOf(detectionInfo.getEnabled() != null && OptionSwitch.isOff(detectionInfo.getEnabled())));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void X(Throwable th2) throws Exception {
        d0();
        this.f60115i.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Y(io.reactivex.disposables.b bVar) throws Exception {
        this.f60114g.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z() throws Exception {
        this.f60114g.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a0(Throwable th2) throws Exception {
        th2.printStackTrace();
        this.f60115i.postValue(Boolean.TRUE);
        d0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b0(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            d0();
            this.f60120r.postValue(Boolean.TRUE);
        }
    }

    private void e0(final boolean z11) {
        z70.o.H(this.f60108a, this.f60110c == 1, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.w9
            @Override // h80.b
            public final void a(Object obj) {
                ((com.tplink.libtpmediaother.database.model.e) obj).U0(z11);
            }
        });
    }

    private void f0(List<LineCrossingDetectionRegion> list) {
        boolean z11 = this.f60110c == 1;
        final ArrayList arrayList = new ArrayList();
        Iterator<LineCrossingDetectionRegion> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new e.c(it.next()));
        }
        z70.o.H(this.f60108a, z11, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.x9
            @Override // h80.b
            public final void a(Object obj) {
                ((com.tplink.libtpmediaother.database.model.e) obj).V0(arrayList);
            }
        });
    }

    private void g0(final DetectionInfo detectionInfo) {
        this.f60119q.c(this.f60109b.W(detectionInfo).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.fa
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f60981a.U((io.reactivex.disposables.b) obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.ga
            @Override // df0.a
            public final void run() throws Exception {
                this.f61137a.V();
            }
        }).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.t9
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61502a.W(detectionInfo, (Boolean) obj);
            }
        }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.u9
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61544a.X((Throwable) obj);
            }
        }));
    }

    public String E() {
        return this.f60108a;
    }

    public int F(LineCrossingDetectionRegion lineCrossingDetectionRegion) {
        String direction = lineCrossingDetectionRegion.getDirection();
        direction.hashCode();
        switch (direction) {
            case "AtoB":
                return 0;
            case "BtoA":
                return 1;
            case "both":
            default:
                return 2;
        }
    }

    public String G(int i11) {
        return i11 != 0 ? i11 != 1 ? "both" : "BtoA" : "AtoB";
    }

    public MutableLiveData<Boolean> H() {
        return this.f60115i;
    }

    public MutableLiveData<Boolean> I() {
        return this.f60120r;
    }

    public MutableLiveData<Boolean> J() {
        return this.f60112e;
    }

    public MutableLiveData<Boolean> K() {
        return this.f60114g;
    }

    public MutableLiveData<List<LineCrossingDetectionRegion>> L() {
        return this.f60116k;
    }

    @SuppressLint({"CheckResult"})
    public void M(int i11) {
        this.f60110c = i11;
        if (i11 != 3) {
            c0();
        } else {
            this.f60119q.c(this.f60109b.Q().E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.ba
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60728a.N((Throwable) obj);
                }
            }).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.ca
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60870a.O((io.reactivex.disposables.b) obj);
                }
            }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.da
                @Override // df0.a
                public final void run() throws Exception {
                    this.f60894a.P();
                }
            }).M0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.ea
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60962a.Q((Boolean) obj);
                }
            }));
        }
    }

    public void c0() {
        z70.o.s(this.f60108a, this.f60110c == 1, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.v9
            @Override // h80.b
            public final void a(Object obj) {
                this.f61560a.R((com.tplink.libtpmediaother.database.model.e) obj);
            }
        });
    }

    public void d0() {
        this.f60112e.postValue(Boolean.valueOf(this.f60109b.getLineCrossingSetting().c()));
        this.f60116k.postValue(new ArrayList(this.f60109b.getLineCrossingSetting().a()));
    }

    public void h0(boolean z11) {
        if (this.f60110c == 3) {
            g0(new DetectionInfo(z11 ? "on" : "off"));
        } else {
            e0(z11);
            this.f60112e.postValue(Boolean.valueOf(z11));
        }
        uo.e.i(this.f60108a, z11, this.f60110c != 3);
    }

    public void i0(List<LineCrossingDetectionRegion> list) {
        if (this.f60110c == 3) {
            this.f60119q.c(this.f60109b.J(list).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.s9
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f61481a.Y((io.reactivex.disposables.b) obj);
                }
            }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.y9
                @Override // df0.a
                public final void run() throws Exception {
                    this.f61660a.Z();
                }
            }).E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.z9
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f61672a.a0((Throwable) obj);
                }
            }).M0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aa
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60379a.b0((Boolean) obj);
                }
            }));
        } else {
            f0(list);
            this.f60120r.postValue(Boolean.TRUE);
        }
        uo.e.h(this.f60108a, list.size(), this.f60110c != 3);
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.f60119q.dispose();
    }
}
