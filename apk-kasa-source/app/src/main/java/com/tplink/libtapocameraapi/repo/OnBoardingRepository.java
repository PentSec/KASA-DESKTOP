package com.tplink.libtapocameraapi.repo;

import com.tplink.libtapocameraapi.repo.base.CameraRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.ConnectStatus;
import com.tplink.libtapocameranetwork.model.FirmwareUpdateStatus;
import com.tplink.libtapocameranetwork.model.LatestFirmwareInfo;
import com.tplink.libtapocameranetwork.model.ResetSupportInfo;
import com.tplink.libtapocameranetwork.model.Response;
import com.tplink.libtapocameranetwork.model.StartUpdateFirmwareInfo;
import com.tplink.libtapocameranetwork.model.Wifi;
import com.tplink.libtapocameranetwork.model.WifiList;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public class OnBoardingRepository extends CameraRepository {
    public OnBoardingRepository(TPCameraDeviceContext tPCameraDeviceContext) {
        super(tPCameraDeviceContext);
        this.mClientManager.M2(tPCameraDeviceContext.getDeviceIdMD5());
        t().p9(tPCameraDeviceContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M(ResetSupportInfo resetSupportInfo) throws Exception {
        L(resetSupportInfo.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean N(ResetSupportInfo resetSupportInfo) throws Exception {
        return Boolean.valueOf("1".equals(resetSupportInfo.getResetWifiSupported()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O(Response response) throws Exception {
        L(response.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean P(Response response) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q(WifiList wifiList) throws Exception {
        L(wifiList.toString());
    }

    public ze0.q<Boolean> F() {
        return t().a2().D0(new t20.d(3, 3000)).k(t20.m.i()).R0(jf0.a.c()).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.pb
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66566a.M((ResetSupportInfo) obj);
            }
        }).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.qb
            @Override // df0.l
            public final Object apply(Object obj) {
                return OnBoardingRepository.N((ResetSupportInfo) obj);
            }
        });
    }

    public ze0.q<String> G(Wifi wifi, String str) {
        return t().g2(wifi.connectWithPassword(str)).D0(new t20.d(3, 3000)).R0(jf0.a.c()).o0(bf0.a.a()).i0(new kb()).G(new lb(this));
    }

    public ze0.q<CameraComponent> H() {
        return t().M2().D0(new t20.d(1, 3000)).k(t20.m.i()).R0(jf0.a.c()).o0(bf0.a.a());
    }

    public ze0.q<ConnectStatus> I() {
        return t().N2().c1(10L, TimeUnit.SECONDS).D0(new t20.d(5, 1000)).R0(jf0.a.c()).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.nb
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66537a.O((Response) obj);
            }
        }).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.ob
            @Override // df0.l
            public final Object apply(Object obj) {
                return (ConnectStatus) ((Response) obj).getResult();
            }
        });
    }

    public ze0.q<FirmwareUpdateStatus> J() {
        return t().d3().k(t20.m.i()).R0(jf0.a.c()).o0(bf0.a.a());
    }

    public ze0.q<LatestFirmwareInfo> K() {
        return t().c3().D0(new t20.d(1, 3000)).k(t20.m.i()).R0(jf0.a.c());
    }

    public ze0.q<Boolean> R() {
        return t().w7().D0(new t20.d(3, 3000)).R0(jf0.a.c()).o0(bf0.a.a()).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.mb
            @Override // df0.l
            public final Object apply(Object obj) {
                return OnBoardingRepository.P((Response) obj);
            }
        });
    }

    public ze0.q<WifiList> S() {
        return t().z7().D0(new t20.d(3, 3000)).k(t20.m.i()).R0(jf0.a.c()).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.jb
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66460a.Q((WifiList) obj);
            }
        });
    }

    public ze0.q<String> T(String str) {
        return t().L7(str).D0(new t20.d(1, 3000)).R0(jf0.a.c()).o0(bf0.a.a()).i0(new kb()).G(new lb(this));
    }

    public ze0.q<String> U(String str) {
        return t().j8(str).D0(new t20.d(3, 3000)).R0(jf0.a.c()).o0(bf0.a.a()).i0(new kb()).G(new lb(this));
    }

    public void V(TPCameraDeviceContext tPCameraDeviceContext) {
        t().p9(tPCameraDeviceContext);
    }

    public ze0.q<StartUpdateFirmwareInfo> W() {
        return t().l2().k(t20.m.i()).R0(jf0.a.c()).o0(bf0.a.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L(String str) {
    }
}
