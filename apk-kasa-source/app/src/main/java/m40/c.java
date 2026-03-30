package m40;

import com.tplink.libtpappcommonmedia.bean.MediaConnectionParam;
import com.tplink.libtpappcommonmedia.bean.TPMediaDevice;
import ze0.q;

/* JADX INFO: compiled from: MediaDeviceUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class c {
    public static boolean A(String deviceIdMD5) {
        return t40.b.f89911b.playerUseNs(deviceIdMD5);
    }

    public static q<Boolean> B(String deviceIdMD5, String playerId, String type) {
        return t40.b.f89911b.resetConnection(deviceIdMD5, playerId, type);
    }

    public static boolean C(String deviceIdMD5) {
        return t40.b.f89911b.speakerMIC(deviceIdMD5);
    }

    public static boolean D(String deviceIdMD5) {
        return t40.b.f89911b.speakerUseAec(deviceIdMD5);
    }

    public static boolean E(String deviceIdMD5) {
        return t40.b.f89911b.speakerUseHs(deviceIdMD5);
    }

    public static boolean F(String deviceIdMD5) {
        return t40.b.f89911b.speakerUseNs(deviceIdMD5);
    }

    public static boolean G(String deviceIdMD5) {
        return t40.b.f89911b.supportEndTag(deviceIdMD5);
    }

    public static boolean a() {
        return t40.b.f89911b.forbidP2P();
    }

    public static boolean b() {
        return t40.b.f89911b.forbidRelay();
    }

    public static q<v70.a> c(String deviceIdMD5) {
        return t40.b.f89911b.getAesEncryptKey(deviceIdMD5);
    }

    public static String d(String deviceIdMD5) {
        String strH;
        return (deviceIdMD5 == null || (strH = b.f82506a.h(deviceIdMD5)) == null) ? "" : strH;
    }

    public static TPMediaDevice e(String deviceIdMD5) {
        if (deviceIdMD5 == null) {
            return null;
        }
        return b.f82506a.i(deviceIdMD5);
    }

    public static String f() {
        return t40.b.f89911b.getUuid();
    }

    public static String g(String deviceIdMD5) {
        return t40.b.f89911b.getPskId(deviceIdMD5);
    }

    public static String h(String deviceIdMD5) {
        return t40.b.f89911b.getPskPwd(deviceIdMD5);
    }

    public static String i(String deviceIdMD5) {
        String strB;
        return (deviceIdMD5 == null || (strB = b.f82506a.b(deviceIdMD5)) == null) ? "" : strB;
    }

    public static String j(String deviceIdMD5) {
        String strL;
        return (deviceIdMD5 == null || (strL = b.f82506a.l(deviceIdMD5)) == null) ? "" : strL;
    }

    public static boolean k(String deviceIdMD5) {
        if (deviceIdMD5 == null) {
            return true;
        }
        return b.f82506a.k(deviceIdMD5);
    }

    public static boolean l(String deviceIdMD5) {
        if (deviceIdMD5 == null) {
            return false;
        }
        return b.f82506a.c(deviceIdMD5);
    }

    public static boolean m(String deviceIdMD5) {
        if (deviceIdMD5 == null) {
            return false;
        }
        return l(deviceIdMD5) || n(deviceIdMD5);
    }

    public static boolean n(String deviceIdMD5) {
        if (deviceIdMD5 == null) {
            return false;
        }
        return b.f82506a.d(deviceIdMD5);
    }

    public static boolean o() {
        return t40.b.f89911b.isFFmpegCanary();
    }

    public static boolean p() {
        return t40.b.f89911b.isForceSoftDecode();
    }

    public static boolean q(String deviceIdMD5) {
        TPMediaDevice tPMediaDeviceE;
        if (deviceIdMD5 == null || (tPMediaDeviceE = e(deviceIdMD5)) == null || tPMediaDeviceE.getModel() == null) {
            return false;
        }
        return tPMediaDeviceE.getModel().startsWith("C100") || tPMediaDeviceE.getModel().startsWith("C200") || tPMediaDeviceE.getModel().startsWith("TC60") || tPMediaDeviceE.getModel().startsWith("TC70");
    }

    public static boolean r(String deviceIdMD5) {
        if (deviceIdMD5 == null) {
            return false;
        }
        return b.f82506a.g(deviceIdMD5);
    }

    public static boolean s(String deviceIdMD5) {
        if (deviceIdMD5 == null) {
            return false;
        }
        return b.f82506a.e(deviceIdMD5);
    }

    public static boolean t(String deviceIdMD5) {
        if (deviceIdMD5 == null) {
            return false;
        }
        return b.f82506a.f(deviceIdMD5);
    }

    public static boolean u(String deviceIdMD5) {
        return t40.b.f89911b.isSoftwareDecode(deviceIdMD5);
    }

    public static boolean v(String deviceIdMD5) {
        TPMediaDevice tPMediaDeviceE;
        return (deviceIdMD5 == null || (tPMediaDeviceE = e(deviceIdMD5)) == null || !tPMediaDeviceE.isSubDevice()) ? false : true;
    }

    public static boolean w(String deviceIdMD5) {
        if (deviceIdMD5 == null) {
            return false;
        }
        return b.f82506a.a(deviceIdMD5);
    }

    public static boolean x(String deviceIdMD5) {
        if (deviceIdMD5 == null) {
            return false;
        }
        return b.f82506a.j(deviceIdMD5);
    }

    public static q<Boolean> y(String deviceId, MediaConnectionParam param, int preConnection) {
        return t40.b.f89911b.mqttGetUrl(deviceId, param, preConnection);
    }

    public static boolean z(String deviceIdMD5) {
        return t40.b.f89911b.playerUseHs(deviceIdMD5);
    }
}
