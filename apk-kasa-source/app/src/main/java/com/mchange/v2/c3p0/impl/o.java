package com.mchange.v2.c3p0.impl;

import com.mchange.v2.c3p0.ConnectionTester;
import com.mchange.v2.c3p0.FullQueryConnectionTester;
import java.lang.reflect.Method;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.sql.ConnectionEventListener;
import javax.sql.StatementEventListener;

/* JADX INFO: compiled from: NewPooledConnection.java */
/* JADX INFO: loaded from: classes3.dex */
public final class o extends a {
    private static final i6.g E = i6.d.e(o.class);
    private static final SQLException F = new SQLException("This pooled Connection was explicitly close()ed by a client, not invalidated due to an error.");
    static Set G = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Connection f10012b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final ConnectionTester f10013c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final boolean f10014d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final boolean f10015e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final String f10016f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final boolean f10017g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final boolean f10018h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final boolean f10019i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final int f10020j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final String f10021k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final int f10022l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final boolean f10023m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final Map f10024n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final com.mchange.v2.c3p0.util.a f10025o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final com.mchange.v2.c3p0.util.b f10026p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    d6.c f10027q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    Throwable f10028r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    int f10029s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    Set f10030t = new HashSet();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    Map f10031u = new HashMap();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    Set f10032v = new HashSet();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    Set f10033w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    boolean f10034x = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    volatile q f10035y = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    volatile boolean f10036z = false;
    volatile boolean A = false;
    volatile boolean B = false;
    volatile boolean C = false;
    volatile boolean D = false;

    public o(Connection connection, ConnectionTester connectionTester, boolean z11, boolean z12, String str, com.mchange.v2.c3p0.c cVar, String str2) throws SQLException {
        if (cVar != null) {
            try {
                cVar.c(connection, str2);
            } catch (Exception e11) {
                throw n6.a.d(e11);
            }
        }
        this.f10012b = connection;
        this.f10013c = connectionTester;
        this.f10014d = z11;
        this.f10015e = z12;
        this.f10016f = str;
        boolean zG = e.g(connection, "setHoldability", new Class[]{Integer.TYPE});
        this.f10017g = zG;
        boolean zG2 = e.g(connection, "setReadOnly", new Class[]{Boolean.TYPE});
        this.f10018h = zG2;
        boolean zG3 = e.g(connection, "setTypeMap", new Class[]{Map.class});
        this.f10019i = zG3;
        this.f10020j = connection.getTransactionIsolation();
        this.f10021k = connection.getCatalog();
        this.f10022l = zG ? d(connection) : 2;
        this.f10023m = zG2 ? e(connection) : false;
        this.f10024n = (zG3 && f(connection) == null) ? null : Collections.EMPTY_MAP;
        this.f10025o = new com.mchange.v2.c3p0.util.a(this);
        this.f10026p = new com.mchange.v2.c3p0.util.b(this);
    }

    private void K(boolean z11) throws SQLException {
        e.f(this.f10012b, this.f10015e, this.f10014d, z11);
        if (this.f10036z) {
            this.f10012b.setTransactionIsolation(this.f10020j);
            this.f10036z = false;
        }
        if (this.A) {
            this.f10012b.setCatalog(this.f10021k);
            this.A = false;
        }
        if (this.B) {
            this.f10012b.setHoldability(this.f10022l);
            this.B = false;
        }
        if (this.C) {
            this.f10012b.setReadOnly(this.f10023m);
            this.C = false;
        }
        if (this.D) {
            this.f10012b.setTypeMap(this.f10024n);
            this.D = false;
        }
    }

    private Set L(Statement statement, boolean z11) {
        Set set = (Set) this.f10031u.get(statement);
        if (set != null || !z11) {
            return set;
        }
        HashSet hashSet = new HashSet();
        this.f10031u.put(statement, hashSet);
        return hashSet;
    }

    private void M(int i11) {
        int i12 = this.f10029s;
        if (i12 != -8) {
            if (i12 == -1) {
                if (i11 == -8) {
                    this.f10029s = i11;
                }
            } else if (i12 == 0) {
                if (i11 != 0) {
                    this.f10029s = i11;
                }
            } else {
                throw new InternalError(this + " -- Illegal Connection Status: " + this.f10029s);
            }
        }
    }

