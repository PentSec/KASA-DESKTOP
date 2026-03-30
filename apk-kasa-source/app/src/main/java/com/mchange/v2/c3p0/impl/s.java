package com.mchange.v2.c3p0.impl;

import java.io.InputStream;
import java.io.Reader;
import java.math.BigDecimal;
import java.net.URL;
import java.sql.Array;
import java.sql.Blob;
import java.sql.Clob;
import java.sql.Connection;
import java.sql.Date;
import java.sql.NClob;
import java.sql.ParameterMetaData;
import java.sql.PreparedStatement;
import java.sql.Ref;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.RowId;
import java.sql.SQLException;
import java.sql.SQLWarning;
import java.sql.SQLXML;
import java.sql.Statement;
import java.sql.Time;
import java.sql.Timestamp;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Iterator;
import javax.sql.ConnectionEvent;
import javax.sql.ConnectionEventListener;

/* JADX INFO: compiled from: NewProxyPreparedStatement.java */
/* JADX INFO: loaded from: classes3.dex */
public final class s implements PreparedStatement, Statement, x {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final i6.g f10058g = i6.d.f("com.mchange.v2.c3p0.impl.NewProxyPreparedStatement");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected PreparedStatement f10059a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    volatile o f10060b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ConnectionEventListener f10061c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f10062d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    q f10063e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    HashSet f10064f;

    s(PreparedStatement preparedStatement) {
        this.f10061c = new a();
        this.f10064f = new HashSet();
        b(preparedStatement);
    }

    private void b(PreparedStatement preparedStatement) {
        this.f10059a = preparedStatement;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        this.f10060b.removeConnectionEventListener(this.f10061c);
        this.f10060b = null;
    }

    private boolean i(Class cls) {
        return PreparedStatement.class == cls || cls.isAssignableFrom(this.f10059a.getClass());
    }

    private boolean j(Class cls) {
        return cls.isAssignableFrom(s.class);
    }

