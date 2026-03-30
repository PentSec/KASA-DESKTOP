package com.tplink.libtapocameraapi.repo;

import androidx.annotation.Nullable;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libtapocameraapi.repo.base.CameraRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.bean.CameraBasicInfo;
import com.tplink.libtapocameranetwork.model.BatteryCamMultiInfo;
import com.tplink.libtapocameranetwork.model.BatteryCapability;
import com.tplink.libtapocameranetwork.model.BatteryConfig;
import com.tplink.libtapocameranetwork.model.BatteryPowerSave;
import com.tplink.libtapocameranetwork.model.BatteryStatus;
import com.tplink.libtapocameranetwork.model.BatteryUseTime;
import com.tplink.libtapocameranetwork.model.ChargingMode;
import com.tplink.libtapocameranetwork.model.CommonStatus;
import com.tplink.libtapocameranetwork.model.Response;

/* JADX INFO: loaded from: classes6.dex */
public class BatterySettingRepository extends CameraRepository {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BatteryStatus f65929b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private BatteryConfig f65930c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MutableLiveData<BatteryPowerSave> f65931d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MutableLiveData<Integer> f65932e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final MutableLiveData<Integer> f65933f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MutableLiveData<Integer> f65934g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final MutableLiveData<Boolean> f65935h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final MutableLiveData<String> f65936i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final MutableLiveData<Integer> f65937j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final MutableLiveData<String> f65938k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final MutableLiveData<Integer> f65939l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Boolean f65940m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ChargingMode f65941n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f65942o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f65943p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private BatteryCapability f65944q;

    class a implements df0.g<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f65945a;

