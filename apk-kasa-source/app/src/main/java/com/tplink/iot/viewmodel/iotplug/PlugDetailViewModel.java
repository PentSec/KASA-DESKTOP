package com.tplink.iot.viewmodel.iotplug;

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
import com.tplink.iot.Utils.n0;
import com.tplink.iot.cloud.bean.thing.common.NextEvent;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.cloud.bean.thing.common.ThingUsage;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libcloud.utils.SingleLiveEvent;
import com.tplink.libtapoiotapi.repository.CloudConnectRepository;
import com.tplink.libtapoiotapi.repository.parent.PlugRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.bean.plug.IoTPlugDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.CloudConnectStateResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.iotcomponent.AutoOffConfig;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.CurrentPowerResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.EnergyUsageResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.PlugNextEvent;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class PlugDetailViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private PlugRepository f58791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CloudConnectRepository f58792b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MediatorLiveData<BaseALIoTDevice> f58793c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private SingleLiveEvent<Boolean> f58794d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SingleLiveEvent<Boolean> f58795e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private MutableLiveData<Boolean> f58796f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private MutableLiveData<zy.n<CloudConnectStateResult>> f58797g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private io.reactivex.disposables.b f58798i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private io.reactivex.disposables.b f58799k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private io.reactivex.disposables.b f58800o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f58801p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f58802q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f58803r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f58804s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f58805v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private String f58806w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private String f58807x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private MediatorLiveData<String> f58808y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private MutableLiveData<p20.a<Boolean>> f58809z;

    class a implements df0.g<Throwable> {
        a() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            PlugDetailViewModel.this.f58797g.postValue(new zy.n(1, null));
        }
    }

    class b implements df0.g<CloudConnectStateResult> {
        b() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(CloudConnectStateResult cloudConnectStateResult) throws Exception {
            PlugDetailViewModel.this.f58797g.postValue(new zy.n(0, cloudConnectStateResult));
        }
    }

    class c implements Observer<ThingFirmware> {
        c() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable ThingFirmware thingFirmware) {
            PlugDetailViewModel.this.f58794d.postValue(Boolean.valueOf(thingFirmware != null && thingFirmware.isNeedToUpgrade()));
        }
    }

    class d implements Observer<List<BaseALIoTDevice>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ThingContext f58813a;

        d(ThingContext thingContext) {
            this.f58813a = thingContext;
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<BaseALIoTDevice> list) {
            PlugDetailViewModel.this.f58793c.postValue(PlugDetailViewModel.this.D(this.f58813a.getDeviceIdMD5(), list));
        }
    }

    class e implements Function<NextEvent, PlugNextEvent> {
        e() {
        }

        @Override // androidx.arch.core.util.Function
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PlugNextEvent apply(NextEvent nextEvent) {
            return new PlugNextEvent(nextEvent);
        }
    }

    class f implements df0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f58816a;

        f(long j11) {
            this.f58816a = j11;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // df0.a
        public void run() throws Exception {
            PlugDetailViewModel.this.f58795e.postValue(PlugDetailViewModel.this.f58795e.getValue() != 0 ? Boolean.valueOf(!((Boolean) PlugDetailViewModel.this.f58795e.getValue()).booleanValue()) : null);
            uo.j.c(PlugDetailViewModel.this.f58807x, System.currentTimeMillis() - this.f58816a, true);
        }
    }

    class g implements df0.g<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f58818a;

        g(long j11) {
            this.f58818a = j11;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            if (n0.d(th2)) {
                n0.f();
            }
            uo.j.c(PlugDetailViewModel.this.f58807x, System.currentTimeMillis() - this.f58818a, false);
        }
    }

    class h implements df0.g<Long> {
        h() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Long l11) throws Exception {
            if (PlugDetailViewModel.this.f58791a.isHttpTMPAvailable()) {
                PlugDetailViewModel.this.S();
            } else if (PlugDetailViewModel.this.f58798i != null) {
                PlugDetailViewModel.this.f58798i.dispose();
            }
        }
    }

    class i implements df0.g<Long> {
        i() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Long l11) throws Exception {
            PlugDetailViewModel.this.Y();
        }
    }

    class j implements df0.g<Long> {
        j() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Long l11) throws Exception {
            PlugDetailViewModel.this.Y();
            PlugDetailViewModel.this.S();
        }
    }

    class k implements df0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f58823a;

        k(boolean z11) {
            this.f58823a = z11;
        }

        @Override // df0.a
        public void run() throws Exception {
            PlugDetailViewModel.this.f58796f.postValue(Boolean.valueOf(this.f58823a));
        }
    }

    public PlugDetailViewModel(@NonNull Application application, ThingContext thingContext) {
        super(application);
        this.f58793c = new MediatorLiveData<>();
        this.f58794d = new SingleLiveEvent<>();
        this.f58795e = new SingleLiveEvent<>();
        this.f58796f = new MutableLiveData<>();
        this.f58797g = new MutableLiveData<>();
        this.f58801p = false;
        this.f58802q = false;
        this.f58803r = false;
        this.f58804s = false;
        this.f58805v = false;
        this.f58808y = new MediatorLiveData<>();
        this.f58809z = new MutableLiveData<>(null);
        this.f58807x = thingContext.getDeviceIdMD5();
        this.f58791a = (PlugRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(thingContext, PlugRepository.class);
        this.f58792b = (CloudConnectRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(thingContext, CloudConnectRepository.class);
        TPIoTClientManager tPIoTClientManager = (TPIoTClientManager) s7.b.a(thingContext.getAccountContext(), TPIoTClientManager.class);
        this.f58794d.addSource(this.f58791a.getFirmwareLatestInfoData(), new c());
        this.f58793c.addSource(tPIoTClientManager.Q0(), new d(thingContext));
        if (thingContext.getIoTDevice() == null || thingContext.getIoTDevice().getLocalIoTDevice() == null) {
            return;
        }
        LocalIoTBaseDevice localIoTDevice = thingContext.getIoTDevice().getLocalIoTDevice();
        this.f58801p = localIoTDevice.getComponentVersion(EnumIoTComponent.DEVICE) >= 2;
        EnumIoTComponent enumIoTComponent = EnumIoTComponent.ENERGY_MONITORING;
        this.f58802q = localIoTDevice.isSupportComponent(enumIoTComponent);
        this.f58803r = localIoTDevice.getComponentVersion(enumIoTComponent) >= 2;
        EnumIoTComponent enumIoTComponent2 = EnumIoTComponent.AUTO_OFF;
        this.f58804s = localIoTDevice.isSupportComponent(enumIoTComponent2);
        this.f58805v = localIoTDevice.getComponentVersion(enumIoTComponent2) >= 2;
        this.f58806w = localIoTDevice.getRegion();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public BaseALIoTDevice D(String str, List<BaseALIoTDevice> list) {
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
    public /* synthetic */ void f0(Throwable th2) throws Exception {
        this.f58809z.postValue(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g0() throws Exception {
        this.f58809z.postValue(new p20.a<>(Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h0(Long l11) throws Exception {
        this.f58791a.v2().E(new df0.g() { // from class: com.tplink.iot.viewmodel.iotplug.h
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f58878a.f0((Throwable) obj);
            }
        }).B(new df0.a() { // from class: com.tplink.iot.viewmodel.iotplug.i
            @Override // df0.a
            public final void run() throws Exception {
                this.f58879a.g0();
            }
        }).L0();
    }

    public void B() {
        this.f58791a.j2().C();
    }

    public void C(boolean z11) {
        this.f58791a.updateDeviceCommonDeviceSubscribe(z11).l(new k(z11)).C();
    }

    public LiveData<BaseALIoTDevice> E() {
        return this.f58793c;
    }

    public ze0.q<AutoOffConfig> F() {
        return this.f58791a.r2();
    }

    public Integer G() {
        return this.f58791a.s2();
    }

    public LiveData<String> H() {
        return Transformations.distinctUntilChanged(Transformations.map(this.f58793c, new com.tplink.iot.devices.powerstrip.viewmodel.b()));
    }

    public LiveData<zy.n<CloudConnectStateResult>> I() {
        return this.f58797g;
    }

    public void J() {
        this.f58792b.W().G(new b()).E(new a()).L0();
    }

    public LiveData<p20.a<Boolean>> K() {
        return this.f58792b.a0();
    }

    public String L() {
        return this.f58791a.u2();
    }

    public LiveData<String> M() {
        return this.f58808y;
    }

    public LiveData<CurrentPowerResult> N() {
        return this.f58791a.w2();
    }

    public LiveData<p20.a<Boolean>> O() {
        return this.f58809z;
    }

    public LiveData<IoTPlugDevice> P() {
        return this.f58791a.x2();
    }

    public String Q() {
        return (this.f58791a.getIoTDeviceContext() == null || this.f58791a.getIoTDeviceContext().getIoTDevice() == null) ? "" : this.f58791a.getIoTDeviceContext().getIoTDevice().getDeviceName();
    }

    public String R() {
        return this.f58806w;
    }

    public void S() {
        this.f58791a.getDeviceRunningInfo().L0();
    }

    public void T() {
        this.f58791a.getDeviceUsage().R0(jf0.a.c()).L0();
    }

    public LiveData<ThingUsage> U() {
        return this.f58791a.getDeviceUsageLiveData();
    }

    public void V() {
        this.f58791a.E2(this.f58803r).R0(jf0.a.c()).L0();
    }

    public LiveData<EnergyUsageResult> W() {
        return this.f58791a.F2();
    }

    public void X() {
        this.f58791a.getFirmwareLatestInfo().L0();
    }

    public void Y() {
        this.f58791a.getNextEvent().L0();
    }

    public LiveData<PlugNextEvent> Z() {
        return Transformations.map(this.f58791a.getNextEventLiveData(), new e());
    }

    public LiveData<Boolean> a0() {
        return this.f58794d;
    }

    public boolean b0() {
        return this.f58801p;
    }

    public boolean c0() {
        return this.f58804s;
    }

    public boolean d0() {
        return this.f58802q;
    }

    public boolean e0() {
        return this.f58803r;
    }

    @SuppressLint({"CheckResult"})
    public void i0() {
        ze0.q.g0(1L, 3L, 0L, 2L, TimeUnit.SECONDS, jf0.a.c()).M0(new j());
    }

    public void j0() {
        String str = this.f58807x;
        EnumIoTComponent enumIoTComponent = EnumIoTComponent.AUTO_OFF;
        this.f58804s = so.a.h(str, enumIoTComponent);
        String str2 = this.f58807x;
        EnumIoTComponent enumIoTComponent2 = EnumIoTComponent.ENERGY_MONITORING;
        this.f58802q = so.a.h(str2, enumIoTComponent2);
        this.f58803r = so.a.a(this.f58807x, enumIoTComponent2) >= 2;
        this.f58805v = so.a.a(this.f58807x, enumIoTComponent) >= 2;
    }

    @SuppressLint({"CheckResult"})
    public void k0(boolean z11) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        qb0.a.q("AutoOff", "setDeviceOnStatus SystemTime: " + jCurrentTimeMillis);
        this.f58791a.H3(z11).u(bf0.a.a()).E(new f(jCurrentTimeMillis), new g(jCurrentTimeMillis));
    }

    public void l0() {
        if (this.f58802q) {
            o0();
            this.f58800o = ze0.q.c0(0L, 5L, TimeUnit.SECONDS).M0(new df0.g() { // from class: com.tplink.iot.viewmodel.iotplug.g
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f58877a.h0((Long) obj);
                }
            });
        }
    }

    public void m0() {
        p0();
        this.f58799k = ze0.q.g0(1L, 2L, 0L, 3L, TimeUnit.SECONDS, jf0.a.c()).M0(new i());
    }

    public void n0() {
        io.reactivex.disposables.b bVar = this.f58798i;
        if (bVar != null) {
            bVar.dispose();
        }
        if (this.f58791a.isHttpTMPAvailable()) {
            this.f58798i = ze0.q.c0(0L, 20L, TimeUnit.SECONDS).M0(new h());
        } else {
            S();
        }
    }

    public void o0() {
        io.reactivex.disposables.b bVar = this.f58800o;
        if (bVar != null) {
            bVar.dispose();
        }
    }

    public void p0() {
        io.reactivex.disposables.b bVar = this.f58799k;
        if (bVar != null) {
            bVar.dispose();
        }
    }

    public void q0() {
        io.reactivex.disposables.b bVar = this.f58798i;
        if (bVar != null) {
            bVar.dispose();
        }
    }
}
