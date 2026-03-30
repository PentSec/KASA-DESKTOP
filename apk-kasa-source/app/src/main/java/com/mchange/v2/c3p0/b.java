package com.mchange.v2.c3p0;

import com.mchange.v2.c3p0.impl.l;
import com.mchange.v2.c3p0.impl.m;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: compiled from: C3P0Registry.java */
/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final i6.g f9809a = i6.d.e(b.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static boolean f9810b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static boolean f9811c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static e6.c f9812d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static e6.e f9813e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Map f9814f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static HashSet f9815g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Map f9816h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Map f9817i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static c6.d f9818j;

    static {
        m mVar = m.f10003a;
        f9812d = mVar;
        f9813e = e6.f.a(mVar, true, false);
        f9814f = new com.mchange.v2.util.a();
        f9815g = new HashSet();
        f9816h = new HashMap();
        f9817i = new HashMap();
        k();
        String strI = b6.c.i("com.mchange.v2.c3p0.management.ManagementCoordinator");
        if (strI == null) {
            try {
                Class.forName("java.lang.management.ManagementFactory");
                int i11 = c6.a.f1683e;
                f9818j = (c6.d) c6.a.class.newInstance();
                return;
            } catch (Exception e11) {
                i6.g gVar = f9809a;
                i6.c cVar = i6.c.f77864i;
                if (gVar.f(cVar)) {
                    gVar.i(cVar, "jdk1.5 management interfaces unavailable... JMX support disabled.", e11);
                }
                f9818j = new c6.e();
                return;
            }
        }
        try {
            f9818j = (c6.d) Class.forName(strI).newInstance();
        } catch (Exception e12) {
            i6.g gVar2 = f9809a;
            i6.c cVar2 = i6.c.f77867l;
            if (gVar2.f(cVar2)) {
                gVar2.i(cVar2, "Could not instantiate user-specified ManagementCoordinator " + strI + ". Using NullManagementCoordinator (c3p0 JMX management disabled!)", e12);
            }
            f9818j = new c6.e();
        }
    }

    private static void a() {
        if (f9811c) {
            return;
        }
        f9818j.d();
        f9811c = true;
    }

    private static void b() {
        if (f9810b) {
            return;
        }
        i6.g gVar = f9809a;
        if (gVar.f(i6.c.f77864i)) {
            gVar.info("Initializing c3p0-0.9.5.3 [built 27-January-2019 00:11:37 -0800; debug? true; trace: 10]");
        }
        f9810b = true;
    }

    public static c c(String str) throws SQLException {
        c cVar;
        if (str == null || str.trim().equals("")) {
            return null;
        }
        try {
            Map map = f9817i;
            synchronized (map) {
                cVar = (c) map.get(str);
                if (cVar == null) {
                    cVar = (c) Class.forName(str).newInstance();
                    map.put(str, cVar);
                }
            }
            return cVar;
        } catch (Exception e11) {
            i6.g gVar = f9809a;
            i6.c cVar2 = i6.c.f77867l;
            if (gVar.f(cVar2)) {
                gVar.i(cVar2, "Could not create for find ConnectionCustomizer with class name '" + str + "'.", e11);
            }
            throw n6.a.d(e11);
        }
    }

    public static ConnectionTester d(String str) {
        ConnectionTester connectionTester;
        try {
            Map map = f9816h;
            synchronized (map) {
                connectionTester = (ConnectionTester) map.get(str);
                if (connectionTester == null) {
                    connectionTester = (ConnectionTester) Class.forName(str).newInstance();
                    map.put(str, connectionTester);
                }
            }
            return connectionTester;
        } catch (Exception e11) {
            i6.g gVar = f9809a;
            i6.c cVar = i6.c.f77867l;
            if (gVar.f(cVar)) {
                gVar.i(cVar, "Could not create for find ConnectionTester with class name '" + str + "'. Using default.", e11);
            }
            return i();
        }
    }

    public static ConnectionTester e() {
        return d(com.mchange.v2.c3p0.impl.d.i());
    }

    private static void f(l lVar) {
        f9814f.put(lVar.getIdentityToken(), lVar);
        if (lVar instanceof f) {
            f9815g.add(lVar);
            f9818j.b((f) lVar);
        }
    }

    private static boolean g(l lVar) {
        return f9814f.keySet().contains(lVar.getIdentityToken());
    }

    public static synchronized void h(f fVar) {
        f9815g.remove(fVar);
        f9818j.a(fVar);
        if (f9815g.isEmpty()) {
            f9818j.c();
            f9811c = false;
        }
    }

    private static ConnectionTester i() {
        try {
            return (ConnectionTester) Class.forName(com.mchange.v2.c3p0.impl.d.i()).newInstance();
        } catch (Exception e11) {
            throw new Error("Huh? We cannot instantiate the hard-coded, default ConnectionTester? We are very broken.", e11);
        }
    }

    public static synchronized l j(l lVar) {
        l lVar2;
        if (lVar instanceof f) {
            b();
            a();
        }
        if (lVar.getIdentityToken() == null) {
            throw new RuntimeException("[c3p0 issue] The identityToken of a registered object should be set prior to registration.");
        }
        lVar2 = (l) f9813e.a(lVar);
        if (!g(lVar2)) {
            f(lVar2);
        }
        return lVar2;
    }

    private static void k() {
        Map map = f9816h;
        synchronized (map) {
            map.clear();
            map.put(com.mchange.v2.c3p0.impl.d.i(), i());
        }
    }
}
