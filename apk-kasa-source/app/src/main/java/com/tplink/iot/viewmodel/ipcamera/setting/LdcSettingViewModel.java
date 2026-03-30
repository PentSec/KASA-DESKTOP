package com.tplink.iot.viewmodel.ipcamera.setting;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameraapi.repo.LdcDianoseSettingRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class LdcSettingViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60080a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ObservableBoolean f60081b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f60082c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TPCameraDeviceContext f60083d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private LdcDianoseSettingRepository f60084e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private io.reactivex.disposables.a f60085f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public MutableLiveData<p20.a<String>> f60086g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private MediatorLiveData<Boolean> f60087i;

    public LdcSettingViewModel(@NonNull Application application) {
        super(application);
        this.f60080a = new MutableLiveData<>();
        this.f60081b = new ObservableBoolean(false);
        this.f60085f = new io.reactivex.disposables.a();
        this.f60086g = new MutableLiveData<>();
        this.f60087i = new MediatorLiveData<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s(Throwable th2) {
        this.f60081b.set(false);
        this.f60086g.postValue(new p20.a<>(getApplication().getString(R.string.general_failed)));
    }

    private void t() {
        this.f60081b.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u(Boolean bool) throws Exception {
        t();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v(Boolean bool) throws Exception {
        t();
    }

    private void w(boolean z11) {
        uo.h.r(this.f60082c, z11);
    }

    public void r(boolean z11) {
        this.f60081b.set(true);
        this.f60085f.c(this.f60084e.f0(z11).o0(bf0.a.a()).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.i9
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61175a.u((Boolean) obj);
            }
        }, new j9(this)));
        w(z11);
    }

    public void y(String str) {
        if (g80.x.a(this.f60082c, str)) {
            return;
        }
        this.f60082c = str;
        this.f60083d = null;
        if (str != null) {
            this.f60083d = TPIoTClientManager.Y0(str);
            LdcDianoseSettingRepository ldcDianoseSettingRepository = this.f60084e;
            if (ldcDianoseSettingRepository != null) {
                this.f60087i.removeSource(ldcDianoseSettingRepository.O());
            }
            LdcDianoseSettingRepository ldcDianoseSettingRepository2 = (LdcDianoseSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(this.f60083d, LdcDianoseSettingRepository.class);
            this.f60084e = ldcDianoseSettingRepository2;
            MediatorLiveData<Boolean> mediatorLiveData = this.f60087i;
            MutableLiveData<Boolean> mutableLiveDataO = ldcDianoseSettingRepository2.O();
            MediatorLiveData<Boolean> mediatorLiveData2 = this.f60087i;
            Objects.requireNonNull(mediatorLiveData2);
            mediatorLiveData.addSource(mutableLiveDataO, new com.tplink.iot.viewmodel.ipcamera.play.x0(mediatorLiveData2));
            this.f60085f.c(this.f60084e.c0().o0(bf0.a.a()).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.k9
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f61221a.v((Boolean) obj);
                }
            }, new j9(this)));
        }
    }

    public void z(LifecycleOwner lifecycleOwner) {
        MediatorLiveData<Boolean> mediatorLiveData = this.f60087i;
        MutableLiveData<Boolean> mutableLiveData = this.f60080a;
        Objects.requireNonNull(mutableLiveData);
        mediatorLiveData.observe(lifecycleOwner, new com.tplink.iot.viewmodel.ipcamera.play.x1(mutableLiveData));
    }
}
