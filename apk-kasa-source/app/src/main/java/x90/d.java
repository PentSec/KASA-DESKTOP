package x90;

import android.text.TextUtils;
import androidx.core.location.LocationRequestCompat;
import com.google.gson.Gson;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libtpp2pcommon.enumpkg.StreamType;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import org.eclipse.paho.client.mqttv3.MqttTopic;

/* JADX INFO: compiled from: SimpleRelayClient.java */
/* JADX INFO: loaded from: classes6.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.tplink.libtpp2prelay.bean.a f92634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f92635b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final m90.a f92638e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f92640g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private k90.a f92643j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private j90.a<byte[]> f92644k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private j90.b f92645l;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f92636c = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f92646m = 3;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f92641h = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i90.b f92637d = new i90.b(n90.c.a(40000, 20001));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final byte[] f92639f = new byte[524288];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f92642i = false;

    /* JADX INFO: compiled from: SimpleRelayClient.java */
    class a extends com.google.gson.reflect.a<com.tplink.libtpp2prelay.bean.b<com.tplink.libtpp2prelay.bean.e>> {
        a() {
        }
    }

    public d(m90.a cloudInfo, com.tplink.libtpp2prelay.bean.a param) {
        this.f92638e = cloudInfo;
        this.f92634a = param;
        this.f92635b = param.r() == StreamType.STREAM_TYPE_AUDIO.getValue();
        this.f92640g = null;
    }

    private String a() {
        StringBuilder sb2 = new StringBuilder(String.format("POST %1$s HTTP/1.1\r\n", this.f92634a.o().f93183a));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String strQ = TextUtils.isEmpty(this.f92634a.n()) ? this.f92638e.e().h() > 0 ? this.f92638e.q() : this.f92638e.s() : this.f92634a.n();
        linkedHashMap.put("User-Agent", "Client=" + this.f92634a.b() + "/1.3");
        linkedHashMap.put(SSLClient.KEEP_RELAY, String.valueOf(this.f92634a.m()));
        linkedHashMap.put("Accept", "*/*");
        linkedHashMap.put("Host", this.f92634a.k());
        linkedHashMap.put("Content-Type", "multipart/mixed;boundary=" + this.f92638e.d());
        linkedHashMap.put("Content-Length", String.valueOf(LocationRequestCompat.PASSIVE_INTERVAL));
        linkedHashMap.put("X-token", strQ);
        linkedHashMap.put(SSLClient.X_CLIENT_MODEL, this.f92638e.k());
        linkedHashMap.put(SSLClient.X_CLIENT_UUID, this.f92638e.l());
        if (!TextUtils.isEmpty(this.f92634a.q())) {
            linkedHashMap.put(SSLClient.X_CLIENT_SESSION_ID, this.f92634a.q());
        }
        linkedHashMap.put("X-Redirect-Times", String.valueOf(this.f92641h));
        linkedHashMap.put("Cookie", this.f92634a.d());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            sb2.append((String) entry.getKey());
            sb2.append(": ");
            sb2.append((String) entry.getValue());
            sb2.append(SSLClient.NEW_LINE);
        }
        sb2.append(SSLClient.NEW_LINE);
        v70.d.b("RELAY_CONTEXT_RELAY_CLIENT", sb2);
        return sb2.toString();
    }

    private String d(String response) {
        if (TextUtils.isEmpty(response)) {
            return "-1";
        }
        String[] strArrSplit = response.split(SSLClient.WHITE_SPACE);
        return strArrSplit.length > 2 ? strArrSplit[1] : "";
    }

    private void f(String response) {
        String[] strArrSplit = response.split(SSLClient.THE_END);
        if (strArrSplit.length != 2 || TextUtils.isEmpty(strArrSplit[1])) {
            this.f92643j.d(-2015);
        } else {
            this.f92643j.d(((com.tplink.libtpp2prelay.bean.b) new Gson().m(strArrSplit[1], new a().getType())).a());
        }
    }

    private void g(String response) {
        this.f92642i = true;
        this.f92640g = response;
        this.f92634a.B((response.contains("X-Client-Id: ") ? response.substring(response.indexOf("X-Client-Id: ") + 13) : response.substring(response.indexOf("x-client-id: ") + 13)).split(SSLClient.NEW_LINE)[0]);
    }

    private void h(String body) {
        com.tplink.libtpp2prelay.bean.e eVar = (com.tplink.libtpp2prelay.bean.e) n90.a.b(body, com.tplink.libtpp2prelay.bean.e.class);
        this.f92634a.F(eVar.b());
        this.f92634a.H(eVar.c());
        String[] strArrSplit = eVar.d().replace(SSLClient.HTTPS_PREFIX, "").split(MqttTopic.TOPIC_LEVEL_SEPARATOR);
        if (strArrSplit.length == 2) {
            this.f92634a.E(strArrSplit[0]);
            this.f92634a.o().f93183a = strArrSplit[1];
            this.f92642i = false;
            this.f92640g = null;
            int i11 = this.f92641h;
            this.f92641h = i11 + 1;
            if (i11 >= 3) {
                return;
            }
            this.f92645l.a();
        }
    }

    public void b() {
        this.f92636c = true;
        this.f92637d.a();
    }

    public String c() {
        String str = this.f92640g;
        this.f92640g = null;
        return str;
    }

    public boolean e() {
        return this.f92642i;
    }

    public void i() {
        this.f92637d.g(Integer.MAX_VALUE);
        while (!this.f92636c) {
            try {
                int iD = this.f92637d.d(this.f92639f);
                if (iD <= 0) {
                    break;
                } else {
                    this.f92644k.b(Arrays.copyOfRange(this.f92639f, 0, iD));
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        this.f92637d.a();
        v70.d.c("RELAY_CONTEXT_RELAY_CLIENT", "读取数据线程关闭");
    }

    public void j(byte[] data) {
        this.f92637d.f(data);
        String strC = this.f92637d.c();
        if (strC != null) {
            if (this.f92642i && this.f92635b) {
                this.f92643j.c(String.valueOf(-11001));
            }
            this.f92643j.c(strC);
        }
    }

    public void k(j90.a<byte[]> connectionCallBack) {
        this.f92644k = connectionCallBack;
    }

    public void l(k90.a errorCollector) {
        this.f92643j = errorCollector;
    }

    public void m(j90.b eventCallback) {
        this.f92645l = eventCallback;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ba A[Catch: Exception -> 0x00bf, SocketTimeoutException -> 0x00cf, UnknownHostException -> 0x00df, TRY_LEAVE, TryCatch #2 {SocketTimeoutException -> 0x00cf, UnknownHostException -> 0x00df, Exception -> 0x00bf, blocks: (B:7:0x001c, B:8:0x002b, B:9:0x004b, B:33:0x0096, B:35:0x009a, B:42:0x00ba, B:36:0x00a0, B:37:0x00ae, B:38:0x00b1, B:39:0x00b4, B:11:0x004f, B:14:0x0059, B:17:0x0063, B:20:0x006d, B:23:0x0077, B:26:0x0081, B:29:0x008b), top: B:52:0x001c }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ee A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void n() {
        /*
            Method dump skipped, instruction units count: 288
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: x90.d.n():void");
    }
}
