package com.tplink.iot.viewmodel.ipcamera.setting;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libtapocameraapi.repo.AlarmSettingRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.business.model.AlertOption;

/* JADX INFO: loaded from: classes5.dex */
public class AlarmTypeViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MutableLiveData<Boolean> f59788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MutableLiveData<Boolean> f59789b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final MutableLiveData<AlertOption> f59790c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private AlarmSettingRepository f59791d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f59792e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f59793f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private io.reactivex.disposables.a f59794g;

    public AlarmTypeViewModel(@NonNull Application application, TPCameraDeviceContext tPCameraDeviceContext) {
        super(application);
        Boolean bool = Boolean.FALSE;
        this.f59788a = new MutableLiveData<>(bool);
        this.f59789b = new MutableLiveData<>(bool);
        this.f59790c = new MutableLiveData<>();
        this.f59794g = new io.reactivex.disposables.a();
        String deviceIdMD5 = tPCameraDeviceContext.getDeviceIdMD5();
        this.f59792e = deviceIdMD5;
        this.f59791d = (AlarmSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(deviceIdMD5, AlarmSettingRepository.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A() throws Exception {
        this.f59788a.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B(Boolean bool) throws Exception {
        D();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C(Throwable th2) throws Exception {
        D();
        th2.printStackTrace();
        this.f59789b.postValue(Boolean.TRUE);
    }

    private void D() {
        AlertOption alertOptionU = AlertOption.SOUND;
        n20.c cVarE = this.f59791d.E();
        if (cVarE != null) {
            alertOptionU = u(cVarE.j(), cVarE.h());
        }
        this.f59790c.postValue(alertOptionU);
    }

    private void E() {
        z70.o.s(this.f59792e, this.f59793f == 1, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.m1
            @Override // h80.b
            public final void a(Object obj) {
                this.f61254a.w((com.tplink.libtpmediaother.database.model.e) obj);
            }
        });
    }

    private void F(final boolean z11, final boolean z12) {
        z70.o.H(this.f59792e, this.f59793f == 1, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.n1
            @Override // h80.b
            public final void a(Object obj) {
                AlarmTypeViewModel.y(z11, z12, (com.tplink.libtpmediaother.database.model.e) obj);
            }
        });
    }

    private AlertOption u(boolean z11, boolean z12) {
        return (z12 && z11) ? AlertOption.BOTH : z12 ? AlertOption.LIGHT : AlertOption.SOUND;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w(com.tplink.libtpmediaother.database.model.e eVar) {
        this.f59790c.postValue(u(eVar.l(), eVar.i()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void y(boolean z11, boolean z12, com.tplink.libtpmediaother.database.model.e eVar) {
        eVar.w0(z11);
        eVar.t0(z12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z(io.reactivex.disposables.b bVar) throws Exception {
        this.f59788a.postValue(Boolean.TRUE);
    }

    public void G(AlertOption alertOption) {
        boolean z11 = alertOption != AlertOption.LIGHT;
        boolean z12 = alertOption != AlertOption.SOUND;
        if (this.f59793f == 3) {
            this.f59794g.c(this.f59791d.q0(z11, z12).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.i1
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f61166a.z((io.reactivex.disposables.b) obj);
                }
            }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.j1
                @Override // df0.a
                public final void run() throws Exception {
                    this.f61187a.A();
                }
            }).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.k1
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f61212a.B((Boolean) obj);
                }
            }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.l1
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f61235a.C((Throwable) obj);
                }
            }));
        } else {
            F(z11, z12);
            this.f59790c.postValue(alertOption);
        }
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.f59794g.dispose();
    }

    public void v(int i11) {
        this.f59793f = i11;
        if (i11 == 3) {
            D();
        } else {
            E();
        }
    }
}
