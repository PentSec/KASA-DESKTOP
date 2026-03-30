package x90;

import android.text.TextUtils;
import com.tplink.libtpmediastatistics.SSLClient;
import io.netty.handler.traffic.AbstractTrafficShapingHandler;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: SimpleHeartBeatClient.java */
/* JADX INFO: loaded from: classes6.dex */
public class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f92618a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f92619b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f92620c = 5;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f92621d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final i90.b f92622e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final m90.a f92623f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.tplink.libtpp2prelay.bean.a f92624g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AtomicBoolean f92625i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f92626k;

    public b(m90.a cloudInfo, com.tplink.libtpp2prelay.bean.a param) {
        this.f92623f = cloudInfo;
        this.f92624g = param;
        i90.b bVar = new i90.b(n90.c.a(40000, 20001));
        this.f92622e = bVar;
        bVar.g(15000);
        this.f92625i = new AtomicBoolean(false);
        this.f92626k = 0;
    }

    private String a() {
        StringBuilder sb2 = new StringBuilder(String.format("POST /relaycontrol?deviceid=%1$s HTTP/1.1\r\n", this.f92623f.e().g()));
        String str = this.f92626k == 0 ? String.format("{\"service\":\"heartbeat\", \"command\":{\"X-Client-Id\":\"%1$s\"}}", this.f92624g.i()) : (this.f92624g.f() & 262144) == 0 ? String.format("{\"service\":\"killclient\", \"command\":{\"X-Client-Id\":\"%1$s\"}}", this.f92624g.i()) : String.format("{\"service\":\"killDTplayer\", \"command\":{\"DTplayerid\":\"%1$s\"}}", this.f92624g.g());
        String strQ = TextUtils.isEmpty(this.f92624g.n()) ? this.f92623f.e().h() > 0 ? this.f92623f.q() : this.f92623f.s() : this.f92624g.n();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("User-Agent", this.f92624g.b());
        linkedHashMap.put("Host", this.f92624g.k() + ":443");
        linkedHashMap.put("Accept", "*/*");
        linkedHashMap.put("Content-Length", String.valueOf(str.length()));
        linkedHashMap.put("Content-Type", "application/json; charset=UTF-8");
        linkedHashMap.put(SSLClient.X_DEBUG_INFO, (this.f92624g.f() & 2) != 0 ? "audio" : (1 & this.f92624g.f()) != 0 ? "video" : "xdio");
        linkedHashMap.put("X-token", strQ);
        linkedHashMap.put("Cookie", this.f92624g.d());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            sb2.append((String) entry.getKey());
            sb2.append(": ");
            sb2.append((String) entry.getValue());
            sb2.append(SSLClient.NEW_LINE);
        }
        sb2.append(SSLClient.NEW_LINE);
        sb2.append(str);
        return sb2.toString();
    }

    public void b() {
        this.f92625i.set(true);
        this.f92626k = 1;
        synchronized (this.f92621d) {
            this.f92621d.notifyAll();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            try {
                this.f92622e.b(TextUtils.isEmpty(this.f92624g.l()) ? this.f92624g.k() : this.f92624g.l(), 443);
                String strA = a();
                int i11 = 0;
                while (!this.f92625i.get()) {
                    v70.d.c("RELAY_CONTEXT_HEART_BEAT_CLIENT", strA);
                    this.f92622e.f(strA.getBytes());
                    String strE = this.f92622e.e();
                    v70.d.c("RELAY_CONTEXT_HEART_BEAT_CLIENT", strE);
                    if (!TextUtils.isEmpty(strE)) {
                        String[] strArrSplit = strE.split(SSLClient.WHITE_SPACE);
                        if ("200".equals(strArrSplit.length > 2 ? strArrSplit[1] : "")) {
                            synchronized (this.f92621d) {
                                if (!this.f92625i.get()) {
                                    this.f92621d.wait(AbstractTrafficShapingHandler.DEFAULT_MAX_TIME);
                                    i11 = 0;
                                }
                            }
                        } else {
                            i11++;
                            this.f92622e.f(strA.getBytes());
                        }
                        if (i11 >= 5) {
                            break;
                        }
                    }
                }
                this.f92622e.f(a().getBytes());
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        } finally {
            this.f92622e.a();
        }
    }
}
