package com.mchange.v2.c3p0;

import com.mchange.v2.c3p0.impl.k;
import java.beans.IntrospectionException;
import java.beans.PropertyVetoException;
import java.io.PrintWriter;
import java.io.Serializable;
import java.sql.SQLException;
import java.sql.SQLFeatureNotSupportedException;
import java.util.Arrays;
import java.util.Collection;
import java.util.Hashtable;
import java.util.logging.Logger;
import javax.naming.NamingException;
import javax.naming.Reference;
import javax.naming.Referenceable;
import javax.sql.ConnectionPoolDataSource;
import javax.sql.PooledConnection;
import org.simpleframework.xml.strategy.Name;

/* JADX INFO: loaded from: classes3.dex */
public final class JndiRefConnectionPoolDataSource extends k implements ConnectionPoolDataSource, Serializable, Referenceable {
    static final com.mchange.v2.naming.b referenceMaker;
    String identityToken;
    e jrfds;
    h wcpds;
    static final i6.g logger = i6.d.e(JndiRefConnectionPoolDataSource.class);
    static final Collection IGNORE_PROPS = Arrays.asList(Name.REFER, "pooledConnection");

    static {
        com.mchange.v2.naming.b bVar = new com.mchange.v2.naming.b();
        referenceMaker = bVar;
        bVar.c(com.mchange.v2.c3p0.impl.f.class.getName());
        bVar.a("acquireIncrement");
        bVar.a("acquireRetryAttempts");
        bVar.a("acquireRetryDelay");
        bVar.a("autoCommitOnClose");
        bVar.a("automaticTestTable");
        bVar.a("checkoutTimeout");
        bVar.a("connectionTesterClassName");
        bVar.a("factoryClassLocation");
        bVar.a("forceIgnoreUnresolvedTransactions");
        bVar.a("idleConnectionTestPeriod");
        bVar.a("identityToken");
        bVar.a("initialPoolSize");
        bVar.a("jndiEnv");
        bVar.a("jndiLookupCaching");
        bVar.a("jndiName");
        bVar.a("maxIdleTime");
        bVar.a("maxPoolSize");
        bVar.a("maxStatements");
        bVar.a("maxStatementsPerConnection");
        bVar.a("minPoolSize");
        bVar.a("preferredTestQuery");
        bVar.a("propertyCycle");
        bVar.a("testConnectionOnCheckin");
        bVar.a("testConnectionOnCheckout");
        bVar.a("usesTraditionalReflectiveProxies");
    }

    public JndiRefConnectionPoolDataSource() {
        this(true);
    }

    public int getAcquireIncrement() {
        return this.wcpds.getAcquireIncrement();
    }

    public int getAcquireRetryAttempts() {
        return this.wcpds.getAcquireRetryAttempts();
    }

    public int getAcquireRetryDelay() {
        return this.wcpds.getAcquireRetryDelay();
    }

    public String getAutomaticTestTable() {
        return this.wcpds.getAutomaticTestTable();
    }

    public int getCheckoutTimeout() {
        return this.wcpds.getCheckoutTimeout();
    }

    public String getConnectionTesterClassName() {
        return this.wcpds.getConnectionTesterClassName();
    }

    public String getFactoryClassLocation() {
        return this.jrfds.getFactoryClassLocation();
    }

    @Override // com.mchange.v2.c3p0.impl.l
    public String getIdentityToken() {
        return this.identityToken;
    }

    public int getIdleConnectionTestPeriod() {
        return this.wcpds.getIdleConnectionTestPeriod();
    }

    public int getInitialPoolSize() {
        return this.wcpds.getInitialPoolSize();
    }

    public Hashtable getJndiEnv() {
        return this.jrfds.getJndiEnv();
    }

    public Object getJndiName() {
        return this.jrfds.getJndiName();
    }

    @Override // javax.sql.CommonDataSource
    public PrintWriter getLogWriter() throws SQLException {
        return this.wcpds.getLogWriter();
    }

    @Override // javax.sql.CommonDataSource
    public int getLoginTimeout() throws SQLException {
        return this.wcpds.getLoginTimeout();
    }

    public int getMaxIdleTime() {
        return this.wcpds.getMaxIdleTime();
    }

    public int getMaxPoolSize() {
        return this.wcpds.getMaxPoolSize();
    }

    public int getMaxStatements() {
        return this.wcpds.getMaxStatements();
    }

    public int getMaxStatementsPerConnection() {
        return this.wcpds.getMaxStatementsPerConnection();
    }

    public int getMinPoolSize() {
        return this.wcpds.getMinPoolSize();
    }

    @Override // javax.sql.CommonDataSource
    public Logger getParentLogger() throws SQLFeatureNotSupportedException {
        throw new SQLFeatureNotSupportedException("javax.sql.DataSource.getParentLogger() is not currently supported by " + JndiRefConnectionPoolDataSource.class.getName());
    }

    @Override // javax.sql.ConnectionPoolDataSource
    public PooledConnection getPooledConnection() throws SQLException {
        return this.wcpds.getPooledConnection();
    }

    public String getPreferredTestQuery() {
        return this.wcpds.getPreferredTestQuery();
    }

    public int getPropertyCycle() {
        return this.wcpds.getPropertyCycle();
    }

    public Reference getReference() throws NamingException {
        return referenceMaker.b(this);
    }

    public boolean isAutoCommitOnClose() {
        return this.wcpds.isAutoCommitOnClose();
    }

