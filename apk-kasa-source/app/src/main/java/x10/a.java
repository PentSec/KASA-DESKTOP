package x10;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.devices.common.DeviceState;
import com.tplinkra.iot.discovery.DiscoveryUtils;
import com.tplinkra.kasadevicecapability.KasaDeviceRegistry;
import java.util.List;

/* JADX INFO: compiled from: DeviceUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f92435a = "a";

    public static <T extends DeviceState> T a(@Nullable DeviceContext deviceContext, Class<T> cls) {
        if (deviceContext == null || deviceContext.getDeviceState() == null) {
            return null;
        }
        try {
            T t11 = (T) deviceContext.getDeviceState();
            if (cls.isInstance(t11)) {
                return t11;
            }
            return null;
        } catch (ClassCastException e11) {
            qb0.a.f(f92435a, Log.getStackTraceString(e11));
            return null;
        }
    }

    @Nullable
    public static DeviceContext b(DeviceContext deviceContext) {
        if (deviceContext == null || deviceContext.getParentDeviceContext() == null) {
            return null;
        }
        return deviceContext.getParentDeviceContext();
    }

    @Nullable
    public static String c(DeviceContext deviceContext) {
        DeviceContext deviceContextB = b(deviceContext);
        if (deviceContextB == null) {
            return null;
        }
        return deviceContextB.getDeviceId();
    }

    public static boolean d(DeviceContext deviceContext, String str) {
        if (deviceContext == null || TextUtils.isEmpty(str)) {
            return false;
        }
        String strA = DiscoveryUtils.a(deviceContext.getModel(), deviceContext.getHardwareVersion());
        if (TextUtils.isEmpty(strA)) {
            return false;
        }
        return KasaDeviceRegistry.a(strA, deviceContext.getDeviceType(), str).booleanValue();
    }

    public static boolean e(@Nullable DeviceContext deviceContext) {
        if (deviceContext == null) {
            return false;
        }
        if (h(deviceContext) || (TextUtils.isEmpty(c(deviceContext)) ^ true)) {
            return DeviceFactory.isClassAParentDevice(deviceContext) || DeviceFactory.isClassAChildDevice(deviceContext);
        }
        return false;
    }

    public static boolean f(@Nullable DeviceContext deviceContext) {
        if (deviceContext == null) {
            return false;
        }
        return DeviceFactory.isClassBParentDevice(deviceContext) || DeviceFactory.isClassBChildDevice(deviceContext);
    }

    public static boolean g(String str) {
        if (str == null) {
            return false;
        }
        return DeviceRegistry.Light.KL430.equals(str) || DeviceRegistry.Light.KL400L5.equals(str) || DeviceRegistry.Light.KL400L10.equals(str) || DeviceRegistry.Light.KL420L5.equals(str);
    }

    public static boolean h(@Nullable DeviceContext deviceContext) {
        if (deviceContext == null) {
            return false;
        }
        if (deviceContext.isParent() != null) {
            return deviceContext.isParent().booleanValue();
        }
        List<DeviceContext> childDevices = deviceContext.getChildDevices();
        return (childDevices == null || childDevices.isEmpty()) ? false : true;
    }

    public static boolean i(String str) {
        if (str == null) {
            return false;
        }
        return DeviceRegistry.SmartPlug.HS220.equalsIgnoreCase(str) || DeviceRegistry.SmartPlug.KS230.equalsIgnoreCase(str) || DeviceRegistry.SmartPlug.KS220M.equalsIgnoreCase(str) || DeviceRegistry.SmartPlug.ES20M.equalsIgnoreCase(str) || DeviceRegistry.SmartPlug.KP405.equalsIgnoreCase(str) || DeviceRegistry.SmartPlug.KS220.equalsIgnoreCase(str);
    }
}
