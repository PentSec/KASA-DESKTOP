package hd0;

import a20.e;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import f30.d;
import zc0.c;
import ze0.q;

/* JADX INFO: compiled from: WidgetOnOffUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class b {
    public static Bitmap a(String str, Context context) {
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(str);
        Drawable drawableD = baseALIoTDeviceW0 instanceof ALKasaDevice ? e.d(context, str) : (!(baseALIoTDeviceW0 instanceof ALCameraDevice) && (baseALIoTDeviceW0 instanceof ALIoTDevice)) ? d.d(context, str) : null;
        return drawableD == null ? ((BitmapDrawable) context.getDrawable(c.widget_list_switch_avatar)).getBitmap() : ed0.b.a(drawableD);
    }

    public static Bitmap b(String str, Context context) {
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(str);
        Drawable drawableD = baseALIoTDeviceW0 instanceof ALKasaDevice ? e.d(context, str) : (!(baseALIoTDeviceW0 instanceof ALCameraDevice) && (baseALIoTDeviceW0 instanceof ALIoTDevice)) ? d.d(context, str) : null;
        return drawableD == null ? ((BitmapDrawable) context.getDrawable(c.widget_list_plug_avatar)).getBitmap() : ed0.b.a(drawableD);
    }

    public static q<Boolean> c(String str, boolean z11) {
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(str);
        if (baseALIoTDeviceW0 instanceof ALKasaDevice) {
            qb0.a.d("WidgetPlugUtils", "onReceive ALKasaDevice");
            return e.m((ALKasaDevice) baseALIoTDeviceW0, z11);
        }
        if ((baseALIoTDeviceW0 instanceof ALCameraDevice) || !(baseALIoTDeviceW0 instanceof ALIoTDevice)) {
            return q.h0(Boolean.FALSE);
        }
        qb0.a.d("WidgetPlugUtils", "onReceive ALIoTDevice");
        return d.l((ALIoTDevice) baseALIoTDeviceW0, z11);
    }
}
