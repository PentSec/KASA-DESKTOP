package n40;

import com.tplink.libtpappcommonmedia.bean.stream.BitStreamType;
import java.util.HashMap;
import m40.c;
import v70.d;

/* JADX INFO: compiled from: DisplayMediaUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f83177a = "a";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final HashMap<String, BitStreamType> f83178b = new HashMap<>();

    public static void a(String deviceIdMD5, w70.a<BitStreamType> listener) {
        if (c.w(deviceIdMD5)) {
            BitStreamType bitStreamTypeA = w40.a.a(deviceIdMD5);
            boolean z11 = !c.l(deviceIdMD5);
            if (bitStreamTypeA == null) {
                bitStreamTypeA = z11 ? BitStreamType.MINOR_VGA : BitStreamType.MAIN_HD;
                w40.a.d(deviceIdMD5, bitStreamTypeA);
            }
            listener.a(bitStreamTypeA);
            return;
        }
        HashMap<String, BitStreamType> map = f83178b;
        BitStreamType bitStreamType = map.get(deviceIdMD5);
        if (bitStreamType != null) {
            d.c(f83177a, "use last display resolution:" + bitStreamType);
            listener.a(bitStreamType);
            return;
        }
        if (!c.l(deviceIdMD5)) {
            String str = f83177a;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("remote device, default resolution:");
            BitStreamType bitStreamType2 = BitStreamType.MINOR_VGA;
            sb2.append(bitStreamType2);
            d.c(str, sb2.toString());
            map.put(deviceIdMD5, bitStreamType2);
            listener.a(bitStreamType2);
            return;
        }
        BitStreamType bitStreamTypeA2 = w40.a.a(deviceIdMD5);
        if (bitStreamTypeA2 == null) {
            bitStreamTypeA2 = BitStreamType.MAIN_HD;
            d.c(f83177a, "local device, default resolution:" + bitStreamTypeA2);
        }
        map.put(deviceIdMD5, bitStreamTypeA2);
        listener.a(bitStreamTypeA2);
    }

    public static BitStreamType b(String deviceIdMD5) {
        return c.e(deviceIdMD5) == null ? BitStreamType.MINOR_VGA : !c.l(deviceIdMD5) ? BitStreamType.MINOR_VGA : BitStreamType.MAIN_HD;
    }

    public static boolean c(String deviceIdMD5) {
        if (c.w(deviceIdMD5)) {
            return w40.a.b(deviceIdMD5);
        }
        return false;
    }

    public static void d(String deviceIdMD5, boolean isAutoStream) {
        if (c.w(deviceIdMD5)) {
            w40.a.c(deviceIdMD5, isAutoStream);
        }
    }

    public static void e(String deviceIdMD5, BitStreamType bitStreamType) {
        if (c.w(deviceIdMD5)) {
            w40.a.d(deviceIdMD5, bitStreamType);
            return;
        }
        f83178b.put(deviceIdMD5, bitStreamType);
        if (c.l(deviceIdMD5)) {
            w40.a.d(deviceIdMD5, bitStreamType);
        }
    }
}
