package lk;

import androidx.annotation.Nullable;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.devices.AbstractFirmwareUpgradeAgent;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.devices.common.DeviceState;

/* JADX INFO: compiled from: PostSetupUpdaterHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public class d {
    private static boolean a(DeviceContext deviceContext) {
        DeviceState deviceState = deviceContext.getDeviceState();
        if (deviceState == null) {
            return false;
        }
        return Utils.O(deviceState.getUpdating(), false);
    }

    @Nullable
    private static c b(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return null;
        }
        return (DeviceRegistry.IOT_CAMERA.equalsIgnoreCase(deviceContext.getDeviceType()) || DeviceRegistry.IOT_HUB.equalsIgnoreCase(deviceContext.getDeviceType())) ? new a() : new b();
    }

    @Nullable
    public static c c(DeviceContext deviceContext, @Nullable AddDeviceViewType addDeviceViewType) {
        if (deviceContext == null) {
            return null;
        }
        return (addDeviceViewType == null || AddDeviceViewType.DEVICE_CAMERA_HUB_CHILD != addDeviceViewType) ? b(deviceContext) : new b();
    }

    @Nullable
    public static AbstractFirmwareUpgradeAgent d(DeviceContext deviceContext, IOTRequest iOTRequest) {
        if (deviceContext == null) {
            return null;
        }
        return DeviceRegistry.IOT_CAMERA.equalsIgnoreCase(deviceContext.getDeviceType()) ? new mk.a(iOTRequest) : new mk.b(iOTRequest);
    }

    public static boolean e(DeviceContext deviceContext) {
        return !a(deviceContext);
    }
}
