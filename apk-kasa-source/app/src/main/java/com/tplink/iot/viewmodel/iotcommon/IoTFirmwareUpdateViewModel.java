package com.tplink.iot.viewmodel.iotcommon;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.Utils.n0;
import com.tplink.iot.cloud.bean.thing.common.FirmwareDownloadState;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.viewmodel.iotcommon.IoTFirmwareUpdateViewModel;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libcloud.utils.SingleLiveEvent;
import com.tplink.libtapocameraapi.repo.FirmwareRepository;
import com.tplink.libtapocameranetwork.model.LatestFirmwareInfo;
import com.tplink.libtapoiotapi.repository.base.ThingBaseRepository;
import com.tplink.libtapoiotapi.repository.child.AbstractSubThingRepository;
import com.tplink.libtapoiotapi.repository.parent.AbstractThingRepository;
import com.tplink.libtapoiotapi.repository.parent.HubRepository;
import com.tplink.libtapoiotapi.repository.parent.PlugRepository;
import com.tplink.libtapoiotapi.repository.parent.PowerStripRepository;
import com.tplink.libtapoiotapi.repository.parent.SwitchStripRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.AutoUpdateBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.result.RealTimeBatteryInfoResult;
import df0.g;
import df0.l;
import java.util.List;
import java.util.concurrent.TimeUnit;
import ze0.q;
import zy.n;

