package com.mchange.v2.c3p0.impl;

import com.mchange.v2.c3p0.ConnectionTester;
import com.mchange.v2.resourcepool.CannotAcquireResourceException;
import com.mchange.v2.resourcepool.ResourcePoolException;
import com.mchange.v2.resourcepool.TimeoutException;
import com.mchange.v2.resourcepool.c;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.LinkedList;
import javax.sql.ConnectionEvent;
import javax.sql.ConnectionEventListener;
import javax.sql.ConnectionPoolDataSource;
import javax.sql.PooledConnection;

/* JADX INFO: compiled from: C3P0PooledConnectionPool.java */
/* JADX INFO: loaded from: classes3.dex */
public final class h {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Throwable[] f9948l = new Throwable[1];

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final i6.g f9949m = i6.d.e(h.class);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static e f9950n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static e f9951o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final com.mchange.v2.resourcepool.c f9952a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final ConnectionTester f9954c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final d6.c f9955d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final boolean f9956e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final boolean f9957f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final int f9958g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final z5.a f9959h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final z5.a f9960i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final e f9962k;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ConnectionEventListener f9953b = new d();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final g f9961j = new g();

    /* JADX INFO: compiled from: C3P0PooledConnectionPool.java */
    class b implements c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final boolean f9963a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ConnectionTester f9964b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.mchange.v2.c3p0.c f9965c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ DbAuth f9966d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ ConnectionPoolDataSource f9967e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f9968f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ boolean f9969g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ boolean f9970h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ String f9971i;

        b(ConnectionTester connectionTester, com.mchange.v2.c3p0.c cVar, DbAuth dbAuth, ConnectionPoolDataSource connectionPoolDataSource, String str, boolean z11, boolean z12, String str2) {
            this.f9964b = connectionTester;
            this.f9965c = cVar;
            this.f9966d = dbAuth;
            this.f9967e = connectionPoolDataSource;
            this.f9968f = str;
            this.f9969g = z11;
            this.f9970h = z12;
            this.f9971i = str2;
            this.f9963a = connectionTester instanceof DefaultConnectionTester;
        }

        private void f(Object obj, String str) throws Exception {
            g(obj, null, str);
        }

        private void g(Object obj, Connection connection, String str) throws Exception {
            i6.g gVar = h.f9949m;
            gVar.d("Testing PooledConnection [" + obj + "] on " + str + ".");
            try {
                i(obj, connection);
                gVar.d("Test of PooledConnection [" + obj + "] on " + str + " has SUCCEEDED.");
            } catch (Exception e11) {
                h.f9949m.i(i6.c.f77862g, "Test of PooledConnection [" + obj + "] on " + str + " has FAILED.", e11);
                e11.fillInStackTrace();
                throw e11;
            }
        }

