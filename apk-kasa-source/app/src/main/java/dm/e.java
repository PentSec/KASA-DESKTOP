package dm;

import android.text.TextUtils;
import com.tplink.hellotp.model.DeviceType;
import com.tplinkra.iot.devices.DeviceRegistry;

/* JADX INFO: compiled from: IOTDeviceSetupUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class e {
    public static boolean a(DeviceType deviceType, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (DeviceRegistry.Sensor.CS100.equals(str) && DeviceType.CONTACT_SENSOR == deviceType) {
            return true;
        }
        return DeviceRegistry.Sensor.MS100.equals(str) && DeviceType.MOTION_SENSOR == deviceType;
    }
}
