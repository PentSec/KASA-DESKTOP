package yz;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.tplink.iot.cloud.bean.cloudvideo.common.OrderInfo;
import com.tplink.libiotcloud.bean.cloudvideo.DeviceCloudProductV2;
import com.tplink.libiotcloud.repository.CloudVideoRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import g80.t;
import java.util.List;

/* JADX INFO: compiled from: TapoCareCloudUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class b {
    public static boolean a() {
        return ((CloudVideoRepository) s7.b.a(u10.a.g(), CloudVideoRepository.class)).I0();
    }

    public static boolean b() {
        return ((CloudVideoRepository) s7.b.a(u10.a.g(), CloudVideoRepository.class)).K0();
    }

    public static boolean c() {
        return ((CloudVideoRepository) s7.b.a(u10.a.g(), CloudVideoRepository.class)).L0();
    }

    public static boolean d(List<OrderInfo> list, String str) {
        if (list != null && str != null) {
            for (OrderInfo orderInfo : list) {
                if (orderInfo != null && orderInfo.getTrial() == 0 && "active".equals(orderInfo.getStatus())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean e() {
        CloudVideoRepository cloudVideoRepository = (CloudVideoRepository) s7.b.a(u10.a.g(), CloudVideoRepository.class);
        qb0.a.d("TapoCare", "is androidPlatform=" + cloudVideoRepository.N0());
        return cloudVideoRepository.N0();
    }

    public static boolean f(String str) {
        TPCameraDeviceContext tPCameraDeviceContextY0;
        ALCameraDevice cameraDevice;
        boolean z11 = false;
        if (TextUtils.isEmpty(str) || (tPCameraDeviceContextY0 = TPIoTClientManager.Y0(str)) == null || (cameraDevice = tPCameraDeviceContextY0.getCameraDevice()) == null) {
            return false;
        }
        String deviceId = cameraDevice.getDeviceId();
        CloudVideoRepository cloudVideoRepository = (CloudVideoRepository) s7.b.a(u10.a.g(), CloudVideoRepository.class);
        if (cloudVideoRepository.L0() && cloudVideoRepository.M0(deviceId)) {
            z11 = true;
        }
        qb0.a.e("当前设备支持TapoCare：" + z11);
        return z11;
    }

    public static boolean g() {
        CloudVideoRepository cloudVideoRepository = (CloudVideoRepository) s7.b.a(u10.a.g(), CloudVideoRepository.class);
        boolean z11 = cloudVideoRepository.L0() && cloudVideoRepository.O0();
        qb0.a.e("有设备支持TapoCare：" + z11);
        return z11;
    }

    public static boolean h(String str) {
        return ((CloudVideoRepository) s7.b.a(u10.a.g(), CloudVideoRepository.class)).Q0(str);
    }

    public static boolean i(@Nullable DeviceCloudProductV2 deviceCloudProductV2) {
        return t.c() || (deviceCloudProductV2 != null && "active".equals(deviceCloudProductV2.getStatus())) || !c();
    }
}
