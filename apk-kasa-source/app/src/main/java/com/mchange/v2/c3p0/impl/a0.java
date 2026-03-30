package com.mchange.v2.c3p0.impl;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.beans.PropertyVetoException;
import java.beans.VetoableChangeListener;
import java.beans.VetoableChangeSupport;
import java.io.Serializable;
import java.sql.SQLException;
import java.sql.SQLFeatureNotSupportedException;
import java.util.logging.Logger;
import javax.naming.Referenceable;
import javax.sql.DataSource;
import javax.sql.PooledConnection;

/* JADX INFO: compiled from: WrapperConnectionPoolDataSourceBase.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a0 extends k implements Referenceable, Serializable {
    static final com.mchange.v2.naming.b V1;
    private DataSource W;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private volatile String f9861x;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected PropertyChangeSupport f9840a = new PropertyChangeSupport(this);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected VetoableChangeSupport f9841b = new VetoableChangeSupport(this);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9843c = b6.a.u("acquireIncrement", d.a());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f9844d = b6.a.u("acquireRetryAttempts", d.b());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f9845e = b6.a.u("acquireRetryDelay", d.c());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f9846f = b6.a.s("autoCommitOnClose", d.d());

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f9847g = b6.a.v("automaticTestTable", d.e());

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f9848i = b6.a.s("breakAfterAcquireFailure", d.f());

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f9850k = b6.a.u("checkoutTimeout", d.g());

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f9851o = b6.a.v("connectionCustomizerClassName", d.h());

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f9852p = b6.a.v("connectionTesterClassName", d.i());

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f9855q = b6.a.v("contextClassLoaderSource", d.j());

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f9856r = b6.a.s("debugUnreturnedConnectionStackTraces", d.l());

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f9857s = b6.a.v("factoryClassLocation", d.n());

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f9858v = b6.a.s("forceIgnoreUnresolvedTransactions", d.o());

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f9860w = b6.a.s("forceSynchronousCheckins", d.p());

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f9863y = b6.a.u("idleConnectionTestPeriod", d.s());

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f9865z = b6.a.u("initialPoolSize", d.t());
    private int A = b6.a.u("maxAdministrativeTaskTime", d.w());
    private int B = b6.a.u("maxConnectionAge", d.x());
    private int H = b6.a.u("maxIdleTime", d.y());
    private int I = b6.a.u("maxIdleTimeExcessConnections", d.z());
    private int L = b6.a.u("maxPoolSize", d.A());
    private int M = b6.a.u("maxStatements", d.B());
    private int P = b6.a.u("maxStatementsPerConnection", d.C());
    private int Q = b6.a.u("minPoolSize", d.D());
    private String X = b6.a.v("overrideDefaultPassword", d.F());
    private String Y = b6.a.v("overrideDefaultUser", d.G());
    private String Z = b6.a.v("preferredTestQuery", d.H());

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private boolean f9853p0 = b6.a.s("privilegeSpawnedThreads", d.I());

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private int f9842b1 = b6.a.u("propertyCycle", d.J());

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private int f9849i1 = b6.a.u("statementCacheNumDeferredCloseThreads", d.K());

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private boolean f9854p1 = b6.a.s("testConnectionOnCheckin", d.L());

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private boolean f9859v1 = b6.a.s("testConnectionOnCheckout", d.M());

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private int f9862x1 = b6.a.u("unreturnedConnectionTimeout", d.N());

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private String f9864y1 = b6.a.w();
    private boolean M1 = b6.a.s("usesTraditionalReflectiveProxies", d.O());

    static {
        com.mchange.v2.naming.b bVar = new com.mchange.v2.naming.b();
        V1 = bVar;
        bVar.c("com.mchange.v2.c3p0.impl.C3P0JavaBeanObjectFactory");
        bVar.a("acquireIncrement");
        bVar.a("acquireRetryAttempts");
        bVar.a("acquireRetryDelay");
        bVar.a("autoCommitOnClose");
        bVar.a("automaticTestTable");
        bVar.a("breakAfterAcquireFailure");
        bVar.a("checkoutTimeout");
        bVar.a("connectionCustomizerClassName");
        bVar.a("connectionTesterClassName");
        bVar.a("contextClassLoaderSource");
        bVar.a("debugUnreturnedConnectionStackTraces");
        bVar.a("factoryClassLocation");
        bVar.a("forceIgnoreUnresolvedTransactions");
        bVar.a("forceSynchronousCheckins");
        bVar.a("identityToken");
        bVar.a("idleConnectionTestPeriod");
        bVar.a("initialPoolSize");
        bVar.a("maxAdministrativeTaskTime");
        bVar.a("maxConnectionAge");
        bVar.a("maxIdleTime");
        bVar.a("maxIdleTimeExcessConnections");
        bVar.a("maxPoolSize");
        bVar.a("maxStatements");
        bVar.a("maxStatementsPerConnection");
        bVar.a("minPoolSize");
        bVar.a("nestedDataSource");
        bVar.a("overrideDefaultPassword");
        bVar.a("overrideDefaultUser");
        bVar.a("preferredTestQuery");
        bVar.a("privilegeSpawnedThreads");
        bVar.a("propertyCycle");
        bVar.a("statementCacheNumDeferredCloseThreads");
        bVar.a("testConnectionOnCheckin");
        bVar.a("testConnectionOnCheckout");
        bVar.a("unreturnedConnectionTimeout");
        bVar.a("userOverridesAsString");
        bVar.a("usesTraditionalReflectiveProxies");
    }

    private a0() {
    }

    private boolean eqOrBothNull(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public synchronized DataSource a() {
        return this.W;
    }

    public void addPropertyChangeListener(PropertyChangeListener propertyChangeListener) {
        this.f9840a.addPropertyChangeListener(propertyChangeListener);
    }

    public void addVetoableChangeListener(VetoableChangeListener vetoableChangeListener) {
        this.f9841b.addVetoableChangeListener(vetoableChangeListener);
    }

    protected abstract PooledConnection b(com.mchange.v2.c3p0.c cVar, String str) throws SQLException;

    protected abstract PooledConnection c(String str, String str2, com.mchange.v2.c3p0.c cVar, String str3) throws SQLException;

    public synchronized void d(DataSource dataSource) {
        DataSource dataSource2 = this.W;
        this.W = dataSource;
        if (!eqOrBothNull(dataSource2, dataSource)) {
            this.f9840a.firePropertyChange("nestedDataSource", dataSource2, dataSource);
        }
    }

    protected String extraToStringInfo() {
        return null;
    }

    public synchronized int getAcquireIncrement() {
        return this.f9843c;
    }

    public synchronized int getAcquireRetryAttempts() {
        return this.f9844d;
    }

    public synchronized int getAcquireRetryDelay() {
        return this.f9845e;
    }

    public synchronized String getAutomaticTestTable() {
        return this.f9847g;
    }

    public synchronized int getCheckoutTimeout() {
        return this.f9850k;
    }

    public synchronized String getConnectionCustomizerClassName() {
        return this.f9851o;
    }

    public synchronized String getConnectionTesterClassName() {
        return this.f9852p;
    }

    public synchronized String getContextClassLoaderSource() {
        return this.f9855q;
    }

    public synchronized String getFactoryClassLocation() {
        return this.f9857s;
    }

    @Override // com.mchange.v2.c3p0.impl.l
    public String getIdentityToken() {
        return this.f9861x;
    }

    public synchronized int getIdleConnectionTestPeriod() {
        return this.f9863y;
    }

    public synchronized int getInitialPoolSize() {
        return this.f9865z;
    }

    public synchronized int getMaxAdministrativeTaskTime() {
        return this.A;
    }

    public synchronized int getMaxConnectionAge() {
        return this.B;
    }

    public synchronized int getMaxIdleTime() {
        return this.H;
    }

    public synchronized int getMaxIdleTimeExcessConnections() {
        return this.I;
    }

    public synchronized int getMaxPoolSize() {
        return this.L;
    }

    public synchronized int getMaxStatements() {
        return this.M;
    }

    public synchronized int getMaxStatementsPerConnection() {
        return this.P;
    }

    public synchronized int getMinPoolSize() {
        return this.Q;
    }

    public synchronized String getOverrideDefaultPassword() {
        return this.X;
    }

    public synchronized String getOverrideDefaultUser() {
        return this.Y;
    }

    public Logger getParentLogger() throws SQLFeatureNotSupportedException {
        return e.f9881d;
    }

    public synchronized String getPreferredTestQuery() {
        return this.Z;
    }

    public synchronized int getPropertyCycle() {
        return this.f9842b1;
    }

    public synchronized int getStatementCacheNumDeferredCloseThreads() {
        return this.f9849i1;
    }

    public synchronized int getUnreturnedConnectionTimeout() {
        return this.f9862x1;
    }

    public synchronized String getUserOverridesAsString() {
        return this.f9864y1;
    }

    public synchronized boolean isAutoCommitOnClose() {
        return this.f9846f;
    }

    public synchronized boolean isBreakAfterAcquireFailure() {
        return this.f9848i;
    }

    public synchronized boolean isDebugUnreturnedConnectionStackTraces() {
        return this.f9856r;
    }

    public synchronized boolean isForceIgnoreUnresolvedTransactions() {
        return this.f9858v;
    }

    public synchronized boolean isForceSynchronousCheckins() {
        return this.f9860w;
    }

    public synchronized boolean isPrivilegeSpawnedThreads() {
        return this.f9853p0;
    }

    public synchronized boolean isTestConnectionOnCheckin() {
        return this.f9854p1;
    }

    public synchronized boolean isTestConnectionOnCheckout() {
        return this.f9859v1;
    }

    public synchronized boolean isUsesTraditionalReflectiveProxies() {
        return this.M1;
    }

    public void removePropertyChangeListener(PropertyChangeListener propertyChangeListener) {
        this.f9840a.removePropertyChangeListener(propertyChangeListener);
    }

    public synchronized void setAcquireIncrement(int i11) {
        this.f9843c = i11;
    }

    public synchronized void setAcquireRetryAttempts(int i11) {
        this.f9844d = i11;
    }

    public synchronized void setAcquireRetryDelay(int i11) {
        this.f9845e = i11;
    }

    public synchronized void setAutoCommitOnClose(boolean z11) {
        this.f9846f = z11;
    }

    public synchronized void setAutomaticTestTable(String str) {
        this.f9847g = str;
    }

    public synchronized void setBreakAfterAcquireFailure(boolean z11) {
        this.f9848i = z11;
    }

    public synchronized void setCheckoutTimeout(int i11) {
        this.f9850k = i11;
    }

    public synchronized void setConnectionCustomizerClassName(String str) {
        this.f9851o = str;
    }

    public synchronized void setConnectionTesterClassName(String str) throws PropertyVetoException {
        String str2 = this.f9852p;
        if (!eqOrBothNull(str2, str)) {
            this.f9841b.fireVetoableChange("connectionTesterClassName", str2, str);
        }
        this.f9852p = str;
    }

    public synchronized void setContextClassLoaderSource(String str) {
        this.f9855q = str;
    }

    public synchronized void setDebugUnreturnedConnectionStackTraces(boolean z11) {
        this.f9856r = z11;
    }

    public synchronized void setFactoryClassLocation(String str) {
        this.f9857s = str;
    }

    public synchronized void setForceIgnoreUnresolvedTransactions(boolean z11) {
        this.f9858v = z11;
    }

    public synchronized void setForceSynchronousCheckins(boolean z11) {
        this.f9860w = z11;
    }

    public synchronized void setIdleConnectionTestPeriod(int i11) {
        this.f9863y = i11;
    }

    public synchronized void setInitialPoolSize(int i11) {
        this.f9865z = i11;
    }

    public synchronized void setMaxAdministrativeTaskTime(int i11) {
        this.A = i11;
    }

    public synchronized void setMaxConnectionAge(int i11) {
        this.B = i11;
    }

    public synchronized void setMaxIdleTime(int i11) {
        this.H = i11;
    }

    public synchronized void setMaxIdleTimeExcessConnections(int i11) {
        this.I = i11;
    }

    public synchronized void setMaxPoolSize(int i11) {
        this.L = i11;
    }

    public synchronized void setMaxStatements(int i11) {
        this.M = i11;
    }

    public synchronized void setMaxStatementsPerConnection(int i11) {
        this.P = i11;
    }

    public synchronized void setMinPoolSize(int i11) {
        this.Q = i11;
    }

    public synchronized void setOverrideDefaultPassword(String str) {
        this.X = str;
    }

    public synchronized void setOverrideDefaultUser(String str) {
        this.Y = str;
    }

    public synchronized void setPreferredTestQuery(String str) {
        this.Z = str;
    }

    public synchronized void setPrivilegeSpawnedThreads(boolean z11) {
        this.f9853p0 = z11;
    }

    public synchronized void setPropertyCycle(int i11) {
        this.f9842b1 = i11;
    }

    public synchronized void setStatementCacheNumDeferredCloseThreads(int i11) {
        this.f9849i1 = i11;
    }

    public synchronized void setTestConnectionOnCheckin(boolean z11) {
        this.f9854p1 = z11;
    }

    public synchronized void setTestConnectionOnCheckout(boolean z11) {
        this.f9859v1 = z11;
    }

    public synchronized void setUnreturnedConnectionTimeout(int i11) {
        this.f9862x1 = i11;
    }

    public synchronized void setUserOverridesAsString(String str) throws PropertyVetoException {
        String str2 = this.f9864y1;
        if (!eqOrBothNull(str2, str)) {
            this.f9841b.fireVetoableChange("userOverridesAsString", str2, str);
        }
        this.f9864y1 = str;
    }

    public synchronized void setUsesTraditionalReflectiveProxies(boolean z11) {
        this.M1 = z11;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(super.toString());
        stringBuffer.append(" [ ");
        stringBuffer.append("acquireIncrement -> " + this.f9843c);
        stringBuffer.append(", ");
        stringBuffer.append("acquireRetryAttempts -> " + this.f9844d);
        stringBuffer.append(", ");
        stringBuffer.append("acquireRetryDelay -> " + this.f9845e);
        stringBuffer.append(", ");
        stringBuffer.append("autoCommitOnClose -> " + this.f9846f);
        stringBuffer.append(", ");
        stringBuffer.append("automaticTestTable -> " + this.f9847g);
        stringBuffer.append(", ");
        stringBuffer.append("breakAfterAcquireFailure -> " + this.f9848i);
        stringBuffer.append(", ");
        stringBuffer.append("checkoutTimeout -> " + this.f9850k);
        stringBuffer.append(", ");
        stringBuffer.append("connectionCustomizerClassName -> " + this.f9851o);
        stringBuffer.append(", ");
        stringBuffer.append("connectionTesterClassName -> " + this.f9852p);
        stringBuffer.append(", ");
        stringBuffer.append("contextClassLoaderSource -> " + this.f9855q);
        stringBuffer.append(", ");
        stringBuffer.append("debugUnreturnedConnectionStackTraces -> " + this.f9856r);
        stringBuffer.append(", ");
        stringBuffer.append("factoryClassLocation -> " + this.f9857s);
        stringBuffer.append(", ");
        stringBuffer.append("forceIgnoreUnresolvedTransactions -> " + this.f9858v);
        stringBuffer.append(", ");
        stringBuffer.append("forceSynchronousCheckins -> " + this.f9860w);
        stringBuffer.append(", ");
        stringBuffer.append("identityToken -> " + this.f9861x);
        stringBuffer.append(", ");
        stringBuffer.append("idleConnectionTestPeriod -> " + this.f9863y);
        stringBuffer.append(", ");
        stringBuffer.append("initialPoolSize -> " + this.f9865z);
        stringBuffer.append(", ");
        stringBuffer.append("maxAdministrativeTaskTime -> " + this.A);
        stringBuffer.append(", ");
        stringBuffer.append("maxConnectionAge -> " + this.B);
        stringBuffer.append(", ");
        stringBuffer.append("maxIdleTime -> " + this.H);
        stringBuffer.append(", ");
        stringBuffer.append("maxIdleTimeExcessConnections -> " + this.I);
        stringBuffer.append(", ");
        stringBuffer.append("maxPoolSize -> " + this.L);
        stringBuffer.append(", ");
        stringBuffer.append("maxStatements -> " + this.M);
        stringBuffer.append(", ");
        stringBuffer.append("maxStatementsPerConnection -> " + this.P);
        stringBuffer.append(", ");
        stringBuffer.append("minPoolSize -> " + this.Q);
        stringBuffer.append(", ");
        stringBuffer.append("nestedDataSource -> " + this.W);
        stringBuffer.append(", ");
        stringBuffer.append("preferredTestQuery -> " + this.Z);
        stringBuffer.append(", ");
        stringBuffer.append("privilegeSpawnedThreads -> " + this.f9853p0);
        stringBuffer.append(", ");
        stringBuffer.append("propertyCycle -> " + this.f9842b1);
        stringBuffer.append(", ");
        stringBuffer.append("statementCacheNumDeferredCloseThreads -> " + this.f9849i1);
        stringBuffer.append(", ");
        stringBuffer.append("testConnectionOnCheckin -> " + this.f9854p1);
        stringBuffer.append(", ");
        stringBuffer.append("testConnectionOnCheckout -> " + this.f9859v1);
        stringBuffer.append(", ");
        stringBuffer.append("unreturnedConnectionTimeout -> " + this.f9862x1);
        stringBuffer.append(", ");
        stringBuffer.append("usesTraditionalReflectiveProxies -> " + this.M1);
        String strExtraToStringInfo = extraToStringInfo();
        if (strExtraToStringInfo != null) {
            stringBuffer.append(strExtraToStringInfo);
        }
        stringBuffer.append(" ]");
        return stringBuffer.toString();
    }

    public a0(boolean z11) {
        if (z11) {
            this.f9861x = e.a(this);
            com.mchange.v2.c3p0.b.j(this);
        }
    }
}
