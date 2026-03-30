package com.mchange.v2.c3p0.impl;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLWarning;
import java.sql.Statement;
import java.util.HashSet;
import java.util.Iterator;
import javax.sql.ConnectionEvent;
import javax.sql.ConnectionEventListener;

/* JADX INFO: compiled from: NewProxyStatement.java */
/* JADX INFO: loaded from: classes3.dex */
public final class u implements Statement, x {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final i6.g f10074g = i6.d.f("com.mchange.v2.c3p0.impl.NewProxyStatement");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Statement f10075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    volatile o f10076b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ConnectionEventListener f10077c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f10078d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    q f10079e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    HashSet f10080f;

    u(Statement statement) {
        this.f10077c = new a();
        this.f10080f = new HashSet();
        b(statement);
    }

    private void b(Statement statement) {
        this.f10075a = statement;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        this.f10076b.removeConnectionEventListener(this.f10077c);
        this.f10076b = null;
    }

    private boolean i(Class cls) {
        return Statement.class == cls || cls.isAssignableFrom(this.f10075a.getClass());
    }

    private boolean j(Class cls) {
        return cls.isAssignableFrom(u.class);
    }

    @Override // com.mchange.v2.c3p0.impl.x
    public void a(ResultSet resultSet) {
        synchronized (this.f10080f) {
            this.f10080f.remove(resultSet);
        }
    }

