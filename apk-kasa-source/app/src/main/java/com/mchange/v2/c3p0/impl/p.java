package com.mchange.v2.c3p0.impl;

import java.io.InputStream;
import java.io.Reader;
import java.math.BigDecimal;
import java.net.URL;
import java.sql.Array;
import java.sql.Blob;
import java.sql.CallableStatement;
import java.sql.Clob;
import java.sql.Connection;
import java.sql.Date;
import java.sql.NClob;
import java.sql.ParameterMetaData;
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
import java.util.Map;
import javax.sql.ConnectionEvent;
import javax.sql.ConnectionEventListener;

/* JADX INFO: compiled from: NewProxyCallableStatement.java */
/* JADX INFO: loaded from: classes3.dex */
public final class p implements CallableStatement, Statement, x {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final i6.g f10037g = i6.d.f("com.mchange.v2.c3p0.impl.NewProxyCallableStatement");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected CallableStatement f10038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    volatile o f10039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ConnectionEventListener f10040c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f10041d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    q f10042e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    HashSet f10043f;

    p(CallableStatement callableStatement) {
        this.f10040c = new a();
        this.f10043f = new HashSet();
        b(callableStatement);
    }

    private void b(CallableStatement callableStatement) {
        this.f10038a = callableStatement;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        this.f10039b.removeConnectionEventListener(this.f10040c);
        this.f10039b = null;
    }

    private boolean i(Class cls) {
        return CallableStatement.class == cls || cls.isAssignableFrom(this.f10038a.getClass());
    }

    private boolean j(Class cls) {
        return cls.isAssignableFrom(p.class);
    }

