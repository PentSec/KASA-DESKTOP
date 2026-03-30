package z60;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: ImageStreamConnectionInfo.java */
/* JADX INFO: loaded from: classes6.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f93635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f93636b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f93637c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f93638d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f93639e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map<String, io.reactivex.disposables.b> f93640f;

    public void a(String deviceIdMD5, int connectType, io.reactivex.disposables.b disposable) {
        if (this.f93640f == null) {
            this.f93640f = new HashMap();
        }
        String str = deviceIdMD5 + "_" + connectType;
        io.reactivex.disposables.b bVar = this.f93640f.get(str);
        if (bVar != null && !bVar.isDisposed()) {
            bVar.dispose();
        }
        this.f93640f.put(str, disposable);
    }

    public void b() {
        Map<String, io.reactivex.disposables.b> map = this.f93640f;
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
        return this.f93637c;
    }

    public a d() {
        return this.f93635a;
    }

    public b e() {
        return this.f93636b;
    }

    public int f() {
        return this.f93638d;
    }

    public String g() {
        return this.f93639e;
    }

    public void h(int clientId) {
        this.f93637c = clientId;
    }

    public void i(a streamCallback) {
        this.f93635a = streamCallback;
    }

    public void j(b connection) {
        this.f93636b = connection;
    }

    public void k(int mediaType) {
        this.f93638d = mediaType;
    }

    public void l(String startTime) {
        this.f93639e = startTime;
    }
}