    @Override // java.sql.Statement
    public final void addBatch(String str) throws SQLException {
        try {
            k();
            this.f10075a.addBatch(str);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10076b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Statement
    public final void cancel() throws SQLException {
        try {
            k();
            this.f10075a.cancel();
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10076b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Statement
    public final void clearBatch() throws SQLException {
        try {
            k();
            this.f10075a.clearBatch();
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10076b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Statement
    public final void clearWarnings() throws SQLException {
        try {
            k();
            this.f10075a.clearWarnings();
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10076b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Statement, java.lang.AutoCloseable
    public final void close() throws SQLException {
        try {
            k();
            if (g()) {
                return;
            }
            synchronized (this.f10080f) {
                Iterator it = this.f10080f.iterator();
                while (it.hasNext()) {
                    ResultSet resultSet = (ResultSet) it.next();
                    it.remove();
                    try {
                        resultSet.close();
                    } catch (SQLException e11) {
                        if (f10074g.f(i6.c.f77867l)) {
                            f10074g.i(i6.c.f77867l, "Exception on close of apparently orphaned ResultSet.", e11);
                        }
                    }
                    i6.g gVar = f10074g;
                    i6.c cVar = i6.c.f77861f;
                    if (gVar.f(cVar)) {
                        gVar.h(cVar, this + " closed orphaned ResultSet: " + resultSet);
                    }
                }
            }
            if (this.f10078d) {
                this.f10076b.h(this.f10075a);
            } else {
                this.f10076b.E(this.f10075a);
                try {
                    this.f10075a.close();
                } catch (Exception e12) {
                    i6.g gVar2 = f10074g;
                    i6.c cVar2 = i6.c.f77867l;
                    if (gVar2.f(cVar2)) {
                        gVar2.i(cVar2, "Exception on close of inner statement.", e12);
                    }
                    throw n6.a.d(e12);
                }
            }
            e();
            this.f10075a = null;
            this.f10079e = null;
        } catch (NullPointerException e13) {
            if (!g()) {
                throw e13;
            }
            i6.g gVar3 = f10074g;
            i6.c cVar3 = i6.c.f77861f;
            if (gVar3.f(cVar3)) {
                gVar3.h(cVar3, this + ": close() called more than once.");
            }
        } catch (Exception e14) {
            if (!g()) {
                throw this.f10076b.u(e14);
            }
            throw n6.a.d(e14);
        }
    }

    void d(o oVar) {
        this.f10076b = oVar;
        oVar.addConnectionEventListener(this.f10077c);
    }

    @Override // java.sql.Statement
    public final boolean execute(String str, int[] iArr) throws SQLException {
        try {
            k();
            return this.f10075a.execute(str, iArr);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10076b.u(e12);
        }
    }

    @Override // java.sql.Statement
    public final int[] executeBatch() throws SQLException {
        try {
            k();
            return this.f10075a.executeBatch();
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10076b.u(e12);
        }
    }

    @Override // java.sql.Statement
    public final ResultSet executeQuery(String str) throws SQLException {
        try {
            k();
            ResultSet resultSetExecuteQuery = this.f10075a.executeQuery(str);
            if (resultSetExecuteQuery == null) {
                return null;
            }
            this.f10076b.y(this.f10075a, resultSetExecuteQuery);
            t tVar = new t(resultSetExecuteQuery, this.f10076b, this.f10075a, this);
            synchronized (this.f10080f) {
                this.f10080f.add(tVar);
            }
            return tVar;
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10076b.u(e12);
        }
    }

    @Override // java.sql.Statement
    public final int executeUpdate(String str, String[] strArr) throws SQLException {
        try {
            k();
            return this.f10075a.executeUpdate(str, strArr);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10076b.u(e12);
        }
    }

    boolean g() {
        return this.f10076b == null;
    }

    @Override // java.sql.Statement
    public final Connection getConnection() throws SQLException {
        try {
            k();
            if (g()) {
                throw new SQLException("You cannot operate on a closed Statement!");
            }
            return this.f10079e;
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10076b.u(e12);
        }
    }

    @Override // java.sql.Statement
    public final int getFetchDirection() throws SQLException {
        try {
            k();
            return this.f10075a.getFetchDirection();
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10076b.u(e12);
        }
    }

    @Override // java.sql.Statement
    public final int getFetchSize() throws SQLException {
        try {
            k();
            return this.f10075a.getFetchSize();
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10076b.u(e12);
        }
    }

    @Override // java.sql.Statement
    public final ResultSet getGeneratedKeys() throws SQLException {
        try {
            k();
            ResultSet generatedKeys = this.f10075a.getGeneratedKeys();
            if (generatedKeys == null) {
                return null;
            }
            this.f10076b.y(this.f10075a, generatedKeys);
            t tVar = new t(generatedKeys, this.f10076b, this.f10075a, this);
            synchronized (this.f10080f) {
                this.f10080f.add(tVar);
            }
            return tVar;
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10076b.u(e12);
        }
    }

    @Override // java.sql.Statement
    public final int getMaxFieldSize() throws SQLException {
        try {
            k();
            return this.f10075a.getMaxFieldSize();
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10076b.u(e12);
        }
    }

    @Override // java.sql.Statement
    public final int getMaxRows() throws SQLException {
        try {
            k();
            return this.f10075a.getMaxRows();
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10076b.u(e12);
        }
    }

    @Override // java.sql.Statement
    public final boolean getMoreResults(int i11) throws SQLException {
        try {
            k();
            return this.f10075a.getMoreResults(i11);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10076b.u(e12);
        }
    }

    @Override // java.sql.Statement
    public final int getQueryTimeout() throws SQLException {
        try {
            k();
            return this.f10075a.getQueryTimeout();
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10076b.u(e12);
        }
    }

    @Override // java.sql.Statement
    public final ResultSet getResultSet() throws SQLException {
        try {
            k();
            ResultSet resultSet = this.f10075a.getResultSet();
            if (resultSet == null) {
                return null;
            }
            this.f10076b.y(this.f10075a, resultSet);
            t tVar = new t(resultSet, this.f10076b, this.f10075a, this);
            synchronized (this.f10080f) {
                this.f10080f.add(tVar);
            }
            return tVar;
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10076b.u(e12);
        }
    }

    @Override // java.sql.Statement
    public final int getResultSetConcurrency() throws SQLException {
        try {
            k();
            return this.f10075a.getResultSetConcurrency();
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10076b.u(e12);
        }
    }

    @Override // java.sql.Statement
    public final int getResultSetHoldability() throws SQLException {
        try {
            k();
            return this.f10075a.getResultSetHoldability();
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10076b.u(e12);
        }
    }

    @Override // java.sql.Statement
    public final int getResultSetType() throws SQLException {
        try {
            k();
            return this.f10075a.getResultSetType();
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10076b.u(e12);
        }
    }

    @Override // java.sql.Statement
    public final int getUpdateCount() throws SQLException {
        try {
            k();
            return this.f10075a.getUpdateCount();
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10076b.u(e12);
        }
    }

    @Override // java.sql.Statement
    public final SQLWarning getWarnings() throws SQLException {
        try {
            k();
            return this.f10075a.getWarnings();
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10076b.u(e12);
        }
    }

    @Override // java.sql.Statement
    public final boolean isClosed() throws SQLException {
        try {
            k();
            return g();
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10076b.u(e12);
        }
    }

    @Override // java.sql.Statement
    public final boolean isPoolable() throws SQLException {
        try {
            k();
            return this.f10075a.isPoolable();
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10076b.u(e12);
        }
    }

    @Override // java.sql.Wrapper
    public final boolean isWrapperFor(Class cls) throws SQLException {
        return i(cls) || j(cls);
    }

    void k() {
        q qVar = this.f10079e;
        if (qVar != null) {
            qVar.j();
        }
    }

    @Override // java.sql.Statement
    public final void setCursorName(String str) throws SQLException {
        try {
            k();
            this.f10075a.setCursorName(str);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10076b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Statement
    public final void setEscapeProcessing(boolean z11) throws SQLException {
        try {
            k();
            this.f10075a.setEscapeProcessing(z11);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10076b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Statement
    public final void setFetchDirection(int i11) throws SQLException {
        try {
            k();
            this.f10075a.setFetchDirection(i11);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10076b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Statement
    public final void setFetchSize(int i11) throws SQLException {
        try {
            k();
            this.f10075a.setFetchSize(i11);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10076b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Statement
    public final void setMaxFieldSize(int i11) throws SQLException {
        try {
            k();
            this.f10075a.setMaxFieldSize(i11);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10076b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Statement
    public final void setMaxRows(int i11) throws SQLException {
        try {
            k();
            this.f10075a.setMaxRows(i11);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10076b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Statement
    public final void setPoolable(boolean z11) throws SQLException {
        try {
            k();
            this.f10075a.setPoolable(z11);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10076b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Statement
    public final void setQueryTimeout(int i11) throws SQLException {
        try {
            k();
            this.f10075a.setQueryTimeout(i11);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10076b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    public String toString() {
        return super.toString() + " [wrapping: " + this.f10075a + "]";
    }

    @Override // java.sql.Wrapper
    public final Object unwrap(Class cls) throws SQLException {
        if (i(cls)) {
            return this.f10075a.unwrap(cls);
        }
        if (j(cls)) {
            return this;
        }
        throw new SQLException(this + " is not a wrapper for or implementation of " + cls.getName());
    }

    u(Statement statement, o oVar) {
        this(statement);
        d(oVar);
    }

    u(Statement statement, o oVar, boolean z11, q qVar) {
        this(statement, oVar);
        this.f10078d = z11;
        this.f10079e = qVar;
    }

    @Override // java.sql.Statement
    public final boolean execute(String str) throws SQLException {
        try {
            k();
            return this.f10075a.execute(str);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10076b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Statement
    public final int executeUpdate(String str, int[] iArr) throws SQLException {
        try {
            k();
            return this.f10075a.executeUpdate(str, iArr);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10076b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Statement
    public final boolean getMoreResults() throws SQLException {
        try {
            k();
            return this.f10075a.getMoreResults();
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10076b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Statement
    public final boolean execute(String str, String[] strArr) throws SQLException {
        try {
            k();
            return this.f10075a.execute(str, strArr);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10076b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Statement
    public final int executeUpdate(String str, int i11) throws SQLException {
        try {
            k();
            return this.f10075a.executeUpdate(str, i11);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10076b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    /* JADX INFO: compiled from: NewProxyStatement.java */
    class a implements ConnectionEventListener {
        a() {
        }

        @Override // javax.sql.ConnectionEventListener
        public void connectionClosed(ConnectionEvent connectionEvent) {
            u.this.e();
        }

        @Override // javax.sql.ConnectionEventListener
        public void connectionErrorOccurred(ConnectionEvent connectionEvent) {
        }
    }

    @Override // java.sql.Statement
    public final boolean execute(String str, int i11) throws SQLException {
        try {
            k();
            return this.f10075a.execute(str, i11);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10076b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Statement
    public final int executeUpdate(String str) throws SQLException {
        try {
            k();
            return this.f10075a.executeUpdate(str);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10076b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }
}
