package y90;

import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libtpp2pcommon.enumpkg.StreamType;

/* JADX INFO: compiled from: RequestParamUtil.java */
/* JADX INFO: loaded from: classes6.dex */
public class c {

    /* JADX INFO: compiled from: RequestParamUtil.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f93185a;

        static {
            int[] iArr = new int[StreamType.values().length];
            f93185a = iArr;
            try {
                iArr[StreamType.STREAM_TYPE_PLAYBACK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f93185a[StreamType.STREAM_TYPE_DOWNLOAD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static int a(final m90.a cloudInfo, final b relayUrl, final int p2pFlags, final String playerId, Integer relay404Cnt, final int relayTime) {
        String string;
        String str;
        StringBuilder sb2 = new StringBuilder();
        int i11 = 262144 & p2pFlags;
        if (i11 != 0) {
            String str2 = "/stream/audio";
            if (cloudInfo.e().b() == 1) {
                str2 = "/stream/audio&mode=vad";
            }
            relayUrl.f93183a = b(cloudInfo, p2pFlags, playerId);
            relayUrl.f93184b = str2;
            return relayUrl.f93184b.length() + relayUrl.f93183a.length() >= 5120 ? -1 : 0;
        }
        if ((131072 & p2pFlags) != 0) {
            string = "http://127.0.0.1:8088/vod/data/mixstream";
        } else if ((65536 & p2pFlags) != 0) {
            String strD = d(p2pFlags);
            String strC = c(p2pFlags);
            StringBuilder sb3 = new StringBuilder();
            sb3.append("http://127.0.0.1:8080/stream/video/mixed?video=h264");
            sb3.append(strD != null ? "&resolution=" : "");
            if (strD == null) {
                strD = "";
            }
            sb3.append(strD);
            sb3.append(strC != null ? "&audio=" : "");
            if (strC == null) {
                strC = "";
            }
            sb3.append(strC);
            string = sb3.toString();
        } else {
            if (cloudInfo.t() >= 3) {
                relayUrl.f93184b = "/stream";
                relayUrl.f93183a = b(cloudInfo, p2pFlags, playerId);
                return relayUrl.f93184b.length() + relayUrl.f93183a.length() >= 5120 ? -1 : 0;
            }
            string = "";
        }
        relayUrl.f93183a = b(cloudInfo, p2pFlags, playerId);
        String str3 = SSLClient.HTTP_PREFIX + cloudInfo.f() + relayUrl.f93183a;
        if (cloudInfo.e().a().isEmpty() || cloudInfo.e().j().isEmpty()) {
            str = "";
        } else {
            str = " -u '" + cloudInfo.e().a() + "' -p '" + cloudInfo.e().j() + "' ";
        }
        sb2.append("relayed");
        StringBuilder sb4 = new StringBuilder("");
        sb4.append((CharSequence) sb2);
        sb4.append(str);
        sb4.append(" -s '");
        sb4.append(string);
        sb4.append("'");
        sb4.append(" -d '");
        sb4.append(str3);
        sb4.append("' ");
        sb4.append(" -a 'X-token: ");
        sb4.append(cloudInfo.s());
        sb4.append("' ");
        sb4.append(" -t ");
        sb4.append(relayTime);
        sb4.append(SSLClient.WHITE_SPACE);
        sb4.append(relay404Cnt.intValue() >= 5 ? " -R " : "");
        sb4.append(i11 != 0 ? " -D " : "");
        return sb4.length() >= 5120 ? -1 : 0;
    }

    private static String b(final m90.a cloudInfo, final int p2pFlags, final String playerId) {
        String strE;
        String str;
        StreamType streamTypeR = cloudInfo.r();
        boolean z11 = cloudInfo.e().c() >= 0;
        int iMax = Math.max(cloudInfo.e().c(), 0);
        if ((262144 & p2pFlags) == 0 && (131072 & p2pFlags) == 0) {
            strE = e(p2pFlags, 0);
        } else {
            strE = "&playerid=" + playerId;
        }
        if (streamTypeR == StreamType.STREAM_TYPE_AUDIO || streamTypeR == StreamType.STREAM_TYPE_USR_DEF_AUDIO) {
            str = "/relayservice?deviceid=" + cloudInfo.e().g() + "&type=dtspk&playerid=" + playerId + "&channel=" + iMax;
        } else if (z11) {
            int i11 = a.f93185a[streamTypeR.ordinal()];
            if (i11 == 1 || i11 == 2) {
                str = "/relayservice?deviceid=" + cloudInfo.e().g() + "&type=sdvod&playerid=" + playerId + "&channel=" + cloudInfo.e().c();
            } else {
                str = "/relayservice?deviceid=" + cloudInfo.e().g() + "&type=nvr" + strE + "&channel=" + cloudInfo.e().c();
            }
        } else {
            str = "/relayservice?deviceid=" + cloudInfo.e().g() + f(p2pFlags, 0) + strE;
        }
        if (cloudInfo.t() >= 3 && streamTypeR == StreamType.STREAM_TYPE_DOWNLOAD) {
            str = "/relayservice?deviceid=" + cloudInfo.e().g() + "&type=download&bidirectionid=" + playerId + "&channel=" + iMax;
        }
        return str.length() >= 5120 ? "" : str;
    }

    private static String c(final int p2pFlags) {
        if ((p2pFlags & 8192) != 0) {
            return "AAC";
        }
        if ((p2pFlags & 4096) != 0) {
            return "MP2";
        }
        return null;
    }

    private static String d(final int p2pFlags) {
        if ((p2pFlags & 64) != 0) {
            return "QVGA";
        }
        if ((p2pFlags & 128) != 0) {
            return "VGA";
        }
        if ((p2pFlags & 256) != 0) {
            return "HD";
        }
        return null;
    }

    private static String e(final int p2pFlags, final int first_place) {
        return (p2pFlags & 2) != 0 ? (p2pFlags & 4096) != 0 ? first_place != 0 ? "?resolution=MP2" : "&resolution=MP2" : (p2pFlags & 8192) != 0 ? first_place != 0 ? "?resolution=AAC" : "&resolution=AAC" : "" : (p2pFlags & 64) != 0 ? first_place != 0 ? "?resolution=QVGA" : "&resolution=QVGA" : (p2pFlags & 128) != 0 ? first_place != 0 ? "?resolution=VGA" : "&resolution=VGA" : (p2pFlags & 256) != 0 ? first_place != 0 ? "?resolution=HD" : "&resolution=HD" : "";
    }

    private static String f(final int p2pFlags, final int first_place) {
        return (p2pFlags & 2) != 0 ? first_place != 0 ? "?type=audio" : "&type=audio" : (p2pFlags & 1) != 0 ? first_place != 0 ? "?type=video" : "&type=video" : (65536 & p2pFlags) != 0 ? first_place != 0 ? "?type=mixed" : "&type=mixed" : (131072 & p2pFlags) != 0 ? first_place != 0 ? "?type=sdvod" : "&type=sdvod" : (p2pFlags & 262144) != 0 ? first_place != 0 ? "?type=dtspk" : "&type=dtspk" : "";
    }
}
