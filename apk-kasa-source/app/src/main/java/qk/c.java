package qk;

import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.common.SetDeviceAliasRequest;
import com.tplinkra.iot.factory.ContextFactory;
import java.util.List;

/* JADX INFO: compiled from: MultiOutletSettingSetupPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<Object> implements b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f87183c = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AppManager f87184b;

    /* JADX INFO: compiled from: MultiOutletSettingSetupPresenter.java */
    class a extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ DeviceContext f87185c;

        a(DeviceContext deviceContext) {
            this.f87185c = deviceContext;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            c.this.f87184b.i0(this.f87185c);
            r.a(c.f87183c, " setDeviceName: onComplete");
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.a(c.f87183c, " setDeviceName: onException" + iOTResponse.getException().getMessage());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.a(c.f87183c, " setDeviceName: onFailed" + iOTResponse.getMsg());
        }
    }

    public c(AppManager appManager) {
        this.f87184b = appManager;
    }

    @Override // qk.b
    public void U4(List<DeviceContext> list, UserContext userContext) {
        SmartDevice smartDeviceResolve;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (DeviceContext deviceContext : list) {
            String deviceAlias = deviceContext.getDeviceAlias();
            SetDeviceAliasRequest setDeviceAliasRequest = new SetDeviceAliasRequest();
            setDeviceAliasRequest.setAlias(deviceAlias);
            IOTRequest iOTRequestBuild = new IOTRequest.RequestBuilder().withIotContext(ContextFactory.b(userContext, deviceContext)).withRequest(setDeviceAliasRequest).build();
            try {
                smartDeviceResolve = DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel());
            } catch (UnknownDeviceException unused) {
                r.b(f87183c, " UnknownDeviceException");
            }
            if (smartDeviceResolve == null) {
                return;
            } else {
                smartDeviceResolve.invoke(iOTRequestBuild, new a(deviceContext));
            }
        }
    }
}
