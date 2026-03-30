package j80;

import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplinkra.common.utils.TextUtils;

/* JADX INFO: compiled from: AppStateUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class b {
    public static boolean a() {
        if (TextUtils.a(u10.a.j())) {
            return false;
        }
        return ((TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class)).W1();
    }

    public static boolean b() {
        return !TextUtils.a(u10.a.j());
    }
}
