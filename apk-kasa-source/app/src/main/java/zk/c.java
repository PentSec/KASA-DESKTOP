package zk;

import android.text.TextUtils;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;

/* JADX INFO: compiled from: ConfigDeviceProgressHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public class c {
    public static boolean a(DeviceContext deviceContext) {
        if (deviceContext == null || TextUtils.isEmpty(deviceContext.getModel())) {
            return false;
        }
        String deviceType = deviceContext.getDeviceType();
        deviceType.hashCode();
        return deviceType.equals(DeviceRegistry.IOT_CAMERA);
    }

    public static boolean b(DeviceContext deviceContext) {
        String deviceType = deviceContext.getDeviceType();
        deviceType.hashCode();
        return !deviceType.equals(DeviceRegistry.IOT_CAMERA) ? "192.168.0.1".equals(deviceContext.getIPAddress()) : "192.168.0.10".equals(deviceContext.getIPAddress()) || "192.168.191.1".equals(deviceContext.getIPAddress());
    }
}
