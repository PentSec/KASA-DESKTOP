package u70;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: LiveStreamConnectionInfo.java */
/* JADX INFO: loaded from: classes6.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<a> f90681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<b> f90682b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<String, io.reactivex.disposables.b> f90683c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f90684d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f90685e = 0;

    public void a(b liveStreamConnection) {
        if (this.f90682b == null) {
            this.f90682b = new ArrayList();
        }
        this.f90682b.add(liveStreamConnection);
    }

    public void b(String deviceIdMD5, int connectType, io.reactivex.disposables.b disposable) {
        if (this.f90683c == null) {
            this.f90683c = new ConcurrentHashMap();
        }
        String str = deviceIdMD5 + "_" + connectType;
        io.reactivex.disposables.b bVar = this.f90683c.get(str);
        if (bVar != null && !bVar.isDisposed()) {
            bVar.dispose();
        }
        this.f90683c.put(str, disposable);
    }

    public void c(a streamConnectionCallBack) {
        if (this.f90681a == null) {
            this.f90681a = new ArrayList();
        }
        this.f90681a.add(streamConnectionCallBack);
    }

    public void d() {
        Map<String, io.reactivex.disposables.b> map = this.f90683c;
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

    public void e() {
        List<a> list = this.f90681a;
        if (list != null) {
            list.clear();
        }
    }

    public void f(String mac, int connectType) {
        if (this.f90683c == null) {
            this.f90683c = new ConcurrentHashMap();
        }
        io.reactivex.disposables.b bVar = this.f90683c.get(mac + "_" + connectType);
        if (bVar == null || bVar.isDisposed()) {
            return;
        }
        bVar.dispose();
    }

    public int g() {
        return this.f90685e;
    }

    public List<b> h() {
        return this.f90682b;
    }

    public List<a> i() {
        return this.f90681a;
    }

    public boolean j() {
        return this.f90684d;
    }

    public void k() {
        this.f90684d = true;
    }

    public void l(int connectionResult) {
        this.f90685e = connectionResult;
    }

    public void m(boolean retry) {
        this.f90684d = retry;
    }
}
