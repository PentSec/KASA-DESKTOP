package jk;

import androidx.annotation.Nullable;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;

/* JADX INFO: compiled from: FirmwareCheckDelegateResolver.java */
/* JADX INFO: loaded from: classes3.dex */
public class c {
    @Nullable
    public static b a(DeviceContext deviceContext, UserContext userContext) {
        if (deviceContext == null) {
            return null;
        }
        if (DeviceRegistry.IOT_CAMERA.equalsIgnoreCase(deviceContext.getDeviceType()) || DeviceRegistry.IOT_HUB.equalsIgnoreCase(deviceContext.getDeviceType())) {
            return new a(userContext, deviceContext);
        }
        return null;
    }
}
