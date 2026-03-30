package com.tplink.libtapocameraapi.firmware;

import com.tplink.libmediaapi.live.LiveMediaAPI;
import com.tplink.libtapocameraapi.firmware.DoorbellRingRepository;
import com.tplink.libtapocameraapi.repo.base.CameraRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.CommonSoundConfig;
import com.tplink.libtapocameranetwork.model.CommonStatus;
import com.tplink.libtapocameranetwork.model.DoorbellHubRingConfig;
import com.tplink.libtapocameranetwork.model.DoorbellHubStatusAndPlan;
import com.tplink.libtapocameranetwork.model.DoorbellRingConfig;
import com.tplink.libtapocameranetwork.model.HubRingPlan;
import com.tplink.libtapocameranetwork.model.NotificationEvent;
import com.tplink.libtapocameranetwork.model.OptionSwitch;
import com.tplink.libtapocameranetwork.model.RingNotificationStatus;
import com.tplink.libtapocameranetwork.model.RingStatus;
import com.tplink.libtapocameranetwork.model.RingUpdateStatus;
import df0.g;
import df0.l;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import t20.m;
import ze0.q;

/* JADX INFO: loaded from: classes6.dex */
public class DoorbellRingRepository extends CameraRepository {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f65859b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Boolean f65860c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final CommonSoundConfig f65861d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ArrayList<String> f65862e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final RingStatus f65863f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Boolean f65864g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final CommonSoundConfig f65865h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final ArrayList<String> f65866i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final RingStatus f65867j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private HubRingPlan f65868k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private io.reactivex.disposables.b f65869l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private RingNotificationStatus f65870m;

    class a implements l<RingStatus, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RingStatus f65871a;

        a(RingStatus ringStatus) {
            this.f65871a = ringStatus;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean apply(RingStatus ringStatus) throws Exception {
            if (this.f65871a != null) {
                if (ringStatus != null && ringStatus.getRemainingTime() != null && this.f65871a.getStatus() != null && OptionSwitch.isOn(this.f65871a.getStatus())) {
                    this.f65871a.setRemainingTime(Integer.valueOf(ringStatus.getRemainingTime() != null ? ringStatus.getRemainingTime().intValue() : 30));
                }
                DoorbellRingRepository.this.A0(this.f65871a);
            }
            return Boolean.TRUE;
        }
    }

    class b implements l<RingStatus, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RingStatus f65873a;

        b(RingStatus ringStatus) {
            this.f65873a = ringStatus;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean apply(RingStatus ringStatus) throws Exception {
            if (this.f65873a != null) {
                if (ringStatus != null && ringStatus.getRemainingTime() != null && this.f65873a.getStatus() != null && OptionSwitch.isOn(this.f65873a.getStatus())) {
                    this.f65873a.setRemainingTime(Integer.valueOf(ringStatus.getRemainingTime() != null ? ringStatus.getRemainingTime().intValue() : 30));
                }
                DoorbellRingRepository.this.w0(this.f65873a);
            }
            return Boolean.TRUE;
        }
    }

    class c implements l<DoorbellRingConfig, Boolean> {
        c() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean apply(DoorbellRingConfig doorbellRingConfig) throws Exception {
            if (doorbellRingConfig == null) {
                return Boolean.FALSE;
            }
            if (doorbellRingConfig.getPlayStatus() != null) {
                DoorbellRingRepository.this.A0(doorbellRingConfig.getPlayStatus());
            }
            if (doorbellRingConfig.getSoundConfig() != null) {
                DoorbellRingRepository.this.B0(doorbellRingConfig.getSoundConfig());
                DoorbellRingRepository.this.f65863f.setRingType(doorbellRingConfig.getSoundConfig().getRingType());
            }
            if (doorbellRingConfig.getRingTypeList() != null) {
                DoorbellRingRepository.this.D0(doorbellRingConfig.getRingTypeList());
            }
            return Boolean.TRUE;
        }
    }

    class d implements l<DoorbellHubStatusAndPlan, Boolean> {
        d() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean apply(DoorbellHubStatusAndPlan doorbellHubStatusAndPlan) throws Exception {
            if (doorbellHubStatusAndPlan == null) {
                return Boolean.FALSE;
            }
            if (doorbellHubStatusAndPlan.getHubRingStatus() != null) {
                DoorbellRingRepository.this.y0(doorbellHubStatusAndPlan.getHubRingStatus());
            }
            if (doorbellHubStatusAndPlan.getHubRingPlan() != null) {
                DoorbellRingRepository.this.v0(doorbellHubStatusAndPlan.getHubRingPlan());
            }
            return Boolean.TRUE;
        }
    }

