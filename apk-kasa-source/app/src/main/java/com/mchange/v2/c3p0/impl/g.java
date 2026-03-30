package com.mchange.v2.c3p0.impl;

import com.mchange.v2.c3p0.ConnectionTester;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.sql.ConnectionEventListener;
import javax.sql.StatementEventListener;

/* JADX INFO: compiled from: C3P0PooledConnection.java */
/* JADX INFO: loaded from: classes3.dex */
public final class g extends com.mchange.v2.c3p0.impl.a {
    static final Set A;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    static final i6.g f9887u = i6.d.e(g.class);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    static final Class[] f9888v = {InvocationHandler.class};

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    static final Constructor f9889w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    static final Method f9890x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    static final Method f9891y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    static final Object[] f9892z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ConnectionTester f9893b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f9894c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final boolean f9895d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final boolean f9896e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final boolean f9897f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final int f9898g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final String f9899h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final int f9900i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    volatile Connection f9903l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    e f9905n;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    volatile d6.c f9908q;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final com.mchange.v2.c3p0.util.a f9901j = new com.mchange.v2.c3p0.util.a(this);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final com.mchange.v2.c3p0.util.b f9902k = new com.mchange.v2.c3p0.util.b(this);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    volatile Exception f9904m = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    int f9906o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final Set f9907p = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    volatile boolean f9909r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    volatile boolean f9910s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    volatile boolean f9911t = false;

    /* JADX INFO: compiled from: C3P0PooledConnection.java */
    class a extends o6.a implements Statement {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        d f9912b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Statement f9913c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ C0179g f9914d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Set f9915e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f9916f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Connection f9917g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(CallableStatement callableStatement, Statement statement, C0179g c0179g, Set set, boolean z11, Connection connection) {
            super(callableStatement);
            this.f9913c = statement;
            this.f9914d = c0179g;
            this.f9915e = set;
            this.f9916f = z11;
            this.f9917g = connection;
            this.f9912b = g.this.new d(this, callableStatement, z11, set, c0179g, statement);
        }

        @Override // java.sql.Statement, java.lang.AutoCloseable
        public void close() throws SQLException {
            this.f9912b.b();
        }

        @Override // o6.a, java.sql.Statement
        public ResultSet executeQuery(String str) throws SQLException {
            return this.f9912b.c(super.executeQuery(str));
        }

        @Override // java.sql.Statement
        public Connection getConnection() {
            return this.f9917g;
        }

        @Override // o6.a, java.sql.Statement
        public ResultSet getGeneratedKeys() throws SQLException {
            return this.f9912b.c(super.getGeneratedKeys());
        }

        @Override // o6.a, java.sql.Statement
        public ResultSet getResultSet() throws SQLException {
            return this.f9912b.c(super.getResultSet());
        }

        @Override // o6.a, java.sql.PreparedStatement
        public ResultSet executeQuery() throws SQLException {
            return this.f9912b.c(super.executeQuery());
        }
    }

    /* JADX INFO: compiled from: C3P0PooledConnection.java */
    class b extends o6.d implements Statement {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        d f9919b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Statement f9920c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ C0179g f9921d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Set f9922e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f9923f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Connection f9924g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(PreparedStatement preparedStatement, Statement statement, C0179g c0179g, Set set, boolean z11, Connection connection) {
            super(preparedStatement);
            this.f9920c = statement;
            this.f9921d = c0179g;
            this.f9922e = set;
            this.f9923f = z11;
            this.f9924g = connection;
            this.f9919b = g.this.new d(this, preparedStatement, z11, set, c0179g, statement);
        }

        @Override // java.sql.Statement, java.lang.AutoCloseable
        public void close() throws SQLException {
            this.f9919b.b();
        }

        @Override // o6.d, java.sql.Statement
        public ResultSet executeQuery(String str) throws SQLException {
            return this.f9919b.c(super.executeQuery(str));
        }

        @Override // java.sql.Statement
        public Connection getConnection() {
            return this.f9924g;
        }

        @Override // o6.d, java.sql.Statement
        public ResultSet getGeneratedKeys() throws SQLException {
            return this.f9919b.c(super.getGeneratedKeys());
        }

        @Override // o6.d, java.sql.Statement
        public ResultSet getResultSet() throws SQLException {
            return this.f9919b.c(super.getResultSet());
        }

        @Override // o6.d, java.sql.PreparedStatement
        public ResultSet executeQuery() throws SQLException {
            return this.f9919b.c(super.executeQuery());
        }
    }