    private static int d(Connection connection) {
        try {
            return connection.getHoldability();
        } catch (Error e11) {
            synchronized (o.class) {
                if (G == null) {
                    G = new HashSet();
                }
                String strV = v(connection, e11);
                if (!G.contains(strV)) {
                    i6.g gVar = E;
                    i6.c cVar = i6.c.f77867l;
                    if (gVar.f(cVar)) {
                        gVar.i(cVar, connection + " threw an Error when we tried to check its default holdability. This is probably due to a bug in your JDBC driver that c3p0 can harmlessly work around (reported for some DB2 drivers). Please verify that the error stack trace is consistentwith the getHoldability() method not being properly implemented, and is not due to some deeper problem. This message will not be repeated for Connections of type " + connection.getClass().getName() + " that provoke errors of type " + e11.getClass().getName() + " when getHoldability() is called.", e11);
                    }
                    G.add(strV);
                }
                return 2;
            }
        } catch (Exception unused) {
            return 2;
        }
    }

    private static boolean e(Connection connection) {
        try {
            return connection.isReadOnly();
        } catch (Exception unused) {
            return false;
        }
    }

    private static Map f(Connection connection) {
        try {
            return connection.getTypeMap();
        } catch (Exception unused) {
            return null;
        }
    }

    private void g(List list) {
        try {
            d6.c cVar = this.f10027q;
            if (cVar != null) {
                cVar.f(this.f10012b);
            }
        } catch (SQLException e11) {
            list.add(e11);
        }
    }

    private void j(List list) {
        Iterator it = this.f10031u.keySet().iterator();
        while (it.hasNext()) {
            for (ResultSet resultSet : (Set) this.f10031u.get(it.next())) {
                try {
                    resultSet.close();
                } catch (SQLException e11) {
                    list.add(e11);
                    if (E.f(i6.c.f77862g)) {
                        E.i(i6.c.f77862g, "An Exception occurred while trying to cleanup the following ResultSet: " + resultSet, e11);
                    }
                }
            }
        }
        this.f10031u.clear();
    }

    private void k(List list) {
        j(list);
        n(this.f10032v, list);
        Set set = this.f10033w;
        if (set != null) {
            n(set, list);
        }
    }

    private void l(Statement statement) {
        Set setL = L(statement, false);
        if (setL != null) {
            Iterator it = setL.iterator();
            while (it.hasNext()) {
                try {
                    ((ResultSet) it.next()).close();
                } catch (Exception e11) {
                    i6.g gVar = E;
                    i6.c cVar = i6.c.f77864i;
                    if (gVar.f(cVar)) {
                        gVar.i(cVar, "ResultSet close() failed.", e11);
                    }
                }
            }
        }
        this.f10031u.remove(statement);
    }

    private void m(List list) {
        Iterator it = this.f10030t.iterator();
        while (it.hasNext()) {
            Statement statement = (Statement) it.next();
            try {
                statement.close();
            } catch (SQLException e11) {
                list.add(e11);
                if (E.f(i6.c.f77862g)) {
                    E.i(i6.c.f77862g, "An Exception occurred while trying to cleanup the following uncached Statement: " + statement, e11);
                }
            }
            it.remove();
        }
    }