        a(boolean z11) {
            this.f65945a = z11;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            if (org.apache.commons.lang.b.d(bool)) {
                BatterySettingRepository.this.f65940m = Boolean.valueOf(this.f65945a);
            }
        }
    }

    class b implements df0.l<ChargingMode, Boolean> {
        b() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean apply(ChargingMode chargingMode) throws Exception {
            if (chargingMode == null) {
                return Boolean.FALSE;
            }
            BatterySettingRepository.this.f65941n = chargingMode;
            return Boolean.TRUE;
        }
    }

    class c implements df0.g<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ChargingMode f65948a;

        c(ChargingMode chargingMode) {
            this.f65948a = chargingMode;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            if (bool.booleanValue()) {
                BatterySettingRepository.this.f65941n = this.f65948a;
            }
        }
    }

    public BatterySettingRepository(TPCameraDeviceContext tPCameraDeviceContext) {
        super(tPCameraDeviceContext);
        this.f65929b = new BatteryStatus();
        this.f65930c = new BatteryConfig();
        this.f65931d = new MutableLiveData<>();
        this.f65932e = new MutableLiveData<>();
        this.f65933f = new MutableLiveData<>();
        this.f65934g = new MutableLiveData<>();
        this.f65935h = new MutableLiveData<>(Boolean.FALSE);
        this.f65936i = new MutableLiveData<>();
        this.f65937j = new MutableLiveData<>();
        this.f65938k = new MutableLiveData<>();
        this.f65939l = new MutableLiveData<>();
        this.f65942o = 0L;
        this.f65943p = 0;
    }

    private void D0(@Nullable BatteryStatus batteryStatus, @Nullable BatteryPowerSave batteryPowerSave) {
        if (batteryStatus == null) {
            return;
        }
        CameraBasicInfo basicInfo = ((TPCameraDeviceContext) this.mThingContext).getIoTDevice() != null ? ((TPCameraDeviceContext) this.mThingContext).getIoTDevice().getBasicInfo() : null;
        if (basicInfo != null) {
            basicInfo.setPower(batteryStatus.getPowerMode());
            basicInfo.setBatteryCharging(batteryStatus.getBatteryCharging());
            basicInfo.setBatteryPercent(batteryStatus.getBatteryPercent());
            basicInfo.setBatteryOverheated(Boolean.FALSE);
            basicInfo.setLowBattery(batteryStatus.getLowBattery());
            if (batteryPowerSave != null) {
                basicInfo.setPowerSaveMode(batteryPowerSave.getEnabled());
                basicInfo.setPowerSaveStatus(batteryPowerSave.getCurStatus());
            }
        }
    }

    private r20.a P() {
        return t().F2();
    }

    private Integer b0(BatteryStatus batteryStatus, BatteryPowerSave batteryPowerSave) {
        if (batteryStatus == null) {
            return -1;
        }
        return batteryStatus.getBatteryPercent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean f0(BatteryStatus batteryStatus) throws Exception {
        return Boolean.valueOf(BatteryStatus.isDisallowFirmwareUpdate(batteryStatus.getBatteryPercent() != null ? batteryStatus.getBatteryPercent().intValue() : 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g0(BatteryCamMultiInfo batteryCamMultiInfo) throws Exception {
        if (batteryCamMultiInfo != null) {
            h0(batteryCamMultiInfo.getBatteryConfig());
            x0(batteryCamMultiInfo.getBatteryStatus());
            i0(batteryCamMultiInfo.getBatteryPowerSave());
            D0(batteryCamMultiInfo.getBatteryStatus(), batteryCamMultiInfo.getBatteryPowerSave());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j0(BatteryStatus batteryStatus) throws Exception {
        x0(batteryStatus);
        D0(batteryStatus, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean k0(BatteryUseTime batteryUseTime) throws Exception {
        if (batteryUseTime == null || batteryUseTime.getUseTime() == null || batteryUseTime.getAlarmEventNum() == null) {
            return Boolean.FALSE;
        }
        this.f65942o = batteryUseTime.getUseTime().longValue();
        this.f65943p = batteryUseTime.getAlarmEventNum().intValue();
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l0(CommonStatus commonStatus) throws Exception {
        this.f65940m = Boolean.valueOf("on".equals(commonStatus.getEnabled()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean m0(CommonStatus commonStatus) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean n0(Response response) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o0(BatteryConfig batteryConfig, Boolean bool) throws Exception {
        h0(batteryConfig);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean p0(Response response) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q0(BatteryPowerSave batteryPowerSave, Boolean bool) throws Exception {
        i0(batteryPowerSave);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w0, reason: merged with bridge method [inline-methods] */
    public void h0(BatteryConfig batteryConfig) {
        this.f65930c = batteryConfig;
    }

    private void x0(BatteryStatus batteryStatus) {
        this.f65929b = batteryStatus;
    }

    /* JADX INFO: renamed from: A0, reason: merged with bridge method [inline-methods] */
    public void i0(BatteryPowerSave batteryPowerSave) {
        this.f65931d.postValue(batteryPowerSave);
    }

    public void B0(String str) {
        BatteryPowerSave value = this.f65931d.getValue();
        if (value != null) {
            value.setEnabled(str);
            this.f65931d.postValue(value);
        }
    }

    public void C0(String str) {
        BatteryPowerSave value = this.f65931d.getValue();
        if (value != null) {
            value.setEnabled(str);
            this.f65931d.postValue(value);
        }
    }

    public ze0.q<Boolean> N() {
        return T().z0(1L).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.g2
            @Override // df0.l
            public final Object apply(Object obj) {
                return BatterySettingRepository.f0((BatteryStatus) obj);
            }
        });
    }

    public ze0.q<BatteryCamMultiInfo> O() {
        return P().g().k(t20.m.i()).R0(jf0.a.c()).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.c2
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66242a.g0((BatteryCamMultiInfo) obj);
            }
        });
    }

    public ChargingMode Q() {
        return this.f65941n;
    }

    public ze0.q<BatteryConfig> R() {
        return P().c().k(t20.m.i()).R0(jf0.a.c()).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.f2
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66366a.h0((BatteryConfig) obj);
            }
        });
    }

    public ze0.q<BatteryPowerSave> S() {
        return P().t().k(t20.m.i()).R0(jf0.a.c()).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.z1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66745a.i0((BatteryPowerSave) obj);
            }
        });
    }

    public ze0.q<BatteryStatus> T() {
        return P().m().k(t20.m.i()).R0(jf0.a.c()).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.w1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66687a.j0((BatteryStatus) obj);
            }
        });
    }

    public ze0.q<Boolean> U() {
        return P().u().k(t20.m.i()).R0(jf0.a.c()).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.x1
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f66708a.k0((BatteryUseTime) obj);
            }
        }).R0(bf0.a.a());
    }

    public long V() {
        return this.f65942o;
    }

    public BatteryCapability W() {
        return this.f65944q;
    }

    public ze0.q<Boolean> X() {
        return P().k().k(t20.m.i()).R0(jf0.a.c()).i0(new b()).R0(bf0.a.a());
    }

    public ze0.q<Boolean> Y() {
        return P().h().R0(jf0.a.c()).k(t20.m.i()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.a2
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66196a.l0((CommonStatus) obj);
            }
        }).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.b2
            @Override // df0.l
            public final Object apply(Object obj) {
                return BatterySettingRepository.m0((CommonStatus) obj);
            }
        }).o0(bf0.a.a());
    }

    public Boolean Z() {
        return this.f65940m;
    }

    public int a0() {
        return this.f65943p;
    }

    public BatteryPowerSave c0() {
        return this.f65931d.getValue();
    }

    public BatteryStatus d0() {
        return this.f65929b;
    }

    public boolean e0() {
        if (this.f65931d.getValue() == null) {
            return false;
        }
        return this.f65931d.getValue().inPowerSaveMode();
    }

    public void r0(int i11) {
        if (this.f65929b == null || this.f65931d.getValue() == null) {
            return;
        }
        this.f65929b.setBatteryPercent(Integer.valueOf(i11));
        this.f65933f.postValue(b0(this.f65929b, this.f65931d.getValue()));
    }

    public ze0.a s0(final BatteryConfig batteryConfig) {
        return P().n(batteryConfig).R0(jf0.a.c()).o0(bf0.a.a()).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.d2
            @Override // df0.l
            public final Object apply(Object obj) {
                return BatterySettingRepository.n0((Response) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.e2
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66339a.o0(batteryConfig, (Boolean) obj);
            }
        }).b0();
    }

    public ze0.a t0(final BatteryPowerSave batteryPowerSave) {
        return P().v(batteryPowerSave).R0(jf0.a.c()).o0(bf0.a.a()).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.v1
            @Override // df0.l
            public final Object apply(Object obj) {
                return BatterySettingRepository.p0((Response) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.y1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66728a.q0(batteryPowerSave, (Boolean) obj);
            }
        }).b0();
    }

    public ze0.q<Boolean> u0(ChargingMode chargingMode) {
        return P().B(chargingMode).k(t20.m.o()).R0(jf0.a.c()).G(new c(chargingMode)).R0(bf0.a.a());
    }

    public ze0.q<Boolean> v0(boolean z11) {
        return P().y(z11).R0(jf0.a.c()).k(t20.m.o()).G(new a(z11)).o0(bf0.a.a());
    }

    public void y0(boolean z11) {
        this.f65940m = Boolean.valueOf(z11);
    }

    public void z0(BatteryCapability batteryCapability) {
        this.f65944q = batteryCapability;
    }
}
