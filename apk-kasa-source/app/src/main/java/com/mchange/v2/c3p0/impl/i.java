package com.mchange.v2.c3p0.impl;

import com.mchange.v2.c3p0.ConnectionTester;
import java.lang.reflect.Method;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.sql.SQLException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.Timer;
import javax.sql.ConnectionPoolDataSource;
import javax.sql.PooledConnection;

/* JADX INFO: compiled from: C3P0PooledConnectionPoolManager.java */
/* JADX INFO: loaded from: classes3.dex */
public final class i {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final i6.g f9975n = i6.d.e(i.class);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final e6.c f9976o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static final e6.e f9977p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    z5.e f9978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    z5.e f9979b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Timer f9980c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    com.mchange.v2.resourcepool.e f9981d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Map f9982e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final ConnectionPoolDataSource f9983f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final Map f9984g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final Map f9985h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final Map f9986i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final DbAuth f9987j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final String f9988k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final String f9989l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    int f9990m;

    /* JADX INFO: compiled from: C3P0PooledConnectionPoolManager.java */
    class a implements PrivilegedAction<Void> {
        a() {
        }

        @Override // java.security.PrivilegedAction
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void run() {
            i.this.a();
            return null;
        }
    }

    /* JADX INFO: compiled from: C3P0PooledConnectionPoolManager.java */
    class b extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f9992a;

