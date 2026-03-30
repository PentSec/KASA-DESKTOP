package com.tplink.iot.viewmodel.ipcamera.play;

import android.app.Application;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.StringRes;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.OnLifecycleEvent;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameraapi.repo.CommonCameraRepository;
import com.tplink.libtapocameraapi.repo.LensMaskRepository;
import com.tplink.libtapocameraapi.repo.NightVisionRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.ComponentType;
import com.tplink.libtapocameranetwork.net.CameraException;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class LensMaskViewModel extends AndroidViewModel implements LifecycleObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MutableLiveData<Boolean> f59109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MutableLiveData<Boolean> f59110b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final MutableLiveData<Boolean> f59111c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f59112d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private io.reactivex.disposables.a f59113e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private LensMaskRepository f59114f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private NightVisionRepository f59115g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private MediatorLiveData<Boolean> f59116i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private MediatorLiveData<Boolean> f59117k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private CommonCameraRepository f59118o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public MutableLiveData<p20.a<String>> f59119p;

    public LensMaskViewModel(@NonNull Application application) {
        super(application);
        this.f59109a = new MutableLiveData<>();
        this.f59110b = new MutableLiveData<>(Boolean.FALSE);
        this.f59111c = new MutableLiveData<>();
        this.f59113e = new io.reactivex.disposables.a();
        this.f59116i = new MediatorLiveData<>();
        this.f59117k = new MediatorLiveData<>();
        this.f59119p = new MutableLiveData<>();
    }

    private String B(@StringRes int i11) {
        return getApplication().getString(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C(Throwable th2) {
        this.f59111c.setValue(Boolean.FALSE);
        MutableLiveData<Boolean> mutableLiveData = this.f59109a;
        mutableLiveData.setValue(Boolean.valueOf(g80.i.j(mutableLiveData)));
        E(th2);
    }

    private void D(Runnable runnable) {
        if (runnable != null) {
            runnable.run();
        }
        this.f59111c.setValue(Boolean.FALSE);
    }

    private void E(Throwable th2) {
        F(th2, B(R.string.general_failed));
    }

    private void F(Throwable th2, String str) {
        qb0.a.f("LensMaskViewModel", Log.getStackTraceString(th2));
        z();
        if (th2 instanceof CameraException) {
            switch (((CameraException) th2).getErrorCode()) {
                case -64305:
                case -64303:
                    this.f59119p.setValue(new p20.a<>(B(R.string.cloud_terrace_motor_busy_hint_v2)));
                    break;
                case -64304:
                    this.f59119p.setValue(new p20.a<>(B(R.string.video_live_ptz_ready_boundary)));
                    break;
            }
            return;
        }
        if (str != null) {
            this.f59119p.setValue(new p20.a<>(str));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G(Throwable th2) {
        if (this.f59112d) {
            qb0.a.f("LensMaskViewModel", Log.getStackTraceString(th2));
        } else {
            this.f59112d = true;
            F(th2, null);
        }
    }

    private void H() {
        this.f59112d = true;
        z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t I(Boolean bool, CameraComponent cameraComponent) throws Exception {
        return cameraComponent.getComponent(ComponentType.LEN_MASK) == 2 ? this.f59114f.N(bool) : this.f59114f.T(bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J(Boolean bool) throws Exception {
        if (org.apache.commons.lang.b.d(bool)) {
            this.f59115g.h1().postValue(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K(Runnable runnable, Boolean bool) throws Exception {
        D(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L(Boolean bool) throws Exception {
        H();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M(Boolean bool) {
        this.f59109a.postValue(bool);
        if (this.f59112d) {
            return;
        }
        this.f59112d = true;
        z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N(Boolean bool) {
        if (bool == null || !bool.booleanValue()) {
            z();
        } else {
            S();
        }
    }

    private void O(String str) {
        if (str == null) {
            return;
        }
        TPCameraDeviceContext tPCameraDeviceContextY0 = TPIoTClientManager.Y0(str);
        if (tPCameraDeviceContextY0 != null) {
            LensMaskRepository lensMaskRepository = this.f59114f;
            if (lensMaskRepository != null) {
                this.f59116i.removeSource(lensMaskRepository.c0());
                this.f59117k.removeSource(this.f59114f.b0());
            }
            LensMaskRepository lensMaskRepository2 = (LensMaskRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(tPCameraDeviceContextY0, LensMaskRepository.class);
            this.f59114f = lensMaskRepository2;
            MediatorLiveData<Boolean> mediatorLiveData = this.f59116i;
            MutableLiveData<Boolean> mutableLiveDataC0 = lensMaskRepository2.c0();
            MediatorLiveData<Boolean> mediatorLiveData2 = this.f59116i;
            Objects.requireNonNull(mediatorLiveData2);
            mediatorLiveData.addSource(mutableLiveDataC0, new x0(mediatorLiveData2));
            MediatorLiveData<Boolean> mediatorLiveData3 = this.f59117k;
            MutableLiveData<Boolean> mutableLiveDataB0 = this.f59114f.b0();
            MediatorLiveData<Boolean> mediatorLiveData4 = this.f59117k;
            Objects.requireNonNull(mediatorLiveData4);
            mediatorLiveData3.addSource(mutableLiveDataB0, new x0(mediatorLiveData4));
            this.f59118o = (CommonCameraRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(tPCameraDeviceContextY0, CommonCameraRepository.class);
            this.f59115g = (NightVisionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(tPCameraDeviceContextY0, NightVisionRepository.class);
        }
        if (!g80.d.g(str) || this.f59114f == null) {
            return;
        }
        S();
        this.f59112d = false;
        ze0.q<Boolean> qVarD0 = this.f59114f.d0(true);
        Objects.requireNonNull(qVarD0);
        this.f59113e.c(qVarD0.o0(bf0.a.a()).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.y0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f59702a.L((Boolean) obj);
            }
        }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.z0
            @Override // df0.g
            public final void accept(Object obj) {
                this.f59711a.G((Throwable) obj);
            }
        }));
    }

    private void S() {
        this.f59110b.postValue(Boolean.TRUE);
    }

    private void z() {
        this.f59110b.postValue(Boolean.FALSE);
    }

    public LensMaskRepository A() {
        return this.f59114f;
    }

    public void P(String str) {
        O(str);
    }

    public void Q(LifecycleOwner lifecycleOwner) {
        this.f59116i.observe(lifecycleOwner, new Observer() { // from class: com.tplink.iot.viewmodel.ipcamera.play.a1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f59472a.M((Boolean) obj);
            }
        });
        this.f59117k.observe(lifecycleOwner, new Observer() { // from class: com.tplink.iot.viewmodel.ipcamera.play.b1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f59482a.N((Boolean) obj);
            }
        });
        lifecycleOwner.getLifecycle().addObserver(this);
    }

    public void R(MultiLiveVideoViewModel multiLiveVideoViewModel) {
        multiLiveVideoViewModel.b0(this.f59111c);
        multiLiveVideoViewModel.e1(this.f59111c);
    }

    @Override // androidx.lifecycle.ViewModel
    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    protected void onCleared() {
        super.onCleared();
        this.f59113e.e();
    }

    public void w() {
        y(null, null);
    }

    public void y(final Boolean bool, final Runnable runnable) {
        this.f59111c.setValue(Boolean.TRUE);
        this.f59113e.c(this.f59118o.V1().P(new df0.l() { // from class: com.tplink.iot.viewmodel.ipcamera.play.c1
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f59492a.I(bool, (CameraComponent) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.d1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f59501a.J((Boolean) obj);
            }
        }).o0(bf0.a.a()).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.e1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f59509a.K(runnable, (Boolean) obj);
            }
        }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.f1
            @Override // df0.g
            public final void accept(Object obj) {
                this.f59516a.C((Throwable) obj);
            }
        }));
        if (g80.i.i(this.f59109a)) {
            uo.f.m(this.f59114f.getCameraDeviceContext().getDeviceIdMD5());
        }
    }
}
