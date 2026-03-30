package nb;

import com.tplink.hellotp.version.ComparableVersion;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.iot.devices.DeviceContext;

/* JADX INFO: compiled from: FirmwareVersionUtil.java */
/* JADX INFO: loaded from: classes3.dex */
public class c {
    private static int a(DeviceContext deviceContext, String str) {
        ComparableVersion comparableVersion = new ComparableVersion(deviceContext == null ? "0.0.0" : deviceContext.getSoftwareVersion());
        if (TextUtils.a(str)) {
            str = "0.0.0";
        }
        return comparableVersion.compareTo(new ComparableVersion(str));
    }

    public static boolean b(DeviceContext deviceContext, String str) {
        return a(deviceContext, str) >= 0;
    }

    public static boolean c(DeviceContext deviceContext, String str) {
        return a(deviceContext, str) < 0;
    }
}