        private void h(Object obj) throws Exception {
            i(obj, null);
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x0041 A[Catch: all -> 0x00a2, Exception -> 0x00a5, TryCatch #1 {Exception -> 0x00a5, blocks: (B:3:0x0009, B:5:0x000f, B:7:0x0013, B:9:0x0017, B:11:0x001b, B:21:0x003d, B:23:0x0041, B:24:0x0048, B:26:0x004e, B:27:0x0061, B:29:0x0065, B:30:0x006c, B:13:0x0024, B:16:0x002b, B:18:0x002f, B:20:0x0038), top: B:66:0x0009, outer: #0 }] */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0048 A[Catch: all -> 0x00a2, Exception -> 0x00a5, TryCatch #1 {Exception -> 0x00a5, blocks: (B:3:0x0009, B:5:0x000f, B:7:0x0013, B:9:0x0017, B:11:0x001b, B:21:0x003d, B:23:0x0041, B:24:0x0048, B:26:0x004e, B:27:0x0061, B:29:0x0065, B:30:0x006c, B:13:0x0024, B:16:0x002b, B:18:0x002f, B:20:0x0038), top: B:66:0x0009, outer: #0 }] */
        /* JADX WARN: Removed duplicated region for block: B:33:0x0097 A[DONT_GENERATE] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private void i(java.lang.Object r7, java.sql.Connection r8) throws java.lang.Exception {
            /*
                Method dump skipped, instruction units count: 297
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mchange.v2.c3p0.impl.h.b.i(java.lang.Object, java.sql.Connection):void");
        }

        @Override // com.mchange.v2.resourcepool.c.a
        public void a(Object obj) throws Exception {
            synchronized (h.this.f9962k.a(obj)) {
                PooledConnection pooledConnection = (PooledConnection) obj;
                try {
                    h.this.M(pooledConnection);
                    if (h.f9949m.f(i6.c.f77862g)) {
                        f(obj, "IDLE CHECK");
                    } else {
                        h(obj);
                    }
                } finally {
                    h.this.K(pooledConnection);
                }
            }
        }

        @Override // com.mchange.v2.resourcepool.c.a
        public Object b() throws Exception {
            PooledConnection pooledConnectionB;
            if (this.f9965c == null) {
                pooledConnectionB = this.f9966d.equals(com.mchange.v2.c3p0.impl.e.f9879b) ? this.f9967e.getPooledConnection() : this.f9967e.getPooledConnection(this.f9966d.getUser(), this.f9966d.getPassword());
            } else {
                try {
                    a0 a0Var = (a0) this.f9967e;
                    pooledConnectionB = this.f9966d.equals(com.mchange.v2.c3p0.impl.e.f9879b) ? a0Var.b(this.f9965c, this.f9968f) : a0Var.c(this.f9966d.getUser(), this.f9966d.getPassword(), this.f9965c, this.f9968f);
                } catch (ClassCastException e11) {
                    throw n6.a.c("Cannot use a ConnectionCustomizer with a non-c3p0 ConnectionPoolDataSource. ConnectionPoolDataSource: " + this.f9967e.getClass().getName(), e11);
                }
            }
            try {
                try {
                    h hVar = h.this;
                    d6.c cVar = hVar.f9955d;
                    if (cVar != null) {
                        if (hVar.f9956e) {
                            ((com.mchange.v2.c3p0.impl.a) pooledConnectionB).c(cVar);
                        } else {
                            h.f9949m.a("StatementPooling not implemented for external (non-c3p0) ConnectionPoolDataSources.");
                        }
                    }
                    Connection connection = null;
                    try {
                        h.this.M(pooledConnectionB);
                        connection = pooledConnectionB.getConnection();
                        com.mchange.v2.c3p0.g.a(connection);
                        return pooledConnectionB;
                    } finally {
                        com.mchange.v1.db.sql.a.a(connection);
                        h.this.K(pooledConnectionB);
                    }
                } catch (Exception e12) {
                    i6.g gVar = h.f9949m;
                    i6.c cVar2 = i6.c.f77867l;
                    if (gVar.f(cVar2)) {
                        gVar.i(cVar2, "A PooledConnection was acquired, but an Exception occurred while preparing it for use. Attempting to destroy.", e12);
                    }
                    try {
                        e(pooledConnectionB, false);
                    } catch (Exception e13) {
                        if (h.f9949m.f(i6.c.f77867l)) {
                            h.f9949m.i(i6.c.f77867l, "An Exception occurred while trying to close partially acquired PooledConnection.", e13);
                        }
                    }
                    throw e12;
                }
            } finally {
                i6.g gVar2 = h.f9949m;
                if (gVar2.f(i6.c.f77863h)) {
                    gVar2.b(this + ".acquireResource() returning. ");
                }
            }
        }

        @Override // com.mchange.v2.resourcepool.c.a
        public void c(Object obj) throws Exception {
            synchronized (h.this.f9962k.a(obj)) {
                if (this.f9965c != null) {
                    Connection connectionB = null;
                    try {
                        try {
                            connectionB = ((com.mchange.v2.c3p0.impl.a) obj).b();
                            h.this.L(connectionB);
                            if (this.f9969g) {
                                if (h.f9949m.f(i6.c.f77862g)) {
                                    f(obj, "CHECKOUT");
                                } else {
                                    h(obj);
                                }
                            }
                            this.f9965c.a(connectionB, this.f9968f);
                        } catch (ClassCastException e11) {
                            throw n6.a.c("Cannot use a ConnectionCustomizer with a non-c3p0 PooledConnection. PooledConnection: " + obj + "; ConnectionPoolDataSource: " + this.f9967e.getClass().getName(), e11);
                        }
                    } finally {
                        h.this.J(connectionB);
                    }
                } else if (this.f9969g) {
                    PooledConnection pooledConnection = (PooledConnection) obj;
                    try {
                        h.this.M(pooledConnection);
                        if (h.f9949m.f(i6.c.f77862g)) {
                            f(pooledConnection, "CHECKOUT");
                        } else {
                            h(pooledConnection);
                        }
                        h.this.K(pooledConnection);
                    } catch (Throwable th2) {
                        h.this.K(pooledConnection);
                        throw th2;
                    }
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v0, types: [com.mchange.v2.c3p0.c] */
        /* JADX WARN: Type inference failed for: r2v1, types: [java.sql.Connection] */
        /* JADX WARN: Type inference failed for: r2v2 */
        @Override // com.mchange.v2.resourcepool.c.a
        public void d(Object obj) throws Exception {
            Connection connectionB;
            Connection connection = null;
            try {
                synchronized (h.this.f9962k.a(obj)) {
                    ?? r22 = this.f9965c;
                    try {
                        if (r22 != 0) {
                            try {
                                connectionB = ((com.mchange.v2.c3p0.impl.a) obj).b();
                            } catch (ClassCastException e11) {
                                e = e11;
                            } catch (Throwable th2) {
                                th = th2;
                                r22 = 0;
                                h.this.J(r22);
                                throw th;
                            }
                            try {
                                h.this.L(connectionB);
                                this.f9965c.d(connectionB, this.f9968f);
                                com.mchange.v2.c3p0.g.a(connectionB);
                                if (this.f9970h) {
                                    if (h.f9949m.f(i6.c.f77862g)) {
                                        f(obj, "CHECKIN");
                                    } else {
                                        h(obj);
                                    }
                                }
                                h.this.J(connectionB);
                            } catch (ClassCastException e12) {
                                e = e12;
                                throw n6.a.c("Cannot use a ConnectionCustomizer with a non-c3p0 PooledConnection. PooledConnection: " + obj + "; ConnectionPoolDataSource: " + this.f9967e.getClass().getName(), e);
                            }
                        } else {
                            PooledConnection pooledConnection = (PooledConnection) obj;
                            try {
                                h.this.M(pooledConnection);
                                connection = pooledConnection.getConnection();
                                com.mchange.v2.c3p0.g.a(connection);
                                if (this.f9970h) {
                                    if (h.f9949m.f(i6.c.f77862g)) {
                                        g(obj, connection, "CHECKIN");
                                    } else {
                                        i(obj, connection);
                                    }
                                }
                            } finally {
                                h.this.K(pooledConnection);
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
            } finally {
                com.mchange.v1.db.sql.a.a(null);
            }
        }

        @Override // com.mchange.v2.resourcepool.c.a
        public void e(Object obj, boolean z11) throws Exception {
            synchronized (h.this.f9962k.a(obj)) {
                try {
                    try {
                        h.this.M((PooledConnection) obj);
                        if (this.f9965c != null) {
                            try {
                                this.f9965c.b(((com.mchange.v2.c3p0.impl.a) obj).b(), this.f9968f);
                            } catch (ClassCastException e11) {
                                throw n6.a.c("Cannot use a ConnectionCustomizer with a non-c3p0 PooledConnection. PooledConnection: " + obj + "; ConnectionPoolDataSource: " + this.f9967e.getClass().getName(), e11);
                            } catch (Exception e12) {
                                i6.g gVar = h.f9949m;
                                i6.c cVar = i6.c.f77867l;
                                if (gVar.f(cVar)) {
                                    gVar.i(cVar, "An exception occurred while executing the onDestroy() method of " + this.f9965c + ". c3p0 will attempt to destroy the target Connection regardless, but this issue  should be investigated and fixed.", e12);
                                }
                            }
                        }
                        i6.g gVar2 = h.f9949m;
                        i6.c cVar2 = i6.c.f77862g;
                        if (gVar2.f(cVar2)) {
                            gVar2.h(cVar2, "Preparing to destroy PooledConnection: " + obj);
                        }
                        if (h.this.f9956e) {
                            ((com.mchange.v2.c3p0.impl.a) obj).a(z11);
                        } else {
                            ((PooledConnection) obj).close();
                        }
                        if (gVar2.f(cVar2)) {
                            gVar2.h(cVar2, "Successfully destroyed PooledConnection: " + obj);
                        }
                    } catch (Exception e13) {
                        i6.g gVar3 = h.f9949m;
                        i6.c cVar3 = i6.c.f77862g;
                        if (gVar3.f(cVar3)) {
                            gVar3.h(cVar3, "Failed to destroy PooledConnection: " + obj);
                        }
                        throw e13;
                    }
                } finally {
                    h.this.K((PooledConnection) obj);
                }
            }
        }
    }

    /* JADX INFO: compiled from: C3P0PooledConnectionPool.java */
    private static class c implements e {
        private c() {
        }

        @Override // com.mchange.v2.c3p0.impl.h.e
        public Object a(Object obj) {
            return ((com.mchange.v2.c3p0.impl.a) obj).f9839a;
        }
    }

    /* JADX INFO: compiled from: C3P0PooledConnectionPool.java */
    class d implements ConnectionEventListener {
        d() {
        }

        private void c(ConnectionEvent connectionEvent) {
            try {
                h.this.f((PooledConnection) connectionEvent.getSource());
            } catch (Exception e11) {
                h.f9949m.i(i6.c.f77867l, "An Exception occurred while trying to check a PooledConection into a ResourcePool.", e11);
            }
        }

        private void f(PooledConnection pooledConnection, int i11) {
            try {
                if (i11 == -8) {
                    i6.g gVar = h.f9949m;
                    if (gVar.f(i6.c.f77867l)) {
                        gVar.a("A ConnectionTest has failed, reporting that all previously acquired Connections are likely invalid. The pool will be reset.");
                    }
                    h.this.f9952a.b();
                    return;
                }
                if (i11 == -1) {
                    h.this.f9952a.m(pooledConnection);
                    return;
                }
                if (i11 == 0) {
                    throw new RuntimeException("connectionErrorOcccurred() should only be called for errors fatal to the Connection.");
                }
                throw new RuntimeException("Bad Connection Tester (" + h.this.f9954c + ") returned invalid status (" + i11 + ").");
            } catch (ResourcePoolException e11) {
                h.f9949m.i(i6.c.f77867l, "Uh oh... our resource pool is probably broken!", e11);
            }
        }

        @Override // javax.sql.ConnectionEventListener
        public void connectionClosed(ConnectionEvent connectionEvent) {
            c(connectionEvent);
        }

        @Override // javax.sql.ConnectionEventListener
        public void connectionErrorOccurred(ConnectionEvent connectionEvent) {
            i6.g gVar = h.f9949m;
            if (gVar.f(i6.c.f77861f)) {
                gVar.e("CONNECTION ERROR OCCURRED!");
            }
            PooledConnection pooledConnection = (PooledConnection) connectionEvent.getSource();
            f(pooledConnection, pooledConnection instanceof com.mchange.v2.c3p0.impl.g ? ((com.mchange.v2.c3p0.impl.g) pooledConnection).r() : pooledConnection instanceof o ? ((o) pooledConnection).t() : -1);
        }
    }

    /* JADX INFO: compiled from: C3P0PooledConnectionPool.java */
    private interface e {
        Object a(Object obj);
    }

    /* JADX INFO: compiled from: C3P0PooledConnectionPool.java */
    static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        LinkedList f9974a = new LinkedList();

        g() {
        }

        synchronized Throwable[] a() {
            if (this.f9974a.size() == 0) {
                return new Throwable[1];
            }
            return (Throwable[]) this.f9974a.remove(0);
        }

        synchronized void b(Throwable[] thArr) {
            thArr[0] = null;
            this.f9974a.add(thArr);
        }
    }

    static {
        f9950n = new f();
        f9951o = new c();
    }

    h(ConnectionPoolDataSource connectionPoolDataSource, DbAuth dbAuth, int i11, int i12, int i13, int i14, int i15, int i16, boolean z11, int i17, int i18, int i19, int i21, int i22, int i23, int i24, boolean z12, boolean z13, boolean z14, boolean z15, int i25, int i26, ConnectionTester connectionTester, com.mchange.v2.c3p0.c cVar, String str, com.mchange.v2.resourcepool.e eVar, z5.e eVar2, z5.e eVar3, String str2) throws SQLException {
        try {
            if (i25 > 0 && i26 > 0) {
                this.f9955d = new d6.a(eVar2, eVar3, i25, i26);
            } else if (i26 > 0) {
                this.f9955d = new d6.d(eVar2, eVar3, i26);
            } else if (i25 > 0) {
                this.f9955d = new d6.b(eVar2, eVar3, i25);
            } else {
                this.f9955d = null;
            }
            this.f9954c = connectionTester;
            this.f9958g = i17;
            this.f9959h = eVar2;
            this.f9960i = eVar3;
            boolean z16 = connectionPoolDataSource instanceof com.mchange.v2.c3p0.h;
            this.f9956e = z16;
            this.f9957f = z16 && this.f9955d != null;
            this.f9962k = z16 ? f9951o : f9950n;
            b bVar = new b(connectionTester, cVar, dbAuth, connectionPoolDataSource, str2, z14, z15, str);
            synchronized (eVar) {
                eVar.m(i11);
                eVar.l(i12);
                eVar.p(i13);
                eVar.k(i14);
                eVar.j(i18 * 1000);
                eVar.o(i19 * 1000);
                eVar.g(i21 * 1000);
                eVar.n(i22 * 1000);
                eVar.h(i23 * 1000);
                eVar.f(i24 * 1000);
                eVar.e(z12);
                eVar.i(z13);
                eVar.b(i15);
                eVar.c(i16);
                eVar.d(z11);
                this.f9952a = eVar.a(bVar);
            }
        } catch (ResourcePoolException e11) {
            throw n6.a.d(e11);
        }
    }

    private boolean H(Connection connection) {
        if (this.f9957f) {
            return this.f9955d.F(connection);
        }
        return true;
    }

    private void I(PooledConnection pooledConnection) throws ResourcePoolException {
        if (this.f9957f) {
            try {
                J(((com.mchange.v2.c3p0.impl.a) pooledConnection).b());
            } catch (ClassCastException e11) {
                i6.g gVar = f9949m;
                i6.c cVar = i6.c.f77866k;
                if (gVar.f(cVar)) {
                    gVar.i(cVar, "You are checking a non-c3p0 PooledConnection implementation intoa c3p0 PooledConnectionPool instance that expects only c3p0-generated PooledConnections.This isn't good, and may indicate a c3p0 bug, or an unusual (and unspported) use of the c3p0 library.", e11);
                }
            }
        }
        this.f9952a.f(pooledConnection);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J(Connection connection) {
        if (this.f9957f) {
            this.f9955d.G(connection);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K(PooledConnection pooledConnection) {
        if (this.f9956e) {
            J(((com.mchange.v2.c3p0.impl.a) pooledConnection).b());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L(Connection connection) throws InterruptedException {
        if (this.f9957f) {
            this.f9955d.H(connection);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M(PooledConnection pooledConnection) throws InterruptedException {
        if (this.f9956e) {
            L(((com.mchange.v2.c3p0.impl.a) pooledConnection).b());
        }
    }

    private Object g() throws ResourcePoolException, InterruptedException {
        Object objS = null;
        boolean zH = false;
        while (!zH) {
            try {
                objS = this.f9952a.s(this.f9958g);
                zH = objS instanceof com.mchange.v2.c3p0.impl.a ? H(((com.mchange.v2.c3p0.impl.a) objS).b()) : true;
                if (!zH && objS != null) {
                    try {
                        this.f9952a.f(objS);
                    } catch (Exception e11) {
                        f9949m.i(i6.c.f77867l, "Failed to check in a Connection that was unusable due to pending Statement closes.", e11);
                    }
                }
            } catch (Throwable th2) {
                if (!zH && objS != null) {
                    try {
                        this.f9952a.f(objS);
                    } catch (Exception e12) {
                        f9949m.i(i6.c.f77867l, "Failed to check in a Connection that was unusable due to pending Statement closes.", e12);
                    }
                }
                throw th2;
            }
        }
        return objS;
    }

    public int A() {
        d6.c cVar = this.f9955d;
        if (cVar == null) {
            return 0;
        }
        return cVar.o();
    }

    public int B() {
        d6.c cVar = this.f9955d;
        if (cVar == null) {
            return 0;
        }
        return cVar.p();
    }

    public int C() {
        d6.c cVar = this.f9955d;
        if (cVar == null) {
            return -1;
        }
        return cVar.r();
    }

    public int D() {
        d6.c cVar = this.f9955d;
        if (cVar == null) {
            return -1;
        }
        return cVar.s();
    }

    public int E() {
        d6.c cVar = this.f9955d;
        if (cVar == null) {
            return -1;
        }
        return cVar.t();
    }

    public long F() throws SQLException {
        try {
            return this.f9952a.g();
        } catch (Exception e11) {
            f9949m.i(i6.c.f77867l, null, e11);
            throw n6.a.d(e11);
        }
    }

    public void G() throws SQLException {
        try {
            this.f9952a.b();
        } catch (Exception e11) {
            f9949m.i(i6.c.f77867l, null, e11);
            throw n6.a.d(e11);
        }
    }

    public void f(PooledConnection pooledConnection) throws SQLException {
        try {
            pooledConnection.removeConnectionEventListener(this.f9953b);
            I(pooledConnection);
        } catch (ResourcePoolException e11) {
            throw n6.a.d(e11);
        }
    }

    public PooledConnection h() throws SQLException {
        try {
            PooledConnection pooledConnection = (PooledConnection) g();
            pooledConnection.addConnectionEventListener(this.f9953b);
            return pooledConnection;
        } catch (CannotAcquireResourceException e11) {
            throw n6.a.b("Connections could not be acquired from the underlying database!", "08001", e11);
        } catch (TimeoutException e12) {
            throw n6.a.c("An attempt by a client to checkout a Connection has timed out.", e12);
        } catch (Exception e13) {
            throw n6.a.d(e13);
        }
    }

    public void i(boolean z11) throws SQLException {
        try {
            d6.c cVar = this.f9955d;
            if (cVar != null) {
                cVar.j();
            }
            e = null;
        } catch (SQLException e11) {
            e = e11;
        }
        try {
            this.f9952a.close(z11);
        } catch (ResourcePoolException e12) {
            if (e != null) {
                i6.g gVar = f9949m;
                i6.c cVar2 = i6.c.f77867l;
                if (gVar.f(cVar2)) {
                    gVar.i(cVar2, "An Exception occurred while closing the StatementCache.", e);
                }
            }
            e = e12;
        }
        if (e != null) {
            throw n6.a.d(e);
        }
    }

    public String j() {
        d6.c cVar = this.f9955d;
        return cVar == null ? "Statement caching disabled." : cVar.n();
    }

    public float k() throws SQLException {
        try {
            return this.f9952a.e() / 1000.0f;
        } catch (ResourcePoolException e11) {
            throw n6.a.d(e11);
        }
    }

    public Throwable l() throws SQLException {
        try {
            return this.f9952a.o();
        } catch (Exception e11) {
            f9949m.i(i6.c.f77867l, null, e11);
            throw n6.a.d(e11);
        }
    }

    public Throwable m() throws SQLException {
        try {
            return this.f9952a.p();
        } catch (Exception e11) {
            f9949m.i(i6.c.f77867l, null, e11);
            throw n6.a.d(e11);
        }
    }

    public Throwable n() throws SQLException {
        try {
            return this.f9952a.k();
        } catch (Exception e11) {
            f9949m.i(i6.c.f77867l, null, e11);
            throw n6.a.d(e11);
        }
    }

    public Throwable o() throws SQLException {
        try {
            return this.f9952a.n();
        } catch (Exception e11) {
            f9949m.i(i6.c.f77867l, null, e11);
            throw n6.a.d(e11);
        }
    }

    public Throwable p() throws SQLException {
        try {
            return this.f9952a.r();
        } catch (Exception e11) {
            f9949m.i(i6.c.f77867l, null, e11);
            throw n6.a.d(e11);
        }
    }

    public int q() throws SQLException {
        try {
            return this.f9952a.j();
        } catch (Exception e11) {
            f9949m.i(i6.c.f77867l, null, e11);
            throw n6.a.d(e11);
        }
    }

    public int r() throws SQLException {
        try {
            return this.f9952a.a();
        } catch (Exception e11) {
            f9949m.i(i6.c.f77867l, null, e11);
            throw n6.a.d(e11);
        }
    }

    public long s() throws SQLException {
        try {
            return this.f9952a.l();
        } catch (Exception e11) {
            f9949m.i(i6.c.f77867l, null, e11);
            throw n6.a.d(e11);
        }
    }

    public long t() throws SQLException {
        try {
            return this.f9952a.q();
        } catch (Exception e11) {
            f9949m.i(i6.c.f77867l, null, e11);
            throw n6.a.d(e11);
        }
    }

    public long u() throws SQLException {
        try {
            return this.f9952a.i();
        } catch (Exception e11) {
            f9949m.i(i6.c.f77867l, null, e11);
            throw n6.a.d(e11);
        }
    }

    public int v() throws SQLException {
        try {
            return this.f9952a.h();
        } catch (Exception e11) {
            f9949m.i(i6.c.f77867l, null, e11);
            throw n6.a.d(e11);
        }
    }

    public int w() throws SQLException {
        try {
            return this.f9952a.c();
        } catch (ResourcePoolException e11) {
            throw n6.a.d(e11);
        }
    }

    public int x() throws SQLException {
        try {
            return this.f9952a.d();
        } catch (Exception e11) {
            f9949m.i(i6.c.f77867l, null, e11);
            throw n6.a.d(e11);
        }
    }

    public long y() throws SQLException {
        try {
            return this.f9952a.getStartTime();
        } catch (Exception e11) {
            f9949m.i(i6.c.f77867l, null, e11);
            throw n6.a.d(e11);
        }
    }

    public int z() {
        d6.c cVar = this.f9955d;
        if (cVar == null) {
            return 0;
        }
        return cVar.q();
    }

    /* JADX INFO: compiled from: C3P0PooledConnectionPool.java */
    private static class f implements e {
        private f() {
        }

        @Override // com.mchange.v2.c3p0.impl.h.e
        public Object a(Object obj) {
            return obj;
        }
    }
}
