package g80;

import android.text.TextUtils;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.discovery.DiscoveryUtils;

/* JADX INFO: compiled from: IoTDeviceUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class g {
    public static boolean a(DeviceContext deviceContext) {
        if (deviceContext == null || !"IOT.SMARTPLUGSWITCH".equalsIgnoreCase(deviceContext.getDeviceType()) || DiscoveryUtils.a(deviceContext.getModel(), deviceContext.getHardwareVersion()) == null) {
            return false;
        }
        return DeviceRegistry.SmartPlug.HS107.equalsIgnoreCase(deviceContext.getModel()) || DeviceRegistry.SmartPlug.KP200.equalsIgnoreCase(deviceContext.getModel()) || DeviceRegistry.SmartPlug.KP400.equalsIgnoreCase(deviceContext.getModel()) || DeviceRegistry.SmartPlug.EP40.equalsIgnoreCase(deviceContext.getModel()) || DeviceRegistry.SmartPlug.EP40A.equalsIgnoreCase(deviceContext.getModel()) || DeviceRegistry.SmartPlug.KP303.equalsIgnoreCase(deviceContext.getModel()) || DeviceRegistry.SmartPlug.HS300.equalsIgnoreCase(deviceContext.getModel());
    }

    public static boolean b(String str) {
        ALKasaDevice ioTDevice;
        String strH = ac0.a.h(str);
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(strH);
        return (baseALIoTDeviceW0 == null || baseALIoTDeviceW0.isKasa()) && (ioTDevice = TPIoTClientManager.C1(strH).getIoTDevice()) != null && a(ioTDevice.getLocalIoTDevice()) && TextUtils.isEmpty(ioTDevice.getOriginalDeviceId());
    }
}
