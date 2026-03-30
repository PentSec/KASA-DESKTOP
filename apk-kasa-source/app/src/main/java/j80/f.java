package j80;

import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: TapoOBKasaDeviceSerializeUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class f {
    public static void a(String str) {
        w10.d.j(str, "tapo_ob_kasa_device_displayed", "tapo_ob_kasa_device_displayed");
    }

    public static List<String> b(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            return w10.d.e(str, "tapo_ob_kasa_device_displayed", "tapo_ob_kasa_device_displayed", String.class);
        } catch (Exception e11) {
            qb0.a.f("restoreDisplayedTapoOBKasaDevice deviceIdLists ", Log.getStackTraceString(e11));
            return arrayList;
        }
    }

    public static void c(String str, List<String> list) throws Throwable {
        if (list != null) {
            w10.d.m(str, list, "tapo_ob_kasa_device_displayed", "tapo_ob_kasa_device_displayed");
        }
    }
}
