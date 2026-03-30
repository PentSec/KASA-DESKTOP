package x90;

import android.text.TextUtils;
import com.google.gson.j;
import com.google.gson.k;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libtpp2pcommon.enumpkg.StreamType;
import com.tplink.libtpstreampreconnect.bean.TalkMode;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import org.eclipse.paho.client.mqttv3.MqttTopic;

/* JADX INFO: compiled from: SimpleSubDeviceControlClient.java */
/* JADX INFO: loaded from: classes6.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f92661a = "RELAY_CONTEXT_SUB_CONTROL_CLIENT";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f92662b = 5;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i90.b f92663c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private k90.a f92664d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private n90.d f92665e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final m90.a f92666f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.tplink.libtpp2prelay.bean.a f92667g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f92668h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f92669i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f92670j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f92671k;

    public f(m90.a cloudInfo, com.tplink.libtpp2prelay.bean.a param) {
        this.f92668h = cloudInfo.e().f();
        this.f92666f = cloudInfo;
        this.f92667g = param;
        i90.b bVar = new i90.b(n90.c.a(40000, 20001));
        this.f92663c = bVar;
        bVar.g(15000);
        this.f92665e = new n90.d(cloudInfo.a(), cloudInfo.o());
        this.f92669i = false;
        this.f92671k = false;
    }

    private String a() throws NoSuchAlgorithmException, InvalidKeyException {
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        String string = UUID.randomUUID().toString();
        String strQ = this.f92666f.e().h() != 0 ? this.f92666f.q() : this.f92666f.s();
        if (strQ.contains(";")) {
            strQ = strQ.split(";")[0];
        }
        String str = this.f92666f.g() == 1 ? String.format("/v1/things/%1$s/services-sync", this.f92666f.e().g()) : String.format("/api/v2/common/passthrough?token=%1$s", strQ);
        String strB = b();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("Host", this.f92666f.e().f() + ":443");
        linkedHashMap.put("Content-Type", "application/json; charset=UTF-8");
        linkedHashMap.put("Content-Length", String.valueOf(strB.getBytes().length));
        linkedHashMap.put("Connection", "Keep-alive");
        linkedHashMap.put("User-Agent", "p2p-client-native/0.0.1");
        if (this.f92666f.g() == 1) {
            linkedHashMap.put("Authorization", "ut|" + strQ);
            linkedHashMap.put("app-cid", this.f92666f.b());
            linkedHashMap.put("Host", this.f92666f.e().e());
        } else {
            linkedHashMap.put("Host", this.f92666f.e().f() + ":443");
        }
        if (this.f92666f.g() == 0) {
            String strA = this.f92665e.a(strB);
            String strB2 = this.f92665e.b(strA, jCurrentTimeMillis, string, "/api/v2/common/passthrough");
            linkedHashMap.put("Content-MD5", strA);
            linkedHashMap.put(SSLClient.X_AUTHORIZATION, String.format("Timestamp=%1$s, Nonce=%2$s, AccessKey=%3$s, Signature=%4$s", Long.valueOf(jCurrentTimeMillis), string, this.f92666f.a(), strB2));
        }
        StringBuilder sb2 = new StringBuilder(String.format("POST %1$s HTTP/1.1\r\n", str));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            sb2.append((String) entry.getKey());
            sb2.append(": ");
            sb2.append((String) entry.getValue());
            sb2.append(SSLClient.NEW_LINE);
        }
        sb2.append(SSLClient.NEW_LINE);
        sb2.append(strB);
        v70.d.b("RELAY_CONTEXT_SUB_CONTROL_CLIENT", sb2);
        return sb2.toString();
    }

    private String b() {
        t90.b bVar = new t90.b();
        t90.c cVar = new t90.c();
        t90.a aVar = new t90.a();
        aVar.h(this.f92671k ? 1 : 0);
        aVar.m(this.f92666f.s());
        aVar.l(this.f92667g.r());
        if (this.f92667g.r() == StreamType.STREAM_TYPE_PREVIEW.getValue()) {
            aVar.j(this.f92667g.p() == 0 ? "HD" : "VGA");
        }
        if (this.f92667g.r() == StreamType.STREAM_TYPE_PLAYBACK.getValue()) {
            aVar.k(String.valueOf(this.f92666f.e().m()));
            if (this.f92666f.e().d() != null && this.f92666f.e().d().length > 0) {
                ArrayList arrayList = new ArrayList();
                for (int i11 : this.f92666f.e().d()) {
                    arrayList.add(Integer.valueOf(i11));
                }
                aVar.d(arrayList);
            }
        }
        if (this.f92667g.r() == StreamType.STREAM_TYPE_AUDIO.getValue()) {
            aVar.e(this.f92666f.e().b() == 0 ? TalkMode.HALP_DUPLEX : TalkMode.AEC);
        }
        if (this.f92667g.r() == StreamType.STREAM_TYPE_USR_DEF_AUDIO.getValue()) {
            aVar.b(this.f92666f.e().p());
            aVar.f(this.f92666f.e().o());
            aVar.a(this.f92666f.e().n());
        }
        aVar.c(this.f92666f.e().g());
        aVar.i(this.f92666f.f());
        aVar.g(this.f92667g.g());
        cVar.a(aVar);
        bVar.b("request_relay");
        bVar.a(cVar);
        j jVarF = k.d(n90.a.a(bVar)).f();
        j jVar = new j();
        j jVar2 = new j();
        jVar.o("requestData", jVarF);
        j jVar3 = jVar;
        if (this.f92666f.g() == 1) {
            jVar2.o("inputParams", jVar);
            jVar2.r("serviceId", "passthrough");
            jVar3 = jVar2;
        }
        return n90.a.a(jVar3);
    }

    public void c() {
        this.f92670j = true;
    }

    public boolean d(String response) {
        v70.d.c("RELAY_CONTEXT_SUB_CONTROL_CLIENT", response);
        if (TextUtils.isEmpty(response)) {
            return false;
        }
        String[] strArrSplit = response.split(SSLClient.WHITE_SPACE);
        if ("200".equals(strArrSplit.length > 2 ? strArrSplit[1] : "")) {
            j jVarF = k.d(response.substring(response.indexOf(SSLClient.THE_END) + 4)).f();
            j jVarU = jVarF != null ? jVarF.u("outputParams") : null;
            j jVarU2 = jVarU != null ? jVarU.u("responseData") : null;
            if (jVarU2 != null) {
                v90.b bVar = (v90.b) n90.a.b(n90.a.a(jVarU2), v90.b.class);
                this.f92664d.d(bVar.a());
                if (bVar.a() == 0) {
                    this.f92667g.v(bVar.b().a());
                    this.f92667g.x(bVar.b().b());
                    this.f92667g.K("");
                    String strReplace = bVar.b().c().replace(SSLClient.HTTPS_PREFIX, "");
                    int iIndexOf = strReplace.indexOf(MqttTopic.TOPIC_LEVEL_SEPARATOR);
                    this.f92667g.E(strReplace.substring(0, iIndexOf));
                    this.f92667g.o().f93183a = strReplace.substring(iIndexOf);
                    this.f92669i = true;
                    return true;
                }
            }
        }
        return false;
    }

    public boolean e() {
        return this.f92669i;
    }

    public void f(k90.a errorCollector) {
        this.f92664d = errorCollector;
    }

    public void g(boolean preConnection) {
        this.f92671k = preConnection;
    }

    public void h() {
        try {
            try {
                byte[] bytes = a().getBytes();
                this.f92663c.b(this.f92668h, 443);
                int i11 = 0;
                do {
                    this.f92663c.f(bytes);
                    if (d(this.f92663c.e())) {
                        break;
                    } else {
                        i11++;
                    }
                } while (i11 < 5);
            } catch (SocketTimeoutException e11) {
                v70.d.f("RELAY_CONTEXT_SUB_CONTROL_CLIENT", e11, "SocketTimeoutException", new Object[0]);
                this.f92664d.d(-2011);
            } catch (UnknownHostException e12) {
                v70.d.f("RELAY_CONTEXT_SUB_CONTROL_CLIENT", e12, "UnknownHostException", new Object[0]);
                this.f92664d.d(-2007);
            } catch (Exception e13) {
                v70.d.f("RELAY_CONTEXT_SUB_CONTROL_CLIENT", e13, "Exception", new Object[0]);
                this.f92664d.d(-2099);
            }
        } finally {
            this.f92663c.a();
        }
    }
}
