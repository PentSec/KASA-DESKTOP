package g80;

import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: TapoAppUpdateUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class q {
    public static boolean a() {
        return r10.d.H0().c("sp_has_already_filter_old_camera" + w10.c.k(), false);
    }

    public static boolean b(String str) {
        return r10.d.H0().c("sp_is_old_camera" + w10.c.k() + str, false);
    }

    public static void c(List<BaseALIoTDevice> list) {
        Iterator<BaseALIoTDevice> it = list.iterator();
        while (it.hasNext()) {
            e(it.next().getDeviceIdMD5(), true);
        }
        d(true);
    }

    public static void d(boolean z11) {
        r10.d.H0().h("sp_has_already_filter_old_camera" + w10.c.k(), z11);
    }

    public static void e(String str, boolean z11) {
        r10.d.H0().h("sp_is_old_camera" + w10.c.k() + str, z11);
    }
}
