package a10;

import android.app.Activity;
import com.tplink.libkasanetwork.bean.ALKasaDevice;

/* JADX INFO: compiled from: KasaBulbActivityUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {
    public static void a(Activity activity, ALKasaDevice aLKasaDevice) {
        uz.a aVar = new uz.a(activity, "/kasaplug/plugDetail");
        aVar.e("EXTRA_KEY_DEVICE_ID", aLKasaDevice.getDeviceId());
        aVar.j();
    }
}
