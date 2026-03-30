package e10;

import android.app.Activity;
import com.tplink.libkasanetwork.bean.ALKasaDevice;

/* JADX INFO: compiled from: KasaREActivityUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {
    public static void a(Activity activity, ALKasaDevice aLKasaDevice) {
        uz.a aVar = new uz.a(activity, "/kasarangeextender/changePassword");
        aVar.e("EXTRA_KEY_DEVICE_ID", aLKasaDevice.getDeviceId());
        aVar.j();
    }

    public static void b(Activity activity, ALKasaDevice aLKasaDevice) {
        uz.a aVar = new uz.a(activity, "/kasarangeextender/reDetail");
        aVar.e("EXTRA_KEY_DEVICE_ID", aLKasaDevice.getDeviceId());
        aVar.j();
    }
}