    /* JADX INFO: compiled from: C3P0PooledConnection.java */
    class c extends o6.f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        d f9926b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Statement f9927c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ C0179g f9928d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Set f9929e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f9930f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Connection f9931g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Statement statement, Statement statement2, C0179g c0179g, Set set, boolean z11, Connection connection) {
            super(statement);
            this.f9927c = statement2;
            this.f9928d = c0179g;
            this.f9929e = set;
            this.f9930f = z11;
            this.f9931g = connection;
            this.f9926b = g.this.new d(this, statement, z11, set, c0179g, statement2);
        }

        @Override // java.sql.Statement, java.lang.AutoCloseable
        public void close() throws SQLException {
            this.f9926b.b();
        }

        @Override // o6.f, java.sql.Statement
        public ResultSet executeQuery(String str) throws SQLException {
            return this.f9926b.c(super.executeQuery(str));
        }

        @Override // java.sql.Statement
        public Connection getConnection() {
            return this.f9931g;
        }

        @Override // o6.f, java.sql.Statement
        public ResultSet getGeneratedKeys() throws SQLException {
            return this.f9926b.c(super.getGeneratedKeys());
        }

        @Override // o6.f, java.sql.Statement
        public ResultSet getResultSet() throws SQLException {
            return this.f9926b.c(super.getResultSet());
        }
    }

    /* JADX INFO: compiled from: C3P0PooledConnection.java */
    class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Statement f9933a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Statement f9934b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f9935c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Set f9936d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ C0179g f9937e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Statement f9938f;

        public d(Statement statement, Statement statement2, boolean z11, Set set, C0179g c0179g, Statement statement3) {
            this.f9935c = z11;
            this.f9936d = set;
            this.f9937e = c0179g;
            this.f9938f = statement3;
            this.f9933a = statement;
            this.f9934b = statement2;
            if (z11) {
                return;
            }
            g.this.f9907p.add(statement);
        }

        private boolean a() {
            return g.this.k(this.f9936d);
        }

        public void b() throws SQLException {
            boolean zA = a();
            if (this.f9935c) {
                g.this.f9908q.g(this.f9938f);
            } else {
                this.f9938f.close();
                g.this.f9907p.remove(this.f9933a);
            }
            if (!zA) {
                throw new SQLException("Failed to close an orphaned ResultSet properly.");
            }
        }

        public ResultSet c(ResultSet resultSet) {
            if (this.f9937e.b() == null) {
                this.f9937e.c(resultSet);
                this.f9937e.d(this.f9933a);
                return this.f9937e;
            }
            C0179g c0179g = new C0179g(this.f9936d);
            c0179g.c(resultSet);
            c0179g.d(this.f9933a);
            return c0179g;
        }
    }

    /* JADX INFO: compiled from: C3P0PooledConnection.java */
    interface e extends com.mchange.v2.c3p0.a {
        void u(boolean z11) throws SQLException;
    }

    /* JADX INFO: compiled from: C3P0PooledConnection.java */
    final class f implements InvocationHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Connection f9940a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        DatabaseMetaData f9941b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f9942c = false;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Set f9943d = new HashSet();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Set f9944e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f9945f = true;

        f() {
            this.f9940a = g.this.f9903l;
        }

        private Object a(Method method, Object obj, Object[] objArr) throws Exception {
            Connection connection = this.f9940a;
            if (connection == null) {
                throw new SQLException("Connection previously closed. You cannot operate on a closed Connection.");
            }
            if (obj == com.mchange.v2.c3p0.a.J2) {
                obj = connection;
            }
            int length = objArr.length;
            for (int i11 = 0; i11 < length; i11++) {
                if (objArr[i11] == com.mchange.v2.c3p0.a.J2) {
                    objArr[i11] = this.f9940a;
                }
            }
            Object objInvoke = method.invoke(obj, objArr);
            if (objInvoke instanceof Statement) {
                return g.this.o(false, (Statement) objInvoke);
            }
            if (!(objInvoke instanceof ResultSet)) {
                return objInvoke;
            }
            if (this.f9944e == null) {
                this.f9944e = new HashSet();
            }
            return new v((ResultSet) objInvoke, this.f9944e);
        }

        private Exception b(Object obj, boolean z11, boolean z12) {
            String str;
            SQLException sQLException;
            if (this.f9940a == null) {
                return null;
            }
            synchronized (g.this) {
                g gVar = g.this;
                if (gVar.f9905n == obj) {
                    gVar.f9905n = null;
                } else {
                    g.f9887u.a("(c3p0 issue) doSilentClose( ... ) called on a proxyConnection other than the current exposed proxy for its PooledConnection. [exposedProxy: " + g.this.f9905n + ", proxyConnection: " + obj);
                }
            }
            if (z11) {
                e = null;
            } else {
                try {
                    g.this.t(z12);
                    e = null;
                } catch (Exception e11) {
                    e = e11;
                }
            }
            SQLException sQLExceptionG = g.this.g();
            Set set = this.f9944e;
            if (set != null) {
                this.f9943d.addAll(set);
                str = "DataBaseMetaData or raw Connection operation";
            } else {
                str = "DataBaseMetaData";
            }
            if (g.this.k(this.f9943d)) {
                sQLException = null;
            } else {
                sQLException = new SQLException("Failed to close some " + str + " Result Sets.");
            }
            if (g.this.f9908q != null) {
                try {
                    g.this.f9908q.f(g.this.f9903l);
                    e = null;
                } catch (Exception e12) {
                    e = e12;
                }
            } else {
                e = null;
            }
            if (e != null) {
                c(e, obj, true);
            } else if (sQLExceptionG != null) {
                c(sQLExceptionG, obj, true);
                e = sQLExceptionG;
            } else if (sQLException != null) {
                c(sQLException, obj, true);
                e = sQLException;
            } else if (e != null) {
                c(e, obj, true);
                e = e;
            } else {
                e = null;
            }
            this.f9940a = null;
            return e;
        }

        private SQLException c(Throwable th2, Object obj, boolean z11) {
            SQLException sQLExceptionD = n6.a.d(th2);
            g gVar = g.this;
            int iStatusOnException = gVar.f9893b.statusOnException(gVar.f9903l, sQLExceptionD);
            g.this.u(iStatusOnException);
            if (iStatusOnException != 0) {
                g.f9887u.i(i6.c.f77864i, g.this + " will no longer be pooled because it has been marked invalid by an Exception.", th2);
                g.this.f9904m = sQLExceptionD;
                if (!this.f9942c) {
                    g.this.f9901j.c(sQLExceptionD);
                    this.f9942c = true;
                }
            }
            return sQLExceptionD;
        }

        @Override // java.lang.reflect.InvocationHandler
        public synchronized Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            if (g.A.contains(method)) {
                return method.invoke(this, objArr);
            }
            try {
                String name = method.getName();
                if (this.f9940a == null) {
                    if (!name.equals("close") && !name.equals("silentClose")) {
                        if (!name.equals("isClosed")) {
                            throw new SQLException("You can't operate on a closed connection!!!");
                        }
                        return Boolean.TRUE;
                    }
                    return null;
                }
                boolean z11 = true;
                if (name.equals("rawConnectionOperation")) {
                    g.this.q();
                    this.f9945f = false;
                    return a((Method) objArr[0], objArr[1], (Object[]) objArr[2]);
                }
                if (name.equals("setTransactionIsolation")) {
                    g.this.q();
                    method.invoke(this.f9940a, objArr);
                    int iIntValue = ((Integer) objArr[0]).intValue();
                    g gVar = g.this;
                    if (iIntValue == gVar.f9898g) {
                        z11 = false;
                    }
                    gVar.f9909r = z11;
                    return null;
                }
                if (name.equals("setCatalog")) {
                    g.this.q();
                    method.invoke(this.f9940a, objArr);
                    String str = (String) objArr[0];
                    g gVar2 = g.this;
                    gVar2.f9910s = h6.b.a(str, gVar2.f9899h);
                    return null;
                }
                if (name.equals("setHoldability")) {
                    g.this.q();
                    method.invoke(this.f9940a, objArr);
                    int iIntValue2 = ((Integer) objArr[0]).intValue();
                    g gVar3 = g.this;
                    if (iIntValue2 == gVar3.f9900i) {
                        z11 = false;
                    }
                    gVar3.f9911t = z11;
                    return null;
                }
                if (name.equals("createStatement")) {
                    g.this.q();
                    this.f9945f = false;
                    return g.this.n((Statement) method.invoke(this.f9940a, objArr));
                }
                if (name.equals("prepareStatement")) {
                    g.this.q();
                    this.f9945f = false;
                    if (g.this.f9908q == null) {
                        return g.this.n((Statement) method.invoke(this.f9940a, objArr));
                    }
                    return g.this.o(true, (Statement) g.this.f9908q.i(g.this.f9903l, method, objArr));
                }
                if (name.equals("prepareCall")) {
                    g.this.q();
                    this.f9945f = false;
                    if (g.this.f9908q == null) {
                        return g.this.n((Statement) method.invoke(this.f9940a, objArr));
                    }
                    return g.this.o(true, (Statement) g.this.f9908q.i(g.this.f9903l, method, objArr));
                }
                if (name.equals("getMetaData")) {
                    g.this.q();
                    this.f9945f = false;
                    DatabaseMetaData metaData = this.f9940a.getMetaData();
                    if (this.f9941b == null) {
                        synchronized (g.this) {
                            this.f9941b = new y(metaData, this.f9943d, g.this.f9905n);
                        }
                    }
                    return this.f9941b;
                }
                if (name.equals("silentClose")) {
                    b(obj, ((Boolean) objArr[0]).booleanValue(), this.f9945f);
                    return null;
                }
                if (!name.equals("close")) {
                    g.this.q();
                    this.f9945f = false;
                    return method.invoke(this.f9940a, objArr);
                }
                Exception excB = b(obj, false, this.f9945f);
                if (!this.f9942c) {
                    g.this.f9901j.b();
                }
                if (excB == null) {
                    return null;
                }
                throw excB;
            } catch (InvocationTargetException e11) {
                SQLException sQLExceptionC = c(e11.getTargetException(), obj, false);
                sQLExceptionC.fillInStackTrace();
                throw sQLExceptionC;
            }
        }

        public String toString() {
            return "C3P0ProxyConnection [Invocation Handler: " + super.toString() + ']';
        }
    }

    /* JADX INFO: renamed from: com.mchange.v2.c3p0.impl.g$g, reason: collision with other inner class name */
    /* JADX INFO: compiled from: C3P0PooledConnection.java */
    private static class C0179g extends z {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Statement f9947c;

        C0179g(Set set) {
            super(set);
        }

        public void d(Statement statement) {
            this.f9947c = statement;
        }

        @Override // o6.e, java.sql.ResultSet
        public Statement getStatement() throws SQLException {
            Statement statement = this.f9947c;
            return statement == null ? super.getStatement() : statement;
        }
    }

    static {
        try {
            f9889w = m(e.class);
            Class[] clsArr = new Class[0];
            f9890x = ResultSet.class.getMethod("close", clsArr);
            f9891y = Statement.class.getMethod("close", clsArr);
            f9892z = new Object[0];
            A = Collections.unmodifiableSet(new HashSet(Arrays.asList(Object.class.getMethods())));
        } catch (Exception e11) {
            f9887u.i(i6.c.f77866k, "An Exception occurred in static initializer of" + g.class.getName(), e11);
            throw new InternalError("Something is very wrong, or this is a pre 1.3 JVM.We cannot set up dynamic proxies and/or methods!");
        }
    }

    public g(Connection connection, ConnectionTester connectionTester, boolean z11, boolean z12, com.mchange.v2.c3p0.c cVar, String str) throws SQLException {
        if (cVar != null) {
            try {
                cVar.c(connection, str);
            } catch (Exception e11) {
                throw n6.a.d(e11);
            }
        }
        this.f9903l = connection;
        this.f9893b = connectionTester;
        this.f9894c = z11;
        this.f9895d = z12;
        this.f9896e = com.mchange.v2.c3p0.impl.e.g(connection, "setTypeMap", new Class[]{Map.class});
        boolean zG = com.mchange.v2.c3p0.impl.e.g(connection, "setHoldability", new Class[]{Integer.TYPE});
        this.f9897f = zG;
        this.f9898g = connection.getTransactionIsolation();
        this.f9899h = connection.getCatalog();
        this.f9900i = zG ? connection.getHoldability() : 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public SQLException g() {
        if (j(this.f9907p, f9891y)) {
            return null;
        }
        return new SQLException("An exception occurred while trying to clean up orphaned resources.");
    }

    private synchronized void h(boolean z11) throws SQLException {
        StringBuffer stringBuffer;
        if (this.f9903l != null) {
            if (z11) {
                try {
                    stringBuffer = new StringBuffer();
                    stringBuffer.append("[ exceptions: ");
                } catch (Throwable th2) {
                    this.f9903l = null;
                    throw th2;
                }
            } else {
                stringBuffer = null;
            }
            Exception excG = g();
            if (excG != null) {
                if (z11) {
                    stringBuffer.append(excG.toString() + ' ');
                } else {
                    f9887u.i(i6.c.f77867l, "An exception occurred while cleaning up uncached active Statements.", excG);
                }
            }
            try {
                e eVar = this.f9905n;
                if (eVar != null) {
                    eVar.u(z11);
                }
            } catch (Exception e11) {
                if (z11) {
                    stringBuffer.append(e11.toString() + ' ');
                } else {
                    f9887u.i(i6.c.f77867l, "An exception occurred.", excG);
                }
                excG = e11;
            }
            try {
                i();
            } catch (Exception e12) {
                if (z11) {
                    stringBuffer.append(e12.toString() + ' ');
                } else {
                    f9887u.i(i6.c.f77867l, "An exception occurred.", excG);
                }
                excG = e12;
            }
            try {
                this.f9903l.close();
            } catch (Exception e13) {
                if (z11) {
                    stringBuffer.append(e13.toString() + ' ');
                } else {
                    f9887u.i(i6.c.f77867l, "An exception occurred.", excG);
                }
                e13.printStackTrace();
                excG = e13;
            }
            if (excG != null) {
                if (!z11) {
                    throw new SQLException("At least one error occurred while attempting to close() the PooledConnection: " + excG);
                }
                stringBuffer.append(" ]");
                f9887u.e(this + ": while closing a PooledConnection known to be invalid,   some exceptions occurred. This is probably not a problem: " + stringBuffer.toString());
            }
            f9887u.e("C3P0PooledConnection closed. [" + this + ']');
            this.f9903l = null;
        }
    }

    private static Constructor m(Class cls) throws NoSuchMethodException {
        return Proxy.getProxyClass(g.class.getClassLoader(), cls).getConstructor(f9888v);
    }

    private void p(int i11) {
        this.f9906o = i11;
        try {
            h(true);
        } catch (SQLException e11) {
            f9887u.i(i6.c.f77867l, "Broken Connection Close Error. ", e11);
        }
    }

    private Connection s() throws SQLException {
        try {
            q();
            e eVarL = l();
            this.f9905n = eVarL;
            return eVarL;
        } catch (SQLException e11) {
            throw e11;
        } catch (Exception e12) {
            f9887u.i(i6.c.f77867l, "Failed to acquire connection!", e12);
            throw new SQLException("Failed to acquire connection!");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t(boolean z11) throws SQLException {
        q();
        com.mchange.v2.c3p0.impl.e.f(this.f9903l, this.f9895d, this.f9894c, z11);
        if (this.f9909r) {
            this.f9903l.setTransactionIsolation(this.f9898g);
            this.f9909r = false;
        }
        if (this.f9910s) {
            this.f9903l.setCatalog(this.f9899h);
            this.f9910s = false;
        }
        if (this.f9911t) {
            this.f9903l.setHoldability(this.f9900i);
            this.f9911t = false;
        }
        try {
            this.f9903l.setReadOnly(false);
        } catch (Throwable th2) {
            i6.g gVar = f9887u;
            i6.c cVar = i6.c.f77861f;
            if (gVar.f(cVar)) {
                gVar.i(cVar, "A Throwable occurred while trying to reset the readOnly property of our Connection to false!", th2);
            }
        }
        try {
            if (this.f9896e) {
                this.f9903l.setTypeMap(Collections.EMPTY_MAP);
            }
        } catch (Throwable th3) {
            i6.g gVar2 = f9887u;
            i6.c cVar2 = i6.c.f77861f;
            if (gVar2.f(cVar2)) {
                gVar2.i(cVar2, "A Throwable occurred while trying to reset the typeMap property of our Connection to Collections.EMPTY_MAP!", th3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void u(int i11) {
        int i12 = this.f9906o;
        if (i12 != -8) {
            if (i12 != -1) {
                if (i12 != 0) {
                    throw new InternalError(this + " -- Illegal Connection Status: " + this.f9906o);
                }
                if (i11 != 0) {
                    p(i11);
                }
            } else if (i11 == -8) {
                p(i11);
            }
        }
    }

    @Override // com.mchange.v2.c3p0.impl.a
    synchronized void a(boolean z11) throws SQLException {
        if (z11) {
            try {
                com.mchange.v2.c3p0.impl.e.f(this.f9903l, this.f9895d, this.f9894c, false);
            } catch (Exception e11) {
                i6.g gVar = f9887u;
                i6.c cVar = i6.c.f77862g;
                if (gVar.f(cVar)) {
                    gVar.i(cVar, "Failed to reset the transaction state of  " + this.f9903l + "just prior to close(). Only relevant at all if this was a Connection being forced close()ed midtransaction.", e11);
                }
            }
            h(false);
        } else {
            h(false);
        }
    }

    @Override // javax.sql.PooledConnection
    public void addConnectionEventListener(ConnectionEventListener connectionEventListener) {
        this.f9901j.a(connectionEventListener);
    }

    @Override // javax.sql.PooledConnection
    public void addStatementEventListener(StatementEventListener statementEventListener) {
        i6.g gVar = f9887u;
        if (gVar.f(i6.c.f77864i)) {
            gVar.info("Per the JDBC4 spec, " + g.class.getName() + " accepts StatementListeners, but for now there is no circumstance under which they are notified!");
        }
        this.f9902k.a(statementEventListener);
    }

    @Override // com.mchange.v2.c3p0.impl.a
    Connection b() {
        return this.f9903l;
    }

    @Override // com.mchange.v2.c3p0.impl.a
    void c(d6.c cVar) {
        this.f9908q = cVar;
    }

    @Override // javax.sql.PooledConnection
    public void close() throws SQLException {
        h(false);
    }

    @Override // javax.sql.PooledConnection
    public synchronized Connection getConnection() throws SQLException {
        if (this.f9905n == null) {
            return s();
        }
        f9887u.a("c3p0 -- Uh oh... getConnection() was called on a PooledConnection when it had already provided a client with a Connection that has not yet been closed. This probably indicates a bug in the connection pool!!!");
        return this.f9905n;
    }

    public void i() throws SQLException {
        if (this.f9908q != null) {
            this.f9908q.k(this.f9903l);
        }
    }

    boolean j(Set set, Method method) {
        HashSet hashSet;
        synchronized (set) {
            hashSet = new HashSet(set);
        }
        Iterator it = hashSet.iterator();
        boolean z11 = true;
        while (it.hasNext()) {
            Object next = it.next();
            try {
                try {
                    method.invoke(next, f9892z);
                } catch (Exception e11) {
                    e = e11;
                    if (e instanceof InvocationTargetException) {
                        e = ((InvocationTargetException) e).getTargetException();
                    }
                    f9887u.i(i6.c.f77867l, "An exception occurred while cleaning up a resource.", e);
                    set.remove(next);
                    z11 = false;
                }
            } finally {
                set.remove(next);
            }
        }
        return z11;
    }

    boolean k(Set set) {
        boolean z11;
        synchronized (set) {
            Iterator it = set.iterator();
            z11 = true;
            while (it.hasNext()) {
                try {
                    try {
                        ((ResultSet) it.next()).close();
                    } finally {
                        it.remove();
                    }
                } catch (SQLException e11) {
                    f9887u.i(i6.c.f77867l, "An exception occurred while cleaning up a ResultSet.", e11);
                    it.remove();
                    z11 = false;
                }
            }
        }
        return z11;
    }

    e l() throws Exception {
        return (e) f9889w.newInstance(new f());
    }

    Statement n(Statement statement) throws Exception {
        return o(false, statement);
    }

    Statement o(boolean z11, Statement statement) throws Exception {
        Set setSynchronizedSet = Collections.synchronizedSet(new HashSet());
        e eVar = this.f9905n;
        if (eVar == null) {
            f9887u.a("PROBABLE C3P0 BUG -- " + this + ": created a proxy Statement when there is no active, exposed proxy Connection???");
        }
        C0179g c0179g = new C0179g(setSynchronizedSet);
        return statement instanceof CallableStatement ? new a((CallableStatement) statement, statement, c0179g, setSynchronizedSet, z11, eVar) : statement instanceof PreparedStatement ? new b((PreparedStatement) statement, statement, c0179g, setSynchronizedSet, z11, eVar) : new c(statement, statement, c0179g, setSynchronizedSet, z11, eVar);
    }

    void q() throws SQLException {
        String str;
        if (this.f9903l == null) {
            if (this.f9904m == null) {
                str = "Connection is closed or broken.";
            } else {
                str = "Connection is broken. Invalidating Exception: " + this.f9904m.toString();
            }
            throw new SQLException(str);
        }
    }

    public synchronized int r() {
        return this.f9906o;
    }

    @Override // javax.sql.PooledConnection
    public void removeConnectionEventListener(ConnectionEventListener connectionEventListener) {
        this.f9901j.d(connectionEventListener);
    }

    @Override // javax.sql.PooledConnection
    public void removeStatementEventListener(StatementEventListener statementEventListener) {
        this.f9902k.b(statementEventListener);
    }
}
