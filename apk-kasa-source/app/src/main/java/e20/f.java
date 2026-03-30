package e20;

import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.smartplug.impl.SmartPlugDeviceState;

/* JADX INFO: compiled from: KasaReUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class f {
    public static boolean a(DeviceContext deviceContext) {
        SmartPlugDeviceState smartPlugDeviceState = (SmartPlugDeviceState) b.c(deviceContext, SmartPlugDeviceState.class, "IOT.SMARTPLUGSWITCH");
        return smartPlugDeviceState != null && Utils.J(smartPlugDeviceState.getRelayState(), 0) == 1;
    }
}
