package com.tplink.iot.viewmodel.ipcamera.setting.battery;

import android.annotation.SuppressLint;
import android.app.Application;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.google.android.material.timepicker.TimeModel;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameraapi.repo.BatterySettingRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.bean.DeviceModel;
import com.tplink.libtapocameranetwork.model.BatteryCamMultiInfo;
import com.tplink.libtapocameranetwork.model.BatteryConfig;
import com.tplink.libtapocameranetwork.model.BatteryPowerSave;
import com.tplink.libtapocameranetwork.model.BatteryStatus;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.OptionSwitch;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplinkra.iot.devices.smartplug.impl.model.CurrentSmartMode;
import ze0.q;

/* JADX INFO: loaded from: classes5.dex */
public class BatterySettingsViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f60729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DeviceModel f60730b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private BatterySettingRepository f60731c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ObservableBoolean f60732d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ObservableField<String> f60733e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private MutableLiveData<String> f60734f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f60735g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableBoolean f60736i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableField<String> f60737k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ObservableField<String> f60738o;

    class a implements df0.g<Throwable> {
        a() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            th2.printStackTrace();
        }
    }

    class b implements df0.g<BatteryConfig> {
        b() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(BatteryConfig batteryConfig) throws Exception {
            if (batteryConfig == null || batteryConfig.getShowOnLiveView() == null) {
                return;
            }
            BatterySettingsViewModel.this.H().postValue(Boolean.valueOf("on".equals(batteryConfig.getShowOnLiveView())));
        }
    }

    class c implements df0.g<BatteryStatus> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ BatteryPowerSave f60741a;

        c(BatteryPowerSave batteryPowerSave) {
            this.f60741a = batteryPowerSave;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(BatteryStatus batteryStatus) throws Exception {
            if (batteryStatus != null) {
                BatterySettingsViewModel.this.D().postValue(batteryStatus.getBatteryPercent());
                BatterySettingsViewModel.this.M().postValue(BatterySettingsViewModel.this.N(batteryStatus, this.f60741a));
                BatterySettingsViewModel.this.K().postValue(BatterySettingsViewModel.this.P(batteryStatus, this.f60741a));
                BatterySettingsViewModel.this.a0(batteryStatus, this.f60741a);
            }
        }
    }

    class d implements df0.g<BatteryPowerSave> {
        d() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(BatteryPowerSave batteryPowerSave) throws Exception {
            if (batteryPowerSave == null || batteryPowerSave.getEnabled() == null) {
                return;
            }
            if (CurrentSmartMode.AUTO_MODE.equals(batteryPowerSave.getEnabled())) {
                BatterySettingsViewModel.this.F().postValue(CurrentSmartMode.AUTO_MODE);
            } else if (OptionSwitch.isOn(batteryPowerSave.getEnabled())) {
                BatterySettingsViewModel.this.F().postValue("on");
            } else {
                BatterySettingsViewModel.this.F().postValue("off");
            }
        }
    }

    class e implements df0.a {
        e() {
        }

        @Override // df0.a
        public void run() throws Exception {
            BatterySettingsViewModel.this.f60732d.set(false);
        }
    }

    class f implements df0.g<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f60745a;

        f(boolean z11) {
            this.f60745a = z11;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            BatterySettingsViewModel.this.H().postValue(Boolean.valueOf(this.f60745a));
        }
    }

    class g implements df0.g<io.reactivex.disposables.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f60747a;

        g(boolean z11) {
            this.f60747a = z11;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(io.reactivex.disposables.b bVar) throws Exception {
            BatterySettingsViewModel.this.H().postValue(Boolean.valueOf(this.f60747a));
            BatterySettingsViewModel.this.f60732d.set(true);
        }
    }

    class h implements df0.a {
        h() {
        }

        @Override // df0.a
        public void run() throws Exception {
            BatterySettingsViewModel.this.f60732d.set(false);
        }
    }

    class i implements df0.g<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f60750a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ BatteryPowerSave f60751b;

        i(String str, BatteryPowerSave batteryPowerSave) {
            this.f60750a = str;
            this.f60751b = batteryPowerSave;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            BatterySettingsViewModel.this.F().postValue(this.f60750a);
            MutableLiveData<Integer> mutableLiveDataK = BatterySettingsViewModel.this.K();
            BatterySettingsViewModel batterySettingsViewModel = BatterySettingsViewModel.this;
            mutableLiveDataK.postValue(batterySettingsViewModel.P(batterySettingsViewModel.f60731c.d0(), this.f60751b));
            BatterySettingsViewModel.this.L().postValue(BatterySettingsViewModel.this.getApplication().getString(R.string.general_failed));
        }
    }

    class j implements df0.g<io.reactivex.disposables.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f60753a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ BatteryPowerSave f60754b;

        j(String str, BatteryPowerSave batteryPowerSave) {
            this.f60753a = str;
            this.f60754b = batteryPowerSave;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(io.reactivex.disposables.b bVar) throws Exception {
            BatterySettingsViewModel.this.f60732d.set(true);
            BatterySettingsViewModel.this.F().postValue(this.f60753a);
            MutableLiveData<Integer> mutableLiveDataK = BatterySettingsViewModel.this.K();
            BatterySettingsViewModel batterySettingsViewModel = BatterySettingsViewModel.this;
            mutableLiveDataK.postValue(batterySettingsViewModel.P(batterySettingsViewModel.f60731c.d0(), this.f60754b));
        }
    }

    public BatterySettingsViewModel(@NonNull Application application) {
        super(application);
        this.f60730b = DeviceModel.CAMERA_C420;
        this.f60732d = new ObservableBoolean(false);
        this.f60733e = new ObservableField<>("");
        this.f60734f = new MutableLiveData<>();
        this.f60735g = true;
        this.f60736i = new ObservableBoolean(false);
        this.f60737k = new ObservableField<>();
        this.f60738o = new ObservableField<>();
    }

    private void A() {
        G().postValue(3);
        J().postValue(getApplication().getResources().getString(R.string.battery_percent, 100));
    }

    @SuppressLint({"CheckResult"})
    private void B(BatteryConfig batteryConfig) {
        if (batteryConfig == null) {
            this.f60731c.R().M0(new b());
        } else if (batteryConfig.getShowOnLiveView() != null) {
            H().postValue(Boolean.valueOf("on".equals(batteryConfig.getShowOnLiveView())));
        }
    }

    @SuppressLint({"CheckResult"})
    private void E(BatteryPowerSave batteryPowerSave) {
        if (batteryPowerSave == null) {
            this.f60731c.S().M0(new d());
            return;
        }
        if (batteryPowerSave.getEnabled() != null) {
            if (CurrentSmartMode.AUTO_MODE.equals(batteryPowerSave.getEnabled())) {
                F().postValue(CurrentSmartMode.AUTO_MODE);
            } else if (OptionSwitch.isOn(batteryPowerSave.getEnabled())) {
                F().postValue("on");
            } else {
                F().postValue("off");
            }
        }
    }

    @SuppressLint({"CheckResult"})
    private void I(BatteryStatus batteryStatus, BatteryPowerSave batteryPowerSave) {
        if (batteryStatus == null) {
            this.f60731c.T().M0(new c(batteryPowerSave));
            return;
        }
        D().postValue(batteryStatus.getBatteryPercent());
        M().postValue(N(batteryStatus, batteryPowerSave));
        K().postValue(P(batteryStatus, batteryPowerSave));
        a0(batteryStatus, batteryPowerSave);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Integer N(BatteryStatus batteryStatus, BatteryPowerSave batteryPowerSave) {
        if (batteryStatus == null) {
            return -1;
        }
        return batteryStatus.getBatteryPercent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Integer P(BatteryStatus batteryStatus, BatteryPowerSave batteryPowerSave) {
        if (batteryStatus == null || batteryPowerSave == null) {
            return 0;
        }
        if (!"NO".equals(batteryStatus.getBatteryCharging())) {
            return 4;
        }
        if (batteryPowerSave.inPowerSaveMode()) {
            return 2;
        }
        if (batteryStatus.getBatteryPercent() == null || !BatteryStatus.isLowBattery(batteryStatus.getBatteryPercent().intValue())) {
            return (batteryStatus.getBatteryPercent() == null || batteryStatus.getBatteryPercent().intValue() <= 60) ? 1 : 0;
        }
        return 3;
    }

    private void R() {
        if (this.f60735g) {
            this.f60733e.set(getApplication().getString(R.string.bat_cam_low_power_mode_tip_common));
        } else {
            this.f60733e.set(getApplication().getString(R.string.bat_cam_low_power_mode_tip_no_spotlight));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            long jV = this.f60731c.V() / 86400;
            String string = jV == 0 ? getApplication().getResources().getString(R.string.common_use_day, "<1") : jV == 1 ? getApplication().getResources().getString(R.string.common_use_day, "1") : getApplication().getResources().getString(R.string.common_use_days, String.format(TimeModel.NUMBER_FORMAT, Long.valueOf(jV)));
            uo.b.c(this.f60729a, (int) jV);
            this.f60737k.set(string);
            this.f60738o.set(String.valueOf(this.f60731c.a0()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean T(BatteryCamMultiInfo batteryCamMultiInfo, Boolean bool) throws Exception {
        if (batteryCamMultiInfo != null) {
            I(batteryCamMultiInfo.getBatteryStatus(), batteryCamMultiInfo.getBatteryPowerSave());
            B(batteryCamMultiInfo.getBatteryConfig());
            E(batteryCamMultiInfo.getBatteryPowerSave());
        }
        if (org.apache.commons.lang.b.d(bool)) {
            long jV = this.f60731c.V() / 86400;
            String string = getApplication().getResources().getString(jV <= 1 ? R.string.common_use_day : R.string.common_use_days, jV == 0 ? "<1" : String.valueOf(jV));
            int iA0 = this.f60731c.a0();
            this.f60737k.set(string);
            this.f60738o.set(String.valueOf(iA0));
            qb0.a.d("BatteryUseTime", this.f60737k + "  " + this.f60738o);
            uo.b.c(this.f60729a, (int) jV);
        }
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U(Throwable th2) throws Exception {
        this.f60734f.postValue(getApplication().getString(R.string.general_failed));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V() throws Exception {
        this.f60732d.set(false);
    }

    private void v(@Nullable Integer num) {
        if (num == null) {
            return;
        }
        G().postValue(1);
        C().postValue(num);
        J().postValue(getApplication().getResources().getString(R.string.battery_percent, num));
    }

    private void w(@Nullable Integer num) {
        if (num == null) {
            return;
        }
        G().postValue(5);
        C().postValue(num);
        J().postValue(getApplication().getResources().getString(R.string.battery_percent, num));
    }

    private void y() {
        G().postValue(4);
        J().postValue("Charging Disabled");
    }

    private void z(@Nullable Integer num) {
        if (num == null) {
            return;
        }
        if (num.intValue() >= 100) {
            A();
            return;
        }
        G().postValue(2);
        C().postValue(num);
        J().postValue(getApplication().getResources().getString(R.string.battery_percent, num));
    }

    public MutableLiveData<Integer> C() {
        return this.f60731c.f65939l;
    }

    public MutableLiveData<Integer> D() {
        return this.f60731c.f65932e;
    }

    public MutableLiveData<String> F() {
        return this.f60731c.f65936i;
    }

    public MutableLiveData<Integer> G() {
        return this.f60731c.f65937j;
    }

    public MutableLiveData<Boolean> H() {
        return this.f60731c.f65935h;
    }

    public MutableLiveData<String> J() {
        return this.f60731c.f65938k;
    }

    public MutableLiveData<Integer> K() {
        return this.f60731c.f65934g;
    }

    public MutableLiveData<String> L() {
        return this.f60734f;
    }

    public MutableLiveData<Integer> M() {
        BatterySettingRepository batterySettingRepository = this.f60731c;
        if (batterySettingRepository == null) {
            return null;
        }
        return batterySettingRepository.f65933f;
    }

    public void O() {
        this.f60731c.U().G(new df0.g() { // from class: sy.d
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f89485a.S((Boolean) obj);
            }
        }).E(new a()).L0();
    }

    public void Q() {
        this.f60732d.set(true);
        this.f60731c.O().s1(this.f60736i.get() ? this.f60731c.U() : q.h0(Boolean.FALSE), new df0.c() { // from class: sy.a
            @Override // df0.c
            public final Object apply(Object obj, Object obj2) {
                return this.f89482a.T((BatteryCamMultiInfo) obj, (Boolean) obj2);
            }
        }).E(new df0.g() { // from class: sy.b
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f89483a.U((Throwable) obj);
            }
        }).A(new df0.a() { // from class: sy.c
            @Override // df0.a
            public final void run() throws Exception {
                this.f89484a.V();
            }
        }).L0();
    }

    public void W() {
        if (this.f60736i.get()) {
            O();
        }
    }

    public void X(String str) {
        this.f60729a = str;
        TPCameraDeviceContext tPCameraDeviceContextY0 = TPIoTClientManager.Y0(str);
        this.f60730b = tPCameraDeviceContextY0.getCameraDevice() == null ? DeviceModel.CAMERA_C420 : DeviceModel.fromValue(tPCameraDeviceContextY0.getCameraDevice().getModel());
        this.f60731c = (BatterySettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(str, BatterySettingRepository.class);
        if (tPCameraDeviceContextY0.getCameraDevice() != null && tPCameraDeviceContextY0.getCameraDevice().getCameraComponent() != null) {
            CameraComponent cameraComponent = tPCameraDeviceContextY0.getCameraDevice().getCameraComponent();
            this.f60735g = cameraComponent.isSupportWhitelampStatusV3();
            this.f60736i.set(cameraComponent.isSupportBatteryV2() && cameraComponent.getSupportBatteryUseTime());
        }
        R();
    }

    public void Y(String str) {
        BatteryPowerSave batteryPowerSave = new BatteryPowerSave();
        batteryPowerSave.setEnabled(str);
        this.f60731c.t0(batteryPowerSave).o(new j(str, batteryPowerSave)).m(new i(F().getValue() != null ? F().getValue() : "on", batteryPowerSave)).k(new h()).C();
    }

    public void Z(boolean z11) {
        BatteryConfig batteryConfig = new BatteryConfig();
        boolean z12 = H().getValue() != null && H().getValue().booleanValue();
        batteryConfig.setShowOnLiveView(z11 ? "on" : "off");
        this.f60731c.s0(batteryConfig).o(new g(z11)).m(new f(z12)).k(new e()).C();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a0(com.tplink.libtapocameranetwork.model.BatteryStatus r6, com.tplink.libtapocameranetwork.model.BatteryPowerSave r7) {
        /*
            r5 = this;
            if (r6 == 0) goto L73
            java.lang.String r0 = r6.getBatteryCharging()
            if (r0 == 0) goto L73
            if (r7 == 0) goto L73
            boolean r7 = r7.inPowerSaveMode()
            java.lang.Integer r0 = r6.getBatteryPercent()
            if (r0 != 0) goto L15
            return
        L15:
            java.lang.String r6 = r6.getBatteryCharging()
            int r1 = r6.hashCode()
            r2 = -1986416409(0xffffffff8999b0e7, float:-3.699977E-33)
            r3 = 2
            r4 = 1
            if (r1 == r2) goto L51
            r2 = 2497(0x9c1, float:3.499E-42)
            if (r1 == r2) goto L47
            r2 = 2209857(0x21b841, float:3.096669E-39)
            if (r1 == r2) goto L3d
            r2 = 77409741(0x49d2dcd, float:3.6952584E-36)
            if (r1 == r2) goto L33
            goto L5b
        L33:
            java.lang.String r1 = "QUICK"
            boolean r6 = r6.equals(r1)
            if (r6 == 0) goto L5b
            r6 = r4
            goto L5c
        L3d:
            java.lang.String r1 = "HALT"
            boolean r6 = r6.equals(r1)
            if (r6 == 0) goto L5b
            r6 = r3
            goto L5c
        L47:
            java.lang.String r1 = "NO"
            boolean r6 = r6.equals(r1)
            if (r6 == 0) goto L5b
            r6 = 3
            goto L5c
        L51:
            java.lang.String r1 = "NORMAL"
            boolean r6 = r6.equals(r1)
            if (r6 == 0) goto L5b
            r6 = 0
            goto L5c
        L5b:
            r6 = -1
        L5c:
            if (r6 == 0) goto L70
            if (r6 == r4) goto L70
            if (r6 == r3) goto L6c
            if (r7 == 0) goto L68
            r5.w(r0)
            goto L73
        L68:
            r5.v(r0)
            goto L73
        L6c:
            r5.y()
            goto L73
        L70:
            r5.z(r0)
        L73:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.viewmodel.ipcamera.setting.battery.BatterySettingsViewModel.a0(com.tplink.libtapocameranetwork.model.BatteryStatus, com.tplink.libtapocameranetwork.model.BatteryPowerSave):void");
    }
}
