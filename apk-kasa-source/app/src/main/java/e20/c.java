package e20;

import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.DeviceState;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.light.impl.LightDeviceState;

/* JADX INFO: compiled from: KasaBulbUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class c {
    public static boolean a(DeviceContext deviceContext) {
        DeviceState deviceState;
        LightState lightState;
        return (deviceContext == null || (deviceState = deviceContext.getDeviceState()) == null || !(deviceState instanceof LightDeviceState) || (lightState = ((LightDeviceState) deviceState).getLightState()) == null || Utils.J(lightState.getRelayState(), 0) <= 0) ? false : true;
    }
}
