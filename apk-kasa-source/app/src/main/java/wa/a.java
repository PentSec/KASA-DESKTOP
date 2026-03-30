package wa;

import androidx.annotation.Nullable;
import com.tplinkra.iot.IOTResponse;

/* JADX INFO: compiled from: DeviceAuthenticationUtil.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {
    public static boolean a(IOTResponse iOTResponse) {
        if (iOTResponse != null) {
            return c(iOTResponse.getErrorCode(), iOTResponse.getMsg());
        }
        return false;
    }

    public static boolean b(@Nullable Integer num) {
        if (num == null) {
            return false;
        }
        return num.intValue() == -10007 || num.intValue() == 401 || num.intValue() == -20651;
    }

    private static boolean c(@Nullable Integer num, String str) {
        return b(num) || d(str);
    }

    private static boolean d(String str) {
        return "Unauthorized Error".equals(str);
    }

    public static boolean e(Integer num) {
        return num != null && (b(num) || num.intValue() == -20580);
    }
}
