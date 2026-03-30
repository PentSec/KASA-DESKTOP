package d10;

import android.app.Activity;
import com.tplink.libkasanetwork.bean.ALKasaDevice;

/* JADX INFO: compiled from: KasaPlugActivityUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {
    public static void a(Activity activity, ALKasaDevice aLKasaDevice) {
        uz.a aVar = aLKasaDevice.isKasaREPlug() ? new uz.a(activity, "/kasaplug/REPlugDetail") : e20.a.e(aLKasaDevice.getDeviceContext()) ? new uz.a(activity, "/kasaplug/plugClassADetail") : new uz.a(activity, "/kasaplug/plugDetail");
        aVar.e("EXTRA_KEY_DEVICE_ID", aLKasaDevice.getDeviceId());
        aVar.j();
    }
}
