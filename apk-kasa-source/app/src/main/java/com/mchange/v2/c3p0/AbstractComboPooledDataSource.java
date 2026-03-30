package com.mchange.v2.c3p0;

import java.beans.IntrospectionException;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.beans.PropertyVetoException;
import java.beans.VetoableChangeListener;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import org.simpleframework.xml.strategy.Name;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractComboPooledDataSource extends com.mchange.v2.c3p0.impl.c {
    private static final short VERSION = 1;
    private static final long serialVersionUID = 1;
    transient d dmds;
    transient h wcpds;
    static final i6.g logger = i6.d.e(AbstractComboPooledDataSource.class);
    static final Set TO_STRING_IGNORE_PROPS = new HashSet(Arrays.asList("connection", "lastAcquisitionFailureDefaultUser", "lastCheckinFailureDefaultUser", "lastCheckoutFailureDefaultUser", "lastConnectionTestFailureDefaultUser", "lastIdleTestFailureDefaultUser", "logWriter", "loginTimeout", "numBusyConnections", "numBusyConnectionsAllUsers", "numBusyConnectionsDefaultUser", "numConnections", "numConnectionsAllUsers", "numConnectionsDefaultUser", "numFailedCheckinsDefaultUser", "numFailedCheckoutsDefaultUser", "numFailedIdleTestsDefaultUser", "numIdleConnections", "numIdleConnectionsAllUsers", "numThreadsAwaitingCheckoutDefaultUser", "numIdleConnectionsDefaultUser", "numUnclosedOrphanedConnections", "numUnclosedOrphanedConnectionsAllUsers", "numUnclosedOrphanedConnectionsDefaultUser", "numUserPools", "effectivePropertyCycleDefaultUser", "parentLogger", "startTimeMillisDefaultUser", "statementCacheNumCheckedOutDefaultUser", "statementCacheNumCheckedOutStatementsAllUsers", "statementCacheNumConnectionsWithCachedStatementsAllUsers", "statementCacheNumConnectionsWithCachedStatementsDefaultUser", "statementCacheNumStatementsAllUsers", "statementCacheNumStatementsDefaultUser", "statementDestroyerNumConnectionsInUseAllUsers", "statementDestroyerNumConnectionsWithDeferredDestroyStatementsAllUsers", "statementDestroyerNumDeferredDestroyStatementsAllUsers", "statementDestroyerNumConnectionsInUseDefaultUser", "statementDestroyerNumConnectionsWithDeferredDestroyStatementsDefaultUser", "statementDestroyerNumDeferredDestroyStatementsDefaultUser", "statementDestroyerNumThreads", "statementDestroyerNumActiveThreads", "statementDestroyerNumIdleThreads", "statementDestroyerNumTasksPending", "threadPoolSize", "threadPoolNumActiveThreads", "threadPoolNumIdleThreads", "threadPoolNumTasksPending", "threadPoolStackTraces", "threadPoolStatus", "overrideDefaultUser", "overrideDefaultPassword", "password", Name.REFER, "upTimeMillisDefaultUser", "user", "userOverridesAsString", "allUsers", "connectionPoolDataSource", "propertyChangeListeners", "vetoableChangeListeners"));

    class a implements VetoableChangeListener {
        a() {
        }
    }

    class b implements PropertyChangeListener {
        b() {
        }

        @Override // java.beans.PropertyChangeListener
        public void propertyChange(PropertyChangeEvent propertyChangeEvent) {
            String propertyName = propertyChangeEvent.getPropertyName();
            propertyChangeEvent.getNewValue();
            if ("connectionPoolDataSource".equals(propertyName)) {
                AbstractComboPooledDataSource.this.updateLocalVarsFromCpdsProp();
            }
        }
    }

    public AbstractComboPooledDataSource() {
        this(true);
    }

    private static boolean diff(int i11, int i12) {
        return i11 != i12;
    }

    private boolean isWrapperForDmds(Class<?> cls) {
        return cls.isAssignableFrom(this.dmds.getClass());
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        short s11 = objectInputStream.readShort();
        if (s11 == 1) {
            updateLocalVarsFromCpdsProp();
            setUpPropertyEvents();
        } else {
            throw new IOException("Unsupported Serialized Version: " + ((int) s11));
        }
    }

    private void setUpPropertyEvents() {
        addVetoableChangeListener(new a());
        addPropertyChangeListener(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateLocalVarsFromCpdsProp() {
        h hVar = (h) getConnectionPoolDataSource();
        this.wcpds = hVar;
        this.dmds = (d) hVar.a();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeShort(1);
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

    public String getConnectionCustomizerClassName() {
        return this.wcpds.getConnectionCustomizerClassName();
    }

    public String getConnectionTesterClassName() {
        return this.wcpds.getConnectionTesterClassName();
    }

    public String getContextClassLoaderSource() {
        return this.wcpds.getContextClassLoaderSource();
    }

    public String getDescription() {
        return this.dmds.getDescription();
    }

    public String getDriverClass() {
        return this.dmds.getDriverClass();
    }

    @Override // com.mchange.v2.c3p0.impl.w
    public String getFactoryClassLocation() {
        return super.getFactoryClassLocation();
    }

    public int getIdleConnectionTestPeriod() {
        return this.wcpds.getIdleConnectionTestPeriod();
    }

    public int getInitialPoolSize() {
        return this.wcpds.getInitialPoolSize();
    }

    public String getJdbcUrl() {
        return this.dmds.getJdbcUrl();
    }

    public int getMaxAdministrativeTaskTime() {
        return this.wcpds.getMaxAdministrativeTaskTime();
    }

    public int getMaxConnectionAge() {
        return this.wcpds.getMaxConnectionAge();
    }

    public int getMaxIdleTime() {
        return this.wcpds.getMaxIdleTime();
    }

    public int getMaxIdleTimeExcessConnections() {
        return this.wcpds.getMaxIdleTimeExcessConnections();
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

    public String getOverrideDefaultPassword() {
        return this.wcpds.getOverrideDefaultPassword();
    }

    public String getOverrideDefaultUser() {
        return this.wcpds.getOverrideDefaultUser();
    }

    public String getPassword() {
        return this.dmds.getPassword();
    }

    public String getPreferredTestQuery() {
        return this.wcpds.getPreferredTestQuery();
    }

    public Properties getProperties() {
        return this.dmds.getProperties();
    }

    public int getPropertyCycle() {
        return this.wcpds.getPropertyCycle();
    }

    public int getStatementCacheNumDeferredCloseThreads() {
        return this.wcpds.getStatementCacheNumDeferredCloseThreads();
    }

    public int getUnreturnedConnectionTimeout() {
        return this.wcpds.getUnreturnedConnectionTimeout();
    }

    public String getUser() {
        return this.dmds.getUser();
    }

    public Map getUserOverrides() {
        return this.wcpds.getUserOverrides();
    }

    public String getUserOverridesAsString() {
        return this.wcpds.getUserOverridesAsString();
    }

    public boolean isAutoCommitOnClose() {
        return this.wcpds.isAutoCommitOnClose();
    }

    public boolean isBreakAfterAcquireFailure() {
        return this.wcpds.isBreakAfterAcquireFailure();
    }

    public boolean isDebugUnreturnedConnectionStackTraces() {
        return this.wcpds.isDebugUnreturnedConnectionStackTraces();
    }

    public boolean isForceIgnoreUnresolvedTransactions() {
        return this.wcpds.isForceIgnoreUnresolvedTransactions();
    }

    public boolean isForceSynchronousCheckins() {
        return this.wcpds.isForceSynchronousCheckins();
    }

    public boolean isForceUseNamedDriverClass() {
        return this.dmds.isForceUseNamedDriverClass();
    }

    public boolean isPrivilegeSpawnedThreads() {
        return this.wcpds.isPrivilegeSpawnedThreads();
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

    @Override // com.mchange.v2.c3p0.impl.c, java.sql.Wrapper
    public boolean isWrapperFor(Class<?> cls) throws SQLException {
        return isWrapperForDmds(cls) || isWrapperForThis(cls);
    }

    public void setAcquireIncrement(int i11) {
        if (diff(this.wcpds.getAcquireIncrement(), i11)) {
            this.wcpds.setAcquireIncrement(i11);
            resetPoolManager(false);
        }
    }

    public void setAcquireRetryAttempts(int i11) {
        if (diff(this.wcpds.getAcquireRetryAttempts(), i11)) {
            this.wcpds.setAcquireRetryAttempts(i11);
            resetPoolManager(false);
        }
    }

    public void setAcquireRetryDelay(int i11) {
        if (diff(this.wcpds.getAcquireRetryDelay(), i11)) {
            this.wcpds.setAcquireRetryDelay(i11);
            resetPoolManager(false);
        }
    }

    public void setAutoCommitOnClose(boolean z11) {
        if (diff(this.wcpds.isAutoCommitOnClose(), z11)) {
            this.wcpds.setAutoCommitOnClose(z11);
            resetPoolManager(false);
        }
    }

    public void setAutomaticTestTable(String str) {
        if (diff(this.wcpds.getAutomaticTestTable(), str)) {
            this.wcpds.setAutomaticTestTable(str);
            resetPoolManager(false);
        }
    }

    public void setBreakAfterAcquireFailure(boolean z11) {
        if (diff(this.wcpds.isBreakAfterAcquireFailure(), z11)) {
            this.wcpds.setBreakAfterAcquireFailure(z11);
            resetPoolManager(false);
        }
    }

    public void setCheckoutTimeout(int i11) {
        if (diff(this.wcpds.getCheckoutTimeout(), i11)) {
            this.wcpds.setCheckoutTimeout(i11);
            resetPoolManager(false);
        }
    }

    public void setConnectionCustomizerClassName(String str) {
        if (diff(this.wcpds.getConnectionCustomizerClassName(), str)) {
            this.wcpds.setConnectionCustomizerClassName(str);
            resetPoolManager(false);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: java.beans.PropertyVetoException */
    public void setConnectionTesterClassName(String str) throws PropertyVetoException {
        if (diff(this.wcpds.getConnectionTesterClassName(), str)) {
            this.wcpds.setConnectionTesterClassName(str);
            resetPoolManager(false);
        }
    }

    public void setContextClassLoaderSource(String str) throws PropertyVetoException {
        if (diff(this.wcpds.getContextClassLoaderSource(), str)) {
            this.wcpds.setContextClassLoaderSource(str);
            resetPoolManager(false);
        }
    }

    public void setDebugUnreturnedConnectionStackTraces(boolean z11) {
        if (diff(this.wcpds.isDebugUnreturnedConnectionStackTraces(), z11)) {
            this.wcpds.setDebugUnreturnedConnectionStackTraces(z11);
            resetPoolManager(false);
        }
    }

    public void setDescription(String str) {
        this.dmds.setDescription(str);
    }

    public void setDriverClass(String str) throws PropertyVetoException {
        this.dmds.setDriverClass(str);
    }

    @Override // com.mchange.v2.c3p0.impl.w
    public void setFactoryClassLocation(String str) {
        if (diff(this.dmds.getFactoryClassLocation(), str) || diff(this.wcpds.getFactoryClassLocation(), str) || diff(super.getFactoryClassLocation(), str)) {
            this.dmds.setFactoryClassLocation(str);
            this.wcpds.setFactoryClassLocation(str);
            super.setFactoryClassLocation(str);
        }
    }

    public void setForceIgnoreUnresolvedTransactions(boolean z11) {
        if (diff(this.wcpds.isForceIgnoreUnresolvedTransactions(), z11)) {
            this.wcpds.setForceIgnoreUnresolvedTransactions(z11);
            resetPoolManager(false);
        }
    }

    public void setForceSynchronousCheckins(boolean z11) {
        if (diff(this.wcpds.isForceSynchronousCheckins(), z11)) {
            this.wcpds.setForceSynchronousCheckins(z11);
            resetPoolManager(false);
        }
    }

    public void setForceUseNamedDriverClass(boolean z11) {
        this.dmds.setForceUseNamedDriverClass(z11);
    }

    public void setIdleConnectionTestPeriod(int i11) {
        if (diff(this.wcpds.getIdleConnectionTestPeriod(), i11)) {
            this.wcpds.setIdleConnectionTestPeriod(i11);
            resetPoolManager(false);
        }
    }

    public void setInitialPoolSize(int i11) {
        if (diff(this.wcpds.getInitialPoolSize(), i11)) {
            this.wcpds.setInitialPoolSize(i11);
            resetPoolManager(false);
        }
    }

    public void setJdbcUrl(String str) {
        if (diff(this.dmds.getJdbcUrl(), str)) {
            this.dmds.setJdbcUrl(str);
            resetPoolManager(false);
        }
    }

    public void setMaxAdministrativeTaskTime(int i11) {
        if (diff(this.wcpds.getMaxAdministrativeTaskTime(), i11)) {
            this.wcpds.setMaxAdministrativeTaskTime(i11);
            resetPoolManager(false);
        }
    }

    public void setMaxConnectionAge(int i11) {
        if (diff(this.wcpds.getMaxConnectionAge(), i11)) {
            this.wcpds.setMaxConnectionAge(i11);
            resetPoolManager(false);
        }
    }

    public void setMaxIdleTime(int i11) {
        if (diff(this.wcpds.getMaxIdleTime(), i11)) {
            this.wcpds.setMaxIdleTime(i11);
            resetPoolManager(false);
        }
    }

    public void setMaxIdleTimeExcessConnections(int i11) {
        if (diff(this.wcpds.getMaxIdleTimeExcessConnections(), i11)) {
            this.wcpds.setMaxIdleTimeExcessConnections(i11);
            resetPoolManager(false);
        }
    }

    public void setMaxPoolSize(int i11) {
        if (diff(this.wcpds.getMaxPoolSize(), i11)) {
            this.wcpds.setMaxPoolSize(i11);
            resetPoolManager(false);
        }
    }

    public void setMaxStatements(int i11) {
        if (diff(this.wcpds.getMaxStatements(), i11)) {
            this.wcpds.setMaxStatements(i11);
            resetPoolManager(false);
        }
    }

    public void setMaxStatementsPerConnection(int i11) {
        if (diff(this.wcpds.getMaxStatementsPerConnection(), i11)) {
            this.wcpds.setMaxStatementsPerConnection(i11);
            resetPoolManager(false);
        }
    }

    public void setMinPoolSize(int i11) {
        if (diff(this.wcpds.getMinPoolSize(), i11)) {
            this.wcpds.setMinPoolSize(i11);
            resetPoolManager(false);
        }
    }

    public void setOverrideDefaultPassword(String str) {
        if (diff(this.wcpds.getOverrideDefaultPassword(), str)) {
            this.wcpds.setOverrideDefaultPassword(str);
            resetPoolManager(false);
        }
    }

    public void setOverrideDefaultUser(String str) {
        if (diff(this.wcpds.getOverrideDefaultUser(), str)) {
            this.wcpds.setOverrideDefaultUser(str);
            resetPoolManager(false);
        }
    }

    public void setPassword(String str) {
        if (diff(this.dmds.getPassword(), str)) {
            this.dmds.setPassword(str);
            resetPoolManager(false);
        }
    }

    public void setPreferredTestQuery(String str) {
        if (diff(this.wcpds.getPreferredTestQuery(), str)) {
            this.wcpds.setPreferredTestQuery(str);
            resetPoolManager(false);
        }
    }

    public void setPrivilegeSpawnedThreads(boolean z11) {
        if (diff(this.wcpds.isPrivilegeSpawnedThreads(), z11)) {
            this.wcpds.setPrivilegeSpawnedThreads(z11);
            resetPoolManager(false);
        }
    }

    public void setProperties(Properties properties) {
        if (diff(this.dmds.getProperties(), properties)) {
            this.dmds.setProperties(properties);
            resetPoolManager(false);
        }
    }

    public void setPropertyCycle(int i11) {
        if (diff(this.wcpds.getPropertyCycle(), i11)) {
            this.wcpds.setPropertyCycle(i11);
            resetPoolManager(false);
        }
    }

    public void setStatementCacheNumDeferredCloseThreads(int i11) {
        if (diff(this.wcpds.getStatementCacheNumDeferredCloseThreads(), i11)) {
            this.wcpds.setStatementCacheNumDeferredCloseThreads(i11);
            resetPoolManager(false);
        }
    }

    public void setTestConnectionOnCheckin(boolean z11) {
        if (diff(this.wcpds.isTestConnectionOnCheckin(), z11)) {
            this.wcpds.setTestConnectionOnCheckin(z11);
            resetPoolManager(false);
        }
    }

    public void setTestConnectionOnCheckout(boolean z11) {
        if (diff(this.wcpds.isTestConnectionOnCheckout(), z11)) {
            this.wcpds.setTestConnectionOnCheckout(z11);
            resetPoolManager(false);
        }
    }

    public void setUnreturnedConnectionTimeout(int i11) {
        if (diff(this.wcpds.getUnreturnedConnectionTimeout(), i11)) {
            this.wcpds.setUnreturnedConnectionTimeout(i11);
            resetPoolManager(false);
        }
    }

    public void setUser(String str) {
        if (diff(this.dmds.getUser(), str)) {
            this.dmds.setUser(str);
            resetPoolManager(false);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: java.beans.PropertyVetoException */
    public void setUserOverridesAsString(String str) throws PropertyVetoException {
        if (diff(this.wcpds.getUserOverridesAsString(), str)) {
            this.wcpds.setUserOverridesAsString(str);
            resetPoolManager(false);
        }
    }

    public void setUsesTraditionalReflectiveProxies(boolean z11) {
        if (diff(this.wcpds.isUsesTraditionalReflectiveProxies(), z11)) {
            this.wcpds.setUsesTraditionalReflectiveProxies(z11);
            resetPoolManager(false);
        }
    }

    @Override // com.mchange.v2.c3p0.impl.w
    public String toString() {
        return toString(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mchange.v2.c3p0.impl.c, java.sql.Wrapper
    public <T> T unwrap(Class<T> cls) throws SQLException {
        if (isWrapperForDmds(cls)) {
            return (T) this.dmds.unwrap(cls);
        }
        if (isWrapperForThis(cls)) {
            return this;
        }
        throw new SQLException(this + " is not a wrapper for or implementation of " + cls.getName());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: java.beans.PropertyVetoException */
    public AbstractComboPooledDataSource(boolean z11) {
        super(z11);
        this.dmds = new d();
        h hVar = new h();
        this.wcpds = hVar;
        hVar.d(this.dmds);
        try {
            setConnectionPoolDataSource(this.wcpds);
            setUpPropertyEvents();
        } catch (PropertyVetoException e11) {
            logger.i(i6.c.f77867l, "Hunh??? This can't happen. We haven't set up any listeners to veto the property change yet!", e11);
            throw new RuntimeException("Hunh??? This can't happen. We haven't set up any listeners to veto the property change yet! " + e11);
        }
    }

    private static boolean diff(boolean z11, boolean z12) {
        return z11 != z12;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: java.beans.IntrospectionException */
    @Override // com.mchange.v2.c3p0.impl.c
    public String toString(boolean z11) throws IntrospectionException {
        if (z11) {
            StringBuffer stringBuffer = new StringBuffer(512);
            stringBuffer.append(getClass().getName());
            stringBuffer.append(" [ ");
            try {
                a6.a.a(stringBuffer, this, TO_STRING_IGNORE_PROPS);
            } catch (Exception e11) {
                stringBuffer.append(e11.toString());
            }
            stringBuffer.append(" ]");
            return stringBuffer.toString();
        }
        return getClass().getName() + "[ identityToken -> " + getIdentityToken() + ", dataSourceName -> " + getDataSourceName() + " ]";
    }

    private static boolean diff(Object obj, Object obj2) {
        return !h6.b.a(obj, obj2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: java.beans.IntrospectionException */
    public AbstractComboPooledDataSource(String str) throws IntrospectionException {
        this();
        initializeNamedConfig(str, true);
    }
}
