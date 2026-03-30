package uo;

import com.tplink.cloud.context.TCAccountBean;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.util.List;

/* JADX INFO: compiled from: CameraConnFirebaseUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class d {
    public static void a(String str, List<Object> list) {
        ALCameraDevice cameraDevice = TPIoTClientManager.Y0(str).getCameraDevice();
        TCAccountBean tCAccountBeanE = u10.a.g().e();
        if (cameraDevice == null || tCAccountBeanE == null) {
            return;
        }
        po.b bVar = new po.b(cameraDevice.getDeviceType(), cameraDevice.getDeviceModel(), str, cameraDevice.getDeviceFwVer(), cameraDevice.getHardwareVersion(), cameraDevice.getDeviceLocation());
        for (Object obj : list) {
            po.a aVar = new po.a();
            aVar.c(bVar);
            aVar.b(obj);
            aVar.a(tCAccountBeanE.getAccountId());
            aVar.d(ac0.a.h(tCAccountBeanE.getEmail()));
            String strG = xc0.b.g(aVar);
            qb0.a.f("CameraConnFirebase", "" + strG);
            f00.e.a().e("camera_player", "connection", strG);
        }
    }
}
