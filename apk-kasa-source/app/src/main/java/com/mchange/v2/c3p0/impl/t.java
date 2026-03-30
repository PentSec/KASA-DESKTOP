package com.mchange.v2.c3p0.impl;

import java.io.InputStream;
import java.io.Reader;
import java.math.BigDecimal;
import java.net.URL;
import java.sql.Array;
import java.sql.Blob;
import java.sql.Clob;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.Date;
import java.sql.NClob;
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
import java.util.Map;
import javax.sql.ConnectionEvent;
import javax.sql.ConnectionEventListener;

/* JADX INFO: compiled from: NewProxyResultSet.java */
/* JADX INFO: loaded from: classes3.dex */
public final class t implements ResultSet {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final i6.g f10066g = i6.d.f("com.mchange.v2.c3p0.impl.NewProxyResultSet");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected ResultSet f10067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    volatile o f10068b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ConnectionEventListener f10069c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    Object f10070d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Object f10071e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    q f10072f;

    t(ResultSet resultSet) {
        this.f10069c = new a();
        a(resultSet);
    }

    private void a(ResultSet resultSet) {
        this.f10067a = resultSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        this.f10068b.removeConnectionEventListener(this.f10069c);
        this.f10068b = null;
    }

    private boolean g(Class cls) {
        return ResultSet.class == cls || cls.isAssignableFrom(this.f10067a.getClass());
    }

    private boolean i(Class cls) {
        return cls.isAssignableFrom(t.class);
    }

