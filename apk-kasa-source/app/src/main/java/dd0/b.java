package dd0;

import a20.e;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.Nullable;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libiotcloud.bean.cloudvideo.DeviceCloudProductV2;
import com.tplink.libiotcloud.repository.CloudVideoRepository;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libtapocameraapi.repo.CameraSettingRepository;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.model.SdCardInfoCache;
import com.tplink.libtapocameranetwork.model.SdCardStatus;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.repository.base.d;
import df0.l;
import zc0.c;
import ze0.q;

/* JADX INFO: compiled from: CameraWidgetUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class b {

    /* JADX INFO: compiled from: CameraWidgetUtils.java */
    class a implements l<DeviceCloudProductV2, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CloudVideoRepository f74649a;

        a(CloudVideoRepository cloudVideoRepository) {
            this.f74649a = cloudVideoRepository;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean apply(DeviceCloudProductV2 deviceCloudProductV2) throws Exception {
            return this.f74649a.P0(deviceCloudProductV2) ? Boolean.TRUE : Boolean.FALSE;
        }
    }

    /* JADX INFO: renamed from: dd0.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CameraWidgetUtils.java */
    class C0450b implements l<Boolean, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f74650a;

        C0450b(String str) {
            this.f74650a = str;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean apply(Boolean bool) throws Exception {
            SdCardInfoCache sdCardInfoCache = ((CameraSettingRepository) d.e(this.f74650a, CameraSettingRepository.class)).u0().getSdCardInfoCache();
            SdCardStatus status = sdCardInfoCache != null ? sdCardInfoCache.getStatus() : null;
            return Boolean.valueOf(SdCardStatus.NORMAL.equals(status) || SdCardStatus.FULL.equals(status));
        }
    }

    public static q<Boolean> a(String str) {
        TPIoTClientManager.W0(str);
        String strC = c(str);
        String strB = b(str);
        CloudVideoRepository cloudVideoRepository = (CloudVideoRepository) s7.b.a(u10.a.g(), CloudVideoRepository.class);
        return cloudVideoRepository.k0(strB, strC).i0(new a(cloudVideoRepository)).t0(Boolean.FALSE);
    }

    private static String b(String str) {
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(str);
        return baseALIoTDeviceW0 instanceof ALCameraDevice ? ((ALCameraDevice) baseALIoTDeviceW0).getDeviceId() : baseALIoTDeviceW0 instanceof ALKasaDevice ? ((ALKasaDevice) baseALIoTDeviceW0).getDeviceId() : "";
    }

    private static String c(String str) {
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(str);
        return baseALIoTDeviceW0 instanceof ALCameraDevice ? g(str) : baseALIoTDeviceW0 instanceof ALKasaDevice ? e(str) : "";
    }

    public static Bitmap d(String str, Context context) {
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(str);
        Drawable drawableD = baseALIoTDeviceW0 instanceof ALKasaDevice ? e.d(context, str) : baseALIoTDeviceW0 instanceof ALCameraDevice ? l20.b.b(context, str) : null;
        return drawableD == null ? ((BitmapDrawable) context.getDrawable(c.widget_list_camera_avatar)).getBitmap() : ed0.b.a(drawableD);
    }

    @Nullable
    public static String e(String str) {
        ALKasaDevice aLKasaDevice = (ALKasaDevice) TPIoTClientManager.W0(str);
        return (aLKasaDevice == null || aLKasaDevice.getDeviceType() == null) ? "" : aLKasaDevice.getDeviceType();
    }

    public static q<Boolean> f(String str) {
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(str);
        return baseALIoTDeviceW0 instanceof ALKasaDevice ? e.g(str) : baseALIoTDeviceW0 instanceof ALCameraDevice ? l20.b.c(str).i0(new C0450b(str)) : q.h0(Boolean.FALSE);
    }

    @Nullable
    public static String g(String str) {
        ALCameraDevice cameraDevice = TPIoTClientManager.Y0(str).getCameraDevice();
        return (cameraDevice == null || cameraDevice.getDeviceType() == null) ? "" : cameraDevice.getDeviceType();
    }
}
