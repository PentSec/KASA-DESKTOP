package e20;

import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.DeviceState;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.SmartDimmerDeviceState;
import com.tplinkra.iot.devices.smartplug.impl.SmartPlugDeviceState;

/* JADX INFO: compiled from: KasaPlugUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class e {
    public static boolean a(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return false;
        }
        DeviceState deviceState = deviceContext.getDeviceState();
        return deviceState instanceof SmartPlugDeviceState ? Utils.J(((SmartPlugDeviceState) deviceState).getRelayState(), 0) > 0 : (deviceState instanceof SmartDimmerDeviceState) && Utils.J(((SmartDimmerDeviceState) deviceState).getRelayState(), 0) > 0;
    }
}
