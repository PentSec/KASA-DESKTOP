package com.tplink.iot.viewmodel.cloudconnect;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libiotcloud.bean.ThingDevice;
import com.tplink.libiotcloud.repository.ThingCloudRepository;
import com.tplink.libtapoiotapi.repository.CloudConnectRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.CloudConnectStateResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.CloudConnectStatus;
import java.util.List;
import zy.n;

/* JADX INFO: loaded from: classes5.dex */
public class CloudConnectViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final BaseALIoTDevice f57968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CloudConnectRepository f57969b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ThingCloudRepository f57970c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final TPIoTClientManager f57971d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private MutableLiveData<n<CloudConnectStateResult>> f57972e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private MutableLiveData<CloudConnectStatus> f57973f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private MutableLiveData<CloudConnectStatus> f57974g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private MutableLiveData<n<List<ThingDevice>>> f57975i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private io.reactivex.disposables.b f57976k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private io.reactivex.disposables.b f57977o;

    class a implements df0.g<Throwable> {
        a() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            CloudConnectViewModel.this.f57973f.postValue(new CloudConnectStatus(1, null));
        }
    }

    class b implements df0.g<CloudConnectStatus> {
        b() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(CloudConnectStatus cloudConnectStatus) throws Exception {
            CloudConnectViewModel.this.f57973f.postValue(cloudConnectStatus);
        }
    }

    class c implements df0.g<Throwable> {
        c() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            CloudConnectViewModel.this.f57972e.postValue(new n(1, null));
        }
    }

    class d implements df0.g<CloudConnectStateResult> {
        d() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(CloudConnectStateResult cloudConnectStateResult) throws Exception {
            CloudConnectViewModel.this.f57972e.postValue(new n(0, cloudConnectStateResult));
        }
    }

    class e implements df0.g<Throwable> {
        e() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            CloudConnectViewModel.this.f57974g.postValue(new CloudConnectStatus(1, null));
        }
    }

    class f implements df0.g<CloudConnectStatus> {
        f() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(CloudConnectStatus cloudConnectStatus) throws Exception {
            CloudConnectViewModel.this.f57974g.postValue(cloudConnectStatus);
        }
    }

    public CloudConnectViewModel(@NonNull Application application, ThingContext thingContext) {
        super(application);
        this.f57972e = new MutableLiveData<>();
        this.f57973f = new MutableLiveData<>();
        this.f57974g = new MutableLiveData<>();
        this.f57975i = new MutableLiveData<>();
        this.f57968a = thingContext.getIoTDevice();
        this.f57969b = (CloudConnectRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(thingContext, CloudConnectRepository.class);
        this.f57970c = (ThingCloudRepository) s7.b.a(u10.a.g(), ThingCloudRepository.class);
        this.f57971d = (TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B(List list) throws Exception {
        this.f57975i.postValue(new n<>(0, list));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C(Throwable th2) throws Exception {
        this.f57975i.postValue(new n<>(1, null));
    }

    public MutableLiveData<n<List<ThingDevice>>> A() {
        return this.f57975i;
    }

    public void D() {
        this.f57969b.h0();
    }

    public void E() {
        this.f57970c.U().R0(jf0.a.c()).G(new df0.g() { // from class: com.tplink.iot.viewmodel.cloudconnect.i
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f57992a.B((List) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.iot.viewmodel.cloudconnect.j
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f57993a.C((Throwable) obj);
            }
        }).L0();
    }

    public void F() {
        this.f57976k = this.f57969b.i0().G(new b()).E(new a()).L0();
    }

    public void G() {
        io.reactivex.disposables.b bVar = this.f57977o;
        if (bVar != null) {
            bVar.dispose();
            this.f57977o = null;
        }
        this.f57969b.j0();
    }

    public void H() {
        io.reactivex.disposables.b bVar = this.f57976k;
        if (bVar != null) {
            bVar.dispose();
            this.f57976k = null;
        }
        this.f57969b.j0();
    }

    @Nullable
    public BaseALIoTDevice getBaseALIoTDevice() {
        return this.f57968a;
    }

    public MutableLiveData<List<BaseALIoTDevice>> t() {
        return this.f57971d.Q0();
    }

    public LiveData<n<CloudConnectStateResult>> u() {
        return this.f57972e;
    }

    public void v() {
        this.f57969b.W().G(new d()).E(new c()).L0();
    }

    public void w() {
        this.f57977o = this.f57969b.Y().G(new f()).E(new e()).L0();
    }

    public LiveData<CloudConnectStatus> y() {
        return this.f57974g;
    }

    public LiveData<CloudConnectStatus> z() {
        return this.f57973f;
    }
}
