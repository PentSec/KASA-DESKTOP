package com.mchange.v2.c3p0;

import com.mchange.v2.c3p0.impl.a0;
import com.mchange.v2.c3p0.impl.o;
import java.beans.VetoableChangeListener;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Map;
import javax.sql.ConnectionPoolDataSource;
import javax.sql.DataSource;
import javax.sql.PooledConnection;

/* JADX INFO: compiled from: WrapperConnectionPoolDataSource.java */
/* JADX INFO: loaded from: classes3.dex */
public final class h extends a0 implements ConnectionPoolDataSource {

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    static final i6.g f9833p2 = i6.d.e(h.class);

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    ConnectionTester f9834b2;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    Map f9835i2;

    /* JADX INFO: compiled from: WrapperConnectionPoolDataSource.java */
    class a implements VetoableChangeListener {
        a() {
        }
    }

    public h(boolean z11) {
        super(z11);
        this.f9834b2 = b.e();
        i();
        try {
            this.f9835i2 = com.mchange.v2.c3p0.impl.e.e(getUserOverridesAsString());
        } catch (Exception e11) {
            i6.g gVar = f9833p2;
            i6.c cVar = i6.c.f77867l;
            if (gVar.f(cVar)) {
                gVar.i(cVar, "Failed to parse stringified userOverrides. " + getUserOverridesAsString(), e11);
            }
        }
    }

    private String e(String str) {
        if (str == null) {
            return getPreferredTestQuery();
        }
        String str2 = (String) b6.c.f("preferredTestQuery", str, this.f9835i2);
        return str2 == null ? getPreferredTestQuery() : str2;
    }

    private boolean f(String str) {
        if (str == null) {
            return isAutoCommitOnClose();
        }
        Boolean boolB = b6.c.b("autoCommitOnClose", str, this.f9835i2);
        return boolB == null ? isAutoCommitOnClose() : boolB.booleanValue();
    }

    private boolean g(String str) {
        if (str == null) {
            return isForceIgnoreUnresolvedTransactions();
        }
        Boolean boolB = b6.c.b("forceIgnoreUnresolvedTransactions", str, this.f9835i2);
        return boolB == null ? isForceIgnoreUnresolvedTransactions() : boolB.booleanValue();
    }

    private boolean h(String str) {
        if (str == null) {
            return isUsesTraditionalReflectiveProxies();
        }
        Boolean boolB = b6.c.b("usesTraditionalReflectiveProxies", str, this.f9835i2);
        return boolB == null ? isUsesTraditionalReflectiveProxies() : boolB.booleanValue();
    }

    private void i() {
        addVetoableChangeListener(new a());
    }

    @Override // com.mchange.v2.c3p0.impl.a0
    protected PooledConnection b(c cVar, String str) throws SQLException {
        DataSource dataSourceA = a();
        if (dataSourceA == null) {
            throw new SQLException("No standard DataSource has been set beneath this wrapper! [ nestedDataSource == null ]");
        }
        try {
            Connection connection = dataSourceA.getConnection();
            if (connection != null) {
                return h(getUser()) ? new com.mchange.v2.c3p0.impl.g(connection, this.f9834b2, f(getUser()), g(getUser()), cVar, str) : new o(connection, this.f9834b2, f(getUser()), g(getUser()), e(getUser()), cVar, str);
            }
            throw new SQLException("An (unpooled) DataSource returned null from its getConnection() method! DataSource: " + a());
        } catch (RuntimeException e11) {
            com.mchange.v1.db.sql.a.a(null);
            throw e11;
        } catch (SQLException e12) {
            com.mchange.v1.db.sql.a.a(null);
            throw e12;
        }
    }

    @Override // com.mchange.v2.c3p0.impl.a0
    protected PooledConnection c(String str, String str2, c cVar, String str3) throws SQLException {
        DataSource dataSourceA = a();
        if (dataSourceA == null) {
            throw new SQLException("No standard DataSource has been set beneath this wrapper! [ nestedDataSource == null ]");
        }
        try {
            Connection connection = dataSourceA.getConnection(str, str2);
            if (connection != null) {
                return h(str) ? new com.mchange.v2.c3p0.impl.g(connection, this.f9834b2, f(str), g(str), cVar, str3) : new o(connection, this.f9834b2, f(str), g(str), e(str), cVar, str3);
            }
            throw new SQLException("An (unpooled) DataSource returned null from its getConnection() method! DataSource: " + a());
        } catch (RuntimeException e11) {
            com.mchange.v1.db.sql.a.a(null);
            throw e11;
        } catch (SQLException e12) {
            com.mchange.v1.db.sql.a.a(null);
            throw e12;
        }
    }

    @Override // com.mchange.v2.c3p0.impl.a0
    protected String extraToStringInfo() {
        if (this.f9835i2 == null) {
            return null;
        }
        return "; userOverrides: " + this.f9835i2.toString();
    }

    @Override // javax.sql.CommonDataSource
    public PrintWriter getLogWriter() throws SQLException {
        return a().getLogWriter();
    }

    @Override // javax.sql.CommonDataSource
    public int getLoginTimeout() throws SQLException {
        return a().getLoginTimeout();
    }

    @Override // javax.sql.ConnectionPoolDataSource
    public PooledConnection getPooledConnection() throws SQLException {
        return b(null, null);
    }

    public String getUser() {
        try {
            return com.mchange.v2.c3p0.impl.e.d(a()).getUser();
        } catch (SQLException e11) {
            i6.g gVar = f9833p2;
            i6.c cVar = i6.c.f77867l;
            if (!gVar.f(cVar)) {
                return null;
            }
            gVar.i(cVar, "An Exception occurred while trying to find the 'user' property from our nested DataSource. Defaulting to no specified username.", e11);
            return null;
        }
    }

    public Map getUserOverrides() {
        return this.f9835i2;
    }

    @Override // javax.sql.CommonDataSource
    public void setLogWriter(PrintWriter printWriter) throws SQLException {
        a().setLogWriter(printWriter);
    }

    @Override // javax.sql.CommonDataSource
    public void setLoginTimeout(int i11) throws SQLException {
        a().setLoginTimeout(i11);
    }

    @Override // com.mchange.v2.c3p0.impl.a0
    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(super.toString());
        return stringBuffer.toString();
    }

    @Override // javax.sql.ConnectionPoolDataSource
    public PooledConnection getPooledConnection(String str, String str2) throws SQLException {
        return c(str, str2, null, null);
    }

    public h() {
        this(true);
    }
}
