package db0;

import android.os.Build;
import android.text.TextUtils;
import com.tplink.libtpappcommonmedia.bean.MediaConnectionParam;
import com.tplink.libtpappcommonmedia.bean.TPMediaDevice;
import com.tplink.libtpappcommonmedia.bean.stream.BitStreamType;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libtpstreampreconnect.bean.BaseConnection;
import com.tplink.libtpstreampreconnect.bean.KasaIotConfig;
import com.tplink.libtpstreampreconnect.bean.TalkMode;
import df0.g;
import r90.j;
import ze0.q;

/* JADX INFO: compiled from: NatUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class d {

    /* JADX INFO: compiled from: NatUtils.java */
    static class a implements w90.a {
        a() {
        }

        @Override // w90.a
        public boolean isCipcEnable() {
            return k40.a.j();
        }

        @Override // w90.a
        public boolean isMqttEnable() {
            return k40.a.q();
        }

        @Override // w90.a
        public boolean isOldProcessEnable() {
            return k40.a.r();
        }
    }

    static {
        j.B = t();
    }

    private static MediaConnectionParam c(com.tplink.libtpp2prelay.bean.a param) {
        if (param == null) {
            return null;
        }
        MediaConnectionParam mediaConnectionParam = new MediaConnectionParam();
        mediaConnectionParam.setCloudType(param.c());
        mediaConnectionParam.setResolution(param.p());
        mediaConnectionParam.setStreamType(param.r());
        mediaConnectionParam.setCookie(param.d());
        mediaConnectionParam.setSession(param.q());
        mediaConnectionParam.setPlayerId(param.g());
        mediaConnectionParam.setRelayToken(param.n());
        mediaConnectionParam.setRelayIp(param.l());
        mediaConnectionParam.setRelayHost(param.k());
        mediaConnectionParam.setRelayBussinessUrl(param.j());
        mediaConnectionParam.setLocalReqUrl(param.o() == null ? "" : param.o().f93184b);
        mediaConnectionParam.setRelayReqUrl(param.o() != null ? param.o().f93183a : "");
        mediaConnectionParam.setPreConnectionSuccessTime(param.h());
        mediaConnectionParam.setCustomParams(param.e());
        return mediaConnectionParam;
    }

    public static void d(int portId) {
        q90.b.e(portId);
    }

    public static int e(int portId) {
        return q90.b.f(portId);
    }

    public static int f(int portId) {
        return q90.b.g(portId);
    }

    private static int g(BaseConnection connection, int portId) {
        KasaIotConfig kasaIotConfig = connection.getKasaIotConfig();
        if (kasaIotConfig == null) {
            return -1;
        }
        if (kasaIotConfig.isLocalProxy()) {
            return q90.b.a(portId);
        }
        String deviceId = kasaIotConfig.getDeviceId();
        int iN = n(connection.getMediaType());
        int iM = m(connection.getBitStreamType());
        int iP = p(connection.getConnectionType());
        long startTime = connection.getStartTime();
        long endTime = connection.getEndTime();
        int iO = o(connection.getTalkMode());
        String strF = k40.a.f();
        String appServerUrl = kasaIotConfig.getAppServerUrl();
        appServerUrl.replace(SSLClient.HTTP_PREFIX, "").replace(SSLClient.HTTPS_PREFIX, "");
        return q90.b.b(portId, deviceId, iN, iM, startTime, endTime, null, iO, null, null, null, "admin", strF, appServerUrl, iP, true);
    }

    private static int h(BaseConnection connection, int portId) {
        String str;
        String audioID;
        TPMediaDevice tPMediaDeviceE = m40.c.e(connection.getDeviceIdMD5());
        if (tPMediaDeviceE == null) {
            return -1;
        }
        String deviceId = tPMediaDeviceE.getDeviceId();
        boolean zIsSubDevice = tPMediaDeviceE.isSubDevice();
        int iN = n(connection.getMediaType());
        int iM = m(connection.getBitStreamType());
        int iP = p(connection.getConnectionType());
        long startTime = connection.getStartTime();
        long endTime = connection.getEndTime();
        int[] eventType = connection.getEventType();
        String str2 = null;
        if (!connection.isSupprotFilter()) {
            eventType = null;
        }
        int iO = o(connection.getTalkMode());
        if (zIsSubDevice && 4 == connection.getMediaType()) {
            String type = connection.getType();
            String name = connection.getName();
            audioID = connection.getAudioID();
            str = name;
            str2 = type;
        } else {
            str = null;
            audioID = null;
        }
        return q90.b.b(portId, deviceId, iN, iM, startTime, endTime, eventType, iO, str2, str, audioID, "admin", k40.a.f(), (tPMediaDeviceE.isSupportIoTCloud() ? tPMediaDeviceE.getIotThingUrl() : tPMediaDeviceE.getAppServerUrl()).replace(SSLClient.HTTP_PREFIX, "").replace(SSLClient.HTTPS_PREFIX, ""), iP, tPMediaDeviceE.isSupportRelayK8S());
    }

    public static aa0.b i(int portId) {
        return q90.b.k(portId);
    }

    private static int j(int connectType) {
        return connectType == 16 ? 0 : 1;
    }

    public static int k(BaseConnection connection, int portId) {
        return connection.isKasaDeviceConnection() ? g(connection, portId) : h(connection, portId);
    }

    public static com.tplink.libtpp2prelay.bean.c l(int portId) {
        return q90.b.j(portId);
    }

    private static int m(BitStreamType resolution) {
        return (resolution == null || !resolution.equals(BitStreamType.MAIN_HD)) ? 1 : 0;
    }

    private static int n(int mediaType) {
        int i11 = 1;
        if (mediaType != 1) {
            i11 = 2;
            if (mediaType != 2) {
                i11 = 3;
                if (mediaType != 3) {
                    i11 = 4;
                    if (mediaType != 4) {
                        return 0;
                    }
                }
            }
        }
        return i11;
    }

    public static int o(String talkMode) {
        return TalkMode.AEC.equals(talkMode) ? 2 : 0;
    }

    private static int p(int connectType) {
        return connectType == 16 ? 5000 : 15000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void q(final com.tplink.libtpp2prelay.bean.a param, final MediaConnectionParam mediaConnectionParam, Boolean aBoolean) throws Exception {
        if (aBoolean.booleanValue()) {
            param.F(mediaConnectionParam.getRelayIp());
            param.E(mediaConnectionParam.getRelayHost());
            param.H(mediaConnectionParam.getRelayToken());
            param.v(mediaConnectionParam.getCookie());
            param.D(mediaConnectionParam.getRelayBussinessUrl());
            if (param.o() != null) {
                param.o().f93183a = mediaConnectionParam.getRelayReqUrl();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ q r(String deviceId, final com.tplink.libtpp2prelay.bean.a param, int preConnection) {
        final MediaConnectionParam mediaConnectionParamC = c(param);
        return m40.c.y(deviceId, mediaConnectionParamC, preConnection).G(new g() { // from class: db0.c
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                d.q(param, mediaConnectionParamC, (Boolean) obj);
            }
        });
    }

    private static int s(BaseConnection connection) {
        KasaIotConfig kasaIotConfig = connection.getKasaIotConfig();
        if (kasaIotConfig == null) {
            return -1;
        }
        String str = "TP-Link_Tapo_Android Android " + x40.a.a();
        if (kasaIotConfig.isLocalProxy()) {
            return q90.b.c(kasaIotConfig.getHostIP(), kasaIotConfig.getPort(), n(connection.getMediaType()), kasaIotConfig.getAuthorization(), str);
        }
        String macAddress = kasaIotConfig.getMacAddress();
        String accountUsername = kasaIotConfig.getAccountUsername();
        String accountToken = kasaIotConfig.getAccountToken();
        if (connection.getConnectionType() == 0) {
            accountToken = accountToken + "; tokenType=appSlaveToken";
        }
        String str2 = accountToken;
        String appTerminalID = kasaIotConfig.getAppTerminalID();
        String str3 = Build.MODEL;
        String str4 = String.format("app:%1$s:%2$s", "TP-Link_Tapo_Android", t40.b.f89911b.getUuid());
        int iJ = j(connection.getConnectionType());
        int iN = n(connection.getMediaType());
        return q90.b.d(macAddress, str, accountUsername, str2, appTerminalID, str3, iJ, iN, gb0.a.c(kasaIotConfig.getServerUrl(), kasaIotConfig.getAppServerUrl()), "", "", "", false, str4, k40.a.a(), k40.a.h(), iN != 1 ? iN != 2 ? 19443 : 18443 : 17443, false, connection.isRelayPreConnection(), false);
    }

    private static w90.a t() {
        return new a();
    }

    public static int u(BaseConnection connection) {
        if (TextUtils.isEmpty(k40.a.e())) {
            return -1;
        }
        if (connection.isKasaDeviceConnection()) {
            return s(connection);
        }
        if (connection.getConnectionType() == 16) {
            return v(connection);
        }
        if (connection.getConnectionType() == 0) {
            return w(connection);
        }
        return -1;
    }

    private static int v(BaseConnection connection) {
        TPMediaDevice tPMediaDeviceE = m40.c.e(connection.getDeviceIdMD5());
        if (tPMediaDeviceE == null) {
            return -1;
        }
        boolean zIsSubDevice = tPMediaDeviceE.isSubDevice();
        String str = "TP-Link_Tapo_Android Android " + x40.a.a();
        String deviceMac = tPMediaDeviceE.getDeviceMac();
        String strB = k40.a.b();
        String strE = k40.a.e();
        String uuid = t40.b.f89911b.getUuid();
        String str2 = Build.MODEL;
        int iJ = j(connection.getConnectionType());
        int iN = n(connection.getMediaType());
        k40.a.i();
        String iotThingUrl = tPMediaDeviceE.isSupportIoTCloud() ? tPMediaDeviceE.getIotThingUrl() : tPMediaDeviceE.getAppServerUrl();
        String strC = k40.a.c();
        return q90.b.d(deviceMac, str, strB, strE, uuid, str2, iJ, iN, gb0.a.c(strC, iotThingUrl), "", gb0.a.a(strC, iotThingUrl), "", tPMediaDeviceE.isSupportIoTCloud(), String.format("app:%1$s:%2$s", "TP-Link_Tapo_Android", uuid), k40.a.a(), k40.a.h(), 0, zIsSubDevice, connection.isRelayPreConnection(), k40.a.t());
    }

    private static int w(BaseConnection connection) {
        TPMediaDevice tPMediaDeviceE = m40.c.e(connection.getDeviceIdMD5());
        if (tPMediaDeviceE == null) {
            return -1;
        }
        boolean zIsSubDevice = tPMediaDeviceE.isSubDevice();
        String str = "TP-Link_Tapo_Android Android " + x40.a.a();
        String deviceMac = tPMediaDeviceE.getDeviceMac();
        String strB = k40.a.b();
        String strE = k40.a.e();
        if (zIsSubDevice) {
            if (tPMediaDeviceE.isUserRoleTypeDevice()) {
                strE = k40.a.e() + "; tokenType=appSlaveSubDeviceToken";
            } else {
                strE = k40.a.e() + "; tokenType=appSubDeviceToken";
            }
        } else if (tPMediaDeviceE.isUserRoleTypeDevice()) {
            strE = k40.a.e() + "; tokenType=appSlaveToken";
        }
        String uuid = t40.b.f89911b.getUuid();
        String str2 = Build.MODEL;
        int iJ = j(connection.getConnectionType());
        int iN = n(connection.getMediaType());
        k40.a.i();
        String iotThingUrl = tPMediaDeviceE.isSupportIoTCloud() ? tPMediaDeviceE.getIotThingUrl() : tPMediaDeviceE.getAppServerUrl();
        String strC = k40.a.c();
        String strB2 = gb0.a.b(strC, iotThingUrl);
        String strG = k40.a.g();
        String strA = TextUtils.isEmpty(strG) ? gb0.a.a(strC, iotThingUrl) : strG;
        String strA2 = k40.a.a();
        String strH = k40.a.h();
        boolean zIsSupportIoTCloud = tPMediaDeviceE.isSupportIoTCloud();
        String str3 = String.format("app:%1$s:%2$s", "TP-Link_Tapo_Android", uuid);
        w90.b bVar = new w90.b() { // from class: db0.b
            @Override // w90.b
            public final q a(String str4, com.tplink.libtpp2prelay.bean.a aVar, int i11) {
                return d.r(str4, aVar, i11);
            }
        };
        int iD = q90.b.d(deviceMac, str, strB, strE, uuid, str2, iJ, iN, strB2 + ":80", strB2 + ":443", strA, "--client-stream-boundary--", zIsSupportIoTCloud, str3, strA2, strH, 0, zIsSubDevice, connection.isRelayPreConnection(), k40.a.t());
        q90.b.m(iD, bVar);
        return iD;
    }

    public static void x(int portId, o90.a callback) {
        q90.b.l(portId, callback);
    }
}