/* JADX INFO: loaded from: classes5.dex */
public class IoTFirmwareUpdateViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AbstractThingRepository f58626a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AbstractSubThingRepository f58627b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TPIoTClientManager f58628c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MediatorLiveData<FirmwareDownloadState> f58629d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SingleLiveEvent<Boolean> f58630e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private SingleLiveEvent<Integer> f58631f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ObservableBoolean f58632g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private MediatorLiveData<Boolean> f58633i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f58634k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f58635o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final MutableLiveData<n<RealTimeBatteryInfoResult>> f58636p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final MutableLiveData<p20.a<Integer>> f58637q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final BaseALIoTDevice f58638r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f58639s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private FirmwareDownloadState f58640v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final MutableLiveData<p20.a<Boolean>> f58641w;

    class a implements g<Throwable> {
        a() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            qb0.a.q("FirmwareUpdate", "doInitCheck error");
            IoTFirmwareUpdateViewModel.this.f58631f.postValue(7);
        }
    }

    class b implements df0.c<ThingFirmware, FirmwareDownloadState, Boolean> {
        b() {
        }

        @Override // df0.c
        @NonNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean apply(@NonNull ThingFirmware thingFirmware, @NonNull FirmwareDownloadState firmwareDownloadState) throws Exception {
            qb0.a.q("FirmwareUpdate", "doInitCheck apply: " + thingFirmware.isNeedToUpgrade() + SSLClient.WHITE_SPACE + firmwareDownloadState.getUpgradeTime() + SSLClient.WHITE_SPACE + thingFirmware.getFwVer());
            if (thingFirmware.isNeedToUpgrade()) {
                int status = firmwareDownloadState.getStatus();
                if (status == -1001 || status == -1002 || status == -1004) {
                    status = 0;
                    IoTFirmwareUpdateViewModel.this.u0(status);
                    IoTFirmwareUpdateViewModel.this.f58629d.postValue(firmwareDownloadState);
                } else {
                    if (status == 3) {
                        if (IoTFirmwareUpdateViewModel.this.f58632g.get() && firmwareDownloadState.isAutoUpgrade()) {
                            IoTFirmwareUpdateViewModel.this.f58639s = true;
                            IoTFirmwareUpdateViewModel ioTFirmwareUpdateViewModel = IoTFirmwareUpdateViewModel.this;
                            ioTFirmwareUpdateViewModel.f58640v = ioTFirmwareUpdateViewModel.J(firmwareDownloadState);
                            IoTFirmwareUpdateViewModel.this.f58641w.postValue(new p20.a(Boolean.TRUE));
                        }
                        firmwareDownloadState.setStatus(0);
                        status = 0;
                    }
                    IoTFirmwareUpdateViewModel.this.u0(status);
                    IoTFirmwareUpdateViewModel.this.f58629d.postValue(firmwareDownloadState);
                }
            } else {
                IoTFirmwareUpdateViewModel.this.f58631f.postValue(7);
            }
            return Boolean.TRUE;
        }
    }

    class c implements df0.a {
        c() {
        }

        @Override // df0.a
        public void run() throws Exception {
            IoTFirmwareUpdateViewModel.this.f58630e.postValue(Boolean.TRUE);
        }
    }

    class d implements g<Throwable> {
        d() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            if (n0.d(th2)) {
                n0.f();
            }
            IoTFirmwareUpdateViewModel.this.f58630e.postValue(Boolean.FALSE);
        }
    }

    class e implements g<Throwable> {
        e() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            IoTFirmwareUpdateViewModel.this.u0(FirmwareDownloadState.UPGRADE_STATE_DOWNLOAD_FAIL);
            FirmwareDownloadState firmwareDownloadState = new FirmwareDownloadState();
            firmwareDownloadState.setStatus(FirmwareDownloadState.UPGRADE_STATE_DOWNLOAD_FAIL);
            IoTFirmwareUpdateViewModel.this.f58629d.postValue(firmwareDownloadState);
        }
    }

    class f implements g<FirmwareDownloadState> {
        f() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(FirmwareDownloadState firmwareDownloadState) throws Exception {
            IoTFirmwareUpdateViewModel.this.u0(firmwareDownloadState.getStatus());
            IoTFirmwareUpdateViewModel.this.f58629d.postValue(firmwareDownloadState);
        }
    }

    public IoTFirmwareUpdateViewModel(@NonNull Application application, ThingContext thingContext) {
        super(application);
        this.f58629d = new MediatorLiveData<>();
        this.f58630e = new SingleLiveEvent<>();
        this.f58631f = new SingleLiveEvent<>();
        this.f58632g = new ObservableBoolean(false);
        this.f58633i = new MediatorLiveData<>();
        this.f58634k = false;
        this.f58635o = false;
        this.f58636p = new MutableLiveData<>();
        this.f58637q = new MutableLiveData<>();
        this.f58639s = false;
        this.f58640v = null;
        this.f58641w = new MutableLiveData<>();
        this.f58638r = thingContext.getIoTDevice();
        this.f58628c = (TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class);
        ThingBaseRepository thingBaseRepositoryJ = c30.b.j(thingContext);
        if (thingBaseRepositoryJ instanceof AbstractThingRepository) {
            this.f58626a = (AbstractThingRepository) thingBaseRepositoryJ;
        } else if (thingBaseRepositoryJ instanceof AbstractSubThingRepository) {
            this.f58627b = (AbstractSubThingRepository) thingBaseRepositoryJ;
        } else {
            this.f58626a = (AbstractThingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(thingContext, PlugRepository.class);
        }
        if (thingContext.getIoTDevice() != null) {
            this.f58634k = thingContext.getIoTDevice().isSubDevice();
        }
        if (thingContext.getIoTDevice() != null && thingContext.getIoTDevice().getLocalIoTDevice() != null) {
            LocalIoTBaseDevice localIoTDevice = thingContext.getIoTDevice().getLocalIoTDevice();
            this.f58632g.set(localIoTDevice.getComponentVersion(EnumIoTComponent.FIRMWARE) >= 2);
            this.f58635o = localIoTDevice.isSupportComponent(EnumIoTComponent.BATTERY_DETECT);
        }
        LiveData<AutoUpdateBean> mutableLiveData = new MutableLiveData<>();
        AbstractThingRepository abstractThingRepository = this.f58626a;
        if (abstractThingRepository != null) {
            mutableLiveData = abstractThingRepository.getAutoUpdateInfoLiveData();
        } else {
            AbstractSubThingRepository abstractSubThingRepository = this.f58627b;
            if (abstractSubThingRepository != null) {
                mutableLiveData = abstractSubThingRepository.getAutoUpdateInfoLiveData();
            }
        }
        this.f58633i.addSource(mutableLiveData, new Observer() { // from class: oy.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f86087a.q0((AutoUpdateBean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public FirmwareDownloadState J(FirmwareDownloadState firmwareDownloadState) {
        FirmwareDownloadState firmwareDownloadState2 = new FirmwareDownloadState();
        firmwareDownloadState2.setStatus(firmwareDownloadState.getStatus());
        firmwareDownloadState2.setDownloadProgress(firmwareDownloadState.getDownloadProgress());
        firmwareDownloadState2.setRebootTime(firmwareDownloadState.getRebootTime());
        firmwareDownloadState2.setUpgradeTime(firmwareDownloadState.getUpgradeTime());
        firmwareDownloadState2.setAutoUpgrade(firmwareDownloadState.isAutoUpgrade());
        return firmwareDownloadState2;
    }

    private q<Boolean> L() {
        AbstractThingRepository abstractThingRepository;
        return (!this.f58632g.get() || (abstractThingRepository = this.f58626a) == null) ? q.h0(Boolean.TRUE) : abstractThingRepository.getThingAutoUpdateInfo().i0(new l() { // from class: oy.e
            @Override // df0.l
            public final Object apply(Object obj) {
                return IoTFirmwareUpdateViewModel.p0((AutoUpdateBean) obj);
            }
        });
    }

    private q<FirmwareDownloadState> N() {
        AbstractThingRepository abstractThingRepository = this.f58626a;
        if (abstractThingRepository != null) {
            return abstractThingRepository.getFirmwareDownloadState();
        }
        AbstractSubThingRepository abstractSubThingRepository = this.f58627b;
        return abstractSubThingRepository != null ? abstractSubThingRepository.getFirmwareDownloadState() : q.K();
    }

    private q<ThingFirmware> O() {
        AbstractThingRepository abstractThingRepository = this.f58626a;
        if (abstractThingRepository != null) {
            return abstractThingRepository.getFirmwareLatestInfo();
        }
        AbstractSubThingRepository abstractSubThingRepository = this.f58627b;
        return abstractSubThingRepository != null ? abstractSubThingRepository.getFirmwareLatestInfo() : q.K();
    }

    private int Y(boolean z11, boolean z12) {
        if (z11) {
            return z12 ? 1 : 0;
        }
        return 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i0(LatestFirmwareInfo latestFirmwareInfo) throws Exception {
        this.f58637q.postValue(new p20.a<>(Integer.valueOf(Y(true, latestFirmwareInfo.needToUpgrade()))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j0(Throwable th2) throws Exception {
        this.f58637q.postValue(new p20.a<>(Integer.valueOf(Y(false, false))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k0(ThingFirmware thingFirmware) throws Exception {
        this.f58637q.postValue(new p20.a<>(Integer.valueOf(Y(true, thingFirmware.isNeedToUpgrade()))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l0(Throwable th2) throws Exception {
        this.f58637q.postValue(new p20.a<>(Integer.valueOf(Y(false, false))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m0(io.reactivex.disposables.b bVar) throws Exception {
        this.f58636p.postValue(new n<>(10, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n0(Throwable th2) throws Exception {
        this.f58636p.postValue(new n<>(30, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o0(RealTimeBatteryInfoResult realTimeBatteryInfoResult) throws Exception {
        this.f58636p.postValue(new n<>(20, realTimeBatteryInfoResult));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean p0(AutoUpdateBean autoUpdateBean) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q0(AutoUpdateBean autoUpdateBean) {
        if (autoUpdateBean != null) {
            this.f58633i.postValue(Boolean.valueOf(autoUpdateBean.isEnable()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u0(int i11) {
        if (i11 == 0) {
            this.f58631f.postValue(2);
        }
        if (i11 == 1 || i11 == 2) {
            this.f58631f.postValue(3);
            return;
        }
        if (i11 == 3) {
            this.f58631f.postValue(5);
            return;
        }
        if (i11 == 4) {
            this.f58631f.postValue(8);
            return;
        }
        switch (i11) {
            case FirmwareDownloadState.UPGRADE_STATE_LOW_BATTERY /* -1004 */:
                this.f58631f.postValue(10);
                break;
            case FirmwareDownloadState.UPGRADE_STATE_TRANSFER_FAIL /* -1003 */:
                this.f58631f.postValue(9);
                break;
            case FirmwareDownloadState.UPGRADE_STATE_CHECK_FAIL /* -1002 */:
                this.f58631f.postValue(6);
                break;
            case FirmwareDownloadState.UPGRADE_STATE_DOWNLOAD_FAIL /* -1001 */:
                this.f58631f.postValue(4);
                break;
        }
    }

    private ze0.a v0() {
        AbstractThingRepository abstractThingRepository = this.f58626a;
        if (abstractThingRepository != null) {
            return abstractThingRepository.upgradeThingFirmware();
        }
        AbstractSubThingRepository abstractSubThingRepository = this.f58627b;
        return abstractSubThingRepository != null ? abstractSubThingRepository.upgradeThingFirmware() : ze0.a.e();
    }

    public q<FirmwareDownloadState> G() {
        AbstractThingRepository abstractThingRepository = this.f58626a;
        if (abstractThingRepository != null) {
            return abstractThingRepository.checkFirmwareDownloadState();
        }
        AbstractSubThingRepository abstractSubThingRepository = this.f58627b;
        return abstractSubThingRepository != null ? abstractSubThingRepository.checkFirmwareDownloadState() : q.K();
    }

    public void H() {
        BaseALIoTDevice baseALIoTDevice = this.f58638r;
        if (baseALIoTDevice == null || !baseALIoTDevice.isSubDevice()) {
            this.f58637q.postValue(new p20.a<>(Integer.valueOf(Y(false, false))));
            return;
        }
        BaseALIoTDevice baseALIoTDeviceS1 = this.f58628c.s1(this.f58638r.getParentDeviceIDMD5());
        if (baseALIoTDeviceS1 == null || !baseALIoTDeviceS1.isHub()) {
            this.f58637q.postValue(new p20.a<>(Integer.valueOf(Y(false, false))));
        } else if (baseALIoTDeviceS1.isCameraHub()) {
            ((FirmwareRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(baseALIoTDeviceS1.getDeviceIdMD5(), FirmwareRepository.class)).T().G(new g() { // from class: oy.a
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f86083a.i0((LatestFirmwareInfo) obj);
                }
            }).E(new g() { // from class: oy.b
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f86084a.j0((Throwable) obj);
                }
            }).L0();
        } else {
            ((HubRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(baseALIoTDeviceS1.getDeviceIdMD5(), HubRepository.class)).getFirmwareLatestInfo().G(new g() { // from class: oy.c
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f86085a.k0((ThingFirmware) obj);
                }
            }).E(new g() { // from class: oy.d
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f86086a.l0((Throwable) obj);
                }
            }).L0();
        }
    }

    public void I() {
        qb0.a.q("FirmwareUpdate", "checkRealTimeBatteryInfo");
        AbstractSubThingRepository abstractSubThingRepository = this.f58627b;
        (abstractSubThingRepository != null ? abstractSubThingRepository.H1() : q.h0(new RealTimeBatteryInfoResult())).H(new g() { // from class: oy.g
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f86088a.m0((io.reactivex.disposables.b) obj);
            }
        }).E(new g() { // from class: oy.h
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f86089a.n0((Throwable) obj);
            }
        }).G(new g() { // from class: oy.i
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f86090a.o0((RealTimeBatteryInfoResult) obj);
            }
        }).L0();
    }

    public void K() {
        q.m1(O(), G(), new b()).c1(30L, TimeUnit.SECONDS).E(new a()).L0();
        L().L0();
    }

    public LiveData<Boolean> M() {
        return this.f58633i;
    }

    public String P() {
        BaseALIoTDevice baseALIoTDevice = this.f58638r;
        return baseALIoTDevice != null ? baseALIoTDevice.getDeviceModel() : "";
    }

    public String Q(Context context) {
        BaseALIoTDevice baseALIoTDevice = this.f58638r;
        if (baseALIoTDevice == null) {
            return "";
        }
        int i11 = 0;
        if (baseALIoTDevice.isTapoPowerStrip() && (this.f58626a instanceof PowerStripRepository)) {
            StringBuilder sb2 = new StringBuilder();
            List<BaseALIoTDevice> value = ((PowerStripRepository) this.f58626a).G1().getValue();
            if (value != null && !value.isEmpty()) {
                while (i11 < value.size()) {
                    sb2.append(com.tplink.iot.Utils.iot.q.h(context, value.get(i11).getDeviceType(), value.get(i11).getDeviceName(), value.get(i11).getDeviceModel()));
                    sb2.append(i11 == value.size() + (-1) ? "" : '\n');
                    i11++;
                }
                return sb2.toString();
            }
        } else if (baseALIoTDevice.isTapoSwitchStrip() && (this.f58626a instanceof SwitchStripRepository)) {
            StringBuilder sb3 = new StringBuilder();
            List<BaseALIoTDevice> value2 = ((SwitchStripRepository) this.f58626a).O1().getValue();
            if (value2 != null && !value2.isEmpty()) {
                while (i11 < value2.size()) {
                    sb3.append(com.tplink.iot.Utils.iot.q.h(context, value2.get(i11).getDeviceType(), value2.get(i11).getDeviceName(), value2.get(i11).getDeviceModel()));
                    sb3.append(i11 == value2.size() + (-1) ? "" : '\n');
                    i11++;
                }
                return sb3.toString();
            }
        }
        return com.tplink.iot.Utils.iot.q.h(context, baseALIoTDevice.getDeviceType(), baseALIoTDevice.getDeviceName(), baseALIoTDevice.getDeviceModel());
    }

    public void R() {
        AbstractThingRepository abstractThingRepository = this.f58626a;
        if (abstractThingRepository != null) {
            abstractThingRepository.getDeviceRunningInfoAfterUpdated().L0();
            return;
        }
        AbstractSubThingRepository abstractSubThingRepository = this.f58627b;
        if (abstractSubThingRepository != null) {
            abstractSubThingRepository.getDeviceRunningInfoAfterUpdated().L0();
        }
    }

    public LiveData<FirmwareDownloadState> S() {
        return this.f58629d;
    }

    public void T() {
        N().o0(bf0.a.a()).G(new f()).E(new e()).L0();
    }

    @Nullable
    public FirmwareDownloadState U() {
        return this.f58640v;
    }

    public void V() {
        AbstractThingRepository abstractThingRepository = this.f58626a;
        if (abstractThingRepository != null) {
            abstractThingRepository.getFirmwareLatestInfo().L0();
            return;
        }
        AbstractSubThingRepository abstractSubThingRepository = this.f58627b;
        if (abstractSubThingRepository != null) {
            abstractSubThingRepository.getFirmwareLatestInfo().L0();
        }
    }

    public LiveData<ThingFirmware> W() {
        AbstractThingRepository abstractThingRepository = this.f58626a;
        if (abstractThingRepository != null) {
            return abstractThingRepository.getFirmwareLatestInfoData();
        }
        AbstractSubThingRepository abstractSubThingRepository = this.f58627b;
        return abstractSubThingRepository != null ? abstractSubThingRepository.C1() : new MutableLiveData();
    }

    public SingleLiveEvent<Integer> X() {
        return this.f58631f;
    }

    public MutableLiveData<p20.a<Integer>> Z() {
        return this.f58637q;
    }

    public MutableLiveData<p20.a<Boolean>> a0() {
        return this.f58641w;
    }

    public String b0(Context context) {
        BaseALIoTDevice baseALIoTDevice = this.f58638r;
        return baseALIoTDevice != null ? com.tplink.iot.Utils.iot.q.e(context, baseALIoTDevice) : "";
    }

    public MutableLiveData<n<RealTimeBatteryInfoResult>> c0() {
        return this.f58636p;
    }

    public SingleLiveEvent<Boolean> d0() {
        return this.f58630e;
    }

    public boolean e0(String str) {
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(str);
        return baseALIoTDeviceW0 != null && baseALIoTDeviceW0.isCameraHub();
    }

    public boolean f0() {
        return this.f58639s;
    }

    public boolean g0() {
        BaseALIoTDevice baseALIoTDevice = this.f58638r;
        return baseALIoTDevice != null && (baseALIoTDevice.isTapoProtocolEnergy() || this.f58638r.isTapoProtocolHub());
    }

    public BaseALIoTDevice getBaseALIoTDevice() {
        return this.f58638r;
    }

    public boolean h0() {
        BaseALIoTDevice baseALIoTDevice = this.f58638r;
        return baseALIoTDevice != null && baseALIoTDevice.isTapoSensor();
    }

    public void r0() {
        AbstractThingRepository abstractThingRepository = this.f58626a;
        if (abstractThingRepository != null) {
            abstractThingRepository.modifyFirmwareLatestInfo(false);
            return;
        }
        AbstractSubThingRepository abstractSubThingRepository = this.f58627b;
        if (abstractSubThingRepository != null) {
            abstractSubThingRepository.modifyFirmwareLatestInfo(false);
        }
    }

    @SuppressLint({"CheckResult"})
    public void s0() {
        v0().u(bf0.a.a()).y(1L).E(new c(), new d());
    }

    public ze0.a t0() {
        return v0().y(1L);
    }
}
