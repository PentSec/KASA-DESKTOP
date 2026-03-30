package da0;

import android.text.TextUtils;
import com.google.gson.j;
import com.google.gson.k;
import com.tplink.libtpmediastatistics.SSLClient;
import ea0.c;
import i90.b;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import n90.d;
import org.eclipse.paho.client.mqttv3.MqttTopic;

/* JADX INFO: compiled from: SimpleStunControlClient.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f74547a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f74548b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f74549c = 5;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f74550d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d f74551e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f74552f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final m90.a f74553g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f74554h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final c f74555i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f74556j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private c f74557k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f74558l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f74559m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private k90.a f74560n;

    public a(String host, String clientType, m90.a cloudInfo, c natInfo) {
        this.f74552f = host;
        this.f74553g = cloudInfo;
        this.f74554h = clientType;
        this.f74555i = natInfo;
        b bVar = new b(n90.c.a(60000, 40001));
        this.f74550d = bVar;
        bVar.g(15000);
        this.f74551e = new d(cloudInfo.a(), cloudInfo.o());
        this.f74559m = false;
        this.f74556j = 0;
    }

    private String a() throws NoSuchAlgorithmException, InvalidKeyException {
        String string = UUID.randomUUID().toString();
        String strQ = this.f74553g.e().h() != 0 ? this.f74553g.q() : this.f74553g.s();
        if (strQ.contains(";")) {
            strQ = strQ.split(";")[0];
        }
        String str = this.f74553g.g() == 1 ? String.format("/v1/things/%1$s/services-sync", this.f74553g.e().g()) : String.format("/api/v2/common/passthrough?token=%1$s", strQ);
        String strA = this.f74556j == 0 ? ba0.a.a(this.f74553g, this.f74555i) : ba0.a.b(this.f74553g, this.f74558l);
        if (this.f74553g.g() == 1) {
            j jVarF = k.d(strA).f();
            j jVar = new j();
            jVar.o("inputParams", jVarF);
            jVar.r("serviceId", "passthrough");
            strA = n90.a.a(jVar);
        }
        String str2 = strA;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("Host", this.f74553g.e().f() + ":443");
        linkedHashMap.put("Content-Type", "application/json; charset=UTF-8");
        linkedHashMap.put("Content-Length", String.valueOf(str2.length()));
        linkedHashMap.put("Connection", "Keep-alive");
        linkedHashMap.put("User-Agent", "p2p-client-native/0.0.1");
        if (this.f74553g.g() == 1) {
            linkedHashMap.put("Authorization", "ut|" + strQ);
            linkedHashMap.put("app-cid", this.f74553g.b());
            linkedHashMap.put("Host", this.f74553g.e().e());
        } else {
            linkedHashMap.put("Host", this.f74553g.e().f() + ":443");
        }
        if (this.f74553g.g() == 0) {
            String strA2 = this.f74551e.a(str2);
            String strB = this.f74551e.b(strA2, 9999999999L, string, "/api/v2/common/passthrough");
            linkedHashMap.put("Content-MD5", strA2);
            linkedHashMap.put(SSLClient.X_AUTHORIZATION, String.format("Timestamp=%1$s, Nonce=%2$s, AccessKey=%3$s, Signature=%4$s", 9999999999L, string, this.f74553g.a(), strB));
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
        v70.d.b("STUN_CONTEXT_CONTROL_CLIENT", sb2);
        return sb2.toString();
    }

    private c d(String result) {
        c cVar = new c();
        String[] strArrSplit = result.split("\n");
        String str = strArrSplit[1];
        int i11 = Integer.parseInt(strArrSplit[2]);
        String str2 = strArrSplit[3];
        int i12 = Integer.parseInt(strArrSplit[4]);
        int i13 = Integer.parseInt(strArrSplit[5]);
        aa0.a.d().g(this.f74553g.e().g(), i13);
        cVar.i(str);
        cVar.j(i11);
        cVar.f(str2);
        cVar.g(i12);
        cVar.h(i13);
        v70.d.c("DEVICE_NAT_INFO", "deviceId: " + this.f74553g.e().g() + "\nDeviceNatInfo:" + cVar);
        return cVar;
    }

    private boolean f(String response) throws Exception {
        v70.d.c("STUN_CONTEXT_CONTROL_CLIENT", response);
        if (TextUtils.isEmpty(response)) {
            return false;
        }
        String[] strArrSplit = response.split(SSLClient.WHITE_SPACE);
        if ("200".equals(strArrSplit.length > 2 ? strArrSplit[1] : "")) {
            String strA = ca0.a.a(this.f74553g, response.substring(response.indexOf(SSLClient.THE_END) + 4));
            v70.d.c("STUN_CONTEXT_CONTROL_CLIENT", strA);
            String[] strArrSplit2 = strA.split(MqttTopic.TOPIC_LEVEL_SEPARATOR);
            int i11 = Integer.parseInt(strArrSplit2[3]);
            int i12 = Integer.parseInt(strArrSplit2[4]);
            this.f74560n.d(i11);
            this.f74560n.e(i12);
            if (i11 != 0 && i12 != 0) {
                return false;
            }
            if (strArrSplit2[0].equals("1")) {
                this.f74558l = strArrSplit2[1];
                this.f74557k = d(strArrSplit2[2]);
                this.f74559m = true;
                return true;
            }
            if (strArrSplit2[0].equals("0")) {
                this.f74558l = strArrSplit2[1];
                this.f74556j = 1;
                return false;
            }
            this.f74556j = 0;
            if (-20002 == i11) {
                this.f74559m = false;
                return true;
            }
        }
        return false;
    }

    public void b() {
        this.f74550d.a();
    }

    public c c() {
        return this.f74557k;
    }

    public String e() {
        return this.f74558l;
    }

    public boolean g() {
        return this.f74559m;
    }

    public void h(k90.a errorCollector) {
        this.f74560n = errorCollector;
    }

    public void i() {
        try {
            try {
                this.f74550d.b(this.f74552f, 443);
                int i11 = 0;
                do {
                    this.f74550d.f(a().getBytes());
                    if (f(this.f74550d.e())) {
                        break;
                    } else {
                        i11++;
                    }
                } while (i11 < 5);
            } catch (SocketTimeoutException e11) {
                v70.d.f("STUN_CONTEXT_CONTROL_CLIENT", e11, "SocketTimeoutException", new Object[0]);
                this.f74560n.d(-2011);
            } catch (UnknownHostException e12) {
                v70.d.f("STUN_CONTEXT_CONTROL_CLIENT", e12, "UnknownHostException", new Object[0]);
                this.f74560n.d(-2007);
            } catch (Exception e13) {
                v70.d.f("STUN_CONTEXT_CONTROL_CLIENT", e13, "Exception", new Object[0]);
                this.f74560n.d(-2099);
            }
        } finally {
            this.f74550d.a();
        }
    }
}
