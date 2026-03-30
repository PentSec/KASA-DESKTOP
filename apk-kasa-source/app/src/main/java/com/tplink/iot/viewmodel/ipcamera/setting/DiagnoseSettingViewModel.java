package com.tplink.iot.viewmodel.ipcamera.setting;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameraapi.repo.CommonCameraRepository;
import com.tplink.libtapocameraapi.repo.LdcDianoseSettingRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.ComponentType;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class DiagnoseSettingViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MutableLiveData<Boolean> f59990a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ObservableBoolean f59991b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f59992c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TPCameraDeviceContext f59993d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private LdcDianoseSettingRepository f59994e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private io.reactivex.disposables.a f59995f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public MutableLiveData<p20.a<String>> f59996g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public MutableLiveData<p20.a<Boolean>> f59997i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private MediatorLiveData<Boolean> f59998k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private MediatorLiveData<Boolean> f59999o;

    public DiagnoseSettingViewModel(@NonNull Application application) {
        super(application);
        this.f59990a = new MutableLiveData<>();
        this.f59991b = new ObservableBoolean(false);
        this.f59995f = new io.reactivex.disposables.a();
        this.f59996g = new MutableLiveData<>();
        this.f59997i = new MutableLiveData<>();
        this.f59998k = new MediatorLiveData<>();
        this.f59999o = new MediatorLiveData<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A(Boolean bool) throws Exception {
        v();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B(Boolean bool) {
        this.f59997i.postValue(new p20.a<>(bool));
    }

    private void C(boolean z11) {
        uo.h.q(this.f59992c, z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u(Throwable th2) {
        this.f59991b.set(false);
        this.f59996g.postValue(new p20.a<>(getApplication().getString(R.string.general_failed)));
    }

    private void v() {
        this.f59991b.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y(Boolean bool) throws Exception {
        v();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t z(CameraComponent cameraComponent) throws Exception {
        return cameraComponent.hasComponent(ComponentType.DIAGNOSE) ? this.f59994e.b0(false) : ze0.q.h0(Boolean.TRUE);
    }

    public void D(String str) {
        if (g80.x.a(this.f59992c, str)) {
            return;
        }
        this.f59992c = str;
        this.f59993d = null;
        if (str != null) {
            this.f59993d = TPIoTClientManager.Y0(str);
            LdcDianoseSettingRepository ldcDianoseSettingRepository = this.f59994e;
            if (ldcDianoseSettingRepository != null) {
                this.f59998k.removeSource(ldcDianoseSettingRepository.N());
            }
            LdcDianoseSettingRepository ldcDianoseSettingRepository2 = (LdcDianoseSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(this.f59993d, LdcDianoseSettingRepository.class);
            this.f59994e = ldcDianoseSettingRepository2;
            MediatorLiveData<Boolean> mediatorLiveData = this.f59998k;
            MutableLiveData<Boolean> mutableLiveDataN = ldcDianoseSettingRepository2.N();
            MediatorLiveData<Boolean> mediatorLiveData2 = this.f59998k;
            Objects.requireNonNull(mediatorLiveData2);
            mediatorLiveData.addSource(mutableLiveDataN, new com.tplink.iot.viewmodel.ipcamera.play.x0(mediatorLiveData2));
            this.f59994e.P().postValue(Boolean.FALSE);
            MediatorLiveData<Boolean> mediatorLiveData3 = this.f59999o;
            MutableLiveData<Boolean> mutableLiveDataP = this.f59994e.P();
            MediatorLiveData<Boolean> mediatorLiveData4 = this.f59999o;
            Objects.requireNonNull(mediatorLiveData4);
            mediatorLiveData3.addSource(mutableLiveDataP, new com.tplink.iot.viewmodel.ipcamera.play.x0(mediatorLiveData4));
            this.f59995f.c(((CommonCameraRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(this.f59993d, CommonCameraRepository.class)).V1().P(new df0.l() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.p6
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f61320a.z((CameraComponent) obj);
                }
            }).o0(bf0.a.a()).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.q6
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f61438a.A((Boolean) obj);
                }
            }, new o6(this)));
        }
    }

    public void E(LifecycleOwner lifecycleOwner) {
        MediatorLiveData<Boolean> mediatorLiveData = this.f59998k;
        MutableLiveData<Boolean> mutableLiveData = this.f59990a;
        Objects.requireNonNull(mutableLiveData);
        mediatorLiveData.observe(lifecycleOwner, new com.tplink.iot.viewmodel.ipcamera.play.x1(mutableLiveData));
        this.f59999o.observe(lifecycleOwner, new Observer() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.r6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f61459a.B((Boolean) obj);
            }
        });
    }

    public void t(boolean z11) {
        this.f59991b.set(true);
        this.f59995f.c(this.f59994e.d0(z11).o0(bf0.a.a()).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.n6
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61280a.y((Boolean) obj);
            }
        }, new o6(this)));
        C(z11);
    }

    public boolean w() {
        TPCameraDeviceContext tPCameraDeviceContext = this.f59993d;
        return (tPCameraDeviceContext == null || tPCameraDeviceContext.getIoTDevice() == null || !this.f59993d.getIoTDevice().isCameraHub()) ? false : true;
    }
}
