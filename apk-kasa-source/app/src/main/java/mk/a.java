package mk;

import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.camera.linkie.api.LinkieCameraFirmwareUpgradeAgent;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.context.IOTContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.common.SetOnboardingStatusRequest;
import lk.d;

/* JADX INFO: compiled from: PostOnboardingCameraFirmwareUpdateAgent.java */
/* JADX INFO: loaded from: classes3.dex */
public class a extends LinkieCameraFirmwareUpgradeAgent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f82987a = "a";

    /* JADX INFO: renamed from: mk.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PostOnboardingCameraFirmwareUpdateAgent.java */
    class C0609a extends AndroidResponseHandler {
        C0609a() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.a(a.f82987a, "KC SetOnboardingStatus onComplete");
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(a.f82987a, "KC SetOnboardingStatus onException" + iOTResponse.getException().getMessage());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(a.f82987a, "KC SetOnboardingStatus onFailed" + iOTResponse.getErrorCode());
        }
    }

    public a(IOTRequest iOTRequest) {
        super(iOTRequest);
    }

    @Override // com.tplinkra.camera.linkie.api.LinkieCameraFirmwareUpgradeAgent, com.tplinkra.iot.devices.FirmwareUpgradeAgent
    public void downloadFirmware() {
        SetOnboardingStatusRequest setOnboardingStatusRequest = new SetOnboardingStatusRequest();
        setOnboardingStatusRequest.setStatus("done");
        DeviceContext deviceContext = this.iotContext.getDeviceContext();
        UserContext userContext = this.iotContext.getUserContext();
        SmartDevice smartDeviceResolve = DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel());
        IOTRequest iOTRequest = new IOTRequest(new IOTContextImpl(userContext, deviceContext), setOnboardingStatusRequest);
        if (smartDeviceResolve != null) {
            smartDeviceResolve.invoke(iOTRequest, new C0609a());
        }
        if (d.e(deviceContext)) {
            super.downloadFirmware();
        }
    }
}
