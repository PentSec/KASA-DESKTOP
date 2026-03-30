package gm;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.hellotp.tpanalytics.AnalyticsUtil;
import com.tplink.hellotp.util.r;
import com.tplink.libtpnetwork.robotnetwork.datamodel.ResetParams;
import com.tplink.softapconfig.TPScanResult;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.AccessPointCipherType;
import com.tplinkra.iot.devices.common.AccessPointKeyType;
import com.tplinkra.iot.devices.common.SetWiFiInfoRequest;

/* JADX INFO: compiled from: QuickSetupJoinNetWorkPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class j extends com.tplink.hellotp.ui.mvp.a<i> implements h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    zd0.a f76728b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    DeviceContext f76729c;

    /* JADX INFO: compiled from: QuickSetupJoinNetWorkPresenter.java */
    class a extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ SetWiFiInfoRequest f76730c;

        a(SetWiFiInfoRequest setWiFiInfoRequest) {
            this.f76730c = setWiFiInfoRequest;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.e("QuickSetupJoinNetWorkPresenter", "set network succeed go to config progress screen");
            if (j.this.C8()) {
                j.this.B8().G8();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.e("QuickSetupJoinNetWorkPresenter", "set network exception");
            if (j.this.C8()) {
                j.this.B8().G8();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.e("QuickSetupJoinNetWorkPresenter", "set network failed");
            if (j.this.C8()) {
                j.this.B8().G8();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            super.h(iOTResponse);
            j jVar = j.this;
            jVar.E8(jVar.f76729c, this.f76730c, iOTResponse);
        }
    }

    public j(zd0.a aVar, DeviceContext deviceContext) {
        this.f76728b = aVar;
        this.f76729c = deviceContext;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E8(DeviceContext deviceContext, SetWiFiInfoRequest setWiFiInfoRequest, IOTResponse iOTResponse) {
        com.tplink.hellotp.tpanalytics.a.c(com.tplink.hellotp.tpanalytics.b.c().i("device_control").e(FirebaseAnalytics.Param.METHOD, AbstractSmartDevice.setWiFiInfo).c("value", setWiFiInfoRequest.getKeyType().getId()).c("error_code", AnalyticsUtil.e(iOTResponse)).e("context", ResetParams.ON_BOARDING).g(AnalyticsUtil.a(deviceContext)).h());
    }

    @Override // gm.h
    public void U(TPScanResult tPScanResult, String str) {
        r.e("QuickSetupJoinNetWorkPresenter", "Set device to join network" + tPScanResult.getSsid());
        try {
            AbstractSmartDevice abstractSmartDevice = (AbstractSmartDevice) td0.c.n(this.f76729c.getDeviceType(), this.f76729c.getModel());
            if (abstractSmartDevice == null) {
                return;
            }
            SetWiFiInfoRequest setWiFiInfoRequest = new SetWiFiInfoRequest();
            setWiFiInfoRequest.setSsid(tPScanResult.getSsid());
            setWiFiInfoRequest.setPassword(str);
            setWiFiInfoRequest.setKeyType(AccessPointKeyType.fromId(Integer.valueOf(tPScanResult.getKeyType())));
            setWiFiInfoRequest.setCipherType(AccessPointCipherType.fromId(tPScanResult.getCipherType()));
            abstractSmartDevice.invoke(td0.c.l(td0.c.i(this.f76728b, this.f76729c), setWiFiInfoRequest), new a(setWiFiInfoRequest));
        } catch (UnknownDeviceException unused) {
            r.e("QuickSetupJoinNetWorkPresenter", "Unknown device");
        }
    }
}
