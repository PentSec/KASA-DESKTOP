package com.tplink.iot.viewmodel.iotbulb;

import android.annotation.SuppressLint;
import android.app.Application;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.arch.core.util.Function;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import com.tplink.iot.cloud.bean.thing.common.NextEvent;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.cloud.bean.thing.common.ThingUsage;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotapi.repository.CloudConnectRepository;
import com.tplink.libtapoiotapi.repository.parent.BulbRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.bulb.IoTBulbDevice;
import com.tplink.libtapoiotnetwork.bean.colorbulb.AutoLightBean;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.bulb.result.BulbNextEvent;
import com.tplink.libtpnetwork.IoTNetwork.bean.colorbulb.EditPresetRule;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.CloudConnectStateResult;
import java.util.List;
import java.util.concurrent.TimeUnit;
import ze0.q;
import zy.n;

/* JADX INFO: loaded from: classes5.dex */
public class BulbDetailViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BulbRepository f58543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CloudConnectRepository f58544b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MediatorLiveData<BaseALIoTDevice> f58545c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MediatorLiveData<IoTBulbDevice> f58546d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private MediatorLiveData<ThingUsage> f58547e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private MutableLiveData<n<CloudConnectStateResult>> f58548f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private MutableLiveData<Boolean> f58549g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f58550i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f58551k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f58552o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f58553p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private io.reactivex.disposables.b f58554q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private io.reactivex.disposables.b f58555r;

    class a implements df0.g<CloudConnectStateResult> {
        a() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(CloudConnectStateResult cloudConnectStateResult) throws Exception {
            BulbDetailViewModel.this.f58548f.postValue(new n(0, cloudConnectStateResult));
        }
    }

    class b implements Observer<List<BaseALIoTDevice>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ThingContext f58557a;

        b(ThingContext thingContext) {
            this.f58557a = thingContext;
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<BaseALIoTDevice> list) {
            BulbDetailViewModel.this.f58545c.postValue(BulbDetailViewModel.this.B(this.f58557a.getDeviceIdMD5(), list));
        }
    }

    class c implements Observer<IoTBulbDevice> {
        c() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable IoTBulbDevice ioTBulbDevice) {
            BulbDetailViewModel.this.f58546d.postValue(ioTBulbDevice);
        }
    }

    class d implements Observer<ThingUsage> {
        d() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable ThingUsage thingUsage) {
            BulbDetailViewModel.this.f58547e.postValue(thingUsage);
        }
    }

    class e implements Function<NextEvent, BulbNextEvent> {
        e() {
        }

        @Override // androidx.arch.core.util.Function
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public BulbNextEvent apply(NextEvent nextEvent) {
            return new BulbNextEvent(nextEvent);
        }
    }

    class f implements df0.g<Long> {
        f() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Long l11) throws Exception {
            BulbDetailViewModel.this.P();
            BulbDetailViewModel.this.L();
        }
    }

    class g implements df0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f58563a;

        g(boolean z11) {
            this.f58563a = z11;
        }

        @Override // df0.a
        public void run() throws Exception {
            BulbDetailViewModel.this.f58549g.postValue(Boolean.valueOf(this.f58563a));
        }
    }

    class h implements df0.g<Long> {
        h() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Long l11) throws Exception {
            if (BulbDetailViewModel.this.f58543a.isHttpTMPAvailable()) {
                BulbDetailViewModel.this.L();
            } else if (BulbDetailViewModel.this.f58554q != null) {
                BulbDetailViewModel.this.f58554q.dispose();
            }
        }
    }

    class i implements df0.g<Long> {
        i() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Long l11) throws Exception {
            BulbDetailViewModel.this.P();
        }
    }

    class j implements df0.g<Throwable> {
        j() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            BulbDetailViewModel.this.f58548f.postValue(new n(1, null));
        }
    }

    public BulbDetailViewModel(@NonNull Application application, ThingContext thingContext) {
        super(application);
        this.f58545c = new MediatorLiveData<>();
        this.f58546d = new MediatorLiveData<>();
        this.f58547e = new MediatorLiveData<>();
        this.f58548f = new MutableLiveData<>();
        this.f58549g = new MutableLiveData<>();
        this.f58550i = false;
        this.f58553p = thingContext.getDeviceIdMD5();
        this.f58543a = (BulbRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(thingContext, BulbRepository.class);
        this.f58544b = (CloudConnectRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(thingContext, CloudConnectRepository.class);
        this.f58545c.addSource(((TPIoTClientManager) s7.b.a(thingContext.getAccountContext(), TPIoTClientManager.class)).Q0(), new b(thingContext));
        this.f58546d.addSource(this.f58543a.a2(), new c());
        this.f58547e.addSource(this.f58543a.getDeviceUsageLiveData(), new d());
        this.f58550i = so.a.k(thingContext.getDeviceIdMD5());
        this.f58551k = so.a.j(thingContext.getDeviceIdMD5());
        if (thingContext.getIoTDevice() == null || thingContext.getIoTDevice().getLocalIoTDevice() == null) {
            return;
        }
        this.f58552o = thingContext.getIoTDevice().getLocalIoTDevice().getRegion();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public BaseALIoTDevice B(String str, List<BaseALIoTDevice> list) {
        if (list != null && !list.isEmpty()) {
            for (BaseALIoTDevice baseALIoTDevice : list) {
                if (baseALIoTDevice.getDeviceIdMD5().equals(str)) {
                    return baseALIoTDevice;
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U(long j11) throws Exception {
        uo.j.c(this.f58553p, System.currentTimeMillis() - j11, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V(long j11, Throwable th2) throws Exception {
        uo.j.c(this.f58553p, System.currentTimeMillis() - j11, false);
    }

    public void A(EditPresetRule editPresetRule) {
        this.f58543a.S1(editPresetRule).C();
    }

    public LiveData<BaseALIoTDevice> C() {
        return this.f58545c;
    }

    public void D() {
        if (this.f58543a.isHttpTMPAvailable()) {
            this.f58543a.V1().L0();
        }
    }

    public LiveData<List<Integer>> E() {
        return this.f58543a.X1();
    }

    public LiveData<IoTBulbDevice> F() {
        return this.f58546d;
    }

    public LiveData<p20.a<Boolean>> G() {
        return this.f58544b.a0();
    }

    public LiveData<n<CloudConnectStateResult>> H() {
        return this.f58548f;
    }

    public void I() {
        this.f58544b.W().G(new a()).E(new j()).L0();
    }

    public LiveData<List<LightStateBean>> J() {
        return this.f58543a.Z1();
    }

    public String K() {
        return this.f58552o;
    }

    @SuppressLint({"CheckResult"})
    public void L() {
        this.f58543a.getDeviceRunningInfoMultiplexing().R0(jf0.a.c()).L0();
    }

    public void M() {
        this.f58543a.getDeviceUsage().R0(jf0.a.c()).L0();
    }

    public LiveData<ThingUsage> N() {
        return this.f58547e;
    }

    public LiveData<ThingFirmware> O() {
        return this.f58543a.getFirmwareLatestInfoData();
    }

    public void P() {
        this.f58543a.getNextEvent().R0(jf0.a.c()).L0();
    }

    public LiveData<BulbNextEvent> Q() {
        return Transformations.map(this.f58543a.getNextEventLiveData(), new e());
    }

    public void R() {
        this.f58543a.Y1().L0();
    }

    public boolean S() {
        return this.f58551k;
    }

    public boolean T() {
        return this.f58550i;
    }

    @SuppressLint({"CheckResult"})
    public void W() {
        q.g0(1L, 3L, 0L, 2L, TimeUnit.SECONDS, jf0.a.c()).M0(new f());
    }

    public void X(AutoLightBean autoLightBean) {
        this.f58543a.w2(autoLightBean).C();
    }

    public void Y(int i11) {
        this.f58543a.x2(i11).C();
    }

    public void Z(boolean z11) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        this.f58543a.A2(z11).l(new df0.a() { // from class: ny.a
            @Override // df0.a
            public final void run() throws Exception {
                this.f83698a.U(jCurrentTimeMillis);
            }
        }).m(new df0.g() { // from class: ny.b
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f83700a.V(jCurrentTimeMillis, (Throwable) obj);
            }
        }).C();
    }

    public void a0(LightStateBean lightStateBean) {
        this.f58543a.C2(lightStateBean).C();
    }

    public void b0() {
        d0();
        this.f58555r = q.g0(1L, 2L, 0L, 3L, TimeUnit.SECONDS, jf0.a.c()).M0(new i());
    }

    public void c0() {
        io.reactivex.disposables.b bVar = this.f58554q;
        if (bVar != null) {
            bVar.dispose();
        }
        if (this.f58543a.isHttpTMPAvailable()) {
            this.f58554q = q.c0(0L, 20L, TimeUnit.SECONDS).M0(new h());
        } else {
            L();
        }
    }

    public void d0() {
        io.reactivex.disposables.b bVar = this.f58555r;
        if (bVar != null) {
            bVar.dispose();
        }
    }

    public void e0() {
        io.reactivex.disposables.b bVar = this.f58554q;
        if (bVar != null) {
            bVar.dispose();
        }
    }

    public void z(boolean z11) {
        this.f58543a.updateDeviceCommonDeviceSubscribe(z11).l(new g(z11)).C();
    }
}
