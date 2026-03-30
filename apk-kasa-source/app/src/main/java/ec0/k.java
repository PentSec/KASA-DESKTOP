package ec0;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: VideoDownLoader.java */
/* JADX INFO: loaded from: classes6.dex */
public class k implements n, cc0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<m, j> f75126a = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<m, a> f75127b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private cc0.a f75128c;

    public k() {
        cc0.b.b().d(this);
    }

    @Override // ec0.n
    public void a(String deviceIdMD5, int newClientID) {
        cc0.b.b().f(deviceIdMD5, newClientID);
        for (Map.Entry<m, j> entry : this.f75126a.entrySet()) {
            if (entry.getKey().b().equals(deviceIdMD5)) {
                entry.getValue().J(newClientID);
            }
        }
    }

    @Override // ec0.n
    public void b(String deviceIdMD5) {
        cc0.b.b().c(deviceIdMD5);
    }

    @Override // cc0.a
    public void c(String deviceIDMD5) {
        cc0.a aVar = this.f75128c;
        if (aVar != null) {
            aVar.c(deviceIDMD5);
        }
    }

    @Override // ec0.n
    public void d(m videoInfo) {
        j jVar = this.f75126a.get(videoInfo);
        if (jVar != null) {
            jVar.E(this.f75127b.get(videoInfo));
        }
    }

    @Override // ec0.n
    public void e(m videoInfo, a callback) {
        j jVar = this.f75126a.get(videoInfo);
        if (jVar == null) {
            jVar = new j(videoInfo);
            this.f75126a.put(videoInfo, jVar);
        }
        this.f75127b.put(videoInfo, callback);
        jVar.E(callback);
    }

    @Override // ec0.n
    public void f(m videoInfo) {
        j jVarRemove = this.f75126a.remove(videoInfo);
        if (jVarRemove != null) {
            jVarRemove.u();
            jVarRemove.v();
        }
        this.f75127b.remove(videoInfo);
    }

    @Override // ec0.n
    public void g(m videoInfo) {
        j jVarRemove = this.f75126a.remove(videoInfo);
        if (jVarRemove != null) {
            jVarRemove.v();
        }
        this.f75127b.remove(videoInfo);
    }

    @Override // ec0.n
    public void h(cc0.a callback) {
        this.f75128c = callback;
    }
}
