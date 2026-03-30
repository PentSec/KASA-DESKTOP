package x90;

import android.text.TextUtils;
import com.google.gson.j;
import com.google.gson.k;
import com.tplink.libtpmediastatistics.SSLClient;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import org.eclipse.paho.client.mqttv3.MqttTopic;

/* JADX INFO: compiled from: SimpleRelayControlClient.java */
/* JADX INFO: loaded from: classes6.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f92648a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f92649b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f92650c = 5;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i90.b f92651d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private k90.a f92652e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final m90.a f92653f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.tplink.libtpp2prelay.bean.a f92654g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final n90.d f92655h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f92656i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f92657j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f92658k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f92659l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f92660m;

    public e(m90.a cloudInfo, com.tplink.libtpp2prelay.bean.a param) {
        this.f92656i = cloudInfo.e().f();
        this.f92653f = cloudInfo;
        this.f92654g = param;
        i90.b bVar = new i90.b(n90.c.a(40000, 20001));
        this.f92651d = bVar;
        bVar.g(15000);
        this.f92655h = new n90.d(cloudInfo.a(), cloudInfo.o());
        this.f92658k = 0;
        this.f92659l = false;
        this.f92660m = false;
    }

    private String a() throws NoSuchAlgorithmException, InvalidKeyException {
        String string = UUID.randomUUID().toString();
        String strQ = this.f92653f.e().h() != 0 ? this.f92653f.q() : this.f92653f.s();
        if (strQ.contains(";")) {
            strQ = strQ.split(";")[0];
        }
        String str = this.f92653f.g() == 1 ? String.format("/v1/things/%1$s/services-sync", this.f92653f.e().g()) : String.format("/api/v2/common/passthrough?token=%1$s", strQ);
        String strB = this.f92658k == 0 ? s90.a.b(this.f92653f, this.f92654g.o().f93183a, this.f92654g.o().f93184b) : s90.a.a(this.f92653f, this.f92657j);
        if (this.f92653f.g() == 1) {
            j jVarF = k.d(strB).f();
            j jVar = new j();
            jVar.o("inputParams", jVarF);
            jVar.r("serviceId", "passthrough");
            strB = n90.a.a(jVar);
        }
        String str2 = strB;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("Host", this.f92653f.e().f() + ":443");
        linkedHashMap.put("Content-Type", "application/json; charset=UTF-8");
        linkedHashMap.put("Content-Length", String.valueOf(str2.length()));
        linkedHashMap.put("Connection", "Keep-alive");
        linkedHashMap.put("User-Agent", "p2p-client-native/0.0.1");
        if (this.f92653f.g() == 1) {
            linkedHashMap.put("Authorization", "ut|" + strQ);
            linkedHashMap.put("app-cid", this.f92653f.b());
            linkedHashMap.put("Host", this.f92653f.e().e());
        } else {
            linkedHashMap.put("Host", this.f92653f.e().f() + ":443");
        }
        if (this.f92653f.g() == 0) {
            String strA = this.f92655h.a(str2);
            String strB2 = this.f92655h.b(strA, 9999999999L, string, "/api/v2/common/passthrough");
            linkedHashMap.put("Content-MD5", strA);
            linkedHashMap.put(SSLClient.X_AUTHORIZATION, String.format("Timestamp=%1$s, Nonce=%2$s, AccessKey=%3$s, Signature=%4$s", 9999999999L, string, this.f92653f.a(), strB2));
        }
        StringBuilder sb2 = new StringBuilder(String.format("POST %1$s HTTP/1.1\r\n", str));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            sb2.append((String) entry.getKey());
            sb2.append(": ");
            sb2.append((String) entry.getValue());
            sb2.append(SSLClient.NEW_LINE);
        }
        sb2.append(SSLClient.NEW_LINE);
        sb2.append(str2);
        v70.d.b("RELAY_CONTEXT_CONTROL_CLIENT", sb2);
        return sb2.toString();
    }

    private boolean c(String response) {
        v70.d.c("RELAY_CONTEXT_CONTROL_CLIENT", response);
        if (TextUtils.isEmpty(response)) {
            return false;
        }
        String[] strArrSplit = response.split(SSLClient.WHITE_SPACE);
        if ("200".equals(strArrSplit.length > 2 ? strArrSplit[1] : "")) {
            String strSubstring = response.substring(response.indexOf(SSLClient.THE_END) + 4);
            String strB = this.f92658k == 0 ? u90.a.b(this.f92653f, strSubstring) : u90.a.a(this.f92653f, strSubstring);
            v70.d.c("RELAY_CONTEXT_CONTROL_CLIENT", strB);
            String[] strArrSplit2 = strB.split(MqttTopic.TOPIC_LEVEL_SEPARATOR);
            int i11 = Integer.parseInt(strArrSplit2[4]);
            int i12 = Integer.parseInt(strArrSplit2[5]);
            this.f92652e.d(i11);
            this.f92652e.e(i12);
            if (i11 != 0 && i12 != 0) {
                return false;
            }
            if (strArrSplit2[0].equals("1")) {
                this.f92654g.K(strArrSplit2[1]);
                this.f92654g.x(strArrSplit2[2]);
                this.f92654g.v(strArrSplit2[3]);
                this.f92659l = true;
                return true;
            }
            if (strArrSplit2[0].equals("0")) {
                this.f92658k = 1;
                this.f92657j = strArrSplit2[1];
                return false;
            }
            this.f92658k = 0;
            if (-20002 == i11) {
                this.f92659l = false;
                return true;
            }
        }
        return false;
    }

    public void b() {
        this.f92660m = true;
    }

    public boolean d() {
        return this.f92659l;
    }

    public void e(k90.a errorCollector) {
        this.f92652e = errorCollector;
    }

    public void f() {
        try {
            try {
                this.f92651d.b(this.f92656i, 443);
                int i11 = 0;
                do {
                    this.f92651d.f(a().getBytes());
                    if (c(this.f92651d.e())) {
                        break;
                    } else {
                        i11++;
                    }
                } while (i11 < 5);
            } catch (SocketTimeoutException e11) {
                v70.d.f("RELAY_CONTEXT_CONTROL_CLIENT", e11, "SocketTimeoutException", new Object[0]);
                this.f92652e.d(-2011);
            } catch (UnknownHostException e12) {
                v70.d.f("RELAY_CONTEXT_CONTROL_CLIENT", e12, "UnknownHostException", new Object[0]);
                this.f92652e.d(-2007);
            } catch (Exception e13) {
                v70.d.f("RELAY_CONTEXT_CONTROL_CLIENT", e13, "Exception", new Object[0]);
                this.f92652e.d(-2099);
            }
        } finally {
            this.f92651d.a();
        }
    }
}
