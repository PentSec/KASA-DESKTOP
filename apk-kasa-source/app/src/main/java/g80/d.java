package g80;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libcloud.bean.TCDeviceBean;
import com.tplink.libcloud.enumerate.EnumDeviceStatus;
import com.tplink.libiotcloud.bean.ThingDevice;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtdp.bean.TDPIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;

/* JADX INFO: compiled from: ConnectionUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class d {
    public static String a(BaseALIoTDevice baseALIoTDevice) {
        TDPIoTDevice tdpIoTDevice = (baseALIoTDevice == null || baseALIoTDevice.getTDPDevice() == null) ? null : baseALIoTDevice.getTDPDevice().getTdpIoTDevice();
        return tdpIoTDevice == null ? "" : tdpIoTDevice.getIp();
    }

    public static String b(String str) {
        return str == null ? "" : a(n(str));
    }

    public static String c(BaseALIoTDevice baseALIoTDevice) {
        if (!(baseALIoTDevice instanceof ALCameraDevice)) {
            return "";
        }
        ALCameraDevice aLCameraDevice = (ALCameraDevice) baseALIoTDevice;
        return aLCameraDevice.getP2PSharePwd() != null ? aLCameraDevice.getP2PSharePwd().getSharepwd() : "";
    }

    public static String d(BaseALIoTDevice baseALIoTDevice) {
        if (!(baseALIoTDevice instanceof ALCameraDevice)) {
            return "";
        }
        ALCameraDevice aLCameraDevice = (ALCameraDevice) baseALIoTDevice;
        return aLCameraDevice.getP2PSharePwd() != null ? aLCameraDevice.getP2PSharePwd().getUsername() : "";
    }

    public static boolean e(BaseALIoTDevice baseALIoTDevice) {
        return (baseALIoTDevice == null || baseALIoTDevice.getTDPDevice() == null) ? false : true;
    }

    public static boolean f(String str) {
        if (str == null) {
            return false;
        }
        return e(n(str));
    }

    public static boolean g(String str) {
        if (str == null) {
            return false;
        }
        return f(str) || l(str);
    }

    public static boolean h(String str) {
        BaseALIoTDevice baseALIoTDeviceW0;
        return (str == null || (baseALIoTDeviceW0 = TPIoTClientManager.W0(str)) == null || !baseALIoTDeviceW0.isOnline()) ? false : true;
    }

    public static boolean i(BaseALIoTDevice baseALIoTDevice) {
        return (baseALIoTDevice != null ? baseALIoTDevice.getCloudIoTDevice() : null) != null;
    }

    public static boolean j(String str) {
        if (str == null) {
            return false;
        }
        return i(TPIoTClientManager.W0(str));
    }

    public static boolean k(BaseALIoTDevice baseALIoTDevice) {
        TCDeviceBean cloudIoTDevice;
        ThingDevice thingDevice;
        if (baseALIoTDevice != null) {
            cloudIoTDevice = baseALIoTDevice.getCloudIoTDevice();
            thingDevice = baseALIoTDevice.getThingDevice();
        } else {
            cloudIoTDevice = null;
            thingDevice = null;
        }
        return (cloudIoTDevice != null && EnumDeviceStatus.STATUS_ONLINE == cloudIoTDevice.getStatus()) || (thingDevice != null && thingDevice.isThingOnline());
    }

    public static boolean l(String str) {
        if (str == null) {
            return false;
        }
        return k(TPIoTClientManager.W0(str));
    }

    public static boolean m(BaseALIoTDevice baseALIoTDevice) {
        if (!(baseALIoTDevice instanceof ALCameraDevice)) {
            return false;
        }
        ALCameraDevice aLCameraDevice = (ALCameraDevice) baseALIoTDevice;
        return (aLCameraDevice.isUserRoleTypeDevice() && (aLCameraDevice.getP2PSharePwd() == null || TextUtils.isEmpty(aLCameraDevice.getP2PSharePwd().getSharepwd()))) ? false : true;
    }

    @Nullable
    private static BaseALIoTDevice n(String str) {
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(str);
        if (baseALIoTDeviceW0 == null || !baseALIoTDeviceW0.isSubDevice()) {
            return baseALIoTDeviceW0;
        }
        String parentDeviceIDMD5 = baseALIoTDeviceW0.getParentDeviceIDMD5();
        BaseALIoTDevice baseALIoTDeviceW02 = !TextUtils.isEmpty(parentDeviceIDMD5) ? TPIoTClientManager.W0(parentDeviceIDMD5) : null;
        return baseALIoTDeviceW02 != null ? baseALIoTDeviceW02 : baseALIoTDeviceW0;
    }
}
