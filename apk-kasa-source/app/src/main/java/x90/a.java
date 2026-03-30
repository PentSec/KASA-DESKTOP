package x90;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libtpp2pcommon.enumpkg.Resolution;
import com.tplink.libtpp2pcommon.enumpkg.StreamType;
import io.netty.handler.codec.http.HttpHeaders;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.UUID;
import org.eclipse.paho.client.mqttv3.MqttTopic;

/* JADX INFO: compiled from: SimpleCipcClient.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private k90.a f92605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f92606b = 5;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i90.b f92607c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final n90.d f92608d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final m90.a f92609e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected String f92610f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected boolean f92611g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected boolean f92612h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected boolean f92613i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private com.tplink.libtpp2prelay.bean.e f92614j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private com.tplink.libtpp2prelay.bean.a f92615k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f92616l;

    /* JADX INFO: renamed from: x90.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SimpleCipcClient.java */
    class C0797a extends com.google.gson.reflect.a<com.tplink.libtpp2prelay.bean.b<com.tplink.libtpp2prelay.bean.e>> {
        C0797a() {
        }
    }

    public a(m90.a cloudInfo, com.tplink.libtpp2prelay.bean.a param) {
        this.f92609e = cloudInfo;
        this.f92615k = param;
        this.f92616l = cloudInfo.e().i();
        this.f92610f = cloudInfo.n();
        i90.b bVar = new i90.b(n90.c.a(40000, 20001));
        this.f92607c = bVar;
        bVar.g(15000);
        this.f92608d = new n90.d(cloudInfo.a(), cloudInfo.o());
        this.f92611g = false;
        this.f92612h = false;
        this.f92613i = false;
    }

    private String a() throws NoSuchAlgorithmException, InvalidKeyException {
        StringBuilder sb2 = new StringBuilder("");
        HashMap map = new HashMap();
        String string = UUID.randomUUID().toString();
        String strQ = this.f92609e.e().h() != 0 ? this.f92609e.q() : this.f92609e.s();
        if (strQ.contains(";")) {
            strQ = strQ.split(";")[0];
        }
        sb2.append("POST /v1/relay/request?source=tapo-app HTTP/1.1");
        sb2.append(SSLClient.NEW_LINE);
        String strB = b();
        map.put("Host", this.f92610f);
        map.put("Authorization", strQ);
        map.put("Content-Type", HttpHeaders.Values.APPLICATION_JSON);
        map.put("User-Agent", "p2p-client-native/0.0.1");
        map.put("Connection", "Keep-alive");
        map.put("Content-Length", String.valueOf(strB.getBytes().length));
        if (this.f92609e.g() == 0) {
            String strA = this.f92608d.a(strB);
            String strB2 = this.f92608d.b(strA, 9999999999L, string, "/api/v2/common/passthrough");
            map.put("Content-MD5", strA);
            map.put(SSLClient.X_AUTHORIZATION, String.format("Timestamp=%1$s, Nonce=%2$s, AccessKey=%3$s, Signature=%4$s", 9999999999L, string, this.f92609e.a(), strB2));
        }
        for (String str : map.keySet()) {
            sb2.append(str);
            sb2.append(": ");
            sb2.append((String) map.get(str));
            sb2.append(SSLClient.NEW_LINE);
        }
        sb2.append(SSLClient.NEW_LINE);
        sb2.append(strB);
        return sb2.toString();
    }

    private String b() {
        com.tplink.libtpp2prelay.bean.d dVar = new com.tplink.libtpp2prelay.bean.d();
        int iR = this.f92615k.r();
        dVar.c(this.f92609e.e().g());
        dVar.e(this.f92615k.g());
        dVar.a(this.f92615k.c());
        if (!this.f92616l) {
            dVar.g(this.f92615k.o().f93183a);
            dVar.d(this.f92615k.o().f93184b);
        }
        dVar.i(this.f92609e.r().getValue());
        if (iR == StreamType.STREAM_TYPE_PREVIEW.getValue()) {
            if (!this.f92616l) {
                dVar.f(0);
            } else if (this.f92612h) {
                dVar.f(1);
            } else {
                dVar.f(2);
            }
            dVar.h(Resolution.fromKey(this.f92615k.p()).getValue());
        } else {
            dVar.f(0);
        }
        dVar.b(this.f92615k.e());
        return n90.a.a(dVar);
    }

    private boolean d(String responseCode, String body) {
        responseCode.hashCode();
        if (responseCode.equals("200")) {
            com.tplink.libtpp2prelay.bean.b bVar = (com.tplink.libtpp2prelay.bean.b) new Gson().m(body, new C0797a().getType());
            int iA = bVar.a();
            if (iA >= 0) {
                com.tplink.libtpp2prelay.bean.e eVar = (com.tplink.libtpp2prelay.bean.e) bVar.b();
                this.f92614j = eVar;
                if (eVar == null) {
                    return false;
                }
                this.f92615k.F(eVar.b());
                this.f92615k.H(this.f92614j.c());
                this.f92615k.v(this.f92614j.a());
                String strReplace = this.f92614j.d().replace(SSLClient.HTTPS_PREFIX, "").replace(SSLClient.HTTP_PREFIX, "");
                int iIndexOf = strReplace.indexOf(MqttTopic.TOPIC_LEVEL_SEPARATOR);
                this.f92615k.E(strReplace.substring(0, iIndexOf));
                this.f92615k.o().f93183a = strReplace.substring(iIndexOf);
                this.f92611g = true;
            } else {
                this.f92613i = true;
                this.f92605a.d(iA);
            }
        } else if (!responseCode.equals("404")) {
            this.f92613i = true;
        }
        return this.f92611g;
    }

    public void c() {
        this.f92613i = true;
    }

    public boolean e() {
        return this.f92611g;
    }

    public void f(k90.a errorCollector) {
        this.f92605a = errorCollector;
    }

    public void g(boolean isPreConnection) {
        this.f92612h = isPreConnection;
    }

    public void h() {
        String str;
        try {
            try {
                String strA = a();
                this.f92607c.b(this.f92610f, 443);
                int i11 = 0;
                String str2 = "";
                do {
                    this.f92607c.f(strA.getBytes());
                    v70.d.c("RELAY_CONTEXT_CIPC", strA);
                    String strE = this.f92607c.e();
                    v70.d.c("RELAY_CONTEXT_CIPC", strE);
                    if (TextUtils.isEmpty(strE)) {
                        str = "-1";
                    } else {
                        String[] strArrSplit = strE.split(SSLClient.WHITE_SPACE);
                        String str3 = strArrSplit.length > 2 ? strArrSplit[1] : "";
                        String str4 = strE.split(SSLClient.THE_END)[1];
                        str = str3;
                        str2 = str4;
                    }
                    if (d(str, str2) || (i11 = i11 + 1) >= 5) {
                        break;
                    }
                } while (!this.f92613i);
            } catch (SocketTimeoutException e11) {
                v70.d.f("RELAY_CONTEXT_CIPC", e11, "SocketTimeoutException", new Object[0]);
                k90.a aVar = this.f92605a;
                if (aVar != null) {
                    aVar.d(-2102);
                }
            } catch (UnknownHostException e12) {
                v70.d.f("RELAY_CONTEXT_CIPC", e12, "UnknownHostException", new Object[0]);
                k90.a aVar2 = this.f92605a;
                if (aVar2 != null) {
                    aVar2.d(-2101);
                }
            } catch (Exception e13) {
                v70.d.f("RELAY_CONTEXT_CIPC", e13, "Exception", new Object[0]);
                k90.a aVar3 = this.f92605a;
                if (aVar3 != null) {
                    aVar3.d(-2099);
                }
            }
        } finally {
            this.f92607c.a();
        }
    }
}
