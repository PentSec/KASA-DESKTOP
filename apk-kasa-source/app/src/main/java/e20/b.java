package e20;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import com.tplink.cloud.context.TCAccountBean;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.context.UserContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.common.DeviceState;
import com.tplinkra.iot.discovery.DiscoveryUtils;
import com.tplinkra.kasadevicecapability.KasaDeviceRegistry;

/* JADX INFO: compiled from: IotUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class b {
    public static UserContext a(TCAccountBean tCAccountBean, String str) {
        if (tCAccountBean == null) {
            return new UserContextImpl();
        }
        UserContextImpl userContextImplBuild = UserContextImpl.builder().email(tCAccountBean.getCloudUserName()).password(tCAccountBean.getPassword()).accountToken(tCAccountBean.getToken()).build();
        if (!TextUtils.isEmpty(str)) {
            userContextImplBuild.setTerminalId(str);
        }
        return userContextImplBuild;
    }

    public static <T extends DeviceState> T b(@Nullable DeviceContext deviceContext, Class<T> cls) {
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
            qb0.a.f("IotUtils", Log.getStackTraceString(e11));
            return null;
        }
    }

    @Nullable
    public static <T extends DeviceState> T c(@Nullable DeviceContext deviceContext, Class<T> cls, String str) {
        if (deviceContext == null || deviceContext.getVirtualDevices() == null) {
            return null;
        }
        try {
            return (T) b(deviceContext.getVirtualDevices().get(str), cls);
        } catch (ClassCastException e11) {
            qb0.a.f("IotUtils", Log.getStackTraceString(e11));
            return null;
        }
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

    @Nullable
    public static SmartDevice e(DeviceContext deviceContext, IOTRequest iOTRequest) {
        try {
            return DeviceFactory.resolve(iOTRequest, deviceContext);
        } catch (Exception e11) {
            Log.e("IotUtils", "Failed to resolve device", e11);
            return null;
        }
    }
}
