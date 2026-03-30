package f00;

import androidx.annotation.Nullable;
import com.google.gson.j;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtdp.bean.TDPCameraDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;

/* JADX INFO: compiled from: CameraAnalyticsDeviceUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class b {
    public static j a(@Nullable BaseALIoTDevice baseALIoTDevice) {
        j jVar = new j();
        jVar.r("type", "SMART.IPCAMERA");
        if (baseALIoTDevice != null) {
            String deviceModel = baseALIoTDevice.getDeviceModel();
            jVar.r("device_id", baseALIoTDevice.getDeviceIdMD5());
            if (deviceModel != null) {
                jVar.r("model", deviceModel);
            }
        }
        return jVar;
    }

    public static j b(@Nullable TDPCameraDevice tDPCameraDevice) {
        return a(tDPCameraDevice == null ? null : new ALCameraDevice(tDPCameraDevice));
    }

    public static j c(@Nullable String str) {
        return a(str == null ? null : TPIoTClientManager.W0(str));
    }
}