        b(ClassLoader classLoader, boolean z11) {
            this.f9992a = z11;
            setContextClassLoader(classLoader);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            i.this.u0(this.f9992a);
        }
    }

    static {
        m mVar = m.f10003a;
        f9976o = mVar;
        f9977p = e6.f.a(mVar, true, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public i(javax.sql.ConnectionPoolDataSource r4, java.util.Map r5, java.util.Map r6, int r7, java.lang.String r8, java.lang.String r9) throws java.sql.SQLException {
        /*
            r3 = this;
            r3.<init>()
            r0 = 0
            r3.f9983f = r4     // Catch: java.lang.Exception -> L93
            r3.f9985h = r5     // Catch: java.lang.Exception -> L93
            r3.f9990m = r7     // Catch: java.lang.Exception -> L93
            r3.f9988k = r8     // Catch: java.lang.Exception -> L93
            r3.f9989l = r9     // Catch: java.lang.Exception -> L93
            if (r5 == 0) goto L3c
            java.lang.String r7 = "overrideDefaultUser"
            java.lang.Object r7 = r5.get(r7)     // Catch: java.lang.Exception -> L93
            java.lang.String r7 = (java.lang.String) r7     // Catch: java.lang.Exception -> L93
            java.lang.String r8 = "overrideDefaultPassword"
            java.lang.Object r8 = r5.get(r8)     // Catch: java.lang.Exception -> L93
            java.lang.String r8 = (java.lang.String) r8     // Catch: java.lang.Exception -> L93
            if (r7 != 0) goto L34
            java.lang.String r7 = "user"
            java.lang.Object r7 = r5.get(r7)     // Catch: java.lang.Exception -> L93
            java.lang.String r7 = (java.lang.String) r7     // Catch: java.lang.Exception -> L93
            java.lang.String r8 = "password"
            java.lang.Object r5 = r5.get(r8)     // Catch: java.lang.Exception -> L93
            r8 = r5
            java.lang.String r8 = (java.lang.String) r8     // Catch: java.lang.Exception -> L93
        L34:
            if (r7 == 0) goto L3c
            com.mchange.v2.c3p0.impl.DbAuth r5 = new com.mchange.v2.c3p0.impl.DbAuth     // Catch: java.lang.Exception -> L93
            r5.<init>(r7, r8)     // Catch: java.lang.Exception -> L93
            goto L3d
        L3c:
            r5 = r0
        L3d:
            if (r5 != 0) goto L43
            com.mchange.v2.c3p0.impl.DbAuth r5 = com.mchange.v2.c3p0.impl.e.d(r4)     // Catch: java.lang.Exception -> L93
        L43:
            r3.f9987j = r5     // Catch: java.lang.Exception -> L93
            java.util.HashMap r5 = new java.util.HashMap     // Catch: java.lang.Exception -> L93
            r5.<init>()     // Catch: java.lang.Exception -> L93
            java.lang.Class r7 = r4.getClass()     // Catch: java.lang.Exception -> L93
            java.beans.BeanInfo r7 = java.beans.Introspector.getBeanInfo(r7)     // Catch: java.lang.Exception -> L93
            java.beans.PropertyDescriptor[] r7 = r7.getPropertyDescriptors()     // Catch: java.lang.Exception -> L93
            int r8 = r7.length     // Catch: java.lang.Exception -> L93
            r9 = 0
        L58:
            if (r9 >= r8) goto L6c
            r1 = r7[r9]     // Catch: java.lang.Exception -> L93
            java.lang.String r2 = r1.getName()     // Catch: java.lang.Exception -> L93
            java.lang.reflect.Method r1 = r1.getReadMethod()     // Catch: java.lang.Exception -> L93
            if (r1 == 0) goto L69
            r5.put(r2, r1)     // Catch: java.lang.Exception -> L93
        L69:
            int r9 = r9 + 1
            goto L58
        L6c:
            r3.f9984g = r5     // Catch: java.lang.Exception -> L93
            if (r6 != 0) goto L8d
            java.lang.String r6 = "userOverridesAsString"
            java.lang.Object r5 = r5.get(r6)     // Catch: java.lang.Exception -> L93
            java.lang.reflect.Method r5 = (java.lang.reflect.Method) r5     // Catch: java.lang.Exception -> L93
            if (r5 == 0) goto L88
            java.lang.Object r4 = r5.invoke(r4, r0)     // Catch: java.lang.Exception -> L93
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Exception -> L93
            java.util.Map r4 = com.mchange.v2.c3p0.impl.e.e(r4)     // Catch: java.lang.Exception -> L93
            r3.f9986i = r4     // Catch: java.lang.Exception -> L93
            goto L8f
        L88:
            java.util.Map r4 = java.util.Collections.EMPTY_MAP     // Catch: java.lang.Exception -> L93
            r3.f9986i = r4     // Catch: java.lang.Exception -> L93
            goto L8f
        L8d:
            r3.f9986i = r6     // Catch: java.lang.Exception -> L93
        L8f:
            r3.w0()     // Catch: java.lang.Exception -> L93
            return
        L93:
            r4 = move-exception
            i6.g r5 = com.mchange.v2.c3p0.impl.i.f9975n
            i6.c r6 = i6.c.f77861f
            r5.i(r6, r0, r4)
            java.sql.SQLException r4 = n6.a.d(r4)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mchange.v2.c3p0.impl.i.<init>(javax.sql.ConnectionPoolDataSource, java.util.Map, java.util.Map, int, java.lang.String, java.lang.String):void");
    }

    private int A() {
        try {
            return y("maxAdministrativeTaskTime", null);
        } catch (Exception e11) {
            i6.g gVar = f9975n;
            i6.c cVar = i6.c.f77861f;
            if (gVar.f(cVar)) {
                gVar.i(cVar, "Could not fetch int property", e11);
            }
            return d.w();
        }
    }

    private int B(String str) {
        try {
            return y("maxConnectionAge", str);
        } catch (Exception e11) {
            i6.g gVar = f9975n;
            i6.c cVar = i6.c.f77861f;
            if (gVar.f(cVar)) {
                gVar.i(cVar, "Could not fetch int property", e11);
            }
            return d.x();
        }
    }

    private int C(String str) {
        try {
            return y("maxIdleTime", str);
        } catch (Exception e11) {
            i6.g gVar = f9975n;
            i6.c cVar = i6.c.f77861f;
            if (gVar.f(cVar)) {
                gVar.i(cVar, "Could not fetch int property", e11);
            }
            return d.y();
        }
    }

    private int D(String str) {
        try {
            return y("maxIdleTimeExcessConnections", str);
        } catch (Exception e11) {
            i6.g gVar = f9975n;
            i6.c cVar = i6.c.f77861f;
            if (gVar.f(cVar)) {
                gVar.i(cVar, "Could not fetch int property", e11);
            }
            return d.z();
        }
    }

    private int E(String str) {
        try {
            return y("maxPoolSize", str);
        } catch (Exception e11) {
            i6.g gVar = f9975n;
            i6.c cVar = i6.c.f77861f;
            if (gVar.f(cVar)) {
                gVar.i(cVar, "Could not fetch int property", e11);
            }
            return d.A();
        }
    }

    private int F(String str) {
        try {
            return y("maxStatements", str);
        } catch (Exception e11) {
            i6.g gVar = f9975n;
            i6.c cVar = i6.c.f77861f;
            if (gVar.f(cVar)) {
                gVar.i(cVar, "Could not fetch int property", e11);
            }
            return d.B();
        }
    }

    private int G(String str) {
        try {
            return y("maxStatementsPerConnection", str);
        } catch (Exception e11) {
            i6.g gVar = f9975n;
            i6.c cVar = i6.c.f77861f;
            if (gVar.f(cVar)) {
                gVar.i(cVar, "Could not fetch int property", e11);
            }
            return d.C();
        }
    }

    private Object N(String str, String str2) {
        Object objInvoke;
        Map map;
        Object objF = str2 != null ? b6.c.f(str, str2, this.f9986i) : null;
        if (objF == null && (map = this.f9985h) != null) {
            objF = map.get(str);
        }
        if (objF == null) {
            try {
                Method method = (Method) this.f9984g.get(str);
                if (method != null && (objInvoke = method.invoke(this.f9983f, null)) != null) {
                    objF = objInvoke.toString();
                }
            } catch (Exception e11) {
                i6.g gVar = f9975n;
                i6.c cVar = i6.c.f77867l;
                if (gVar.f(cVar)) {
                    gVar.i(cVar, "An exception occurred while trying to read property '" + str + "' from ConnectionPoolDataSource: " + this.f9983f + ". Default config value will be used.", e11);
                }
            }
        }
        return objF == null ? b6.a.p(str, null) : objF;
    }

    private boolean T() {
        try {
            return m("privilegeSpawnedThreads", null);
        } catch (Exception e11) {
            i6.g gVar = f9975n;
            i6.c cVar = i6.c.f77861f;
            if (gVar.f(cVar)) {
                gVar.i(cVar, "Could not fetch boolean property", e11);
            }
            return d.I();
        }
    }

    private int U(String str) {
        try {
            return y("propertyCycle", str);
        } catch (Exception e11) {
            i6.g gVar = f9975n;
            i6.c cVar = i6.c.f77861f;
            if (gVar.f(cVar)) {
                gVar.i(cVar, "Could not fetch int property", e11);
            }
            return d.J();
        }
    }

    private int X() {
        try {
            return y("statementCacheNumDeferredCloseThreads", null);
        } catch (Exception e11) {
            i6.g gVar = f9975n;
            i6.c cVar = i6.c.f77861f;
            if (gVar.f(cVar)) {
                gVar.i(cVar, "Could not fetch int property", e11);
            }
            return d.K();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a() {
        String strS0 = s0();
        this.f9980c = new Timer(strS0 + "-AdminTaskTimer", true);
        int iA = A();
        this.f9978a = g(this.f9990m, iA, this.f9980c, strS0 + "-HelperThread");
        int iX = X();
        if (iX > 0) {
            this.f9979b = g(iX, iA, this.f9980c, strS0 + "-DeferredStatementDestroyerThread");
        } else {
            this.f9979b = null;
        }
        this.f9981d = com.mchange.v2.resourcepool.b.q(this.f9978a, this.f9980c);
        this.f9982e = new HashMap();
    }

    private h f(DbAuth dbAuth) throws Throwable {
        String strS;
        String user = dbAuth.getUser();
        String strL = l(user);
        if (strL != null) {
            strS = t0(strL, dbAuth);
            if (S(user) != null) {
                i6.g gVar = f9975n;
                i6.c cVar = i6.c.f77867l;
                if (gVar.f(cVar)) {
                    gVar.c(cVar, i.class.getName(), "createPooledConnectionPool", "[c3p0] Both automaticTestTable and preferredTestQuery have been set! Using automaticTestTable, and ignoring preferredTestQuery. Real test query is ''{0}''.", strS);
                }
            }
        } else {
            if (!this.f9987j.equals(dbAuth)) {
                h(dbAuth);
            }
            strS = S(user);
        }
        return new h(this.f9983f, dbAuth, H(user), E(user), x(user), i(user), j(user), k(user), n(user), o(user), w(user), C(user), D(user), B(user), U(user), r0(user), u(user), v(user), k0(user), j0(user), F(user), G(user), r(user), p(user), strS, this.f9981d, this.f9978a, this.f9979b, this.f9988k);
    }

    private z5.e g(int i11, int i12, Timer timer, String str) {
        if (i12 <= 0) {
            return new z5.e(i11, true, timer, str);
        }
        int i13 = i12 * 1000;
        return new z5.e(i11, true, i13, i13 * 3, i13 * 6, timer, str);
    }

    private void h(DbAuth dbAuth) throws SQLException {
        PooledConnection pooledConnection = dbAuth.equals(this.f9987j) ? this.f9983f.getPooledConnection() : this.f9983f.getPooledConnection(dbAuth.getUser(), dbAuth.getPassword());
        try {
            com.mchange.v1.db.sql.a.a(pooledConnection.getConnection());
            try {
                pooledConnection.close();
            } catch (Exception e11) {
                f9975n.i(i6.c.f77867l, "A PooledConnection failed to close.", e11);
            }
        } catch (Throwable th2) {
            com.mchange.v1.db.sql.a.a(null);
            if (pooledConnection != null) {
                try {
                    pooledConnection.close();
                } catch (Exception e12) {
                    f9975n.i(i6.c.f77867l, "A PooledConnection failed to close.", e12);
                }
            }
            throw th2;
        }
    }

    private int i(String str) {
        try {
            return y("acquireIncrement", str);
        } catch (Exception e11) {
            i6.g gVar = f9975n;
            i6.c cVar = i6.c.f77861f;
            if (gVar.f(cVar)) {
                gVar.i(cVar, "Could not fetch int property", e11);
            }
            return d.a();
        }
    }

    private String i0(String str, String str2) {
        Object objN = N(str, str2);
        if (objN == null) {
            return null;
        }
        return objN.toString();
    }

    private int j(String str) {
        try {
            return y("acquireRetryAttempts", str);
        } catch (Exception e11) {
            i6.g gVar = f9975n;
            i6.c cVar = i6.c.f77861f;
            if (gVar.f(cVar)) {
                gVar.i(cVar, "Could not fetch int property", e11);
            }
            return d.b();
        }
    }

    private boolean j0(String str) {
        try {
            return m("testConnectionOnCheckin", str);
        } catch (Exception e11) {
            i6.g gVar = f9975n;
            i6.c cVar = i6.c.f77861f;
            if (gVar.f(cVar)) {
                gVar.i(cVar, "Could not fetch boolean property", e11);
            }
            return d.L();
        }
    }

    private int k(String str) {
        try {
            return y("acquireRetryDelay", str);
        } catch (Exception e11) {
            i6.g gVar = f9975n;
            i6.c cVar = i6.c.f77861f;
            if (gVar.f(cVar)) {
                gVar.i(cVar, "Could not fetch int property", e11);
            }
            return d.c();
        }
    }

    private boolean k0(String str) {
        try {
            return m("testConnectionOnCheckout", str);
        } catch (Exception e11) {
            i6.g gVar = f9975n;
            i6.c cVar = i6.c.f77861f;
            if (gVar.f(cVar)) {
                gVar.i(cVar, "Could not fetch boolean property", e11);
            }
            return d.M();
        }
    }

    private boolean m(String str, String str2) throws Exception {
        Object objN = N(str, str2);
        if (objN instanceof Boolean) {
            return ((Boolean) objN).booleanValue();
        }
        if (objN instanceof String) {
            return com.mchange.v1.lang.a.a((String) objN);
        }
        throw new Exception("Unexpected object found for putative boolean property '" + str + "': " + objN);
    }

    private boolean n(String str) {
        try {
            return m("breakAfterAcquireFailure", str);
        } catch (Exception e11) {
            i6.g gVar = f9975n;
            i6.c cVar = i6.c.f77861f;
            if (gVar.f(cVar)) {
                gVar.i(cVar, "Could not fetch boolean property", e11);
            }
            return d.f();
        }
    }

    private int o(String str) {
        try {
            return y("checkoutTimeout", str);
        } catch (Exception e11) {
            i6.g gVar = f9975n;
            i6.c cVar = i6.c.f77861f;
            if (gVar.f(cVar)) {
                gVar.i(cVar, "Could not fetch int property", e11);
            }
            return d.g();
        }
    }

    private com.mchange.v2.c3p0.c p(String str) throws SQLException {
        return com.mchange.v2.c3p0.b.c(q(str));
    }

    private String q(String str) {
        return i0("connectionCustomizerClassName", str);
    }

    private ConnectionTester r(String str) {
        return com.mchange.v2.c3p0.b.d(s(str));
    }

    private int r0(String str) {
        try {
            return y("unreturnedConnectionTimeout", str);
        } catch (Exception e11) {
            i6.g gVar = f9975n;
            i6.c cVar = i6.c.f77861f;
            if (gVar.f(cVar)) {
                gVar.i(cVar, "Could not fetch int property", e11);
            }
            return d.N();
        }
    }

    private String s(String str) {
        return i0("connectionTesterClassName", str);
    }

    private String s0() {
        StringBuffer stringBuffer = new StringBuffer(512);
        stringBuffer.append("C3P0PooledConnectionPoolManager");
        stringBuffer.append('[');
        stringBuffer.append("identityToken->");
        stringBuffer.append(this.f9988k);
        String str = this.f9988k;
        if (str == null || !str.equals(this.f9989l)) {
            stringBuffer.append(", dataSourceName->");
            stringBuffer.append(this.f9989l);
        }
        stringBuffer.append(']');
        return stringBuffer.toString();
    }

    private String t() {
        try {
            return i0("contextClassLoaderSource", null);
        } catch (Exception e11) {
            i6.g gVar = f9975n;
            i6.c cVar = i6.c.f77861f;
            if (gVar.f(cVar)) {
                gVar.i(cVar, "Could not fetch String property", e11);
            }
            return d.j();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:75:0x011d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.sql.ResultSet] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.sql.Statement] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.sql.Connection] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.sql.Connection] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.sql.ResultSet] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.sql.Statement] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.sql.ResultSet] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String t0(java.lang.String r12, com.mchange.v2.c3p0.impl.DbAuth r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 298
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mchange.v2.c3p0.impl.i.t0(java.lang.String, com.mchange.v2.c3p0.impl.DbAuth):java.lang.String");
    }

    private boolean u(String str) {
        try {
            return m("debugUnreturnedConnectionStackTraces", str);
        } catch (Exception e11) {
            i6.g gVar = f9975n;
            i6.c cVar = i6.c.f77861f;
            if (gVar.f(cVar)) {
                gVar.i(cVar, "Could not fetch boolean property", e11);
            }
            return d.l();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u0(boolean z11) {
        if (z11) {
            AccessController.doPrivileged(new a());
        } else {
            a();
        }
    }

    private boolean v(String str) {
        try {
            return m("forceSynchronousCheckins", str);
        } catch (Exception e11) {
            i6.g gVar = f9975n;
            i6.c cVar = i6.c.f77861f;
            if (gVar.f(cVar)) {
                gVar.i(cVar, "Could not fetch boolean property", e11);
            }
            return d.p();
        }
    }

    private synchronized void v0(boolean z11) {
        Iterator it = this.f9982e.values().iterator();
        while (it.hasNext()) {
            try {
                ((h) it.next()).i(z11);
            } catch (Exception e11) {
                f9975n.i(i6.c.f77867l, "An Exception occurred while trying to clean up a pool!", e11);
            }
        }
        this.f9978a.close(true);
        z5.e eVar = this.f9979b;
        if (eVar != null) {
            eVar.close(false);
        }
        this.f9980c.cancel();
        this.f9978a = null;
        this.f9980c = null;
        this.f9981d = null;
        this.f9982e = null;
    }

    private int w(String str) {
        try {
            return y("idleConnectionTestPeriod", str);
        } catch (Exception e11) {
            i6.g gVar = f9975n;
            i6.c cVar = i6.c.f77861f;
            if (gVar.f(cVar)) {
                gVar.i(cVar, "Could not fetch int property", e11);
            }
            return d.s();
        }
    }

    private void w0() {
        boolean zT = T();
        String strT = t();
        try {
            if ("library".equalsIgnoreCase(strT)) {
                b bVar = new b(i.class.getClassLoader(), zT);
                bVar.start();
                bVar.join();
                return;
            }
            if ("none".equalsIgnoreCase(strT)) {
                b bVar2 = new b(null, zT);
                bVar2.start();
                bVar2.join();
                return;
            }
            i6.g gVar = f9975n;
            i6.c cVar = i6.c.f77867l;
            if (gVar.f(cVar) && !"caller".equalsIgnoreCase(strT)) {
                gVar.h(cVar, "Unknown contextClassLoaderSource: " + strT + " -- should be 'caller', 'library', or 'none'. Using default value 'caller'.");
            }
            u0(zT);
        } catch (InterruptedException e11) {
            i6.g gVar2 = f9975n;
            i6.c cVar2 = i6.c.f77866k;
            if (gVar2.f(cVar2)) {
                gVar2.i(cVar2, "Unexpected interruption while trying to initialize DataSource Thread resources [ poolsInit() ].", e11);
            }
        }
    }

    private int x(String str) {
        try {
            return y("initialPoolSize", str);
        } catch (Exception e11) {
            i6.g gVar = f9975n;
            i6.c cVar = i6.c.f77861f;
            if (gVar.f(cVar)) {
                gVar.i(cVar, "Could not fetch int property", e11);
            }
            return d.t();
        }
    }

    private int y(String str, String str2) throws Exception {
        Object objN = N(str, str2);
        if (objN instanceof Integer) {
            return ((Integer) objN).intValue();
        }
        if (objN instanceof String) {
            return Integer.parseInt((String) objN);
        }
        throw new Exception("Unexpected object found for putative int property '" + str + "': " + objN);
    }

    public int H(String str) {
        try {
            return y("minPoolSize", str);
        } catch (Exception e11) {
            i6.g gVar = f9975n;
            i6.c cVar = i6.c.f77861f;
            if (gVar.f(cVar)) {
                gVar.i(cVar, "Could not fetch int property", e11);
            }
            return d.D();
        }
    }

    public synchronized int I() throws SQLException {
        int iQ;
        Iterator it = this.f9982e.values().iterator();
        iQ = 0;
        while (it.hasNext()) {
            iQ += ((h) it.next()).q();
        }
        return iQ;
    }

    public synchronized int J() throws SQLException {
        int iR;
        Iterator it = this.f9982e.values().iterator();
        iR = 0;
        while (it.hasNext()) {
            iR += ((h) it.next()).r();
        }
        return iR;
    }

    public synchronized int K() throws SQLException {
        int iV;
        Iterator it = this.f9982e.values().iterator();
        iV = 0;
        while (it.hasNext()) {
            iV += ((h) it.next()).v();
        }
        return iV;
    }

    public synchronized int L() {
        return this.f9982e.size();
    }

    public synchronized int M() throws SQLException {
        int iX;
        Iterator it = this.f9982e.values().iterator();
        iX = 0;
        while (it.hasNext()) {
            iX += ((h) it.next()).x();
        }
        return iX;
    }

    public h O() throws SQLException {
        return P(this.f9987j);
    }

    public synchronized h P(DbAuth dbAuth) throws SQLException {
        h hVarF;
        hVarF = (h) this.f9982e.get(dbAuth);
        if (hVarF == null) {
            hVarF = f(dbAuth);
            this.f9982e.put(dbAuth, hVarF);
            i6.g gVar = f9975n;
            i6.c cVar = i6.c.f77861f;
            if (gVar.f(cVar)) {
                gVar.h(cVar, "Created new pool for auth, username (masked): '" + dbAuth.getMaskedUserString() + "'.");
            }
        }
        return hVarF;
    }

    public h Q(String str, String str2) throws SQLException {
        return P(new DbAuth(str, str2));
    }

    public synchronized h R(String str, String str2, boolean z11) throws SQLException {
        if (z11) {
            return Q(str, str2);
        }
        h hVar = (h) this.f9982e.get(new DbAuth(str, str2));
        if (hVar != null) {
            return hVar;
        }
        throw new SQLException("No pool has been initialized for databse user '" + str + "' with the specified password.");
    }

    public String S(String str) {
        return i0("preferredTestQuery", str);
    }

    public synchronized int V() throws SQLException {
        int iZ;
        Iterator it = this.f9982e.values().iterator();
        iZ = 0;
        while (it.hasNext()) {
            iZ += ((h) it.next()).z();
        }
        return iZ;
    }

    public synchronized int W() throws SQLException {
        int iA;
        Iterator it = this.f9982e.values().iterator();
        iA = 0;
        while (it.hasNext()) {
            iA += ((h) it.next()).A();
        }
        return iA;
    }

    public synchronized int Y() throws SQLException {
        int iB;
        Iterator it = this.f9982e.values().iterator();
        iB = 0;
        while (it.hasNext()) {
            iB += ((h) it.next()).B();
        }
        return iB;
    }

    public int Z() {
        z5.e eVar = this.f9979b;
        if (eVar != null) {
            return eVar.i();
        }
        return -1;
    }

    public synchronized int a0() throws SQLException {
        if (this.f9979b == null) {
            return -1;
        }
        Iterator it = this.f9982e.values().iterator();
        int iC = 0;
        while (it.hasNext()) {
            iC += ((h) it.next()).C();
        }
        return iC;
    }

    public synchronized int b0() throws SQLException {
        if (this.f9979b == null) {
            return -1;
        }
        Iterator it = this.f9982e.values().iterator();
        int iD = 0;
        while (it.hasNext()) {
            iD += ((h) it.next()).D();
        }
        return iD;
    }

    public synchronized int c0() throws SQLException {
        if (this.f9979b == null) {
            return -1;
        }
        Iterator it = this.f9982e.values().iterator();
        int iE = 0;
        while (it.hasNext()) {
            iE += ((h) it.next()).E();
        }
        return iE;
    }

    public void d() {
        e(true);
    }

    public int d0() {
        z5.e eVar = this.f9979b;
        if (eVar != null) {
            return eVar.j();
        }
        return -1;
    }

    public synchronized void e(boolean z11) {
        if (this.f9982e != null) {
            v0(z11);
        }
    }

    public int e0() {
        z5.e eVar = this.f9979b;
        if (eVar != null) {
            return eVar.n();
        }
        return -1;
    }

    public int f0() {
        z5.e eVar = this.f9979b;
        if (eVar != null) {
            return eVar.r();
        }
        return -1;
    }

    protected synchronized void finalize() {
        d();
    }

    public String g0() {
        z5.e eVar = this.f9979b;
        if (eVar != null) {
            return eVar.o();
        }
        return null;
    }

    public String h0() {
        z5.e eVar = this.f9979b;
        if (eVar != null) {
            return eVar.q();
        }
        return null;
    }

    public String l(String str) {
        return i0("automaticTestTable", str);
    }

    public int l0() {
        return this.f9978a.i();
    }

    public int m0() {
        return this.f9978a.j();
    }

    public int n0() {
        return this.f9978a.n();
    }

    public int o0() {
        return this.f9978a.r();
    }

    public String p0() {
        return this.f9978a.o();
    }

    public String q0() {
        return this.f9978a.q();
    }

    public synchronized void x0() throws SQLException {
        Iterator it = this.f9982e.values().iterator();
        while (it.hasNext()) {
            ((h) it.next()).G();
        }
    }

    public synchronized Set z() {
        return Collections.unmodifiableSet(this.f9982e.keySet());
    }
}
