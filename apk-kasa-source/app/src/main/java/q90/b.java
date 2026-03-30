package q90;

import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libtpp2pcommon.enumpkg.Resolution;
import v70.d;

/* JADX INFO: compiled from: NatMiddleWareWrapper.java */
/* JADX INFO: loaded from: classes6.dex */
public class b {
    public static int a(int id2) {
        return b(id2, "", 0, Resolution.HD.getKey(), 0L, 0L, null, 0, "", "", "", "", "", "", 0, false);
    }

    public static int b(int id2, String deviceId, int streamType, int resolution, long startTime, long endTime, int[] eventType, int audioMode, String usrAudioType, String usrAudiName, String usrAudioID, String username, String password, String cloudControlHost, int timeout, boolean isSupportRelayK8S) {
        m90.b bVar = new m90.b();
        String strReplace = cloudControlHost.replace(SSLClient.HTTP_PREFIX, "").replace(SSLClient.HTTPS_PREFIX, "");
        bVar.y(deviceId);
        bVar.B(startTime);
        bVar.u(endTime);
        bVar.v(eventType);
        bVar.s(audioMode);
        bVar.r(username);
        bVar.A(password);
        bVar.w(strReplace.replace(SSLClient.HTTP_PREFIX, "").replace(SSLClient.HTTPS_PREFIX, ""));
        bVar.x(strReplace.replace(SSLClient.HTTP_PREFIX, "").replace(SSLClient.HTTPS_PREFIX, ""));
        bVar.C(isSupportRelayK8S);
        bVar.F(usrAudioType);
        bVar.E(usrAudiName);
        bVar.D(usrAudioID);
        int iK = a.e().k(id2, bVar, streamType, resolution, timeout);
        d.a("local server port:" + iK);
        return iK;
    }

    public static int c(String localIp, int localPort, int streamType, String authorization, String clientType) {
        m90.a aVar = new m90.a();
        aVar.F(localIp);
        aVar.G(localPort);
        aVar.z(authorization);
        aVar.E(true);
        aVar.Q(streamType);
        return a.e().a(aVar, "", clientType, 2, false, false);
    }

    public static int d(String str, String str2, String str3, String str4, String str5, String str6, int i11, int i12, String str7, String str8, String str9, String str10, boolean z11, String str11, String str12, String str13, int i13, boolean z12, boolean z13, boolean z14) {
        m90.a aVar = new m90.a();
        aVar.x(str3);
        aVar.J(str5);
        aVar.I(str6);
        aVar.R(str4);
        aVar.Q(i12);
        aVar.K(0);
        aVar.S(3);
        aVar.P(str7.replace(":80", "").replace(SSLClient.HTTP_PREFIX, "").replace(SSLClient.HTTPS_PREFIX, ""));
        aVar.C(str8.replace(":443", "").replace(SSLClient.HTTP_PREFIX, "").replace(SSLClient.HTTPS_PREFIX, ""));
        aVar.L(str9.replace(SSLClient.HTTP_PREFIX, "").replace(SSLClient.HTTPS_PREFIX, ""));
        aVar.M("");
        aVar.A(str10);
        aVar.D(z11 ? 1 : 0);
        aVar.y(str11);
        aVar.w(str12);
        aVar.O(str13);
        aVar.N(z14);
        if (i13 > 0) {
            aVar.H(i13);
        }
        d.c("stunServerIp", str7);
        return a.e().a(aVar, str, str2, i11, z12, z13);
    }

    public static void e(int portId) {
        if (portId >= 0) {
            a.e().b(portId);
        }
    }

    public static int f(int portId) {
        return a.e().c(portId);
    }

    public static int g(int portId) {
        return a.e().d(portId);
    }

    public static int h() {
        return aa0.a.d().b();
    }

    public static int i(String deviceId) {
        return aa0.a.d().c(deviceId);
    }

    public static com.tplink.libtpp2prelay.bean.c j(int id2) {
        return a.e().g(id2);
    }

    public static aa0.b k(int id2) {
        return a.e().h(id2);
    }

    public static void l(int portId, o90.a callback) {
        a.e().i(portId, callback);
    }

    public static void m(int id2, w90.b callback) {
        a.e().j(id2, callback);
    }
}
