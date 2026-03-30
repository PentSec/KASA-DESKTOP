package com.tplink.libtapocameraapi.repo;

import android.annotation.SuppressLint;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.BatCamAlarmConfig;
import com.tplink.libtapocameranetwork.model.BatCamAlarmPlan;
import com.tplink.libtapocameranetwork.model.BatteryCamAlarmMultiInfo;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.CommonStatus;
import com.tplink.libtapocameranetwork.model.HubAlarmSoundConfig;
import com.tplink.libtapocameranetwork.model.HubSirenPlayStatus;
import com.tplink.libtapocameranetwork.model.OptionSwitch;
import com.tplink.libtapocameranetwork.model.Response;
import com.tplink.libtapocameranetwork.model.SirenStatusParams;
import com.tplink.libtapocameranetwork.model.SirenStatusResult;
import com.tplink.libtapocameranetwork.model.TriggerHubAlarmSetting;
import com.tplinkra.iot.devices.siren.AbstractSiren;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public class BatteryCamAlarmSettingRepository extends BaseAlarmSettingRepository {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private BatCamAlarmConfig f65905f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Boolean f65906g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final MutableLiveData<Boolean> f65907h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final MutableLiveData<List> f65908i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final MutableLiveData<List> f65909j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final MutableLiveData<List> f65910k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final MutableLiveData<Integer> f65911l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final MutableLiveData<String> f65912m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final MutableLiveData<String> f65913n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final MutableLiveData<Integer> f65914o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final MutableLiveData<Boolean> f65915p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final MutableLiveData<Boolean> f65916q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final MutableLiveData<SirenStatusResult> f65917r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final CommonStatus f65918s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final ArrayList<String> f65919t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final HubAlarmSoundConfig f65920u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final HubSirenPlayStatus f65921v;

    class a implements df0.l<Boolean, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ HubAlarmSoundConfig f65922a;

        a(HubAlarmSoundConfig hubAlarmSoundConfig) {
            this.f65922a = hubAlarmSoundConfig;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean apply(Boolean bool) throws Exception {
            if (bool.booleanValue()) {
                BatteryCamAlarmSettingRepository.this.f65920u.setSirenType(this.f65922a.getSirenType());
                BatteryCamAlarmSettingRepository.this.f65920u.setSirenVolume(this.f65922a.getSirenVolume());
            }
            return bool;
        }
    }

    class b implements df0.l<HubSirenPlayStatus, Boolean> {
        b() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean apply(HubSirenPlayStatus hubSirenPlayStatus) throws Exception {
            BatteryCamAlarmSettingRepository.this.f65921v.setStatus(hubSirenPlayStatus.getStatus());
            BatteryCamAlarmSettingRepository.this.f65921v.setTimeLeft(hubSirenPlayStatus.getTimeLeft());
            return Boolean.TRUE;
        }
    }

    class c implements df0.l<TriggerHubAlarmSetting, Boolean> {
        c() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean apply(TriggerHubAlarmSetting triggerHubAlarmSetting) throws Exception {
            if (triggerHubAlarmSetting.getHubAlarmSoundConfig() != null) {
                BatteryCamAlarmSettingRepository.this.f65920u.setSirenType(triggerHubAlarmSetting.getHubAlarmSoundConfig().getSirenType());
                BatteryCamAlarmSettingRepository.this.f65920u.setSirenVolume(triggerHubAlarmSetting.getHubAlarmSoundConfig().getSirenVolume());
            }
            if (triggerHubAlarmSetting.getHubSrienPlayStatus() != null) {
                BatteryCamAlarmSettingRepository.this.f65921v.setStatus(triggerHubAlarmSetting.getHubSrienPlayStatus().getStatus());
                BatteryCamAlarmSettingRepository.this.f65921v.setTimeLeft(triggerHubAlarmSetting.getHubSrienPlayStatus().getTimeLeft());
                BatteryCamAlarmSettingRepository.this.f65921v.setSirenType(BatteryCamAlarmSettingRepository.this.f65920u.getSirenType());
            }
            return Boolean.TRUE;
        }
    }

    class d implements df0.l<Boolean, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ HubSirenPlayStatus f65926a;

        d(HubSirenPlayStatus hubSirenPlayStatus) {
            this.f65926a = hubSirenPlayStatus;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean apply(Boolean bool) throws Exception {
            BatteryCamAlarmSettingRepository.this.f65921v.setSirenType(this.f65926a.getSirenType());
            BatteryCamAlarmSettingRepository.this.f65921v.setStatus(this.f65926a.getStatus());
            return bool;
        }
    }

    public BatteryCamAlarmSettingRepository(TPCameraDeviceContext tPCameraDeviceContext) {
        super(tPCameraDeviceContext);
        this.f65907h = new MutableLiveData<>();
        this.f65908i = new MutableLiveData<>();
        this.f65909j = new MutableLiveData<>();
        this.f65910k = new MutableLiveData<>();
        this.f65911l = new MutableLiveData<>();
        this.f65912m = new MutableLiveData<>();
        this.f65913n = new MutableLiveData<>();
        this.f65914o = new MutableLiveData<>();
        this.f65915p = new MutableLiveData<>();
        this.f65916q = new MutableLiveData<>();
        this.f65917r = new MutableLiveData<>();
        this.f65919t = new ArrayList<>();
        this.f65918s = new CommonStatus("off");
        this.f65920u = new HubAlarmSoundConfig((Integer) 0, "");
        this.f65921v = new HubSirenPlayStatus(null, null, null);
    }

    private r20.a d0() {
        return t().F2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void k0(ze0.r rVar) throws Exception {
        rVar.onNext(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l0(BatCamAlarmConfig batCamAlarmConfig, final ze0.r rVar) throws Exception {
        ze0.a aVarL = z0(batCamAlarmConfig).l(new df0.a() { // from class: com.tplink.libtapocameraapi.repo.i1
            @Override // df0.a
            public final void run() throws Exception {
                BatteryCamAlarmSettingRepository.k0(rVar);
            }
        });
        Objects.requireNonNull(rVar);
        aVarL.m(new com.tplink.iot.Utils.iot.f(rVar)).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n0(BatCamAlarmConfig batCamAlarmConfig) throws Exception {
        this.f65905f = batCamAlarmConfig;
        A0(OptionSwitch.isOn(batCamAlarmConfig.getEnabled()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean o0(BatCamAlarmConfig batCamAlarmConfig) throws Exception {
        return Boolean.valueOf(OptionSwitch.isOn(batCamAlarmConfig.getEnabled()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p0(SirenStatusResult sirenStatusResult) throws Exception {
        this.f65906g = Boolean.valueOf(OptionSwitch.isOn(sirenStatusResult.getStatus()));
        this.f65917r.postValue(sirenStatusResult);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean q0(SirenStatusResult sirenStatusResult) throws Exception {
        return Boolean.valueOf(OptionSwitch.isOn(sirenStatusResult.getStatus()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean r0(Response response) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s0(BatCamAlarmConfig batCamAlarmConfig, Boolean bool) throws Exception {
        this.f65905f = batCamAlarmConfig;
        A0(OptionSwitch.isOn(batCamAlarmConfig.getEnabled()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean t0(Response response) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean v0(CommonStatus commonStatus, Boolean bool) throws Exception {
        this.f65918s.setEnabled(commonStatus.getEnabled());
        return bool;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean w0(Response response) throws Exception {
        return Boolean.TRUE;
    }

    public void A0(boolean z11) {
        this.f65901b.n(z11);
    }

    public ze0.a B0(BatCamAlarmPlan batCamAlarmPlan) {
        return d0().l(batCamAlarmPlan).R0(jf0.a.c()).o0(bf0.a.a()).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.o1
            @Override // df0.l
            public final Object apply(Object obj) {
                return BatteryCamAlarmSettingRepository.t0((Response) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.p1
            @Override // df0.g
            public final void accept(Object obj) {
                ((Boolean) obj).booleanValue();
            }
        }).b0();
    }

    public ze0.q<Boolean> C0(HubAlarmSoundConfig hubAlarmSoundConfig) {
        return d0().q(hubAlarmSoundConfig).k(t20.m.o()).R0(jf0.a.c()).i0(new a(hubAlarmSoundConfig)).o0(bf0.a.a());
    }

    public ze0.q<Boolean> D0(final CommonStatus commonStatus) {
        return d0().A(commonStatus).k(t20.m.o()).R0(jf0.a.c()).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.k1
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f66471a.v0(commonStatus, (Boolean) obj);
            }
        }).o0(bf0.a.a());
    }

    public void E0(HubAlarmSoundConfig hubAlarmSoundConfig) {
        this.f65920u.setSirenVolume(hubAlarmSoundConfig.getSirenVolume());
        this.f65920u.setSirenType(hubAlarmSoundConfig.getSirenType());
    }

    public void F0(CommonStatus commonStatus) {
        this.f65918s.setEnabled(commonStatus.getEnabled());
    }

    public ze0.q<Boolean> G0(HubSirenPlayStatus hubSirenPlayStatus) {
        return d0().d(hubSirenPlayStatus).k(t20.m.o()).R0(jf0.a.c()).i0(new d(hubSirenPlayStatus)).o0(bf0.a.a());
    }

    public ze0.a H0(SirenStatusParams sirenStatusParams) {
        return d0().x(sirenStatusParams).R0(jf0.a.c()).o0(bf0.a.a()).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.e1
            @Override // df0.l
            public final Object apply(Object obj) {
                return BatteryCamAlarmSettingRepository.w0((Response) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.j1
            @Override // df0.g
            public final void accept(Object obj) {
                ((Boolean) obj).booleanValue();
            }
        }).b0();
    }

    public void I0(List<String> list) {
        this.f65919t.clear();
        this.f65919t.addAll(list);
    }

    public void J0(BatCamAlarmConfig batCamAlarmConfig) {
        this.f65905f = batCamAlarmConfig;
        A0(OptionSwitch.isOn(batCamAlarmConfig != null ? batCamAlarmConfig.getEnabled() : ""));
    }

    @Override // com.tplink.libtapocameraapi.repo.BaseAlarmSettingRepository
    public ze0.q<Boolean> K() {
        return d0().o().k(t20.m.i()).R0(jf0.a.c()).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.q1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66575a.n0((BatCamAlarmConfig) obj);
            }
        }).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.r1
            @Override // df0.l
            public final Object apply(Object obj) {
                return BatteryCamAlarmSettingRepository.o0((BatCamAlarmConfig) obj);
            }
        });
    }

    public BatCamAlarmConfig b0() {
        BatCamAlarmConfig batCamAlarmConfig = this.f65905f;
        if (batCamAlarmConfig != null) {
            return batCamAlarmConfig;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(AbstractSiren.MODULE);
        return new BatCamAlarmConfig("on", arrayList, "Siren", "flicker", "normal", 5);
    }

    public ze0.q<BatteryCamAlarmMultiInfo> c0(CameraComponent cameraComponent) {
        return d0().b(cameraComponent).k(t20.m.i()).R0(jf0.a.c()).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.l1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                BatteryCamAlarmSettingRepository.m0((BatteryCamAlarmMultiInfo) obj);
            }
        });
    }

    public HubAlarmSoundConfig e0() {
        return this.f65920u;
    }

    public CommonStatus f0() {
        return this.f65918s;
    }

    public ze0.q<Boolean> g0() {
        return d0().D().k(t20.m.i()).R0(jf0.a.c()).i0(new b()).o0(bf0.a.a());
    }

    public HubSirenPlayStatus h0() {
        return this.f65921v;
    }

    public ArrayList<String> i0() {
        return this.f65919t;
    }

    public ze0.q<Boolean> j0() {
        return d0().f().k(t20.m.i()).R0(jf0.a.c()).i0(new c()).o0(bf0.a.a());
    }

    public ze0.q<Boolean> y0() {
        return d0().a().k(t20.m.i()).R0(jf0.a.c()).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.g1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66387a.p0((SirenStatusResult) obj);
            }
        }).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.h1
            @Override // df0.l
            public final Object apply(Object obj) {
                return BatteryCamAlarmSettingRepository.q0((SirenStatusResult) obj);
            }
        });
    }

    @Override // com.tplink.libtapocameraapi.repo.BaseAlarmSettingRepository
    @SuppressLint({"CheckResult"})
    public ze0.q<Boolean> z(boolean z11) {
        final BatCamAlarmConfig batCamAlarmConfig = new BatCamAlarmConfig(OptionSwitch.fromBoolean(z11).getRaw(), null, null, null, null, null);
        return ze0.q.o(new ze0.s() { // from class: com.tplink.libtapocameraapi.repo.f1
            @Override // ze0.s
            public final void subscribe(ze0.r rVar) throws Exception {
                this.f66364a.l0(batCamAlarmConfig, rVar);
            }
        });
    }

    public ze0.a z0(final BatCamAlarmConfig batCamAlarmConfig) {
        return d0().s(batCamAlarmConfig).R0(jf0.a.c()).o0(bf0.a.a()).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.m1
            @Override // df0.l
            public final Object apply(Object obj) {
                return BatteryCamAlarmSettingRepository.r0((Response) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.n1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66527a.s0(batCamAlarmConfig, (Boolean) obj);
            }
        }).b0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void m0(BatteryCamAlarmMultiInfo batteryCamAlarmMultiInfo) throws Exception {
    }
}
