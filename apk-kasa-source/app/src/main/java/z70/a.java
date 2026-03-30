package z70;

import android.text.TextUtils;
import com.tplink.cloud.context.TCAccountBean;
import io.netty.handler.codec.rtsp.RtspHeaders;

/* JADX INFO: compiled from: AccountUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {
    public static String a() {
        String strB = b();
        return !TextUtils.isEmpty(strB) ? strB : RtspHeaders.Names.PUBLIC;
    }

    public static String b() {
        TCAccountBean tCAccountBeanE = u10.a.g().e();
        if (tCAccountBeanE != null) {
            return tCAccountBeanE.getCloudUserName();
        }
        return null;
    }

    public static String c() {
        TCAccountBean tCAccountBeanE = u10.a.g().e();
        if (tCAccountBeanE != null) {
            return tCAccountBeanE.getPassword();
        }
        return null;
    }

    public static String d() {
        TCAccountBean tCAccountBeanE = u10.a.g().e();
        if (tCAccountBeanE != null) {
            return tCAccountBeanE.getToken();
        }
        return null;
    }

    public static String e() {
        String strC = c();
        return strC != null ? a30.g.a(strC) : "";
    }
}
