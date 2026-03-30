package com.tplink.libtapoiotapi.repository.parent;

import com.tplink.cloud.define.CloudException;
import com.tplink.iot.cloud.bean.thing.common.FirmwareDownloadState;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.bulb.IoTBulbDevice;
import com.tplink.libtapoiotnetwork.bean.common.IoTDataWrapper;
import com.tplink.libtapoiotnetwork.bean.common.IoTResult;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.bean.common.result.ComponentBean;
import com.tplink.libtapoiotnetwork.bean.common.result.DeviceRunningInfoResult;
import com.tplink.libtapoiotnetwork.bean.hub.IoTHubDevice;
import com.tplink.libtapoiotnetwork.bean.lightstrip.IoTLightStripDevice;
import com.tplink.libtapoiotnetwork.bean.plug.IoTPlugDevice;
import com.tplink.libtapoiotnetwork.bean.powerstrip.IoTPowerStripDevice;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.CloudConnectStateResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.InheritInfoParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.QuickSetupDeviceInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.QuickSetupInfoParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.UserNameParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.WirelessScanInfoParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.FwDownloadStatus;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.InheritInfoResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.QuickSetupComponentResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.QuickSetupInfoResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.WirelessScanInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.WirelessScanInfoResult;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public class QuickSetupRepository extends AbstractThingRepository {

    class a implements df0.l<Long, ze0.t<FwDownloadStatus>> {
        a() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<FwDownloadStatus> apply(Long l11) throws Exception {
            return QuickSetupRepository.this.J1();
        }
    }

    class b implements ze0.s<FwDownloadStatus> {
        b() {
        }

        @Override // ze0.s
        public void subscribe(ze0.r<FwDownloadStatus> rVar) throws Exception {
            QuickSetupRepository.this.H1(rVar);
        }
    }

    class c implements df0.g<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ze0.r f67560a;

        c(ze0.r rVar) {
            this.f67560a = rVar;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            this.f67560a.onError(th2);
        }
    }

    class d implements df0.g<FirmwareDownloadState> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ FwDownloadStatus f67562a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ze0.r f67563b;

        d(FwDownloadStatus fwDownloadStatus, ze0.r rVar) {
            this.f67562a = fwDownloadStatus;
            this.f67563b = rVar;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(FirmwareDownloadState firmwareDownloadState) throws Exception {
            if (firmwareDownloadState == null) {
                this.f67562a.setErrorCode(3);
                this.f67563b.onNext(this.f67562a);
                return;
            }
            int status = firmwareDownloadState.getStatus();
            if (status == 1 || status == 2) {
                int downloadProgress = firmwareDownloadState.getDownloadProgress();
                this.f67562a.setErrorCode(4);
                this.f67562a.setDownloadProgress(downloadProgress);
                this.f67563b.onNext(this.f67562a);
                return;
            }
            if (status != 3) {
                this.f67562a.setErrorCode(3);
                this.f67563b.onNext(this.f67562a);
                return;
            }
            int upgradeTime = firmwareDownloadState.getUpgradeTime() + firmwareDownloadState.getRebootTime();
            this.f67562a.setErrorCode(5);
            this.f67562a.setDownloadProgress(100);
            this.f67562a.setInstallTime(upgradeTime);
            this.f67563b.onNext(this.f67562a);
        }
    }

    class e implements df0.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ FwDownloadStatus f67565a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ze0.r f67566b;

        e(FwDownloadStatus fwDownloadStatus, ze0.r rVar) {
            this.f67565a = fwDownloadStatus;
            this.f67566b = rVar;
        }

        @Override // df0.e
        public boolean a() throws Exception {
            boolean z11 = this.f67565a.getErrorCode() == 3 || this.f67565a.getErrorCode() == 5;
            if (z11) {
                this.f67566b.onComplete();
            }
            return z11;
        }
    }

    class f implements df0.l<ne0.b, Boolean> {
        f() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean apply(ne0.b bVar) throws Exception {
            return Boolean.valueOf(bVar.a() == 0);
        }
    }

    class g implements df0.n<Throwable> {
        g() {
        }

        @Override // df0.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean test(Throwable th2) throws Exception {
            if (th2 instanceof CloudException) {
                CloudException cloudException = (CloudException) th2;
                if (-2 == cloudException.getErrCode() && "retry_get_data".equals(cloudException.getMsg())) {
                    return true;
                }
            }
            return false;
        }
    }

    class h implements df0.l<WirelessScanInfoResult, List<WirelessScanInfoBean>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f67570a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ WirelessScanInfoParams f67571b;

        h(List list, WirelessScanInfoParams wirelessScanInfoParams) {
            this.f67570a = list;
            this.f67571b = wirelessScanInfoParams;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<WirelessScanInfoBean> apply(WirelessScanInfoResult wirelessScanInfoResult) throws Exception {
            if (wirelessScanInfoResult == null) {
                throw new CloudException(-1, "");
            }
            int sum = wirelessScanInfoResult.getSum();
            if (sum == 0) {
                return new ArrayList();
            }
            if (this.f67570a.size() >= sum) {
                return this.f67570a;
            }
            List<WirelessScanInfoBean> apList = wirelessScanInfoResult.getApList();
            if (apList != null && !apList.isEmpty()) {
                this.f67570a.addAll(apList);
            }
            if (this.f67570a.size() >= sum) {
                return this.f67570a;
            }
            this.f67571b.setStartIndex(this.f67570a.size());
            throw new CloudException(-2, "retry_get_data");
        }
    }

    class i implements df0.l<IoTResult<QuickSetupInfoResult>, QuickSetupInfoResult> {
        i() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public QuickSetupInfoResult apply(IoTResult<QuickSetupInfoResult> ioTResult) throws Exception {
            return ioTResult.getResult();
        }
    }

    class j implements df0.l<IoTBulbDevice, IoTDataWrapper<LocalIoTBaseDevice>> {
        j() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public IoTDataWrapper<LocalIoTBaseDevice> apply(IoTBulbDevice ioTBulbDevice) throws Exception {
            return new IoTDataWrapper<>(ioTBulbDevice);
        }
    }

    class k implements df0.l<IoTHubDevice, IoTDataWrapper<LocalIoTBaseDevice>> {
        k() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public IoTDataWrapper<LocalIoTBaseDevice> apply(IoTHubDevice ioTHubDevice) throws Exception {
            return new IoTDataWrapper<>(ioTHubDevice);
        }
    }

    class l implements df0.l<IoTPlugDevice, IoTDataWrapper<LocalIoTBaseDevice>> {
        l() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public IoTDataWrapper<LocalIoTBaseDevice> apply(IoTPlugDevice ioTPlugDevice) throws Exception {
            return new IoTDataWrapper<>(ioTPlugDevice);
        }
    }

    class m implements df0.l<List<ComponentBean>, IoTDataWrapper<List<ComponentBean>>> {
        m() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public IoTDataWrapper<List<ComponentBean>> apply(List<ComponentBean> list) throws Exception {
            return new IoTDataWrapper<>(list);
        }
    }

    class n implements df0.l<ThingFirmware, IoTDataWrapper<ThingFirmware>> {
        n() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public IoTDataWrapper<ThingFirmware> apply(ThingFirmware thingFirmware) throws Exception {
            return new IoTDataWrapper<>(thingFirmware);
        }
    }

    public QuickSetupRepository(ThingContext thingContext) {
        super(thingContext, LocalIoTBaseDevice.class, DeviceRunningInfoResult.class);
    }

    private le0.c B1(le0.b bVar) {
        bVar.i((byte) 1);
        bVar.j((byte) 1);
        bVar.g((byte) 3);
        return bVar;
    }

    private ze0.q<List<WirelessScanInfoBean>> E1(WirelessScanInfoParams wirelessScanInfoParams) {
        return P1(wirelessScanInfoParams).i0(new h(new ArrayList(), wirelessScanInfoParams)).B0(new g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H1(ze0.r<FwDownloadStatus> rVar) {
        FwDownloadStatus fwDownloadStatus = new FwDownloadStatus(2);
        rVar.onNext(fwDownloadStatus);
        getFirmwareDownloadState().w0(new e(fwDownloadStatus, rVar)).G(new d(fwDownloadStatus, rVar)).E(new c(rVar)).R0(jf0.a.c()).L0();
    }

    private ze0.q<FwDownloadStatus> I1() {
        return ze0.q.f1(2L, TimeUnit.SECONDS).P(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ze0.q<FwDownloadStatus> J1() {
        return ze0.q.o(new b());
    }

    private ze0.q<WirelessScanInfoResult> P1(WirelessScanInfoParams wirelessScanInfoParams) {
        return postRequest("get_wireless_scan_info", wirelessScanInfoParams, WirelessScanInfoResult.class).o0(bf0.a.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IoTDataWrapper Q1(IoTLightStripDevice ioTLightStripDevice) throws Exception {
        return new IoTDataWrapper(ioTLightStripDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IoTDataWrapper R1(IoTWiFiSwitchDevice ioTWiFiSwitchDevice) throws Exception {
        return new IoTDataWrapper(ioTWiFiSwitchDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IoTDataWrapper S1(IoTPowerStripDevice ioTPowerStripDevice) throws Exception {
        return new IoTDataWrapper(ioTPowerStripDevice);
    }

    public void C1() {
        getIoTClient().m();
    }

    public ze0.q<List<WirelessScanInfoBean>> D1() {
        return E1(new WirelessScanInfoParams(0));
    }

    public ze0.q<CloudConnectStateResult> F1() {
        return postRequest("get_connect_cloud_state", CloudConnectStateResult.class);
    }

    public ze0.q<IoTDataWrapper<List<ComponentBean>>> G1() {
        return getComponentNegotiation().R0(jf0.a.c()).i0(new m()).t0(new IoTDataWrapper());
    }

    public ze0.q<InheritInfoResult> K1() {
        return postRequest("get_inherit_info", InheritInfoResult.class);
    }

    public ze0.q<InheritInfoResult> L1(UserNameParams userNameParams) {
        return postRequest("get_inherit_info", userNameParams, InheritInfoResult.class);
    }

    public ze0.q<IoTDataWrapper<LocalIoTBaseDevice>> M1() {
        return ((ThingContext) this.mThingContext).getIoTDevice() != null ? ((ThingContext) this.mThingContext).getIoTDevice().isTapoBulb() ? ((ThingContext) this.mThingContext).getIoTDevice().isTapoLightStrip() ? getDeviceInfo(IoTLightStripDevice.class).i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.r8
            @Override // df0.l
            public final Object apply(Object obj) {
                return QuickSetupRepository.Q1((IoTLightStripDevice) obj);
            }
        }).t0(new IoTDataWrapper()) : getDeviceInfo(IoTBulbDevice.class).i0(new j()).t0(new IoTDataWrapper()) : ((ThingContext) this.mThingContext).getIoTDevice().isTapoProtocolHub() ? getDeviceInfo(IoTHubDevice.class).i0(new k()).t0(new IoTDataWrapper()) : ((ThingContext) this.mThingContext).getIoTDevice().isTapoProtocolSwitch() ? getDeviceInfo(IoTWiFiSwitchDevice.class).i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.s8
            @Override // df0.l
            public final Object apply(Object obj) {
                return QuickSetupRepository.R1((IoTWiFiSwitchDevice) obj);
            }
        }).t0(new IoTDataWrapper()) : ((ThingContext) this.mThingContext).getIoTDevice().isTapoPowerStrip() ? getDeviceInfo(IoTPowerStripDevice.class).i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.t8
            @Override // df0.l
            public final Object apply(Object obj) {
                return QuickSetupRepository.S1((IoTPowerStripDevice) obj);
            }
        }).t0(new IoTDataWrapper()) : getDeviceInfo(IoTPlugDevice.class).i0(new l()).t0(new IoTDataWrapper()) : ze0.q.h0(new IoTDataWrapper());
    }

    public ze0.q<IoTDataWrapper<ThingFirmware>> N1() {
        return getFirmwareLatestInfo().i0(new n()).t0(new IoTDataWrapper());
    }

    public ze0.q<QuickSetupComponentResult> O1() {
        return postRequest("qs_component_nego", QuickSetupComponentResult.class).o0(bf0.a.a());
    }

    public ze0.q<Boolean> T1(le0.b bVar) {
        return getIoTClient().v(B1(bVar)).i0(new f()).R0(jf0.a.c());
    }

    public ze0.a U1(InheritInfoParams inheritInfoParams) {
        return postRequest("set_inherit_info", inheritInfoParams, Boolean.class).b0();
    }

    public ze0.a V1(QuickSetupDeviceInfoBean quickSetupDeviceInfoBean, int i11) {
        return setQsDeviceInfo(quickSetupDeviceInfoBean, i11).u(bf0.a.a());
    }

    public ze0.q<QuickSetupInfoResult> W1(QuickSetupInfoParams quickSetupInfoParams) {
        return getIoTClient().x("", "set_qs_info", quickSetupInfoParams, QuickSetupInfoResult.class, 70L).i0(new i()).o0(bf0.a.a());
    }

    @Override // com.tplink.libtapoiotapi.repository.base.ThingBaseRepository
    public boolean isBLETMPAvailable() {
        g30.b ioTClient = getIoTClient();
        return ioTClient != null && ioTClient.r();
    }

    @Override // com.tplink.libtapoiotapi.repository.base.ThingBaseRepository
    public boolean isHttpTMPAvailable() {
        g30.b ioTClient = getIoTClient();
        return ioTClient != null && ioTClient.s();
    }

    @Override // com.tplink.libtapoiotapi.repository.parent.AbstractThingRepository, com.tplink.libtapoiotapi.repository.base.ThingBaseRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.IoTBaseRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.b
    protected void onCleared() {
        getIoTClient().l();
        super.onCleared();
    }

    public ze0.q<FwDownloadStatus> startFirmwareDownload() {
        return upgradeThingFirmware().d(I1());
    }
}
