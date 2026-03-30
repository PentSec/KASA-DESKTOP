package so;

import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;

/* JADX INFO: compiled from: ComponentUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {
    public static int a(String str, EnumIoTComponent enumIoTComponent) {
        ALIoTDevice aLIoTDeviceB = b(str);
        if (aLIoTDeviceB == null || aLIoTDeviceB.getLocalIoTDevice() == null) {
            return 0;
        }
        return aLIoTDeviceB.getLocalIoTDevice().getComponentVersion(enumIoTComponent);
    }

    public static ALIoTDevice b(String str) {
        return TPIoTClientManager.M1(str).getIoTDevice();
    }

    public static boolean c(String str) {
        ALIoTDevice aLIoTDeviceB = b(str);
        return aLIoTDeviceB != null && aLIoTDeviceB.isPlugP105OfJP();
    }

    public static boolean d(String str) {
        ALIoTDevice aLIoTDeviceB = b(str);
        return aLIoTDeviceB != null && aLIoTDeviceB.isSupportCloudConnect();
    }

    public static boolean e(String str) {
        ALIoTDevice aLIoTDeviceB = b(str);
        return aLIoTDeviceB != null && aLIoTDeviceB.isSupportColor();
    }

    public static boolean f(String str) {
        ALIoTDevice aLIoTDeviceB = b(str);
        return aLIoTDeviceB != null && aLIoTDeviceB.isSupportColorAndColorTemp();
    }

    public static boolean g(ThingContext thingContext, EnumIoTComponent enumIoTComponent) {
        ALIoTDevice ioTDevice = thingContext.getIoTDevice();
        return (ioTDevice == null || ioTDevice.getLocalIoTDevice() == null || !ioTDevice.getLocalIoTDevice().isSupportComponent(enumIoTComponent)) ? false : true;
    }

    public static boolean h(String str, EnumIoTComponent enumIoTComponent) {
        ALIoTDevice aLIoTDeviceB = b(str);
        return (aLIoTDeviceB == null || aLIoTDeviceB.getLocalIoTDevice() == null || !aLIoTDeviceB.getLocalIoTDevice().isSupportComponent(enumIoTComponent)) ? false : true;
    }

    public static boolean i(String str) {
        ALIoTDevice aLIoTDeviceB = b(str);
        return aLIoTDeviceB != null && aLIoTDeviceB.isSupportDefaultStates();
    }

    public static boolean j(String str) {
        ALIoTDevice aLIoTDeviceB = b(str);
        return aLIoTDeviceB != null && aLIoTDeviceB.isSupportIoTCloudComponent();
    }

    public static boolean k(String str) {
        ALIoTDevice aLIoTDeviceB = b(str);
        return aLIoTDeviceB != null && aLIoTDeviceB.isSupportLightEffect();
    }

    public static boolean l(String str) {
        ALIoTDevice aLIoTDeviceB = b(str);
        return aLIoTDeviceB != null && aLIoTDeviceB.isSupportSunriseSunset();
    }

    public static boolean m(String str) {
        ALIoTDevice aLIoTDeviceB = b(str);
        return aLIoTDeviceB != null && aLIoTDeviceB.isSupportLED();
    }
}