    @Override // com.mchange.v2.c3p0.impl.x
    public void a(ResultSet resultSet) {
        synchronized (this.f10043f) {
            this.f10043f.remove(resultSet);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void addBatch() throws SQLException {
        try {
            k();
            this.f10038a.addBatch();
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Statement
    public final void cancel() throws SQLException {
        try {
            k();
            this.f10038a.cancel();
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Statement
    public final void clearBatch() throws SQLException {
        try {
            k();
            this.f10038a.clearBatch();
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void clearParameters() throws SQLException {
        try {
            k();
            this.f10038a.clearParameters();
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Statement
    public final void clearWarnings() throws SQLException {
        try {
            k();
            this.f10038a.clearWarnings();
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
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
            synchronized (this.f10043f) {
                Iterator it = this.f10043f.iterator();
                while (it.hasNext()) {
                    ResultSet resultSet = (ResultSet) it.next();
                    it.remove();
                    try {
                        resultSet.close();
                    } catch (SQLException e11) {
                        if (f10037g.f(i6.c.f77867l)) {
                            f10037g.i(i6.c.f77867l, "Exception on close of apparently orphaned ResultSet.", e11);
                        }
                    }
                    i6.g gVar = f10037g;
                    i6.c cVar = i6.c.f77861f;
                    if (gVar.f(cVar)) {
                        gVar.h(cVar, this + " closed orphaned ResultSet: " + resultSet);
                    }
                }
            }
            if (this.f10041d) {
                this.f10039b.h(this.f10038a);
            } else {
                this.f10039b.E(this.f10038a);
                try {
                    this.f10038a.close();
                } catch (Exception e12) {
                    i6.g gVar2 = f10037g;
                    i6.c cVar2 = i6.c.f77867l;
                    if (gVar2.f(cVar2)) {
                        gVar2.i(cVar2, "Exception on close of inner statement.", e12);
                    }
                    throw n6.a.d(e12);
                }
            }
            e();
            this.f10038a = null;
            this.f10042e = null;
        } catch (NullPointerException e13) {
            if (!g()) {
                throw e13;
            }
            i6.g gVar3 = f10037g;
            i6.c cVar3 = i6.c.f77861f;
            if (gVar3.f(cVar3)) {
                gVar3.h(cVar3, this + ": close() called more than once.");
            }
        } catch (Exception e14) {
            if (!g()) {
                throw this.f10039b.u(e14);
            }
            throw n6.a.d(e14);
        }
    }

    void d(o oVar) {
        this.f10039b = oVar;
        oVar.addConnectionEventListener(this.f10040c);
    }

    @Override // java.sql.PreparedStatement
    public final boolean execute() throws SQLException {
        try {
            k();
            return this.f10038a.execute();
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10039b.u(e12);
        }
    }

    @Override // java.sql.Statement
    public final int[] executeBatch() throws SQLException {
        try {
            k();
            return this.f10038a.executeBatch();
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10039b.u(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final ResultSet executeQuery() throws SQLException {
        try {
            k();
            ResultSet resultSetExecuteQuery = this.f10038a.executeQuery();
            if (resultSetExecuteQuery == null) {
                return null;
            }
            this.f10039b.y(this.f10038a, resultSetExecuteQuery);
            t tVar = new t(resultSetExecuteQuery, this.f10039b, this.f10038a, this);
            synchronized (this.f10043f) {
                this.f10043f.add(tVar);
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
            throw this.f10039b.u(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final int executeUpdate() throws SQLException {
        try {
            k();
            return this.f10038a.executeUpdate();
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10039b.u(e12);
        }
    }

    boolean g() {
        return this.f10039b == null;
    }

    @Override // java.sql.CallableStatement
    public final Array getArray(String str) throws SQLException {
        try {
            k();
            return this.f10038a.getArray(str);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10039b.u(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final BigDecimal getBigDecimal(String str) throws SQLException {
        try {
            k();
            return this.f10038a.getBigDecimal(str);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10039b.u(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final Blob getBlob(int i11) throws SQLException {
        try {
            k();
            return this.f10038a.getBlob(i11);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10039b.u(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final boolean getBoolean(String str) throws SQLException {
        try {
            k();
            return this.f10038a.getBoolean(str);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10039b.u(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final byte getByte(int i11) throws SQLException {
        try {
            k();
            return this.f10038a.getByte(i11);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10039b.u(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final byte[] getBytes(int i11) throws SQLException {
        try {
            k();
            return this.f10038a.getBytes(i11);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10039b.u(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final Reader getCharacterStream(String str) throws SQLException {
        try {
            k();
            return this.f10038a.getCharacterStream(str);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10039b.u(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final Clob getClob(String str) throws SQLException {
        try {
            k();
            return this.f10038a.getClob(str);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10039b.u(e12);
        }
    }

    @Override // java.sql.Statement
    public final Connection getConnection() throws SQLException {
        try {
            k();
            if (g()) {
                throw new SQLException("You cannot operate on a closed Statement!");
            }
            return this.f10042e;
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10039b.u(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final Date getDate(int i11) throws SQLException {
        try {
            k();
            return this.f10038a.getDate(i11);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10039b.u(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final double getDouble(String str) throws SQLException {
        try {
            k();
            return this.f10038a.getDouble(str);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10039b.u(e12);
        }
    }

    @Override // java.sql.Statement
    public final int getFetchDirection() throws SQLException {
        try {
            k();
            return this.f10038a.getFetchDirection();
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10039b.u(e12);
        }
    }

    @Override // java.sql.Statement
    public final int getFetchSize() throws SQLException {
        try {
            k();
            return this.f10038a.getFetchSize();
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10039b.u(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final float getFloat(String str) throws SQLException {
        try {
            k();
            return this.f10038a.getFloat(str);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10039b.u(e12);
        }
    }

    @Override // java.sql.Statement
    public final ResultSet getGeneratedKeys() throws SQLException {
        try {
            k();
            ResultSet generatedKeys = this.f10038a.getGeneratedKeys();
            if (generatedKeys == null) {
                return null;
            }
            this.f10039b.y(this.f10038a, generatedKeys);
            t tVar = new t(generatedKeys, this.f10039b, this.f10038a, this);
            synchronized (this.f10043f) {
                this.f10043f.add(tVar);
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
            throw this.f10039b.u(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final int getInt(String str) throws SQLException {
        try {
            k();
            return this.f10038a.getInt(str);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10039b.u(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final long getLong(String str) throws SQLException {
        try {
            k();
            return this.f10038a.getLong(str);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10039b.u(e12);
        }
    }

    @Override // java.sql.Statement
    public final int getMaxFieldSize() throws SQLException {
        try {
            k();
            return this.f10038a.getMaxFieldSize();
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10039b.u(e12);
        }
    }

    @Override // java.sql.Statement
    public final int getMaxRows() throws SQLException {
        try {
            k();
            return this.f10038a.getMaxRows();
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10039b.u(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final ResultSetMetaData getMetaData() throws SQLException {
        try {
            k();
            return this.f10038a.getMetaData();
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10039b.u(e12);
        }
    }

    @Override // java.sql.Statement
    public final boolean getMoreResults(int i11) throws SQLException {
        try {
            k();
            return this.f10038a.getMoreResults(i11);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10039b.u(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final Reader getNCharacterStream(int i11) throws SQLException {
        try {
            k();
            return this.f10038a.getNCharacterStream(i11);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10039b.u(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final NClob getNClob(String str) throws SQLException {
        try {
            k();
            return this.f10038a.getNClob(str);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10039b.u(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final String getNString(String str) throws SQLException {
        try {
            k();
            return this.f10038a.getNString(str);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10039b.u(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final Object getObject(int i11) throws SQLException {
        try {
            k();
            return this.f10038a.getObject(i11);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10039b.u(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final ParameterMetaData getParameterMetaData() throws SQLException {
        try {
            k();
            return this.f10038a.getParameterMetaData();
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10039b.u(e12);
        }
    }

    @Override // java.sql.Statement
    public final int getQueryTimeout() throws SQLException {
        try {
            k();
            return this.f10038a.getQueryTimeout();
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10039b.u(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final Ref getRef(String str) throws SQLException {
        try {
            k();
            return this.f10038a.getRef(str);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10039b.u(e12);
        }
    }

    @Override // java.sql.Statement
    public final ResultSet getResultSet() throws SQLException {
        try {
            k();
            ResultSet resultSet = this.f10038a.getResultSet();
            if (resultSet == null) {
                return null;
            }
            this.f10039b.y(this.f10038a, resultSet);
            t tVar = new t(resultSet, this.f10039b, this.f10038a, this);
            synchronized (this.f10043f) {
                this.f10043f.add(tVar);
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
            throw this.f10039b.u(e12);
        }
    }

    @Override // java.sql.Statement
    public final int getResultSetConcurrency() throws SQLException {
        try {
            k();
            return this.f10038a.getResultSetConcurrency();
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10039b.u(e12);
        }
    }

    @Override // java.sql.Statement
    public final int getResultSetHoldability() throws SQLException {
        try {
            k();
            return this.f10038a.getResultSetHoldability();
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10039b.u(e12);
        }
    }

    @Override // java.sql.Statement
    public final int getResultSetType() throws SQLException {
        try {
            k();
            return this.f10038a.getResultSetType();
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10039b.u(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final RowId getRowId(String str) throws SQLException {
        try {
            k();
            return this.f10038a.getRowId(str);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10039b.u(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final SQLXML getSQLXML(String str) throws SQLException {
        try {
            k();
            return this.f10038a.getSQLXML(str);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10039b.u(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final short getShort(int i11) throws SQLException {
        try {
            k();
            return this.f10038a.getShort(i11);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10039b.u(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final String getString(String str) throws SQLException {
        try {
            k();
            return this.f10038a.getString(str);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10039b.u(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final Time getTime(int i11, Calendar calendar) throws SQLException {
        try {
            k();
            return this.f10038a.getTime(i11, calendar);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10039b.u(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final Timestamp getTimestamp(String str) throws SQLException {
        try {
            k();
            return this.f10038a.getTimestamp(str);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10039b.u(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final URL getURL(String str) throws SQLException {
        try {
            k();
            return this.f10038a.getURL(str);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10039b.u(e12);
        }
    }

    @Override // java.sql.Statement
    public final int getUpdateCount() throws SQLException {
        try {
            k();
            return this.f10038a.getUpdateCount();
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10039b.u(e12);
        }
    }

    @Override // java.sql.Statement
    public final SQLWarning getWarnings() throws SQLException {
        try {
            k();
            return this.f10038a.getWarnings();
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10039b.u(e12);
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
            throw this.f10039b.u(e12);
        }
    }

    @Override // java.sql.Statement
    public final boolean isPoolable() throws SQLException {
        try {
            k();
            return this.f10038a.isPoolable();
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10039b.u(e12);
        }
    }

    @Override // java.sql.Wrapper
    public final boolean isWrapperFor(Class cls) throws SQLException {
        return i(cls) || j(cls);
    }

    void k() {
        q qVar = this.f10042e;
        if (qVar != null) {
            qVar.j();
        }
    }

    @Override // java.sql.CallableStatement
    public final void registerOutParameter(int i11, int i12, String str) throws SQLException {
        try {
            k();
            this.f10038a.registerOutParameter(i11, i12, str);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setArray(int i11, Array array) throws SQLException {
        try {
            k();
            this.f10038a.setArray(i11, array);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final void setAsciiStream(String str, InputStream inputStream, long j11) throws SQLException {
        try {
            k();
            this.f10038a.setAsciiStream(str, inputStream, j11);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final void setBigDecimal(String str, BigDecimal bigDecimal) throws SQLException {
        try {
            k();
            this.f10038a.setBigDecimal(str, bigDecimal);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final void setBinaryStream(String str, InputStream inputStream) throws SQLException {
        try {
            k();
            this.f10038a.setBinaryStream(str, inputStream);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final void setBlob(String str, InputStream inputStream) throws SQLException {
        try {
            k();
            this.f10038a.setBlob(str, inputStream);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final void setBoolean(String str, boolean z11) throws SQLException {
        try {
            k();
            this.f10038a.setBoolean(str, z11);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final void setByte(String str, byte b11) throws SQLException {
        try {
            k();
            this.f10038a.setByte(str, b11);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final void setBytes(String str, byte[] bArr) throws SQLException {
        try {
            k();
            this.f10038a.setBytes(str, bArr);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final void setCharacterStream(String str, Reader reader) throws SQLException {
        try {
            k();
            this.f10038a.setCharacterStream(str, reader);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final void setClob(String str, Reader reader, long j11) throws SQLException {
        try {
            k();
            this.f10038a.setClob(str, reader, j11);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Statement
    public final void setCursorName(String str) throws SQLException {
        try {
            k();
            this.f10038a.setCursorName(str);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final void setDate(String str, Date date, Calendar calendar) throws SQLException {
        try {
            k();
            this.f10038a.setDate(str, date, calendar);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final void setDouble(String str, double d11) throws SQLException {
        try {
            k();
            this.f10038a.setDouble(str, d11);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Statement
    public final void setEscapeProcessing(boolean z11) throws SQLException {
        try {
            k();
            this.f10038a.setEscapeProcessing(z11);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Statement
    public final void setFetchDirection(int i11) throws SQLException {
        try {
            k();
            this.f10038a.setFetchDirection(i11);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Statement
    public final void setFetchSize(int i11) throws SQLException {
        try {
            k();
            this.f10038a.setFetchSize(i11);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final void setFloat(String str, float f11) throws SQLException {
        try {
            k();
            this.f10038a.setFloat(str, f11);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final void setInt(String str, int i11) throws SQLException {
        try {
            k();
            this.f10038a.setInt(str, i11);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final void setLong(String str, long j11) throws SQLException {
        try {
            k();
            this.f10038a.setLong(str, j11);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Statement
    public final void setMaxFieldSize(int i11) throws SQLException {
        try {
            k();
            this.f10038a.setMaxFieldSize(i11);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Statement
    public final void setMaxRows(int i11) throws SQLException {
        try {
            k();
            this.f10038a.setMaxRows(i11);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final void setNCharacterStream(String str, Reader reader) throws SQLException {
        try {
            k();
            this.f10038a.setNCharacterStream(str, reader);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final void setNClob(String str, Reader reader, long j11) throws SQLException {
        try {
            k();
            this.f10038a.setNClob(str, reader, j11);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final void setNString(String str, String str2) throws SQLException {
        try {
            k();
            this.f10038a.setNString(str, str2);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final void setNull(String str, int i11, String str2) throws SQLException {
        try {
            k();
            this.f10038a.setNull(str, i11, str2);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final void setObject(String str, Object obj, int i11, int i12) throws SQLException {
        try {
            k();
            this.f10038a.setObject(str, obj, i11, i12);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Statement
    public final void setPoolable(boolean z11) throws SQLException {
        try {
            k();
            this.f10038a.setPoolable(z11);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Statement
    public final void setQueryTimeout(int i11) throws SQLException {
        try {
            k();
            this.f10038a.setQueryTimeout(i11);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setRef(int i11, Ref ref) throws SQLException {
        try {
            k();
            this.f10038a.setRef(i11, ref);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final void setRowId(String str, RowId rowId) throws SQLException {
        try {
            k();
            this.f10038a.setRowId(str, rowId);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final void setSQLXML(String str, SQLXML sqlxml) throws SQLException {
        try {
            k();
            this.f10038a.setSQLXML(str, sqlxml);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final void setShort(String str, short s11) throws SQLException {
        try {
            k();
            this.f10038a.setShort(str, s11);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final void setString(String str, String str2) throws SQLException {
        try {
            k();
            this.f10038a.setString(str, str2);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final void setTime(String str, Time time) throws SQLException {
        try {
            k();
            this.f10038a.setTime(str, time);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final void setTimestamp(String str, Timestamp timestamp, Calendar calendar) throws SQLException {
        try {
            k();
            this.f10038a.setTimestamp(str, timestamp, calendar);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final void setURL(String str, URL url) throws SQLException {
        try {
            k();
            this.f10038a.setURL(str, url);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setUnicodeStream(int i11, InputStream inputStream, int i12) throws SQLException {
        try {
            k();
            this.f10038a.setUnicodeStream(i11, inputStream, i12);
        } catch (NullPointerException e11) {
            if (!g()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed Statement!!!", e11);
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    public String toString() {
        return super.toString() + " [wrapping: " + this.f10038a + "]";
    }

    @Override // java.sql.Wrapper
    public final Object unwrap(Class cls) throws SQLException {
        if (i(cls)) {
            return this.f10038a.unwrap(cls);
        }
        if (j(cls)) {
            return this;
        }
        throw new SQLException(this + " is not a wrapper for or implementation of " + cls.getName());
    }

    @Override // java.sql.CallableStatement
    public final boolean wasNull() throws SQLException {
        try {
            k();
            return this.f10038a.wasNull();
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (g()) {
                throw n6.a.d(e12);
            }
            throw this.f10039b.u(e12);
        }
    }

    p(CallableStatement callableStatement, o oVar) {
        this(callableStatement);
        d(oVar);
    }

    p(CallableStatement callableStatement, o oVar, boolean z11, q qVar) {
        this(callableStatement, oVar);
        this.f10041d = z11;
        this.f10042e = qVar;
    }

    @Override // java.sql.Statement
    public final void addBatch(String str) throws SQLException {
        try {
            k();
            this.f10038a.addBatch(str);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Statement
    public final boolean execute(String str, int[] iArr) throws SQLException {
        try {
            k();
            return this.f10038a.execute(str, iArr);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Statement
    public final int executeUpdate(String str, String[] strArr) throws SQLException {
        try {
            k();
            return this.f10038a.executeUpdate(str, strArr);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final Array getArray(int i11) throws SQLException {
        try {
            k();
            return this.f10038a.getArray(i11);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final BigDecimal getBigDecimal(int i11) throws SQLException {
        try {
            k();
            return this.f10038a.getBigDecimal(i11);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final Blob getBlob(String str) throws SQLException {
        try {
            k();
            return this.f10038a.getBlob(str);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final boolean getBoolean(int i11) throws SQLException {
        try {
            k();
            return this.f10038a.getBoolean(i11);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final byte getByte(String str) throws SQLException {
        try {
            k();
            return this.f10038a.getByte(str);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final byte[] getBytes(String str) throws SQLException {
        try {
            k();
            return this.f10038a.getBytes(str);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final Reader getCharacterStream(int i11) throws SQLException {
        try {
            k();
            return this.f10038a.getCharacterStream(i11);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final Clob getClob(int i11) throws SQLException {
        try {
            k();
            return this.f10038a.getClob(i11);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final Date getDate(String str, Calendar calendar) throws SQLException {
        try {
            k();
            return this.f10038a.getDate(str, calendar);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final double getDouble(int i11) throws SQLException {
        try {
            k();
            return this.f10038a.getDouble(i11);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final float getFloat(int i11) throws SQLException {
        try {
            k();
            return this.f10038a.getFloat(i11);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final int getInt(int i11) throws SQLException {
        try {
            k();
            return this.f10038a.getInt(i11);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final long getLong(int i11) throws SQLException {
        try {
            k();
            return this.f10038a.getLong(i11);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Statement
    public final boolean getMoreResults() throws SQLException {
        try {
            k();
            return this.f10038a.getMoreResults();
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final Reader getNCharacterStream(String str) throws SQLException {
        try {
            k();
            return this.f10038a.getNCharacterStream(str);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final NClob getNClob(int i11) throws SQLException {
        try {
            k();
            return this.f10038a.getNClob(i11);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final String getNString(int i11) throws SQLException {
        try {
            k();
            return this.f10038a.getNString(i11);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final Object getObject(String str) throws SQLException {
        try {
            k();
            return this.f10038a.getObject(str);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final Ref getRef(int i11) throws SQLException {
        try {
            k();
            return this.f10038a.getRef(i11);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final RowId getRowId(int i11) throws SQLException {
        try {
            k();
            return this.f10038a.getRowId(i11);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final SQLXML getSQLXML(int i11) throws SQLException {
        try {
            k();
            return this.f10038a.getSQLXML(i11);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final short getShort(String str) throws SQLException {
        try {
            k();
            return this.f10038a.getShort(str);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final String getString(int i11) throws SQLException {
        try {
            k();
            return this.f10038a.getString(i11);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final Time getTime(String str, Calendar calendar) throws SQLException {
        try {
            k();
            return this.f10038a.getTime(str, calendar);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final Timestamp getTimestamp(String str, Calendar calendar) throws SQLException {
        try {
            k();
            return this.f10038a.getTimestamp(str, calendar);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final URL getURL(int i11) throws SQLException {
        try {
            k();
            return this.f10038a.getURL(i11);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final void registerOutParameter(String str, int i11) throws SQLException {
        try {
            k();
            this.f10038a.registerOutParameter(str, i11);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final void setAsciiStream(String str, InputStream inputStream, int i11) throws SQLException {
        try {
            k();
            this.f10038a.setAsciiStream(str, inputStream, i11);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setBigDecimal(int i11, BigDecimal bigDecimal) throws SQLException {
        try {
            k();
            this.f10038a.setBigDecimal(i11, bigDecimal);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final void setBinaryStream(String str, InputStream inputStream, int i11) throws SQLException {
        try {
            k();
            this.f10038a.setBinaryStream(str, inputStream, i11);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final void setBlob(String str, Blob blob) throws SQLException {
        try {
            k();
            this.f10038a.setBlob(str, blob);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setBoolean(int i11, boolean z11) throws SQLException {
        try {
            k();
            this.f10038a.setBoolean(i11, z11);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setByte(int i11, byte b11) throws SQLException {
        try {
            k();
            this.f10038a.setByte(i11, b11);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setBytes(int i11, byte[] bArr) throws SQLException {
        try {
            k();
            this.f10038a.setBytes(i11, bArr);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final void setCharacterStream(String str, Reader reader, long j11) throws SQLException {
        try {
            k();
            this.f10038a.setCharacterStream(str, reader, j11);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final void setClob(String str, Clob clob) throws SQLException {
        try {
            k();
            this.f10038a.setClob(str, clob);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final void setDate(String str, Date date) throws SQLException {
        try {
            k();
            this.f10038a.setDate(str, date);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setDouble(int i11, double d11) throws SQLException {
        try {
            k();
            this.f10038a.setDouble(i11, d11);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setFloat(int i11, float f11) throws SQLException {
        try {
            k();
            this.f10038a.setFloat(i11, f11);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setInt(int i11, int i12) throws SQLException {
        try {
            k();
            this.f10038a.setInt(i11, i12);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setLong(int i11, long j11) throws SQLException {
        try {
            k();
            this.f10038a.setLong(i11, j11);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final void setNCharacterStream(String str, Reader reader, long j11) throws SQLException {
        try {
            k();
            this.f10038a.setNCharacterStream(str, reader, j11);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final void setNClob(String str, NClob nClob) throws SQLException {
        try {
            k();
            this.f10038a.setNClob(str, nClob);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setNString(int i11, String str) throws SQLException {
        try {
            k();
            this.f10038a.setNString(i11, str);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final void setNull(String str, int i11) throws SQLException {
        try {
            k();
            this.f10038a.setNull(str, i11);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final void setObject(String str, Object obj) throws SQLException {
        try {
            k();
            this.f10038a.setObject(str, obj);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setRowId(int i11, RowId rowId) throws SQLException {
        try {
            k();
            this.f10038a.setRowId(i11, rowId);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setSQLXML(int i11, SQLXML sqlxml) throws SQLException {
        try {
            k();
            this.f10038a.setSQLXML(i11, sqlxml);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setShort(int i11, short s11) throws SQLException {
        try {
            k();
            this.f10038a.setShort(i11, s11);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setString(int i11, String str) throws SQLException {
        try {
            k();
            this.f10038a.setString(i11, str);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final void setTime(String str, Time time, Calendar calendar) throws SQLException {
        try {
            k();
            this.f10038a.setTime(str, time, calendar);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final void setTimestamp(String str, Timestamp timestamp) throws SQLException {
        try {
            k();
            this.f10038a.setTimestamp(str, timestamp);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setURL(int i11, URL url) throws SQLException {
        try {
            k();
            this.f10038a.setURL(i11, url);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Statement
    public final ResultSet executeQuery(String str) throws SQLException {
        try {
            k();
            ResultSet resultSetExecuteQuery = this.f10038a.executeQuery(str);
            if (resultSetExecuteQuery == null) {
                return null;
            }
            this.f10039b.y(this.f10038a, resultSetExecuteQuery);
            t tVar = new t(resultSetExecuteQuery, this.f10039b, this.f10038a, this);
            synchronized (this.f10043f) {
                this.f10043f.add(tVar);
            }
            return tVar;
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Statement
    public final boolean execute(String str) throws SQLException {
        try {
            k();
            return this.f10038a.execute(str);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Statement
    public final int executeUpdate(String str, int[] iArr) throws SQLException {
        try {
            k();
            return this.f10038a.executeUpdate(str, iArr);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final BigDecimal getBigDecimal(int i11, int i12) throws SQLException {
        try {
            k();
            return this.f10038a.getBigDecimal(i11, i12);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final Date getDate(String str) throws SQLException {
        try {
            k();
            return this.f10038a.getDate(str);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final Object getObject(int i11, Map map) throws SQLException {
        try {
            k();
            return this.f10038a.getObject(i11, (Map<String, Class<?>>) map);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final Time getTime(int i11) throws SQLException {
        try {
            k();
            return this.f10038a.getTime(i11);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final Timestamp getTimestamp(int i11) throws SQLException {
        try {
            k();
            return this.f10038a.getTimestamp(i11);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final void registerOutParameter(String str, int i11, int i12) throws SQLException {
        try {
            k();
            this.f10038a.registerOutParameter(str, i11, i12);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final void setAsciiStream(String str, InputStream inputStream) throws SQLException {
        try {
            k();
            this.f10038a.setAsciiStream(str, inputStream);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final void setBinaryStream(String str, InputStream inputStream, long j11) throws SQLException {
        try {
            k();
            this.f10038a.setBinaryStream(str, inputStream, j11);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final void setBlob(String str, InputStream inputStream, long j11) throws SQLException {
        try {
            k();
            this.f10038a.setBlob(str, inputStream, j11);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final void setCharacterStream(String str, Reader reader, int i11) throws SQLException {
        try {
            k();
            this.f10038a.setCharacterStream(str, reader, i11);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final void setClob(String str, Reader reader) throws SQLException {
        try {
            k();
            this.f10038a.setClob(str, reader);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setDate(int i11, Date date) throws SQLException {
        try {
            k();
            this.f10038a.setDate(i11, date);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setNCharacterStream(int i11, Reader reader, long j11) throws SQLException {
        try {
            k();
            this.f10038a.setNCharacterStream(i11, reader, j11);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final void setNClob(String str, Reader reader) throws SQLException {
        try {
            k();
            this.f10038a.setNClob(str, reader);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setNull(int i11, int i12, String str) throws SQLException {
        try {
            k();
            this.f10038a.setNull(i11, i12, str);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final void setObject(String str, Object obj, int i11) throws SQLException {
        try {
            k();
            this.f10038a.setObject(str, obj, i11);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setTime(int i11, Time time) throws SQLException {
        try {
            k();
            this.f10038a.setTime(i11, time);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setTimestamp(int i11, Timestamp timestamp) throws SQLException {
        try {
            k();
            this.f10038a.setTimestamp(i11, timestamp);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    /* JADX INFO: compiled from: NewProxyCallableStatement.java */
    class a implements ConnectionEventListener {
        a() {
        }

        @Override // javax.sql.ConnectionEventListener
        public void connectionClosed(ConnectionEvent connectionEvent) {
            p.this.e();
        }

        @Override // javax.sql.ConnectionEventListener
        public void connectionErrorOccurred(ConnectionEvent connectionEvent) {
        }
    }

    @Override // java.sql.Statement
    public final boolean execute(String str, String[] strArr) throws SQLException {
        try {
            k();
            return this.f10038a.execute(str, strArr);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Statement
    public final int executeUpdate(String str, int i11) throws SQLException {
        try {
            k();
            return this.f10038a.executeUpdate(str, i11);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final Date getDate(int i11, Calendar calendar) throws SQLException {
        try {
            k();
            return this.f10038a.getDate(i11, calendar);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final Object getObject(String str, Map map) throws SQLException {
        try {
            k();
            return this.f10038a.getObject(str, (Map<String, Class<?>>) map);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final Time getTime(String str) throws SQLException {
        try {
            k();
            return this.f10038a.getTime(str);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final Timestamp getTimestamp(int i11, Calendar calendar) throws SQLException {
        try {
            k();
            return this.f10038a.getTimestamp(i11, calendar);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final void registerOutParameter(String str, int i11, String str2) throws SQLException {
        try {
            k();
            this.f10038a.registerOutParameter(str, i11, str2);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setAsciiStream(int i11, InputStream inputStream) throws SQLException {
        try {
            k();
            this.f10038a.setAsciiStream(i11, inputStream);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setBinaryStream(int i11, InputStream inputStream) throws SQLException {
        try {
            k();
            this.f10038a.setBinaryStream(i11, inputStream);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setBlob(int i11, Blob blob) throws SQLException {
        try {
            k();
            this.f10038a.setBlob(i11, blob);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setCharacterStream(int i11, Reader reader, int i12) throws SQLException {
        try {
            k();
            this.f10038a.setCharacterStream(i11, reader, i12);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setClob(int i11, Clob clob) throws SQLException {
        try {
            k();
            this.f10038a.setClob(i11, clob);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setDate(int i11, Date date, Calendar calendar) throws SQLException {
        try {
            k();
            this.f10038a.setDate(i11, date, calendar);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setNCharacterStream(int i11, Reader reader) throws SQLException {
        try {
            k();
            this.f10038a.setNCharacterStream(i11, reader);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setNClob(int i11, Reader reader) throws SQLException {
        try {
            k();
            this.f10038a.setNClob(i11, reader);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setNull(int i11, int i12) throws SQLException {
        try {
            k();
            this.f10038a.setNull(i11, i12);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setObject(int i11, Object obj, int i12, int i13) throws SQLException {
        try {
            k();
            this.f10038a.setObject(i11, obj, i12, i13);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setTime(int i11, Time time, Calendar calendar) throws SQLException {
        try {
            k();
            this.f10038a.setTime(i11, time, calendar);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setTimestamp(int i11, Timestamp timestamp, Calendar calendar) throws SQLException {
        try {
            k();
            this.f10038a.setTimestamp(i11, timestamp, calendar);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Statement
    public final boolean execute(String str, int i11) throws SQLException {
        try {
            k();
            return this.f10038a.execute(str, i11);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.Statement
    public final int executeUpdate(String str) throws SQLException {
        try {
            k();
            return this.f10038a.executeUpdate(str);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final void registerOutParameter(int i11, int i12) throws SQLException {
        try {
            k();
            this.f10038a.registerOutParameter(i11, i12);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setAsciiStream(int i11, InputStream inputStream, long j11) throws SQLException {
        try {
            k();
            this.f10038a.setAsciiStream(i11, inputStream, j11);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setBinaryStream(int i11, InputStream inputStream, long j11) throws SQLException {
        try {
            k();
            this.f10038a.setBinaryStream(i11, inputStream, j11);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setBlob(int i11, InputStream inputStream, long j11) throws SQLException {
        try {
            k();
            this.f10038a.setBlob(i11, inputStream, j11);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setCharacterStream(int i11, Reader reader) throws SQLException {
        try {
            k();
            this.f10038a.setCharacterStream(i11, reader);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setClob(int i11, Reader reader) throws SQLException {
        try {
            k();
            this.f10038a.setClob(i11, reader);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setNClob(int i11, NClob nClob) throws SQLException {
        try {
            k();
            this.f10038a.setNClob(i11, nClob);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setObject(int i11, Object obj) throws SQLException {
        try {
            k();
            this.f10038a.setObject(i11, obj);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.CallableStatement
    public final void registerOutParameter(int i11, int i12, int i13) throws SQLException {
        try {
            k();
            this.f10038a.registerOutParameter(i11, i12, i13);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setAsciiStream(int i11, InputStream inputStream, int i12) throws SQLException {
        try {
            k();
            this.f10038a.setAsciiStream(i11, inputStream, i12);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setBinaryStream(int i11, InputStream inputStream, int i12) throws SQLException {
        try {
            k();
            this.f10038a.setBinaryStream(i11, inputStream, i12);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setBlob(int i11, InputStream inputStream) throws SQLException {
        try {
            k();
            this.f10038a.setBlob(i11, inputStream);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setCharacterStream(int i11, Reader reader, long j11) throws SQLException {
        try {
            k();
            this.f10038a.setCharacterStream(i11, reader, j11);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setClob(int i11, Reader reader, long j11) throws SQLException {
        try {
            k();
            this.f10038a.setClob(i11, reader, j11);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setNClob(int i11, Reader reader, long j11) throws SQLException {
        try {
            k();
            this.f10038a.setNClob(i11, reader, j11);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.PreparedStatement
    public final void setObject(int i11, Object obj, int i12) throws SQLException {
        try {
            k();
            this.f10038a.setObject(i11, obj, i12);
        } catch (NullPointerException e11) {
            if (g()) {
                throw n6.a.c("You can't operate on a closed Statement!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!g()) {
                throw this.f10039b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }
}