    class e implements l<DoorbellHubRingConfig, Boolean> {
        e() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean apply(DoorbellHubRingConfig doorbellHubRingConfig) throws Exception {
            if (doorbellHubRingConfig == null) {
                return Boolean.FALSE;
            }
            if (doorbellHubRingConfig.getPlayStatus() != null) {
                DoorbellRingRepository.this.w0(doorbellHubRingConfig.getPlayStatus());
            }
            if (doorbellHubRingConfig.getSoundConfig() != null) {
                DoorbellRingRepository.this.x0(doorbellHubRingConfig.getSoundConfig());
                DoorbellRingRepository.this.f65867j.setRingType(doorbellHubRingConfig.getSoundConfig().getRingType());
            }
            if (doorbellHubRingConfig.getRingTypeList() != null) {
                DoorbellRingRepository.this.z0(doorbellHubRingConfig.getRingTypeList());
            }
            return Boolean.TRUE;
        }
    }

    static /* synthetic */ class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f65878a;

        static {
            int[] iArr = new int[NotificationEvent.values().length];
            f65878a = iArr;
            try {
                iArr[NotificationEvent.RING_EVENT_ARRIVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public DoorbellRingRepository(TPCameraDeviceContext tPCameraDeviceContext) {
        super(tPCameraDeviceContext);
        this.f65870m = RingNotificationStatus.DOORBELL_SILENCE;
        this.f65859b = tPCameraDeviceContext.getDeviceIdMD5();
        Boolean bool = Boolean.FALSE;
        this.f65860c = bool;
        this.f65861d = new CommonSoundConfig((Integer) 0, "");
        this.f65862e = new ArrayList<>();
        OptionSwitch optionSwitch = OptionSwitch.OFF;
        this.f65863f = new RingStatus(optionSwitch.getRaw(), "");
        this.f65864g = bool;
        this.f65865h = new CommonSoundConfig((Integer) 0, "");
        this.f65866i = new ArrayList<>();
        this.f65867j = new RingStatus(optionSwitch.getRaw(), (Integer) 0);
        this.f65868k = new HubRingPlan(optionSwitch.getRaw(), "0000-0000,127");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d0(Boolean bool) throws Exception {
        if (org.apache.commons.lang.b.d(bool)) {
            this.f65864g = Boolean.valueOf(!org.apache.commons.lang.b.d(this.f65864g));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e0(Boolean bool) throws Exception {
        if (org.apache.commons.lang.b.d(bool)) {
            this.f65860c = Boolean.valueOf(!org.apache.commons.lang.b.d(this.f65860c));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f0(RingStatus ringStatus) throws Exception {
        w0(ringStatus);
        this.f65867j.setRingType(this.f65865h.getRingType());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean g0(RingStatus ringStatus) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h0(RingStatus ringStatus) throws Exception {
        A0(ringStatus);
        this.f65863f.setRingType(this.f65861d.getRingType());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean i0(RingStatus ringStatus) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j0(Integer num) throws Exception {
        if (LiveMediaAPI.isDoubleTalkClientAlive(this.f65859b)) {
            return;
        }
        this.f65870m = RingNotificationStatus.DOORBELL_SILENCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k0(HubRingPlan hubRingPlan, Boolean bool) throws Exception {
        if (org.apache.commons.lang.b.d(bool)) {
            this.f65868k = hubRingPlan;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l0(CommonSoundConfig commonSoundConfig, Boolean bool) throws Exception {
        if (org.apache.commons.lang.b.d(bool)) {
            x0(commonSoundConfig);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m0(CommonSoundConfig commonSoundConfig, Boolean bool) throws Exception {
        if (org.apache.commons.lang.b.d(bool)) {
            B0(commonSoundConfig);
        }
    }

    private void n0() {
        io.reactivex.disposables.b bVar = this.f65869l;
        if (bVar != null && !bVar.isDisposed()) {
            this.f65869l.dispose();
        }
        this.f65869l = q.h0(1).q(60L, TimeUnit.SECONDS).G(new g() { // from class: g20.c
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f76282a.j0((Integer) obj);
            }
        }).L0();
    }

    public void A0(RingStatus ringStatus) {
        this.f65863f.setStatus(ringStatus.getStatus());
        this.f65863f.setRingType(ringStatus.getRingType());
        this.f65863f.setRemainingTime(ringStatus.getRemainingTime());
    }

    public void B0(CommonSoundConfig commonSoundConfig) {
        this.f65861d.setRingType(commonSoundConfig.getRingType());
        this.f65861d.setVolume(commonSoundConfig.getVolume());
    }

    public void C0(CommonStatus commonStatus) {
        this.f65860c = Boolean.valueOf(OptionSwitch.isOn(commonStatus.getEnabled()));
    }

    public void D0(ArrayList<String> arrayList) {
        this.f65862e.clear();
        this.f65862e.addAll(arrayList);
    }

    public q<Boolean> L() {
        return t().c8(new CommonStatus(!org.apache.commons.lang.b.d(this.f65864g))).k(m.o()).R0(jf0.a.c()).G(new g() { // from class: g20.g
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f76291a.d0((Boolean) obj);
            }
        }).o0(bf0.a.a());
    }

    public q<Boolean> M() {
        return t().R8(new CommonStatus(!org.apache.commons.lang.b.d(this.f65860c))).k(m.o()).R0(jf0.a.c()).G(new g() { // from class: g20.f
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f76290a.e0((Boolean) obj);
            }
        }).o0(bf0.a.a());
    }

    public q<Boolean> N() {
        return t().Z2().k(m.i()).R0(jf0.a.c()).i0(new e()).o0(bf0.a.a());
    }

    public q<Boolean> O() {
        return t().m3().k(m.i()).R0(jf0.a.c()).i0(new d()).o0(bf0.a.a());
    }

    public q<Boolean> P() {
        return t().a3().k(m.i()).R0(jf0.a.c()).i0(new c()).o0(bf0.a.a());
    }

    public CommonSoundConfig Q() {
        return this.f65865h;
    }

    public boolean R() {
        return this.f65864g.booleanValue();
    }

    public RingStatus S() {
        return this.f65867j;
    }

    public q<Boolean> T() {
        return t().l3().k(m.i()).R0(jf0.a.c()).G(new g() { // from class: g20.i
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f76294a.f0((RingStatus) obj);
            }
        }).i0(new l() { // from class: g20.j
            @Override // df0.l
            public final Object apply(Object obj) {
                return DoorbellRingRepository.g0((RingStatus) obj);
            }
        }).o0(bf0.a.a());
    }

    public ArrayList<String> U() {
        return this.f65866i;
    }

    public CommonSoundConfig V() {
        return this.f65861d;
    }

    public boolean W() {
        return this.f65860c.booleanValue();
    }

    public HubRingPlan X() {
        return this.f65868k;
    }

    public RingStatus Y() {
        return this.f65863f;
    }

    public q<Boolean> Z() {
        return t().X3().k(m.i()).R0(jf0.a.c()).G(new g() { // from class: g20.k
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f76295a.h0((RingStatus) obj);
            }
        }).i0(new l() { // from class: g20.l
            @Override // df0.l
            public final Object apply(Object obj) {
                return DoorbellRingRepository.i0((RingStatus) obj);
            }
        }).o0(bf0.a.a());
    }

    public RingNotificationStatus a0() {
        return this.f65870m;
    }

    public ArrayList<String> b0() {
        return this.f65862e;
    }

    public boolean c0() {
        return this.f65870m == RingNotificationStatus.DOORBELL_RINGING;
    }

    public void o0(NotificationEvent notificationEvent) {
        if (f.f65878a[notificationEvent.ordinal()] == 1) {
            this.f65870m = RingNotificationStatus.DOORBELL_RINGING;
            n0();
            return;
        }
        io.reactivex.disposables.b bVar = this.f65869l;
        if (bVar != null && !bVar.isDisposed()) {
            this.f65869l.dispose();
        }
        this.f65870m = RingNotificationStatus.DOORBELL_SILENCE;
    }

    public q<Boolean> p0(RingUpdateStatus ringUpdateStatus) {
        return t().C7(ringUpdateStatus).k(m.o()).R0(jf0.a.c()).o0(bf0.a.a());
    }

    public q<Boolean> q0(final HubRingPlan hubRingPlan) {
        return t().Z7(hubRingPlan).k(m.o()).R0(jf0.a.c()).G(new g() { // from class: g20.d
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f76284a.k0(hubRingPlan, (Boolean) obj);
            }
        }).o0(bf0.a.a());
    }

    public q<Boolean> r0(RingStatus ringStatus) {
        return t().a8(ringStatus).k(m.i()).R0(jf0.a.c()).i0(new b(ringStatus)).o0(bf0.a.a());
    }

    public q<Boolean> s0(final CommonSoundConfig commonSoundConfig) {
        return t().b8(commonSoundConfig).k(m.o()).R0(jf0.a.c()).G(new g() { // from class: g20.e
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f76288a.l0(commonSoundConfig, (Boolean) obj);
            }
        }).o0(bf0.a.a());
    }

    public q<Boolean> t0(RingStatus ringStatus) {
        return t().P8(ringStatus).k(m.i()).R0(jf0.a.c()).i0(new a(ringStatus)).o0(bf0.a.a());
    }

    public q<Boolean> u0(final CommonSoundConfig commonSoundConfig) {
        return t().Q8(commonSoundConfig).k(m.o()).R0(jf0.a.c()).G(new g() { // from class: g20.h
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f76292a.m0(commonSoundConfig, (Boolean) obj);
            }
        }).o0(bf0.a.a());
    }

    public void v0(HubRingPlan hubRingPlan) {
        this.f65868k = hubRingPlan;
    }

    public void w0(RingStatus ringStatus) {
        this.f65867j.setStatus(ringStatus.getStatus());
        this.f65867j.setRingType(ringStatus.getRingType());
        this.f65867j.setRemainingTime(ringStatus.getRemainingTime());
    }

    public void x0(CommonSoundConfig commonSoundConfig) {
        this.f65865h.setRingType(commonSoundConfig.getRingType());
        this.f65865h.setVolume(commonSoundConfig.getVolume());
    }

    public void y0(CommonStatus commonStatus) {
        this.f65864g = Boolean.valueOf(OptionSwitch.isOn(commonStatus.getEnabled()));
    }

    public void z0(ArrayList<String> arrayList) {
        this.f65866i.clear();
        this.f65866i.addAll(arrayList);
    }
}
