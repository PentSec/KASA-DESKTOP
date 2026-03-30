package com.tplink.iot.viewmodel.iotplug;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import com.tplink.libcloud.utils.SingleLiveEvent;
import com.tplink.libtapoiotapi.repository.base.ThingBaseRepository;
import com.tplink.libtapoiotapi.repository.child.AbstractSubThingRepository;
import com.tplink.libtapoiotapi.repository.parent.AbstractThingRepository;
import com.tplink.libtapoiotapi.repository.parent.PlugRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.AutoUpdateBean;

/* JADX INFO: loaded from: classes5.dex */
public class AutoUpdateViewMode extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AbstractThingRepository f58772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AbstractSubThingRepository f58773b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MediatorLiveData<AutoUpdateBean> f58774c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private SingleLiveEvent<Integer> f58775d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f58776e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private io.reactivex.disposables.a f58777f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public AutoUpdateBean f58778g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final ThingContext f58779i;

    public AutoUpdateViewMode(@NonNull Application application, ThingContext thingContext) {
        super(application);
        this.f58774c = new MediatorLiveData<>();
        this.f58775d = new SingleLiveEvent<>();
        this.f58776e = new SingleLiveEvent<>();
        this.f58777f = new io.reactivex.disposables.a();
        ThingBaseRepository thingBaseRepositoryH = c30.b.h(thingContext);
        if (thingBaseRepositoryH instanceof AbstractThingRepository) {
            this.f58772a = (AbstractThingRepository) thingBaseRepositoryH;
        } else if (thingBaseRepositoryH instanceof AbstractSubThingRepository) {
            this.f58773b = (AbstractSubThingRepository) thingBaseRepositoryH;
        } else {
            this.f58772a = (AbstractThingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(thingContext, PlugRepository.class);
        }
        this.f58779i = thingContext;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B(io.reactivex.disposables.b bVar) throws Exception {
        this.f58776e.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C() throws Exception {
        this.f58776e.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D(io.reactivex.disposables.b bVar) throws Exception {
        this.f58776e.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E() throws Exception {
        this.f58776e.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F() throws Exception {
        this.f58775d.postValue(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G(Throwable th2) throws Exception {
        this.f58775d.postValue(-1);
    }

    public boolean A() {
        return this.f58779i.getIoTDevice() != null && this.f58779i.getIoTDevice().isTapoRemodelKasaHub();
    }

    public void H(boolean z11, int i11) {
        ze0.a thingAutoUpdateInfo;
        AutoUpdateBean autoUpdateBean = new AutoUpdateBean(z11, i11, 120);
        AbstractThingRepository abstractThingRepository = this.f58772a;
        if (abstractThingRepository != null) {
            thingAutoUpdateInfo = abstractThingRepository.setThingAutoUpdateInfo(autoUpdateBean);
        } else {
            AbstractSubThingRepository abstractSubThingRepository = this.f58773b;
            thingAutoUpdateInfo = abstractSubThingRepository != null ? abstractSubThingRepository.setThingAutoUpdateInfo(autoUpdateBean) : ze0.a.e();
        }
        this.f58777f.c(thingAutoUpdateInfo.u(bf0.a.a()).o(new df0.g() { // from class: com.tplink.iot.viewmodel.iotplug.a
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f58865a.D((io.reactivex.disposables.b) obj);
            }
        }).k(new df0.a() { // from class: com.tplink.iot.viewmodel.iotplug.b
            @Override // df0.a
            public final void run() throws Exception {
                this.f58866a.E();
            }
        }).E(new df0.a() { // from class: com.tplink.iot.viewmodel.iotplug.c
            @Override // df0.a
            public final void run() throws Exception {
                this.f58867a.F();
            }
        }, new df0.g() { // from class: com.tplink.iot.viewmodel.iotplug.d
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f58868a.G((Throwable) obj);
            }
        }));
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.f58777f.dispose();
    }

    public void u() {
        ze0.q<AutoUpdateBean> thingAutoUpdateInfo;
        AbstractThingRepository abstractThingRepository = this.f58772a;
        if (abstractThingRepository != null) {
            thingAutoUpdateInfo = abstractThingRepository.getThingAutoUpdateInfo();
        } else {
            AbstractSubThingRepository abstractSubThingRepository = this.f58773b;
            thingAutoUpdateInfo = abstractSubThingRepository != null ? abstractSubThingRepository.getThingAutoUpdateInfo() : ze0.q.K();
        }
        this.f58777f.c(thingAutoUpdateInfo.H(new df0.g() { // from class: com.tplink.iot.viewmodel.iotplug.e
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f58869a.B((io.reactivex.disposables.b) obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.iotplug.f
            @Override // df0.a
            public final void run() throws Exception {
                this.f58870a.C();
            }
        }).L0());
    }

    public LiveData<AutoUpdateBean> v() {
        AbstractThingRepository abstractThingRepository = this.f58772a;
        if (abstractThingRepository != null) {
            return abstractThingRepository.getAutoUpdateInfoLiveData();
        }
        AbstractSubThingRepository abstractSubThingRepository = this.f58773b;
        return abstractSubThingRepository != null ? abstractSubThingRepository.getAutoUpdateInfoLiveData() : this.f58774c;
    }

    public SingleLiveEvent<Boolean> w() {
        return this.f58776e;
    }

    public SingleLiveEvent<Integer> y() {
        return this.f58775d;
    }

    public boolean z() {
        return this.f58779i.getIoTDevice() != null && this.f58779i.getIoTDevice().isHub();
    }
}
