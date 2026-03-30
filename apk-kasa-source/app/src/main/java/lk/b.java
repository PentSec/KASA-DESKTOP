package lk;

import androidx.annotation.Nullable;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.context.UserContextImpl;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;

/* JADX INFO: compiled from: CommonPostSetupFirmwareUpdater.java */
/* JADX INFO: loaded from: classes3.dex */
public class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f81989a = "b";

    @Nullable
    private AbstractSmartDevice b(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return null;
        }
        try {
            return (AbstractSmartDevice) DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel());
        } catch (UnknownDeviceException e11) {
            r.c(f81989a, "Failed to resolve device", e11);
            return null;
        }
    }

    @Override // lk.c
    public void a(IOTRequest iOTRequest, AndroidResponseHandler androidResponseHandler) {
        DeviceContextImpl deviceContext = iOTRequest.getIotContext().getDeviceContext();
        UserContextImpl userContext = iOTRequest.getIotContext().getUserContext();
        AbstractSmartDevice abstractSmartDeviceB = b(deviceContext);
        if (abstractSmartDeviceB == null) {
            return;
        }
        abstractSmartDeviceB.invoke(IOTRequest.builder().withRequest(iOTRequest.getData()).withDeviceContext(deviceContext).withUserContext(userContext).build(), androidResponseHandler);
    }
}
