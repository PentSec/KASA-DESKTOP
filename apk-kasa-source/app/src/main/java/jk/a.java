package jk;

import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.context.IOTContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.common.SetOnboardingStatusRequest;
import com.tplinkra.iot.exceptions.InvalidRequestException;

/* JADX INFO: compiled from: CameraFirmwareCheckDelegate.java */
/* JADX INFO: loaded from: classes3.dex */
public class a implements b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f80182c = "a";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private UserContext f80183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DeviceContext f80184b;

    /* JADX INFO: renamed from: jk.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CameraFirmwareCheckDelegate.java */
    class C0567a extends AndroidResponseHandler {
        C0567a() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.a(a.f80182c, "KC SetOnboardingStatus onComplete");
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(a.f80182c, "KC SetOnboardingStatus onException" + iOTResponse.getException().getMessage());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(a.f80182c, "KC SetOnboardingStatus onFailed" + iOTResponse.getErrorCode());
        }
    }

    public a(UserContext userContext, DeviceContext deviceContext) {
        this.f80183a = userContext;
        this.f80184b = deviceContext;
    }

    private void c() {
        SetOnboardingStatusRequest setOnboardingStatusRequest = new SetOnboardingStatusRequest();
        setOnboardingStatusRequest.setStatus("done");
        try {
            SmartDevice smartDeviceResolve = DeviceFactory.resolve(this.f80184b.getDeviceType(), this.f80184b.getModel());
            IOTRequest iOTRequest = new IOTRequest(new IOTContextImpl(this.f80183a, this.f80184b), setOnboardingStatusRequest);
            if (smartDeviceResolve != null) {
                smartDeviceResolve.invoke(iOTRequest, new C0567a());
            }
        } catch (UnknownDeviceException | InvalidRequestException e11) {
            e11.printStackTrace();
        }
    }

    @Override // jk.b
    public void a() {
        c();
    }
}