    public boolean isBreakAfterAcquireFailure() {
        return this.wcpds.isBreakAfterAcquireFailure();
    }

    public boolean isForceIgnoreUnresolvedTransactions() {
        return this.wcpds.isForceIgnoreUnresolvedTransactions();
    }

    public boolean isJndiLookupCaching() {
        return this.jrfds.a();
    }

    public boolean isTestConnectionOnCheckin() {
        return this.wcpds.isTestConnectionOnCheckin();
    }

    public boolean isTestConnectionOnCheckout() {
        return this.wcpds.isTestConnectionOnCheckout();
    }

    public boolean isUsesTraditionalReflectiveProxies() {
        return this.wcpds.isUsesTraditionalReflectiveProxies();
    }

    public void setAcquireIncrement(int i11) {
        this.wcpds.setAcquireIncrement(i11);
    }

    public void setAcquireRetryAttempts(int i11) {
        this.wcpds.setAcquireRetryAttempts(i11);
    }

    public void setAcquireRetryDelay(int i11) {
        this.wcpds.setAcquireRetryDelay(i11);
    }

    public void setAutoCommitOnClose(boolean z11) {
        this.wcpds.setAutoCommitOnClose(z11);
    }

    public void setAutomaticTestTable(String str) {
        this.wcpds.setAutomaticTestTable(str);
    }

    public void setBreakAfterAcquireFailure(boolean z11) {
        this.wcpds.setBreakAfterAcquireFailure(z11);
    }

    public void setCheckoutTimeout(int i11) {
        this.wcpds.setCheckoutTimeout(i11);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: java.beans.PropertyVetoException */
    public void setConnectionTesterClassName(String str) throws PropertyVetoException {
        this.wcpds.setConnectionTesterClassName(str);
    }

    public void setFactoryClassLocation(String str) {
        this.jrfds.setFactoryClassLocation(str);
        this.wcpds.setFactoryClassLocation(str);
    }

    public void setForceIgnoreUnresolvedTransactions(boolean z11) {
        this.wcpds.setForceIgnoreUnresolvedTransactions(z11);
    }

    public void setIdentityToken(String str) {
        this.identityToken = str;
    }

    public void setIdleConnectionTestPeriod(int i11) {
        this.wcpds.setIdleConnectionTestPeriod(i11);
    }

    public void setInitialPoolSize(int i11) {
        this.wcpds.setInitialPoolSize(i11);
    }

    public void setJndiEnv(Hashtable hashtable) {
        this.jrfds.setJndiEnv(hashtable);
    }

    public void setJndiLookupCaching(boolean z11) {
        this.jrfds.b(z11);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: java.beans.PropertyVetoException */
    public void setJndiName(Object obj) throws PropertyVetoException {
        this.jrfds.setJndiName(obj);
    }

    @Override // javax.sql.CommonDataSource
    public void setLogWriter(PrintWriter printWriter) throws SQLException {
        this.wcpds.setLogWriter(printWriter);
    }

    @Override // javax.sql.CommonDataSource
    public void setLoginTimeout(int i11) throws SQLException {
        this.wcpds.setLoginTimeout(i11);
    }

    public void setMaxIdleTime(int i11) {
        this.wcpds.setMaxIdleTime(i11);
    }

    public void setMaxPoolSize(int i11) {
        this.wcpds.setMaxPoolSize(i11);
    }

    public void setMaxStatements(int i11) {
        this.wcpds.setMaxStatements(i11);
    }

    public void setMaxStatementsPerConnection(int i11) {
        this.wcpds.setMaxStatementsPerConnection(i11);
    }

    public void setMinPoolSize(int i11) {
        this.wcpds.setMinPoolSize(i11);
    }

    public void setPreferredTestQuery(String str) {
        this.wcpds.setPreferredTestQuery(str);
    }

    public void setPropertyCycle(int i11) {
        this.wcpds.setPropertyCycle(i11);
    }

    public void setTestConnectionOnCheckin(boolean z11) {
        this.wcpds.setTestConnectionOnCheckin(z11);
    }

    public void setTestConnectionOnCheckout(boolean z11) {
        this.wcpds.setTestConnectionOnCheckout(z11);
    }

    public void setUsesTraditionalReflectiveProxies(boolean z11) {
        this.wcpds.setUsesTraditionalReflectiveProxies(z11);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: java.beans.IntrospectionException */
    public String toString() throws IntrospectionException {
        StringBuffer stringBuffer = new StringBuffer(512);
        stringBuffer.append(super.toString());
        stringBuffer.append(" [");
        try {
            a6.a.a(stringBuffer, this, IGNORE_PROPS);
        } catch (Exception e11) {
            i6.g gVar = logger;
            i6.c cVar = i6.c.f77861f;
            if (gVar.f(cVar)) {
                gVar.i(cVar, "An exception occurred while extracting property names and values for toString()", e11);
            }
            stringBuffer.append(e11.toString());
        }
        stringBuffer.append("]");
        return stringBuffer.toString();
    }

    public JndiRefConnectionPoolDataSource(boolean z11) {
        this.jrfds = new e();
        h hVar = new h();
        this.wcpds = hVar;
        hVar.d(this.jrfds);
        if (z11) {
            this.identityToken = com.mchange.v2.c3p0.impl.e.a(this);
            b.j(this);
        }
    }

    @Override // javax.sql.ConnectionPoolDataSource
    public PooledConnection getPooledConnection(String str, String str2) throws SQLException {
        return this.wcpds.getPooledConnection(str, str2);
    }
}
