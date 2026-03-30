package h10;

import android.content.Context;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;

/* JADX INFO: compiled from: TapoCameraUIActivityUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {
    public static void a(Context context, String str) {
        if (k.a() != 0) {
            uz.a aVar = new uz.a(context, "/tapocamera/play/videoPlay");
            aVar.i(67108864);
            aVar.e("device_id_md5", str);
            aVar.j();
            return;
        }
        if (context == null) {
            return;
        }
        uz.a aVar2 = new uz.a(context, "/welcome/startup");
        aVar2.i(268435456);
        aVar2.e("device_id_md5", str);
        aVar2.f("EXTRA_KEY_FROM_TAPO_CAMERA_WIDGET_GO_LIVE", true);
        aVar2.j();
    }

    public static void b(Context context, String str) {
        if (k.a() != 0) {
            uz.a aVar = new uz.a(context, "/tapocamera/cloudVideo/cameraCloudVideo");
            ALCameraDevice aLCameraDevice = (ALCameraDevice) TPIoTClientManager.W0(str);
            if (aLCameraDevice != null) {
                aVar.e("cloud_video_device_id", aLCameraDevice.getDeviceId());
                aVar.j();
                return;
            }
            return;
        }
        if (context == null) {
            return;
        }
        uz.a aVar2 = new uz.a(context, "/welcome/startup");
        ALCameraDevice aLCameraDevice2 = (ALCameraDevice) TPIoTClientManager.W0(str);
        aVar2.i(268435456);
        if (aLCameraDevice2 != null) {
            aVar2.e("cloud_video_device_id", aLCameraDevice2.getDeviceId());
            aVar2.f("EXTRA_KEY_FROM_TAPO_CAMERA_WIDGET_VIEW_CLIPS", true);
            aVar2.j();
        }
    }

    public static void c(Context context, String str) {
        if (k.a() != 0) {
            uz.a aVar = new uz.a(context, "/tapocamera/play/PlaybackAndMemoriesActivity");
            aVar.e("device_id_md5", str);
            aVar.j();
        } else {
            if (context == null) {
                return;
            }
            uz.a aVar2 = new uz.a(context, "/welcome/startup");
            aVar2.i(268435456);
            aVar2.e("device_id_md5", str);
            aVar2.f("EXTRA_KEY_FROM_TAPO_CAMERA_WIDGET_VIEW_CLIPS", true);
            aVar2.j();
        }
    }
}