    @Override // com.mchange.v2.c3p0.impl.x
    public void a(ResultSet resultSet) {
        synchronized (this.f10064f) {
            this.f10064f.remove(resultSet);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void addBatch() throws SQLException {
        try {
            k();
            this.f10059a.addBatch();
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Statement
    public final void cancel() throws SQLException {
        try {
            k();
            this.f10059a.cancel();
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Statement
    public final void clearBatch() throws SQLException {
        try {
            k();
            this.f10059a.clearBatch();
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void clearParameters() throws SQLException {
        try {
            k();
            this.f10059a.clearParameters();
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Statement
    public final void clearWarnings() throws SQLException {
        try {
            k();
            this.f10059a.clearWarnings();
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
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
            synchronized (this.f10064f) {
                Iterator it = this.f10064f.iterator();
                while (it.hasNext()) {
                    ResultSet resultSet = (ResultSet) it.next();
                    it.remove();
                    try {
                        resultSet.close();
                    } catch (SQLException e11) {
                        if (f10058g.f(i6.c.f77867l)) {
                            f10058g.i(i6.c.f77867l, "Exception on close of apparently orphaned ResultSet.", e11);
                        }
                    }
                    i6.g gVar = f10058g;
                    i6.c cVar = i6.c.f77861f;
                    if (gVar.f(cVar)) {
                        gVar.h(cVar, this + " closed orphaned ResultSet: " + resultSet);
                    }
                }
            }
            if (this.f10062d) {
                this.f10060b.h(this.f10059a);
            } else {
                this.f10060b.E(this.f10059a);
                try {
                    this.f10059a.close();
                } catch (Exception e12) {
                    i6.g gVar2 = f10058g;
                    i6.c cVar2 = i6.c.f77867l;
                    if (gVar2.f(cVar2)) {
                        gVar2.i(cVar2, "Exception on close of inner statement.", e12);
                    }
                    throw n6.a.d(e12);
                }
            }
            e();
            this.f10059a = null;
            this.f10063e = null;
        } catch (NullPointerException e13) {
            if (!g()) {
                throw e13;
            }
            i6.g gVar3 = f10058g;
            i6.c cVar3 = i6.c.f77861f;
            if (gVar3.f(cVar3)) {
                gVar3.h(cVar3, this + ": close() called more than once.");
            }
        } catch (Exception e14) {
            if (!g()) {
                throw this.f10060b.u(e14);
            }
            throw n6.a.d(e14);
        }
    }

    void d(o oVar) {
        this.f10060b = oVar;
        oVar.addConnectionEventListener(this.f10061c);
    }

    @Override // java.sql.PreparedStatement
    public final boolean execute() throws SQLException {
        try {
            k();
            return this.f10059a.execute();
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10060b.u(e12);
        }
    }

    @Override // java.sql.Statement
    public final int[] executeBatch() throws SQLException {
        try {
            k();
            return this.f10059a.executeBatch();
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10060b.u(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final ResultSet executeQuery() throws SQLException {
        try {
            k();
            ResultSet resultSetExecuteQuery = this.f10059a.executeQuery();
            if (resultSetExecuteQuery == null) {
                return null;
            }
            this.f10060b.y(this.f10059a, resultSetExecuteQuery);
            t tVar = new t(resultSetExecuteQuery, this.f10060b, this.f10059a, this);
            synchronized (this.f10064f) {
                this.f10064f.add(tVar);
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
            throw this.f10060b.u(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final int executeUpdate() throws SQLException {
        try {
            k();
            return this.f10059a.executeUpdate();
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10060b.u(e12);
        }
    }

    boolean g() {
        return this.f10060b == null;
    }

    @Override // java.sql.Statement
    public final Connection getConnection() throws SQLException {
        try {
            k();
            if (g()) {
                throw new SQLException("You cannot operate on a closed Statement!");
            }
            return this.f10063e;
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10060b.u(e12);
        }
    }

    @Override // java.sql.Statement
    public final int getFetchDirection() throws SQLException {
        try {
            k();
            return this.f10059a.getFetchDirection();
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10060b.u(e12);
        }
    }

    @Override // java.sql.Statement
    public final int getFetchSize() throws SQLException {
        try {
            k();
            return this.f10059a.getFetchSize();
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10060b.u(e12);
        }
    }

    @Override // java.sql.Statement
    public final ResultSet getGeneratedKeys() throws SQLException {
        try {
            k();
            ResultSet generatedKeys = this.f10059a.getGeneratedKeys();
            if (generatedKeys == null) {
                return null;
            }
            this.f10060b.y(this.f10059a, generatedKeys);
            t tVar = new t(generatedKeys, this.f10060b, this.f10059a, this);
            synchronized (this.f10064f) {
                this.f10064f.add(tVar);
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
            throw this.f10060b.u(e12);
        }
    }

    @Override // java.sql.Statement
    public final int getMaxFieldSize() throws SQLException {
        try {
            k();
            return this.f10059a.getMaxFieldSize();
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10060b.u(e12);
        }
    }

    @Override // java.sql.Statement
    public final int getMaxRows() throws SQLException {
        try {
            k();
            return this.f10059a.getMaxRows();
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10060b.u(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final ResultSetMetaData getMetaData() throws SQLException {
        try {
            k();
            return this.f10059a.getMetaData();
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10060b.u(e12);
        }
    }

    @Override // java.sql.Statement
    public final boolean getMoreResults(int i11) throws SQLException {
        try {
            k();
            return this.f10059a.getMoreResults(i11);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10060b.u(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final ParameterMetaData getParameterMetaData() throws SQLException {
        try {
            k();
            return this.f10059a.getParameterMetaData();
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10060b.u(e12);
        }
    }

    @Override // java.sql.Statement
    public final int getQueryTimeout() throws SQLException {
        try {
            k();
            return this.f10059a.getQueryTimeout();
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10060b.u(e12);
        }
    }

    @Override // java.sql.Statement
    public final ResultSet getResultSet() throws SQLException {
        try {
            k();
            ResultSet resultSet = this.f10059a.getResultSet();
            if (resultSet == null) {
                return null;
            }
            this.f10060b.y(this.f10059a, resultSet);
            t tVar = new t(resultSet, this.f10060b, this.f10059a, this);
            synchronized (this.f10064f) {
                this.f10064f.add(tVar);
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
            throw this.f10060b.u(e12);
        }
    }

    @Override // java.sql.Statement
    public final int getResultSetConcurrency() throws SQLException {
        try {
            k();
            return this.f10059a.getResultSetConcurrency();
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10060b.u(e12);
        }
    }

    @Override // java.sql.Statement
    public final int getResultSetHoldability() throws SQLException {
        try {
            k();
            return this.f10059a.getResultSetHoldability();
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10060b.u(e12);
        }
    }

    @Override // java.sql.Statement
    public final int getResultSetType() throws SQLException {
        try {
            k();
            return this.f10059a.getResultSetType();
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10060b.u(e12);
        }
    }

    @Override // java.sql.Statement
    public final int getUpdateCount() throws SQLException {
        try {
            k();
            return this.f10059a.getUpdateCount();
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10060b.u(e12);
        }
    }

    @Override // java.sql.Statement
    public final SQLWarning getWarnings() throws SQLException {
        try {
            k();
            return this.f10059a.getWarnings();
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10060b.u(e12);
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
            throw this.f10060b.u(e12);
        }
    }

    @Override // java.sql.Statement
    public final boolean isPoolable() throws SQLException {
        try {
            k();
            return this.f10059a.isPoolable();
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10060b.u(e12);
        }
    }

    @Override // java.sql.Wrapper
    public final boolean isWrapperFor(Class cls) throws SQLException {
        return i(cls) || j(cls);
    }

    void k() {
        q qVar = this.f10063e;
        if (qVar != null) {
            qVar.j();
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setArray(int i11, Array array) throws SQLException {
        try {
            k();
            this.f10059a.setArray(i11, array);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setAsciiStream(int i11, InputStream inputStream) throws SQLException {
        try {
            k();
            this.f10059a.setAsciiStream(i11, inputStream);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setBigDecimal(int i11, BigDecimal bigDecimal) throws SQLException {
        try {
            k();
            this.f10059a.setBigDecimal(i11, bigDecimal);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setBinaryStream(int i11, InputStream inputStream) throws SQLException {
        try {
            k();
            this.f10059a.setBinaryStream(i11, inputStream);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setBlob(int i11, Blob blob) throws SQLException {
        try {
            k();
            this.f10059a.setBlob(i11, blob);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setBoolean(int i11, boolean z11) throws SQLException {
        try {
            k();
            this.f10059a.setBoolean(i11, z11);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setByte(int i11, byte b11) throws SQLException {
        try {
            k();
            this.f10059a.setByte(i11, b11);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setBytes(int i11, byte[] bArr) throws SQLException {
        try {
            k();
            this.f10059a.setBytes(i11, bArr);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setCharacterStream(int i11, Reader reader, int i12) throws SQLException {
        try {
            k();
            this.f10059a.setCharacterStream(i11, reader, i12);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setClob(int i11, Clob clob) throws SQLException {
        try {
            k();
            this.f10059a.setClob(i11, clob);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Statement
    public final void setCursorName(String str) throws SQLException {
        try {
            k();
            this.f10059a.setCursorName(str);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setDate(int i11, Date date) throws SQLException {
        try {
            k();
            this.f10059a.setDate(i11, date);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setDouble(int i11, double d11) throws SQLException {
        try {
            k();
            this.f10059a.setDouble(i11, d11);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Statement
    public final void setEscapeProcessing(boolean z11) throws SQLException {
        try {
            k();
            this.f10059a.setEscapeProcessing(z11);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Statement
    public final void setFetchDirection(int i11) throws SQLException {
        try {
            k();
            this.f10059a.setFetchDirection(i11);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Statement
    public final void setFetchSize(int i11) throws SQLException {
        try {
            k();
            this.f10059a.setFetchSize(i11);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setFloat(int i11, float f11) throws SQLException {
        try {
            k();
            this.f10059a.setFloat(i11, f11);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setInt(int i11, int i12) throws SQLException {
        try {
            k();
            this.f10059a.setInt(i11, i12);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setLong(int i11, long j11) throws SQLException {
        try {
            k();
            this.f10059a.setLong(i11, j11);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Statement
    public final void setMaxFieldSize(int i11) throws SQLException {
        try {
            k();
            this.f10059a.setMaxFieldSize(i11);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Statement
    public final void setMaxRows(int i11) throws SQLException {
        try {
            k();
            this.f10059a.setMaxRows(i11);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setNCharacterStream(int i11, Reader reader, long j11) throws SQLException {
        try {
            k();
            this.f10059a.setNCharacterStream(i11, reader, j11);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setNClob(int i11, Reader reader) throws SQLException {
        try {
            k();
            this.f10059a.setNClob(i11, reader);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setNString(int i11, String str) throws SQLException {
        try {
            k();
            this.f10059a.setNString(i11, str);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setNull(int i11, int i12, String str) throws SQLException {
        try {
            k();
            this.f10059a.setNull(i11, i12, str);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setObject(int i11, Object obj, int i12, int i13) throws SQLException {
        try {
            k();
            this.f10059a.setObject(i11, obj, i12, i13);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Statement
    public final void setPoolable(boolean z11) throws SQLException {
        try {
            k();
            this.f10059a.setPoolable(z11);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Statement
    public final void setQueryTimeout(int i11) throws SQLException {
        try {
            k();
            this.f10059a.setQueryTimeout(i11);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setRef(int i11, Ref ref) throws SQLException {
        try {
            k();
            this.f10059a.setRef(i11, ref);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setRowId(int i11, RowId rowId) throws SQLException {
        try {
            k();
            this.f10059a.setRowId(i11, rowId);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setSQLXML(int i11, SQLXML sqlxml) throws SQLException {
        try {
            k();
            this.f10059a.setSQLXML(i11, sqlxml);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setShort(int i11, short s11) throws SQLException {
        try {
            k();
            this.f10059a.setShort(i11, s11);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setString(int i11, String str) throws SQLException {
        try {
            k();
            this.f10059a.setString(i11, str);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setTime(int i11, Time time) throws SQLException {
        try {
            k();
            this.f10059a.setTime(i11, time);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setTimestamp(int i11, Timestamp timestamp) throws SQLException {
        try {
            k();
            this.f10059a.setTimestamp(i11, timestamp);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setURL(int i11, URL url) throws SQLException {
        try {
            k();
            this.f10059a.setURL(i11, url);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setUnicodeStream(int i11, InputStream inputStream, int i12) throws SQLException {
        try {
            k();
            this.f10059a.setUnicodeStream(i11, inputStream, i12);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    public String toString() {
        return super.toString() + " [wrapping: " + this.f10059a + "]";
    }

    @Override // java.sql.Wrapper
    public final Object unwrap(Class cls) throws SQLException {
        if (i(cls)) {
            return this.f10059a.unwrap(cls);
        }
        if (j(cls)) {
            return this;
        }
        throw new SQLException(this + " is not a wrapper for or implementation of " + cls.getName());
    }

    s(PreparedStatement preparedStatement, o oVar) {
        this(preparedStatement);
        d(oVar);
    }

    s(PreparedStatement preparedStatement, o oVar, boolean z11, q qVar) {
        this(preparedStatement, oVar);
        this.f10062d = z11;
        this.f10063e = qVar;
    }

    @Override // java.sql.Statement
    public final void addBatch(String str) throws SQLException {
        try {
            k();
            this.f10059a.addBatch(str);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Statement
    public final boolean execute(String str, int[] iArr) throws SQLException {
        try {
            k();
            return this.f10059a.execute(str, iArr);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Statement
    public final int executeUpdate(String str, String[] strArr) throws SQLException {
        try {
            k();
            return this.f10059a.executeUpdate(str, strArr);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Statement
    public final boolean getMoreResults() throws SQLException {
        try {
            k();
            return this.f10059a.getMoreResults();
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setAsciiStream(int i11, InputStream inputStream, long j11) throws SQLException {
        try {
            k();
            this.f10059a.setAsciiStream(i11, inputStream, j11);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setBinaryStream(int i11, InputStream inputStream, long j11) throws SQLException {
        try {
            k();
            this.f10059a.setBinaryStream(i11, inputStream, j11);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setBlob(int i11, InputStream inputStream, long j11) throws SQLException {
        try {
            k();
            this.f10059a.setBlob(i11, inputStream, j11);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setCharacterStream(int i11, Reader reader) throws SQLException {
        try {
            k();
            this.f10059a.setCharacterStream(i11, reader);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setClob(int i11, Reader reader) throws SQLException {
        try {
            k();
            this.f10059a.setClob(i11, reader);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setDate(int i11, Date date, Calendar calendar) throws SQLException {
        try {
            k();
            this.f10059a.setDate(i11, date, calendar);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setNCharacterStream(int i11, Reader reader) throws SQLException {
        try {
            k();
            this.f10059a.setNCharacterStream(i11, reader);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setNClob(int i11, NClob nClob) throws SQLException {
        try {
            k();
            this.f10059a.setNClob(i11, nClob);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setNull(int i11, int i12) throws SQLException {
        try {
            k();
            this.f10059a.setNull(i11, i12);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setObject(int i11, Object obj) throws SQLException {
        try {
            k();
            this.f10059a.setObject(i11, obj);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setTime(int i11, Time time, Calendar calendar) throws SQLException {
        try {
            k();
            this.f10059a.setTime(i11, time, calendar);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setTimestamp(int i11, Timestamp timestamp, Calendar calendar) throws SQLException {
        try {
            k();
            this.f10059a.setTimestamp(i11, timestamp, calendar);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Statement
    public final ResultSet executeQuery(String str) throws SQLException {
        try {
            k();
            ResultSet resultSetExecuteQuery = this.f10059a.executeQuery(str);
            if (resultSetExecuteQuery == null) {
                return null;
            }
            this.f10060b.y(this.f10059a, resultSetExecuteQuery);
            t tVar = new t(resultSetExecuteQuery, this.f10060b, this.f10059a, this);
            synchronized (this.f10064f) {
                this.f10064f.add(tVar);
            }
            return tVar;
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Statement
    public final boolean execute(String str) throws SQLException {
        try {
            k();
            return this.f10059a.execute(str);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Statement
    public final int executeUpdate(String str, int[] iArr) throws SQLException {
        try {
            k();
            return this.f10059a.executeUpdate(str, iArr);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setAsciiStream(int i11, InputStream inputStream, int i12) throws SQLException {
        try {
            k();
            this.f10059a.setAsciiStream(i11, inputStream, i12);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setBinaryStream(int i11, InputStream inputStream, int i12) throws SQLException {
        try {
            k();
            this.f10059a.setBinaryStream(i11, inputStream, i12);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setBlob(int i11, InputStream inputStream) throws SQLException {
        try {
            k();
            this.f10059a.setBlob(i11, inputStream);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setCharacterStream(int i11, Reader reader, long j11) throws SQLException {
        try {
            k();
            this.f10059a.setCharacterStream(i11, reader, j11);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setClob(int i11, Reader reader, long j11) throws SQLException {
        try {
            k();
            this.f10059a.setClob(i11, reader, j11);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setNClob(int i11, Reader reader, long j11) throws SQLException {
        try {
            k();
            this.f10059a.setNClob(i11, reader, j11);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setObject(int i11, Object obj, int i12) throws SQLException {
        try {
            k();
            this.f10059a.setObject(i11, obj, i12);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    /* JADX INFO: compiled from: NewProxyPreparedStatement.java */
    class a implements ConnectionEventListener {
        a() {
        }

        @Override // javax.sql.ConnectionEventListener
        public void connectionClosed(ConnectionEvent connectionEvent) {
            s.this.e();
        }

        @Override // javax.sql.ConnectionEventListener
        public void connectionErrorOccurred(ConnectionEvent connectionEvent) {
        }
    }

    @Override // java.sql.Statement
    public final boolean execute(String str, String[] strArr) throws SQLException {
        try {
            k();
            return this.f10059a.execute(str, strArr);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Statement
    public final int executeUpdate(String str, int i11) throws SQLException {
        try {
            k();
            return this.f10059a.executeUpdate(str, i11);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Statement
    public final boolean execute(String str, int i11) throws SQLException {
        try {
            k();
            return this.f10059a.execute(str, i11);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Statement
    public final int executeUpdate(String str) throws SQLException {
        try {
            k();
            return this.f10059a.executeUpdate(str);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10060b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }
}
