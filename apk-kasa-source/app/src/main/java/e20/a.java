package e20;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.List;

/* JADX INFO: compiled from: DeviceClassifyUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {
    @Nullable
    public static DeviceContext a(DeviceContext deviceContext) {
        if (deviceContext == null || deviceContext.getParentDeviceContext() == null) {
            return null;
        }
        return deviceContext.getParentDeviceContext();
    }

    public static String b(BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice != null && (baseALIoTDevice instanceof ALKasaDevice)) {
            return c(((ALKasaDevice) baseALIoTDevice).getDeviceContext());
        }
        return null;
    }

    @Nullable
    public static String c(DeviceContext deviceContext) {
        DeviceContext deviceContextA = a(deviceContext);
        if (deviceContextA == null) {
            return null;
        }
        return deviceContextA.getDeviceId();
    }

    public static boolean d(BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice != null && (baseALIoTDevice instanceof ALKasaDevice)) {
            return e(((ALKasaDevice) baseALIoTDevice).getDeviceContext());
        }
        return false;
    }

    public static boolean e(@Nullable DeviceContext deviceContext) {
        if (deviceContext == null) {
            return false;
        }
        if (f(deviceContext) || (TextUtils.isEmpty(c(deviceContext)) ^ true)) {
            return DeviceFactory.isClassAParentDevice(deviceContext) || DeviceFactory.isClassAChildDevice(deviceContext);
        }
        return false;
    }

    public static boolean f(@Nullable DeviceContext deviceContext) {
        if (deviceContext == null) {
            return false;
        }
        if (deviceContext.isParent() != null) {
            return deviceContext.isParent().booleanValue();
        }
        List<DeviceContext> childDevices = deviceContext.getChildDevices();
        return (childDevices == null || childDevices.isEmpty()) ? false : true;
    }
}
