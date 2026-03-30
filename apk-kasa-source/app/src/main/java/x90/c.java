package x90;

import android.text.TextUtils;
import com.tplink.libtpmediastatistics.SSLClient;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: SimpleNodeUrlClient.java */
/* JADX INFO: loaded from: classes6.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i90.b f92627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private k90.a f92628b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final m90.a f92630d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.tplink.libtpp2prelay.bean.a f92631e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f92632f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f92633g = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f92629c = false;

    public c(m90.a cloudInfo, com.tplink.libtpp2prelay.bean.a param) {
        this.f92630d = cloudInfo;
        this.f92631e = param;
        this.f92632f = cloudInfo.f();
        i90.b bVar = new i90.b(n90.c.a(40000, 20001));
        this.f92627a = bVar;
        bVar.g(10000);
    }

    private String a() {
        StringBuilder sb2 = new StringBuilder(String.format("GET /node?deviceid=%1$s HTTP/1.1\r\n", this.f92630d.e().g()));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("User-Agent", "knock-knock");
        linkedHashMap.put("Host", this.f92630d.f());
        linkedHashMap.put("Content-Length", "0");
        linkedHashMap.put("Connection", "close");
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            sb2.append((String) entry.getKey());
            sb2.append(": ");
            sb2.append((String) entry.getValue());
            sb2.append(SSLClient.NEW_LINE);
        }
        sb2.append(SSLClient.NEW_LINE);
        v70.d.b("RELAY_CONTEXT_NODE_URL_CLIENT", sb2);
        return sb2.toString();
    }

    private boolean c(String response) {
        v70.d.c("RELAY_CONTEXT_NODE_URL_CLIENT", response);
        if (TextUtils.isEmpty(response)) {
            return false;
        }
        String[] strArrSplit = response.split(SSLClient.WHITE_SPACE);
        if ("200".equals(strArrSplit.length > 2 ? strArrSplit[1] : "")) {
            try {
                Map mapD = n90.a.d(response.substring(response.indexOf(SSLClient.THE_END) + 4));
                if (mapD == null) {
                    return false;
                }
                this.f92631e.E((String) mapD.get("url"));
                return true;
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return false;
    }

    public void b() {
        this.f92629c = true;
    }

    public boolean d() {
        return this.f92633g;
    }

    public void e(k90.a errorCollector) {
        this.f92628b = errorCollector;
    }

    public void f() {
        String strA = a();
        try {
            try {
                try {
                    this.f92627a.b(this.f92632f, 443);
                    this.f92627a.f(strA.getBytes());
                    this.f92633g = c(this.f92627a.e());
                } catch (UnknownHostException e11) {
                    v70.d.f("RELAY_CONTEXT_NODE_URL_CLIENT", e11, "UnknownHostException", new Object[0]);
                    this.f92628b.d(-2008);
                } catch (Exception e12) {
                    v70.d.f("RELAY_CONTEXT_NODE_URL_CLIENT", e12, "Exception", new Object[0]);
                    this.f92628b.d(-2099);
                }
            } catch (SocketTimeoutException e13) {
                v70.d.f("RELAY_CONTEXT_NODE_URL_CLIENT", e13, "SocketTimeoutException", new Object[0]);
                this.f92628b.d(-2010);
            }
        } finally {
            this.f92627a.a();
        }
    }
}
