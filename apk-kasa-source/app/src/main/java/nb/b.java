package nb;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.device.compatibility.light.SmartBulbUICompatibility;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;

/* JADX INFO: compiled from: CompatibilityCheckerUtil.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: nb.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CompatibilityCheckerUtil.java */
    private static class C0619b implements nb.a {
        private C0619b() {
        }

        @Override // nb.a
        public boolean a(DeviceContext deviceContext, String str) {
            return true;
        }
    }

    @NonNull
    public static nb.a a(@Nullable DeviceContext deviceContext) {
        return deviceContext == null ? new C0619b() : "IOT.SMARTBULB".equalsIgnoreCase(deviceContext.getDeviceType()) ? new SmartBulbUICompatibility() : new C0619b();
    }

    @NonNull
    public static nb.a b(@Nullable DeviceContext deviceContext, Context context) {
        if (deviceContext == null) {
            return new C0619b();
        }
        String deviceType = deviceContext.getDeviceType();
        if (!DeviceRegistry.IOTROUTER_DEVICE_MOTION_SENSOR.equalsIgnoreCase(deviceType) && !DeviceRegistry.IOTROUTER_DEVICE_CONTACT_SENSOR.equalsIgnoreCase(deviceType) && !DeviceRegistry.IOTROUTER_DEVICE_DOOR_LOCK.equalsIgnoreCase(deviceType)) {
            return "IOT.SMARTBULB".equalsIgnoreCase(deviceType) ? new SmartBulbUICompatibility() : new C0619b();
        }
        ob.a aVar = new ob.a();
        aVar.f(context);
        return aVar;
    }
}
