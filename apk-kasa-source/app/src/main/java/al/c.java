package al;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.hellotp.tpanalytics.AnalyticsUtil;
import com.tplink.hellotp.util.r;
import com.tplink.libtpnetwork.robotnetwork.datamodel.ResetParams;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.common.AccessPoint;
import com.tplinkra.iot.devices.common.SetWiFiInfoRequest;
import com.tplinkra.iot.devices.smartplug.impl.CloseDeviceBleRequest;
import com.tplinkra.iot.exceptions.InvalidRequestException;
import com.tplinkra.iot.factory.ContextFactory;

/* JADX INFO: compiled from: JoinNetworkPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<al.b> implements al.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f628c = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private UserContext f629b;

    /* JADX INFO: compiled from: JoinNetworkPresenter.java */
    class a extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ DeviceContext f630c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ SetWiFiInfoRequest f631d;

        a(DeviceContext deviceContext, SetWiFiInfoRequest setWiFiInfoRequest) {
            this.f630c = deviceContext;
            this.f631d = setWiFiInfoRequest;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.a(c.f628c, "setupNetwork onComplete");
            if (c.this.C8()) {
                if (td0.b.t(this.f630c)) {
                    c.this.F8(this.f630c);
                } else {
                    c.this.B8().Sb(true);
                }
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(c.f628c, "setupNetwork onException " + iOTResponse.getException().getMessage());
            if (c.this.C8()) {
                c.this.B8().Sb(false);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f628c, "setupNetwork onFailed" + iOTResponse.getMsg());
            if (c.this.C8()) {
                c.this.B8().Sb(false);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            super.h(iOTResponse);
            c.this.G8(this.f630c, this.f631d, iOTResponse);
        }
    }

    public c(UserContext userContext) {
        this.f629b = userContext;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G8(DeviceContext deviceContext, SetWiFiInfoRequest setWiFiInfoRequest, IOTResponse iOTResponse) {
        com.tplink.hellotp.tpanalytics.a.c(com.tplink.hellotp.tpanalytics.b.c().i("device_control").e(FirebaseAnalytics.Param.METHOD, AbstractSmartDevice.setWiFiInfo).c("value", setWiFiInfoRequest.getKeyType().getId()).c("error_code", AnalyticsUtil.e(iOTResponse)).e("context", ResetParams.ON_BOARDING).g(AnalyticsUtil.a(deviceContext)).h());
    }

    public void F8(DeviceContext deviceContext) {
        SmartDevice smartDeviceResolve;
        if (deviceContext == null) {
            return;
        }
        try {
            smartDeviceResolve = DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel());
        } catch (UnknownDeviceException | InvalidRequestException e11) {
            r.b(f628c, e11.getClass().getSimpleName());
            smartDeviceResolve = null;
        }
        if (smartDeviceResolve != null) {
            smartDeviceResolve.invoke(new IOTRequest(ContextFactory.b(this.f629b, deviceContext), new CloseDeviceBleRequest()), new b());
        }
    }

    @Override // al.a
    public void e2(DeviceContext deviceContext, AccessPoint accessPoint) {
        SmartDevice smartDeviceResolve;
        if (deviceContext == null) {
            return;
        }
        try {
            smartDeviceResolve = DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel());
        } catch (UnknownDeviceException | InvalidRequestException e11) {
            r.b(f628c, e11.getClass().getSimpleName());
            smartDeviceResolve = null;
        }
        if (smartDeviceResolve != null) {
            IOTContext iOTContextB = ContextFactory.b(this.f629b, deviceContext);
            SetWiFiInfoRequest setWiFiInfoRequest = new SetWiFiInfoRequest();
            setWiFiInfoRequest.setSsid(accessPoint.getSsid());
            setWiFiInfoRequest.setPassword(accessPoint.getPassword());
            setWiFiInfoRequest.setKeyType(accessPoint.getKeyType());
            setWiFiInfoRequest.setCipherType(accessPoint.getCipherType());
            smartDeviceResolve.invoke(new IOTRequest(iOTContextB, setWiFiInfoRequest), new a(deviceContext, setWiFiInfoRequest));
        }
    }

    /* JADX INFO: compiled from: JoinNetworkPresenter.java */
    class b extends AndroidResponseHandler {
        b() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            super.h(iOTResponse);
            if (c.this.C8()) {
                c.this.B8().Sb(true);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
        }
    }
}
