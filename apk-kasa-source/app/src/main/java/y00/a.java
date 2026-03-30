package y00;

import android.app.Activity;
import com.tplink.libkasanetwork.bean.ALKasaDevice;

/* JADX INFO: compiled from: KasaUIActivityUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {
    public static boolean a(Activity activity, ALKasaDevice aLKasaDevice) {
        if (aLKasaDevice.isKasaCamera()) {
            b10.a.e(activity, aLKasaDevice);
            return true;
        }
        if (aLKasaDevice.isKasaPlug() || aLKasaDevice.isKasaREPlug()) {
            d10.a.a(activity, aLKasaDevice);
            return true;
        }
        if (aLKasaDevice.isKasaBulb()) {
            a10.a.a(activity, aLKasaDevice);
            return true;
        }
        if (aLKasaDevice.isKasaHub()) {
            c10.a.a(activity, aLKasaDevice);
            return true;
        }
        if (!aLKasaDevice.isKasaRouter()) {
            return false;
        }
        f10.a.a(activity, aLKasaDevice);
        return true;
    }

    public static void b(Activity activity, String str) {
        uz.a aVar = new uz.a(activity, "/kasaDeviceOB/kasaDeviceOnboarding");
        aVar.e("EXTRA_KEY_ADD_DEVICE_TYPE", str);
        aVar.j();
    }
}
