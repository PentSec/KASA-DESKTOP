package z70;

import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;

/* JADX INFO: compiled from: MemoryDeviceUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class r {
    public static boolean a(String str) {
        return (str == null || ((TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class)).s1(str) == null) ? false : true;
    }
}
