package q90;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import r90.j;
import v70.d;

/* JADX INFO: compiled from: MiddleWareManager.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f87040a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentHashMap<Integer, c> f87041b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicInteger f87042c;

    /* JADX INFO: compiled from: MiddleWareManager.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static a f87043a = new a();
    }

    public static a e() {
        return b.f87043a;
    }

    private c f(int id2) {
        return this.f87041b.get(Integer.valueOf(id2));
    }

    protected int a(m90.a cloudInfo, String clientHwaddr, String clientType, int p2pType, boolean isSubDevice, boolean isPreConnection) {
        if (this.f87041b.size() >= 128) {
            return -1;
        }
        int andIncrement = this.f87042c.getAndIncrement();
        c cVar = new c(andIncrement);
        cVar.x(isPreConnection);
        k90.a aVarQ = cVar.q();
        p90.b bVar = new p90.b();
        bVar.h(cVar.r());
        h90.a cVar2 = cloudInfo.u() ? new o90.c(cloudInfo, clientHwaddr, clientType) : p2pType == 1 ? new j(cloudInfo, clientHwaddr, clientType, isSubDevice) : new z90.a(cloudInfo, clientHwaddr, clientType, isSubDevice);
        cVar2.i(cVar.s());
        cVar2.h(aVarQ);
        cVar.w(cVar2);
        cVar.v(bVar);
        this.f87041b.put(Integer.valueOf(andIncrement), cVar);
        return andIncrement;
    }

    protected void b(int opid) {
        c cVarF = f(opid);
        if (cVarF != null) {
            d.c(this.f87040a, "destroy middleware[" + opid + "]");
            cVarF.n();
        }
        this.f87041b.remove(Integer.valueOf(opid));
    }

    protected int c(int id2) {
        c cVarF = f(id2);
        if (cVarF != null) {
            return cVarF.o();
        }
        return -1;
    }

    protected int d(int id2) {
        c cVarF = f(id2);
        if (cVarF != null) {
            return cVarF.p();
        }
        return -1;
    }

    protected com.tplink.libtpp2prelay.bean.c g(int id2) {
        c cVarF = f(id2);
        if (cVarF != null) {
            return cVarF.t();
        }
        return null;
    }

    protected aa0.b h(int id2) {
        c cVarF = f(id2);
        if (cVarF != null) {
            return cVarF.u();
        }
        return null;
    }

    protected void i(int id2, o90.a callback) {
        c cVarF = f(id2);
        if (cVarF != null) {
            cVarF.z(callback);
        }
    }

    protected void j(int id2, w90.b callback) {
        c cVarF = f(id2);
        if (cVarF != null) {
            cVarF.y(callback);
        }
    }

    protected int k(int id2, m90.b device, int streamType, int resolution, int timeout) {
        c cVarF = e().f(id2);
        if (cVarF != null) {
            return cVarF.A(device, streamType, resolution, timeout);
        }
        return -1;
    }

    private a() {
        this.f87040a = getClass().getSimpleName();
        this.f87041b = new ConcurrentHashMap<>();
        this.f87042c = new AtomicInteger(0);
    }
}