    private void n(Set set, List list) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            try {
                ((ResultSet) it.next()).close();
            } catch (SQLException e11) {
                list.add(e11);
            }
            it.remove();
        }
    }

    private void o(Throwable th2) throws SQLException {
        p(th2, false);
    }

    private void p(Throwable th2, boolean z11) throws SQLException {
        if (this.f10028r == null) {
            LinkedList linkedList = new LinkedList();
            k(linkedList);
            m(linkedList);
            try {
                q();
            } catch (SQLException e11) {
                linkedList.add(e11);
            }
            if (z11) {
                try {
                    e.f(this.f10012b, this.f10015e, this.f10014d, false);
                } catch (Exception e12) {
                    i6.g gVar = E;
                    i6.c cVar = i6.c.f77862g;
                    if (gVar.f(cVar)) {
                        gVar.i(cVar, "Failed to reset the transaction state of  " + this.f10012b + "just prior to close(). Only relevant at all if this was a Connection being forced close()ed midtransaction.", e12);
                    }
                }
            }
            try {
                this.f10012b.close();
            } catch (SQLException e13) {
                i6.g gVar2 = E;
                i6.c cVar2 = i6.c.f77862g;
                if (gVar2.f(cVar2)) {
                    gVar2.i(cVar2, "Failed to close physical Connection: " + this.f10012b, e13);
                }
                linkedList.add(e13);
            }
            if (this.f10029s == 0) {
                this.f10029s = -1;
            }
            if (th2 != null) {
                this.f10028r = th2;
                x(th2, linkedList);
                return;
            }
            this.f10028r = F;
            i6.g gVar3 = E;
            i6.c cVar3 = i6.c.f77863h;
            if (gVar3.f(cVar3)) {
                gVar3.i(cVar3, this + " closed by a client.", new Exception("DEBUG -- CLOSE BY CLIENT STACK TRACE"));
            }
            x(null, linkedList);
            if (linkedList.size() <= 0) {
                return;
            }
            throw new SQLException("Some resources failed to close properly while closing " + this);
        }
    }

    private void q() throws SQLException {
        d6.c cVar = this.f10027q;
        if (cVar != null) {
            cVar.k(this.f10012b);
        }
    }

    private void r() {
        this.f10025o.b();
    }

    private void s(SQLException sQLException) {
        this.f10025o.c(sQLException);
    }

    private static String v(Connection connection, Error error) {
        return connection.getClass().getName() + '|' + error.getClass().getName();
    }

    private static void x(Throwable th2, Collection collection) {
        i6.g gVar = E;
        i6.c cVar = i6.c.f77864i;
        if (gVar.f(cVar)) {
            if (th2 != null) {
                gVar.i(cVar, "[c3p0] A PooledConnection died due to the following error!", th2);
            }
            if (collection == null || collection.size() <= 0) {
                return;
            }
            if (th2 == null) {
                gVar.info("[c3p0] Exceptions occurred while trying to close a PooledConnection's resources normally.");
            } else {
                gVar.info("[c3p0] Exceptions occurred while trying to close a Broken PooledConnection.");
            }
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                E.i(i6.c.f77864i, "[c3p0] NewPooledConnection close Exception.", (Throwable) it.next());
            }
        }
    }

    void A(q qVar, boolean z11) {
        SQLException sQLExceptionD = null;
        try {
            synchronized (this) {
                try {
                } catch (SQLException e11) {
                    i6.g gVar = E;
                    i6.c cVar = i6.c.f77861f;
                    if (gVar.f(cVar)) {
                        gVar.i(cVar, "An exception occurred while reseting a closed Connection. Invalidating Connection.", e11);
                    }
                    M(-1);
                    sQLExceptionD = e11;
                }
                if (qVar != this.f10035y) {
                    throw new InternalError("C3P0 Error: An exposed proxy asked a PooledConnection that was not its parents to clean up its resources!");
                }
                this.f10035y = null;
                LinkedList<Throwable> linkedList = new LinkedList();
                k(linkedList);
                m(linkedList);
                g(linkedList);
                if (linkedList.size() > 0) {
                    i6.g gVar2 = E;
                    if (gVar2.f(i6.c.f77864i)) {
                        gVar2.info("[c3p0] The following Exceptions occurred while trying to clean up a Connection's stranded resources:");
                    }
                    for (Throwable th2 : linkedList) {
                        i6.g gVar3 = E;
                        i6.c cVar2 = i6.c.f77864i;
                        if (gVar3.f(cVar2)) {
                            gVar3.i(cVar2, "[c3p0 -- connection resource close Exception]", th2);
                        }
                    }
                }
                K(z11);
                if (linkedList.size() > 0) {
                    sQLExceptionD = n6.a.d((Throwable) linkedList.get(0));
                }
            }
        } finally {
            if (0 != 0) {
                s(null);
            }
            r();
        }
    }

    synchronized void B(ResultSet resultSet) {
        this.f10032v.remove(resultSet);
    }

    synchronized void C(ResultSet resultSet) {
        if (!this.f10033w.remove(resultSet)) {
            throw new InternalError("Marking a raw Connection ResultSet inactive that we did not know was opened!");
        }
    }

    synchronized void D(Statement statement, ResultSet resultSet) {
        Set setL = L(statement, false);
        if (setL == null) {
            i6.g gVar = E;
            if (gVar.f(i6.c.f77861f)) {
                gVar.e("ResultSet " + resultSet + " was apparently closed after the Statement that created it had already been closed.");
            }
        } else if (!setL.remove(resultSet)) {
            throw new InternalError("Marking a ResultSet inactive that we did not know was opened!");
        }
    }

    synchronized void E(Statement statement) {
        l(statement);
        this.f10030t.remove(statement);
    }

    void F(String str) {
        this.A = h6.b.a(str, this.f10021k);
    }

    void G(int i11) {
        this.B = i11 != this.f10022l;
    }

    void H(boolean z11) {
        this.C = z11 != this.f10023m;
    }

    void I(int i11) {
        this.f10036z = i11 != this.f10020j;
    }

    void J(Map map) {
        this.D = map != this.f10024n;
    }

    @Override // com.mchange.v2.c3p0.impl.a
    synchronized void a(boolean z11) throws SQLException {
        p(null, z11);
    }

    @Override // javax.sql.PooledConnection
    public void addConnectionEventListener(ConnectionEventListener connectionEventListener) {
        this.f10025o.a(connectionEventListener);
    }

    @Override // javax.sql.PooledConnection
    public void addStatementEventListener(StatementEventListener statementEventListener) {
        i6.g gVar = E;
        if (gVar.f(i6.c.f77864i)) {
            gVar.info("Per the JDBC4 spec, " + o.class.getName() + " accepts StatementListeners, but for now there is no circumstance under which they are notified!");
        }
        this.f10026p.a(statementEventListener);
    }

    @Override // com.mchange.v2.c3p0.impl.a
    Connection b() {
        return this.f10012b;
    }

    @Override // com.mchange.v2.c3p0.impl.a
    public synchronized void c(d6.c cVar) {
        this.f10027q = cVar;
    }

    @Override // javax.sql.PooledConnection
    public synchronized void close() throws SQLException {
        o(null);
    }

    @Override // javax.sql.PooledConnection
    public synchronized Connection getConnection() throws SQLException {
        try {
            if (this.f10035y == null) {
                this.f10035y = new q(this.f10012b, this);
            } else {
                i6.g gVar = E;
                i6.c cVar = i6.c.f77867l;
                if (gVar.f(cVar)) {
                    gVar.h(cVar, "c3p0 -- Uh oh... getConnection() was called on a PooledConnection when it had already provided a client with a Connection that has not yet been closed. This probably indicates a bug in the connection pool!!!");
                }
            }
        } catch (Exception e11) {
            throw u(e11);
        }
        return this.f10035y;
    }

    synchronized void h(Statement statement) throws SQLException {
        l(statement);
        this.f10027q.g(statement);
    }

    synchronized Object i(Method method, Object[] objArr) throws SQLException {
        return this.f10027q.i(this.f10012b, method, objArr);
    }

    @Override // javax.sql.PooledConnection
    public void removeConnectionEventListener(ConnectionEventListener connectionEventListener) {
        this.f10025o.d(connectionEventListener);
    }

    @Override // javax.sql.PooledConnection
    public void removeStatementEventListener(StatementEventListener statementEventListener) {
        this.f10026p.b(statementEventListener);
    }

    public synchronized int t() {
        return this.f10029s;
    }

    SQLException u(Throwable th2) {
        boolean z11 = false;
        SQLException sQLExceptionD = null;
        try {
            synchronized (this) {
                i6.g gVar = E;
                i6.c cVar = i6.c.f77862g;
                if (gVar.f(cVar)) {
                    gVar.i(cVar, this + " handling a throwable.", th2);
                }
                sQLExceptionD = n6.a.d(th2);
                ConnectionTester connectionTester = this.f10013c;
                int iStatusOnException = connectionTester instanceof FullQueryConnectionTester ? ((FullQueryConnectionTester) connectionTester).statusOnException(this.f10012b, sQLExceptionD, this.f10016f) : connectionTester.statusOnException(this.f10012b, sQLExceptionD);
                M(iStatusOnException);
                if (iStatusOnException != 0) {
                    i6.c cVar2 = i6.c.f77861f;
                    if (gVar.f(cVar2)) {
                        gVar.i(cVar2, this + " invalidated by Exception.", th2);
                    }
                    if (this.f10034x) {
                        i6.c cVar3 = i6.c.f77867l;
                        if (gVar.f(cVar3)) {
                            gVar.h(cVar3, "[c3p0] A PooledConnection that has already signalled a Connection error is still in use!");
                            gVar.i(cVar3, "[c3p0] Another error has occurred [ " + th2 + " ] which will not be reported to listeners!", th2);
                        }
                    } else {
                        z11 = true;
                    }
                }
            }
            return sQLExceptionD;
        } finally {
            if (z11) {
                s(sQLExceptionD);
                this.f10034x = true;
            }
        }
    }

    synchronized boolean w() {
        return this.f10027q != null;
    }

    synchronized void y(Statement statement, ResultSet resultSet) {
        L(statement, true).add(resultSet);
    }

    synchronized void z(Statement statement) {
        this.f10030t.add(statement);
    }
}
