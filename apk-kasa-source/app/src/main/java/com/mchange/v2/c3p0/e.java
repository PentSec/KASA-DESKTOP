package com.mchange.v2.c3p0;

import com.mchange.v2.c3p0.impl.n;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.beans.VetoableChangeListener;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Hashtable;
import javax.naming.InitialContext;
import javax.naming.Name;
import javax.naming.NamingException;
import javax.sql.DataSource;

/* JADX INFO: compiled from: JndiRefForwardingDataSource.java */
/* JADX INFO: loaded from: classes3.dex */
final class e extends n implements DataSource {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final i6.g f9828o = i6.d.e(e.class);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    transient DataSource f9829k;

    /* JADX INFO: compiled from: JndiRefForwardingDataSource.java */
    class a implements VetoableChangeListener {
        a() {
        }
    }

    /* JADX INFO: compiled from: JndiRefForwardingDataSource.java */
    class b implements PropertyChangeListener {
        b() {
        }

        @Override // java.beans.PropertyChangeListener
        public void propertyChange(PropertyChangeEvent propertyChangeEvent) {
            e.this.f9829k = null;
        }
    }

    public e() {
        this(true);
    }

    private DataSource c() throws SQLException {
        Object jndiName = getJndiName();
        Hashtable jndiEnv = getJndiEnv();
        try {
            InitialContext initialContext = jndiEnv != null ? new InitialContext(jndiEnv) : new InitialContext();
            if (jndiName instanceof String) {
                return (DataSource) initialContext.lookup((String) jndiName);
            }
            if (jndiName instanceof Name) {
                return (DataSource) initialContext.lookup((Name) jndiName);
            }
            throw new SQLException("Could not find ConnectionPoolDataSource with JNDI name: " + jndiName);
        } catch (NamingException e11) {
            i6.g gVar = f9828o;
            i6.c cVar = i6.c.f77867l;
            if (gVar.f(cVar)) {
                gVar.i(cVar, "An Exception occurred while trying to look up a target DataSource via JNDI!", e11);
            }
            throw n6.a.d(e11);
        }
    }

    private synchronized DataSource d() throws SQLException {
        DataSource dataSource = this.f9829k;
        if (dataSource != null) {
            return dataSource;
        }
        DataSource dataSourceC = c();
        if (a()) {
            this.f9829k = dataSourceC;
        }
        return dataSourceC;
    }

    private void e() {
        addVetoableChangeListener(new a());
        addPropertyChangeListener(new b());
    }

    @Override // javax.sql.DataSource
    public Connection getConnection() throws SQLException {
        return d().getConnection();
    }

    @Override // javax.sql.CommonDataSource
    public PrintWriter getLogWriter() throws SQLException {
        return d().getLogWriter();
    }

    @Override // javax.sql.CommonDataSource
    public int getLoginTimeout() throws SQLException {
        return d().getLoginTimeout();
    }

    @Override // java.sql.Wrapper
    public boolean isWrapperFor(Class<?> cls) throws SQLException {
        return false;
    }

    @Override // javax.sql.CommonDataSource
    public void setLogWriter(PrintWriter printWriter) throws SQLException {
        d().setLogWriter(printWriter);
    }

    @Override // javax.sql.CommonDataSource
    public void setLoginTimeout(int i11) throws SQLException {
        d().setLoginTimeout(i11);
    }

    @Override // java.sql.Wrapper
    public <T> T unwrap(Class<T> cls) throws SQLException {
        throw new SQLException(this + " is not a Wrapper for " + cls.getName());
    }

    public e(boolean z11) {
        super(z11);
        e();
    }

    @Override // javax.sql.DataSource
    public Connection getConnection(String str, String str2) throws SQLException {
        return d().getConnection(str, str2);
    }
}
