package com.mchange.v2.c3p0.impl;

import com.mchange.v2.util.ResourceClosedException;
import java.sql.Array;
import java.sql.Blob;
import java.sql.CallableStatement;
import java.sql.Clob;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.NClob;
import java.sql.PreparedStatement;
import java.sql.SQLClientInfoException;
import java.sql.SQLException;
import java.sql.SQLWarning;
import java.sql.SQLXML;
import java.sql.Savepoint;
import java.sql.Statement;
import java.sql.Struct;
import java.util.Map;
import java.util.Properties;
import javax.sql.ConnectionEvent;
import javax.sql.ConnectionEventListener;

/* JADX INFO: compiled from: NewProxyConnection.java */
/* JADX INFO: loaded from: classes3.dex */
public final class q implements Connection, com.mchange.v2.c3p0.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final i6.g f10045f = i6.d.f("com.mchange.v2.c3p0.impl.NewProxyConnection");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Connection f10046a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f10047b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    DatabaseMetaData f10048c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    volatile o f10049d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ConnectionEventListener f10050e;

    q(Connection connection) {
        this.f10047b = true;
        this.f10048c = null;
        this.f10050e = new a();
        a(connection);
    }

    private void a(Connection connection) {
        this.f10046a = connection;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        this.f10049d.removeConnectionEventListener(this.f10050e);
        this.f10049d = null;
    }

    private boolean g(Class cls) {
        return Connection.class == cls || cls.isAssignableFrom(this.f10046a.getClass());
    }

    private boolean i(Class cls) {
        return cls.isAssignableFrom(q.class);
    }

    void c(o oVar) {
        this.f10049d = oVar;
        oVar.addConnectionEventListener(this.f10050e);
    }

    @Override // java.sql.Connection
    public synchronized void clearWarnings() throws SQLException {
        try {
            this.f10046a.clearWarnings();
        } catch (NullPointerException e11) {
            if (!e()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Connection!!!", e11);
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10049d.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Connection, java.lang.AutoCloseable
    public synchronized void close() throws SQLException {
        try {
            try {
                if (e()) {
                    i6.g gVar = f10045f;
                    i6.c cVar = i6.c.f77861f;
                    if (gVar.f(cVar)) {
                        gVar.h(cVar, this + ": close() called more than once.");
                    }
                } else {
                    o oVar = this.f10049d;
                    d();
                    oVar.A(this, this.f10047b);
                    this.f10046a = null;
                }
            } catch (NullPointerException e11) {
                if (!e()) {
                    throw e11;
                }
                i6.g gVar2 = f10045f;
                i6.c cVar2 = i6.c.f77861f;
                if (gVar2.f(cVar2)) {
                    gVar2.h(cVar2, this + ": close() called more than once.");
                }
            }
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10049d.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Connection
    public synchronized void commit() throws SQLException {
        try {
            this.f10046a.commit();
            this.f10047b = true;
        } catch (NullPointerException e11) {
            if (!e()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Connection!!!", e11);
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10049d.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Connection
    public synchronized Array createArrayOf(String str, Object[] objArr) throws SQLException {
        try {
            this.f10047b = false;
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed Connection!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10049d.u(e12);
        }
        return this.f10046a.createArrayOf(str, objArr);
    }

    @Override // java.sql.Connection
    public synchronized Blob createBlob() throws SQLException {
        try {
            this.f10047b = false;
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed Connection!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10049d.u(e12);
        }
        return this.f10046a.createBlob();
    }

    @Override // java.sql.Connection
    public synchronized Clob createClob() throws SQLException {
        try {
            this.f10047b = false;
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed Connection!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10049d.u(e12);
        }
        return this.f10046a.createClob();
    }

    @Override // java.sql.Connection
    public synchronized NClob createNClob() throws SQLException {
        try {
            this.f10047b = false;
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed Connection!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10049d.u(e12);
        }
        return this.f10046a.createNClob();
    }

    @Override // java.sql.Connection
    public synchronized SQLXML createSQLXML() throws SQLException {
        try {
            this.f10047b = false;
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed Connection!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10049d.u(e12);
        }
        return this.f10046a.createSQLXML();
    }

    @Override // java.sql.Connection
    public synchronized Statement createStatement(int i11, int i12, int i13) throws SQLException {
        Statement statementCreateStatement;
        try {
            this.f10047b = false;
            statementCreateStatement = this.f10046a.createStatement(i11, i12, i13);
            this.f10049d.z(statementCreateStatement);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed Connection!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10049d.u(e12);
        }
        return new u(statementCreateStatement, this.f10049d, false, this);
    }

    @Override // java.sql.Connection
    public synchronized Struct createStruct(String str, Object[] objArr) throws SQLException {
        try {
            this.f10047b = false;
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed Connection!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10049d.u(e12);
        }
        return this.f10046a.createStruct(str, objArr);
    }

    boolean e() {
        return this.f10049d == null;
    }

    @Override // java.sql.Connection
    public synchronized boolean getAutoCommit() throws SQLException {
        try {
            this.f10047b = false;
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed Connection!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10049d.u(e12);
        }
        return this.f10046a.getAutoCommit();
    }

    @Override // java.sql.Connection
    public synchronized String getCatalog() throws SQLException {
        try {
            this.f10047b = false;
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed Connection!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10049d.u(e12);
        }
        return this.f10046a.getCatalog();
    }

    @Override // java.sql.Connection
    public synchronized Properties getClientInfo() throws SQLException {
        try {
            this.f10047b = false;
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed Connection!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10049d.u(e12);
        }
        return this.f10046a.getClientInfo();
    }

    @Override // java.sql.Connection
    public synchronized int getHoldability() throws SQLException {
        try {
            this.f10047b = false;
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed Connection!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10049d.u(e12);
        }
        return this.f10046a.getHoldability();
    }

    @Override // java.sql.Connection
    public synchronized DatabaseMetaData getMetaData() throws SQLException {
        try {
            this.f10047b = false;
            if (this.f10048c == null) {
                this.f10048c = new r(this.f10046a.getMetaData(), this.f10049d, this);
            }
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed Connection!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10049d.u(e12);
        }
        return this.f10048c;
    }

    @Override // java.sql.Connection
    public synchronized int getTransactionIsolation() throws SQLException {
        try {
            this.f10047b = false;
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed Connection!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10049d.u(e12);
        }
        return this.f10046a.getTransactionIsolation();
    }

    @Override // java.sql.Connection
    public synchronized Map getTypeMap() throws SQLException {
        try {
            this.f10047b = false;
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed Connection!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10049d.u(e12);
        }
        return this.f10046a.getTypeMap();
    }

    @Override // java.sql.Connection
    public synchronized SQLWarning getWarnings() throws SQLException {
        try {
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed Connection!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10049d.u(e12);
        }
        return this.f10046a.getWarnings();
    }

    @Override // java.sql.Connection
    public synchronized boolean isClosed() throws SQLException {
        try {
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed Connection!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10049d.u(e12);
        }
        return e();
    }

    @Override // java.sql.Connection
    public synchronized boolean isReadOnly() throws SQLException {
        try {
            this.f10047b = false;
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed Connection!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10049d.u(e12);
        }
        return this.f10046a.isReadOnly();
    }

    @Override // java.sql.Connection
    public synchronized boolean isValid(int i11) throws SQLException {
        try {
            try {
                if (e()) {
                    return false;
                }
                return this.f10046a.isValid(i11);
            } catch (NullPointerException e11) {
                if (e()) {
                    throw n6.a.c("You can't operate on a closed Connection!!!", e11);
                }
                throw e11;
            }
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10049d.u(e12);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0010  */
    @Override // java.sql.Wrapper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized boolean isWrapperFor(java.lang.Class r2) throws java.sql.SQLException {
        /*
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r1.g(r2)     // Catch: java.lang.Throwable -> L13
            if (r0 != 0) goto L10
            boolean r2 = r1.i(r2)     // Catch: java.lang.Throwable -> L13
            if (r2 == 0) goto Le
            goto L10
        Le:
            r2 = 0
            goto L11
        L10:
            r2 = 1
        L11:
            monitor-exit(r1)
            return r2
        L13:
            r2 = move-exception
            monitor-exit(r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mchange.v2.c3p0.impl.q.isWrapperFor(java.lang.Class):boolean");
    }

    synchronized void j() {
        this.f10047b = false;
    }

    @Override // java.sql.Connection
    public synchronized String nativeSQL(String str) throws SQLException {
        try {
            this.f10047b = false;
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed Connection!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10049d.u(e12);
        }
        return this.f10046a.nativeSQL(str);
    }

    @Override // java.sql.Connection
    public synchronized CallableStatement prepareCall(String str) throws SQLException {
        try {
            this.f10047b = false;
            if (!this.f10049d.w()) {
                CallableStatement callableStatementPrepareCall = this.f10046a.prepareCall(str);
                this.f10049d.z(callableStatementPrepareCall);
                return new p(callableStatementPrepareCall, this.f10049d, false, this);
            }
            try {
                return new p((CallableStatement) this.f10049d.i(Connection.class.getMethod("prepareCall", String.class), new Object[]{str}), this.f10049d, true, this);
            } catch (ResourceClosedException e11) {
                i6.g gVar = f10045f;
                i6.c cVar = i6.c.f77861f;
                if (gVar.f(cVar)) {
                    gVar.i(cVar, "A Connection tried to prepare a CallableStatement via a Statement cache that is already closed. This can happen -- rarely -- if a DataSource is closed or reset() while Connections are checked-out and in use.", e11);
                }
                CallableStatement callableStatementPrepareCall2 = this.f10046a.prepareCall(str);
                this.f10049d.z(callableStatementPrepareCall2);
                return new p(callableStatementPrepareCall2, this.f10049d, false, this);
            }
        } catch (NullPointerException e12) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed Connection!!!", e12);
            }
            throw e12;
        } catch (Exception e13) {
            if (e()) {
                throw n6.a.d(e13);
            }
            throw this.f10049d.u(e13);
        }
    }

    @Override // java.sql.Connection
    public synchronized PreparedStatement prepareStatement(String str, int[] iArr) throws SQLException {
        try {
            this.f10047b = false;
            if (!this.f10049d.w()) {
                PreparedStatement preparedStatementPrepareStatement = this.f10046a.prepareStatement(str, iArr);
                this.f10049d.z(preparedStatementPrepareStatement);
                return new s(preparedStatementPrepareStatement, this.f10049d, false, this);
            }
            try {
                return new s((PreparedStatement) this.f10049d.i(Connection.class.getMethod("prepareStatement", String.class, int[].class), new Object[]{str, iArr}), this.f10049d, true, this);
            } catch (ResourceClosedException e11) {
                i6.g gVar = f10045f;
                i6.c cVar = i6.c.f77861f;
                if (gVar.f(cVar)) {
                    gVar.i(cVar, "A Connection tried to prepare a Statement via a Statement cache that is already closed. This can happen -- rarely -- if a DataSource is closed or reset() while Connections are checked-out and in use.", e11);
                }
                PreparedStatement preparedStatementPrepareStatement2 = this.f10046a.prepareStatement(str, iArr);
                this.f10049d.z(preparedStatementPrepareStatement2);
                return new s(preparedStatementPrepareStatement2, this.f10049d, false, this);
            }
        } catch (NullPointerException e12) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed Connection!!!", e12);
            }
            throw e12;
        } catch (Exception e13) {
            if (e()) {
                throw n6.a.d(e13);
            }
            throw this.f10049d.u(e13);
        }
    }

    @Override // java.sql.Connection
    public synchronized void releaseSavepoint(Savepoint savepoint) throws SQLException {
        try {
            this.f10047b = false;
            this.f10046a.releaseSavepoint(savepoint);
        } catch (NullPointerException e11) {
            if (!e()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Connection!!!", e11);
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10049d.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Connection
    public synchronized void rollback(Savepoint savepoint) throws SQLException {
        try {
            this.f10046a.rollback(savepoint);
            this.f10047b = true;
        } catch (NullPointerException e11) {
            if (!e()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Connection!!!", e11);
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10049d.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Connection
    public synchronized void setAutoCommit(boolean z11) throws SQLException {
        try {
            this.f10046a.setAutoCommit(z11);
            this.f10047b = true;
        } catch (NullPointerException e11) {
            if (!e()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Connection!!!", e11);
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10049d.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Connection
    public synchronized void setCatalog(String str) throws SQLException {
        try {
            this.f10046a.setCatalog(str);
            this.f10049d.F(str);
        } catch (NullPointerException e11) {
            if (!e()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Connection!!!", e11);
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10049d.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Connection
    public synchronized void setClientInfo(String str, String str2) throws SQLClientInfoException {
        try {
            try {
                this.f10047b = false;
                this.f10046a.setClientInfo(str, str2);
            } catch (NullPointerException e11) {
                if (!e()) {
                    throw e11;
                }
                throw n6.a.c("You can't operate on a closed Connection!!!", e11);
            } catch (Exception e12) {
                if (!e()) {
                    throw this.f10049d.u(e12);
                }
                throw n6.a.d(e12);
            }
        } catch (Exception e13) {
            throw n6.a.a(e13);
        }
    }

    @Override // java.sql.Connection
    public synchronized void setHoldability(int i11) throws SQLException {
        try {
            this.f10046a.setHoldability(i11);
            this.f10049d.G(i11);
        } catch (NullPointerException e11) {
            if (!e()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Connection!!!", e11);
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10049d.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Connection
    public synchronized void setReadOnly(boolean z11) throws SQLException {
        try {
            this.f10046a.setReadOnly(z11);
            this.f10049d.H(z11);
        } catch (NullPointerException e11) {
            if (!e()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Connection!!!", e11);
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10049d.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Connection
    public synchronized Savepoint setSavepoint(String str) throws SQLException {
        try {
            this.f10047b = false;
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed Connection!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10049d.u(e12);
        }
        return this.f10046a.setSavepoint(str);
    }

    @Override // java.sql.Connection
    public synchronized void setTransactionIsolation(int i11) throws SQLException {
        try {
            this.f10046a.setTransactionIsolation(i11);
            this.f10049d.I(i11);
        } catch (NullPointerException e11) {
            if (!e()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Connection!!!", e11);
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10049d.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Connection
    public synchronized void setTypeMap(Map map) throws SQLException {
        try {
            this.f10046a.setTypeMap(map);
            this.f10049d.J(map);
        } catch (NullPointerException e11) {
            if (!e()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Connection!!!", e11);
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10049d.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    public String toString() {
        return super.toString() + " [wrapping: " + this.f10046a + "]";
    }

    @Override // java.sql.Wrapper
    public synchronized Object unwrap(Class cls) throws SQLException {
        if (g(cls)) {
            return this.f10046a.unwrap(cls);
        }
        if (i(cls)) {
            return this;
        }
        throw new SQLException(this + " is not a wrapper for or implementation of " + cls.getName());
    }

    q(Connection connection, o oVar) {
        this(connection);
        c(oVar);
    }

    @Override // java.sql.Connection
    public synchronized String getClientInfo(String str) throws SQLException {
        try {
            this.f10047b = false;
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed Connection!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10049d.u(e12);
            }
            throw n6.a.d(e12);
        }
        return this.f10046a.getClientInfo(str);
    }

    @Override // java.sql.Connection
    public synchronized Savepoint setSavepoint() throws SQLException {
        try {
            this.f10047b = false;
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed Connection!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10049d.u(e12);
            }
            throw n6.a.d(e12);
        }
        return this.f10046a.setSavepoint();
    }

    @Override // java.sql.Connection
    public synchronized void rollback() throws SQLException {
        try {
            this.f10046a.rollback();
            this.f10047b = true;
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed Connection!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10049d.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Connection
    public synchronized Statement createStatement(int i11, int i12) throws SQLException {
        Statement statementCreateStatement;
        try {
            this.f10047b = false;
            statementCreateStatement = this.f10046a.createStatement(i11, i12);
            this.f10049d.z(statementCreateStatement);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed Connection!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10049d.u(e12);
            }
            throw n6.a.d(e12);
        }
        return new u(statementCreateStatement, this.f10049d, false, this);
    }

    @Override // java.sql.Connection
    public synchronized void setClientInfo(Properties properties) throws SQLClientInfoException {
        try {
            try {
                this.f10047b = false;
                this.f10046a.setClientInfo(properties);
            } catch (NullPointerException e11) {
                if (e()) {
                    throw n6.a.c("You can't operate on a closed Connection!!!", e11);
                }
                throw e11;
            } catch (Exception e12) {
                if (!e()) {
                    throw this.f10049d.u(e12);
                }
                throw n6.a.d(e12);
            }
        } catch (Exception e13) {
            throw n6.a.a(e13);
        }
    }

    /* JADX INFO: compiled from: NewProxyConnection.java */
    class a implements ConnectionEventListener {
        a() {
        }

        @Override // javax.sql.ConnectionEventListener
        public void connectionClosed(ConnectionEvent connectionEvent) {
            q.this.d();
        }

        @Override // javax.sql.ConnectionEventListener
        public void connectionErrorOccurred(ConnectionEvent connectionEvent) {
        }
    }

    @Override // java.sql.Connection
    public synchronized Statement createStatement() throws SQLException {
        Statement statementCreateStatement;
        try {
            this.f10047b = false;
            statementCreateStatement = this.f10046a.createStatement();
            this.f10049d.z(statementCreateStatement);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed Connection!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10049d.u(e12);
            }
            throw n6.a.d(e12);
        }
        return new u(statementCreateStatement, this.f10049d, false, this);
    }

    @Override // java.sql.Connection
    public synchronized CallableStatement prepareCall(String str, int i11, int i12, int i13) throws SQLException {
        try {
            this.f10047b = false;
            if (this.f10049d.w()) {
                try {
                    Class cls = Integer.TYPE;
                    return new p((CallableStatement) this.f10049d.i(Connection.class.getMethod("prepareCall", String.class, cls, cls, cls), new Object[]{str, new Integer(i11), new Integer(i12), new Integer(i13)}), this.f10049d, true, this);
                } catch (ResourceClosedException e11) {
                    i6.g gVar = f10045f;
                    i6.c cVar = i6.c.f77861f;
                    if (gVar.f(cVar)) {
                        gVar.i(cVar, "A Connection tried to prepare a CallableStatement via a Statement cache that is already closed. This can happen -- rarely -- if a DataSource is closed or reset() while Connections are checked-out and in use.", e11);
                    }
                    CallableStatement callableStatementPrepareCall = this.f10046a.prepareCall(str, i11, i12, i13);
                    this.f10049d.z(callableStatementPrepareCall);
                    return new p(callableStatementPrepareCall, this.f10049d, false, this);
                }
            }
            CallableStatement callableStatementPrepareCall2 = this.f10046a.prepareCall(str, i11, i12, i13);
            this.f10049d.z(callableStatementPrepareCall2);
            return new p(callableStatementPrepareCall2, this.f10049d, false, this);
        } catch (NullPointerException e12) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed Connection!!!", e12);
            }
            throw e12;
        } catch (Exception e13) {
            if (!e()) {
                throw this.f10049d.u(e13);
            }
            throw n6.a.d(e13);
        }
    }

    @Override // java.sql.Connection
    public synchronized PreparedStatement prepareStatement(String str, int i11) throws SQLException {
        try {
            try {
                this.f10047b = false;
                if (this.f10049d.w()) {
                    try {
                        return new s((PreparedStatement) this.f10049d.i(Connection.class.getMethod("prepareStatement", String.class, Integer.TYPE), new Object[]{str, new Integer(i11)}), this.f10049d, true, this);
                    } catch (ResourceClosedException e11) {
                        i6.g gVar = f10045f;
                        i6.c cVar = i6.c.f77861f;
                        if (gVar.f(cVar)) {
                            gVar.i(cVar, "A Connection tried to prepare a Statement via a Statement cache that is already closed. This can happen -- rarely -- if a DataSource is closed or reset() while Connections are checked-out and in use.", e11);
                        }
                        PreparedStatement preparedStatementPrepareStatement = this.f10046a.prepareStatement(str, i11);
                        this.f10049d.z(preparedStatementPrepareStatement);
                        return new s(preparedStatementPrepareStatement, this.f10049d, false, this);
                    }
                }
                PreparedStatement preparedStatementPrepareStatement2 = this.f10046a.prepareStatement(str, i11);
                this.f10049d.z(preparedStatementPrepareStatement2);
                return new s(preparedStatementPrepareStatement2, this.f10049d, false, this);
            } catch (NullPointerException e12) {
                if (e()) {
                    throw n6.a.c("You can't operate on a closed Connection!!!", e12);
                }
                throw e12;
            }
        } catch (Exception e13) {
            if (!e()) {
                throw this.f10049d.u(e13);
            }
            throw n6.a.d(e13);
        }
    }

    @Override // java.sql.Connection
    public synchronized CallableStatement prepareCall(String str, int i11, int i12) throws SQLException {
        try {
            this.f10047b = false;
            if (this.f10049d.w()) {
                try {
                    Class cls = Integer.TYPE;
                    return new p((CallableStatement) this.f10049d.i(Connection.class.getMethod("prepareCall", String.class, cls, cls), new Object[]{str, new Integer(i11), new Integer(i12)}), this.f10049d, true, this);
                } catch (ResourceClosedException e11) {
                    i6.g gVar = f10045f;
                    i6.c cVar = i6.c.f77861f;
                    if (gVar.f(cVar)) {
                        gVar.i(cVar, "A Connection tried to prepare a CallableStatement via a Statement cache that is already closed. This can happen -- rarely -- if a DataSource is closed or reset() while Connections are checked-out and in use.", e11);
                    }
                    CallableStatement callableStatementPrepareCall = this.f10046a.prepareCall(str, i11, i12);
                    this.f10049d.z(callableStatementPrepareCall);
                    return new p(callableStatementPrepareCall, this.f10049d, false, this);
                }
            }
            CallableStatement callableStatementPrepareCall2 = this.f10046a.prepareCall(str, i11, i12);
            this.f10049d.z(callableStatementPrepareCall2);
            return new p(callableStatementPrepareCall2, this.f10049d, false, this);
        } catch (NullPointerException e12) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed Connection!!!", e12);
            }
            throw e12;
        } catch (Exception e13) {
            if (!e()) {
                throw this.f10049d.u(e13);
            }
            throw n6.a.d(e13);
        }
    }

    @Override // java.sql.Connection
    public synchronized PreparedStatement prepareStatement(String str, String[] strArr) throws SQLException {
        try {
            this.f10047b = false;
            if (this.f10049d.w()) {
                try {
                    return new s((PreparedStatement) this.f10049d.i(Connection.class.getMethod("prepareStatement", String.class, String[].class), new Object[]{str, strArr}), this.f10049d, true, this);
                } catch (ResourceClosedException e11) {
                    i6.g gVar = f10045f;
                    i6.c cVar = i6.c.f77861f;
                    if (gVar.f(cVar)) {
                        gVar.i(cVar, "A Connection tried to prepare a Statement via a Statement cache that is already closed. This can happen -- rarely -- if a DataSource is closed or reset() while Connections are checked-out and in use.", e11);
                    }
                    PreparedStatement preparedStatementPrepareStatement = this.f10046a.prepareStatement(str, strArr);
                    this.f10049d.z(preparedStatementPrepareStatement);
                    return new s(preparedStatementPrepareStatement, this.f10049d, false, this);
                }
            }
            PreparedStatement preparedStatementPrepareStatement2 = this.f10046a.prepareStatement(str, strArr);
            this.f10049d.z(preparedStatementPrepareStatement2);
            return new s(preparedStatementPrepareStatement2, this.f10049d, false, this);
        } catch (NullPointerException e12) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed Connection!!!", e12);
            }
            throw e12;
        } catch (Exception e13) {
            if (!e()) {
                throw this.f10049d.u(e13);
            }
            throw n6.a.d(e13);
        }
    }

    @Override // java.sql.Connection
    public synchronized PreparedStatement prepareStatement(String str, int i11, int i12) throws SQLException {
        try {
            this.f10047b = false;
            if (this.f10049d.w()) {
                try {
                    Class cls = Integer.TYPE;
                    return new s((PreparedStatement) this.f10049d.i(Connection.class.getMethod("prepareStatement", String.class, cls, cls), new Object[]{str, new Integer(i11), new Integer(i12)}), this.f10049d, true, this);
                } catch (ResourceClosedException e11) {
                    i6.g gVar = f10045f;
                    i6.c cVar = i6.c.f77861f;
                    if (gVar.f(cVar)) {
                        gVar.i(cVar, "A Connection tried to prepare a Statement via a Statement cache that is already closed. This can happen -- rarely -- if a DataSource is closed or reset() while Connections are checked-out and in use.", e11);
                    }
                    PreparedStatement preparedStatementPrepareStatement = this.f10046a.prepareStatement(str, i11, i12);
                    this.f10049d.z(preparedStatementPrepareStatement);
                    return new s(preparedStatementPrepareStatement, this.f10049d, false, this);
                }
            }
            PreparedStatement preparedStatementPrepareStatement2 = this.f10046a.prepareStatement(str, i11, i12);
            this.f10049d.z(preparedStatementPrepareStatement2);
            return new s(preparedStatementPrepareStatement2, this.f10049d, false, this);
        } catch (NullPointerException e12) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed Connection!!!", e12);
            }
            throw e12;
        } catch (Exception e13) {
            if (!e()) {
                throw this.f10049d.u(e13);
            }
            throw n6.a.d(e13);
        }
    }

    @Override // java.sql.Connection
    public synchronized PreparedStatement prepareStatement(String str) throws SQLException {
        try {
            this.f10047b = false;
            if (this.f10049d.w()) {
                try {
                    return new s((PreparedStatement) this.f10049d.i(Connection.class.getMethod("prepareStatement", String.class), new Object[]{str}), this.f10049d, true, this);
                } catch (ResourceClosedException e11) {
                    i6.g gVar = f10045f;
                    i6.c cVar = i6.c.f77861f;
                    if (gVar.f(cVar)) {
                        gVar.i(cVar, "A Connection tried to prepare a Statement via a Statement cache that is already closed. This can happen -- rarely -- if a DataSource is closed or reset() while Connections are checked-out and in use.", e11);
                    }
                    PreparedStatement preparedStatementPrepareStatement = this.f10046a.prepareStatement(str);
                    this.f10049d.z(preparedStatementPrepareStatement);
                    return new s(preparedStatementPrepareStatement, this.f10049d, false, this);
                }
            }
            PreparedStatement preparedStatementPrepareStatement2 = this.f10046a.prepareStatement(str);
            this.f10049d.z(preparedStatementPrepareStatement2);
            return new s(preparedStatementPrepareStatement2, this.f10049d, false, this);
        } catch (NullPointerException e12) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed Connection!!!", e12);
            }
            throw e12;
        } catch (Exception e13) {
            if (!e()) {
                throw this.f10049d.u(e13);
            }
            throw n6.a.d(e13);
        }
    }

    @Override // java.sql.Connection
    public synchronized PreparedStatement prepareStatement(String str, int i11, int i12, int i13) throws SQLException {
        try {
            this.f10047b = false;
            if (this.f10049d.w()) {
                try {
                    Class cls = Integer.TYPE;
                    return new s((PreparedStatement) this.f10049d.i(Connection.class.getMethod("prepareStatement", String.class, cls, cls, cls), new Object[]{str, new Integer(i11), new Integer(i12), new Integer(i13)}), this.f10049d, true, this);
                } catch (ResourceClosedException e11) {
                    i6.g gVar = f10045f;
                    i6.c cVar = i6.c.f77861f;
                    if (gVar.f(cVar)) {
                        gVar.i(cVar, "A Connection tried to prepare a Statement via a Statement cache that is already closed. This can happen -- rarely -- if a DataSource is closed or reset() while Connections are checked-out and in use.", e11);
                    }
                    PreparedStatement preparedStatementPrepareStatement = this.f10046a.prepareStatement(str, i11, i12, i13);
                    this.f10049d.z(preparedStatementPrepareStatement);
                    return new s(preparedStatementPrepareStatement, this.f10049d, false, this);
                }
            }
            PreparedStatement preparedStatementPrepareStatement2 = this.f10046a.prepareStatement(str, i11, i12, i13);
            this.f10049d.z(preparedStatementPrepareStatement2);
            return new s(preparedStatementPrepareStatement2, this.f10049d, false, this);
        } catch (NullPointerException e12) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed Connection!!!", e12);
            }
            throw e12;
        } catch (Exception e13) {
            if (!e()) {
                throw this.f10049d.u(e13);
            }
            throw n6.a.d(e13);
        }
    }
}
