package zr;

import androidx.annotation.Nullable;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplinkra.iot.devices.DeviceRegistry;
import ih.b;

/* JADX INFO: compiled from: KasaDeviceFeatureTutorialFactory.java */
/* JADX INFO: loaded from: classes4.dex */
public class a {
    @Nullable
    public static b a(@Nullable BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice == null) {
            return null;
        }
        String deviceModel = baseALIoTDevice.getDeviceModel();
        deviceModel.hashCode();
        if (deviceModel.equals(DeviceRegistry.SmartPlug.KS240)) {
            return new as.a();
        }
        return null;
    }
}
