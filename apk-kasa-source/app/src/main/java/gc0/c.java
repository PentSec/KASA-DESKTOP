package gc0;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: VideoStreamConnectionInfo.java */
/* JADX INFO: loaded from: classes6.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f76549a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f76550b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f76551c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f76552d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f76553e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f76554f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int[] f76555g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f76556h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Map<String, io.reactivex.disposables.b> f76557i;

    public void a(String deviceIdMD5, int connectType, io.reactivex.disposables.b disposable) {
        if (this.f76557i == null) {
            this.f76557i = new HashMap();
        }
        String str = deviceIdMD5 + "_" + connectType;
        io.reactivex.disposables.b bVar = this.f76557i.get(str);
        if (bVar != null && !bVar.isDisposed()) {
            bVar.dispose();
        }
        this.f76557i.put(str, disposable);
    }

    public void b() {
        Map<String, io.reactivex.disposables.b> map = this.f76557i;
        if (map != null) {
            Iterator<Map.Entry<String, io.reactivex.disposables.b>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                io.reactivex.disposables.b value = it.next().getValue();
                if (value != null && !value.isDisposed()) {
                    value.dispose();
                }
                it.remove();
            }
        }
    }

    public int c() {
        return this.f76551c;
    }

    public String d() {
        return this.f76556h;
    }

    public long e() {
        return this.f76554f;
    }

    public int[] f() {
        return this.f76555g;
    }

    public int g() {
        return this.f76552d;
    }

    public long h() {
        return this.f76553e;
    }

    public a i() {
        return this.f76549a;
    }

    public b j() {
        return this.f76550b;
    }

    public void k(int clientId) {
        this.f76551c = clientId;
    }

    public void l(String downloadTag) {
        this.f76556h = downloadTag;
    }

    public void m(long endTime) {
        this.f76554f = endTime;
    }

    public void n(int[] eventType) {
        this.f76555g = eventType;
    }

    public void o(int mediaType) {
        this.f76552d = mediaType;
    }

    public void p(long startTime) {
        this.f76553e = startTime;
    }

    public void q(a streamCallback) {
        this.f76549a = streamCallback;
    }

    public void r(b connection) {
        this.f76550b = connection;
    }
}
