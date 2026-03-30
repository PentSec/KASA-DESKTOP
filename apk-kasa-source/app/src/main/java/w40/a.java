package w40;

import com.tplink.libtpappcommonmedia.bean.stream.BitStreamType;
import t40.b;

/* JADX INFO: compiled from: DataBaseUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {
    public static BitStreamType a(String deviceIdMD5) {
        return b.f89911b.getBitStreamType(deviceIdMD5);
    }

    public static boolean b(String deviceIdMD5) {
        return b.f89911b.isAutoStream(deviceIdMD5);
    }

    public static void c(String deviceIdMD5, boolean isAutoStream) {
        b.f89911b.storeAutoStream(deviceIdMD5, isAutoStream);
    }

    public static void d(String deviceIdMD5, BitStreamType bitStreamType) {
        b.f89911b.storeBitStreamType(deviceIdMD5, bitStreamType);
    }

    public static void e(String deviceIdMD5, String timestamp, final String filePath, int duration) {
        b.f89911b.storeFileMemory(deviceIdMD5, timestamp, filePath, duration);
    }

    public static void f(String deviceIdMD5, String uri) {
        b.f89911b.storePreImageUrl(deviceIdMD5, uri);
    }
}
