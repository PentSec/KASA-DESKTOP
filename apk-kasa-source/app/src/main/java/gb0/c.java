package gb0;

import android.text.TextUtils;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libtpmediastatistics.stat.CameraConnInfo;
import com.tplink.libtpmediastatistics.stat.ConnInfoCollect;
import com.tplink.libtpmediastatistics.stat.StatInstance;
import com.tplink.libtpmediastatistics.stat.StatStreamType;
import com.tplink.libtpstreampreconnect.bean.Status;
import df0.g;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import v70.d;
import ze0.q;

/* JADX INFO: compiled from: UpnpUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class c {
    public static Status b(String deviceIdMD5, int mediaType) throws Throwable {
        ConnInfoCollect connInfoCollect;
        CameraConnInfo cameraConnInfo;
        StatStreamType statStreamTypeE = e(mediaType);
        if (statStreamTypeE != null) {
            connInfoCollect = StatInstance.getInstance().getConnInfoCollect(deviceIdMD5, statStreamTypeE);
            if (connInfoCollect == null) {
                connInfoCollect = new ConnInfoCollect();
                StatInstance.getInstance().insertConnInfoCollect(deviceIdMD5, statStreamTypeE, connInfoCollect);
            }
            cameraConnInfo = new CameraConnInfo();
        } else {
            connInfoCollect = null;
            cameraConnInfo = null;
        }
        if (cameraConnInfo != null) {
            cameraConnInfo.setStartTime(Long.valueOf(System.currentTimeMillis()));
        }
        HashMap map = new HashMap();
        map.put("Content-Type", "multipart/mixed; boundary=--client-stream-boundary--");
        String strF = f(deviceIdMD5);
        int iG = g(deviceIdMD5);
        d.c("UpnpUtils", "ip " + strF + " ---------port " + iG);
        if (TextUtils.isEmpty(strF) || iG < 0) {
            return Status.unknown;
        }
        int iO = o(d(strF, iG), SSLClient.HTTP_POST, map);
        d.c("UpnpUtils", "is connection success " + iO);
        if (cameraConnInfo != null) {
            if (iO == 0) {
                cameraConnInfo.setPreparedTime(Long.valueOf(System.currentTimeMillis()));
                cameraConnInfo.setSucTime(Long.valueOf(System.currentTimeMillis()));
            } else if (iO == 2) {
                cameraConnInfo.setPreparedTime(Long.valueOf(System.currentTimeMillis()));
                cameraConnInfo.setFailReason("unknown");
            } else {
                cameraConnInfo.setFailTime(Long.valueOf(System.currentTimeMillis()));
                cameraConnInfo.setFailReason("-2");
            }
        }
        if (connInfoCollect != null) {
            connInfoCollect.addUpnpConnInfoList(cameraConnInfo);
        }
        return iO != 0 ? iO != 1 ? iO != 2 ? Status.unknown : Status.unknown : Status.failed : Status.success;
    }

    public static void c(final String deviceIdMD5, int mediaType, final Runnable successCallback) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        q.h0(Integer.valueOf(mediaType)).G(new g() { // from class: gb0.b
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                c.l(deviceIdMD5, successCallback, (Integer) obj);
            }
        }).E(new bb.d()).R0(jf0.a.c()).L0();
    }

    private static String d(String ip2, int port) {
        return SSLClient.HTTP_PREFIX + ip2 + SSLClient.COLON + port + "/stream";
    }

    private static StatStreamType e(int mediaType) {
        if (mediaType == 0) {
            return StatStreamType.PREVIEW;
        }
        if (1 == mediaType) {
            return StatStreamType.PLAYBACK;
        }
        return null;
    }

    public static String f(String deviceIdMD5) {
        if (deviceIdMD5 == null) {
            return "";
        }
        String upnpIp = t40.b.f89911b.getUpnpIp(deviceIdMD5);
        return (TextUtils.isEmpty(upnpIp) || "null".equals(upnpIp)) ? "" : upnpIp;
    }

    public static int g(String deviceIdMD5) {
        if (deviceIdMD5 == null) {
            return -1;
        }
        return t40.b.f89911b.getUpnpPort(deviceIdMD5);
    }

    public static int h(String deviceIdMD5) {
        return t40.b.f89911b.getUpnpTimestamp(deviceIdMD5);
    }

    public static boolean i(String deviceIdMD5) {
        if (deviceIdMD5 == null) {
            return false;
        }
        return t40.b.f89911b.isUpnpEnabled(deviceIdMD5);
    }

    public static boolean j(String deviceIdMD5) {
        if (deviceIdMD5 == null) {
            return false;
        }
        return Status.success.name().equals(t40.b.f89911b.getUpnpStatus(deviceIdMD5));
    }

    public static boolean k(String deviceIdMD5) {
        if (deviceIdMD5 == null) {
            return false;
        }
        return Status.unknown.name().equals(t40.b.f89911b.getUpnpStatus(deviceIdMD5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void l(final String deviceIdMD5, final Runnable successCallback, Integer type) throws Exception {
        Status statusB = b(deviceIdMD5, type.intValue());
        if (statusB != Status.unknown) {
            n(deviceIdMD5, statusB);
        }
        if (statusB == Status.success) {
            successCallback.run();
        }
    }

    public static q m(String deviceIdMD5) {
        return t40.b.f89911b.renewUpnpPsk(deviceIdMD5);
    }

    public static void n(String deviceIdMD5, Status status) {
        if (status != null) {
            t40.b.f89911b.updateUpnpCommStatus(deviceIdMD5, status.name());
        }
    }

    private static int o(String url, String method, Map<String, String> property) throws Throwable {
        HttpURLConnection httpURLConnection = null;
        try {
            try {
                HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL(url).openConnection();
                try {
                    httpURLConnection2.setRequestMethod(method);
                    httpURLConnection2.setConnectTimeout(30000);
                    httpURLConnection2.setReadTimeout(15000);
                    if (property != null && !property.isEmpty()) {
                        for (String str : property.keySet()) {
                            httpURLConnection2.setRequestProperty(str, property.get(str));
                        }
                    }
                    httpURLConnection2.connect();
                    httpURLConnection2.disconnect();
                    return 0;
                } catch (SocketTimeoutException e11) {
                    e = e11;
                    httpURLConnection = httpURLConnection2;
                    d.c("UpnpUtils", "is connection SocketTimeoutException " + e.getMessage());
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    return 1;
                } catch (IOException e12) {
                    e = e12;
                    httpURLConnection = httpURLConnection2;
                    d.c("UpnpUtils", "is connection IOException " + e.getMessage());
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    return 2;
                } catch (Throwable th2) {
                    th = th2;
                    httpURLConnection = httpURLConnection2;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    throw th;
                }
            } catch (SocketTimeoutException e13) {
                e = e13;
            } catch (IOException e14) {
                e = e14;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
