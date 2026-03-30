package b10;

import android.app.Activity;
import android.content.Context;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libkasanetwork.bean.ALKasaDevice;

/* JADX INFO: compiled from: KasaCameraActivityUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {
    public static void a(Activity activity, String str, String str2, String str3) {
        uz.a aVar = new uz.a(activity, "/kasacamera/cloudVideo/cameraCloudVideo");
        aVar.e("EXTRA_KEY_DEVICE_ID", str);
        aVar.e("cloud_video_device_model", str2);
        aVar.e("cloud_video_device_name", str3);
        aVar.j();
    }

    public static void b(Context context, String str, String str2) {
        if (k.a() != 0) {
            uz.a aVar = new uz.a(context, "/kasacamera/clip/cameraClip");
            aVar.e("EXTRA_CLIP_DATA", str);
            aVar.e("EXTRA_FILTER", str2);
            aVar.j();
            return;
        }
        if (context == null) {
            return;
        }
        uz.a aVar2 = new uz.a(context, "/welcome/startup");
        aVar2.i(268435456);
        aVar2.e("EXTRA_CLIP_DATA", str);
        aVar2.e("EXTRA_FILTER", str2);
        aVar2.j();
    }

    public static void c(Activity activity, String str, String str2, String str3, long j11) {
        uz.a aVar = new uz.a(activity, "/kasacamera/cloudVideo/cameraCloudVideo");
        aVar.e("EXTRA_KEY_DEVICE_ID", str);
        if (str2 != null) {
            aVar.e("cloud_video_m3u8", str2);
            aVar.e("cloud_video_uuid", str3);
            aVar.c("cloud_video_duration", j11 * 1000);
        }
        aVar.j();
    }

    public static void d(Context context, String str, String str2, String str3, long j11) {
        if (k.a() != 0) {
            uz.a aVar = new uz.a(context, "/kasacamera/cloudVideo/cameraCloudVideo");
            aVar.e("EXTRA_KEY_DEVICE_ID", str);
            if (str2 != null) {
                aVar.e("cloud_video_m3u8", str2);
                aVar.e("cloud_video_uuid", str3);
                aVar.c("cloud_video_duration", j11 * 1000);
            }
            aVar.j();
            return;
        }
        if (context == null) {
            return;
        }
        uz.a aVar2 = new uz.a(context, "/welcome/startup");
        aVar2.i(268435456);
        aVar2.e("EXTRA_KEY_DEVICE_ID", str);
        if (str2 != null) {
            aVar2.e("cloud_video_m3u8", str2);
            aVar2.e("cloud_video_uuid", str3);
            aVar2.c("cloud_video_duration", j11 * 1000);
        }
        aVar2.j();
    }

    public static void e(Activity activity, ALKasaDevice aLKasaDevice) {
        uz.a aVar = new uz.a(activity, "/kasacamera/play/videoPlay");
        aVar.e("EXTRA_KEY_DEVICE_ID", aLKasaDevice.getDeviceId());
        aVar.f("EXTRA_IS_WATCH_LIVE", false);
        aVar.f("EXTRA_FORCE_LANDSCAPE", false);
        aVar.f("EXTRA_SHOW_CLIP_STILL_PROCESSING", false);
        aVar.j();
    }

    public static void f(Context context, String str) {
        if (k.a() != 0) {
            uz.a aVar = new uz.a(context, "/kasacamera/play/videoPlay");
            aVar.i(67108864);
            aVar.e("EXTRA_KEY_DEVICE_ID", str);
            aVar.f("EXTRA_IS_WATCH_LIVE", false);
            aVar.f("EXTRA_FORCE_LANDSCAPE", false);
            aVar.f("EXTRA_SHOW_CLIP_STILL_PROCESSING", false);
            aVar.j();
            return;
        }
        if (context == null) {
            return;
        }
        uz.a aVar2 = new uz.a(context, "/welcome/startup");
        aVar2.i(268435456);
        aVar2.e("EXTRA_KEY_DEVICE_ID", str);
        aVar2.f("EXTRA_IS_WATCH_LIVE", false);
        aVar2.f("EXTRA_FORCE_LANDSCAPE", false);
        aVar2.f("EXTRA_SHOW_CLIP_STILL_PROCESSING", false);
        aVar2.j();
    }

    public static void g(Activity activity, String str, String str2) {
        uz.a aVar = new uz.a(activity, "/kasacamera/memories/playback");
        aVar.e("EXTRA_KEY_DEVICE_ID", str);
        aVar.e("EXTRA_KEY_TIME_STAMP", str2);
        aVar.j();
    }
}
