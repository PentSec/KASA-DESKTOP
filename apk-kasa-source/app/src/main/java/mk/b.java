package mk;

import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.hub.kasa.api.KasaHubFirmwareUpgradeAgent;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.context.IOTContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.common.SetOnboardingStatusRequest;
import lk.d;

/* JADX INFO: compiled from: PostOnboardingKasaHubUpdateAgent.java */
/* JADX INFO: loaded from: classes3.dex */
public class b extends KasaHubFirmwareUpgradeAgent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f82989a = a.class.getSimpleName();

    public b(IOTRequest iOTRequest) {
        super(iOTRequest);
    }

    @Override // com.tplinkra.hub.kasa.api.KasaHubFirmwareUpgradeAgent, com.tplinkra.iot.devices.FirmwareUpgradeAgent
    public void downloadFirmware() {
        SetOnboardingStatusRequest setOnboardingStatusRequest = new SetOnboardingStatusRequest();
        setOnboardingStatusRequest.setStatus("done");
        DeviceContext deviceContext = this.iotContext.getDeviceContext();
        UserContext userContext = this.iotContext.getUserContext();
        SmartDevice smartDeviceResolve = DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel());
        IOTRequest iOTRequest = new IOTRequest(new IOTContextImpl(userContext, deviceContext), setOnboardingStatusRequest);
        if (smartDeviceResolve != null) {
            smartDeviceResolve.invoke(iOTRequest);
        }
        if (d.e(deviceContext)) {
            super.downloadFirmware();
        }
    }
}