    @Override // java.sql.ResultSet
    public final boolean absolute(int i11) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.absolute(i11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10068b.u(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void afterLast() throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.afterLast();
        } catch (NullPointerException e11) {
            if (!e()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void beforeFirst() throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.beforeFirst();
        } catch (NullPointerException e11) {
            if (!e()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    void c(o oVar) {
        this.f10068b = oVar;
        oVar.addConnectionEventListener(this.f10069c);
    }

    @Override // java.sql.ResultSet
    public final void cancelRowUpdates() throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.cancelRowUpdates();
        } catch (NullPointerException e11) {
            if (!e()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void clearWarnings() throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.clearWarnings();
        } catch (NullPointerException e11) {
            if (!e()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet, java.lang.AutoCloseable
    public final void close() throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            if (e()) {
                return;
            }
            Object obj = this.f10070d;
            if (obj instanceof Statement) {
                this.f10068b.D((Statement) this.f10070d, this.f10067a);
            } else if (obj instanceof DatabaseMetaData) {
                this.f10068b.B(this.f10067a);
            } else {
                if (!(obj instanceof Connection)) {
                    throw new InternalError("Must be Statement or DatabaseMetaData -- Bad Creator: " + this.f10070d);
                }
                this.f10068b.C(this.f10067a);
            }
            Object obj2 = this.f10071e;
            if (obj2 instanceof x) {
                ((x) obj2).a(this);
            }
            d();
            this.f10067a.close();
            this.f10067a = null;
        } catch (NullPointerException e11) {
            if (!e()) {
                throw e11;
            }
            i6.g gVar = f10066g;
            i6.c cVar = i6.c.f77861f;
            if (gVar.f(cVar)) {
                gVar.h(cVar, this + ": close() called more than once.");
            }
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void deleteRow() throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.deleteRow();
        } catch (NullPointerException e11) {
            if (!e()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    boolean e() {
        return this.f10068b == null;
    }

    @Override // java.sql.ResultSet
    public final int findColumn(String str) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.findColumn(str);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10068b.u(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final boolean first() throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.first();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10068b.u(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final Array getArray(String str) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getArray(str);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10068b.u(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final InputStream getAsciiStream(int i11) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getAsciiStream(i11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10068b.u(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final BigDecimal getBigDecimal(String str) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getBigDecimal(str);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10068b.u(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final InputStream getBinaryStream(int i11) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getBinaryStream(i11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10068b.u(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final Blob getBlob(String str) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getBlob(str);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10068b.u(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final boolean getBoolean(int i11) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getBoolean(i11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10068b.u(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final byte getByte(String str) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getByte(str);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10068b.u(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final byte[] getBytes(int i11) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getBytes(i11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10068b.u(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final Reader getCharacterStream(int i11) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getCharacterStream(i11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10068b.u(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final Clob getClob(String str) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getClob(str);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10068b.u(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final int getConcurrency() throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getConcurrency();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10068b.u(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final String getCursorName() throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getCursorName();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10068b.u(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final Date getDate(int i11) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getDate(i11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10068b.u(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final double getDouble(String str) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getDouble(str);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10068b.u(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final int getFetchDirection() throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getFetchDirection();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10068b.u(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final int getFetchSize() throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getFetchSize();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10068b.u(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final float getFloat(String str) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getFloat(str);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10068b.u(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final int getHoldability() throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getHoldability();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10068b.u(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final int getInt(int i11) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getInt(i11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10068b.u(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final long getLong(String str) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getLong(str);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10068b.u(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final ResultSetMetaData getMetaData() throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getMetaData();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10068b.u(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final Reader getNCharacterStream(String str) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getNCharacterStream(str);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10068b.u(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final NClob getNClob(String str) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getNClob(str);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10068b.u(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final String getNString(int i11) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getNString(i11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10068b.u(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final Object getObject(int i11, Map map) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getObject(i11, (Map<String, Class<?>>) map);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10068b.u(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final Ref getRef(int i11) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getRef(i11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10068b.u(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final int getRow() throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getRow();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10068b.u(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final RowId getRowId(String str) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getRowId(str);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10068b.u(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final SQLXML getSQLXML(int i11) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getSQLXML(i11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10068b.u(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final short getShort(int i11) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getShort(i11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10068b.u(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final Statement getStatement() throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            Object obj = this.f10070d;
            if (obj instanceof Statement) {
                return (Statement) this.f10071e;
            }
            if (obj instanceof DatabaseMetaData) {
                return null;
            }
            throw new InternalError("Must be Statement or DatabaseMetaData -- Bad Creator: " + this.f10070d);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10068b.u(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final String getString(int i11) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getString(i11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10068b.u(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final Time getTime(String str) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getTime(str);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10068b.u(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final Timestamp getTimestamp(String str, Calendar calendar) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getTimestamp(str, calendar);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10068b.u(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final int getType() throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getType();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10068b.u(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final URL getURL(String str) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getURL(str);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10068b.u(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final InputStream getUnicodeStream(int i11) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getUnicodeStream(i11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10068b.u(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final SQLWarning getWarnings() throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getWarnings();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10068b.u(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void insertRow() throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.insertRow();
        } catch (NullPointerException e11) {
            if (!e()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final boolean isAfterLast() throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.isAfterLast();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10068b.u(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final boolean isBeforeFirst() throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.isBeforeFirst();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10068b.u(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final boolean isClosed() throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return e();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10068b.u(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final boolean isFirst() throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.isFirst();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10068b.u(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final boolean isLast() throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.isLast();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10068b.u(e12);
        }
    }

    @Override // java.sql.Wrapper
    public final boolean isWrapperFor(Class cls) throws SQLException {
        return g(cls) || i(cls);
    }

    @Override // java.sql.ResultSet
    public final boolean last() throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.last();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10068b.u(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void moveToCurrentRow() throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.moveToCurrentRow();
        } catch (NullPointerException e11) {
            if (!e()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void moveToInsertRow() throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.moveToInsertRow();
        } catch (NullPointerException e11) {
            if (!e()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final boolean next() throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.next();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10068b.u(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final boolean previous() throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.previous();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10068b.u(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void refreshRow() throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.refreshRow();
        } catch (NullPointerException e11) {
            if (!e()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final boolean relative(int i11) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.relative(i11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10068b.u(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final boolean rowDeleted() throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.rowDeleted();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10068b.u(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final boolean rowInserted() throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.rowInserted();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10068b.u(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final boolean rowUpdated() throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.rowUpdated();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10068b.u(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void setFetchDirection(int i11) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.setFetchDirection(i11);
        } catch (NullPointerException e11) {
            if (!e()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void setFetchSize(int i11) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.setFetchSize(i11);
        } catch (NullPointerException e11) {
            if (!e()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    public String toString() {
        return super.toString() + " [wrapping: " + this.f10067a + "]";
    }

    @Override // java.sql.Wrapper
    public final Object unwrap(Class cls) throws SQLException {
        if (g(cls)) {
            return this.f10067a.unwrap(cls);
        }
        if (i(cls)) {
            return this;
        }
        throw new SQLException(this + " is not a wrapper for or implementation of " + cls.getName());
    }

    @Override // java.sql.ResultSet
    public final void updateArray(int i11, Array array) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateArray(i11, array);
        } catch (NullPointerException e11) {
            if (!e()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateAsciiStream(int i11, InputStream inputStream) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateAsciiStream(i11, inputStream);
        } catch (NullPointerException e11) {
            if (!e()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateBigDecimal(int i11, BigDecimal bigDecimal) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateBigDecimal(i11, bigDecimal);
        } catch (NullPointerException e11) {
            if (!e()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateBinaryStream(int i11, InputStream inputStream, long j11) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateBinaryStream(i11, inputStream, j11);
        } catch (NullPointerException e11) {
            if (!e()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateBlob(String str, InputStream inputStream) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateBlob(str, inputStream);
        } catch (NullPointerException e11) {
            if (!e()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateBoolean(int i11, boolean z11) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateBoolean(i11, z11);
        } catch (NullPointerException e11) {
            if (!e()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateByte(int i11, byte b11) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateByte(i11, b11);
        } catch (NullPointerException e11) {
            if (!e()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateBytes(String str, byte[] bArr) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateBytes(str, bArr);
        } catch (NullPointerException e11) {
            if (!e()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateCharacterStream(String str, Reader reader) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateCharacterStream(str, reader);
        } catch (NullPointerException e11) {
            if (!e()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateClob(int i11, Clob clob) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateClob(i11, clob);
        } catch (NullPointerException e11) {
            if (!e()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateDate(int i11, Date date) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateDate(i11, date);
        } catch (NullPointerException e11) {
            if (!e()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateDouble(String str, double d11) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateDouble(str, d11);
        } catch (NullPointerException e11) {
            if (!e()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateFloat(String str, float f11) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateFloat(str, f11);
        } catch (NullPointerException e11) {
            if (!e()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateInt(int i11, int i12) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateInt(i11, i12);
        } catch (NullPointerException e11) {
            if (!e()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateLong(String str, long j11) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateLong(str, j11);
        } catch (NullPointerException e11) {
            if (!e()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateNCharacterStream(String str, Reader reader, long j11) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateNCharacterStream(str, reader, j11);
        } catch (NullPointerException e11) {
            if (!e()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateNClob(int i11, Reader reader) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateNClob(i11, reader);
        } catch (NullPointerException e11) {
            if (!e()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateNString(int i11, String str) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateNString(i11, str);
        } catch (NullPointerException e11) {
            if (!e()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateNull(String str) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateNull(str);
        } catch (NullPointerException e11) {
            if (!e()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateObject(String str, Object obj) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateObject(str, obj);
        } catch (NullPointerException e11) {
            if (!e()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateRef(String str, Ref ref) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateRef(str, ref);
        } catch (NullPointerException e11) {
            if (!e()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateRow() throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateRow();
        } catch (NullPointerException e11) {
            if (!e()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateRowId(int i11, RowId rowId) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateRowId(i11, rowId);
        } catch (NullPointerException e11) {
            if (!e()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateSQLXML(int i11, SQLXML sqlxml) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateSQLXML(i11, sqlxml);
        } catch (NullPointerException e11) {
            if (!e()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateShort(String str, short s11) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateShort(str, s11);
        } catch (NullPointerException e11) {
            if (!e()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateString(String str, String str2) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateString(str, str2);
        } catch (NullPointerException e11) {
            if (!e()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateTime(int i11, Time time) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateTime(i11, time);
        } catch (NullPointerException e11) {
            if (!e()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateTimestamp(String str, Timestamp timestamp) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateTimestamp(str, timestamp);
        } catch (NullPointerException e11) {
            if (!e()) {
                throw e11;
            }
            throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final boolean wasNull() throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.wasNull();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10068b.u(e12);
        }
    }

    t(ResultSet resultSet, o oVar) {
        this(resultSet);
        c(oVar);
    }

    t(ResultSet resultSet, o oVar, Object obj, Object obj2) {
        this(resultSet, oVar);
        this.f10070d = obj;
        this.f10071e = obj2;
        if (obj2 instanceof q) {
            this.f10072f = (q) obj2;
        }
    }

    @Override // java.sql.ResultSet
    public final Array getArray(int i11) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getArray(i11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final InputStream getAsciiStream(String str) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getAsciiStream(str);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final BigDecimal getBigDecimal(String str, int i11) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getBigDecimal(str, i11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final InputStream getBinaryStream(String str) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getBinaryStream(str);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final Blob getBlob(int i11) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getBlob(i11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final boolean getBoolean(String str) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getBoolean(str);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final byte getByte(int i11) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getByte(i11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final byte[] getBytes(String str) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getBytes(str);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final Reader getCharacterStream(String str) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getCharacterStream(str);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final Clob getClob(int i11) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getClob(i11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final Date getDate(String str) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getDate(str);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final double getDouble(int i11) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getDouble(i11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final float getFloat(int i11) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getFloat(i11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final int getInt(String str) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getInt(str);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final long getLong(int i11) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getLong(i11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final Reader getNCharacterStream(int i11) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getNCharacterStream(i11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final NClob getNClob(int i11) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getNClob(i11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final String getNString(String str) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getNString(str);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final Object getObject(String str) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getObject(str);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final Ref getRef(String str) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getRef(str);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final RowId getRowId(int i11) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getRowId(i11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final SQLXML getSQLXML(String str) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getSQLXML(str);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final short getShort(String str) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getShort(str);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final String getString(String str) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getString(str);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final Time getTime(String str, Calendar calendar) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getTime(str, calendar);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final Timestamp getTimestamp(int i11) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getTimestamp(i11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final URL getURL(int i11) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getURL(i11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final InputStream getUnicodeStream(String str) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getUnicodeStream(str);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateArray(String str, Array array) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateArray(str, array);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateAsciiStream(int i11, InputStream inputStream, int i12) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateAsciiStream(i11, inputStream, i12);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateBigDecimal(String str, BigDecimal bigDecimal) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateBigDecimal(str, bigDecimal);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateBinaryStream(String str, InputStream inputStream, long j11) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateBinaryStream(str, inputStream, j11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateBlob(int i11, InputStream inputStream) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateBlob(i11, inputStream);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateBoolean(String str, boolean z11) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateBoolean(str, z11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateByte(String str, byte b11) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateByte(str, b11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateBytes(int i11, byte[] bArr) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateBytes(i11, bArr);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateCharacterStream(String str, Reader reader, int i11) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateCharacterStream(str, reader, i11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateClob(String str, Clob clob) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateClob(str, clob);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateDate(String str, Date date) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateDate(str, date);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateDouble(int i11, double d11) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateDouble(i11, d11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateFloat(int i11, float f11) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateFloat(i11, f11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateInt(String str, int i11) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateInt(str, i11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateLong(int i11, long j11) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateLong(i11, j11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateNCharacterStream(String str, Reader reader) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateNCharacterStream(str, reader);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateNClob(String str, NClob nClob) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateNClob(str, nClob);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateNString(String str, String str2) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateNString(str, str2);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateNull(int i11) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateNull(i11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateObject(String str, Object obj, int i11) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateObject(str, obj, i11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateRef(int i11, Ref ref) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateRef(i11, ref);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateRowId(String str, RowId rowId) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateRowId(str, rowId);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateSQLXML(String str, SQLXML sqlxml) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateSQLXML(str, sqlxml);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateShort(int i11, short s11) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateShort(i11, s11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateString(int i11, String str) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateString(i11, str);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateTime(String str, Time time) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateTime(str, time);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateTimestamp(int i11, Timestamp timestamp) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateTimestamp(i11, timestamp);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final BigDecimal getBigDecimal(int i11) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getBigDecimal(i11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final Date getDate(int i11, Calendar calendar) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getDate(i11, calendar);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final Object getObject(int i11) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getObject(i11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final Time getTime(int i11, Calendar calendar) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getTime(i11, calendar);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final Timestamp getTimestamp(String str) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getTimestamp(str);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateAsciiStream(String str, InputStream inputStream, int i11) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateAsciiStream(str, inputStream, i11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateBinaryStream(int i11, InputStream inputStream) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateBinaryStream(i11, inputStream);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateBlob(String str, Blob blob) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateBlob(str, blob);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateCharacterStream(int i11, Reader reader, long j11) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateCharacterStream(i11, reader, j11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateClob(String str, Reader reader, long j11) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateClob(str, reader, j11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateNCharacterStream(int i11, Reader reader, long j11) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateNCharacterStream(i11, reader, j11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateNClob(String str, Reader reader) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateNClob(str, reader);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateObject(int i11, Object obj) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateObject(i11, obj);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    /* JADX INFO: compiled from: NewProxyResultSet.java */
    class a implements ConnectionEventListener {
        a() {
        }

        @Override // javax.sql.ConnectionEventListener
        public void connectionClosed(ConnectionEvent connectionEvent) {
            t.this.d();
        }

        @Override // javax.sql.ConnectionEventListener
        public void connectionErrorOccurred(ConnectionEvent connectionEvent) {
        }
    }

    @Override // java.sql.ResultSet
    public final BigDecimal getBigDecimal(int i11, int i12) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getBigDecimal(i11, i12);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final Date getDate(String str, Calendar calendar) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getDate(str, calendar);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final Object getObject(String str, Map map) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getObject(str, (Map<String, Class<?>>) map);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final Time getTime(int i11) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getTime(i11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final Timestamp getTimestamp(int i11, Calendar calendar) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            return this.f10067a.getTimestamp(i11, calendar);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateAsciiStream(String str, InputStream inputStream) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateAsciiStream(str, inputStream);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateBinaryStream(String str, InputStream inputStream) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateBinaryStream(str, inputStream);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateBlob(int i11, Blob blob) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateBlob(i11, blob);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateCharacterStream(int i11, Reader reader, int i12) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateCharacterStream(i11, reader, i12);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateClob(String str, Reader reader) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateClob(str, reader);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateNCharacterStream(int i11, Reader reader) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateNCharacterStream(i11, reader);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateNClob(int i11, NClob nClob) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateNClob(i11, nClob);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateObject(int i11, Object obj, int i12) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateObject(i11, obj, i12);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateAsciiStream(int i11, InputStream inputStream, long j11) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateAsciiStream(i11, inputStream, j11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateBinaryStream(int i11, InputStream inputStream, int i12) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateBinaryStream(i11, inputStream, i12);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateBlob(String str, InputStream inputStream, long j11) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateBlob(str, inputStream, j11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateCharacterStream(int i11, Reader reader) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateCharacterStream(i11, reader);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateClob(int i11, Reader reader) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateClob(i11, reader);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateNClob(String str, Reader reader, long j11) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateNClob(str, reader, j11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateAsciiStream(String str, InputStream inputStream, long j11) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateAsciiStream(str, inputStream, j11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateBinaryStream(String str, InputStream inputStream, int i11) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateBinaryStream(str, inputStream, i11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateBlob(int i11, InputStream inputStream, long j11) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateBlob(i11, inputStream, j11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateCharacterStream(String str, Reader reader, long j11) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateCharacterStream(str, reader, j11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateClob(int i11, Reader reader, long j11) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateClob(i11, reader, j11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.ResultSet
    public final void updateNClob(int i11, Reader reader, long j11) throws SQLException {
        try {
            q qVar = this.f10072f;
            if (qVar != null) {
                qVar.j();
            }
            this.f10067a.updateNClob(i11, reader, j11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed ResultSet!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10068b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }
}
