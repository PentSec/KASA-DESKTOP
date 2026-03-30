package com.tplink.libtpnetwork.robotnetwork.net.repo;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import com.tplink.cloud.define.CloudException;
import com.tplink.iot.cloud.bean.thing.common.FirmwareDownloadState;
import com.tplink.iot.cloud.bean.thing.common.ThingSetting;
import com.tplink.libtapoiotnetwork.bean.common.IoTDataWrapper;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.InheritInfoParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.QuickSetupDeviceInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.QuickSetupInfoParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.UserNameParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.WirelessScanInfoParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.FwDownloadStatus;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.InheritInfoResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.QuickSetupInfoResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.WirelessScanInfoBean;
import com.tplink.libtpnetwork.robotnetwork.TPRobotDeviceContext;
import com.tplink.libtpnetwork.robotnetwork.datamodel.Method;
import com.tplink.libtpnetwork.robotnetwork.datamodel.Request;
import com.tplink.libtpnetwork.robotnetwork.datamodel.Response;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotComponent;
import com.tplink.libtpnetwork.robotnetwork.datamodel.WirelessScanInfoResult;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public class RobotSetupRepository extends RobotRepository {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final MediatorLiveData<RobotComponent> f70824o;

    class a implements df0.l<List<WirelessScanInfoBean>, WirelessScanInfoResult> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ WirelessScanInfoResult f70825a;

        a(WirelessScanInfoResult wirelessScanInfoResult) {
            this.f70825a = wirelessScanInfoResult;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public WirelessScanInfoResult apply(@NonNull List<WirelessScanInfoBean> list) throws Exception {
            this.f70825a.setApList(list);
            return this.f70825a;
        }
    }

    class b implements df0.n<Throwable> {
        b() {
        }

        @Override // df0.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean test(@NonNull Throwable th2) throws Exception {
            if (th2 instanceof CloudException) {
                CloudException cloudException = (CloudException) th2;
                if (-2 == cloudException.getErrCode() && "retry_get_data".equals(cloudException.getMsg())) {
                    return true;
                }
            }
            return false;
        }
    }

    class c implements df0.l<WirelessScanInfoResult, List<WirelessScanInfoBean>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ WirelessScanInfoResult f70828a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f70829b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ WirelessScanInfoParams f70830c;

        c(WirelessScanInfoResult wirelessScanInfoResult, List list, WirelessScanInfoParams wirelessScanInfoParams) {
            this.f70828a = wirelessScanInfoResult;
            this.f70829b = list;
            this.f70830c = wirelessScanInfoParams;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<WirelessScanInfoBean> apply(@NonNull WirelessScanInfoResult wirelessScanInfoResult) throws Exception {
            int sum = wirelessScanInfoResult.getSum();
            this.f70828a.setSum(sum);
            this.f70828a.setWepSupported(wirelessScanInfoResult.getWepSupported());
            if (sum == 0) {
                return new ArrayList();
            }
            if (this.f70829b.size() >= sum) {
                return this.f70829b;
            }
            List<WirelessScanInfoBean> apList = wirelessScanInfoResult.getApList();
            if (apList != null && !apList.isEmpty()) {
                this.f70829b.addAll(apList);
            }
            if (this.f70829b.size() >= sum) {
                return this.f70829b;
            }
            this.f70830c.setStartIndex(this.f70829b.size());
            throw new CloudException(-2, "retry_get_data");
        }
    }

    class d implements df0.l<ne0.b, Boolean> {
        d() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean apply(ne0.b bVar) throws Exception {
            return Boolean.valueOf(bVar.a() == 0);
        }
    }

    class e implements df0.l<Long, ze0.t<FwDownloadStatus>> {
        e() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<FwDownloadStatus> apply(Long l11) throws Exception {
            return RobotSetupRepository.this.k2();
        }
    }

    class f implements ze0.s<FwDownloadStatus> {
        f() {
        }

        @Override // ze0.s
        public void subscribe(ze0.r<FwDownloadStatus> rVar) throws Exception {
            RobotSetupRepository.this.i2(rVar);
        }
    }

    class g implements df0.g<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ze0.r f70835a;

        g(ze0.r rVar) {
            this.f70835a = rVar;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            this.f70835a.onError(th2);
        }
    }

    class h implements df0.g<FirmwareDownloadState> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ FwDownloadStatus f70837a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ze0.r f70838b;

        h(FwDownloadStatus fwDownloadStatus, ze0.r rVar) {
            this.f70837a = fwDownloadStatus;
            this.f70838b = rVar;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(FirmwareDownloadState firmwareDownloadState) throws Exception {
            if (firmwareDownloadState == null) {
                this.f70837a.setErrorCode(3);
                this.f70838b.onNext(this.f70837a);
                return;
            }
            int status = firmwareDownloadState.getStatus();
            if (status == 1 || status == 2) {
                int downloadProgress = firmwareDownloadState.getDownloadProgress();
                this.f70837a.setErrorCode(4);
                this.f70837a.setDownloadProgress(downloadProgress);
                this.f70838b.onNext(this.f70837a);
                return;
            }
            if (status != 3) {
                this.f70837a.setErrorCode(3);
                this.f70838b.onNext(this.f70837a);
                return;
            }
            int upgradeTime = firmwareDownloadState.getUpgradeTime() + firmwareDownloadState.getRebootTime();
            this.f70837a.setErrorCode(5);
            this.f70837a.setDownloadProgress(100);
            this.f70837a.setInstallTime(upgradeTime);
            this.f70838b.onNext(this.f70837a);
        }
    }

    class i implements df0.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ FwDownloadStatus f70840a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ze0.r f70841b;

        i(FwDownloadStatus fwDownloadStatus, ze0.r rVar) {
            this.f70840a = fwDownloadStatus;
            this.f70841b = rVar;
        }

        @Override // df0.e
        public boolean a() throws Exception {
            boolean z11 = this.f70840a.getErrorCode() == 3 || this.f70840a.getErrorCode() == 5;
            if (z11) {
                this.f70841b.onComplete();
            }
            return z11;
        }
    }

    public RobotSetupRepository(TPRobotDeviceContext tPRobotDeviceContext) {
        super(tPRobotDeviceContext);
        this.f70824o = new MediatorLiveData<>();
    }

    private le0.c f2(le0.b bVar) {
        bVar.i((byte) 1);
        bVar.j((byte) 1);
        bVar.g((byte) 3);
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i2(ze0.r<FwDownloadStatus> rVar) {
        FwDownloadStatus fwDownloadStatus = new FwDownloadStatus(2);
        rVar.onNext(fwDownloadStatus);
        getFirmwareDownloadState().w0(new i(fwDownloadStatus, rVar)).G(new h(fwDownloadStatus, rVar)).E(new g(rVar)).R0(jf0.a.c()).L0();
    }

    private ze0.q<FwDownloadStatus> j2() {
        return ze0.q.f1(2L, TimeUnit.SECONDS).P(new e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ze0.q<FwDownloadStatus> k2() {
        return ze0.q.o(new f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean p2(Response response) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q2(RobotComponent robotComponent) throws Exception {
        this.f70824o.postValue(robotComponent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean r2(Response response) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean s2(Response response) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean t2(Response response) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.e u2(QuickSetupDeviceInfoBean quickSetupDeviceInfoBean, Throwable th2) throws Exception {
        if (!tryRemote(th2)) {
            return ze0.a.p(th2);
        }
        ThingSetting thingSetting = new ThingSetting();
        thingSetting.setNickname(quickSetupDeviceInfoBean.getNickname());
        thingSetting.setAvatarUrl(quickSetupDeviceInfoBean.getAvatar());
        return this.f70843b.v1(((TPRobotDeviceContext) this.mThingContext).getThingUrl(), ((TPRobotDeviceContext) this.mThingContext).getThingName(), thingSetting);
    }

    public ze0.a closeDeviceBLE() {
        Request request = new Request(Method.CLOSE_DEVICE_BLE, (Object) null);
        return q0(request, Void.class, null).k(e90.g.k(request)).i0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.t6
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotSetupRepository.p2((Response) obj);
            }
        }).b0().G(jf0.a.c()).u(bf0.a.a());
    }

    public void g2() {
        this.f70751a.j();
    }

    public ze0.q<IoTDataWrapper<RobotComponent>> h2() {
        return getComponentNegotiation().G(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.v6
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f71064a.q2((RobotComponent) obj);
            }
        }).i0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.w6
            @Override // df0.l
            public final Object apply(Object obj) {
                return new IoTDataWrapper((RobotComponent) obj);
            }
        });
    }

    public ze0.a hearBeat() {
        Request request = new Request(Method.HEART_BEAT, (Object) null);
        return q0(request, Void.class, null).k(e90.g.k(request)).i0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.u6
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotSetupRepository.r2((Response) obj);
            }
        }).b0().G(jf0.a.c()).u(bf0.a.a());
    }

    public boolean isBLETMPAvailable() {
        x80.e eVar = this.f70751a;
        return eVar != null && eVar.o();
    }

    public ze0.q<InheritInfoResult> l2(UserNameParams userNameParams) {
        return q0(new Request(Method.GET_INHERIT_INFO, userNameParams), InheritInfoResult.class, null).k(e90.g.g()).R0(jf0.a.c()).o0(bf0.a.a());
    }

    public ze0.q<RobotComponent> m2() {
        return q0(new Request(Method.GET_QS_COMPONENT_LIST, (Object) null), RobotComponent.class, null).k(e90.g.g()).R0(jf0.a.c()).o0(bf0.a.a());
    }

    public LiveData<RobotComponent> n2() {
        return this.f70824o;
    }

    public ze0.q<WirelessScanInfoResult> o2(WirelessScanInfoParams wirelessScanInfoParams) {
        WirelessScanInfoResult wirelessScanInfoResult = new WirelessScanInfoResult();
        return q0(new Request(Method.SCAN_AP_LIST, wirelessScanInfoParams), WirelessScanInfoResult.class, null).k(e90.g.g()).R0(jf0.a.c()).o0(bf0.a.a()).i0(new c(wirelessScanInfoResult, new ArrayList(), wirelessScanInfoParams)).B0(new b()).i0(new a(wirelessScanInfoResult));
    }

    @Override // com.tplink.libtpnetwork.robotnetwork.net.repo.RobotThingBaseRepository, com.tplink.libtpnetwork.robotnetwork.net.repo.RobotBaseRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.b
    protected void onCleared() {
        super.onCleared();
    }

    public ze0.q<FwDownloadStatus> startFirmwareDownload() {
        return upgradeThingFirmware().d(j2());
    }

    public ze0.q<Boolean> v2(le0.b bVar) {
        return this.f70751a.u(f2(bVar)).i0(new d()).R0(jf0.a.c());
    }

    public ze0.q<Boolean> w2(InheritInfoParams inheritInfoParams) {
        Request request = new Request(Method.SET_INHERIT_INFO, inheritInfoParams);
        return q0(request, Void.class, null).k(e90.g.k(request)).i0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.x6
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotSetupRepository.s2((Response) obj);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a());
    }

    public ze0.a x2(final QuickSetupDeviceInfoBean quickSetupDeviceInfoBean) {
        Request request = new Request(Method.SET_QUICK_SETUP_EXTRA_INFO, quickSetupDeviceInfoBean);
        return q0(request, Void.class, null).k(e90.g.k(request)).i0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.y6
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotSetupRepository.t2((Response) obj);
            }
        }).b0().x(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.z6
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f71092a.u2(quickSetupDeviceInfoBean, (Throwable) obj);
            }
        }).G(jf0.a.c()).u(bf0.a.a());
    }

    public ze0.q<QuickSetupInfoResult> y2(QuickSetupInfoParams quickSetupInfoParams) {
        return q0(new Request(Method.SET_QUICK_SETUP_INFO, quickSetupInfoParams), QuickSetupInfoResult.class, null).k(e90.g.g()).R0(jf0.a.c()).o0(bf0.a.a());
    }
}
