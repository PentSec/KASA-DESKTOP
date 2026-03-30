package j80;

import android.text.TextUtils;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;

/* JADX INFO: compiled from: DeviceInfoUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class d {
    public static String a(String str) {
        BaseALIoTDevice baseALIoTDeviceD;
        return (TextUtils.isEmpty(str) || (baseALIoTDeviceD = d(str)) == null) ? "" : baseALIoTDeviceD.getDeviceLocation();
    }

    public static String b(String str) {
        BaseALIoTDevice baseALIoTDeviceD;
        return (TextUtils.isEmpty(str) || (baseALIoTDeviceD = d(str)) == null) ? "" : baseALIoTDeviceD.getDeviceModel();
    }

    public static String c(String str) {
        BaseALIoTDevice baseALIoTDeviceD;
        return (TextUtils.isEmpty(str) || (baseALIoTDeviceD = d(str)) == null) ? "" : baseALIoTDeviceD.getDeviceType();
    }

    private static BaseALIoTDevice d(String str) {
        return ((TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class)).s1(str);
    }
}
