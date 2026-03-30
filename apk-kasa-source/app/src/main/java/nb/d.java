package nb;

import com.tplink.hellotp.version.ComparableVersion;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.iot.devices.DeviceContext;

/* JADX INFO: compiled from: HardwareVersionUtil.java */
/* JADX INFO: loaded from: classes3.dex */
public class d {
    private static int a(DeviceContext deviceContext, String str) {
        ComparableVersion comparableVersion = new ComparableVersion(deviceContext == null ? "1.0" : deviceContext.getHardwareVersion());
        if (TextUtils.a(str)) {
            str = "1.0";
        }
        return comparableVersion.compareTo(new ComparableVersion(str));
    }

    public static boolean b(DeviceContext deviceContext, String str) {
        return a(deviceContext, str) == 0;
    }

    public static boolean c(DeviceContext deviceContext, String str) {
        return a(deviceContext, str) >= 0;
    }
}
