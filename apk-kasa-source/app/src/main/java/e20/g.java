package e20;

import androidx.annotation.Nullable;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightMode;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.SmartDimmerDeviceState;
import com.tplinkra.iot.devices.light.impl.LightDeviceState;

/* JADX INFO: compiled from: LightStateUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class g {
    private static LightState a(SmartDimmerDeviceState smartDimmerDeviceState) {
        LightState lightState = new LightState();
        if (smartDimmerDeviceState == null) {
            return lightState;
        }
        lightState.setBrightness(smartDimmerDeviceState.getBrightness());
        lightState.setRelayState(smartDimmerDeviceState.getRelayState());
        lightState.setMode(LightMode.NORMAL);
        return lightState;
    }

    public static LightState b(boolean z11) {
        LightState lightState = new LightState();
        lightState.setRelayState(Integer.valueOf(z11 ? 1 : 0));
        lightState.setMode(LightMode.NORMAL);
        return lightState;
    }

    @Nullable
    public static LightState c(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return null;
        }
        if (!(deviceContext.getDeviceState() instanceof LightDeviceState)) {
            if (deviceContext.getDeviceState() instanceof SmartDimmerDeviceState) {
                return a((SmartDimmerDeviceState) deviceContext.getDeviceState());
            }
            return null;
        }
        LightDeviceState lightDeviceState = (LightDeviceState) b.b(deviceContext, LightDeviceState.class);
        if (lightDeviceState == null) {
            return null;
        }
        return lightDeviceState.getLightState();
    }
}
