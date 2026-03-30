package q30;

import com.google.gson.h;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotnetwork.bean.bulb.IoTBulbDevice;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.bean.hub.IoTHubDevice;
import com.tplink.libtapoiotnetwork.bean.lightstrip.IoTLightStripDevice;
import com.tplink.libtapoiotnetwork.bean.plug.IoTPlugDevice;
import com.tplink.libtapoiotnetwork.bean.powerstrip.IoTPowerStripDevice;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;

/* JADX INFO: compiled from: IoTDeviceTypeUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {
    public static void a(BaseALIoTDevice baseALIoTDevice, h hVar) {
        if (!(baseALIoTDevice instanceof ALIoTDevice) || hVar == null) {
            return;
        }
        ((ALIoTDevice) baseALIoTDevice).setLocalIoTDevice(baseALIoTDevice.isTapoPowerStrip() ? (LocalIoTBaseDevice) xc0.b.c(hVar, IoTPowerStripDevice.class) : baseALIoTDevice.isTapoBulb() ? baseALIoTDevice.isTapoLightStrip() ? (LocalIoTBaseDevice) xc0.b.c(hVar, IoTLightStripDevice.class) : (LocalIoTBaseDevice) xc0.b.c(hVar, IoTBulbDevice.class) : baseALIoTDevice.isTapoProtocolHub() ? (LocalIoTBaseDevice) xc0.b.c(hVar, IoTHubDevice.class) : baseALIoTDevice.isTapoSensor() ? (LocalIoTBaseDevice) xc0.b.c(hVar, IoTSubDevice.class) : baseALIoTDevice.isTapoProtocolSwitch() ? yc0.c.D(baseALIoTDevice.getDeviceModel()) ? (LocalIoTBaseDevice) xc0.b.c(hVar, IoTWiFiSwitchDevice.class) : (LocalIoTBaseDevice) xc0.b.c(hVar, IoTSubDevice.class) : baseALIoTDevice.isTapoProtocolEnergy() ? (LocalIoTBaseDevice) xc0.b.c(hVar, IoTSubDevice.class) : (LocalIoTBaseDevice) xc0.b.c(hVar, IoTPlugDevice.class));
    }
}
