package uc0;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: VodConnectionManager.java */
/* JADX INFO: loaded from: classes6.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<String, uc0.b> f90756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private e f90757b;

    /* JADX INFO: compiled from: VodConnectionManager.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static f f90758a = new f();
    }

    public static f c() {
        return b.f90758a;
    }

    private void e() {
        Iterator<String> it = this.f90756a.keySet().iterator();
        while (it.hasNext()) {
            uc0.b bVarRemove = this.f90756a.remove(it.next());
            if (bVarRemove != null) {
                bVarRemove.B(null);
                bVarRemove.s();
            }
        }
    }

    public void a(final String deviceIdMD5) {
        uc0.b bVar = this.f90756a.get(deviceIdMD5);
        if (bVar == null) {
            bVar = new uc0.b(deviceIdMD5);
            this.f90756a.put(deviceIdMD5, bVar);
        }
        bVar.B(this.f90757b);
        bVar.q();
    }

    public void b(final String deviceIdMD5, long startTime, long endTime, int[] eventType, boolean supportFilter) {
        uc0.b bVar = this.f90756a.get(deviceIdMD5);
        if (bVar != null) {
            bVar.z(startTime);
            bVar.w(endTime);
            bVar.x(eventType);
            bVar.A(supportFilter);
        } else {
            uc0.b bVar2 = new uc0.b(deviceIdMD5, startTime, endTime, eventType, supportFilter);
            this.f90756a.put(deviceIdMD5, bVar2);
            bVar = bVar2;
        }
        bVar.B(this.f90757b);
        bVar.q();
    }

    public void d() {
        e();
    }

    public void f(String deviceIdMD5) {
        uc0.b bVar = this.f90756a.get(deviceIdMD5);
        if (bVar != null) {
            bVar.t();
        }
    }

    public void g(String deviceIdMD5, int connectionType) {
        uc0.b bVar = this.f90756a.get(deviceIdMD5);
        if (bVar != null) {
            bVar.u(connectionType);
        }
    }

    public void h() {
        Iterator it = new ArrayList(this.f90756a.keySet()).iterator();
        while (it.hasNext()) {
            uc0.b bVar = this.f90756a.get((String) it.next());
            if (bVar != null) {
                bVar.v();
            }
        }
    }

    public void i(e connectionCallback) {
        this.f90757b = connectionCallback;
    }

    public void j(String deviceIdMD5, boolean isForce) {
        uc0.b bVar = this.f90756a.get(deviceIdMD5);
        if (bVar != null) {
            bVar.y(isForce);
        }
    }

    public void k(String deviceIdMD5, boolean skip) {
        uc0.b bVar = this.f90756a.get(deviceIdMD5);
        if (bVar != null) {
            bVar.C(skip);
        }
    }

    private f() {
        this.f90756a = new ConcurrentHashMap();
    }
}
